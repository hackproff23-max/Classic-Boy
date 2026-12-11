package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class MultipleFileTransfer<T extends Transfer> extends AbstractTransfer {
    public AtomicBoolean subTransferStarted;
    public final Collection<? extends T> subTransfers;

    /* JADX INFO: renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;

        static {
            int[] iArr = new int[Transfer.TransferState.values().length];
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState = iArr;
            try {
                Transfer.TransferState transferState = Transfer.TransferState.Waiting;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;
                Transfer.TransferState transferState2 = Transfer.TransferState.InProgress;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;
                Transfer.TransferState transferState3 = Transfer.TransferState.Completed;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;
                Transfer.TransferState transferState4 = Transfer.TransferState.Canceled;
                iArr4[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;
                Transfer.TransferState transferState5 = Transfer.TransferState.Failed;
                iArr5[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MultipleFileTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, Collection<? extends T> collection) {
        super(str, transferProgress, progressListenerChain);
        this.subTransferStarted = new AtomicBoolean(false);
        this.subTransfers = collection;
    }

    public void collateFinalState() {
        boolean z = false;
        for (T t : this.subTransfers) {
            Transfer.TransferState state = t.getState();
            Transfer.TransferState transferState = Transfer.TransferState.Failed;
            if (state == transferState) {
                setState(transferState);
                return;
            } else if (t.getState() == Transfer.TransferState.Canceled) {
                z = true;
            }
        }
        setState(z ? Transfer.TransferState.Canceled : Transfer.TransferState.Completed);
    }

    @Override // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer
    public void setState(Transfer.TransferState transferState) {
        int i;
        super.setState(transferState);
        int iOrdinal = transferState.ordinal();
        int i2 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (this.subTransferStarted.compareAndSet(false, true)) {
                    fireProgressEvent(2);
                    return;
                }
                return;
            }
            i2 = 4;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    i = 16;
                } else if (iOrdinal != 4) {
                    return;
                } else {
                    i = 8;
                }
                fireProgressEvent(i);
                return;
            }
        }
        fireProgressEvent(i2);
    }
}
