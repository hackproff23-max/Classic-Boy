package d.c.a.q0;

import android.util.Log;
import d.c.a.v0.q1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2585c;
    public int g;
    public int h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l;
    public int m = 0;
    public a n = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<c> f2586d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<b> f2587e = new ArrayList<>();
    public ArrayList<Integer> f = new ArrayList<>();

    public interface a {
    }

    public class b {
        public File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2588b;

        public b(e eVar, File file, String str) {
            this.a = file;
            this.f2588b = str;
        }
    }

    public class c {
        public String[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f2589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f2590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String[] f2592e;
        public String f;

        public c(e eVar, String[] strArr, String[] strArr2, long j, int i, String[] strArr3, String str) {
            this.a = strArr;
            this.f2589b = strArr2;
            this.f2590c = j;
            this.f2591d = i;
            this.f2592e = strArr3;
            this.f = str;
        }
    }

    public e(int i, int i2, boolean z, int i3, boolean z2, boolean z3, String str, String str2, String str3) {
        this.a = str;
        this.f2584b = str2;
        this.f2585c = i;
        this.g = i2;
        this.i = z;
        this.h = i3;
        this.k = z2;
        this.l = z3;
        this.j = str3;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0162  */
    /* JADX WARN: Code duplicated, block: B:161:0x021f  */
    /* JADX WARN: Code duplicated, block: B:194:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean a(File file, boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList<b> arrayList;
        b bVar;
        int i;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        boolean z6;
        String str;
        boolean z7;
        boolean z8;
        boolean z9;
        if (this.f2586d.isEmpty()) {
            return false;
        }
        if (file.isDirectory() && z) {
            boolean z10 = false;
            for (File file2 : file.listFiles()) {
                if (a(file2, false)) {
                    z10 = true;
                }
            }
            return z10;
        }
        if (this.i && !file.getName().toLowerCase().endsWith(".zip")) {
            return false;
        }
        file.getAbsolutePath();
        Iterator<c> it = this.f2586d.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            c next = it.next();
            if (this.i) {
                String[] strArr = next.a;
                if (strArr != null) {
                    z6 = false;
                    for (String str2 : strArr) {
                        if (q1.a(str2, file.getName().toLowerCase(), this.g)) {
                            z6 = true;
                        }
                    }
                    if (!z6) {
                        continue;
                    }
                } else {
                    z6 = false;
                }
                if (next.f2589b != null) {
                    try {
                        ZipFile zipFile = new ZipFile(file);
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                        z7 = false;
                        ZipEntry zipEntry = null;
                        while (enumerationEntries.hasMoreElements()) {
                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                            if (zipEntryNextElement != null && !zipEntryNextElement.isDirectory()) {
                                for (String str3 : next.f2589b) {
                                    if (q1.a(str3, zipEntryNextElement.getName().toLowerCase(), this.g)) {
                                        zipEntry = zipEntryNextElement;
                                        z7 = true;
                                        break;
                                    }
                                }
                            }
                            if (z7) {
                                break;
                            }
                        }
                        if (z7) {
                            if (next.f2590c != 0 && zipEntry != null) {
                                z8 = zipEntry.getSize() == next.f2590c;
                                it = it;
                                it = it;
                            }
                            if (next.f2592e == null || zipEntry == null) {
                                z9 = false;
                            } else {
                                String[] strArr2 = next.f2592e;
                                int length = strArr2.length;
                                int i2 = 0;
                                String strA = null;
                                int i3 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        z9 = false;
                                        break;
                                    }
                                    String str4 = strArr2[i2];
                                    if (i3 != next.f2591d) {
                                        i3 = next.f2591d;
                                        byte[] bArr = new byte[i3];
                                        if (q1.a(zipFile, zipEntry, bArr) != 0) {
                                            strA = q1.a(bArr);
                                        }
                                    }
                                    if (strA != null && str4.equalsIgnoreCase(strA)) {
                                        z9 = true;
                                        break;
                                    }
                                    i2++;
                                }
                                if (!z9) {
                                }
                                it = it;
                                it = it;
                            }
                            zipFile.close();
                        }
                        zipFile.close();
                    } catch (ZipException e2) {
                        e = e2;
                        str = "ZipException in method unzipAll";
                        Log.e("Utility", str, e);
                    } catch (IOException e3) {
                        e = e3;
                        str = "IOException in method unzipAll";
                        Log.e("Utility", str, e);
                    } catch (Exception e4) {
                        e = e4;
                        str = "Unzip error";
                        Log.e("Utility", str, e);
                    }
                    it = it;
                    it = it;
                } else {
                    z8 = false;
                    z9 = false;
                    z7 = false;
                }
                if (z6 || z7 || z8 || z9) {
                    arrayList = this.f2587e;
                    bVar = new b(this, file, next.f);
                    arrayList.add(bVar);
                    z2 = true;
                    break;
                }
                it = it;
                it = it;
            } else {
                String[] strArr3 = next.f2589b;
                if (strArr3 != null) {
                    z3 = false;
                    for (String str5 : strArr3) {
                        if (q1.a(str5, file.getName().toLowerCase(), this.g)) {
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        it = it;
                    }
                    it = it;
                } else {
                    z3 = false;
                }
                if (next.f2590c != 0) {
                    boolean z11 = file.length() == next.f2590c;
                    if (z11) {
                        z4 = z11;
                    } else {
                        it = it;
                    }
                    it = it;
                } else {
                    z4 = false;
                }
                String[] strArr4 = next.f2592e;
                if (strArr4 != null) {
                    int length2 = strArr4.length;
                    int i4 = 0;
                    int i5 = 0;
                    String strA2 = null;
                    while (true) {
                        if (i5 >= length2) {
                            it = it;
                            z5 = false;
                            break;
                        }
                        String str6 = strArr4[i5];
                        int i6 = next.f2591d;
                        if (i4 != i6) {
                            byte[] bArr2 = new byte[i6];
                            if (!file.exists() || file.isDirectory()) {
                                strArr4 = strArr4;
                                it = it;
                                Log.e("FileUtil", "src error! in method 'readFile'");
                            } else {
                                try {
                                    fileInputStream2 = new FileInputStream(file);
                                    try {
                                        i = fileInputStream2.read(bArr2);
                                        try {
                                            fileInputStream2.close();
                                        } catch (IOException unused) {
                                        }
                                        strArr4 = strArr4;
                                        it = it;
                                    } catch (FileNotFoundException e5) {
                                        e = e5;
                                        Log.e("FileUtil", "FileNotFoundException in method 'readFile': " + e.getMessage());
                                        if (fileInputStream2 != null) {
                                            try {
                                                fileInputStream2.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        i = 0;
                                    } catch (IOException e6) {
                                        e = e6;
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            it = it;
                                            sb.append("IOException in method 'readFile': ");
                                            sb.append(e.getMessage());
                                            Log.e("FileUtil", sb.toString());
                                            if (fileInputStream2 != null) {
                                                fileInputStream2.close();
                                            }
                                            i = 0;
                                        } catch (Throwable th) {
                                            th = th;
                                            fileInputStream = fileInputStream2;
                                            fileInputStream2 = fileInputStream;
                                            if (fileInputStream2 != null) {
                                                try {
                                                    fileInputStream2.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileInputStream2 != null) {
                                            fileInputStream2.close();
                                        }
                                        throw th;
                                    }
                                } catch (FileNotFoundException e7) {
                                    e = e7;
                                    fileInputStream2 = null;
                                } catch (IOException e8) {
                                    e = e8;
                                    fileInputStream2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileInputStream = null;
                                    fileInputStream2 = fileInputStream;
                                    if (fileInputStream2 != null) {
                                        fileInputStream2.close();
                                    }
                                    throw th;
                                }
                                if (i != 0) {
                                    strA2 = q1.a(bArr2);
                                }
                                i4 = i6;
                            }
                            i = 0;
                            if (i != 0) {
                                strA2 = q1.a(bArr2);
                            }
                            i4 = i6;
                        } else {
                            strArr4 = strArr4;
                            it = it;
                        }
                        if (strA2 != null && str6.equalsIgnoreCase(strA2)) {
                            z5 = true;
                            break;
                        }
                        i5++;
                        strArr4 = strArr4;
                        it = it;
                    }
                    if (z5) {
                    }
                    it = it;
                } else {
                    it = it;
                    z5 = false;
                }
                if (z3 || z4 || z5) {
                    arrayList = this.f2587e;
                    bVar = new b(this, file, next.f);
                    arrayList.add(bVar);
                    z2 = true;
                    break;
                }
                it = it;
            }
        }
        if (z2 && z) {
            for (File file3 : file.getParentFile().listFiles()) {
                if (!file3.getName().equals(file.getName())) {
                    a(file3, false);
                }
            }
        }
        return z2;
    }
}
