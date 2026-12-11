package c.q;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Set<File> a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f1344b;

    /* JADX INFO: renamed from: c.q.a$a, reason: collision with other inner class name */
    public static final class C0040a {
        public final InterfaceC0041a a;

        /* JADX INFO: renamed from: c.q.a$a$a, reason: collision with other inner class name */
        public interface InterfaceC0041a {
            Object a(File file, DexFile dexFile);
        }

        /* JADX INFO: renamed from: c.q.a$a$b */
        public static class b implements InterfaceC0041a {
            public final Constructor<?> a;

            public b(Class<?> cls) throws NoSuchMethodException {
                Constructor<?> constructor = cls.getConstructor(File.class, ZipFile.class, DexFile.class);
                this.a = constructor;
                constructor.setAccessible(true);
            }

            @Override // c.q.a.C0040a.InterfaceC0041a
            public Object a(File file, DexFile dexFile) {
                return this.a.newInstance(file, new ZipFile(file), dexFile);
            }
        }

        /* JADX INFO: renamed from: c.q.a$a$c */
        public static class c implements InterfaceC0041a {
            public final Constructor<?> a;

            public c(Class<?> cls) throws NoSuchMethodException {
                Constructor<?> constructor = cls.getConstructor(File.class, File.class, DexFile.class);
                this.a = constructor;
                constructor.setAccessible(true);
            }

            @Override // c.q.a.C0040a.InterfaceC0041a
            public Object a(File file, DexFile dexFile) {
                return this.a.newInstance(file, file, dexFile);
            }
        }

        /* JADX INFO: renamed from: c.q.a$a$d */
        public static class d implements InterfaceC0041a {
            public final Constructor<?> a;

            public d(Class<?> cls) throws NoSuchMethodException {
                Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                this.a = constructor;
                constructor.setAccessible(true);
            }

            @Override // c.q.a.C0040a.InterfaceC0041a
            public Object a(File file, DexFile dexFile) {
                return this.a.newInstance(file, Boolean.FALSE, file, dexFile);
            }
        }

        public C0040a() throws ClassNotFoundException {
            InterfaceC0041a dVar;
            Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
            try {
                try {
                    dVar = new b(cls);
                } catch (NoSuchMethodException unused) {
                    dVar = new c(cls);
                }
            } catch (NoSuchMethodException unused2) {
                dVar = new d(cls);
            }
            this.a = dVar;
        }
    }

    public static final class b {
        public static e a(RandomAccessFile randomAccessFile) throws IOException {
            long length = randomAccessFile.length() - 22;
            if (length < 0) {
                StringBuilder sbA = d.a.a.a.a.a("File too short to be a zip file: ");
                sbA.append(randomAccessFile.length());
                throw new ZipException(sbA.toString());
            }
            long j = length - 65536;
            long j2 = j >= 0 ? j : 0L;
            int iReverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(length);
                if (randomAccessFile.readInt() == iReverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    e eVar = new e();
                    eVar.f1350b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    eVar.a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    return eVar;
                }
                length--;
            } while (length >= j2);
            throw new ZipException("End Of Central Directory signature not found");
        }
    }

    static {
        String property = System.getProperty("java.vm.version");
        boolean z = false;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, InstructionFileId.DOT);
            String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (strNextToken != null && strNextToken2 != null) {
                try {
                    int i = Integer.parseInt(strNextToken);
                    int i2 = Integer.parseInt(strNextToken2);
                    if (i > 2 || (i == 2 && i2 >= 1)) {
                        z = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder sbA = d.a.a.a.a.a("VM with version ", property);
        sbA.append(z ? " has multidex support" : " does not have multidex support");
        Log.i("MultiDex", sbA.toString());
        f1344b = z;
    }

    public static Field a(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    public static /* synthetic */ Method a(Object obj, String str, Class[] clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    public static void a(Context context) {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            StringBuilder sbA = d.a.a.a.a.a("Clearing old secondary dex dir (");
            sbA.append(file.getPath());
            sbA.append(").");
            Log.i("MultiDex", sbA.toString());
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                StringBuilder sbA2 = d.a.a.a.a.a("Failed to list secondary dex dir content (");
                sbA2.append(file.getPath());
                sbA2.append(").");
                Log.w("MultiDex", sbA2.toString());
                return;
            }
            for (File file2 : fileArrListFiles) {
                StringBuilder sbA3 = d.a.a.a.a.a("Trying to delete old file ");
                sbA3.append(file2.getPath());
                sbA3.append(" of size ");
                sbA3.append(file2.length());
                Log.i("MultiDex", sbA3.toString());
                if (file2.delete()) {
                    StringBuilder sbA4 = d.a.a.a.a.a("Deleted old file ");
                    sbA4.append(file2.getPath());
                    Log.i("MultiDex", sbA4.toString());
                } else {
                    StringBuilder sbA5 = d.a.a.a.a.a("Failed to delete old file ");
                    sbA5.append(file2.getPath());
                    Log.w("MultiDex", sbA5.toString());
                }
            }
            if (file.delete()) {
                StringBuilder sbA6 = d.a.a.a.a.a("Deleted old secondary dex dir ");
                sbA6.append(file.getPath());
                Log.i("MultiDex", sbA6.toString());
            } else {
                StringBuilder sbA7 = d.a.a.a.a.a("Failed to delete secondary dex dir ");
                sbA7.append(file.getPath());
                Log.w("MultiDex", sbA7.toString());
            }
        }
    }

    public static void a(Context context, File file, File file2, String str, String str2, boolean z) {
        ClassLoader classLoader;
        synchronized (a) {
            if (a.contains(file)) {
                return;
            }
            a.add(file);
            if (Build.VERSION.SDK_INT > 20) {
                Log.w("MultiDex", "MultiDex is not guaranteed to work in SDK version " + Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");
            }
            IOException e2 = null;
            try {
                classLoader = context.getClassLoader();
                if (!(classLoader instanceof BaseDexClassLoader)) {
                    Log.e("MultiDex", "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
                    classLoader = null;
                }
            } catch (RuntimeException e3) {
                Log.w("MultiDex", "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e3);
            }
            if (classLoader == null) {
                return;
            }
            try {
                a(context);
            } catch (Throwable th) {
                Log.w("MultiDex", "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.", th);
            }
            File file3 = new File(file2, "code_cache");
            try {
                a(file3);
            } catch (IOException unused) {
                file3 = new File(context.getFilesDir(), "code_cache");
                a(file3);
            }
            File file4 = new File(file3, str);
            a(file4);
            d dVar = new d(file, file4);
            try {
                try {
                    a(classLoader, file4, dVar.a(context, str2, false));
                } catch (IOException e4) {
                    if (!z) {
                        throw e4;
                    }
                    Log.w("MultiDex", "Failed to install extracted secondary dex files, retrying with forced extraction", e4);
                    a(classLoader, file4, dVar.a(context, str2, true));
                }
                try {
                    dVar.close();
                } catch (IOException e5) {
                    e2 = e5;
                }
                if (e2 != null) {
                    throw e2;
                }
            } catch (Throwable th2) {
                try {
                    dVar.close();
                } catch (IOException unused2) {
                }
                throw th2;
            }
        }
    }

    public static void a(File file) throws IOException {
        String string;
        file.mkdir();
        if (file.isDirectory()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            StringBuilder sbA = d.a.a.a.a.a("Failed to create dir ");
            sbA.append(file.getPath());
            sbA.append(". Parent file is null.");
            string = sbA.toString();
        } else {
            StringBuilder sbA2 = d.a.a.a.a.a("Failed to create dir ");
            sbA2.append(file.getPath());
            sbA2.append(". parent file is a dir ");
            sbA2.append(parentFile.isDirectory());
            sbA2.append(", a file ");
            sbA2.append(parentFile.isFile());
            sbA2.append(", exists ");
            sbA2.append(parentFile.exists());
            sbA2.append(", readable ");
            sbA2.append(parentFile.canRead());
            sbA2.append(", writable ");
            sbA2.append(parentFile.canWrite());
            string = sbA2.toString();
        }
        Log.e("MultiDex", string);
        StringBuilder sbA3 = d.a.a.a.a.a("Failed to create directory ");
        sbA3.append(file.getPath());
        throw new IOException(sbA3.toString());
    }

    public static void a(ClassLoader classLoader, File file, List<? extends File> list) throws IllegalAccessException, NoSuchFieldException, IOException {
        IOException[] iOExceptionArr;
        if (list.isEmpty()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Object obj = a(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            a(obj, "dexElements", (Object[]) a(obj, "makeDexElements", new Class[]{ArrayList.class, File.class, ArrayList.class}).invoke(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Log.w("MultiDex", "Exception in makeDexElement", (IOException) it.next());
                }
                Field fieldA = a(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) fieldA.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                fieldA.set(obj, iOExceptionArr);
                IOException iOException = new IOException("I/O exception during makeDexElement");
                iOException.initCause((Throwable) arrayList.get(0));
                throw iOException;
            }
            return;
        }
        Object obj2 = a(classLoader, "pathList").get(classLoader);
        C0040a c0040a = new C0040a();
        int size = list.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            File file2 = list.get(i);
            C0040a.InterfaceC0041a interfaceC0041a = c0040a.a;
            String path = file2.getPath();
            File parentFile = file2.getParentFile();
            String name = file2.getName();
            objArr[i] = interfaceC0041a.a(file2, DexFile.loadDex(path, new File(parentFile, name.substring(0, name.length() - 4) + ".dex").getPath(), 0));
        }
        try {
            a(obj2, "dexElements", objArr);
        } catch (NoSuchFieldException e2) {
            Log.w("MultiDex", "Failed find field 'dexElements' attempting 'pathElements'", e2);
            a(obj2, "pathElements", objArr);
        }
    }

    public static /* synthetic */ void a(Object obj, String str, Object[] objArr) throws IllegalAccessException, NoSuchFieldException {
        Field fieldA = a(obj, str);
        Object[] objArr2 = (Object[]) fieldA.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldA.set(obj, objArr3);
    }

    public static void b(Context context) {
        ApplicationInfo applicationInfo;
        String str;
        Log.i("MultiDex", "Installing application");
        if (f1344b) {
            str = "VM has multidex support, MultiDex support library is disabled.";
        } else {
            try {
                try {
                    applicationInfo = context.getApplicationInfo();
                } catch (RuntimeException e2) {
                    Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e2);
                    applicationInfo = null;
                }
                if (applicationInfo == null) {
                    Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                } else {
                    a(context, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir), "secondary-dexes", "", true);
                    str = "install done";
                }
            } catch (Exception e3) {
                Log.e("MultiDex", "MultiDex installation failure", e3);
                StringBuilder sbA = d.a.a.a.a.a("MultiDex installation failed (");
                sbA.append(e3.getMessage());
                sbA.append(").");
                throw new RuntimeException(sbA.toString());
            }
        }
        Log.i("MultiDex", str);
    }
}
