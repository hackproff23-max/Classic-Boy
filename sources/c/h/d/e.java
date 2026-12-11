package c.h.d;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public final Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j[] f963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j[] f964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f965e;
    public boolean f;
    public final int g;
    public final boolean h;

    @Deprecated
    public int i;
    public CharSequence j;
    public PendingIntent k;

    public e(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        int i2;
        StringBuilder sb;
        IconCompat iconCompatA = i == 0 ? null : IconCompat.a(null, "", i);
        Bundle bundle = new Bundle();
        this.f = true;
        this.f962b = iconCompatA;
        if (iconCompatA != null) {
            int iIntValue = -1;
            if (iconCompatA.a != -1 || (i2 = Build.VERSION.SDK_INT) < 23) {
                iIntValue = iconCompatA.a;
            } else {
                Icon icon = (Icon) iconCompatA.f178b;
                if (i2 >= 28) {
                    iIntValue = icon.getType();
                } else {
                    try {
                        iIntValue = ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("Unable to get icon type ");
                        sb.append(icon);
                        Log.e("IconCompat", sb.toString(), e);
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        sb = new StringBuilder();
                        sb.append("Unable to get icon type ");
                        sb.append(icon);
                        Log.e("IconCompat", sb.toString(), e);
                    } catch (InvocationTargetException e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("Unable to get icon type ");
                        sb.append(icon);
                        Log.e("IconCompat", sb.toString(), e);
                    }
                }
            }
            if (iIntValue == 2) {
                this.i = iconCompatA.a();
            }
        }
        this.j = g.a(charSequence);
        this.k = pendingIntent;
        this.a = bundle;
        this.f963c = null;
        this.f964d = null;
        this.f965e = true;
        this.g = 0;
        this.f = true;
        this.h = false;
    }

    public IconCompat a() {
        int i;
        if (this.f962b == null && (i = this.i) != 0) {
            this.f962b = IconCompat.a(null, "", i);
        }
        return this.f962b;
    }
}
