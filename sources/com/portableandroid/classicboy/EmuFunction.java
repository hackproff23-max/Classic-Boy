package com.portableandroid.classicboy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import com.portableandroid.classicboy.action.IabHelper;
import com.portableandroid.classicboy.action.Purchase;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.N64Data;
import com.portableandroid.classicboy.settings.UserPrefs;
import com.portableandroid.classicboy.view.GameOverlay;
import d.c.a.v0.a0;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class EmuFunction {
    public static final int CB_EMU_COMM_LOAD = 2;
    public static final int CB_EMU_COMM_LOAD_NOTIFY = 5;
    public static final int CB_EMU_COMM_MESSAGE_NOTIFY = 6;
    public static final int CB_EMU_COMM_SAVE = 1;
    public static final int CB_EMU_COMM_SAVE_NOTIFY = 4;
    public static final int CB_EMU_COMM_SCREEN_SAVE = 3;
    public static final String CB_EMU_ERROR_INFO_PREFIX = "info_error_";
    public static final int CB_EMU_STATE_EXIT = 6;
    public static final int CB_EMU_STATE_INIT = 0;
    public static final int CB_EMU_STATE_PAUSE = 2;
    public static final int CB_EMU_STATE_RUN = 1;
    public static final int CB_EMU_STATE_SCAN = 5;
    public static final int CB_EMU_STATE_STOP = 3;
    public static final int CB_EMU_STATE_TURBO = 4;
    public static final int CB_ID_DIR_APK = 2;
    public static final int CB_ID_DIR_APP = 3;
    public static final int CB_ID_DIR_BIOS = 7;
    public static final int CB_ID_DIR_CHEATS = 11;
    public static final int CB_ID_DIR_CONFIG = 6;
    public static final int CB_ID_DIR_DATA = 4;
    public static final int CB_ID_DIR_LIB = 15;
    public static final int CB_ID_DIR_PATCH = 13;
    public static final int CB_ID_DIR_PLUGIN = 5;
    public static final int CB_ID_DIR_ROM = 8;
    public static final int CB_ID_DIR_ROM_DATA = 12;
    public static final int CB_ID_DIR_SCREEN = 10;
    public static final int CB_ID_DIR_STATE = 9;
    public static final int CB_ID_DIR_STORAGE = 1;
    public static final int CB_ID_DIR_TEMP = 14;
    public static final int CB_ID_DIR_UNKNOWN = 0;
    public static final int CB_SIGNAL_GROUP_BASE = 1000;
    public static final int CB_SIGNAL_GROUP_COMMAND = 1002;
    public static final int CB_SIGNAL_GROUP_NOTIFY = 1000;
    public static final int CB_SIGNAL_GROUP_SETTING = 1003;
    public static final int CB_SIGNAL_GROUP_STATE = 1001;
    public static final int CB_UI_STATE_INIT = 0;
    public static final int CB_UI_STATE_WAIT_EMU_EXIT = 1;
    public static final int CB_VID_FORMAT_ABGR8888 = 3;
    public static final int CB_VID_FORMAT_RGB5551 = 1;
    public static final int CB_VID_FORMAT_RGB565 = 0;
    public static final int CB_VID_FORMAT_RGB888 = 2;
    public static final int COMMAND_CHANGE_TITLE = 1;
    public static final int DPAD_TYPE_4WAYS = 2048;
    public static final int DPAD_TYPE_8WAYS = 1024;
    public static final int DPAD_TYPE_ANALOG = 256;
    public static final int DPAD_TYPE_DIGITAL = 512;
    public static final int DPAD_TYPE_MASK = 65280;
    public static final int GAME_RESP_TIMEOUT = 10000;
    public static final int PAK_TYPE_MASK = 255;
    public static final int PAK_TYPE_MEMORY = 2;
    public static final int PAK_TYPE_NONE = 1;
    public static final int PAK_TYPE_RUMBLE = 3;
    public static final int PAK_TYPE_TRANSFER = 4;
    public static final String SKU_UPGRADE = "android.test.purchased";
    public static final int VIBRATE_BITS_STRONG = 1;
    public static final long VIBRATE_TIMEOUT_LONG = 100;
    public static final long VIBRATE_TIMEOUT_SHORT = 50;
    public static int cbEmuRunResult;
    public static int cbEmuSavingResult;
    public static Activity gameActivity;
    public static boolean isCbEmuSelfExit;
    public static boolean isClassicBoyUpgrade;
    public static boolean isEmuPause;
    public static boolean isFullVersion;
    public static AppData mAppData;
    public static IabHelper mIabHelper;
    public static boolean mIsShuttingDown;
    public static GameOverlay mOverlay;
    public static SurfaceView mSurface;
    public static UserPrefs mUserPrefs;
    public static String sCheatOptions;
    public static OnEmuPauseCallbackListener sEmuPauseCallbackListener;
    public static OnExtractorCallbackListener sExtractorCallbackListener;
    public static boolean sIsRestarting;
    public static OnMessageCallbackListener sMessageCallbackListener;
    public static OnRenderSizeChangedListener sRenderSizeChangedListener;
    public static OnStateCallbackListener sStateCallbackListener;
    public static final Object sEmuPauseCallbackLock = new Object();
    public static final Object sStateCallbackLock = new Object();
    public static final Object sMessageCallbackLock = new Object();
    public static final Object sExtractorCallbackLock = new Object();
    public static final Object sRenderSizeChangedLock = new Object();
    public static final Vibrator[] sVibrators = new Vibrator[4];
    public static final ArrayList<OnFpsChangedListener> sFpsListeners = new ArrayList<>();
    public static boolean mLibrariesLoaded = false;
    public static Thread sCoreThread = null;
    public static AudioTrack sAudioTrack = null;
    public static final Handler mHandler = new Handler();
    public static final Runnable mTimeOutKill = new j();
    public static String base64EncodedPublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxMZHVUBPrauN1U2iIBACF/KF0GcsIdNOmv3A2ZX1Qtq8dGPgmsvz0Oohyb5+/qBR07+C5uTlDadmhYejQoQrSofpeK9qlkmWQ6jhegrzSkgu1PxNTWyoBnUdx1U0nrhX6u4ewb5cks3daOcrGfdifU01Zqx9HXiCcZVzmPOSC97k0HXLY/lQuJzTWseauhegnGZ3kiJ5g3ay/blX61BOcjtPX7hctk53LBXusICJ9kGaTPjZCbJBfHPWNiqSK/wCxOjW4a5HW149ghWOyIMHEenEvDU4DpkqzyVV9X0qY8s6o5cmdZ1U10gPYphlw8czaK5S4Wqr3yJJd55/DYoQ8QIDAQAB";
    public static int RC_REQUEST = 10000;
    public static IabHelper.QueryInventoryFinishedListener mGotInventoryListener = new a();
    public static IabHelper.OnIabPurchaseFinishedListener mPurchaseFinishedListener = new b();

    public interface OnEmuPauseCallbackListener {
        void a(boolean z);
    }

    public interface OnExtractorCallbackListener {
        int a(String str, long j, long j2, String str2, long j3, long j4);

        String a(String str);

        void a(String str, int i, int i2, int i3, int i4);
    }

    public interface OnFpsChangedListener {
        void b(int i);
    }

    public interface OnMessageCallbackListener {
        void a(int i, int i2, int i3, String str);
    }

    public interface OnRenderSizeChangedListener {
        void a(int i, boolean z, int i2, int i3, float f);
    }

    public interface OnStateCallbackListener {
        void a(int i, int i2, int i3);
    }

    public static class a implements IabHelper.QueryInventoryFinishedListener {
        @Override // com.portableandroid.classicboy.action.IabHelper.QueryInventoryFinishedListener
        public void a(d.c.a.i0.f fVar, d.c.a.i0.g gVar) {
            d.c.a.v0.g.b();
            if (EmuFunction.mIabHelper == null) {
                return;
            }
            if (fVar.a()) {
                Log.e(EmuFunctionJni.LOG_TAG, "Failed to query inventory: " + fVar);
                return;
            }
            Log.d(EmuFunctionJni.LOG_TAG, "Query inventory was successful.");
            Purchase purchaseA = gVar.a(EmuFunction.SKU_UPGRADE);
            boolean unused = EmuFunction.isClassicBoyUpgrade = purchaseA != null && EmuFunction.verifyDeveloperPayload(purchaseA);
            StringBuilder sb = new StringBuilder();
            sb.append("User is ");
            sb.append(EmuFunction.isClassicBoyUpgrade ? "FULL VERSION" : "FREE VERSION");
            Log.d(EmuFunctionJni.LOG_TAG, sb.toString());
            Log.d(EmuFunctionJni.LOG_TAG, "Initial inventory query finished; enabling main UI.");
        }
    }

    public static class b implements IabHelper.OnIabPurchaseFinishedListener {
        @Override // com.portableandroid.classicboy.action.IabHelper.OnIabPurchaseFinishedListener
        public void a(d.c.a.i0.f fVar, Purchase purchase) {
            Log.d(EmuFunctionJni.LOG_TAG, "Purchase finished: " + fVar + ", purchase: " + purchase);
            if (EmuFunction.mIabHelper == null) {
                return;
            }
            if (fVar.a()) {
                Log.e(EmuFunctionJni.LOG_TAG, "Error purchasing: " + fVar);
                return;
            }
            if (!EmuFunction.verifyDeveloperPayload(purchase)) {
                Log.e(EmuFunctionJni.LOG_TAG, "Error purchasing. Authenticity verification failed.");
                return;
            }
            if (!purchase.b().equals(EmuFunction.SKU_UPGRADE)) {
                Log.e(EmuFunctionJni.LOG_TAG, "Error purchasing. Authenticity verification failed.");
            }
            Log.d(EmuFunctionJni.LOG_TAG, "Purchase successful.");
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N64Data f1728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d.c.a.o0.c f1730d;

        public c(N64Data n64Data, String str, d.c.a.o0.c cVar) {
            this.f1728b = n64Data;
            this.f1729c = str;
            this.f1730d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1728b.B.f1857c) {
                EmuFunctionJni.inputInit();
                UserPrefs userPrefs = EmuFunction.mUserPrefs;
                EmuFunctionJni.inputSetConfig(0, userPrefs.K, userPrefs.j(1));
                UserPrefs userPrefs2 = EmuFunction.mUserPrefs;
                EmuFunctionJni.inputSetConfig(1, userPrefs2.L, userPrefs2.j(2));
                UserPrefs userPrefs3 = EmuFunction.mUserPrefs;
                EmuFunctionJni.inputSetConfig(2, userPrefs3.M, userPrefs3.j(3));
                UserPrefs userPrefs4 = EmuFunction.mUserPrefs;
                EmuFunctionJni.inputSetConfig(3, userPrefs4.N, userPrefs4.j(4));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("mupen64plus");
            arrayList.add("--corelib");
            arrayList.add(this.f1728b.j);
            arrayList.add("--configdir");
            arrayList.add(this.f1728b.f1847e);
            if (!EmuFunction.sIsRestarting) {
                arrayList.add("--savestate");
                arrayList.add(EmuFunction.getLoadingAutoSavePath());
            }
            if (!this.f1728b.e0) {
                arrayList.add("--nospeedlimit");
            }
            if (EmuFunction.sCheatOptions != null) {
                arrayList.add("--cheats");
                arrayList.add(EmuFunction.sCheatOptions);
            }
            arrayList.add(this.f1729c);
            EmuFunction.attachN64FrontendLib();
            N64Data n64Data = this.f1728b;
            int unused = EmuFunction.cbEmuRunResult = EmuFunctionJni.emuStart(n64Data.f, n64Data.g, arrayList.toArray());
            int unused2 = EmuFunction.cbEmuRunResult;
            d.c.a.v0.g.b();
            OnStateCallbackListener onStateCallbackListener = EmuFunction.getOnStateCallbackListener();
            if (onStateCallbackListener != null) {
                onStateCallbackListener.a(64, 1, 0);
            }
            if (!EmuFunction.mIsShuttingDown || EmuFunction.cbEmuRunResult > 0) {
                boolean unused3 = EmuFunction.isCbEmuSelfExit = true;
                if (this.f1730d.k() == 1) {
                    System.exit(0);
                }
                Intent intent = new Intent();
                intent.putExtra("key_coreResult", EmuFunction.cbEmuRunResult);
                EmuFunction.gameActivity.setResult(-10, intent);
                EmuFunction.gameActivity.finish();
            }
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.o0.c f1731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1733d;

        public d(d.c.a.o0.c cVar, String str, String str2) {
            this.f1731b = cVar;
            this.f1732c = str;
            this.f1733d = str2;
        }

        /* JADX WARN: Code duplicated, block: B:66:0x0102 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:0x005c A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sbA;
            UserPrefs userPrefs = EmuFunction.mUserPrefs;
            EmuFunctionJni.CB7CB8FB8A1C57B6377B4099E140A937F8(0, userPrefs.K, userPrefs.c(1), this.f1731b.a());
            UserPrefs userPrefs2 = EmuFunction.mUserPrefs;
            EmuFunctionJni.CB7CB8FB8A1C57B6377B4099E140A937F8(1, userPrefs2.L, userPrefs2.c(2), this.f1731b.a());
            UserPrefs userPrefs3 = EmuFunction.mUserPrefs;
            EmuFunctionJni.CB7CB8FB8A1C57B6377B4099E140A937F8(2, userPrefs3.M, userPrefs3.c(3), this.f1731b.a());
            UserPrefs userPrefs4 = EmuFunction.mUserPrefs;
            EmuFunctionJni.CB7CB8FB8A1C57B6377B4099E140A937F8(3, userPrefs4.N, userPrefs4.c(4), this.f1731b.a());
            UserPrefs userPrefs5 = EmuFunction.mUserPrefs;
            d.c.a.o0.e.f2538b.clear();
            String strB = null;
            for (String str : d.c.a.o0.e.a.keySet()) {
                String strA = d.c.a.o0.e.a(str);
                String str2 = d.c.a.o0.e.a.get(str);
                if (str2.equals("int")) {
                    sbA = d.a.a.a.a.a("");
                    sbA.append(userPrefs5.a(strA, 0));
                } else if (str2.equals("boolean")) {
                    sbA = d.a.a.a.a.a("");
                    sbA.append(userPrefs5.a(strA, false));
                } else {
                    if (str2.equals("String")) {
                        strB = userPrefs5.b(strA, "");
                    } else if (str2.equals("float")) {
                        sbA = d.a.a.a.a.a("");
                        float f = 0.0f;
                        if (userPrefs5 == null) {
                            throw null;
                        }
                        try {
                            f = userPrefs5.x0.getFloat(strA, 0.0f);
                        } catch (ClassCastException unused) {
                        }
                        sbA.append(f);
                    } else if (str2.startsWith("int|")) {
                        int iB = c.h.e.b.a.b(str2.substring(4), 1);
                        float fA = userPrefs5.a(strA, 0) / iB;
                        StringBuilder sbA2 = d.a.a.a.a.a("%.");
                        sbA2.append(iB / 10);
                        sbA2.append("f");
                        strB = String.format(sbA2.toString(), Float.valueOf(fA));
                    }
                    if (strB != null) {
                        d.c.a.o0.e.f2538b.put(str, strB);
                    }
                }
                strB = sbA.toString();
                if (strB != null) {
                    d.c.a.o0.e.f2538b.put(str, strB);
                }
            }
            HashMap<String, String> map = d.c.a.o0.e.f2538b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f1731b.f());
            if (map.size() > 0) {
                for (String str3 : map.keySet()) {
                    arrayList.add("--" + str3);
                    arrayList.add(map.get(str3));
                }
            }
            arrayList.add("--configdir");
            arrayList.add(EmuFunction.mAppData.s);
            if (!EmuFunction.sIsRestarting) {
                arrayList.add("--savestate");
                arrayList.add(EmuFunction.getLoadingAutoSavePath());
            }
            if (this.f1732c != null) {
                arrayList.add("--subsystem");
                arrayList.add(this.f1732c);
            }
            arrayList.add("--nospeedlimit");
            if (this.f1731b.b().s) {
                arrayList.add("--simd");
            }
            if (this.f1731b.p()) {
                arrayList.add("--external");
            }
            if (EmuFunction.sCheatOptions != null) {
                arrayList.add("--cheats");
                arrayList.add(EmuFunction.sCheatOptions);
            }
            arrayList.add("--renderBuf");
            arrayList.add("--corelib");
            arrayList.add(this.f1731b.l());
            arrayList.add(this.f1733d);
            int unused2 = EmuFunction.cbEmuRunResult = 0;
            int unused3 = EmuFunction.cbEmuRunResult = EmuFunctionJni.CB91B446AAB7085DAB7DB8482768582075(arrayList.toArray());
            int unused4 = EmuFunction.cbEmuRunResult;
            d.c.a.v0.g.b();
            if (!EmuFunction.mIsShuttingDown || EmuFunction.cbEmuRunResult > 0) {
                boolean unused5 = EmuFunction.isCbEmuSelfExit = true;
                EmuFunction.mIsShuttingDown = true;
                if (EmuFunction.cbEmuRunResult != 0) {
                    StringBuilder sbA3 = d.a.a.a.a.a("Emulator startup fail!, error code = ");
                    sbA3.append(EmuFunction.cbEmuRunResult);
                    d.c.a.v0.g.a("CBLOG_ERROR", sbA3.toString());
                } else {
                    d.c.a.v0.g.a("CBLOG_WARNING", "Emulator Self Exit!");
                }
                if (this.f1731b.k() == 1) {
                    System.exit(0);
                }
                Intent intent = new Intent();
                intent.putExtra("key_coreResult", EmuFunction.cbEmuRunResult);
                EmuFunction.gameActivity.setResult(-10, intent);
                EmuFunction.gameActivity.finish();
            }
        }
    }

    public static class e implements OnStateCallbackListener {
        public final /* synthetic */ d.c.a.o0.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1734b;

        public e(d.c.a.o0.c cVar, int i) {
            this.a = cVar;
            this.f1734b = i;
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            if (i == 1002 && i2 == 1) {
                EmuFunction.cancelWatchDog();
                d.c.a.v0.g.b();
                int unused = EmuFunction.cbEmuSavingResult = i3;
                EmuFunctionJni.CB187F8DC4EAECD69EE8E614F6C42FBAEE();
            }
            if (i == 1001 && i2 == 6) {
                EmuFunction.cancelWatchDog();
                d.c.a.v0.g.b();
                EmuFunction.setOnStateCallbackListener(null);
                if (this.a.k() == 1) {
                    System.exit(0);
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("key_coreResult", EmuFunction.cbEmuSavingResult);
                int i4 = this.f1734b;
                if (i4 != 0) {
                    intent.putExtra("key_coreSettings", i4);
                    intent.putExtra("key_coreMenuState", ((GameActivity) EmuFunction.gameActivity).z.a());
                }
                EmuFunction.gameActivity.setResult(-1, intent);
                EmuFunction.gameActivity.finish();
            }
        }
    }

    public static class f implements OnStateCallbackListener {
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.o0.c f1735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1736c;

        public f(String str, d.c.a.o0.c cVar, int i) {
            this.a = str;
            this.f1735b = cVar;
            this.f1736c = i;
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            if (i == 11) {
                d.c.a.v0.g.b();
                EmuFunction.cancelWatchDog();
                EmuFunction.setWatchDog();
                EmuFunctionJni.takeScreenshot(this.a + ".png");
                return;
            }
            if (i == 32) {
                d.c.a.v0.g.b();
                EmuFunction.cancelWatchDog();
                EmuFunctionJni.emuStop();
                EmuFunction.setOnStateCallbackListener(null);
                if (this.f1735b.k() == 1) {
                    System.exit(0);
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("key_coreResult", 0);
                int i4 = this.f1736c;
                if (i4 != 0) {
                    intent.putExtra("key_coreSettings", i4);
                    intent.putExtra("key_coreMenuState", ((GameActivity) EmuFunction.gameActivity).z.a());
                }
                EmuFunction.gameActivity.setResult(-1, intent);
                EmuFunction.gameActivity.finish();
            }
        }
    }

    public static class g implements OnStateCallbackListener {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f1737b;

        public g(int i, Object obj) {
            this.a = i;
            this.f1737b = obj;
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            if (i == this.a) {
                EmuFunction.setOnStateCallbackListener(null);
                EmuFunction.cancelWatchDog();
                synchronized (this.f1737b) {
                    this.f1737b.notify();
                }
            }
        }
    }

    public static class h implements OnStateCallbackListener {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f1738b;

        public h(int i, Object obj) {
            this.a = i;
            this.f1738b = obj;
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            if (i == 1 && i2 == this.a) {
                d.c.a.v0.g.b();
                EmuFunction.setOnStateCallbackListener(null);
                EmuFunction.cancelWatchDog();
                synchronized (this.f1738b) {
                    this.f1738b.notify();
                }
                return;
            }
            if (i == 64) {
                d.c.a.v0.g.b();
                EmuFunction.setOnStateCallbackListener(null);
                EmuFunction.cancelWatchDog();
                synchronized (this.f1738b) {
                    this.f1738b.notify();
                }
            }
        }
    }

    public static class i implements OnStateCallbackListener {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1740c;

        public i(int i, int i2, Object obj) {
            this.a = i;
            this.f1739b = i2;
            this.f1740c = obj;
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            d.c.a.v0.g.b();
            if (i == this.a && i2 == this.f1739b) {
                EmuFunction.setOnStateCallbackListener(null);
                EmuFunction.cancelWatchDog();
                synchronized (this.f1740c) {
                    this.f1740c.notify();
                }
                return;
            }
            if (i == 1001 && i2 == 6) {
                boolean unused = EmuFunction.isCbEmuSelfExit = true;
                EmuFunction.cancelWatchDog();
                EmuFunction.setOnStateCallbackListener(null);
                synchronized (this.f1740c) {
                    this.f1740c.notify();
                }
            }
        }
    }

    public static class j implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            d.c.a.v0.g.a("CBLOG_ERROR", "SAVED TIMER OUT, KILL IT!");
            Intent intent = new Intent();
            intent.putExtra("key_coreResult", -1);
            Activity activity = EmuFunction.gameActivity;
            if (activity != null) {
                activity.setResult(-11, intent);
                EmuFunction.gameActivity.finish();
            }
        }
    }

    public static class k implements IabHelper.d {
        @Override // com.portableandroid.classicboy.action.IabHelper.d
        public void a(d.c.a.i0.f fVar) {
            Log.d(EmuFunctionJni.LOG_TAG, "Setup finished.");
            if (fVar.b()) {
                if (EmuFunction.mIabHelper == null) {
                    return;
                }
                Log.d(EmuFunctionJni.LOG_TAG, "Setup successful. Querying inventory.");
                EmuFunction.mIabHelper.a(EmuFunction.mGotInventoryListener);
                return;
            }
            Log.e(EmuFunctionJni.LOG_TAG, "Problem setting up in-app billing: " + fVar);
            IabHelper iabHelper = EmuFunction.mIabHelper;
            if (iabHelper != null) {
                iabHelper.b();
                EmuFunction.mIabHelper = null;
            }
        }
    }

    public static boolean IabActivityResult(int i2, int i3, Intent intent) {
        Log.d(EmuFunctionJni.LOG_TAG, "onActivityResult(" + i2 + "," + i3 + "," + intent);
        IabHelper iabHelper = mIabHelper;
        if (iabHelper == null || !iabHelper.a(i2, i3, intent)) {
            return false;
        }
        Log.d(EmuFunctionJni.LOG_TAG, "onActivityResult handled by IABUtil.");
        return true;
    }

    public static void IabClose() {
        Log.d(EmuFunctionJni.LOG_TAG, "Destroying helper.");
        IabHelper iabHelper = mIabHelper;
        if (iabHelper != null) {
            iabHelper.b();
            mIabHelper = null;
        }
    }

    public static boolean IabCreate(Context context) {
        Log.d(EmuFunctionJni.LOG_TAG, "Creating IAB helper.");
        IabHelper iabHelper = new IabHelper(context, base64EncodedPublicKey);
        mIabHelper = iabHelper;
        iabHelper.a(true);
        Log.d(EmuFunctionJni.LOG_TAG, "Starting setup.");
        mIabHelper.a(new k());
        return true;
    }

    public static void IabUpgrade(Activity activity) {
        if (mIabHelper == null) {
            Log.d(EmuFunctionJni.LOG_TAG, "In-App billing fail!");
        } else {
            Log.d(EmuFunctionJni.LOG_TAG, "Upgrade button clicked; launching purchase flow for upgrade.");
            mIabHelper.a(activity, SKU_UPGRADE, RC_REQUEST, mPurchaseFinishedListener, "");
        }
    }

    public static void actionTrigger() {
        byte[] bArr = new byte[16];
        EmuFunctionJni.CB94E89ABDEB97E31F41DCAF7DFF5DD11C(bArr);
        EmuFunctionJni.logicData = Integer.parseInt(new String(bArr));
    }

    public static void addOnFpsChangedListener(OnFpsChangedListener onFpsChangedListener, int i2) {
        synchronized (sFpsListeners) {
            if (onFpsChangedListener != null) {
                if (!sFpsListeners.contains(onFpsChangedListener)) {
                    sFpsListeners.add(onFpsChangedListener);
                    if (d.c.a.o0.c.s().r()) {
                        EmuFunctionJni.FPSEnabled(i2);
                    } else {
                        EmuFunctionJni.cbFPSEnabled(i2);
                    }
                }
            }
        }
    }

    public static void attachN64FrontendLib() {
        EmuFunctionJni.CB823533AC4B3A86FD46939FAA5CEC79AB(d.c.a.o0.c.s().l());
    }

    public static void cancelWatchDog() {
        mHandler.removeCallbacks(mTimeOutKill);
    }

    public static int cbCleanVideoEngine() {
        return EmuFunctionJni.CBDF0715DF51B2C3761E69722E2AFE8F63();
    }

    public static int cbCloseVideoEngine() {
        return EmuFunctionJni.CB45E0EA2EC33409CC6874CAD7E2ED4936();
    }

    public static int cbGetEmuStatus() {
        return cbEmuRunResult;
    }

    public static void cbInitInterface() {
        EmuFunctionJni.CBFB66A42A2419B3455ECAB462D8647C42();
    }

    public static int cbInitVideoEngine(int i2, int i3) {
        return EmuFunctionJni.CB6F49115A061FA2F35C044330C8B11AA5(i2, i3);
    }

    public static void cbShutdownInterface(boolean z) {
        if (!z || sCoreThread == null) {
            d.c.a.v0.g.b();
        } else {
            try {
                d.c.a.v0.g.b();
                sCoreThread.join();
            } catch (InterruptedException e2) {
                String str = "[JAVA]Problem stopping core thread: " + e2;
                d.c.a.v0.g.b();
            }
        }
        EmuFunctionJni.CBDA31B87E7BB384237DBF158BD5B40D74();
    }

    public static void clearGameState() {
        d.c.a.v0.g.b();
        sCoreThread = null;
    }

    public static void clearOnFpsChangedListener() {
        synchronized (sFpsListeners) {
            sFpsListeners.clear();
        }
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.FPSEnabled(0);
        } else {
            EmuFunctionJni.cbFPSEnabled(0);
        }
    }

    public static void destroyEmulatorSurface() {
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.emuDestroySurface();
        } else {
            EmuFunctionJni.cbEmuDestroySurface();
        }
    }

    public static void detachN64FrontendLib() {
        d.c.a.v0.g.a();
        EmuFunctionJni.CBCBA4EF99C52E784567A0886EAAC178C9();
    }

    public static void emuContextInit(Activity activity) {
        int iC;
        int iF;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        String strU = mUserPrefs.u();
        if (!TextUtils.isEmpty(strU)) {
            EmuFunctionJni.CBD224DDD17C2F91FD540C9E0A1EBCCBF4(strU);
        }
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(1, mAppData.m, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(2, mAppData.n, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(15, mAppData.o, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(3, mAppData.p, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(4, mAppData.s, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(6, mAppData.r, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(5, AppData.a(activity, cVarS.p()), false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(8, mUserPrefs.G0, false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(9, mUserPrefs.L0, true);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(12, cVarS.a((Context) gameActivity, "data", false), false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(7, cVarS.a((Context) gameActivity, "bios", false), false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(10, cVarS.a((Context) gameActivity, "screenshots", false), false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(14, cVarS.b(gameActivity), false);
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(13, cVarS.a((Context) gameActivity, "data", false), false);
        String strA = cVarS.a((Context) gameActivity, "cheats", false);
        if (strA == null) {
            strA = cVarS.a((Context) gameActivity, "data", false);
        }
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(11, strA, false);
        d.c.a.o0.a aVarB = cVarS.b();
        if (aVarB != null) {
            iF = aVarB.f();
            iC = aVarB.c();
        } else {
            iC = 0;
            iF = 0;
        }
        EmuFunctionJni.CB155CADFF2F0E90DEF6D6AD6F1C6C4817(iF, iC);
        EmuFunctionJni.CBFAECD525AFA4A9E451675EA7CBB64BB9(0, 0, iF, iC);
        EmuFunctionJni.CB4C858B9B7B210BF2CDECB3E7EB98179A(mUserPrefs.U);
        EmuFunctionJni.CB9436D619596D3FBBBC323FFF4F8092B6(mUserPrefs.R);
        EmuFunctionJni.CB9040672D220BFF24AEF0E68FAF6F9105(mUserPrefs.T);
        int iC2 = cVarS.c();
        int iD = sIsRestarting ? 0 : cVarS.d();
        EmuFunctionJni.CB583ECDA68F4EC22119BF830BAB70374B(iC2);
        EmuFunctionJni.CBF617F28E6967A6348A962EB46427303A(iD);
        boolean zW = mUserPrefs.w();
        d.c.a.j0.f fVarA = d.c.a.o0.e.a();
        if (fVarA != null) {
            String strE = fVarA.e();
            if (strE == null) {
                strE = "";
            }
            EmuFunctionJni.CBAB83334349A82525347BC4605C2473FB(zW ? 1 : 0, fVarA.f(), mUserPrefs.D0, strE);
        }
    }

    public static GameActivity getGameActivity() {
        return (GameActivity) gameActivity;
    }

    public static String getLoadingAutoSavePath() {
        if (!new File(mUserPrefs.B0).exists() && new File(mUserPrefs.C0).exists()) {
            return mUserPrefs.C0;
        }
        return mUserPrefs.B0;
    }

    public static Thread getNativeThread() {
        return sCoreThread;
    }

    public static OnStateCallbackListener getOnStateCallbackListener() {
        OnStateCallbackListener onStateCallbackListener;
        synchronized (sStateCallbackLock) {
            onStateCallbackListener = sStateCallbackListener;
        }
        return onStateCallbackListener;
    }

    public static void globalsRefresh(Activity activity, SurfaceView surfaceView, GameOverlay gameOverlay, AppData appData, UserPrefs userPrefs, boolean z) {
        gameActivity = activity;
        mSurface = surfaceView;
        mOverlay = gameOverlay;
        if (appData == null) {
            appData = new AppData(gameActivity);
        }
        if (userPrefs == null) {
            userPrefs = new UserPrefs(gameActivity, appData);
        }
        mAppData = appData;
        mUserPrefs = userPrefs;
        sEmuPauseCallbackListener = null;
        isEmuPause = false;
        EmuFunctionJni.setNativeSurface(surfaceView);
        EmuFunctionJni.cbSetNativeContext(activity);
        EmuFunctionJni.CBA2EDF596CC19A73C096B46027B264FC2(mUserPrefs.Q);
        if (z) {
            emuContextInit(activity);
        }
    }

    public static boolean isCbEmuStartupFail() {
        return isCbEmuSelfExit;
    }

    public static boolean isEmuPause() {
        return isEmuPause;
    }

    public static boolean isEmulatorShuttingDown() {
        return mIsShuttingDown;
    }

    public static boolean isFullVersion() {
        return EmuFunctionJni.CB3C9A223CA17A63F0D3E00612FDA159A7() != 0 ? true : true;
    }

    public static boolean isGameRunning() {
        return sCoreThread != null;
    }

    public static void loadN64Libraries(String str, int i2) {
        if (mLibrariesLoaded) {
            return;
        }
        mLibrariesLoaded = true;
        d.c.a.v0.g.b();
        EmuFunctionJni.loadLibraries(str, i2);
    }

    public static void onResize(int i2, int i3, int i4) {
        if (d.c.a.o0.c.s().r()) {
            return;
        }
        EmuFunctionJni.CB77BFA933E8446B49326149F9EA7A3DAB(i3, i4);
    }

    public static void pauseEmulator() {
        if (mIsShuttingDown) {
            return;
        }
        d.c.a.v0.g.b();
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.emuPause();
        } else {
            EmuFunctionJni.CB5C1D07A997BF3CB73C4DAF9A7623221F();
        }
        setEmuPause(true);
    }

    public static void removeOnFpsChangedListener(OnFpsChangedListener onFpsChangedListener) {
        synchronized (sFpsListeners) {
            sFpsListeners.remove(onFpsChangedListener);
        }
    }

    public static void resumeEmulator() {
        if (mIsShuttingDown) {
            return;
        }
        d.c.a.v0.g.b();
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.emuResume();
        } else {
            EmuFunctionJni.CB65BC65EEF737A674275F3CD16E4FC474();
        }
        setEmuPause(false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    public static void sendData(String str, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (TextUtils.isEmpty(str)) {
            EmuFunctionJni.CBC4912D27C1A14B0DCD2E2B59EA522D8A(0, 0, 0, 0, 0);
            return;
        }
        String[] strArr = new String[5];
        for (int i8 = 0; i8 < 5; i8++) {
            int i9 = i8 * 8;
            try {
                strArr[i8] = str.substring(i9, i9 + 8);
            } catch (IndexOutOfBoundsException e2) {
                e2.printStackTrace();
                i6 = 0;
                i3 = 0;
                i5 = 0;
                i4 = 0;
                if (i2 == 1) {
                    EmuFunctionJni.CBEA8A4F86C523DE84FC25CE32A5A8CF60(i7, i3, i4, i5, i6);
                } else if (i2 != 2) {
                    EmuFunctionJni.CBC4912D27C1A14B0DCD2E2B59EA522D8A(i7, i3, i4, i5, i6);
                } else {
                    EmuFunctionJni.CBB08D495F7AB4E60F9BA05F2726D8A943(i7, i3, i4, i5, i6);
                }
            } catch (NumberFormatException e3) {
                e3.printStackTrace();
                i6 = 0;
                i3 = 0;
                i5 = 0;
                i4 = 0;
                if (i2 == 1) {
                    EmuFunctionJni.CBEA8A4F86C523DE84FC25CE32A5A8CF60(i7, i3, i4, i5, i6);
                } else if (i2 != 2) {
                    EmuFunctionJni.CBC4912D27C1A14B0DCD2E2B59EA522D8A(i7, i3, i4, i5, i6);
                } else {
                    EmuFunctionJni.CBB08D495F7AB4E60F9BA05F2726D8A943(i7, i3, i4, i5, i6);
                }
            }
        }
        int i10 = (int) Long.parseLong(strArr[0], 16);
        i3 = (int) Long.parseLong(strArr[1], 16);
        i4 = (int) Long.parseLong(strArr[2], 16);
        i5 = (int) Long.parseLong(strArr[3], 16);
        i7 = i10;
        i6 = (int) Long.parseLong(strArr[4], 16);
        if (i2 == 1) {
            EmuFunctionJni.CBEA8A4F86C523DE84FC25CE32A5A8CF60(i7, i3, i4, i5, i6);
        } else if (i2 != 2) {
            EmuFunctionJni.CBC4912D27C1A14B0DCD2E2B59EA522D8A(i7, i3, i4, i5, i6);
        } else {
            EmuFunctionJni.CBB08D495F7AB4E60F9BA05F2726D8A943(i7, i3, i4, i5, i6);
        }
    }

    public static boolean setAudioReverb() {
        int iCBB04FCFD42142017960D3BBDF493C9FD7;
        UserPrefs userPrefs = mUserPrefs;
        if (!userPrefs.e0) {
            if (!mAppData.j) {
                return false;
            }
            if (EmuFunctionJni.CBB04FCFD42142017960D3BBDF493C9FD7(false) == 0) {
                return true;
            }
            Log.e(EmuFunctionJni.LOG_TAG, "Audio Reverb disabled error");
            return false;
        }
        int iA = userPrefs.a(d.c.a.o0.c.s().e());
        if (iA < 0) {
            iCBB04FCFD42142017960D3BBDF493C9FD7 = EmuFunctionJni.CBB04FCFD42142017960D3BBDF493C9FD7(false);
        } else {
            if (EmuFunctionJni.CB3D67E6BFFEDFC36E00BB4BF5BA94F825(iA) != 0) {
                d.c.a.v0.g.a("CBLOG_ERROR", "Audio Reverb setting error, reverb=" + iA);
                return false;
            }
            iCBB04FCFD42142017960D3BBDF493C9FD7 = EmuFunctionJni.CBB04FCFD42142017960D3BBDF493C9FD7(true);
        }
        if (iCBB04FCFD42142017960D3BBDF493C9FD7 == 0) {
            return true;
        }
        Log.e(EmuFunctionJni.LOG_TAG, "Audio Reverb enabled error");
        return false;
    }

    public static boolean setAudioSummary() {
        int i2;
        int i3;
        Activity activity;
        if (!AppData.I || (activity = gameActivity) == null) {
            i2 = 0;
            i3 = 0;
        } else {
            AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
            try {
                i3 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
            } catch (Exception e2) {
                e2.printStackTrace();
                i3 = 0;
            }
            try {
                i2 = Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
            } catch (Exception e3) {
                e3.printStackTrace();
                i2 = 0;
            }
        }
        int i4 = i3 == 0 ? 128 : i3;
        int i5 = i2 == 0 ? 44100 : i2;
        UserPrefs userPrefs = mUserPrefs;
        return EmuFunctionJni.CBD0FDAACC18FE9C39BCC9EFB70EDE4729(userPrefs.l0 ? 1 : 0, userPrefs.m0 ? 1 : 0, i5, i4, userPrefs.n0 ? 1 : 0, userPrefs.o0) == 0;
    }

    public static boolean setAudioVolumeInfo() {
        UserPrefs userPrefs = mUserPrefs;
        return EmuFunctionJni.CB1CE49456F61375C166FD1FC636715F5D(userPrefs.l0 ? 1 : 0, userPrefs.n0 ? 1 : 0, userPrefs.o0) == 0;
    }

    public static void setCbEmuStartupFail(boolean z) {
        isCbEmuSelfExit = z;
    }

    public static void setEmuPause(boolean z) {
        isEmuPause = z;
        OnEmuPauseCallbackListener onEmuPauseCallbackListener = sEmuPauseCallbackListener;
        if (onEmuPauseCallbackListener != null) {
            onEmuPauseCallbackListener.a(z);
        }
    }

    public static void setEmulatorWindow(Object obj) {
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.setNativeWindow(obj);
        } else {
            EmuFunctionJni.cbSetNativeWindow(obj);
        }
    }

    public static void setFullVersion(boolean z) {
        boolean z2 = !z;
        isFullVersion = z2;
        EmuFunctionJni.CB707F204945FD8722B87CFB5E6CB8E806(z2);
    }

    public static void setOnEmuPauseCallbackListener(OnEmuPauseCallbackListener onEmuPauseCallbackListener) {
        synchronized (sEmuPauseCallbackLock) {
            sEmuPauseCallbackListener = onEmuPauseCallbackListener;
        }
    }

    public static void setOnExtractorCallbackListener(OnExtractorCallbackListener onExtractorCallbackListener) {
        synchronized (sExtractorCallbackLock) {
            sExtractorCallbackListener = onExtractorCallbackListener;
        }
    }

    public static void setOnMessageCallbackListener(OnMessageCallbackListener onMessageCallbackListener) {
        synchronized (sMessageCallbackLock) {
            sMessageCallbackListener = onMessageCallbackListener;
        }
    }

    public static void setOnRenderSizeChangedListener(OnRenderSizeChangedListener onRenderSizeChangedListener) {
        synchronized (sRenderSizeChangedLock) {
            sRenderSizeChangedListener = onRenderSizeChangedListener;
        }
    }

    public static void setOnStateCallbackListener(OnStateCallbackListener onStateCallbackListener) {
        synchronized (sStateCallbackLock) {
            sStateCallbackListener = onStateCallbackListener;
        }
    }

    public static void setPluginAttachPath(Context context) {
        EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(5, AppData.a(context, d.c.a.o0.c.s().p()), false);
    }

    public static void setStartupMode(String str, boolean z) {
        if (str == null || !z) {
            str = null;
        }
        sCheatOptions = str;
        sIsRestarting = z;
    }

    public static boolean setStereoVolume() {
        if (!mAppData.j) {
            return false;
        }
        if (d.c.a.o0.c.s().r()) {
            return true;
        }
        int iCB56375C713241CC19C6F476EAD4B99F8B = EmuFunctionJni.CB56375C713241CC19C6F476EAD4B99F8B();
        int iCB14DBDC05D9167C03E81126CF1328B285 = EmuFunctionJni.CB14DBDC05D9167C03E81126CF1328B285();
        float f2 = (iCB14DBDC05D9167C03E81126CF1328B285 * mUserPrefs.o0) / 100.0f;
        int iCBE46EA8E55C2B8D06F42B0407C77680EE = EmuFunctionJni.CBE46EA8E55C2B8D06F42B0407C77680EE(Math.round(f2));
        Log.i(EmuFunctionJni.LOG_TAG, "[SET VOLUME]curr=" + iCB56375C713241CC19C6F476EAD4B99F8B + ",max=" + iCB14DBDC05D9167C03E81126CF1328B285 + ",set=" + Math.round(f2) + ",ret=" + iCBE46EA8E55C2B8D06F42B0407C77680EE);
        return iCBE46EA8E55C2B8D06F42B0407C77680EE == 0;
    }

    public static void setWatchDog() {
        mHandler.postDelayed(mTimeOutKill, 10000L);
    }

    public static void shutdownEmulator(int i2) {
        UserPrefs userPrefs;
        d.c.a.v0.g.a();
        if (mIsShuttingDown || gameActivity == null || (userPrefs = mUserPrefs) == null) {
            return;
        }
        String str = userPrefs.B0;
        mIsShuttingDown = true;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        if (cVarS.r()) {
            setOnStateCallbackListener(new f(str, cVarS, i2));
            if (isEmuPause()) {
                EmuFunctionJni.emuResume();
            }
            EmuFunctionJni.emuSaveFile(str);
        } else {
            setOnStateCallbackListener(new e(cVarS, i2));
            if (EmuFunctionJni.CB34A9927F3069B68F4192CEBC7948536B() == 3) {
                if (cVarS.k() == 1) {
                    System.exit(0);
                }
                Intent intent = new Intent();
                intent.putExtra("key_coreResult", 0);
                gameActivity.setResult(-12, intent);
                gameActivity.finish();
                return;
            }
            EmuFunctionJni.CB5C1D07A997BF3CB73C4DAF9A7623221F();
            EmuFunctionJni.CB713E4B8D32A26B4091F426D41F9C602F(mUserPrefs.B0, true);
        }
        setWatchDog();
    }

    public static void startupEmulator(String str, String str2, UserPrefs userPrefs, N64Data n64Data, boolean z) {
        if (sCoreThread != null) {
            d.c.a.v0.g.a("CBLOG_WARNING", "Game not finished, do nothing!");
            return;
        }
        mIsShuttingDown = false;
        mUserPrefs = userPrefs;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        EmuFunctionJni.emuKeepInPause(false);
        d.c.a.v0.g.b();
        setAudioSummary();
        if (cVarS.r()) {
            loadN64Libraries(n64Data.i, Build.VERSION.SDK_INT);
            isCbEmuSelfExit = false;
            Thread thread = new Thread(new c(n64Data, str, cVarS), "CoreThread");
            sCoreThread = thread;
            thread.start();
            if (!sIsRestarting && !isCbEmuSelfExit && !z) {
                sIsRestarting = false;
                a0.a(gameActivity, R.string.toast_loadingSession, new Object[0]);
            }
            if (isCbEmuSelfExit) {
                return;
            }
            resumeEmulator();
            return;
        }
        isCbEmuSelfExit = false;
        Thread thread2 = new Thread(new d(cVarS, str2, str), "CoreThread");
        sCoreThread = thread2;
        thread2.start();
        if (!isCbEmuSelfExit) {
            waitForEmuState(CB_SIGNAL_GROUP_STATE, 0);
        }
        boolean z2 = isCbEmuSelfExit;
        if (sIsRestarting || z2) {
            return;
        }
        sIsRestarting = false;
        EmuFunctionJni.CB1B5C5BB30F9C1A5D4B1F0950B89810AD(getLoadingAutoSavePath(), true);
        waitForEmuState(CB_SIGNAL_GROUP_COMMAND, 2);
    }

    public static void unloadN64Libraries() {
        if (mLibrariesLoaded) {
            mLibrariesLoaded = false;
            d.c.a.v0.g.b();
            EmuFunctionJni.unloadLibraries();
        }
    }

    public static void unsetEmulatorWindow() {
        if (d.c.a.o0.c.s().r()) {
            EmuFunctionJni.unsetNativeWindow();
        } else {
            EmuFunctionJni.cbUnsetNativeWindow();
        }
    }

    public static boolean updateRecent(UserPrefs userPrefs) {
        if (userPrefs == null) {
            return false;
        }
        ArrayDeque<String> arrayDequeK = userPrefs.k(userPrefs.P0);
        String str = userPrefs.f1848b;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (arrayDequeK.contains(str)) {
            arrayDequeK.remove(str);
        }
        try {
            arrayDequeK.offerFirst(str);
        } catch (NullPointerException unused) {
        }
        userPrefs.a(userPrefs.P0, arrayDequeK);
        return true;
    }

    public static boolean verifyDeveloperPayload(Purchase purchase) {
        purchase.a();
        return true;
    }

    public static void waitForEmuAction(int i2) {
        d.c.a.v0.g.b();
        Object obj = new Object();
        setOnStateCallbackListener(new g(i2, obj));
        setWatchDog();
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public static void waitForEmuState(int i2) {
        d.c.a.v0.g.b();
        Object obj = new Object();
        setOnStateCallbackListener(new h(i2, obj));
        setWatchDog();
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public static void waitForEmuState(int i2, int i3) {
        d.c.a.v0.g.b();
        Object obj = new Object();
        setOnStateCallbackListener(new i(i2, i3, obj));
        setWatchDog();
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
