package com.amazonaws.internal.keyvaluestore;

/* JADX INFO: loaded from: classes.dex */
public class KeyNotFoundException extends Exception {
    public static final long serialVersionUID = 1;

    public KeyNotFoundException(String str) {
        super(str);
    }

    public KeyNotFoundException(String str, Throwable th) {
        super(str, th);
    }

    public KeyNotFoundException(Throwable th) {
        super(th);
    }
}
