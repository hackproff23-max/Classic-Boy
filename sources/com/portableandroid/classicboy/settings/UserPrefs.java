package com.portableandroid.classicboy.settings;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.RectF;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import c.r.j;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import d.c.a.l0.n.e;
import d.c.a.l0.n.f;
import d.c.a.o0.c;
import d.c.a.s0.m;
import d.c.a.v0.g;
import d.c.a.v0.m1;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class UserPrefs {
    public final int A;
    public final String A0;
    public final int B;
    public final String B0;
    public final int C;
    public final String C0;
    public final int D;
    public final String D0;
    public final int E;
    public final String E0;
    public final int F;
    public final String F0;
    public final int G;
    public final String G0;
    public final int H;
    public final String H0;
    public final f I;
    public final String I0;
    public final String J;
    public final String J0;
    public final boolean K;
    public final String K0;
    public final boolean L;
    public final String L0;
    public final boolean M;
    public final String M0;
    public final boolean N;
    public final String N0;
    public final List<Integer> O;
    public final String O0;
    public final int P;
    public int P0;
    public int Q;
    public int Q0;
    public final int R;
    public String R0;
    public final int S;
    public final boolean S0;
    public final int T;
    public final String T0;
    public final int U;
    public String U0;
    public final int V;
    public final String V0;
    public final boolean W;
    public final boolean W0;
    public final boolean X;
    public final boolean X0;
    public final int Y;
    public final boolean Y0;
    public final boolean Z;
    public final boolean Z0;
    public Activity a;
    public final int a0;
    public final boolean a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1848b;
    public final boolean b0;
    public final boolean b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1849c;
    public final float c0;
    public final boolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1850d;
    public final boolean d0;
    public final boolean d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1851e;
    public final boolean e0;
    public final boolean e1;
    public final int f;
    public final boolean f0;
    public final boolean f1;
    public final int g;
    public final boolean g0;
    public final String g1;
    public final int h;
    public final boolean h0;
    public float h1;
    public final Set<Integer> i;
    public final boolean i0;
    public int i1;
    public final int j;
    public final boolean j0;
    public int j1;
    public final boolean k;
    public final boolean k0;
    public int k1;
    public final int l;
    public final boolean l0;
    public int l1;
    public final float m;
    public final boolean m0;
    public boolean m1;
    public final int n;
    public final boolean n0;
    public boolean n1;
    public final String o;
    public final int o0;
    public boolean o1;
    public String p;
    public int p0;
    public boolean p1;
    public String q;
    public int q0;
    public boolean q1;
    public String r;
    public int r0;
    public float r1;
    public final boolean s;
    public int s0;
    public float s1;
    public final boolean t;
    public int t0;
    public int t1;
    public final boolean u;
    public int u0;
    public float u1;
    public final boolean v;
    public int v0;
    public float v1;
    public final e w;
    public int w0;
    public final e x;
    public final SharedPreferences x0;
    public AppData x1;
    public final e y;
    public final Locale y0;
    public final e z;
    public final Locale z0;
    public c y1 = c.s();
    public final d.c.a.s0.a w1 = d.c.a.s0.a.a();

    public enum a {
        Asset("asset:"),
        Setting("setting:"),
        Game("game:");


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1855b;

        a(String str) {
            this.f1855b = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f1855b;
        }
    }

    public static class b {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1857c;

        public b(m mVar, String str, String str2) {
            String string;
            String strA = mVar.a(str2, "");
            this.a = strA;
            boolean zEndsWith = strA.endsWith(".so");
            this.f1857c = zEndsWith;
            if (zEndsWith) {
                StringBuilder sbA = d.a.a.a.a.a(str, "/");
                sbA.append(this.a);
                string = sbA.toString();
            } else {
                string = "dummy";
            }
            this.f1856b = string;
        }

        public b(String str, String str2) {
            String string;
            this.a = str2;
            boolean zEndsWith = str2.endsWith(".so");
            this.f1857c = zEndsWith;
            if (zEndsWith) {
                StringBuilder sbA = d.a.a.a.a.a(str, "/");
                sbA.append(this.a);
                string = sbA.toString();
            } else {
                string = "dummy";
            }
            this.f1856b = string;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee A[PHI: r2
      0x01ee: PHI (r2v31 d.c.a.o0.a) = (r2v30 d.c.a.o0.a), (r2v281 d.c.a.o0.a) binds: [B:66:0x01ec, B:63:0x01e3] A[DONT_GENERATE, DONT_INLINE]] */
    @TargetApi(17)
    public UserPrefs(Context context, AppData appData) {
        String language;
        d.c.a.o0.a aVarB;
        boolean z;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String strA;
        StringBuilder sb;
        String str2;
        float f;
        int i5;
        int i6;
        StringBuilder sbA;
        String str3;
        int i7;
        this.a = (Activity) context;
        if (appData == null) {
            this.x1 = new AppData(context);
        } else {
            this.x1 = appData;
        }
        SharedPreferences sharedPreferencesA = j.a(context);
        this.x0 = sharedPreferencesA;
        int i8 = 1;
        AppData.T = !sharedPreferencesA.getString("gameDataLocation", "external").equals("external");
        String string = "";
        String string2 = this.x0.getString("localeOverride", "");
        this.z0 = q1.b("en");
        Locale locale = Resources.getSystem().getConfiguration().locale;
        Locale locale2 = Locale.getDefault();
        Locale localeB = locale != null ? locale : locale2;
        locale.getLanguage();
        locale2.getLanguage();
        g.b();
        localeB = TextUtils.isEmpty(string2) ? localeB : q1.b(string2);
        if (localeB == null) {
            localeB = this.z0;
        } else if (localeB.getLanguage().equals("zh")) {
            String country = localeB.getCountry();
            localeB = q1.b((country.equals("TW") || country.equals("HK") || country.equals("MO")) ? "zh_TW" : "zh_CN");
        }
        this.y0 = localeB;
        localeB.getLanguage();
        String country2 = localeB.getCountry();
        if (TextUtils.isEmpty(country2)) {
            language = localeB.getLanguage();
        } else {
            language = localeB.getLanguage() + "_" + country2;
        }
        this.A0 = language;
        this.x0.edit().putString("LocaleCode", this.A0).apply();
        z.a(this.A0);
        String[] stringArray = context.getResources().getStringArray(R.array.localeOverride_values);
        String[] strArr = new String[stringArray.length];
        int length = stringArray.length - 1;
        while (length > 0) {
            Locale localeB2 = q1.b(stringArray[length]);
            String displayName = localeB2.getDisplayName(localeB2);
            if (!(displayName == null || displayName.length() == 0)) {
                HashSet hashSet = new HashSet();
                char[] cArr = new char[i8];
                cArr[0] = ' ';
                hashSet.add(Integer.valueOf(Character.codePointAt(cArr, 0)));
                int length2 = displayName.length();
                int[] iArr = new int[length2];
                int iCharCount = 0;
                int i9 = 0;
                while (true) {
                    boolean z6 = true;
                    while (true) {
                        if (iCharCount >= length2) {
                            break;
                        }
                        int iCodePointAt = displayName.codePointAt(iCharCount);
                        if (hashSet.contains(Integer.valueOf(iCodePointAt))) {
                            iArr[i9] = iCodePointAt;
                            iCharCount += Character.charCount(iCodePointAt);
                            i9++;
                        } else if (z6) {
                            int titleCase = Character.toTitleCase(iCodePointAt);
                            iArr[i9] = titleCase;
                            iCharCount += Character.charCount(titleCase);
                            i9++;
                            z6 = false;
                        } else {
                            iArr[i9] = iCodePointAt;
                            iCharCount += Character.charCount(iCodePointAt);
                            i9++;
                        }
                    }
                }
                displayName = new String(iArr, 0, i9);
            }
            strArr[length] = displayName;
            length--;
            i8 = 1;
        }
        strArr[0] = context.getString(R.string.localeOverride_entrySystemDefault);
        int i10 = this.x0.getInt("emuCoreSelected", 0);
        this.P0 = i10;
        if (i10 >= this.y1.i() || this.P0 < 0) {
            this.P0 = 0;
            n(0);
            this.y1.f(this.P0);
        }
        this.y1.f(this.P0);
        this.R0 = this.y1.f();
        int i11 = this.x0.getInt("_SelectedDll", 0);
        this.Q0 = i11;
        if (i11 >= this.y1.e(this.P0)) {
            this.Q0 = 0;
            d.a.a.a.a.a(this.x0, "_SelectedDll", 0);
            aVarB = this.y1.a(this.P0);
            if (aVarB != null) {
                aVarB.b(this.Q0);
            }
        } else {
            aVarB = this.y1.b();
            if (aVarB != null) {
                aVarB.b(this.Q0);
            }
        }
        this.S0 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_TouchscreenCustomEnabled"), false);
        String strA2 = d.a.a.a.a.a(new StringBuilder(), this.R0, "_TouchscreenCustomDirModeNew");
        String string3 = this.x0.getString(strA2, null);
        if (TextUtils.isEmpty(string3)) {
            d.a.a.a.a.a(this.x0, strA2, "auto");
            string3 = "auto";
        }
        this.T0 = string3;
        d.c.a.o0.a aVarB2 = this.y1.b();
        this.U0 = this.T0.equals("auto") ? aVarB2 != null ? aVarB2.a() : "digital" : this.T0;
        String strA3 = d.a.a.a.a.a(new StringBuilder(), this.R0, "_TouchscreenCustomDirWays");
        String string4 = this.x0.getString(strA3, null);
        if (TextUtils.isEmpty(string4)) {
            string4 = "8ways";
            d.a.a.a.a.a(this.x0, strA3, "8ways");
        }
        this.V0 = string4;
        this.W0 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_InputMapCustomEnabled1"), false);
        this.X0 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_InputMapCustomEnabled2"), false);
        this.Y0 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_InputMapCustomEnabled3"), false);
        this.Z0 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_InputMapCustomEnabled4"), false);
        this.a1 = this.x0.getBoolean("gestureInputEnabled", true);
        this.b1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GesturesCustomEnabled"), true);
        this.c1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GestureDpadEnabled"), true);
        this.d1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GestureHideButtonEnabled"), true);
        this.e1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GestureHideBorderEnabled"), false);
        this.f1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GestureAreaSwapEnabled"), false);
        this.g1 = this.x0.getString(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GestureLayout"), "half_bottom");
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager == null || sensorManager.getDefaultSensor(1) == null) {
            z = false;
            this.m1 = false;
            this.n1 = false;
        } else {
            this.m1 = true;
            this.n1 = this.x0.getBoolean("sensorInputEnabled", true);
            z = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_SensorInputEnabled"), true);
        }
        this.o1 = z;
        AppData.o(context);
        this.N0 = AppData.q(context);
        this.O0 = AppData.p(context);
        this.F0 = this.y1.c(context);
        this.G0 = k();
        String strH = h();
        this.f1848b = strH;
        String strB = "temp";
        if (TextUtils.isEmpty(strH)) {
            str = "temp";
        } else {
            File file = new File(this.f1848b);
            String name = file.getName();
            strB = c.h.e.b.a.b(file);
            str = name;
        }
        this.H0 = d.a.a.a.a.a(new StringBuilder(), this.F0, "/", "saves");
        this.J0 = d.a.a.a.a.a(new StringBuilder(), this.H0, "/", "slots");
        this.K0 = d.a.a.a.a.a(new StringBuilder(), this.H0, "/", "auto");
        this.L0 = d.a.a.a.a.a(new StringBuilder(), this.H0, "/", "internal");
        StringBuilder sb2 = new StringBuilder();
        d.a.a.a.a.a(sb2, this.H0, "/", "manual", "/");
        sb2.append(strB);
        this.I0 = sb2.toString();
        this.M0 = d.a.a.a.a.a(new StringBuilder(), this.H0, "/controller");
        StringBuilder sb3 = new StringBuilder();
        d.a.a.a.a.a(sb3, this.K0, "/", strB, InstructionFileId.DOT);
        this.B0 = d.a.a.a.a.a(sb3, this.R0, ".sta");
        StringBuilder sb4 = new StringBuilder();
        d.a.a.a.a.a(sb4, this.K0, "/", strB, InstructionFileId.DOT);
        this.D0 = d.a.a.a.a.a(sb4, this.R0, ".cht");
        StringBuilder sb5 = new StringBuilder();
        d.a.a.a.a.a(sb5, this.K0, "/", strB, InstructionFileId.DOT);
        this.E0 = d.a.a.a.a.a(sb5, this.R0, "cfg");
        StringBuilder sb6 = new StringBuilder();
        d.a.a.a.a.a(sb6, this.K0, "/", str, InstructionFileId.DOT);
        this.C0 = d.a.a.a.a.a(sb6, this.R0, ".sta");
        this.f1849c = this.x0.getBoolean("touchscreenEnabled", true);
        this.f1850d = this.x0.getBoolean("touchscreenFeedback", false);
        if (this.x0.getBoolean("touchscreenAnimationEnabled", true)) {
            this.g = 3;
        } else {
            this.g = 0;
        }
        this.f1851e = this.x0.getBoolean("touchscreenIdleHide", true);
        this.f = this.x0.getInt("touchscreenHideTime", 8);
        this.h = a(this.x0, "touchscreenAutoHold", 0);
        SharedPreferences sharedPreferences = this.x0;
        HashSet hashSet2 = new HashSet();
        Iterator it = Arrays.asList(sharedPreferences.getString("touchscreenAutoHoldables", "").split("~")).iterator();
        while (it.hasNext()) {
            try {
                hashSet2.add(Integer.valueOf((String) it.next()));
            } catch (NumberFormatException unused) {
            }
        }
        this.i = Collections.unmodifiableSet(hashSet2);
        int i12 = this.x0.getInt("touchscreenTransparency", 100);
        this.j = (i12 * 255) / 100;
        this.k = i12 == 0;
        a(this.x0, "screenMenuButtonPosition", 0);
        this.l = this.x0.getInt("screenMenuTransparency", 80);
        this.n = this.x0.getInt("touchscreenAnalogDeadzone", 1);
        this.s = this.x0.getBoolean("inputEnabled1", true);
        this.t = this.x0.getBoolean("inputEnabled2", false);
        this.u = this.x0.getBoolean("inputEnabled3", false);
        this.v = this.x0.getBoolean("inputEnabled4", false);
        if (this.W0) {
            this.w = new e(b(this.P0, 1));
            this.A = a(this.P0, 1);
            i = c(this.P0, 1);
        } else {
            this.w = new e(h(1));
            this.A = g(1);
            i = i(1);
        }
        this.E = i;
        if (this.X0) {
            this.x = new e(b(this.P0, 2));
            this.B = a(this.P0, 2);
            i2 = c(this.P0, 2);
        } else {
            this.x = new e(h(2));
            this.B = g(2);
            i2 = i(2);
        }
        this.F = i2;
        if (this.Y0) {
            this.y = new e(b(this.P0, 3));
            this.C = a(this.P0, 3);
            i3 = c(this.P0, 3);
        } else {
            this.y = new e(h(3));
            this.C = g(3);
            i3 = i(3);
        }
        this.G = i3;
        if (this.Z0) {
            this.z = new e(b(this.P0, 4));
            this.D = a(this.P0, 4);
            i4 = c(this.P0, 4);
        } else {
            this.z = new e(h(4));
            this.D = g(4);
            i4 = i(4);
        }
        this.H = i4;
        this.I = new f(this.x0.getString("playerControllerMap", ""));
        this.l0 = this.x0.getBoolean("gameAudioEnabled", true);
        this.m0 = this.x0.getBoolean("audioLowLatency", false);
        this.n0 = this.x0.getBoolean("chanVolAdjustable", false);
        this.o0 = (Math.round((this.x0.getInt("chan1VolScale", 100) * 64.0f) / 100.0f) << 16) | Math.round((this.x0.getInt("chan2VolScale", 100) * 64.0f) / 100.0f);
        int iA = a(this.x0, "videoOrientationSet", -1);
        this.P = iA;
        if (iA != -1) {
            this.Q = iA;
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getWindowManager().getDefaultDisplay().getRotation() == 0) {
                iA = 1;
            } else if (activity.getWindowManager().getDefaultDisplay().getRotation() == 1) {
                iA = 0;
            } else if (activity.getWindowManager().getDefaultDisplay().getRotation() == 3) {
                iA = 8;
            } else if (activity.getWindowManager().getDefaultDisplay().getRotation() == 2) {
                iA = 9;
            }
            this.Q = iA;
        } else {
            iA = 1;
            this.Q = iA;
        }
        this.R = a(this.x0, "videoPosition", 16);
        this.U = a(this.x0, "videoResolution", 0);
        this.S = this.x0.getString("videoScaling", "zoom").equals("stretch") ? 1 : 0;
        this.T = a(this.x0, "videoFilter", 0);
        int iA2 = a(this.x0, "videoHardwareType", -1);
        this.b0 = iA2 > -2;
        iA2 = iA2 < 0 ? appData.f.f1842d : iA2;
        this.a0 = iA2;
        float fA = -3.0f;
        if (iA2 != 0) {
            if (iA2 == 1) {
                fA = 0.2f;
            } else if (iA2 == 2) {
                fA = -1.5f;
            } else if (iA2 == 3) {
                fA = -0.2f;
            } else if (iA2 != 4) {
                fA = iA2 != 5 ? c.h.e.b.a.a(this.x0.getString("videoPolygonOffset", "-3.0"), -3.0f) : -2.0f;
            } else {
                fA = -0.001f;
            }
        }
        this.c0 = fA;
        this.d0 = this.x0.getBoolean("enableBlitScreenWorkaround", false);
        this.V = (this.x0.getInt("videoActionBarTransparency", 90) * 255) / 100;
        this.Z = this.x0.getBoolean("videoFpsDisplayEnabled", false);
        this.Y = 15;
        this.x0.getBoolean("videoRgba8888", false);
        if (this.x1.j) {
            z2 = true;
            z3 = this.x0.getBoolean("audioReverbEnabled", true);
        } else {
            z2 = true;
            Log.e(EmuFunctionJni.LOG_TAG, "Audio reverb permission fail.");
            z3 = false;
        }
        this.e0 = z3;
        this.f0 = this.x0.getBoolean("fileExtractorPromptEnabled", z2);
        this.g0 = this.x0.getBoolean("fileExtractorSingleSkipEnabled", z2);
        this.h0 = this.x0.getBoolean("fileExtractorNewFolderEnabled", false);
        if (((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 4) {
            Log.i(EmuFunctionJni.LOG_TAG, "Running on a TV Device");
            z4 = true;
        } else {
            Log.i(EmuFunctionJni.LOG_TAG, "Running on a non-TV Device");
            z4 = false;
        }
        this.i0 = z4;
        if (context.getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
            Log.i(EmuFunctionJni.LOG_TAG, "Device has a touch screen.");
            z5 = true;
        } else {
            Log.i(EmuFunctionJni.LOG_TAG, "Device hasn't touch screen.");
            z5 = false;
        }
        this.j0 = z5;
        this.k0 = AppData.D && !this.i0;
        this.W = this.x0.getBoolean("videoImmersiveMode", true);
        this.X = this.x0.getBoolean("videoPaddingNavBar", true);
        if (this.f1849c) {
            String strB2 = this.U0;
            String string5 = this.x0.getString("touchscreenHeight", "");
            if (!TextUtils.isEmpty(string5)) {
                strB2 = d.a.a.a.a.b(strB2, string5);
            } else if (context instanceof Activity) {
                if (q1.a((Activity) context) || (i7 = this.Q) == 1 || i7 == 9) {
                    sbA = d.a.a.a.a.a(strB2);
                    str3 = "_half";
                } else {
                    sbA = d.a.a.a.a.a(strB2);
                    str3 = "_full";
                }
                sbA.append(str3);
                strB2 = sbA.toString();
            }
            strA = d.a.a.a.a.a(new StringBuilder(), this.x1.u, strB2);
            this.p = d.a.a.a.a.a(new StringBuilder(), this.x1.r, "/", "touch.cfg");
        } else {
            strA = "";
        }
        this.q = d.a.a.a.a.b(strA, ".ini");
        if (this.w1.i) {
            int i13 = this.Q;
            if (i13 == 1 || i13 == 9) {
                sb = new StringBuilder();
                sb.append(this.M0);
                sb.append("/custom_touch_");
                sb.append(this.U0);
                str2 = "_portrait.ini";
            } else {
                sb = new StringBuilder();
                sb.append(this.M0);
                sb.append("/custom_touch_");
                sb.append(this.U0);
                str2 = "_landscape.ini";
            }
        } else {
            int i14 = this.Q;
            if (i14 == 1 || i14 == 9) {
                sb = new StringBuilder();
                sb.append(this.L0);
                str2 = "/custom_touch_portrait.ini";
            } else {
                sb = new StringBuilder();
                sb.append(this.L0);
                str2 = "/custom_touch_landscape.ini";
            }
        }
        sb.append(str2);
        this.r = sb.toString();
        if (this.f1849c) {
            string = this.x0.getString("touchscreenStyle", "outline_simple");
            this.J = string;
        } else {
            this.J = this.x0.getString("touchscreenStyle", "outline_simple");
        }
        this.o = string;
        this.m = this.x0.getInt("touchscreenScale", 100) / 100.0f;
        this.K = this.s || this.f1849c || this.W0;
        this.L = this.t || this.X0;
        this.M = this.u || this.Y0;
        this.N = this.v || this.Z0;
        this.I.a((((((this.s || this.W0) ? 1 : 0) + 0) + ((this.t || this.X0) ? 1 : 0)) + ((this.u || this.Y0) ? 1 : 0)) + ((this.v || this.Z0) ? 1 : 0) > 1 && !this.x0.getBoolean("inputShareController", false));
        boolean z7 = this.x0.getBoolean("inputBackMappable", false);
        ArrayList arrayList = new ArrayList();
        if (!this.x1.f.f1843e && !z7) {
            arrayList.add(4);
        }
        this.O = Collections.unmodifiableList(arrayList);
        d.c.a.o0.a aVarB3 = this.y1.b();
        if (aVarB3 != null) {
            int iF = aVarB3.f();
            int iC = aVarB3.c();
            f = iF / iC;
            i6 = iC;
            i5 = iF;
        } else {
            f = 1.33f;
            i5 = 320;
            i6 = 240;
        }
        a(context, 3, f, i5, i6, 0, 0);
    }

    public static int a(SharedPreferences sharedPreferences, String str, int i) {
        try {
            return Integer.parseInt(sharedPreferences.getString(str, String.valueOf(i)));
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String a(Context context) {
        SharedPreferences sharedPreferencesA = j.a(context);
        if (sharedPreferencesA == null) {
            return null;
        }
        return sharedPreferencesA.getString("LocaleCode", "");
    }

    public boolean A() {
        int i = this.Q;
        return i == 1 || i == 9;
    }

    public boolean B() {
        String strU = u();
        if (TextUtils.isEmpty(strU)) {
            return false;
        }
        return strU.equals(AppData.e());
    }

    public void C() {
        d.a.a.a.a.a(this.x0, "UserInfo", c.s().m());
    }

    public void D() {
        int i = this.x0.getInt("emuCoreSelected", 0);
        if (i >= this.y1.i()) {
            d.a.a.a.a.a(this.x0, "emuCoreSelected", 0);
            this.y1.f(0);
            i = 0;
        }
        this.y1.f(i);
        this.R0 = this.y1.f();
        String strA = d.a.a.a.a.a(new StringBuilder(), this.R0, "_SelectedDll");
        int i2 = this.x0.getInt(strA, 0);
        if (i2 < this.y1.e(i)) {
            d.c.a.o0.a aVarB = this.y1.b();
            if (aVarB != null) {
                aVarB.b(i2);
                return;
            }
            return;
        }
        d.a.a.a.a.a(this.x0, strA, 0);
        d.c.a.o0.a aVarA = this.y1.a(i);
        if (aVarA != null) {
            aVarA.b(0);
        }
    }

    public void E() {
        d.a.a.a.a.a(this.x0, "playerControllerMap", this.I.a());
    }

    public void F() {
        if (this.x0 != null) {
            g.b();
            this.x0.edit().commit();
        }
    }

    public int a(int i) {
        return this.x0.getInt(c.s().b(i) + "_audioReverb", 0);
    }

    public int a(int i, int i2) {
        return a("%1$s_inputDeadzone%2$d", c.s().b(i), i2, 0);
    }

    public int a(String str, int i) {
        try {
            return this.x0.getInt(str, i);
        } catch (ClassCastException unused) {
            return i;
        }
    }

    public int a(String str, int i, int i2) {
        try {
            return this.x0.getInt(String.format(Locale.US, str, Integer.valueOf(i)), i2);
        } catch (ClassCastException unused) {
            return i2;
        }
    }

    public int a(String str, String str2, int i, int i2) {
        try {
            return this.x0.getInt(String.format(Locale.US, str, str2, Integer.valueOf(i)), i2);
        } catch (ClassCastException unused) {
            return i2;
        }
    }

    @TargetApi(17)
    public RectF a(Context context, int i, int i2) {
        int iF;
        int iC;
        int i3 = 0;
        if (i == 0 || i2 == 0) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
            Point point = new Point(0, 0);
            if (defaultDisplay == null) {
                point.set(1080, 720);
            } else if (AppData.K && this.W) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
            int i4 = point.x;
            i2 = point.y;
            i = i4;
        }
        d.c.a.o0.a aVarB = c.s().b();
        if (aVarB != null) {
            iF = aVarB.f();
            iC = aVarB.c();
        } else {
            iF = i;
            iC = i2;
        }
        float f = iC / iF;
        float f2 = i2;
        float f3 = i;
        boolean z = f2 / f3 > f;
        Log.d(EmuFunctionJni.LOG_TAG, "[JAVA] EMU default aspect=" + f);
        int iRound = z ? i : Math.round(f2 / f);
        int iRound2 = z ? Math.round(f3 * f) : i2;
        int i5 = this.U;
        if (i5 == 0) {
            if (this.S == 1) {
                iRound = i;
            }
            if (this.S == 1) {
                iRound2 = i2;
            }
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    iF *= 2;
                    iC *= 2;
                } else if (i5 == 3) {
                    iF *= 3;
                    iC *= 3;
                } else if (i5 != 4) {
                    iC = iRound2;
                    iF = iRound;
                } else {
                    iF *= 4;
                    iC *= 4;
                }
            }
            if (iF <= i && iC <= i2) {
                iRound2 = iC;
                iRound = iF;
            }
        }
        int i6 = (i - iRound) / 2;
        int i7 = this.R;
        if (i7 == 16) {
            i3 = (i2 - iRound2) / 2;
        } else if (i7 == 80) {
            i3 = i2 - iRound2;
        }
        return new RectF(i6, i3, (i6 + iRound) - 1, (i3 + iRound2) - 1);
    }

    public String a(int i, String str) {
        String strB = c.s().b(i);
        String str2 = e.f2445b.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1";
        }
        return a("%1$s_%2$s_DefInputMapString", strB, str, str2);
    }

    public String a(int i, boolean z) {
        StringBuilder sbA;
        String str;
        String strB = c.s().b(i);
        if (z) {
            sbA = d.a.a.a.a.a(strB);
            str = "_SaveSlot";
        } else {
            sbA = d.a.a.a.a.a(strB);
            str = "_LoadSlot";
        }
        sbA.append(str);
        return this.J0 + "/" + c.h.e.b.a.b(new File(this.f1848b)) + InstructionFileId.DOT + strB + ".sta" + this.x0.getInt(sbA.toString(), 0);
    }

    public String a(String str) {
        String strF = c.s().f();
        String str2 = e.f2445b.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1";
        }
        return a("%1$s_%2$s_DefInputMapString", strF, str, str2);
    }

    public String a(String str, int i, String str2) {
        try {
            return this.x0.getString(String.format(Locale.US, str, Integer.valueOf(i)), str2);
        } catch (ClassCastException unused) {
            return str2;
        }
    }

    public String a(String str, String str2) {
        if (str.startsWith("$")) {
            return str.substring(1);
        }
        String strA = d.c.a.o0.f.a(this.a, str);
        if (strA != null) {
            return strA;
        }
        ResourceBundle resourceBundleA = c.s().a(this.x1.x, this.y0, this.z0);
        if (resourceBundleA != null) {
            try {
                return resourceBundleA.getString(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str2;
    }

    public String a(String str, String str2, int i) {
        if (str.startsWith("$")) {
            return str.substring(1);
        }
        Integer num = d.c.a.o0.f.a.get(str);
        if (num != null) {
            return this.a.getResources().getString(num.intValue());
        }
        ResourceBundle resourceBundleA = c.s().a(i, this.x1.x, this.y0, this.z0);
        if (resourceBundleA != null) {
            try {
                return resourceBundleA.getString(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str2;
    }

    public String a(String str, String str2, int i, String str3) {
        try {
            return this.x0.getString(String.format(Locale.US, str, str2, Integer.valueOf(i)), str3);
        } catch (ClassCastException unused) {
            return str3;
        }
    }

    public String a(String str, String str2, String str3, String str4) {
        try {
            return this.x0.getString(String.format(Locale.US, str, str2, str3), str4);
        } catch (ClassCastException unused) {
            return str4;
        }
    }

    public String a(boolean z) {
        return AppData.a(z ? "RVxHMSAnWlVQXl1LLS9VF1AoWTBLXFYkV04HBWgxIUZH" : "RVxHMSAnWlVQXl1LLS9VF1AoWTBLXFYkV04HBQ", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
    }

    public void a() {
        this.x0.edit().putLong("cloudInfoTime", System.currentTimeMillis()).apply();
    }

    public void a(int i, int i2, int i3) {
        b("%1$s_inputDeadzone%2$d", c.s().b(i), i2, i3);
    }

    public void a(int i, int i2, String str) {
        b("%1$s_inputMapStringNew%2$d", c.s().b(i), i2, str);
    }

    public void a(int i, ArrayDeque<String> arrayDeque) {
        String strB = c.s().b(i);
        if (arrayDeque == null) {
            return;
        }
        for (int i2 = 0; i2 < 10; i2++) {
            String strPollFirst = arrayDeque.pollFirst();
            if (strPollFirst == null) {
                strPollFirst = "";
            }
            b("%1$s_recentGame%2$d", strB, i2, strPollFirst);
        }
    }

    public void a(Context context, int i, float f, int i2, int i3, int i4, int i5) {
        float f2;
        float f3;
        int i6;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point(i4, i5);
        if (point.x == 0 || point.y == 0) {
            if (defaultDisplay == null) {
                point.set(1080, 720);
            } else if (AppData.K && this.W) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
        }
        int i7 = point.x;
        int i8 = point.y;
        this.p0 = i7;
        this.q0 = i8;
        if (i == 1) {
            f3 = 0.75f;
        } else if (i == 2) {
            f3 = 0.5625f;
        } else {
            if (i != 3 && f > 0.0f) {
                f2 = 1.0f;
            } else {
                f2 = i3;
                f = i2;
            }
            f3 = f2 / f;
        }
        float f4 = i8;
        float f5 = i7;
        boolean z = f4 / f5 > f3;
        g.b();
        int iRound = z ? i7 : Math.round(f4 / f3);
        int iRound2 = z ? Math.round(f5 * f3) : i8;
        this.r0 = i2;
        this.s0 = i3;
        int i9 = this.U;
        if (i9 == 0) {
            if (this.S != 1) {
                i7 = iRound;
            }
            this.t0 = i7;
            if (this.S != 1) {
                i8 = iRound2;
            }
            this.u0 = i8;
        } else {
            if (i9 != 1) {
                if (i9 == 2) {
                    i2 *= 2;
                    i3 *= 2;
                } else if (i9 == 3) {
                    i2 *= 3;
                    i3 *= 3;
                } else if (i9 != 4) {
                    i3 = iRound2;
                    i2 = iRound;
                } else {
                    i2 *= 4;
                    i3 *= 4;
                }
            }
            if (i2 > i7 || i3 > i8) {
                this.t0 = iRound;
                this.u0 = iRound2;
            } else {
                this.t0 = i2;
                this.u0 = i3;
            }
        }
        this.v0 = (this.p0 - this.t0) / 2;
        int i10 = this.R;
        if (i10 == 16) {
            i6 = (this.q0 - this.u0) / 2;
        } else {
            if (i10 != 80) {
                this.w0 = 0;
                return;
            }
            i6 = this.q0 - this.u0;
        }
        this.w0 = i6;
    }

    public void a(String str, float f) {
        this.x0.edit().putFloat(str, f).apply();
    }

    public void a(int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        this.x0.edit().putInt("LocaleData0", iArr[0]).apply();
        this.x0.edit().putInt("LocaleData1", iArr[1]).apply();
        this.x0.edit().putInt("LocaleData2", iArr[2]).apply();
        this.x0.edit().putInt("LocaleData3", iArr[3]).apply();
        this.x0.edit().putInt("LocaleData4", iArr[4]).apply();
    }

    public boolean a(String str, boolean z) {
        try {
            return this.x0.getBoolean(str, z);
        } catch (ClassCastException unused) {
            return z;
        }
    }

    public boolean a(List<String> list) {
        boolean z = false;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.x0.edit().remove(it.next()).apply();
            z = true;
        }
        return z;
    }

    public String b(int i, int i2) {
        String strB = c.s().b(i);
        String strA = a(i, "DEFAULT");
        if (TextUtils.isEmpty(strA)) {
            strA = "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1";
        }
        String strA2 = a("%1$s_inputMapStringNew%2$d", strB, i2, strA);
        if (strA2 != null) {
            return strA2;
        }
        String strA3 = a("%1$s_inputMapString%2$d", strB, i2, (String) null);
        if (strA3 == null) {
            return strA;
        }
        String strB2 = e.b(strA3);
        a(i, i2, strB2);
        return strB2;
    }

    public String b(String str) {
        if (str.startsWith("$")) {
            return str.substring(1);
        }
        String strA = d.c.a.o0.f.a(this.a, str);
        if (strA != null) {
            return strA;
        }
        ResourceBundle resourceBundleA = c.s().a(this.x1.x, this.y0, this.z0);
        if (resourceBundleA != null) {
            try {
                return resourceBundleA.getString(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str;
    }

    public String b(String str, int i) {
        if (str.startsWith("$")) {
            return str.substring(1);
        }
        String strA = d.c.a.o0.f.a(this.a, str);
        if (strA != null) {
            return strA;
        }
        ResourceBundle resourceBundleA = c.s().a(i, this.x1.x, this.y0, this.z0);
        if (resourceBundleA != null) {
            try {
                return resourceBundleA.getString(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str;
    }

    public String b(String str, String str2) {
        try {
            return this.x0.getString(str, str2);
        } catch (ClassCastException unused) {
            return str2;
        }
    }

    public void b() {
        this.h1 = this.x0.getFloat("gesturesAngleTolerance", 0.8f);
        this.i1 = this.x0.getInt("gesturesStrokeDeadZone", 4);
        this.j1 = this.x0.getInt("gesturesDebounceTime", 1);
        this.k1 = this.x0.getInt("gesturesAnalogStrokeMin", 4);
        this.l1 = this.x0.getInt("gesturesAnalogStrokeMax", 10);
    }

    public void b(int i, int i2, int i3) {
        b("%1$s_inputSensitivity%2$d", c.s().b(i), i2, i3);
    }

    public void b(int i, String str) {
        d.a.a.a.a.a(this.x0, c.s().b(i) + "_GestureCustomMap", str);
    }

    public void b(String str, int i, int i2) {
        d.a.a.a.a.a(this.x0, String.format(Locale.US, str, Integer.valueOf(i)), i2);
    }

    public void b(String str, String str2, int i, int i2) {
        d.a.a.a.a.a(this.x0, String.format(Locale.US, str, str2, Integer.valueOf(i)), i2);
    }

    public void b(String str, String str2, int i, String str3) {
        d.a.a.a.a.a(this.x0, String.format(Locale.US, str, str2, Integer.valueOf(i)), str3);
    }

    public void b(String str, boolean z) {
        d.a.a.a.a.a(this.x0, str, z);
    }

    public void b(boolean z) {
        d.a.a.a.a.a(this.x0, "gestureActionEnabled", z);
    }

    public boolean b(int i) {
        return this.x0.getBoolean("inputEnabled" + i, true);
    }

    public int c(int i) {
        int i2 = 0;
        if (i == 1) {
            if (this.U0.equals("analog")) {
                i2 = 256;
            } else if (this.U0.equals("digital")) {
                i2 = 512;
            } else if (this.U0.equals("both")) {
                i2 = 768;
            }
            if (this.V0.equals("8ways")) {
                i2 |= 1024;
            } else if (this.V0.equals("4ways")) {
                i2 |= 2048;
            }
        }
        return (a("inputPakTypeNew%1$d", i, 2) & 255) | i2;
    }

    public int c(int i, int i2) {
        return a("%1$s_inputSensitivity%2$d", c.s().b(i), i2, 100);
    }

    public String c() {
        return d.a.a.a.a.a(new StringBuilder(), this.R0, "_ApplyGameCheats");
    }

    public String c(String str) {
        return this.x0.getString(c.s().f() + "_romRunningPath", str);
    }

    public void c(int i, String str) {
        d.a.a.a.a.a(this.x0, String.format(Locale.US, "inputMapStringNew%1$d", Integer.valueOf(i)), str);
    }

    public void c(String str, int i) {
        d.a.a.a.a.a(this.x0, str, i);
    }

    public void c(String str, String str2) {
        d.a.a.a.a.a(this.x0, str, str2);
    }

    public void c(boolean z) {
        SharedPreferences sharedPreferences;
        String strA = "sensorAnalogStrokeMax";
        if (z) {
            this.q1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorPitchEnabled"), true);
            this.p1 = this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorRollEnabled"), false);
            this.r1 = this.x0.getFloat(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorAngleTolerance"), 0.8f);
            this.s1 = this.x0.getFloat(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorAngleDeadZone"), 5.0f);
            this.t1 = this.x0.getInt(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorDebounceTime"), 4);
            this.u1 = this.x0.getFloat(d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorAnalogStrokeMin"), 5.0f);
            sharedPreferences = this.x0;
            strA = d.a.a.a.a.a(new StringBuilder(), this.R0, "_", "sensorAnalogStrokeMax");
        } else {
            this.q1 = this.x0.getBoolean("sensorPitchEnabled", true);
            this.p1 = this.x0.getBoolean("sensorRollEnabled", false);
            this.r1 = this.x0.getFloat("sensorAngleTolerance", 0.8f);
            this.s1 = this.x0.getFloat("sensorAngleDeadZone", 5.0f);
            this.t1 = this.x0.getInt("sensorDebounceTime", 4);
            this.u1 = this.x0.getFloat("sensorAnalogStrokeMin", 5.0f);
            sharedPreferences = this.x0;
        }
        this.v1 = sharedPreferences.getFloat(strA, 25.0f);
    }

    public String d() {
        return d.a.a.a.a.a(new StringBuilder(), this.R0, "_ApplyRomFilter");
    }

    public String d(int i) {
        String string = this.x0.getString(c.s().b(i) + "_GestureDefaultMap", null);
        return string == null ? "0:4,1:3,2:2,3:1,6:9,7:10,8:11,9:12,10:13,11:14,12:15,13:16,16:6,17:7,18:5,19:8" : string;
    }

    public String d(int i, int i2) {
        return this.J0 + "/" + c.h.e.b.a.b(new File(this.f1848b)) + InstructionFileId.DOT + c.s().b(i) + ".sta" + i2;
    }

    public void d(String str) {
        d.a.a.a.a.a(this.x0, d.a.a.a.a.a(new StringBuilder(), this.R0, "_CurrentGame"), str);
    }

    public String e(int i) {
        return this.x0.getString(this.y1.b(i) + "_GameDir", "");
    }

    public void e(int i, int i2) {
        d.a.a.a.a.a(this.x0, c.s().b(i) + "_LoadSlot", i2);
    }

    public void e(String str) {
        d.a.a.a.a.a(this.x0, d.a.a.a.a.a(new StringBuilder(), this.R0, "_GameDir"), str);
    }

    public int[] e() {
        return m1.a(b(this.R0 + "_TouchscreenButtonsIndexes", (String) null), "~");
    }

    public int f() {
        return this.x0.getInt("cloudDefenceVersion", 0);
    }

    public String f(int i) {
        String string = this.x0.getString(c.s().b(i) + "_GestureCustomMap", null);
        return string == null ? d(i) : string;
    }

    public void f(int i, int i2) {
        d.a.a.a.a.a(this.x0, c.s().b(i) + "_SaveSlot", i2);
    }

    public int g() {
        return this.x0.getInt("cloudVersion", -1);
    }

    public int g(int i) {
        return a("inputDeadzone%1$d", i, 0);
    }

    public String h() {
        return this.x0.getString(d.a.a.a.a.a(new StringBuilder(), this.R0, "_CurrentGame"), "");
    }

    public String h(int i) {
        String strA = a("inputMapStringNew%1$d", i, (String) null);
        if (strA != null) {
            return strA;
        }
        String strA2 = a("inputMapString%1$d", i, (String) null);
        if (strA2 == null) {
            return "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1";
        }
        String strB = e.b(strA2);
        c(i, strB);
        return strB;
    }

    public int i(int i) {
        return a("inputSensitivity%1$d", i, 100);
    }

    public String i() {
        String str;
        String strReplace;
        boolean z = false;
        if (d.c.a.s0.a.a().j) {
            str = this.p;
            if (str != null && d.a.a.a.a.b(str)) {
                z = true;
            }
        } else {
            str = null;
        }
        if (z) {
            return str;
        }
        String str2 = this.q;
        if (!str2.endsWith("_half.ini")) {
            return str2;
        }
        int i = this.Q;
        if (i != 1 && i != 9) {
            return str2;
        }
        if (this.q0 >= 800) {
            strReplace = str2.replace(".ini", "_port.ini");
            if (!d.a.a.a.a.b(strReplace)) {
                return str2;
            }
        } else {
            if (!str2.endsWith("both_half.ini")) {
                return str2;
            }
            strReplace = str2.replace(".ini", "_small.ini");
            if (!d.a.a.a.a.b(strReplace)) {
                return str2;
            }
        }
        return strReplace;
    }

    public int j(int i) {
        return a("inputPakTypeNew%1$d", i, 2);
    }

    public boolean j() {
        return this.x0.getBoolean("gestureActionEnabled", false) || EmuFunction.isFullVersion();
    }

    public String k() {
        return this.x0.getString(d.a.a.a.a.a(new StringBuilder(), this.R0, "_GameDir"), "");
    }

    public ArrayDeque<String> k(int i) {
        String strB = c.s().b(i);
        ArrayDeque<String> arrayDeque = new ArrayDeque<>(10);
        for (int i2 = 0; i2 < 10; i2++) {
            arrayDeque.addLast(a("%1$s_recentGame%2$d", strB, i2, ""));
        }
        return arrayDeque;
    }

    public String l() {
        return d.a.a.a.a.a(new StringBuilder(), this.R0, "_GameDir");
    }

    public void l(int i) {
        this.x0.edit().putInt("cloudDefenceVersion", i);
    }

    public String m() {
        return b(this.R0 + "_TouchscreenCustomButtonsSel", (String) null);
    }

    public void m(int i) {
        d.a.a.a.a.a(this.x0, "cloudVersion", i);
    }

    public String n() {
        return this.x0.getString(c.s().f() + "_lastRom", "");
    }

    public void n(int i) {
        d.a.a.a.a.a(this.x0, "emuCoreSelected", i);
    }

    public String o() {
        return this.x0.getString(c.s().f() + "_lastRomId", "");
    }

    public int[] p() {
        return new int[]{this.x0.getInt("LocaleData0", 0), this.x0.getInt("LocaleData1", 0), this.x0.getInt("LocaleData2", 0), this.x0.getInt("LocaleData3", 0), this.x0.getInt("LocaleData4", 0)};
    }

    public String q() {
        String str;
        boolean z = false;
        if (d.c.a.s0.a.a().j) {
            str = this.p;
            if (str != null && d.a.a.a.a.b(str)) {
                z = true;
            }
        } else {
            str = null;
        }
        if (z) {
            return str;
        }
        String strA = d.a.a.a.a.a(new StringBuilder(), this.x1.u, "both_full.ini");
        if (d.a.a.a.a.b(strA)) {
            return strA;
        }
        String strA2 = d.a.a.a.a.a(new StringBuilder(), this.x1.u, "analog_full.ini");
        return !d.a.a.a.a.b(strA2) ? d.a.a.a.a.a(new StringBuilder(), this.x1.u, "digital_full.ini") : strA2;
    }

    public boolean r() {
        return a("playerMapReminder", true);
    }

    public String s() {
        if (TextUtils.isEmpty(this.f1848b)) {
            return null;
        }
        String name = new File(this.f1848b).getName();
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        d.a.a.a.a.a(sb, this.R0, "_", "cheat", "_");
        sb.append(name);
        return this.x0.getString(sb.toString(), null);
    }

    public boolean t() {
        return this.x0.getBoolean("sensorInputEnabled", true);
    }

    public String u() {
        return this.x0.getString("actionUserName", "");
    }

    public boolean v() {
        return this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_AnalogDpadOctagonConstraints"), this.y1.b().d().equals("octagonal"));
    }

    public boolean w() {
        return this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_ApplyGameCheats"), false);
    }

    public boolean x() {
        return this.x0.getBoolean(d.a.a.a.a.a(new StringBuilder(), this.R0, "_ApplyRomFilter"), true);
    }

    public boolean y() {
        if (this.w1.g) {
            return true;
        }
        return System.currentTimeMillis() - this.x0.getLong("cloudInfoTime", 0L) >= 3600000;
    }

    public boolean z() {
        return ((this.s || this.W0) && !this.I.a(1)) || ((this.t || this.X0) && !this.I.a(2)) || ((this.u || this.Y0) && !this.I.a(3)) || ((this.v || this.Z0) && !this.I.a(4));
    }
}
