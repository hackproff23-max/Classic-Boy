package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public enum Throwables {
    ;

    public static final int MAX_RETRY = 1000;

    public static Throwable getRootCause(Throwable th) {
        if (th == null) {
            return th;
        }
        int i = 0;
        Throwable th2 = th;
        while (i < 1000) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                return th2;
            }
            i++;
            th2 = cause;
        }
        Log log = LogFactory.getLog(Throwables.class);
        StringBuilder sbA = a.a("Possible circular reference detected on ");
        sbA.append(th.getClass());
        sbA.append(": [");
        sbA.append(th);
        sbA.append("]");
        log.debug(sbA.toString());
        return th;
    }
}
