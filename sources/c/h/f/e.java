package c.h.f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor<?> f996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f998e;
    public static boolean f;

    public static void a() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f) {
            return;
        }
        f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        f996c = constructor;
        f995b = cls;
        f997d = method2;
        f998e = method;
    }

    public static boolean a(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        a();
        try {
            return ((Boolean) f997d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // c.h.f.j
    public Typeface a(Context context, CancellationSignal cancellationSignal, c.h.i.b.f[] fVarArr, int i) {
        File file;
        if (fVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(a(fVarArr, i).a, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (ErrnoException unused2) {
            }
            if (file != null && file.canRead()) {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceA = super.a(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceA;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused3) {
                }
                throw th2;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    @Override // c.h.f.j
    public Typeface a(Context context, c.h.e.c.c cVar, Resources resources, int i) throws NoSuchMethodException {
        a();
        try {
            Object objNewInstance = f996c.newInstance(new Object[0]);
            for (c.h.e.c.d dVar : cVar.a) {
                File fileA = b.a.a.a.a.a(context);
                if (fileA == null) {
                    return null;
                }
                try {
                    if (!b.a.a.a.a.a(fileA, resources, dVar.f)) {
                        fileA.delete();
                        return null;
                    }
                    boolean zA = a(objNewInstance, fileA.getPath(), dVar.f976b, dVar.f977c);
                    fileA.delete();
                    if (!zA) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    fileA.delete();
                    return null;
                } catch (Throwable th) {
                    fileA.delete();
                    throw th;
                }
            }
            a();
            try {
                Object objNewInstance2 = Array.newInstance(f995b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f998e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }
}
