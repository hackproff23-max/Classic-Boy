package com.portableandroid.classicboy.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.EmuFunctionJni;
import d.a.a.a.a;
import d.c.a.o0.c;
import d.c.a.s0.b;
import d.c.a.s0.e;
import d.c.a.s0.f;
import d.c.a.s0.g;
import d.c.a.s0.m;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class N64Data {
    public final UserPrefs.b A;
    public final UserPrefs.b B;
    public final boolean C;
    public final g D;
    public final boolean E;
    public final boolean F;
    public final int G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final String Q;
    public final String R;
    public final boolean S;
    public final boolean T;
    public final f U;
    public final e V;
    public final int W;
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public Context a;
    public final int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1844b;
    public final int b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UserPrefs f1845c;
    public final int c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f1846d;
    public final boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1847e;
    public final boolean e0;
    public final String f;
    public final String f0;
    public final String g;
    public final String g0;
    public final String h;
    public final String h0;
    public final String i;
    public final String i0;
    public final String j;
    public final String k;
    public final String l;
    public String m;
    public String n;
    public boolean o;
    public String p;
    public String q;
    public String r;
    public final int s;
    public final int t;
    public final m u;
    public final String v;
    public final boolean w;
    public final String x;
    public final boolean y;
    public final UserPrefs.b z;

    /* JADX WARN: Code duplicated, block: B:113:0x034a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0354  */
    /* JADX WARN: Code duplicated, block: B:117:0x0388  */
    /* JADX WARN: Code duplicated, block: B:118:0x038a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0467  */
    /* JADX WARN: Code duplicated, block: B:122:0x0474  */
    /* JADX WARN: Code duplicated, block: B:125:0x0495  */
    /* JADX WARN: Code duplicated, block: B:126:0x0498  */
    /* JADX WARN: Code duplicated, block: B:129:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:130:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:133:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:134:0x0501  */
    /* JADX WARN: Code duplicated, block: B:148:0x0552  */
    /* JADX WARN: Code duplicated, block: B:149:0x0559  */
    /* JADX WARN: Code duplicated, block: B:153:0x0594 A[LOOP:0: B:151:0x058e->B:153:0x0594, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:159:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:162:0x052f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public N64Data(Context context, String str, AppData appData, UserPrefs userPrefs) {
        SharedPreferences sharedPreferences;
        String str2;
        String strA;
        UserPrefs.b bVar;
        int iA;
        boolean z;
        UserPrefs userPrefs2;
        int i;
        int i2;
        SharedPreferences sharedPreferences2;
        AudioManager audioManager;
        boolean zEquals;
        int i3;
        boolean zEquals2;
        String str3;
        String str4;
        File file;
        File file2;
        d.c.a.v0.g.b();
        this.a = context;
        this.f1845c = userPrefs;
        this.f1846d = userPrefs.x0;
        this.f1844b = c.s();
        this.f0 = a.a(new StringBuilder(), appData.r, "/emulation.cfg");
        String strA2 = this.f1844b.a(context, "config");
        new File(strA2).mkdirs();
        this.f1847e = strA2;
        String strA3 = this.f1844b.a(context, "data");
        new File(strA3).mkdirs();
        this.f = strA3;
        String strA4 = this.f1844b.a(context, "temp");
        new File(strA4).mkdirs();
        this.g = strA4;
        this.h = a.a(new StringBuilder(), this.f1847e, "/mupen64plus.cfg");
        this.i = AppData.a(context, this.f1844b.p());
        this.j = a.a(new StringBuilder(), this.i, "/libmupen64plus-core.so");
        this.k = a.a(new StringBuilder(), this.i, "/libmupen64plus-input-android.so");
        this.l = a.a(new StringBuilder(), this.i, "/libmupen64plus-input-raphnet.so");
        this.m = EmuFunctionJni.getHeaderCRC(str);
        this.n = EmuFunctionJni.getHeaderName(str);
        this.f1844b.c(context);
        this.f1844b.a(context, "data");
        this.r = this.f1844b.a(context, "screenshots");
        UserPrefs userPrefs3 = this.f1845c;
        String str5 = userPrefs3.H0;
        String str6 = userPrefs3.K0;
        this.q = userPrefs3.J0;
        this.p = userPrefs3.L0;
        String str7 = userPrefs3.I0;
        int iIndexOf = str.indexOf(InstructionFileId.DOT);
        int i4 = 0;
        str = iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
        String str8 = this.n;
        String lowerCase = !TextUtils.isEmpty(str8) ? str8.toLowerCase() : "";
        String lowerCase2 = !TextUtils.isEmpty(str) ? str.toLowerCase() : "";
        this.o = lowerCase.equals("Body Harvest".toLowerCase()) || lowerCase.equals("BOMBERMAN64".toLowerCase()) || lowerCase.equals("DARK RIFT".toLowerCase()) || lowerCase.equals("DR.MARIO 64".toLowerCase()) || lowerCase.equals("DUKE NUKEM".toLowerCase()) || lowerCase.equals("DUKE".toLowerCase()) || lowerCase.contains("F1 POLE POSITION 64".toLowerCase()) || lowerCase.equals("Forsaken".toLowerCase()) || lowerCase.contains("I.S.S.".toLowerCase()) || lowerCase.contains("I S S".toLowerCase()) || lowerCase.equals("Kirby64".toLowerCase()) || lowerCase.equals("MGAH VOL1".toLowerCase()) || lowerCase.equals("MISCHIEF MAKERS".toLowerCase()) || lowerCase.equals("MS. PAC-MAN MM".toLowerCase()) || lowerCase.contains("POKEMON STADIUM".toLowerCase()) || lowerCase.equals("PUZZLE LEAGUE N64".toLowerCase()) || lowerCase.contains("TETRIS".toLowerCase()) || lowerCase.contains("TONY HAWK".toLowerCase()) || lowerCase.contains("THPS".toLowerCase()) || lowerCase.contains("Turok".toLowerCase()) || lowerCase.equals("VIOLENCEKILLER".toLowerCase()) || lowerCase.equals("NBA HANGTIME".toLowerCase()) || lowerCase.contains("WWF".toLowerCase()) || lowerCase2.contains("WRESTL".toLowerCase()) || lowerCase2.contains("WCW".toLowerCase()) || lowerCase.equals("wetrix".toLowerCase());
        String str9 = "Glide64-Fast";
        if (AppData.J) {
            String strM = AppData.m(this.a);
            if (AppData.c()) {
                str9 = "GlideN64-Very-Accurate";
            } else if (strM.equals("3.1") || strM.equals("3.2")) {
                str9 = "Glide64-Accurate";
            }
        }
        if (AppData.J) {
            sharedPreferences = this.f1846d;
            str2 = "N64_EmuProfile";
        } else {
            sharedPreferences = this.f1846d;
            str2 = "N64_EmuProfileLow";
        }
        String string = sharedPreferences.getString(str2, str9);
        b bVar2 = new b(this.f0);
        String string2 = this.f1846d.getString("emulationProfile", string);
        d.c.a.v0.g.b();
        this.u = new m(true, bVar2.a(string2));
        String string3 = this.f1846d.getString("N64_r4300Emulator", "default");
        this.v = string3.equals("default") ? this.u.a("r4300Emulator", "2") : string3;
        String string4 = this.f1846d.getString("N64_videoPlugin", "default");
        if (string4.equals("default")) {
            this.z = new UserPrefs.b(this.u, this.i, "videoPlugin");
        } else {
            this.z = new UserPrefs.b(this.i, string4);
        }
        String str10 = this.z.a;
        String string5 = this.f1846d.getString("N64_rspPlugin", "default");
        string5 = string5.equals("default") ? this.u.a("rspSetting", "rsp-hle") : string5;
        byte b2 = -1;
        int iHashCode = string5.hashCode();
        if (iHashCode != -442990761) {
            if (iHashCode == 1493435235 && string5.equals("rsp-hle")) {
                b2 = 0;
            }
        } else if (string5.equals("rsp-cxd4-hle")) {
            b2 = 1;
        }
        if (b2 != 0) {
            if (b2 != 1) {
                this.x = a.a(new StringBuilder(), this.i, "/libmupen64plus-rsp-cxd4.so");
                this.y = false;
            } else {
                strA = a.a(new StringBuilder(), this.i, "/libmupen64plus-rsp-cxd4.so");
            }
            if (this.f1845c.l0) {
                bVar = new UserPrefs.b(this.i, "libmupen64plus-audio-sles.so");
            } else {
                bVar = new UserPrefs.b(this.i, "");
            }
            this.A = bVar;
            String str11 = this.A.a;
            this.B = new UserPrefs.b(this.i, "libmupen64plus-input-android.so");
            this.w = this.u.a("DisableExtraMem", "False").equals("True");
            iA = a(this.u, "gln64Frameskip", 0);
            if (iA < 0) {
                z = true;
            } else {
                z = false;
            }
            this.H = z;
            this.G = Math.abs(iA);
            this.I = this.u.a("gln64Fog", "0").equals("1");
            this.J = this.u.a("gln64Sai", "0").equals("1");
            this.K = this.u.a("gln64ScreenClear", "1").equals("1");
            this.L = this.u.a("gln64AlphaTest", "1").equals("1");
            this.M = this.u.a("gln64HackDepth", "1").equals("1");
            this.N = this.u.a("riceAutoFrameskip", "False").equals("True");
            this.O = this.u.a("riceFastTexture", "False").equals("True");
            this.P = this.u.a("riceForceTextureFilter", "False").equals("True");
            this.Q = this.u.a("riceScreenUpdate", "4");
            this.R = this.u.a("riceTextureEnhancement", "0");
            this.S = this.u.a("riceHiResTextures", "True").equals("True");
            this.T = this.u.a("riceFog", "False").equals("True");
            this.C = this.z.a.equals("libmupen64plus-video-glide64mk2.so");
            this.D = new g(this.u);
            this.E = this.z.a.contains("libmupen64plus-video-gliden64");
            this.U = new f(context, this.u);
            if (AppData.J) {
                this.F = this.z.a.equals("libmupen64plus-video-angrylion-rdp-plus.so");
            } else {
                this.F = false;
            }
            this.V = new e(this.u);
            this.u.a("WidescreenHack", "False").equals("True");
            userPrefs2 = this.f1845c;
            int i5 = userPrefs2.t0;
            int i6 = userPrefs2.s0;
            if (this.F) {
                i = 640;
            } else {
                i = userPrefs2.r0;
            }
            this.s = i;
            if (this.F) {
                i2 = 480;
            } else {
                i2 = this.f1845c.s0;
            }
            this.t = i2;
            this.f1846d.getInt("displayZoomSeekGame", 100);
            this.W = this.f1846d.getInt("screenAdvancedCountPerOp", 0);
            sharedPreferences2 = userPrefs.x0;
            audioManager = (AudioManager) context.getSystemService("audio");
            this.X = sharedPreferences2.getBoolean("audioSwapChannels", false);
            this.Y = sharedPreferences2.getBoolean("audioSLESTimeStretch", true);
            this.a0 = UserPrefs.a(sharedPreferences2, "audioSLESBufferNbr2", 10);
            this.d0 = sharedPreferences2.getBoolean("audioSLESFloatingPoint", false);
            this.c0 = UserPrefs.a(sharedPreferences2, "audioSLESSamplingType", 0);
            if (AppData.I) {
                zEquals = sharedPreferences2.getString("audioSLESSamplingRate2", "game").equals("game");
            } else {
                zEquals = true;
            }
            if (AppData.I && !zEquals) {
                try {
                    i4 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
                } catch (NumberFormatException unused) {
                    StringBuilder sbA = a.a("Invalid sampling rate number: ");
                    sbA.append(audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
                    Log.e("N64Data", sbA.toString());
                }
            }
            this.b0 = i4;
            i3 = 256;
            if (AppData.I) {
                try {
                    i3 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
                } catch (NumberFormatException unused2) {
                    StringBuilder sbA2 = a.a("Invalid frames per buffer number: ");
                    sbA2.append(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
                    Log.e("N64Data", sbA2.toString());
                }
            }
            this.Z = i3;
            if (userPrefs.l0) {
                zEquals2 = sharedPreferences2.getBoolean("audioSynchronize", true);
            } else {
                zEquals2 = sharedPreferences2.getString("audioPlugin", "").equals("nospeedlimit");
            }
            this.e0 = !zEquals2;
            str3 = appData.t;
            str4 = this.f1847e;
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add("Glide64mk2.ini");
            arrayList.add("GLideN64.custom.ini");
            arrayList.add("gln64.conf");
            arrayList.add("gln64rom.conf");
            arrayList.add("RiceVideoLinux.ini");
            for (String str12 : arrayList) {
                c.h.e.b.a.a(new File(str3, str12), new File(str4, str12));
            }
            file = new File(str4, "mupen64plus.ini");
            if (!file.exists()) {
                c.h.e.b.a.a(new File(str3, "mupen64plus.ini"), file);
            }
            file2 = new File(str4, "mupencheat.txt");
            if (!file2.exists()) {
                c.h.e.b.a.a(new File(str3, "mupencheat.txt"), file2);
            }
            this.g0 = a.a(new StringBuilder(), this.f1847e, "/gln64.conf");
            this.i0 = a.a(new StringBuilder(), this.f1847e, "/Glide64mk2.ini");
            this.h0 = a.a(new StringBuilder(), this.f1847e, "/GLideN64.custom.ini");
        }
        strA = a.a(new StringBuilder(), this.i, "/libmupen64plus-rsp-hle.so");
        this.x = strA;
        this.y = true;
        if (this.f1845c.l0) {
            bVar = new UserPrefs.b(this.i, "libmupen64plus-audio-sles.so");
        } else {
            bVar = new UserPrefs.b(this.i, "");
        }
        this.A = bVar;
        String str13 = this.A.a;
        this.B = new UserPrefs.b(this.i, "libmupen64plus-input-android.so");
        this.w = this.u.a("DisableExtraMem", "False").equals("True");
        iA = a(this.u, "gln64Frameskip", 0);
        if (iA < 0) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        this.G = Math.abs(iA);
        this.I = this.u.a("gln64Fog", "0").equals("1");
        this.J = this.u.a("gln64Sai", "0").equals("1");
        this.K = this.u.a("gln64ScreenClear", "1").equals("1");
        this.L = this.u.a("gln64AlphaTest", "1").equals("1");
        this.M = this.u.a("gln64HackDepth", "1").equals("1");
        this.N = this.u.a("riceAutoFrameskip", "False").equals("True");
        this.O = this.u.a("riceFastTexture", "False").equals("True");
        this.P = this.u.a("riceForceTextureFilter", "False").equals("True");
        this.Q = this.u.a("riceScreenUpdate", "4");
        this.R = this.u.a("riceTextureEnhancement", "0");
        this.S = this.u.a("riceHiResTextures", "True").equals("True");
        this.T = this.u.a("riceFog", "False").equals("True");
        this.C = this.z.a.equals("libmupen64plus-video-glide64mk2.so");
        this.D = new g(this.u);
        this.E = this.z.a.contains("libmupen64plus-video-gliden64");
        this.U = new f(context, this.u);
        if (AppData.J) {
            this.F = this.z.a.equals("libmupen64plus-video-angrylion-rdp-plus.so");
        } else {
            this.F = false;
        }
        this.V = new e(this.u);
        this.u.a("WidescreenHack", "False").equals("True");
        userPrefs2 = this.f1845c;
        int i7 = userPrefs2.t0;
        int i8 = userPrefs2.s0;
        if (this.F) {
            i = 640;
        } else {
            i = userPrefs2.r0;
        }
        this.s = i;
        if (this.F) {
            i2 = 480;
        } else {
            i2 = this.f1845c.s0;
        }
        this.t = i2;
        this.f1846d.getInt("displayZoomSeekGame", 100);
        this.W = this.f1846d.getInt("screenAdvancedCountPerOp", 0);
        sharedPreferences2 = userPrefs.x0;
        audioManager = (AudioManager) context.getSystemService("audio");
        this.X = sharedPreferences2.getBoolean("audioSwapChannels", false);
        this.Y = sharedPreferences2.getBoolean("audioSLESTimeStretch", true);
        this.a0 = UserPrefs.a(sharedPreferences2, "audioSLESBufferNbr2", 10);
        this.d0 = sharedPreferences2.getBoolean("audioSLESFloatingPoint", false);
        this.c0 = UserPrefs.a(sharedPreferences2, "audioSLESSamplingType", 0);
        if (AppData.I) {
            zEquals = sharedPreferences2.getString("audioSLESSamplingRate2", "game").equals("game");
        } else {
            zEquals = true;
        }
        if (AppData.I) {
            i4 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
        }
        this.b0 = i4;
        i3 = 256;
        if (AppData.I) {
            i3 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
        }
        this.Z = i3;
        if (userPrefs.l0) {
            zEquals2 = sharedPreferences2.getBoolean("audioSynchronize", true);
        } else {
            zEquals2 = sharedPreferences2.getString("audioPlugin", "").equals("nospeedlimit");
        }
        this.e0 = !zEquals2;
        str3 = appData.t;
        str4 = this.f1847e;
        ArrayList<String> arrayList2 = new ArrayList();
        arrayList2.add("Glide64mk2.ini");
        arrayList2.add("GLideN64.custom.ini");
        arrayList2.add("gln64.conf");
        arrayList2.add("gln64rom.conf");
        arrayList2.add("RiceVideoLinux.ini");
        while (r13.hasNext()) {
            c.h.e.b.a.a(new File(str3, str12), new File(str4, str12));
        }
        file = new File(str4, "mupen64plus.ini");
        if (!file.exists()) {
            c.h.e.b.a.a(new File(str3, "mupen64plus.ini"), file);
        }
        file2 = new File(str4, "mupencheat.txt");
        if (!file2.exists()) {
            c.h.e.b.a.a(new File(str3, "mupencheat.txt"), file2);
        }
        this.g0 = a.a(new StringBuilder(), this.f1847e, "/gln64.conf");
        this.i0 = a.a(new StringBuilder(), this.f1847e, "/Glide64mk2.ini");
        this.h0 = a.a(new StringBuilder(), this.f1847e, "/GLideN64.custom.ini");
    }

    public static int a(m mVar, String str, int i) {
        try {
            return Integer.parseInt(mVar.a(str, String.valueOf(i)));
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public String a(int i) {
        String string = this.f1846d.getString(a.a("transferPakRam", i), "");
        return (TextUtils.isEmpty(string) || !new File(string).isDirectory()) ? string : "";
    }

    public String b(int i) {
        String string = this.f1846d.getString(a.a("transferPakRom", i), "");
        return (TextUtils.isEmpty(string) || !new File(string).isDirectory()) ? string : "";
    }
}
