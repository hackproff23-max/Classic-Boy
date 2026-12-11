package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.AmazonS3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TransferNetworkLossHandler extends BroadcastReceiver {
    public static final Log LOGGER = LogFactory.getLog(TransferNetworkLossHandler.class);
    public static TransferNetworkLossHandler transferNetworkLossHandler;
    public final ConnectivityManager connManager;
    public TransferDBUtil dbUtil;
    public TransferStatusUpdater updater;

    public TransferNetworkLossHandler(Context context) {
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.dbUtil = new TransferDBUtil(context);
        this.updater = TransferStatusUpdater.getInstance(context);
    }

    public static synchronized TransferNetworkLossHandler getInstance() {
        if (transferNetworkLossHandler == null) {
            LOGGER.error("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
            throw new TransferUtilityException("TransferNetworkLossHandler is not created. Please call `TransferNetworkLossHandler.getInstance(Context)` to instantiate it before retrieving");
        }
        return transferNetworkLossHandler;
    }

    public static synchronized TransferNetworkLossHandler getInstance(Context context) {
        if (transferNetworkLossHandler == null) {
            transferNetworkLossHandler = new TransferNetworkLossHandler(context);
        }
        return transferNetworkLossHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void pauseAllTransfersDueToNetworkInterruption() {
        for (TransferRecord transferRecord : this.updater.getTransfers().values()) {
            AmazonS3 amazonS3 = S3ClientReference.get(Integer.valueOf(transferRecord.id));
            if (amazonS3 != null && transferRecord.pauseIfRequiredForNetworkInterruption(amazonS3, this.updater, this.connManager)) {
                this.updater.updateState(transferRecord.id, TransferState.WAITING_FOR_NETWORK);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void resumeAllTransfersOnNetworkAvailability() {
        TransferRecord transfer;
        try {
            int i = 0;
            TransferState[] transferStateArr = {TransferState.WAITING_FOR_NETWORK};
            LOGGER.debug("Loading transfers from database...");
            Cursor cursorQueryTransfersWithTypeAndStates = null;
            ArrayList<Integer> arrayList = new ArrayList();
            try {
                cursorQueryTransfersWithTypeAndStates = this.dbUtil.queryTransfersWithTypeAndStates(TransferType.ANY, transferStateArr);
                while (cursorQueryTransfersWithTypeAndStates.moveToNext()) {
                    int i2 = cursorQueryTransfersWithTypeAndStates.getInt(cursorQueryTransfersWithTypeAndStates.getColumnIndexOrThrow(TransferTable.COLUMN_ID));
                    if (this.updater.getTransfer(i2) == null) {
                        TransferRecord transferRecord = new TransferRecord(i2);
                        transferRecord.updateFromDB(cursorQueryTransfersWithTypeAndStates);
                        this.updater.addTransfer(transferRecord);
                        i++;
                    }
                    arrayList.add(Integer.valueOf(i2));
                }
                LOGGER.debug("Closing the cursor for resumeAllTransfers");
                cursorQueryTransfersWithTypeAndStates.close();
                try {
                    for (Integer num : arrayList) {
                        AmazonS3 amazonS3 = S3ClientReference.get(num);
                        if (amazonS3 != null && (transfer = this.updater.getTransfer(num.intValue())) != null && !transfer.isRunning()) {
                            transfer.start(amazonS3, this.dbUtil, this.updater, this.connManager);
                        }
                    }
                } catch (Exception e2) {
                    LOGGER.error("Error in resuming the transfers." + e2.getMessage());
                }
                LOGGER.debug(i + " transfers are loaded from database.");
            } catch (Throwable th) {
                if (cursorQueryTransfersWithTypeAndStates != null) {
                    LOGGER.debug("Closing the cursor for resumeAllTransfers");
                    cursorQueryTransfersWithTypeAndStates.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean isNetworkConnected() {
        NetworkInfo activeNetworkInfo = this.connManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            LOGGER.info("Network connectivity changed detected.");
            boolean zIsNetworkConnected = isNetworkConnected();
            LOGGER.info("Network connected: " + zIsNetworkConnected);
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TransferNetworkLossHandler.this.isNetworkConnected()) {
                        TransferNetworkLossHandler.this.resumeAllTransfersOnNetworkAvailability();
                    } else {
                        TransferNetworkLossHandler.this.pauseAllTransfersDueToNetworkInterruption();
                    }
                }
            }).start();
        }
    }
}
