package c.h.f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public ConcurrentHashMap<Long, c.h.e.c.c> a = new ConcurrentHashMap<>();

    public static long a(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        } catch (NoSuchFieldException e3) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e3);
            return 0L;
        }
    }

    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        File fileA = b.a.a.a.a.a(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (b.a.a.a.a.a(fileA, resources, i)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    public Typeface a(Context context, CancellationSignal cancellationSignal, c.h.i.b.f[] fVarArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (fVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(a(fVarArr, i).a);
            try {
                Typeface typefaceA = a(context, inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return typefaceA;
            } catch (IOException unused2) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface a(Context context, c.h.e.c.c cVar, Resources resources, int i) {
        c.h.e.c.d[] dVarArr = cVar.a;
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        int i3 = Integer.MAX_VALUE;
        c.h.e.c.d dVar = null;
        for (c.h.e.c.d dVar2 : dVarArr) {
            int iAbs = (Math.abs(dVar2.f976b - i2) * 2) + (dVar2.f977c == z ? 0 : 1);
            if (dVar == null || i3 > iAbs) {
                dVar = dVar2;
                i3 = iAbs;
            }
        }
        if (dVar == null) {
            return null;
        }
        Typeface typefaceA = d.a(context, resources, dVar.f, dVar.a, i);
        long jA = a(typefaceA);
        if (jA != 0) {
            this.a.put(Long.valueOf(jA), cVar);
        }
        return typefaceA;
    }

    public Typeface a(Context context, InputStream inputStream) {
        File fileA = b.a.a.a.a.a(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (b.a.a.a.a.a(fileA, inputStream)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    public c.h.i.b.f a(c.h.i.b.f[] fVarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        c.h.i.b.f fVar = null;
        int i3 = Integer.MAX_VALUE;
        for (c.h.i.b.f fVar2 : fVarArr) {
            int iAbs = (Math.abs(fVar2.f1026c - i2) * 2) + (fVar2.f1027d == z ? 0 : 1);
            if (fVar == null || i3 > iAbs) {
                fVar = fVar2;
                i3 = iAbs;
            }
        }
        return fVar;
    }
}
