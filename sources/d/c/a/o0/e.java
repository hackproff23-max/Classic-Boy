package d.c.a.o0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.v0.q1;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static AttributeSet f2539c;
    public static final HashMap<String, Integer> f;
    public static final HashMap<String, String> a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, String> f2538b = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d.c.a.j0.f f2540d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ArrayList<d.c.a.q0.e> f2541e = null;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        f = map;
        map.put("ic_file.png", Integer.valueOf(R.drawable.ic_file));
        f.put("ic_folder.png", Integer.valueOf(R.drawable.ic_folder));
        f.put("ic_picture.png", Integer.valueOf(R.drawable.ic_picture));
        f.put("ic_speaker.png", Integer.valueOf(R.drawable.ic_speaker));
        f.put("ic_system.png", Integer.valueOf(R.drawable.ic_system));
        f.put("ic_location.png", Integer.valueOf(R.drawable.ic_location));
        f.put("ic_gamepad.png", Integer.valueOf(R.drawable.ic_gamepad));
        f.put("ic_controller.png", Integer.valueOf(R.drawable.ic_controller));
        f.put("ic_dpad.png", Integer.valueOf(R.drawable.ic_dpad));
        f.put("ic_joystick.png", Integer.valueOf(R.drawable.ic_joystick));
        f.put("ic_pointer.png", Integer.valueOf(R.drawable.ic_pointer));
        f.put("ic_vibration.png", Integer.valueOf(R.drawable.ic_vibration));
        f.put("ic_mouse.png", Integer.valueOf(R.drawable.ic_mouse));
        f.put("ic_wb_sunny.png", Integer.valueOf(R.drawable.ic_wb_sunny));
    }

    public static Drawable a(Context context, AppData appData, String str) throws Throwable {
        if (str == null) {
            return null;
        }
        if (str.startsWith("$")) {
            Integer num = f.get(str.substring(1));
            if (num == null) {
                return null;
            }
            try {
                return c.h.e.a.c(context, num.intValue());
            } catch (Resources.NotFoundException unused) {
                return null;
            }
        }
        Integer num2 = f.get(str);
        if (num2 != null) {
            try {
                return c.h.e.a.c(context, num2.intValue());
            } catch (Resources.NotFoundException unused2) {
            }
        }
        StringBuilder sb = new StringBuilder();
        d.a.a.a.a.a(sb, appData.v, "/", "icon", "/");
        String strA = d.a.a.a.a.a(sb, appData.f1837c, "/", str);
        int i = 160;
        if (appData.f1837c.equals("drawable-xhdpi")) {
            i = 320;
        } else if (appData.f1837c.equals("drawable-hdpi")) {
            i = 240;
        }
        Drawable drawableB = q1.b(context, strA, i);
        if (drawableB != null) {
            return drawableB;
        }
        if (d.a.a.a.a.b(strA)) {
            drawableB = q1.c(context, strA, i);
        }
        if (drawableB != null) {
            return drawableB;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(appData.s);
        sb2.append("/images/");
        String strA2 = d.a.a.a.a.a(sb2, appData.f1837c, "/", str);
        return d.a.a.a.a.b(strA2) ? q1.c(context, strA2, i) : drawableB;
    }

    public static d.c.a.j0.f a() {
        return f2540d;
    }

    public static String a(String str) {
        StringBuilder sb;
        String str2;
        c cVarS = c.s();
        if (str == null) {
            return null;
        }
        if (str.startsWith("shared_")) {
            sb = new StringBuilder();
            sb.append(cVarS.f());
            str2 = "_";
        } else {
            sb = new StringBuilder();
            sb.append(cVarS.f());
            str2 = "_CustomPref";
        }
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20491. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @android.annotation.TargetApi(11)
    public static java.util.List<java.lang.String> a(android.content.Context r33, com.portableandroid.classicboy.settings.AppData r34, com.portableandroid.classicboy.settings.UserPrefs r35, androidx.preference.PreferenceGroup r36) {
        /*
            Method dump skipped, instruction units count: 2049
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.a.o0.e.a(android.content.Context, com.portableandroid.classicboy.settings.AppData, com.portableandroid.classicboy.settings.UserPrefs, androidx.preference.PreferenceGroup):java.util.List");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x012a A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00aa, please report this as an issue */
    public static boolean a(d.c.a.s0.b.c cVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zF;
        long j;
        boolean z4;
        String strA;
        int i;
        boolean zH = AppData.h();
        if (AppData.R == 0) {
            AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        boolean z5 = AppData.R == 4;
        boolean zG = AppData.g();
        if (AppData.R == 0) {
            AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        long j2 = AppData.S;
        if (j2 != 0) {
            if (AppData.R == 4 && (j2 & 2) != 0) {
                z = true;
            }
            if (AppData.R == 0) {
                AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
            }
            if (AppData.R == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (AppData.R == 0) {
                AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
            }
            if (AppData.R == 5) {
                z3 = true;
            } else {
                z3 = false;
            }
            zF = AppData.f();
            if (AppData.R == 0) {
                AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
            }
            j = AppData.R;
            if (j != 5 || j == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            strA = cVar.a("hardware");
            if (TextUtils.isEmpty(strA)) {
                return true;
            }
            for (String str : strA.split(",")) {
                switch (str) {
                    case "arm":
                        if (zH) {
                            return true;
                        }
                        break;
                        break;
                    case "arm64":
                        if (z5) {
                            return true;
                        }
                        break;
                        break;
                    case "x86":
                        if (z2) {
                            return true;
                        }
                        break;
                        break;
                    case "x86_64":
                        if (z3) {
                            return true;
                        }
                        break;
                        break;
                    case "32-bits":
                        if (zF) {
                            return true;
                        }
                        break;
                        break;
                    case "64-bits":
                        if (z4) {
                            return true;
                        }
                        break;
                        break;
                    case "arm-neon":
                        if (zG) {
                            return true;
                        }
                        break;
                        break;
                    case "arm64-neon":
                        if (z) {
                            return true;
                        }
                        break;
                        break;
                }
            }
            return false;
        }
        AppData.S = EmuFunctionJni.CB963D8CD7480C265293C959D2E3B777FE();
        z = false;
        if (AppData.R == 0) {
            AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        if (AppData.R == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AppData.R == 0) {
            AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        if (AppData.R == 5) {
            z3 = true;
        } else {
            z3 = false;
        }
        zF = AppData.f();
        if (AppData.R == 0) {
            AppData.R = EmuFunctionJni.CB5A21FD48A68C50E974ECDB885760A8CD();
        }
        j = AppData.R;
        if (j != 5) {
            z4 = true;
        } else {
            z4 = true;
        }
        strA = cVar.a("hardware");
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        while (i < r5) {
            switch (str) {
                case -2081110347:
                    if (r13.equals("64-bits")) {
                    }
                    break;
                case -1484371289:
                    if (r13.equals("arm-neon")) {
                    }
                    break;
                case -806050265:
                    if (r13.equals("x86_64")) {
                    }
                    break;
                case -505912396:
                    if (r13.equals("32-bits")) {
                    }
                    break;
                case 96860:
                    if (r13.equals("arm")) {
                    }
                    break;
                case 117110:
                    if (r13.equals("x86")) {
                    }
                    break;
                case 93084186:
                    if (r13.equals("arm64")) {
                    }
                    break;
                case 1428656553:
                    if (r13.equals("arm64-neon")) {
                    }
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                Method dump skipped, instruction units count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d.c.a.o0.e.a(d.c.a.s0.b$c):boolean");
        }
    }
