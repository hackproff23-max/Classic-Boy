package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.mobileconnectors.s3.transfermanager.model.UploadResult;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface Upload extends Transfer {
    void abort();

    PersistableUpload pause();

    PauseResult<PersistableUpload> tryPause(boolean z);

    UploadResult waitForUploadResult();
}
