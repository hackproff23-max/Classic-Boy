package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.services.s3.internal.InputSubstream;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.SSECustomerKey;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UploadPartRequestFactory {
    public final String bucketName;
    public final File file;
    public final String key;
    public final long optimalPartSize;
    public final PutObjectRequest putObjectRequest;
    public long remainingBytes;
    public SSECustomerKey sseCustomerKey;
    public final String uploadId;
    public int partNumber = 1;
    public long offset = 0;

    public UploadPartRequestFactory(PutObjectRequest putObjectRequest, String str, long j) {
        this.putObjectRequest = putObjectRequest;
        this.uploadId = str;
        this.optimalPartSize = j;
        this.bucketName = putObjectRequest.getBucketName();
        this.key = putObjectRequest.getKey();
        this.file = TransferManagerUtils.getRequestFile(putObjectRequest);
        this.remainingBytes = TransferManagerUtils.getContentLength(putObjectRequest);
        this.sseCustomerKey = putObjectRequest.getSSECustomerKey();
    }

    public synchronized UploadPartRequest getNextUploadPartRequest() {
        UploadPartRequest uploadPartRequestWithPartNumber;
        UploadPartRequest uploadPartRequestWithPartSize;
        long jMin = Math.min(this.optimalPartSize, this.remainingBytes);
        boolean z = this.remainingBytes - jMin <= 0;
        if (this.putObjectRequest.getInputStream() != null) {
            UploadPartRequest uploadPartRequestWithInputStream = new UploadPartRequest().withBucketName(this.bucketName).withKey(this.key).withUploadId(this.uploadId).withInputStream(new InputSubstream(this.putObjectRequest.getInputStream(), 0L, jMin, z));
            int i = this.partNumber;
            this.partNumber = i + 1;
            uploadPartRequestWithPartNumber = uploadPartRequestWithInputStream.withPartNumber(i);
        } else {
            UploadPartRequest uploadPartRequestWithFileOffset = new UploadPartRequest().withBucketName(this.bucketName).withKey(this.key).withUploadId(this.uploadId).withFile(this.file).withFileOffset(this.offset);
            int i2 = this.partNumber;
            this.partNumber = i2 + 1;
            uploadPartRequestWithPartNumber = uploadPartRequestWithFileOffset.withPartNumber(i2);
        }
        uploadPartRequestWithPartSize = uploadPartRequestWithPartNumber.withPartSize(jMin);
        if (this.sseCustomerKey != null) {
            uploadPartRequestWithPartSize.setSSECustomerKey(this.sseCustomerKey);
        }
        this.offset += jMin;
        this.remainingBytes -= jMin;
        uploadPartRequestWithPartSize.setLastPart(z);
        uploadPartRequestWithPartSize.setGeneralProgressListener(this.putObjectRequest.getGeneralProgressListener());
        return uploadPartRequestWithPartSize;
    }

    public synchronized boolean hasMoreRequests() {
        return this.remainingBytes > 0;
    }
}
