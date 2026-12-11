package com.amazonaws.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CRC32MismatchException extends IOException {
    public static final long serialVersionUID = 1;

    public CRC32MismatchException(String str) {
        super(str);
    }

    public CRC32MismatchException(String str, Throwable th) {
        super(str, th);
    }
}
