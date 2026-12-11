package c.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.amazonaws.util.RuntimeHttpUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f1345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f1347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RandomAccessFile f1348e;
    public final FileChannel f;
    public final FileLock g;

    public static class a extends File {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1349b;

        public a(File file, String str) {
            super(file, str);
            this.f1349b = -1L;
        }
    }

    public d(File file, File file2) {
        StringBuilder sbA = d.a.a.a.a.a("MultiDexExtractor(");
        sbA.append(file.getPath());
        sbA.append(RuntimeHttpUtils.COMMA);
        sbA.append(file2.getPath());
        sbA.append(")");
        Log.i("MultiDex", sbA.toString());
        this.f1345b = file;
        this.f1347d = file2;
        this.f1346c = b(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f1348e = randomAccessFile;
        try {
            this.f = randomAccessFile.getChannel();
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.g = this.f.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                a(this.f);
                throw e;
            } catch (Error e3) {
                e = e3;
                a(this.f);
                throw e;
            } catch (RuntimeException e4) {
                e = e4;
                a(this.f);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e5) {
            a(this.f1348e);
            throw e5;
        }
    }

    public static long a(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    public static void a(Context context, String str, long j, long j2, List<a> list) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong(str + "timestamp", j);
        editorEdit.putLong(d.a.a.a.a.a(new StringBuilder(), str, "crc"), j2);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (a aVar : list) {
            editorEdit.putLong(str + "dex.crc." + i, aVar.f1349b);
            editorEdit.putLong(str + "dex.time." + i, aVar.lastModified());
            i++;
        }
        editorEdit.commit();
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            Log.w("MultiDex", "Failed to close resource", e2);
        }
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(d.a.a.a.a.b("tmp-", str), ".zip", file.getParentFile());
        StringBuilder sbA = d.a.a.a.a.a("Extracting ");
        sbA.append(fileCreateTempFile.getPath());
        Log.i("MultiDex", sbA.toString());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    a(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            a(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    public static long b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            e eVarA = c.q.a.b.a(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = eVarA.f1350b;
            randomAccessFile.seek(eVarA.a);
            int iMin = (int) Math.min(16384L, j);
            byte[] bArr = new byte[16384];
            while (true) {
                int i = randomAccessFile.read(bArr, 0, iMin);
                if (i == -1) {
                    break;
                }
                crc32.update(bArr, 0, i);
                j -= (long) i;
                if (j == 0) {
                    break;
                }
                iMin = (int) Math.min(16384L, j);
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public final List<a> a() {
        String str = this.f1345b.getName() + ".classes";
        File[] fileArrListFiles = this.f1347d.listFiles(new c(this));
        if (fileArrListFiles == null) {
            StringBuilder sbA = d.a.a.a.a.a("Failed to list secondary dex dir content (");
            sbA.append(this.f1347d.getPath());
            sbA.append(").");
            Log.w("MultiDex", sbA.toString());
        } else {
            for (File file : fileArrListFiles) {
                StringBuilder sbA2 = d.a.a.a.a.a("Trying to delete old file ");
                sbA2.append(file.getPath());
                sbA2.append(" of size ");
                sbA2.append(file.length());
                Log.i("MultiDex", sbA2.toString());
                if (file.delete()) {
                    StringBuilder sbA3 = d.a.a.a.a.a("Deleted old file ");
                    sbA3.append(file.getPath());
                    Log.i("MultiDex", sbA3.toString());
                } else {
                    StringBuilder sbA4 = d.a.a.a.a.a("Failed to delete old file ");
                    sbA4.append(file.getPath());
                    Log.w("MultiDex", sbA4.toString());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f1345b);
        int i = 2;
        String str2 = "classes2.dex";
        while (true) {
            try {
                ZipEntry entry = zipFile.getEntry(str2);
                if (entry == null) {
                    try {
                        zipFile.close();
                    } catch (IOException e2) {
                        Log.w("MultiDex", "Failed to close resource", e2);
                    }
                    return arrayList;
                }
                a aVar = new a(this.f1347d, str + i + ".zip");
                arrayList.add(aVar);
                Log.i("MultiDex", "Extraction is needed for file " + aVar);
                int i2 = 0;
                boolean z = false;
                while (i2 < 3 && !z) {
                    i2++;
                    a(zipFile, entry, aVar, str);
                    try {
                        aVar.f1349b = b(aVar);
                        z = true;
                    } catch (IOException e3) {
                        Log.w("MultiDex", "Failed to read crc from " + aVar.getAbsolutePath(), e3);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(aVar.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(aVar.length());
                    sb.append(" - crc: ");
                    sb.append(aVar.f1349b);
                    Log.i("MultiDex", sb.toString());
                    if (!z) {
                        aVar.delete();
                        if (aVar.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + aVar.getPath() + "'");
                        }
                    }
                }
                if (!z) {
                    throw new IOException("Could not create zip file " + aVar.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
                i++;
                str2 = "classes" + i + ".dex";
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (IOException e4) {
                    Log.w("MultiDex", "Failed to close resource", e4);
                }
                throw th;
            }
        }
    }

    public final List<a> a(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f1345b.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i = sharedPreferences.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            a aVar = new a(this.f1347d, str2 + i2 + ".zip");
            if (!aVar.isFile()) {
                StringBuilder sbA = d.a.a.a.a.a("Missing extracted secondary dex file '");
                sbA.append(aVar.getPath());
                sbA.append("'");
                throw new IOException(sbA.toString());
            }
            aVar.f1349b = b(aVar);
            long j = sharedPreferences.getLong(str + "dex.crc." + i2, -1L);
            long j2 = sharedPreferences.getLong(str + "dex.time." + i2, -1L);
            long jLastModified = aVar.lastModified();
            if (j2 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences2 = sharedPreferences;
                if (j == aVar.f1349b) {
                    arrayList.add(aVar);
                    i2++;
                    sharedPreferences = sharedPreferences2;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + aVar + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + jLastModified + ", expected crc: " + j + ", file crc: " + aVar.f1349b);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x007b  */
    /* JADX WARN: Code duplicated, block: B:17:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    public List<? extends File> a(Context context, String str, boolean z) {
        String str2;
        List<a> listA;
        boolean z2;
        StringBuilder sbA = d.a.a.a.a.a("MultiDexExtractor.load(");
        sbA.append(this.f1345b.getPath());
        sbA.append(RuntimeHttpUtils.COMMA);
        sbA.append(z);
        sbA.append(RuntimeHttpUtils.COMMA);
        sbA.append(str);
        sbA.append(")");
        Log.i("MultiDex", sbA.toString());
        if (!this.g.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (z) {
            if (z) {
                str2 = "Forced extraction must be performed.";
            } else {
                str2 = "Detected that extraction must be performed.";
            }
            Log.i("MultiDex", str2);
            List<a> listA2 = a();
            a(context, str, a(this.f1345b), this.f1346c, listA2);
            listA = listA2;
        } else {
            File file = this.f1345b;
            long j = this.f1346c;
            SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
            if (sharedPreferences.getLong(str + "timestamp", -1L) == a(file)) {
                if (sharedPreferences.getLong(str + "crc", -1L) != j) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            if (z2) {
                if (z) {
                    str2 = "Forced extraction must be performed.";
                } else {
                    str2 = "Detected that extraction must be performed.";
                }
                Log.i("MultiDex", str2);
            } else {
                try {
                    listA = a(context, str);
                } catch (IOException e2) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e2);
                    List<a> listA3 = a();
                    a(context, str, a(this.f1345b), this.f1346c, listA3);
                    listA = listA3;
                }
            }
            List<a> listA4 = a();
            a(context, str, a(this.f1345b), this.f1346c, listA4);
            listA = listA4;
        }
        StringBuilder sbA2 = d.a.a.a.a.a("load found ");
        sbA2.append(listA.size());
        sbA2.append(" secondary dex files");
        Log.i("MultiDex", sbA2.toString());
        return listA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.g.release();
        this.f.close();
        this.f1348e.close();
    }
}
