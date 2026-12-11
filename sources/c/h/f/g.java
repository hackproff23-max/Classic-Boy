package c.h.f;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {
    public final Class<?> g;
    public final Constructor<?> h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;

    public g() throws NoSuchMethodException {
        Method methodC;
        Method method;
        Constructor<?> constructor;
        Method methodA;
        Method methodB;
        Method method2;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(new Class[0]);
            methodA = a(cls2);
            methodB = b(cls2);
            method2 = cls2.getMethod("freeze", new Class[0]);
            method = cls2.getMethod("abortCreation", new Class[0]);
            methodC = c(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            StringBuilder sbA = d.a.a.a.a.a("Unable to collect necessary methods for class ");
            sbA.append(e2.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", sbA.toString(), e2);
            methodC = null;
            method = null;
            constructor = null;
            methodA = null;
            methodB = null;
            method2 = null;
        }
        this.g = cls;
        this.h = constructor;
        this.i = methodA;
        this.j = methodB;
        this.k = method2;
        this.l = method;
        this.m = methodC;
    }

    private Object c() {
        try {
            return this.h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // c.h.f.j
    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        if (!b()) {
            return super.a(context, resources, i, str, i2);
        }
        Object objC = c();
        if (objC == null) {
            return null;
        }
        if (!a(context, objC, str, 0, -1, -1, null)) {
            a(objC);
            return null;
        }
        if (c(objC)) {
            return b(objC);
        }
        return null;
    }

    @Override // c.h.f.e, c.h.f.j
    public Typeface a(Context context, CancellationSignal cancellationSignal, c.h.i.b.f[] fVarArr, int i) {
        Typeface typefaceB;
        boolean zBooleanValue;
        if (fVarArr.length < 1) {
            return null;
        }
        if (!b()) {
            c.h.i.b.f fVarA = a(fVarArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fVarA.a, "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fVarA.f1026c).setItalic(fVarA.f1027d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapA = c.h.i.b.a(context, fVarArr, cancellationSignal);
        Object objC = c();
        if (objC == null) {
            return null;
        }
        boolean z = false;
        for (c.h.i.b.f fVar : fVarArr) {
            ByteBuffer byteBuffer = mapA.get(fVar.a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.j.invoke(objC, byteBuffer, Integer.valueOf(fVar.f1025b), null, Integer.valueOf(fVar.f1026c), Integer.valueOf(fVar.f1027d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    a(objC);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            a(objC);
            return null;
        }
        if (c(objC) && (typefaceB = b(objC)) != null) {
            return Typeface.create(typefaceB, i);
        }
        return null;
    }

    @Override // c.h.f.e, c.h.f.j
    public Typeface a(Context context, c.h.e.c.c cVar, Resources resources, int i) {
        if (!b()) {
            return super.a(context, cVar, resources, i);
        }
        Object objC = c();
        if (objC == null) {
            return null;
        }
        for (c.h.e.c.d dVar : cVar.a) {
            if (!a(context, objC, dVar.a, dVar.f979e, dVar.f976b, dVar.f977c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.f978d))) {
                a(objC);
                return null;
            }
        }
        if (c(objC)) {
            return b(objC);
        }
        return null;
    }

    public Method a(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void a(Object obj) {
        try {
            this.l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean a(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.i.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface b(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method b(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final boolean b() {
        if (this.i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.i != null;
    }

    public Method c(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public final boolean c(Object obj) {
        try {
            return ((Boolean) this.k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }
}
