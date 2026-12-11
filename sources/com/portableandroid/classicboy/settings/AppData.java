package com.portableandroid.classicboy.settings;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Point;
import android.opengl.EGL14;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.AppClassicboy;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import d.b.a.a.b.l.o;
import d.c.a.o0.c;
import d.c.a.s0.l;
import d.c.a.v0.g;
import d.c.a.v0.m;
import d.c.a.v0.q1;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AppData {
    public static final boolean C = true;
    public static final boolean D = true;
    public static final boolean E = true;
    public static final boolean F = true;
    public static final boolean G = true;
    public static final boolean H = true;
    public static final boolean I;
    public static final boolean J;
    public static final boolean K;
    public static final boolean L;
    public static final boolean M;
    public static final boolean N;
    public static final boolean O;
    public static final boolean P;
    public static String Q;
    public static long R;
    public static long S;
    public static boolean T;
    public static final String[] U;
    public static final String[] V;
    public static final String[] W;
    public static final String[] X;
    public static final String[] Y;
    public static final String[] Z;
    public final String A;
    public final SharedPreferences B;
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1839e;
    public final a f = new a();
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public final int l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public static class a {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1843e;

        public a() {
            String str;
            int i = 0;
            this.f1843e = false;
            String str2 = "";
            String str3 = "";
            String str4 = str3;
            for (String str5 : o.c().toLowerCase(Locale.US).split("\\r\\n|\\n|\\r")) {
                String[] strArrSplit = str5.split(":");
                if (strArrSplit.length == 2) {
                    String strTrim = strArrSplit[0].trim();
                    String strTrim2 = strArrSplit[1].trim();
                    if (strTrim.equals("processor") && strTrim2.length() > 1) {
                        str3 = strTrim2;
                    } else if (strTrim.equals("features")) {
                        str4 = strTrim2;
                    } else if (strTrim.equals("hardware")) {
                        str2 = strTrim2;
                    } else {
                        strTrim.equals("device");
                    }
                }
            }
            this.a = str2;
            this.f1840b = str3;
            this.f1841c = str4;
            if ((str2.contains("mapphone") && !this.f1840b.contains("rev 3")) || this.a.contains("smdkv") || this.a.contains("herring") || this.a.contains("aries") || this.a.contains("expresso10") || (this.a.contains("tuna") && !AppData.H)) {
                this.f1842d = 1;
            } else if (this.a.contains("tuna") || this.a.contains("mapphone") || this.a.contains("amlogic meson3") || this.a.contains("rk30board") || this.a.contains("smdk4210") || this.a.contains("riogrande") || this.a.contains("manta") || this.a.contains("cardhu") || this.a.contains("mt6517")) {
                this.f1842d = 2;
            } else {
                if (this.a.contains("liberty") || this.a.contains("gt-s5830") || this.a.contains("zeus")) {
                    i = 3;
                } else if (this.a.contains("imap")) {
                    i = 4;
                } else if (this.a.contains("tegra 2") || this.a.contains("grouper") || this.a.contains("meson-m1") || this.a.contains("smdkc") || this.a.contains("smdk4x12") || this.a.contains("sun6i") || ((str = this.f1841c) != null && str.contains("vfpv3d16"))) {
                    i = 5;
                }
                this.f1842d = i;
            }
            if (this.a.contains("zeus")) {
                this.f1843e = true;
            }
        }
    }

    static {
        I = Build.VERSION.SDK_INT >= 17;
        J = Build.VERSION.SDK_INT >= 18;
        K = Build.VERSION.SDK_INT >= 19;
        int i = Build.VERSION.SDK_INT;
        L = Build.VERSION.SDK_INT >= 21;
        M = Build.VERSION.SDK_INT >= 23;
        N = Build.VERSION.SDK_INT >= 24;
        O = Build.VERSION.SDK_INT >= 26;
        int i2 = Build.VERSION.SDK_INT;
        P = Build.VERSION.SDK_INT >= 29;
        Q = null;
        U = new String[]{"dHh8BAsJBX9jB39ycBwCenIXfBI", "dHh8BAsEcnp8ZGh1ExN/CwEOdRI", "dHh8BAgEAXt9eXJuCnN3f3sRbwI", "dHh8BAgcZHFifAxhGxJ1Dgd3chI"};
        V = new String[]{"dHh8BAgAZn0DBnt6Axd9YXsJeQI", "dHh8BAsWd3hwf3RhFQt4fHAMehI", "dHh8BAgGeHIDBm91EAx/a2AOagI", "dHh8BAgMYgd7e3cKARJncWcCdwI"};
        W = new String[]{"WwV4EBcJYH1lQm9QNTB4C1J2U2hcf2VxfmRhdCQQHAVRUygqakxzfQ", "Y2ZAMQUjZXgEBFB9e35yAGo1fAdrRUUjcUR2YABwEVRdeiQ3H1VeZw", "cXlENCcQQHJzAmBMOAR+bGIvdSkBWkcQXmR1YSMvJVZ1ZCpwc1J/QQ", "GlZMbjsIGX5gU3twNzZyURxrATtsfEIsaVJaaysLdGBDX3YDfWV6Hg"};
        X = new String[]{"Vl1zKhUOGV5XeXIAcz9oTXs3WzRuX2ETTXh2ASoKAkFWUwg7MloEBg", "bWFgdyskeVZ+fnRLBX5raVZ9QBFeRV8WTVwDeRYqCE9BUHwYFQZdaA", "T0JAITUpeVpIVG0AIwRpAH4XAQcMZQB1CXpJHis/BVhiWSIAKllzaQ", "QgF7DhISBHJhVUNVMSpUEnhwTidMBEYUc2JadDJuFRp2DAwCbnhxRA"};
        Y = new String[]{"WVpGMW4iWV9WXFxJLidIZl8tTCYWVlMh", "WVpGMW4kW1FLX1dmLi9FXB0nXiQ", "WVpGMW42V11CRVdeHSpYTVZqWyVf", "WVpGMW4qQ0lQb1VQNiMfWlUj"};
        Z = new String[]{"WVpGMW4iWV9WXFxJLidIZlUxVC8WVlMh", "WVpGMW4kW1FLX1dmJDNdVR0nXiQ", "WVpGMW42V11CRVdeHSBEVV9qWyVf", "WVpGMW4qQ0lQb19MLiofWlUj"};
    }

    public AppData(Context context) {
        String str;
        String strA = "";
        String packageName = context.getPackageName();
        this.g = packageName;
        if (packageName.toLowerCase().endsWith("classicboylite")) {
            this.h = false;
        } else {
            this.h = true;
        }
        this.i = b(context, "android.permission.VIBRATE");
        this.j = b(context, "android.permission.MODIFY_AUDIO_SETTINGS");
        long longVersionCode = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(this.g, 0);
            str = packageInfo.versionName;
            try {
                longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException e2) {
                e = e2;
                Log.e("AppData", e.getMessage());
            }
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
            str = "";
        }
        this.k = str;
        this.l = (int) longVersionCode;
        this.m = context.getFilesDir().getParent();
        this.p = d.a.a.a.a.a(new StringBuilder(), this.m, "/", "data");
        c cVarS = c.s();
        if (cVarS.b() == null) {
            this.a = "";
        } else {
            this.a = cVarS.f();
            strA = cVarS.b().b().a();
        }
        this.f1836b = strA;
        StringBuilder sb = new StringBuilder();
        d.a.a.a.a.a(sb, this.p, "/", "config", "/");
        sb.append(this.a);
        this.r = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        d.a.a.a.a.a(sb2, this.p, "/", "doc", "/");
        sb2.append(this.a);
        this.y = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        d.a.a.a.a.a(sb3, this.p, "/", "data", "/");
        this.z = d.a.a.a.a.a(sb3, this.a, "/", "rom");
        StringBuilder sb4 = new StringBuilder();
        d.a.a.a.a.a(sb4, this.p, "/", "data", "/");
        sb4.append(this.a);
        this.s = sb4.toString();
        this.t = d.a.a.a.a.a(new StringBuilder(), this.s, "/", "data");
        this.u = d.a.a.a.a.b(new StringBuilder(), this.r, "/", "touchscreens", "/");
        this.v = "res/images";
        this.w = d.a.a.a.a.a(new StringBuilder(), this.v, "/", "controller");
        this.x = d.a.a.a.a.b(new StringBuilder(), this.p, "/", "lang", "/");
        this.q = context.getFilesDir().getParentFile().getAbsolutePath() + "/plugins";
        this.f1838d = d.a.a.a.a.a(new StringBuilder(), this.q, "/", "plugins.cfg");
        this.f1839e = d.a.a.a.a.a(new StringBuilder(), this.q, "/", "plugins.cfg.tmp");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.densityDpi;
        this.f1837c = i < 160 ? "drawable-mdpi" : i < 240 ? "drawable-hdpi" : "drawable-xhdpi";
        try {
            this.n = context.getPackageManager().getApplicationInfo(this.g, 0).sourceDir;
            this.o = d(context);
            this.A = d.a.a.a.a.a(new StringBuilder(), this.p, "/error.log");
            this.B = context.getSharedPreferences(this.g + "_appdata", 0);
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            throw new RuntimeException("Unable to locate assets, aborting...");
        }
    }

    public static String a(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            Signature signature = signatureArr.length > 0 ? signatureArr[0] : null;
            if (signature != null) {
                return q1.i(signature.toCharsString());
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static String a(Context context, boolean z) {
        String str;
        String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
        if (z) {
            str = absolutePath + "/plugins/lib";
        } else {
            String strA = d.a.a.a.a.a(absolutePath, "/", "lib");
            str = !d.a.a.a.a.b(strA) ? context.getApplicationInfo().nativeLibraryDir : strA;
        }
        g.b();
        return str;
    }

    public static String a(String str, String str2) {
        byte[] bArrDecode = Base64.decode(str, 1);
        int length = bArrDecode.length;
        byte[] bytes = str2.getBytes();
        int length2 = bytes.length - 1;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArrDecode[i] ^ bytes[i % length2]);
        }
        return new String(bArr);
    }

    public static boolean a(String str) {
        if (str == null) {
            return true;
        }
        return Arrays.asList(str.split(",")).contains(d());
    }

    public static String[] a(Context context, String str) {
        if (str == null) {
            str = c(context);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str + "/config");
        arrayList.add(str + "/data");
        arrayList.add(str + "/doc");
        arrayList.add(str + "/lang");
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static Point b(Context context, boolean z) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point();
        if (defaultDisplay == null) {
            point.set(1080, 720);
        } else if (K && z) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        return point;
    }

    public static String b(Context context) {
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Signature[] apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getApkContentsSigners();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                int length = apkContentsSigners.length;
                int i = 0;
                while (i < length) {
                    messageDigest.update(apkContentsSigners[i].toByteArray());
                    String str2 = new String(Base64.encode(messageDigest.digest(), 0));
                    try {
                        g.a("Signature Base64", str2);
                        i++;
                        str = str2;
                    } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException e2) {
                        e = e2;
                        str = str2;
                        e.printStackTrace();
                        g.a("CBLOG_ERROR", "Get signature failed!");
                        return str;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
        }
        return str;
    }

    public static boolean b(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static String c(Context context) {
        return d.a.a.a.a.a(context.getFilesDir().getParent(), "/", "data");
    }

    public static boolean c() {
        boolean zEquals = System.getProperty("os.arch").equals("i686");
        boolean z = false;
        if (I) {
            if ((zEquals && M && EGL14.eglBindAPI(12450)) || (!zEquals && EGL14.eglBindAPI(12450))) {
                z = true;
            }
            EGL14.eglBindAPI(12448);
        }
        return z;
    }

    public static String d() {
        if (R == 0) {
            R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        long j = R;
        if (j == 1) {
            return "armeabi-v7a";
        }
        if (j == 4) {
            return "arm64-v8a";
        }
        if (j == 2) {
            return "x86";
        }
        return j == 5 ? "x86_64" : "arm64-v8a";
    }

    public static String d(Context context) {
        String strA = d.a.a.a.a.a(context.getFilesDir().getParentFile().getAbsolutePath(), "/", "lib");
        return !d.a.a.a.a.b(strA) ? context.getApplicationInfo().nativeLibraryDir : strA;
    }

    public static String e() {
        byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(17)];
        if (EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, 17) == 0) {
            return new String(bArr);
        }
        return null;
    }

    public static String e(Context context) {
        return context.getFilesDir().getParentFile().getAbsolutePath();
    }

    public static String f(Context context) {
        String strG = g(context);
        if (strG == null) {
            return null;
        }
        String strA = d.a.a.a.a.a(strG, "/", "debug");
        File file = new File(strA);
        file.mkdirs();
        if (file.isDirectory()) {
            return strA;
        }
        return null;
    }

    public static boolean f() {
        if (R == 0) {
            R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        long j = R;
        return j == 2 || j == 1;
    }

    public static String g(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            g.a("CBLOG_WARNING", "external cache memory error!");
            File cacheDir = context.getCacheDir();
            if (cacheDir == null) {
                g.a("CBLOG_WARNING", "internal cache memory error too!");
                return null;
            }
            externalCacheDir = cacheDir;
        }
        return externalCacheDir.getAbsolutePath();
    }

    public static boolean g() {
        if (R == 0) {
            R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        if (S == 0) {
            S = EmuFunctionJni.CB963D8CD7480C265293C959D2E3B777FE();
        }
        return R == 1 && (S & 4) != 0;
    }

    public static String h(Context context) {
        String strG = g(context);
        if (strG == null) {
            return null;
        }
        String strA = d.a.a.a.a.a(strG, "/", "temp");
        File file = new File(strA);
        file.mkdirs();
        if (file.isDirectory()) {
            return strA;
        }
        return null;
    }

    public static boolean h() {
        if (R == 0) {
            R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        return R == 1;
    }

    public static String i(Context context) {
        return o(context) + "/cores_info.cfg";
    }

    public static String j(Context context) {
        return (!Environment.getExternalStorageState().equals("mounted") || context.getExternalFilesDir(null) == null) ? context.getFilesDir().getParent() : Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static File k(Context context) {
        String strH = h(context);
        if (strH == null) {
            return null;
        }
        return new File(d.a.a.a.a.a(strH, "/", "game_data.zip"));
    }

    public static String l(Context context) {
        return context.getFilesDir().getParent() + "/cores";
    }

    public static String m(Context context) {
        int iIndexOf;
        String string;
        if (Q == null) {
            l lVar = new l(320, 240);
            String strB = lVar.b();
            lVar.a();
            if (strB != null) {
                Log.i("AppData", "GL Version = " + strB);
                strB = strB.toLowerCase();
                iIndexOf = strB.indexOf(46);
            } else {
                iIndexOf = -1;
            }
            if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == strB.length() - 1) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ConfigurationInfo deviceConfigurationInfo = activityManager != null ? activityManager.getDeviceConfigurationInfo() : null;
                if (deviceConfigurationInfo != null) {
                    StringBuilder sbA = d.a.a.a.a.a("");
                    sbA.append((deviceConfigurationInfo.reqGlEsVersion & (-65536)) >> 16);
                    sbA.append(InstructionFileId.DOT);
                    sbA.append(deviceConfigurationInfo.reqGlEsVersion & 65535);
                    string = sbA.toString();
                } else {
                    string = "2.0";
                }
            } else {
                string = strB.substring(iIndexOf - 1, iIndexOf + 2);
                Log.i("AppData", "GL Version = " + string);
            }
            Q = string;
        }
        return Q;
    }

    public static String n(Context context) {
        return context.getFilesDir().getParentFile().getAbsolutePath() + "/plugins/plugins.cfg";
    }

    public static String o(Context context) {
        if (context == null) {
            context = AppClassicboy.f1693b;
        }
        if (!d.c.a.s0.a.a().a) {
            return Environment.getExternalStorageDirectory().getAbsolutePath() + "/classicboy";
        }
        if (!T) {
            String externalStorageState = Environment.getExternalStorageState();
            String str = null;
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalStorageState.equals("mounted") && externalFilesDir != null) {
                str = externalFilesDir.getParent() + "/cores";
            }
            if (str != null) {
                return str;
            }
            m.a(context.getString(R.string.toast_externalStorageFailed));
        }
        return l(context);
    }

    public static String p(Context context) {
        String strO = o(context);
        if (d.c.a.s0.a.a().a) {
            return new File(strO).getParent() + "/debug";
        }
        return strO + "/common/debug";
    }

    public static String q(Context context) {
        String strO = o(context);
        if (d.c.a.s0.a.a().a) {
            return new File(strO).getParent() + "/profile";
        }
        return strO + "/common/profile";
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.r);
        sb.append("/");
        sb.append(d());
        sb.append("/");
        String strA = d.a.a.a.a.a(sb, this.f1836b, ".cfg");
        if (d.a.a.a.a.b(strA)) {
            g.b();
            return strA;
        }
        String str = this.r + "/" + d() + "/preferences.cfg";
        if (d.a.a.a.a.b(str)) {
            g.b();
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.r);
        sb2.append("/");
        String strA2 = d.a.a.a.a.a(sb2, this.f1836b, ".cfg");
        if (d.a.a.a.a.b(strA2)) {
            g.b();
            return strA2;
        }
        String str2 = this.r + "/preferences.cfg";
        g.b();
        return str2;
    }

    public boolean b() {
        return new File(this.m).exists();
    }
}
