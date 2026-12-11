package d.c.a.m0;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser;
import com.portableandroid.classicboy.AppClassicboy;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.g;
import d.c.a.v0.q1;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static b k;
    public List<C0093b> a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f2480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f2481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f2482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2483e;
    public a f;
    public a g;
    public a h;
    public a i;
    public a j;

    public static class a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2487e;
        public int f;
        public int g;
        public int h;
        public int i;
        public long j;
        public String k;
        public String l;
        public boolean m;

        public a(String str) {
            this.f2484b = str;
        }
    }

    /* JADX INFO: renamed from: d.c.a.m0.b$b, reason: collision with other inner class name */
    public static class C0093b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f2489c;

        public C0093b(int i, String str, String str2) {
            this.a = i;
            this.f2488b = str;
            this.f2489c = str2;
        }
    }

    public b(Context context) {
        this.f2480b = b(context, "cmdDef0");
        this.f2481c = b(context, "cmdDef1");
        this.f2482d = b(context, "cmdDef2");
        this.f2483e = b(context, "cmdDef3");
        this.f = b(context, "cmdDef4");
        this.g = b(context, "cmdDef5");
        this.h = b(context, "cmdDef6");
        this.i = b(context, "cmdDef7");
        this.j = b(context, "cmdDef8");
    }

    public static /* synthetic */ void a(C0093b c0093b, String str, Context context) {
        if (c0093b.a != 1 || str == null) {
            if (c0093b.a != 2 || str == null) {
                return;
            }
            q1.a(context, str);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setPackage("com.android.vending");
        context.startActivity(intent);
    }

    public static boolean a(Context context, a aVar) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(aVar.f2484b, 0);
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                try {
                    objectOutputStream.writeObject(aVar);
                    objectOutputStream.close();
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            objectOutputStream.close();
                        } catch (Throwable unused) {
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th4;
                }
            }
        } catch (IOException unused3) {
            return false;
        }
    }

    public static a b(Context context, String str) {
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                try {
                    a aVar = (a) objectInputStream.readObject();
                    objectInputStream.close();
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return aVar;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            objectInputStream.close();
                        } catch (Throwable unused) {
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th4;
                }
            }
        } catch (Exception unused3) {
            return null;
        }
    }

    public static b c(Context context) {
        if (k == null) {
            if (context == null) {
                context = AppClassicboy.f1693b;
            }
            k = new b(context);
        }
        return k;
    }

    public final int a(Context context, int i, int i2, boolean z) {
        boolean z2;
        int i3;
        ArrayList<a> arrayList = new ArrayList();
        a aVar = this.f2480b;
        if (aVar != null) {
            arrayList.add(aVar);
        }
        a aVar2 = this.f2481c;
        if (aVar2 != null) {
            arrayList.add(aVar2);
        }
        a aVar3 = this.f2483e;
        if (aVar3 != null) {
            arrayList.add(aVar3);
        }
        a aVar4 = this.f;
        if (aVar4 != null) {
            arrayList.add(aVar4);
        }
        a aVar5 = this.g;
        if (aVar5 != null) {
            arrayList.add(aVar5);
        }
        a aVar6 = this.f2482d;
        if (aVar6 != null) {
            arrayList.add(aVar6);
        }
        a aVar7 = this.h;
        if (aVar7 != null) {
            arrayList.add(aVar7);
        }
        a aVar8 = this.i;
        if (aVar8 != null) {
            arrayList.add(aVar8);
        }
        a aVar9 = this.j;
        if (aVar9 != null) {
            arrayList.add(aVar9);
        }
        for (a aVar10 : arrayList) {
            int i4 = aVar10.f2485c;
            int i5 = aVar10.f2486d;
            if (i5 != 0) {
                int i6 = 16777215 & i5;
                if ((33554432 & i5) == 0 || i6 == i) {
                    if ((67108864 & i5) == 0 || i6 > i) {
                        if ((i5 & 16777216) == 0 || i6 < i) {
                        }
                    }
                }
            }
            int i7 = aVar10.f2487e;
            if (!z || i7 == 0) {
                if (z || i7 == 1) {
                    int i8 = aVar10.f;
                    int i9 = aVar10.i;
                    int i10 = aVar10.h;
                    long j = aVar10.j;
                    String str = aVar10.k;
                    String str2 = aVar10.l;
                    boolean z3 = (i8 & 256) != 0;
                    if (i9 != 0 ? !(i9 != 1 ? i9 != 2 || (System.currentTimeMillis() / 3600000) - (j / 3600000) < ((long) i10) : (System.currentTimeMillis() / 60000) - (j / 60000) < ((long) i10)) : i2 >= i10) {
                        boolean z4 = (i8 & 255) == 0;
                        if (z4 || (i3 = aVar10.g) <= 0 || i3 >= 99) {
                            z2 = true;
                        } else {
                            z2 = true;
                            if (q1.a(1, 99) <= i3) {
                                z4 = true;
                            }
                        }
                        if (z4) {
                            if (!z3) {
                                aVar10.m = z2;
                            }
                            if (i4 != 0) {
                                this.a.add(new C0093b(i4, str, str2));
                            }
                        } else if (!z3) {
                            aVar10.m = z2;
                        }
                    }
                }
            }
        }
        a aVar11 = this.f2480b;
        if (aVar11 != null && aVar11.m) {
            context.deleteFile(aVar11.f2484b);
            this.f2480b = null;
        }
        a aVar12 = this.f2481c;
        if (aVar12 != null && aVar12.m) {
            context.deleteFile(aVar12.f2484b);
            this.f2481c = null;
        }
        a aVar13 = this.f2483e;
        if (aVar13 != null && aVar13.m) {
            context.deleteFile(aVar13.f2484b);
            this.f2483e = null;
        }
        a aVar14 = this.f;
        if (aVar14 != null && aVar14.m) {
            context.deleteFile(aVar14.f2484b);
            this.f = null;
        }
        a aVar15 = this.g;
        if (aVar15 != null && aVar15.m) {
            context.deleteFile(aVar15.f2484b);
            this.g = null;
        }
        a aVar16 = this.f2482d;
        if (aVar16 != null && aVar16.m) {
            context.deleteFile(aVar16.f2484b);
            this.f2482d = null;
        }
        a aVar17 = this.h;
        if (aVar17 != null && aVar17.m) {
            context.deleteFile(aVar17.f2484b);
            this.h = null;
        }
        a aVar18 = this.i;
        if (aVar18 != null && aVar18.m) {
            context.deleteFile(aVar18.f2484b);
            this.i = null;
        }
        a aVar19 = this.j;
        if (aVar19 != null && aVar19.m) {
            context.deleteFile(aVar19.f2484b);
            this.j = null;
        }
        return this.a.size();
    }

    public int a(Context context, AppData appData, UserPrefs userPrefs) {
        SharedPreferences sharedPreferences = userPrefs.x0;
        if (!d()) {
            sharedPreferences.edit().remove("CloudDefGameKey1").apply();
            return 0;
        }
        int i = sharedPreferences.getInt("CloudDefGameKey1", 0) + 1;
        d.a.a.a.a.a(sharedPreferences, "CloudDefGameKey1", i);
        return a(context, appData.l, i, false);
    }

    public final a a(d.c.a.s0.b bVar, d.c.a.s0.b.c cVar, String str, String str2) {
        d.c.a.s0.b.c cVarA;
        String strA = cVar.a("IM");
        String strA2 = cVar.a("IN");
        if (strA != null) {
            strA2 = strA;
        } else if (strA2 == null) {
            strA2 = null;
        }
        if (strA2 == null) {
            return null;
        }
        boolean z = true;
        if (strA != null) {
            String[] strArrSplit = strA2.split(",");
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (strArrSplit[i].equals(str)) {
                    break;
                }
                i++;
            }
        } else {
            for (String str3 : strA2.split(",")) {
                if (str3.equals(str)) {
                    z = false;
                    break;
                }
            }
        }
        String strA3 = cVar.a("CMD");
        if (!z || strA3 == null || (cVarA = bVar.a(strA3)) == null) {
            return null;
        }
        a aVar = new a(str2);
        aVar.f2485c = c.h.e.b.a.b(cVarA.a("cmdMode"), 0);
        aVar.f2487e = c.h.e.b.a.b(cVarA.a("cmdEvent"), 0);
        aVar.f2486d = c.h.e.b.a.b(cVarA.a("cmdVer"), 0);
        int iB = c.h.e.b.a.b(cVarA.a("cmdChance"), 0);
        aVar.f = iB & 65535;
        aVar.g = (iB >> 16) & 65535;
        aVar.h = c.h.e.b.a.b(cVarA.a("cmdDelay"), 0);
        aVar.i = c.h.e.b.a.b(cVarA.a("delayUnit"), 0);
        aVar.j = System.currentTimeMillis();
        aVar.k = cVarA.a("link");
        aVar.l = cVarA.a("warning");
        return aVar;
    }

    public C0093b a() {
        for (C0093b c0093b : this.a) {
            if ((c0093b.a & 255) == 2) {
                return c0093b;
            }
        }
        return null;
    }

    public void a(Context context) {
        context.deleteFile("cmdDef0");
        context.deleteFile("cmdDef1");
        context.deleteFile("cmdDef2");
        context.deleteFile("cmdDef3");
        context.deleteFile("cmdDef4");
        context.deleteFile("cmdDef5");
        context.deleteFile("cmdDef6");
        context.deleteFile("cmdDef7");
        context.deleteFile("cmdDef8");
        this.f2480b = null;
        this.f2481c = null;
        this.f2482d = null;
        this.f2483e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.a.clear();
    }

    public boolean a(Context context, String str) {
        if (!d.a.a.a.a.b(str)) {
            return false;
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(str);
        d.c.a.s0.b.c cVarA = bVar.a("Market");
        if (cVarA != null) {
            this.f2480b = a(bVar, cVarA, context.getPackageManager().getInstallerPackageName(context.getPackageName()), "cmdDef0");
        }
        d.c.a.s0.b.c cVarA2 = bVar.a(XmlResponsesSaxParser.BucketReplicationConfigurationHandler.ID);
        if (cVarA2 != null) {
            this.f2481c = a(bVar, cVarA2, "com.portableandroid.classicboy", "cmdDef1");
        }
        d.c.a.s0.b.c cVarA3 = bVar.a("Time");
        if (cVarA3 != null) {
            this.f2482d = a(bVar, cVarA3, "20200724-12:17:12", "cmdDef2");
        }
        d.c.a.s0.b.c cVarA4 = bVar.a("SIG0");
        if (cVarA4 != null) {
            this.f2483e = a(bVar, cVarA4, AppData.a(context), "cmdDef3");
        }
        d.c.a.s0.b.c cVarA5 = bVar.a("SIG1");
        if (cVarA5 != null) {
            String strB = AppData.b(context);
            if (strB != null && strB.endsWith("\n")) {
                strB = strB.substring(0, strB.length() - 1);
            }
            this.f = a(bVar, cVarA5, strB, "cmdDef4");
        }
        d.c.a.s0.b.c cVarA6 = bVar.a("Google");
        if (cVarA6 != null) {
            this.g = a(bVar, cVarA6, d.b.a.a.b.d.f1881c.a(context, d.b.a.a.b.e.a) == 0 ? "true" : "false", "cmdDef5");
        }
        d.c.a.s0.b.c cVarA7 = bVar.a("DEX");
        if (cVarA7 != null) {
            try {
                ZipEntry entry = new ZipFile(context.getPackageCodePath()).getEntry("classes.dex");
                if (entry != null) {
                    long crc = entry.getCrc();
                    if (crc != -1) {
                        String hexString = Long.toHexString(crc);
                        g.b();
                        this.h = a(bVar, cVarA7, hexString, "cmdDef6");
                    }
                }
            } catch (IOException unused) {
                g.b();
            }
        }
        d.c.a.s0.b.c cVarA8 = bVar.a("DEX2");
        if (cVarA8 != null) {
            try {
                ZipEntry entry2 = new ZipFile(context.getPackageCodePath()).getEntry("classes2.dex");
                if (entry2 != null) {
                    long crc2 = entry2.getCrc();
                    if (crc2 != -1) {
                        String hexString2 = Long.toHexString(crc2);
                        g.b();
                        this.i = a(bVar, cVarA8, hexString2, "cmdDef7");
                    }
                }
            } catch (IOException unused2) {
                g.b();
            }
        }
        d.c.a.s0.b.c cVarA9 = bVar.a("DEX3");
        if (cVarA9 != null) {
            try {
                ZipEntry entry3 = new ZipFile(context.getPackageCodePath()).getEntry("classes3.dex");
                if (entry3 != null) {
                    long crc3 = entry3.getCrc();
                    if (crc3 != -1) {
                        String hexString3 = Long.toHexString(crc3);
                        g.b();
                        this.j = a(bVar, cVarA9, hexString3, "cmdDef8");
                    }
                }
            } catch (IOException unused3) {
                g.b();
            }
        }
        return true;
    }

    public C0093b b() {
        for (C0093b c0093b : this.a) {
            if ((c0093b.a & 255) == 1) {
                return c0093b;
            }
        }
        return null;
    }

    public void b(Context context) {
        a aVar = this.f2480b;
        if (aVar != null) {
            a(context, aVar);
        }
        a aVar2 = this.f2481c;
        if (aVar2 != null) {
            a(context, aVar2);
        }
        a aVar3 = this.f2482d;
        if (aVar3 != null) {
            a(context, aVar3);
        }
        a aVar4 = this.f2483e;
        if (aVar4 != null) {
            a(context, aVar4);
        }
        a aVar5 = this.f;
        if (aVar5 != null) {
            a(context, aVar5);
        }
        a aVar6 = this.g;
        if (aVar6 != null) {
            a(context, aVar6);
        }
        a aVar7 = this.h;
        if (aVar7 != null) {
            a(context, aVar7);
        }
        a aVar8 = this.i;
        if (aVar8 != null) {
            a(context, aVar8);
        }
        a aVar9 = this.j;
        if (aVar9 != null) {
            a(context, aVar9);
        }
    }

    public C0093b c() {
        for (C0093b c0093b : this.a) {
            if ((c0093b.a & 255) == 4) {
                return c0093b;
            }
        }
        return null;
    }

    public final boolean d() {
        return (this.f2480b == null && this.f2481c == null && this.f2482d == null && this.f2483e == null && this.f == null && this.g == null && this.h == null && this.i == null && this.j == null) ? false : true;
    }
}
