package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.mobileconnectors.s3.transfermanager.model.CopyResult;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface Copy extends Transfer {
    CopyResult waitForCopyResult();
}
