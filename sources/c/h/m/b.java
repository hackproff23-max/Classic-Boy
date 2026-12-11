package c.h.m;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    public static final boolean a;

    static {
        a = Build.VERSION.SDK_INT >= 27;
    }
}
