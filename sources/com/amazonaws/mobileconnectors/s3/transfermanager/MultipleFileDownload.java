package com.amazonaws.mobileconnectors.s3.transfermanager;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface MultipleFileDownload extends Transfer {
    void abort();

    String getBucketName();

    String getKeyPrefix();
}
