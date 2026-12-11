package c.h.e.c;

import android.content.res.Resources;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f988c;

    /* JADX WARN: Code duplicated, block: B:30:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Resources.Theme theme) {
        synchronized (a) {
            if (!f988c) {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                    f987b = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                }
                f988c = true;
                if (f987b != null) {
                    try {
                        f987b.invoke(theme, new Object[0]);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                        f987b = null;
                    }
                }
            } else if (f987b != null) {
                f987b.invoke(theme, new Object[0]);
            }
            throw th;
        }
    }
}
