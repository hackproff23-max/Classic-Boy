package d.b.a.b.w;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final int a;

    static {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            i = 2;
        } else {
            i = i2 >= 18 ? 1 : 0;
        }
        a = i;
    }
}
