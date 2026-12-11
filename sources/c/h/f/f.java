package c.h.f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor<?> f1000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f1001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f1002e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        f1000c = constructor;
        f999b = cls;
        f1001d = method2;
        f1002e = method;
    }

    public static Typeface a(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f999b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f1002e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f1001d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // c.h.f.j
    public Typeface a(Context context, CancellationSignal cancellationSignal, c.h.i.b.f[] fVarArr, int i) {
        Object objNewInstance;
        try {
            objNewInstance = f1000c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        c.e.j jVar = new c.e.j();
        for (c.h.i.b.f fVar : fVarArr) {
            Uri uri = fVar.a;
            ByteBuffer byteBufferA = (ByteBuffer) jVar.get(uri);
            if (byteBufferA == null) {
                byteBufferA = b.a.a.a.a.a(context, cancellationSignal, uri);
                jVar.put(uri, byteBufferA);
            }
            if (byteBufferA == null || !a(objNewInstance, byteBufferA, fVar.f1025b, fVar.f1026c, fVar.f1027d)) {
                return null;
            }
        }
        Typeface typefaceA = a(objNewInstance);
        if (typefaceA == null) {
            return null;
        }
        return Typeface.create(typefaceA, i);
    }

    @Override // c.h.f.j
    public Typeface a(Context context, c.h.e.c.c cVar, Resources resources, int i) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f1000c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (c.h.e.c.d dVar : cVar.a) {
            int i2 = dVar.f;
            File fileA = b.a.a.a.a.a(context);
            if (fileA == null) {
                map = null;
            } else {
                try {
                    if (b.a.a.a.a.a(fileA, resources, i2)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileA);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused2) {
                                }
                                throw th;
                            }
                        } catch (IOException unused3) {
                            map = null;
                        }
                        fileA.delete();
                    } else {
                        fileA.delete();
                        map = null;
                    }
                } catch (Throwable th2) {
                    fileA.delete();
                    throw th2;
                }
            }
            if (map == null || !a(objNewInstance, map, dVar.f979e, dVar.f976b, dVar.f977c)) {
                return null;
            }
        }
        return a(objNewInstance);
    }
}
