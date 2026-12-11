package com.amazonaws.mobileconnectors.s3.transfermanager;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class TransferManagerConfiguration {
    public static final long DEFAULT_MINIMUM_COPY_PART_SIZE = 104857600;
    public static final int DEFAULT_MINIMUM_UPLOAD_PART_SIZE = 5242880;
    public static final long DEFAULT_MULTIPART_COPY_THRESHOLD = 5368709120L;
    public static final long DEFAULT_MULTIPART_UPLOAD_THRESHOLD = 16777216;
    public long minimumUploadPartSize = 5242880;
    public long multipartUploadThreshold = DEFAULT_MULTIPART_UPLOAD_THRESHOLD;
    public long multipartCopyThreshold = DEFAULT_MULTIPART_COPY_THRESHOLD;
    public long multipartCopyPartSize = DEFAULT_MINIMUM_COPY_PART_SIZE;

    public long getMinimumUploadPartSize() {
        return this.minimumUploadPartSize;
    }

    public long getMultipartCopyPartSize() {
        return this.multipartCopyPartSize;
    }

    public long getMultipartCopyThreshold() {
        return this.multipartCopyThreshold;
    }

    public long getMultipartUploadThreshold() {
        return this.multipartUploadThreshold;
    }

    public void setMinimumUploadPartSize(long j) {
        this.minimumUploadPartSize = j;
    }

    public void setMultipartCopyPartSize(long j) {
        this.multipartCopyPartSize = j;
    }

    public void setMultipartCopyThreshold(long j) {
        this.multipartCopyThreshold = j;
    }

    public void setMultipartUploadThreshold(long j) {
        this.multipartUploadThreshold = j;
    }
}
