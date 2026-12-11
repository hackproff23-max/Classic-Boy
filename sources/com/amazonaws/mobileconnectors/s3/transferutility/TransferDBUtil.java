package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PartETag;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.json.JsonUtils;
import com.google.gson.Gson;
import d.a.a.a.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TransferDBUtil {
    public static final String QUERY_PLACE_HOLDER_STRING = ",?";
    public static TransferDBBase transferDBBase;
    public Gson gson = new Gson();
    public static final Log LOGGER = LogFactory.getLog(TransferDBUtil.class);
    public static final Object LOCK = new Object();

    public TransferDBUtil(Context context) {
        synchronized (LOCK) {
            if (transferDBBase == null) {
                transferDBBase = new TransferDBBase(context);
            }
        }
    }

    private String createPlaceholders(int i) {
        if (i <= 0) {
            LOGGER.error("Cannot create a string of 0 or less placeholders.");
            return null;
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(QUERY_PLACE_HOLDER_STRING);
        }
        return sb.toString();
    }

    private ContentValues generateContentValuesForObjectMetadata(ObjectMetadata objectMetadata) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_USER_METADATA, JsonUtils.mapToString(objectMetadata.getUserMetadata()));
        contentValues.put(TransferTable.COLUMN_HEADER_CONTENT_TYPE, objectMetadata.getContentType());
        contentValues.put(TransferTable.COLUMN_HEADER_CONTENT_ENCODING, objectMetadata.getContentEncoding());
        contentValues.put(TransferTable.COLUMN_HEADER_CACHE_CONTROL, objectMetadata.getCacheControl());
        contentValues.put(TransferTable.COLUMN_CONTENT_MD5, objectMetadata.getContentMD5());
        contentValues.put(TransferTable.COLUMN_HEADER_CONTENT_DISPOSITION, objectMetadata.getContentDisposition());
        contentValues.put(TransferTable.COLUMN_SSE_ALGORITHM, objectMetadata.getSSEAlgorithm());
        contentValues.put(TransferTable.COLUMN_SSE_KMS_KEY, objectMetadata.getSSEAwsKmsKeyId());
        contentValues.put(TransferTable.COLUMN_EXPIRATION_TIME_RULE_ID, objectMetadata.getExpirationTimeRuleId());
        if (objectMetadata.getHttpExpiresDate() != null) {
            contentValues.put(TransferTable.COLUMN_HTTP_EXPIRES_DATE, String.valueOf(objectMetadata.getHttpExpiresDate().getTime()));
        }
        if (objectMetadata.getStorageClass() != null) {
            contentValues.put(TransferTable.COLUMN_HEADER_STORAGE_CLASS, objectMetadata.getStorageClass());
        }
        return contentValues;
    }

    private ContentValues generateContentValuesForSinglePartTransfer(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_TYPE, transferType.toString());
        TransferState transferState = TransferState.WAITING;
        contentValues.put(TransferTable.COLUMN_STATE, "WAITING");
        contentValues.put(TransferTable.COLUMN_BUCKET_NAME, str);
        contentValues.put(TransferTable.COLUMN_KEY, str2);
        contentValues.put(TransferTable.COLUMN_FILE, file.getAbsolutePath());
        contentValues.put(TransferTable.COLUMN_BYTES_CURRENT, (Long) 0L);
        if (transferType.equals(TransferType.UPLOAD)) {
            contentValues.put(TransferTable.COLUMN_BYTES_TOTAL, Long.valueOf(file.length()));
        }
        contentValues.put(TransferTable.COLUMN_IS_MULTIPART, (Integer) 0);
        contentValues.put(TransferTable.COLUMN_PART_NUM, (Integer) 0);
        contentValues.put(TransferTable.COLUMN_IS_ENCRYPTED, (Integer) 0);
        contentValues.putAll(generateContentValuesForObjectMetadata(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put(TransferTable.COLUMN_CANNED_ACL, cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put(TransferTable.COLUMN_TRANSFER_UTILITY_OPTIONS, this.gson.a(transferUtilityOptions));
        }
        return contentValues;
    }

    public static TransferDBBase getTransferDBBase(Context context) {
        TransferDBBase transferDBBase2;
        synchronized (LOCK) {
            if (transferDBBase == null) {
                transferDBBase = new TransferDBBase(context);
            }
            transferDBBase2 = transferDBBase;
        }
        return transferDBBase2;
    }

    public int bulkInsertTransferRecords(ContentValues[] contentValuesArr) {
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.bulkInsert(transferDBBase2.getContentUri(), contentValuesArr);
    }

    public int cancelAllWithType(TransferType transferType) {
        String[] strArr;
        String str;
        ContentValues contentValues = new ContentValues();
        TransferState transferState = TransferState.PENDING_CANCEL;
        contentValues.put(TransferTable.COLUMN_STATE, "PENDING_CANCEL");
        if (transferType == TransferType.ANY) {
            TransferState transferState2 = TransferState.IN_PROGRESS;
            TransferState transferState3 = TransferState.RESUMED_WAITING;
            TransferState transferState4 = TransferState.WAITING;
            TransferState transferState5 = TransferState.PAUSED;
            TransferState transferState6 = TransferState.WAITING_FOR_NETWORK;
            strArr = new String[]{"IN_PROGRESS", "RESUMED_WAITING", "WAITING", "PAUSED", "WAITING_FOR_NETWORK"};
            str = "state in (?,?,?,?,?)";
        } else {
            TransferState transferState7 = TransferState.IN_PROGRESS;
            TransferState transferState8 = TransferState.RESUMED_WAITING;
            TransferState transferState9 = TransferState.WAITING;
            TransferState transferState10 = TransferState.PAUSED;
            TransferState transferState11 = TransferState.WAITING_FOR_NETWORK;
            strArr = new String[]{"IN_PROGRESS", "RESUMED_WAITING", "WAITING", "PAUSED", "WAITING_FOR_NETWORK", transferType.toString()};
            str = "state in (?,?,?,?,?) and type=?";
        }
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.update(transferDBBase2.getContentUri(), contentValues, str, strArr);
    }

    public boolean checkWaitingForNetworkPartRequestsFromDB(int i) {
        Cursor cursorQuery = null;
        try {
            TransferDBBase transferDBBase2 = transferDBBase;
            Uri partUri = getPartUri(i);
            TransferState transferState = TransferState.WAITING_FOR_NETWORK;
            cursorQuery = transferDBBase2.query(partUri, null, "state=?", new String[]{"WAITING_FOR_NETWORK"}, null);
            boolean zMoveToNext = cursorQuery.moveToNext();
            cursorQuery.close();
            return zMoveToNext;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public void closeDB() {
        synchronized (LOCK) {
            if (transferDBBase != null) {
                transferDBBase.closeDBHelper();
            }
        }
    }

    public int deleteTransferRecords(int i) {
        return transferDBBase.delete(getRecordUri(i), null, null);
    }

    public ContentValues generateContentValuesForMultiPartUpload(String str, String str2, File file, long j, int i, String str3, long j2, int i2, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        TransferType transferType = TransferType.UPLOAD;
        contentValues.put(TransferTable.COLUMN_TYPE, "UPLOAD");
        TransferState transferState = TransferState.WAITING;
        contentValues.put(TransferTable.COLUMN_STATE, "WAITING");
        contentValues.put(TransferTable.COLUMN_BUCKET_NAME, str);
        contentValues.put(TransferTable.COLUMN_KEY, str2);
        contentValues.put(TransferTable.COLUMN_FILE, file.getAbsolutePath());
        contentValues.put(TransferTable.COLUMN_BYTES_CURRENT, (Long) 0L);
        contentValues.put(TransferTable.COLUMN_BYTES_TOTAL, Long.valueOf(j2));
        contentValues.put(TransferTable.COLUMN_IS_MULTIPART, (Integer) 1);
        contentValues.put(TransferTable.COLUMN_PART_NUM, Integer.valueOf(i));
        contentValues.put(TransferTable.COLUMN_FILE_OFFSET, Long.valueOf(j));
        contentValues.put(TransferTable.COLUMN_MULTIPART_ID, str3);
        contentValues.put(TransferTable.COLUMN_IS_LAST_PART, Integer.valueOf(i2));
        contentValues.put(TransferTable.COLUMN_IS_ENCRYPTED, (Integer) 0);
        contentValues.putAll(generateContentValuesForObjectMetadata(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put(TransferTable.COLUMN_CANNED_ACL, cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put(TransferTable.COLUMN_TRANSFER_UTILITY_OPTIONS, this.gson.a(transferUtilityOptions));
        }
        return contentValues;
    }

    public Uri getContentUri() {
        return transferDBBase.getContentUri();
    }

    public List<UploadPartRequest> getNonCompletedPartRequestsFromDB(int i, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = transferDBBase.query(getPartUri(i), null, null, null, null);
            while (cursorQuery.moveToNext()) {
                if (!TransferState.PART_COMPLETED.equals(TransferState.getState(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_STATE))))) {
                    UploadPartRequest uploadPartRequestWithPartSize = new UploadPartRequest().withId(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_ID))).withMainUploadId(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_MAIN_UPLOAD_ID))).withBucketName(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_BUCKET_NAME))).withKey(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_KEY))).withUploadId(str).withFile(new File(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_FILE)))).withFileOffset(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_FILE_OFFSET))).withPartNumber(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM))).withPartSize(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_BYTES_TOTAL)));
                    boolean z = true;
                    if (1 != cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_IS_LAST_PART))) {
                        z = false;
                    }
                    arrayList.add(uploadPartRequestWithPartSize.withLastPart(z));
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public Uri getPartUri(int i) {
        return Uri.parse(transferDBBase.getContentUri() + "/part/" + i);
    }

    public Uri getRecordUri(int i) {
        return Uri.parse(transferDBBase.getContentUri() + "/" + i);
    }

    public Uri getStateUri(TransferState transferState) {
        return Uri.parse(transferDBBase.getContentUri() + "/state/" + transferState.toString());
    }

    public TransferRecord getTransferById(int i) throws Throwable {
        Cursor cursor = null;
        TransferRecord transferRecord = null;
        try {
            Cursor cursorQueryTransferById = queryTransferById(i);
            try {
                if (cursorQueryTransferById.moveToFirst()) {
                    transferRecord = new TransferRecord(i);
                    transferRecord.updateFromDB(cursorQueryTransferById);
                }
                cursorQueryTransferById.close();
                return transferRecord;
            } catch (Throwable th) {
                th = th;
                cursor = cursorQueryTransferById;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Uri insertMultipartUploadRecord(String str, String str2, File file, long j, int i, String str3, long j2, int i2, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValuesGenerateContentValuesForMultiPartUpload = generateContentValuesForMultiPartUpload(str, str2, file, j, i, str3, j2, i2, new ObjectMetadata(), null, transferUtilityOptions);
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.insert(transferDBBase2.getContentUri(), contentValuesGenerateContentValuesForMultiPartUpload);
    }

    public Uri insertSingleTransferRecord(TransferType transferType, String str, String str2, File file, TransferUtilityOptions transferUtilityOptions) {
        return insertSingleTransferRecord(transferType, str, str2, file, new ObjectMetadata(), transferUtilityOptions);
    }

    public Uri insertSingleTransferRecord(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, TransferUtilityOptions transferUtilityOptions) {
        return insertSingleTransferRecord(transferType, str, str2, file, objectMetadata, null, transferUtilityOptions);
    }

    public Uri insertSingleTransferRecord(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValuesGenerateContentValuesForSinglePartTransfer = generateContentValuesForSinglePartTransfer(transferType, str, str2, file, objectMetadata, cannedAccessControlList, transferUtilityOptions);
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.insert(transferDBBase2.getContentUri(), contentValuesGenerateContentValuesForSinglePartTransfer);
    }

    public int pauseAllWithType(TransferType transferType) {
        String str;
        String[] strArr;
        ContentValues contentValues = new ContentValues();
        TransferState transferState = TransferState.PENDING_PAUSE;
        contentValues.put(TransferTable.COLUMN_STATE, "PENDING_PAUSE");
        if (transferType == TransferType.ANY) {
            TransferState transferState2 = TransferState.IN_PROGRESS;
            TransferState transferState3 = TransferState.RESUMED_WAITING;
            TransferState transferState4 = TransferState.WAITING;
            strArr = new String[]{"IN_PROGRESS", "RESUMED_WAITING", "WAITING"};
            str = "state in (?,?,?)";
        } else {
            TransferState transferState5 = TransferState.IN_PROGRESS;
            TransferState transferState6 = TransferState.RESUMED_WAITING;
            TransferState transferState7 = TransferState.WAITING;
            str = "state in (?,?,?) and type=?";
            strArr = new String[]{"IN_PROGRESS", "RESUMED_WAITING", "WAITING", transferType.toString()};
        }
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.update(transferDBBase2.getContentUri(), contentValues, str, strArr);
    }

    public Cursor queryAllTransfersWithType(TransferType transferType) {
        if (transferType == TransferType.ANY) {
            TransferDBBase transferDBBase2 = transferDBBase;
            return transferDBBase2.query(transferDBBase2.getContentUri(), null, null, null, null);
        }
        TransferDBBase transferDBBase3 = transferDBBase;
        return transferDBBase3.query(transferDBBase3.getContentUri(), null, "type=?", new String[]{transferType.toString()}, null);
    }

    public long queryBytesTransferredByMainUploadId(int i) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = transferDBBase.query(getPartUri(i), null, null, null, null);
            long j = 0;
            while (cursorQuery.moveToNext()) {
                if (TransferState.PART_COMPLETED.equals(TransferState.getState(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_STATE))))) {
                    j += cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_BYTES_TOTAL));
                }
            }
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public long queryBytesTransferredOfPartNum(int i, int i2) {
        long j;
        Cursor cursorQuery = null;
        try {
            cursorQuery = transferDBBase.query(getPartUri(i), null, null, null, null);
            while (cursorQuery.moveToNext()) {
                int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM));
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_STATE));
                if (i3 == i2 && !TransferState.PART_COMPLETED.equals(TransferState.getState(string))) {
                    j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_BYTES_CURRENT));
                    cursorQuery.close();
                    return j;
                }
            }
            j = 0;
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public List<PartETag> queryPartETagsOfUpload(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = transferDBBase.query(getPartUri(i), null, null, null, null);
            while (cursorQuery.moveToNext()) {
                arrayList.add(new PartETag(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_PART_NUM)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TransferTable.COLUMN_ETAG))));
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public Cursor queryTransferById(int i) {
        return transferDBBase.query(getRecordUri(i), null, null, null, null);
    }

    public Cursor queryTransfersWithTypeAndState(TransferType transferType, TransferState transferState) {
        return transferType == TransferType.ANY ? transferDBBase.query(getStateUri(transferState), null, null, null, null) : transferDBBase.query(getStateUri(transferState), null, "type=?", new String[]{transferType.toString()}, null);
    }

    public Cursor queryTransfersWithTypeAndStates(TransferType transferType, TransferState[] transferStateArr) {
        String str;
        String[] strArr;
        int length = transferStateArr.length;
        String strCreatePlaceholders = createPlaceholders(length);
        int i = 0;
        if (transferType == TransferType.ANY) {
            String strA = a.a("state in (", strCreatePlaceholders, ")");
            String[] strArr2 = new String[length];
            while (i < length) {
                strArr2[i] = transferStateArr[i].toString();
                i++;
            }
            str = strA;
            strArr = strArr2;
        } else {
            String str2 = "state in (" + strCreatePlaceholders + ") and " + TransferTable.COLUMN_TYPE + "=?";
            String[] strArr3 = new String[length + 1];
            while (i < length) {
                strArr3[i] = transferStateArr[i].toString();
                i++;
            }
            strArr3[i] = transferType.toString();
            str = str2;
            strArr = strArr3;
        }
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.query(transferDBBase2.getContentUri(), null, str, strArr, null);
    }

    public int setAllRunningRecordsToPausedBeforeShutdownService() {
        ContentValues contentValues = new ContentValues();
        TransferState transferState = TransferState.PAUSED;
        contentValues.put(TransferTable.COLUMN_STATE, "PAUSED");
        TransferDBBase transferDBBase2 = transferDBBase;
        Uri contentUri = transferDBBase2.getContentUri();
        TransferState transferState2 = TransferState.IN_PROGRESS;
        TransferState transferState3 = TransferState.PENDING_PAUSE;
        TransferState transferState4 = TransferState.RESUMED_WAITING;
        TransferState transferState5 = TransferState.WAITING;
        return transferDBBase2.update(contentUri, contentValues, "state in (?,?,?,?)", new String[]{"IN_PROGRESS", "PENDING_PAUSE", "RESUMED_WAITING", "WAITING"});
    }

    public int updateBytesTotalForDownload(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_BYTES_TOTAL, Long.valueOf(j));
        return transferDBBase.update(getRecordUri(i), contentValues, null, null);
    }

    public int updateBytesTransferred(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_BYTES_CURRENT, Long.valueOf(j));
        return transferDBBase.update(getRecordUri(i), contentValues, null, null);
    }

    public int updateETag(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_ETAG, str);
        return transferDBBase.update(getRecordUri(i), contentValues, null, null);
    }

    public int updateMultipartId(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_MULTIPART_ID, str);
        return transferDBBase.update(getRecordUri(i), contentValues, null, null);
    }

    public int updateNetworkConnected() {
        ContentValues contentValues = new ContentValues();
        TransferState transferState = TransferState.RESUMED_WAITING;
        contentValues.put(TransferTable.COLUMN_STATE, "RESUMED_WAITING");
        TransferDBBase transferDBBase2 = transferDBBase;
        Uri contentUri = transferDBBase2.getContentUri();
        TransferState transferState2 = TransferState.PENDING_NETWORK_DISCONNECT;
        TransferState transferState3 = TransferState.WAITING_FOR_NETWORK;
        return transferDBBase2.update(contentUri, contentValues, "state in (?,?)", new String[]{"PENDING_NETWORK_DISCONNECT", "WAITING_FOR_NETWORK"});
    }

    public int updateNetworkDisconnected() {
        ContentValues contentValues = new ContentValues();
        TransferState transferState = TransferState.PENDING_NETWORK_DISCONNECT;
        contentValues.put(TransferTable.COLUMN_STATE, "PENDING_NETWORK_DISCONNECT");
        TransferDBBase transferDBBase2 = transferDBBase;
        Uri contentUri = transferDBBase2.getContentUri();
        TransferState transferState2 = TransferState.IN_PROGRESS;
        TransferState transferState3 = TransferState.RESUMED_WAITING;
        TransferState transferState4 = TransferState.WAITING;
        return transferDBBase2.update(contentUri, contentValues, "state in (?,?,?)", new String[]{"IN_PROGRESS", "RESUMED_WAITING", "WAITING"});
    }

    public int updateState(int i, TransferState transferState) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_STATE, transferState.toString());
        if (!TransferState.FAILED.equals(transferState)) {
            return transferDBBase.update(getRecordUri(i), contentValues, null, null);
        }
        TransferDBBase transferDBBase2 = transferDBBase;
        Uri recordUri = getRecordUri(i);
        TransferState transferState2 = TransferState.COMPLETED;
        TransferState transferState3 = TransferState.PENDING_NETWORK_DISCONNECT;
        TransferState transferState4 = TransferState.PAUSED;
        TransferState transferState5 = TransferState.CANCELED;
        TransferState transferState6 = TransferState.WAITING_FOR_NETWORK;
        return transferDBBase2.update(recordUri, contentValues, "state not in (?,?,?,?,?) ", new String[]{"COMPLETED", "PENDING_NETWORK_DISCONNECT", "PAUSED", "CANCELED", "WAITING_FOR_NETWORK"});
    }

    public int updateStateAndNotifyUpdate(int i, TransferState transferState) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_STATE, transferState.toString());
        TransferDBBase transferDBBase2 = transferDBBase;
        return transferDBBase2.update(transferDBBase2.getContentUri(), contentValues, a.a("_id=", i), null);
    }

    public int updateTransferRecord(TransferRecord transferRecord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.COLUMN_ID, Integer.valueOf(transferRecord.id));
        contentValues.put(TransferTable.COLUMN_STATE, transferRecord.state.toString());
        contentValues.put(TransferTable.COLUMN_BYTES_TOTAL, Long.valueOf(transferRecord.bytesTotal));
        contentValues.put(TransferTable.COLUMN_BYTES_CURRENT, Long.valueOf(transferRecord.bytesCurrent));
        return transferDBBase.update(getRecordUri(transferRecord.id), contentValues, null, null);
    }
}
