package c.h.j;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f1051b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i < 24) {
                try {
                    f1051b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                    return;
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            }
            return;
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            a = cls.getMethod("getScript", String.class);
            f1051b = cls.getMethod("addLikelySubtags", String.class);
        } catch (Exception e3) {
            a = null;
            f1051b = null;
            Log.w("ICUCompat", e3);
        }
    }

    public static String a(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i >= 21) {
            try {
                return ((Locale) f1051b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException | InvocationTargetException e2) {
                Log.w("ICUCompat", e2);
                return locale.getScript();
            }
        }
        String string = locale.toString();
        try {
            if (f1051b != null) {
                string = (String) f1051b.invoke(null, string);
            }
        } catch (IllegalAccessException | InvocationTargetException e3) {
            Log.w("ICUCompat", e3);
        }
        if (string == null) {
            return null;
        }
        try {
            if (a != null) {
                return (String) a.invoke(null, string);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e4) {
            Log.w("ICUCompat", e4);
            return null;
        }
    }
}
