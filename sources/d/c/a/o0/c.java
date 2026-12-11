package d.c.a.o0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.AppClassicboy;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.v0.g;
import d.c.a.v0.q1;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final String[] s = {"bin", "rom"};
    public static c t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<String> f2515e;
    public List<String> f;
    public List<String> g;
    public String p;
    public ArrayList<a> a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<a> f2512b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<a> f2513c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f2514d = new ArrayList<>();
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public boolean l = false;
    public String m = null;
    public boolean n = false;
    public boolean o = false;
    public int q = 0;
    public d.c.a.s0.a r = d.c.a.s0.a.a();

    public c(Context context, String str) throws Throwable {
        b(context, str);
    }

    public static c s() {
        if (t == null) {
            t = new c(AppClassicboy.f1693b, "classicboy.cfg");
        }
        return t;
    }

    public int a() {
        try {
            a aVar = this.a.get(this.k);
            if (aVar.b().g == 2) {
                return 32767;
            }
            return aVar.m;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 32767;
        }
    }

    public int a(int i, int i2) {
        try {
            return this.a.get(i).A.get(i2).f2510d;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public Drawable a(Context context, AppData appData, int i) {
        String str;
        Drawable drawableA;
        String strB = b(i);
        try {
            str = this.a.get(i).f2507e;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            str = null;
        }
        if (a(i).r && (drawableA = a(context, appData, strB, str.replace(".png", "_ext.png"))) != null) {
            return drawableA;
        }
        Drawable drawableA2 = a(context, appData, strB, str);
        return drawableA2 == null ? c.h.e.a.c(context, R.drawable.ic_screen_dummy) : drawableA2;
    }

    public Drawable a(Context context, AppData appData, String str, String str2) {
        Integer num = f.f2542b.get(str2);
        Drawable drawableC = num != null ? c.h.e.a.c(context, num.intValue()) : null;
        if (drawableC != null) {
            return drawableC;
        }
        StringBuilder sb = new StringBuilder();
        d.a.a.a.a.a(sb, appData.p, "/", "data", "/");
        d.a.a.a.a.a(sb, str, "/images/", "drawable-xhdpi", "/");
        sb.append(str2);
        String string = sb.toString();
        if (d.a.a.a.a.b(string)) {
            return q1.c(context, string, 480);
        }
        return null;
    }

    public a a(int i) {
        if (i < 0 || i >= this.h) {
            return null;
        }
        try {
            return this.a.get(i);
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public a a(String str) {
        for (a aVar : this.a) {
            if (aVar.a.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    public String a(Context context, int i) {
        String strG = AppData.g(context);
        if (strG == null) {
            return null;
        }
        String str = strG + "/temp/" + b(i);
        File file = new File(str);
        file.mkdirs();
        if (file.isDirectory()) {
            return str;
        }
        return null;
    }

    public String a(Context context, int i, String str) {
        return b(context, i) + "/" + str;
    }

    public String a(Context context, String str) {
        return c(context) + "/" + str;
    }

    public String a(Context context, String str, boolean z) {
        String strA = a(context, str);
        if (z) {
            new File(strA).mkdirs();
        }
        return strA;
    }

    public final List<a> a(d.c.a.s0.b bVar, String[] strArr, boolean z) {
        ArrayList arrayList;
        d.c.a.s0.b bVar2 = bVar;
        String[] strArr2 = strArr;
        if (bVar2 == null || strArr2 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        String strD = AppData.d();
        int length = strArr2.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            String str = strArr2[i2];
            d.c.a.s0.b.c cVarA = bVar2.a(str);
            if (cVarA != null) {
                String strA = cVarA.a("abi");
                if (strA == null || Arrays.asList(strA.split(",")).contains(strD)) {
                    if (str.compareTo("N64") == 0) {
                        this.o = true;
                    }
                    int iB = c.h.e.b.a.b(cVarA.a("lib_num"), 1);
                    int iB2 = c.h.e.b.a.b(cVarA.a("lib_select"), i);
                    int iB3 = c.h.e.b.a.b(cVarA.a("ver"), i);
                    int iB4 = c.h.e.b.a.b(cVarA.a("license"), i);
                    int iB5 = c.h.e.b.a.b(cVarA.a("video_width"), i);
                    int iB6 = c.h.e.b.a.b(cVarA.a("video_height"), i);
                    int iB7 = c.h.e.b.a.b(cVarA.a("delay_frame"), i);
                    int iB8 = c.h.e.b.a.b(cVarA.a("delay_resume_seconds"), i);
                    int iB9 = c.h.e.b.a.b(cVarA.a("size"), i);
                    boolean z2 = c.h.e.b.a.b(cVarA.a("process"), i) != 0;
                    boolean z3 = c.h.e.b.a.b(cVarA.a("neon"), i) != 0;
                    boolean z4 = c.h.e.b.a.b(cVarA.a("has_solar_sensor"), i) != 0;
                    boolean z5 = c.h.e.b.a.b(cVarA.a("has_dual_screen"), i) != 0;
                    c.h.e.b.a.b(cVarA.a("has_touch_input"), i);
                    boolean z6 = c.h.e.b.a.b(cVarA.a("input_analog"), i) != 0;
                    String strA2 = cVarA.a("icon");
                    boolean z7 = z6;
                    String strA3 = cVarA.a("input_icon");
                    String strA4 = cVarA.a("input_dpad");
                    if (TextUtils.isEmpty(strA4)) {
                        strA4 = "digital";
                    }
                    String str2 = strA4;
                    String strA5 = cVarA.a("input_analog_dir");
                    if (TextUtils.isEmpty(strA5)) {
                        strA5 = "normal";
                    }
                    String str3 = strA5;
                    int iB10 = c.h.e.b.a.b(cVarA.a("input_analog_scale"), 32767);
                    String strA6 = cVarA.a("lib_list");
                    String strA7 = cVarA.a("work_dir");
                    String str4 = strA7 == null ? str : strA7;
                    String strA8 = cVarA.a("plugin_name");
                    if (strA8 == null) {
                        strA8 = str;
                    }
                    boolean z8 = z3;
                    d.c.a.s0.b.c cVar = cVarA;
                    ArrayList arrayList3 = arrayList2;
                    a aVar = new a(str, cVarA.a("title"), cVarA.a("summary"), iB, z);
                    aVar.o = iB2;
                    aVar.p = iB3;
                    aVar.f2507e = strA2;
                    aVar.f = str4;
                    aVar.f2506d = strA8;
                    aVar.B = strA3;
                    aVar.g = str2;
                    aVar.h = str3;
                    aVar.i = iB5;
                    aVar.j = iB6;
                    aVar.k = iB7;
                    aVar.l = iB8;
                    aVar.x = iB9;
                    aVar.y = strA6;
                    aVar.q = z2;
                    aVar.s = z8;
                    aVar.z = iB4;
                    aVar.t = z4;
                    aVar.m = iB10;
                    aVar.v = z5;
                    aVar.w = z7;
                    int i3 = 0;
                    while (i3 < iB) {
                        d.c.a.s0.b.c cVar2 = cVar;
                        String strA9 = cVar2.a("lib_mode" + i3);
                        c.h.e.b.a.b(cVar2.a("lib_ver" + i3), 0);
                        int iB11 = c.h.e.b.a.b(cVar2.a("lib_exit" + i3), 0);
                        int iB12 = c.h.e.b.a.b(cVar2.a("lib_save_disable" + i3), 0);
                        int iB13 = c.h.e.b.a.b(cVar2.a("lib_eatzip" + i3), 0);
                        int iB14 = c.h.e.b.a.b(cVar2.a("lib_fex" + i3), 0);
                        int iB15 = c.h.e.b.a.b(cVar2.a("lib_cheats" + i3), 0);
                        int i4 = (strA9 == null || !strA9.equals("optimization")) ? 0 : 1;
                        String strA10 = cVar2.a("lib_file" + i3);
                        b bVar3 = new b(cVar2.a("lib_name" + i3), cVar2.a("lib_summary" + i3), i4);
                        try {
                            bVar3.h.clear();
                            bVar3.i.clear();
                            bVar3.h.addAll(Arrays.asList(strA10.split("\\|")));
                            for (String str5 : bVar3.h) {
                                bVar3.i.add(InstructionFileId.DOT + str5);
                            }
                        } catch (UnsupportedOperationException unused) {
                        }
                        bVar3.f2508b = iB11;
                        bVar3.f2509c = iB12;
                        bVar3.f2510d = iB13;
                        bVar3.f2511e = iB14;
                        bVar3.f = iB15;
                        aVar.A.put(i3, bVar3);
                        i3++;
                        cVar = cVar2;
                    }
                    arrayList = arrayList3;
                    i = 0;
                    arrayList.add(aVar);
                } else {
                    g.b();
                    arrayList = arrayList2;
                }
            } else {
                arrayList = arrayList2;
            }
            i2++;
            strArr2 = strArr;
            arrayList2 = arrayList;
            strD = strD;
            length = length;
            bVar2 = bVar;
        }
        return arrayList2;
    }

    public ResourceBundle a(int i, String str, Locale locale, Locale locale2) {
        ResourceBundle bundle;
        try {
            try {
                URLClassLoader uRLClassLoader = new URLClassLoader(new URL[]{new File(d.a.a.a.a.b(str, this.a.get(i).a)).toURI().toURL()});
                try {
                    bundle = ResourceBundle.getBundle("strings", locale, uRLClassLoader);
                } catch (MissingResourceException unused) {
                    bundle = null;
                }
                if (bundle != null) {
                    return bundle;
                }
                try {
                    return ResourceBundle.getBundle("strings", locale2, uRLClassLoader);
                } catch (MissingResourceException unused2) {
                    return null;
                }
            } catch (MalformedURLException e2) {
                e2.printStackTrace();
                return null;
            }
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public ResourceBundle a(String str, Locale locale, Locale locale2) {
        ResourceBundle bundle;
        try {
            try {
                URLClassLoader uRLClassLoader = new URLClassLoader(new URL[]{new File(d.a.a.a.a.b(str, this.a.get(this.k).a)).toURI().toURL()});
                try {
                    bundle = ResourceBundle.getBundle("strings", locale, uRLClassLoader);
                } catch (MissingResourceException unused) {
                    bundle = null;
                }
                if (bundle != null) {
                    return bundle;
                }
                try {
                    return ResourceBundle.getBundle("strings", locale2, uRLClassLoader);
                } catch (MissingResourceException unused2) {
                    return null;
                }
            } catch (MalformedURLException e2) {
                e2.printStackTrace();
                return null;
            }
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public void a(Context context) {
        for (int i = 0; i < this.h; i++) {
            String strA = a(context, i);
            if (strA != null) {
                File file = new File(strA);
                if (file.exists() && file.isDirectory()) {
                    EmuFunctionJni.CB4F6699FDC83ED344FB01B81733EA0424(strA, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0133  */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:42:0x0158  */
    /* JADX WARN: Code duplicated, block: B:47:0x019a A[Catch: NameNotFoundException -> 0x01a3, TryCatch #1 {NameNotFoundException -> 0x01a3, blocks: (B:45:0x0188, B:47:0x019a, B:48:0x019f), top: B:71:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x019f A[Catch: NameNotFoundException -> 0x01a3, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x01a3, blocks: (B:45:0x0188, B:47:0x019a, B:48:0x019f), top: B:71:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0212  */
    /* JADX WARN: Code duplicated, block: B:64:0x0222  */
    /* JADX WARN: Code duplicated, block: B:77:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0133, please report this as an issue */
    public int b(Context context, String str) throws Throwable {
        int size;
        d.c.a.s0.b bVar;
        ArrayList arrayList;
        long longVersionCode;
        int i;
        PackageInfo packageInfo;
        String str2;
        this.a.clear();
        this.f2512b.clear();
        this.f2513c.clear();
        String strA = null;
        this.f2515e = null;
        this.f = null;
        this.g = null;
        this.o = false;
        AssetManager assets = context.getAssets();
        d.c.a.s0.b bVar2 = assets == null ? new d.c.a.s0.b(str) : new d.c.a.s0.b(assets, str);
        if (bVar2.a("INFO", "auto_run").equals("true")) {
            this.l = true;
            strA = bVar2.a("INFO", "rom");
        } else {
            this.l = false;
        }
        this.m = strA;
        if (bVar2.a("INFO", "single_mode").equals("true")) {
            this.n = true;
        } else {
            this.n = false;
        }
        try {
            this.q = Integer.parseInt(bVar2.a("INFO", "assets_ver"));
        } catch (NumberFormatException unused) {
            this.q = 0;
        }
        String strA2 = bVar2.a("INFO", "i2e");
        if (strA2 != null) {
            String[] strArrSplit = strA2.split(",");
            this.g = Arrays.asList(strArrSplit);
            List<a> listA = a(bVar2, strArrSplit, false);
            if (listA != null) {
                this.f2514d.addAll(listA);
            }
        }
        String[] strArrSplit2 = {""};
        String[] strArr = d.c.a.a.f2333c;
        if (strArr != null) {
            strArrSplit2 = strArr;
        } else {
            String strA3 = bVar2.a("INFO", "emu");
            if (strA3 != null) {
                strArrSplit2 = strA3.trim().split("\\s*,\\s*");
            } else {
                g.a("CBLOG_ERROR", "ERROR! INFO section is not exist!");
            }
        }
        this.f = Arrays.asList(strArrSplit2);
        List<a> listA2 = a(bVar2, strArrSplit2, false);
        this.f2512b.addAll(listA2);
        this.a.addAll(listA2);
        this.i = this.a.size();
        d.c.a.s0.b bVar3 = new d.c.a.s0.b(AppData.n(context));
        String strA4 = bVar3.a("INFO", "emu");
        try {
            if (strA4 != null) {
                String[] strArrSplit3 = strA4.split(",");
                this.f2515e = Arrays.asList(strArrSplit3);
                List<a> listA3 = a(bVar3, strArrSplit3, true);
                if (listA3 != null) {
                    this.f2513c.addAll(listA3);
                    this.a.addAll(listA3);
                    size = listA3.size();
                }
                this.j = size;
                this.h = this.i + size;
                String strI = AppData.i(context);
                new File(strI).delete();
                c.h.e.b.a.a(strI);
                bVar = new d.c.a.s0.b(strI);
                bVar.a();
                arrayList = new ArrayList();
                d.c.a.s0.b.c cVar = new d.c.a.s0.b.c("INFO");
                for (a aVar : this.a) {
                    arrayList.add(aVar.a);
                    String str3 = aVar.p + "";
                    String str4 = aVar.f;
                    if (aVar.r) {
                        str2 = "external";
                    } else {
                        str2 = "internal";
                    }
                    d.c.a.s0.b.c cVar2 = new d.c.a.s0.b.c(aVar.a);
                    cVar2.a("core_version", str3);
                    cVar2.a("core_dir", str4);
                    cVar2.a("core_mode", str2);
                    bVar.a(cVar2);
                }
                cVar.a("cores", TextUtils.join(",", arrayList));
                cVar.a("ABI", AppData.d());
                longVersionCode = 0;
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = packageInfo.getLongVersionCode();
                } else {
                    longVersionCode = packageInfo.versionCode;
                }
                cVar.a("app_version", longVersionCode + "");
                cVar.a("time", System.currentTimeMillis() + "");
                bVar.a(cVar);
                bVar.b();
                g.b();
                if (!this.f2514d.isEmpty()) {
                    for (String str5 : this.g) {
                        if (this.f2515e.contains(str5)) {
                            this.g.remove(str5);
                            for (i = 0; i < this.f2514d.size(); i++) {
                                if (this.f2514d.get(i).a.equals(str5)) {
                                    this.f2514d.remove(i);
                                }
                            }
                        }
                    }
                }
                EmuFunctionJni.CB815CD06248FDDFC944E7A77F60F612C6(Build.BRAND + Build.DEVICE);
                this.p = d.c.a.s0.c.a(context);
                EmuFunctionJni.p0 = EmuFunctionJni.CBC445A983ACF7BCD18AD2981D43E20D4A();
                EmuFunctionJni.p1 = EmuFunctionJni.CBD3D1AD5B6937638B38E9983C8290FBDB();
                EmuFunctionJni.p2 = EmuFunctionJni.CB049669CD4BCD5ECA74061008F8E763D9();
                return this.h;
            }
            g.a("CBLOG_ERROR", "Config file info is not exist!");
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
            } else {
                longVersionCode = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            g.a("CBLOG_WARNING", e2.getMessage());
        }
        size = 0;
        this.j = size;
        this.h = this.i + size;
        String strI2 = AppData.i(context);
        new File(strI2).delete();
        c.h.e.b.a.a(strI2);
        bVar = new d.c.a.s0.b(strI2);
        bVar.a();
        arrayList = new ArrayList();
        d.c.a.s0.b.c cVar3 = new d.c.a.s0.b.c("INFO");
        while (r13.hasNext()) {
            arrayList.add(aVar.a);
            String str6 = aVar.p + "";
            String str7 = aVar.f;
            if (aVar.r) {
                str2 = "external";
            } else {
                str2 = "internal";
            }
            d.c.a.s0.b.c cVar4 = new d.c.a.s0.b.c(aVar.a);
            cVar4.a("core_version", str6);
            cVar4.a("core_dir", str7);
            cVar4.a("core_mode", str2);
            bVar.a(cVar4);
        }
        cVar3.a("cores", TextUtils.join(",", arrayList));
        cVar3.a("ABI", AppData.d());
        longVersionCode = 0;
        cVar3.a("app_version", longVersionCode + "");
        cVar3.a("time", System.currentTimeMillis() + "");
        bVar.a(cVar3);
        bVar.b();
        g.b();
        if (!this.f2514d.isEmpty()) {
            while (r13.hasNext()) {
                if (this.f2515e.contains(str5)) {
                    this.g.remove(str5);
                    while (i < this.f2514d.size()) {
                        if (this.f2514d.get(i).a.equals(str5)) {
                            this.f2514d.remove(i);
                        }
                    }
                }
            }
        }
        EmuFunctionJni.CB815CD06248FDDFC944E7A77F60F612C6(Build.BRAND + Build.DEVICE);
        this.p = d.c.a.s0.c.a(context);
        EmuFunctionJni.p0 = EmuFunctionJni.CBC445A983ACF7BCD18AD2981D43E20D4A();
        EmuFunctionJni.p1 = EmuFunctionJni.CBD3D1AD5B6937638B38E9983C8290FBDB();
        EmuFunctionJni.p2 = EmuFunctionJni.CB049669CD4BCD5ECA74061008F8E763D9();
        return this.h;
    }

    public int b(String str) {
        for (a aVar : this.a) {
            if (aVar.a.equals(str)) {
                return aVar.p;
            }
        }
        return -1;
    }

    public a b() {
        try {
            return this.a.get(this.k);
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String b(int i) {
        if (i >= this.h) {
            return null;
        }
        try {
            return this.a.get(i).a;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String b(Context context) {
        String strG = AppData.g(context);
        if (strG == null) {
            return null;
        }
        String str = strG + "/temp/" + f();
        File file = new File(str);
        file.mkdirs();
        if (file.isDirectory()) {
            return str;
        }
        return null;
    }

    public String b(Context context, int i) {
        String strB = a(i).f;
        if (strB == null) {
            strB = b(i);
        }
        return AppData.o(context) + "/" + strB;
    }

    public int c() {
        try {
            return this.a.get(this.k).k;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public String c(int i) {
        if (i >= this.h) {
            return null;
        }
        try {
            return this.a.get(i).f2505c;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String c(Context context) {
        String strF = b().f;
        if (strF == null) {
            strF = f();
        }
        return AppData.o(context) + "/" + strF;
    }

    public boolean c(String str) {
        Iterator<a> it = this.f2512b.iterator();
        while (it.hasNext()) {
            if (it.next().a.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public int d() {
        try {
            return this.a.get(this.k).l;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public String d(int i) {
        if (i >= this.h) {
            return null;
        }
        try {
            return this.a.get(i).f2504b;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String d(Context context) {
        return (!AppData.P || Environment.isExternalStorageLegacy()) ? Environment.getExternalStorageDirectory().getAbsolutePath() : a(context, "roms");
    }

    public int e() {
        return this.k;
    }

    public int e(int i) {
        try {
            return this.a.get(i).n;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public int f(int i) {
        int i2 = this.k;
        if (i >= 0 && i < this.h) {
            this.k = i;
        }
        return i2;
    }

    public String f() {
        try {
            return this.a.get(this.k).a;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public String g() {
        ArrayList<String> arrayList = this.a.get(this.k).b().h;
        for (String str : s) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return TextUtils.join(",", arrayList);
    }

    public String h() {
        int i = this.k;
        if (i >= this.h) {
            return null;
        }
        try {
            return this.a.get(i).f2504b;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public int i() {
        return this.h;
    }

    public int j() {
        try {
            return this.a.get(this.k).b().f2510d;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public int k() {
        try {
            a aVar = this.a.get(this.k);
            if (this.r.f2599d && aVar.q) {
                return 0;
            }
            return aVar.b().f2508b;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public String l() {
        try {
            return this.a.get(this.k).b().a;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String m() {
        return this.p;
    }

    public boolean n() {
        try {
            return this.a.get(this.k).b().f != 0;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean o() {
        try {
            return this.a.get(this.k).b().f2509c == 0;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean p() {
        try {
            return this.a.get(this.k).r;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean q() {
        return (p() && b().z == 1) && (EmuFunction.isFullVersion() ^ true);
    }

    public boolean r() {
        if (this.o) {
            try {
                if (this.a.get(this.k).a.equals("N64")) {
                    return true;
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return false;
    }
}
