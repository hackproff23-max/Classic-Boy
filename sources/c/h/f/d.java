package c.h.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d {
    public static final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.e.h<String, Typeface> f994b;

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    static {
        j jVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            jVar = new i();
        } else if (i >= 28) {
            jVar = new h();
        } else if (i >= 26) {
            jVar = new g();
        } else if (i >= 24) {
            if (f.f1001d == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (f.f1001d != null) {
                jVar = new f();
            } else if (Build.VERSION.SDK_INT >= 21) {
                jVar = new e();
            } else {
                jVar = new j();
            }
        } else if (Build.VERSION.SDK_INT >= 21) {
            jVar = new e();
        } else {
            jVar = new j();
        }
        a = jVar;
        f994b = new c.e.h<>(16);
    }

    public static Typeface a(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceA = a.a(context, resources, i, str, i2);
        if (typefaceA != null) {
            f994b.a(a(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (Build.VERSION.SDK_INT < 21) {
            j jVar = a;
            if (jVar == null) {
                throw null;
            }
            long jA = j.a(typeface);
            c.h.e.c.c cVar = jA == 0 ? null : jVar.a.get(Long.valueOf(jA));
            Typeface typefaceA = cVar != null ? a.a(context, cVar, context.getResources(), i) : null;
            if (typefaceA != null) {
                return typefaceA;
            }
        }
        return Typeface.create(typeface, i);
    }

    public static Typeface a(Context context, c.h.e.c.b bVar, Resources resources, int i, int i2, c.h.e.c.g gVar, Handler handler, boolean z) {
        Typeface typefaceA;
        if (bVar instanceof c.h.e.c.e) {
            c.h.e.c.e eVar = (c.h.e.c.e) bVar;
            boolean z2 = false;
            if (!z ? gVar == null : eVar.f981c == 0) {
                z2 = true;
            }
            typefaceA = c.h.i.b.a(context, eVar.a, gVar, handler, z2, z ? eVar.f980b : -1, i2);
        } else {
            typefaceA = a.a(context, (c.h.e.c.c) bVar, resources, i2);
            if (gVar != null) {
                if (typefaceA != null) {
                    gVar.a(typefaceA, handler);
                } else {
                    gVar.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f994b.a(a(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static String a(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
