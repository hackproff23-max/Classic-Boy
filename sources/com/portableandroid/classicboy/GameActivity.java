package com.portableandroid.classicboy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import c.b.k.j;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferThreadPool;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.N64Data;
import com.portableandroid.classicboy.settings.UserPrefs;
import com.portableandroid.classicboy.view.GameOverlay;
import d.b.a.a.b.l.o;
import d.c.a.j0.f;
import d.c.a.l0.l;
import d.c.a.l0.n.i;
import d.c.a.p;
import d.c.a.q;
import d.c.a.s0.h;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.e1;
import d.c.a.v0.g;
import d.c.a.v0.j1;
import d.c.a.v0.m1;
import d.c.a.v0.q1;
import d.c.a.v0.v;
import d.c.a.v0.z;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GameActivity extends j implements View.OnKeyListener, SurfaceHolder.Callback, EmuFunction.OnRenderSizeChangedListener, EmuFunction.OnFpsChangedListener, EmuFunction.OnMessageCallbackListener {
    public ArrayList<d.c.a.l0.a> A;
    public d.c.a.l0.n.j B;
    public d.c.a.l0.n.b C;
    public d.c.a.l0.j D;
    public d.c.a.l0.m.c E;
    public d.c.a.l0.m.b F;
    public Controller G;
    public l H;
    public MenuItem I;
    public Menu J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public f S;
    public String T;
    public boolean U;
    public String V;
    public String W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public d.c.a.o0.c q;
    public d.c.a.s0.a r;
    public AppData s;
    public N64Data t;
    public UserPrefs u;
    public Handler v;
    public View w;
    public SurfaceView x;
    public GameOverlay y;
    public d.c.a.w0.a z;
    public int Q = 0;
    public int R = TransferThreadPool.WAIT_TIME;
    public boolean a0 = false;
    public final Runnable b0 = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.f fVar;
            GameOverlay gameOverlay = GameActivity.this.y;
            if (gameOverlay != null) {
                UserPrefs userPrefs = gameOverlay.f1863d;
                if (userPrefs.f1849c && userPrefs.f1851e && System.currentTimeMillis() - gameOverlay.n > gameOverlay.f1863d.f * 1000 * 2) {
                    d.c.a.l0.n.j jVar = gameOverlay.f;
                    if (jVar == null || jVar.f()) {
                        gameOverlay.n = System.currentTimeMillis();
                    } else if (!gameOverlay.C) {
                        if (gameOverlay.o) {
                            gameOverlay.d();
                        } else if (gameOverlay.j.o && (fVar = gameOverlay.G) != null) {
                            fVar.a(0);
                            gameOverlay.f.a(true, false);
                            gameOverlay.C = true;
                            gameOverlay.postInvalidate();
                            g.b();
                        }
                    }
                }
            }
            GameActivity gameActivity = GameActivity.this;
            gameActivity.v.postDelayed(gameActivity.b0, 500L);
        }
    }

    public class b implements b1 {
        public final /* synthetic */ MenuItem a;

        public b(MenuItem menuItem) {
            this.a = menuItem;
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                boolean zR = GameActivity.this.q.r();
                g.b();
                if (zR) {
                    EmuFunctionJni.emuReset();
                } else {
                    d.c.a.o0.d.a(GameActivity.this, this.a);
                }
            }
            EmuFunction.resumeEmulator();
            GameActivity.this.N = false;
        }
    }

    public class c implements EmuFunction.OnStateCallbackListener {
        public c() {
        }

        @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
        public void a(int i, int i2, int i3) {
            if (i == 11) {
                EmuFunction.setOnStateCallbackListener(null);
                StringBuilder sb = new StringBuilder();
                GameActivity gameActivity = GameActivity.this;
                sb.append(gameActivity.u.d(gameActivity.q.k, 0));
                sb.append(".png");
                EmuFunctionJni.takeScreenshot(sb.toString());
                g.b();
            }
        }
    }

    public class d implements e1 {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1766b;

        public d(Context context, String str) {
            this.a = context;
            this.f1766b = str;
        }

        @Override // d.c.a.v0.e1
        public void a(File file, int i) {
            if (i >= 0) {
                if (!file.isFile()) {
                    GameActivity.this.a(this.a, file, this.f1766b);
                    return;
                }
                if (file.isFile()) {
                    if (file.getName().equals("198906040101") && !GameActivity.this.u.x0.getBoolean("LocaleRemark", false)) {
                        d.a.a.a.a.a(GameActivity.this.u.x0, "LocaleRemark", true);
                        EmuFunctionJni.msgActivity = GameActivity.this;
                        EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(4);
                        EmuFunctionJni.msgActivity = null;
                        return;
                    }
                    GameActivity.a(GameActivity.this, file);
                }
                Log.w(EmuFunctionJni.LOG_TAG, "[loadStateFromPrompt->onDialogClosed] emuResume...");
            }
            EmuFunction.resumeEmulator();
            GameActivity.this.N = false;
        }
    }

    public static /* synthetic */ void a(GameActivity gameActivity, File file) {
        if (gameActivity == null) {
            throw null;
        }
        a0.a(gameActivity, gameActivity.getString(R.string.toast_loadingFile, new Object[]{file.getName()}));
        boolean zR = gameActivity.q.r();
        String absolutePath = file.getAbsolutePath();
        if (zR) {
            EmuFunctionJni.emuLoadFile(absolutePath);
        } else {
            EmuFunctionJni.CB1B5C5BB30F9C1A5D4B1F0950B89810AD(absolutePath, false);
        }
    }

    public static /* synthetic */ void a(GameActivity gameActivity, String str) {
        if (gameActivity == null) {
            throw null;
        }
        File file = new File(d.a.a.a.a.a(new StringBuilder(), gameActivity.P, "/", str));
        if (file.exists()) {
            o.a(gameActivity, gameActivity.getString(R.string.confirm_title), gameActivity.getString(R.string.confirmOverwriteFile_message, new Object[]{str}), new q(gameActivity, file));
            return;
        }
        new File(gameActivity.P).mkdirs();
        a0.a(gameActivity, gameActivity.getString(R.string.toast_savingFile, new Object[]{file.getName()}));
        if (gameActivity.q.r()) {
            EmuFunctionJni.emuSaveFile(file.getAbsolutePath());
        } else {
            EmuFunctionJni.CB713E4B8D32A26B4091F426D41F9C602F(file.getAbsolutePath(), false);
        }
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnMessageCallbackListener
    public void a(int i, int i2, int i3, String str) {
        g.b();
    }

    public final void a(int i, int i2, MenuItem menuItem) {
        this.u.b("inputPakTypeNew%1$d", i, i2);
        if (this.q.r()) {
            EmuFunctionJni.inputSetConfig(i - 1, true, i2);
        } else {
            EmuFunctionJni.CB7CB8FB8A1C57B6377B4099E140A937F8(i - 1, true, this.u.c(i), this.q.a());
        }
        if (menuItem != null) {
            menuItem.setChecked(true);
            a0.a(this, menuItem.getTitle().toString() + InstructionFileId.DOT);
        }
        EmuFunction.resumeEmulator();
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnRenderSizeChangedListener
    public void a(int i, boolean z, int i2, int i3, float f) {
        this.x.getHolder().setFixedSize(i2, i3);
        Point dimension = this.y.getDimension();
        UserPrefs userPrefs = this.u;
        if (z) {
            i3 >>= 1;
        }
        userPrefs.a(this, i, f, i2, i3, dimension.x, dimension.y);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        UserPrefs userPrefs2 = this.u;
        layoutParams.width = userPrefs2.t0;
        layoutParams.height = userPrefs2.u0;
        layoutParams.gravity = userPrefs2.R | 1;
        this.x.setLayoutParams(layoutParams);
        UserPrefs userPrefs3 = this.u;
        EmuFunctionJni.CBD87D9F3128FB9A64D38067AED7730630(userPrefs3.v0, userPrefs3.w0, userPrefs3.t0, userPrefs3.u0);
        EmuFunctionJni.CBA35F527233905C46F5B192ADCA2D9E03(true);
        if (this.u.P != -1 || this.a0) {
            return;
        }
        setRequestedOrientation(-1);
        this.a0 = true;
    }

    public void a(Context context, File file, String str) {
        o.a(context, str, null, file, true, true, true, false, new v(), new d(context, str));
    }

    public final void a(Menu menu, int i, boolean z, int i2) {
        SubMenu subMenu;
        int i3;
        boolean zHasVibrator;
        MenuItem menuItemFindItem = menu.findItem(R.id.menuItem_paks);
        int i4 = (i - 1) * 4;
        int i5 = 3;
        boolean z2 = true;
        if (i2 == 2) {
            i5 = 1;
        } else if (i2 == 3) {
            i5 = 2;
        } else if (i2 != 4) {
            i5 = 0;
        }
        if (z) {
            menuItemFindItem.getSubMenu().getItem(i5 + i4).setChecked(true);
            Vibrator vibrator = (Vibrator) getSystemService("vibrator");
            if (AppData.D) {
                zHasVibrator = vibrator.hasVibrator();
            } else {
                zHasVibrator = vibrator != null;
            }
            if (!AppData.H && (i != 1 || !zHasVibrator)) {
                z2 = false;
            }
            if (z2) {
                return;
            }
            subMenu = menuItemFindItem.getSubMenu();
            i3 = i4 + 2;
        } else {
            menuItemFindItem.getSubMenu().getItem(i4 + 3).setVisible(false);
            menuItemFindItem.getSubMenu().getItem(i4 + 2).setVisible(false);
            menuItemFindItem.getSubMenu().getItem(i4 + 1).setVisible(false);
            subMenu = menuItemFindItem.getSubMenu();
            i3 = i4 + 0;
        }
        subMenu.getItem(i3).setVisible(false);
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnFpsChangedListener
    public void b(int i) {
        g.a();
        if (this.u.P != -1 || this.a0) {
            return;
        }
        setRequestedOrientation(-1);
        this.a0 = true;
    }

    public final void b(int i, boolean z) {
        int iCBB04FCFD42142017960D3BBDF493C9FD7;
        MenuItem item;
        this.Q = i;
        UserPrefs userPrefs = this.u;
        int i2 = this.q.k;
        if (userPrefs == null) {
            throw null;
        }
        d.a.a.a.a.a(userPrefs.x0, d.c.a.o0.c.s().b(i2) + "_audioReverb", i);
        Menu menu = this.J;
        if (menu != null && (item = menu.getItem(this.Q + 1)) != null) {
            item.setChecked(true);
        }
        if (i >= 0) {
            iCBB04FCFD42142017960D3BBDF493C9FD7 = EmuFunctionJni.CB3D67E6BFFEDFC36E00BB4BF5BA94F825(this.Q % 30);
            if (iCBB04FCFD42142017960D3BBDF493C9FD7 == 0) {
                iCBB04FCFD42142017960D3BBDF493C9FD7 = EmuFunctionJni.CBB04FCFD42142017960D3BBDF493C9FD7(true);
            }
        } else {
            iCBB04FCFD42142017960D3BBDF493C9FD7 = EmuFunctionJni.CBB04FCFD42142017960D3BBDF493C9FD7(false);
        }
        if (z) {
            a0.a(this, iCBB04FCFD42142017960D3BBDF493C9FD7 == 0 ? getString(R.string.toast_setAudioReverbSuccess, new Object[0]) : getString(R.string.toast_setAudioReverbFail, new Object[0]));
        }
        if (EmuFunction.isEmuPause()) {
            Log.w(EmuFunctionJni.LOG_TAG, "[setAudioReverb] emuResume...");
            EmuFunction.resumeEmulator();
        }
    }

    public final void k() {
        int i;
        View view = this.w;
        if (view != null) {
            if (AppData.K && this.u.W) {
                i = 5894;
            } else {
                view = this.w;
                i = 1;
            }
            view.setSystemUiVisibility(i);
        }
    }

    public void l() {
        if (!this.u.j() && (!this.q.p() || this.q.b().z != 1)) {
            EmuFunctionJni.msgActivity = this;
            EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
            EmuFunctionJni.msgActivity = null;
            return;
        }
        EmuFunction.pauseEmulator();
        String strD = this.u.d(this.q.k, 0);
        if (!d.a.a.a.a.b(strD)) {
            UserPrefs userPrefs = this.u;
            int i = this.q.k;
            if (userPrefs == null) {
                throw null;
            }
            strD = userPrefs.J0 + "/" + new File(userPrefs.f1848b).getName() + InstructionFileId.DOT + d.c.a.o0.c.s().b(i) + ".sta0";
        }
        if (d.a.a.a.a.b(strD)) {
            a0.a(this, getString(R.string.toast_quickLoading, new Object[0]));
            if (this.q.r()) {
                EmuFunctionJni.emuLoadFile(strD);
            } else {
                EmuFunctionJni.CB1B5C5BB30F9C1A5D4B1F0950B89810AD(strD, false);
            }
        }
        Log.w(EmuFunctionJni.LOG_TAG, "[loadQuickSlot] emuResume...");
        EmuFunction.resumeEmulator();
        this.N = false;
    }

    public void m() {
        a0.a(this, getString(R.string.toast_quickSaving, new Object[0]));
        EmuFunction.pauseEmulator();
        if (this.q.r()) {
            EmuFunction.setOnStateCallbackListener(new c());
            EmuFunctionJni.emuSaveFile(this.u.d(this.q.k, 0));
        } else {
            EmuFunctionJni.CB713E4B8D32A26B4091F426D41F9C602F(this.u.d(this.q.k, 0), false);
        }
        Log.w(EmuFunctionJni.LOG_TAG, "[saveQuickSlot] emuResume...");
        EmuFunction.resumeEmulator();
        this.N = false;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        f fVar;
        g.b();
        this.M = false;
        if (i == 1 && i2 == -1) {
            String stringExtra = intent.getStringExtra("key_cheatsPayload");
            boolean booleanExtra = intent.getBooleanExtra("key_cheatsApply", false);
            this.T = stringExtra;
            g.b();
            if (booleanExtra && (fVar = this.S) != null) {
                String str = fVar.n;
                if (str == null) {
                    str = "";
                }
                EmuFunctionJni.CBAB83334349A82525347BC4605C2473FB(this.u.w() ? 1 : 0, this.S.f2393b, this.u.D0, str);
            }
            String str2 = stringExtra != null ? stringExtra : "";
            if (this.q.r()) {
                EmuFunctionJni.setCheatArgs(str2);
            } else {
                EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, "menuCheats", 1, str2, null);
            }
            this.N = false;
            g.a("CBLOG_DEBUG", "cheatArgs = " + stringExtra + ", appyChanged = " + booleanExtra);
            return;
        }
        if (i == 20560 && i2 == -1) {
            int intExtra = intent.getIntExtra("slotIndex", 0);
            g.a("CBLOG_DEBUG", "save slot " + intExtra);
            this.u.f(this.q.k, intExtra);
            if (intExtra < 0 || intExtra >= 10) {
                Log.e(EmuFunctionJni.LOG_TAG, "[saveSlot] slot index error!");
                return;
            }
            a0.a(this, intExtra == 0 ? getString(R.string.toast_quickSaving, new Object[0]) : getString(R.string.toast_savingSlot, new Object[]{Integer.valueOf(intExtra)}));
            EmuFunction.pauseEmulator();
            if (this.q.r()) {
                EmuFunction.setOnStateCallbackListener(new d.c.a.o(this));
                EmuFunctionJni.emuSaveFile(this.u.a(this.q.k, true));
            } else {
                EmuFunctionJni.CB713E4B8D32A26B4091F426D41F9C602F(this.u.a(this.q.k, true), false);
            }
            EmuFunction.resumeEmulator();
            this.N = false;
            return;
        }
        if (i != 41120 || i2 != -1) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        int intExtra2 = intent.getIntExtra("slotIndex", 0);
        g.a("CBLOG_DEBUG", "load slot " + intExtra2);
        this.u.e(this.q.k, intExtra2);
        if (intExtra2 < 0 || intExtra2 >= 10) {
            Log.e(EmuFunctionJni.LOG_TAG, "[loadSlot] slot index error!");
            return;
        }
        if (!this.u.j() && (!this.q.p() || this.q.b().z != 1)) {
            EmuFunctionJni.msgActivity = this;
            EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
            EmuFunctionJni.msgActivity = null;
            return;
        }
        EmuFunction.pauseEmulator();
        String strA = this.u.a(this.q.k, false);
        if (!d.a.a.a.a.b(strA)) {
            UserPrefs userPrefs = this.u;
            int i3 = this.q.k;
            if (userPrefs == null) {
                throw null;
            }
            String strB = d.c.a.o0.c.s().b(i3);
            strA = userPrefs.J0 + "/" + new File(userPrefs.f1848b).getName() + InstructionFileId.DOT + strB + ".sta" + userPrefs.x0.getInt(d.a.a.a.a.b(strB, "_LoadSlot"), 0);
        }
        if (d.a.a.a.a.b(strA)) {
            a0.a(this, intExtra2 == 0 ? getString(R.string.toast_quickLoading, new Object[0]) : getString(R.string.toast_loadingSlot, new Object[]{Integer.valueOf(intExtra2)}));
            if (this.q.r()) {
                EmuFunctionJni.emuLoadFile(strA);
            } else {
                EmuFunctionJni.CB1B5C5BB30F9C1A5D4B1F0950B89810AD(strA, false);
            }
        }
        EmuFunction.resumeEmulator();
        this.N = false;
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i = configuration.keyboard;
        g.b();
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        int i;
        g.a();
        int itemId = menuItem.getItemId();
        if (itemId != R.id.menuItem_reverbDisable) {
            switch (itemId) {
                case R.id.menuItem_audioReverb /* 2131362284 */:
                    this.N = true;
                    break;
                case R.id.menuItem_audioReverb0 /* 2131362285 */:
                    b(0, true);
                    break;
                case R.id.menuItem_audioReverb1 /* 2131362286 */:
                    b(1, true);
                    break;
                case R.id.menuItem_audioReverb10 /* 2131362287 */:
                    i = 10;
                    break;
                case R.id.menuItem_audioReverb11 /* 2131362288 */:
                    i = 11;
                    break;
                case R.id.menuItem_audioReverb12 /* 2131362289 */:
                    i = 12;
                    break;
                case R.id.menuItem_audioReverb13 /* 2131362290 */:
                    i = 13;
                    break;
                case R.id.menuItem_audioReverb14 /* 2131362291 */:
                    i = 14;
                    break;
                case R.id.menuItem_audioReverb15 /* 2131362292 */:
                    i = 15;
                    break;
                case R.id.menuItem_audioReverb16 /* 2131362293 */:
                    i = 16;
                    break;
                case R.id.menuItem_audioReverb17 /* 2131362294 */:
                    i = 17;
                    break;
                case R.id.menuItem_audioReverb18 /* 2131362295 */:
                    i = 18;
                    break;
                case R.id.menuItem_audioReverb19 /* 2131362296 */:
                    i = 19;
                    break;
                case R.id.menuItem_audioReverb2 /* 2131362297 */:
                    b(2, true);
                    break;
                case R.id.menuItem_audioReverb20 /* 2131362298 */:
                    i = 20;
                    break;
                case R.id.menuItem_audioReverb21 /* 2131362299 */:
                    i = 21;
                    break;
                case R.id.menuItem_audioReverb22 /* 2131362300 */:
                    i = 22;
                    break;
                case R.id.menuItem_audioReverb23 /* 2131362301 */:
                    i = 23;
                    break;
                case R.id.menuItem_audioReverb24 /* 2131362302 */:
                    i = 24;
                    break;
                case R.id.menuItem_audioReverb25 /* 2131362303 */:
                    i = 25;
                    break;
                case R.id.menuItem_audioReverb26 /* 2131362304 */:
                    i = 26;
                    break;
                case R.id.menuItem_audioReverb27 /* 2131362305 */:
                    i = 27;
                    break;
                case R.id.menuItem_audioReverb28 /* 2131362306 */:
                    i = 28;
                    break;
                case R.id.menuItem_audioReverb29 /* 2131362307 */:
                    i = 29;
                    break;
                case R.id.menuItem_audioReverb3 /* 2131362308 */:
                    b(3, true);
                    break;
                case R.id.menuItem_audioReverb4 /* 2131362309 */:
                    b(4, true);
                    break;
                case R.id.menuItem_audioReverb5 /* 2131362310 */:
                    i = 5;
                    break;
                case R.id.menuItem_audioReverb6 /* 2131362311 */:
                    i = 6;
                    break;
                case R.id.menuItem_audioReverb7 /* 2131362312 */:
                    i = 7;
                    break;
                case R.id.menuItem_audioReverb8 /* 2131362313 */:
                    i = 8;
                    break;
                case R.id.menuItem_audioReverb9 /* 2131362314 */:
                    i = 9;
                    break;
                default:
                    switch (itemId) {
                        case R.id.menuItem_core_settings /* 2131362320 */:
                            EmuFunction.shutdownEmulator(3);
                            break;
                        case R.id.menuItem_ctrl_settings /* 2131362321 */:
                            EmuFunction.shutdownEmulator(2);
                            break;
                        default:
                            switch (itemId) {
                                case R.id.menuItem_exit /* 2131362324 */:
                                    EmuFunction.shutdownEmulator(0);
                                    break;
                                case R.id.menuItem_fileLoad /* 2131362325 */:
                                    if (this.u.j() || (this.q.p() && this.q.b().z == 1)) {
                                        this.N = true;
                                        EmuFunction.pauseEmulator();
                                        a(this, new File(this.P), getText(R.string.menuItem_fileLoad).toString());
                                    } else {
                                        EmuFunctionJni.msgActivity = this;
                                        EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
                                        EmuFunctionJni.msgActivity = null;
                                    }
                                    break;
                                case R.id.menuItem_fileSave /* 2131362326 */:
                                    this.N = true;
                                    EmuFunction.pauseEmulator();
                                    CharSequence text = getText(R.string.menuItem_fileSave);
                                    String name = new File(this.u.f1848b).getName();
                                    int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
                                    String strB = iLastIndexOf > 0 ? name.substring(0, iLastIndexOf) + ".sta" : d.a.a.a.a.b(name, ".sta");
                                    o.a((Context) this, text, (CharSequence) null, (CharSequence) strB, 1, true, (j1) new p(this, strB));
                                    break;
                                default:
                                    switch (itemId) {
                                        case R.id.menuItem_overlay /* 2131362337 */:
                                            boolean z = !this.U;
                                            this.U = z;
                                            this.y.b(!z);
                                            d.c.a.w0.a aVar = this.z;
                                            if (aVar != null) {
                                                if (!this.U) {
                                                    aVar.o = true;
                                                } else {
                                                    aVar.o = false;
                                                    aVar.n = false;
                                                }
                                            }
                                            break;
                                        case R.id.menuItem_pak1_empty /* 2131362338 */:
                                            a(1, 1, menuItem);
                                            break;
                                        case R.id.menuItem_pak1_mem /* 2131362339 */:
                                            a(1, 2, menuItem);
                                            break;
                                        case R.id.menuItem_pak1_rumble /* 2131362340 */:
                                            a(1, 3, menuItem);
                                            break;
                                        case R.id.menuItem_pak1_transfer /* 2131362341 */:
                                            a(1, 4, menuItem);
                                            break;
                                        case R.id.menuItem_pak2_empty /* 2131362342 */:
                                            a(2, 1, menuItem);
                                            break;
                                        case R.id.menuItem_pak2_mem /* 2131362343 */:
                                            a(2, 2, menuItem);
                                            break;
                                        case R.id.menuItem_pak2_rumble /* 2131362344 */:
                                            a(2, 3, menuItem);
                                            break;
                                        case R.id.menuItem_pak2_transfer /* 2131362345 */:
                                            a(2, 4, menuItem);
                                            break;
                                        case R.id.menuItem_pak3_empty /* 2131362346 */:
                                            a(3, 1, menuItem);
                                            break;
                                        case R.id.menuItem_pak3_mem /* 2131362347 */:
                                            a(3, 2, menuItem);
                                            break;
                                        case R.id.menuItem_pak3_rumble /* 2131362348 */:
                                            a(3, 3, menuItem);
                                            break;
                                        case R.id.menuItem_pak3_transfer /* 2131362349 */:
                                            a(3, 4, menuItem);
                                            break;
                                        case R.id.menuItem_pak4_empty /* 2131362350 */:
                                            a(4, 1, menuItem);
                                            break;
                                        case R.id.menuItem_pak4_mem /* 2131362351 */:
                                            a(4, 2, menuItem);
                                            break;
                                        case R.id.menuItem_pak4_rumble /* 2131362352 */:
                                            a(4, 3, menuItem);
                                            break;
                                        case R.id.menuItem_pak4_transfer /* 2131362353 */:
                                            a(4, 4, menuItem);
                                            break;
                                        case R.id.menuItem_paks /* 2131362354 */:
                                            this.N = true;
                                            break;
                                        default:
                                            switch (itemId) {
                                                case R.id.menuItem_setIme /* 2131362361 */:
                                                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
                                                    if (inputMethodManager != null) {
                                                        inputMethodManager.showInputMethodPicker();
                                                    }
                                                    break;
                                                case R.id.menuItem_settings /* 2131362362 */:
                                                    EmuFunction.shutdownEmulator(1);
                                                    break;
                                                case R.id.menuItem_slotLoad /* 2131362363 */:
                                                    Intent intent = new Intent(this, (Class<?>) SlotsActivity.class);
                                                    intent.putExtra("isSlotSave", false);
                                                    EmuFunctionJni.emuKeepInPause(true);
                                                    this.N = true;
                                                    this.M = true;
                                                    startActivityForResult(intent, 41120);
                                                    break;
                                                case R.id.menuItem_slotSave /* 2131362364 */:
                                                    Intent intent2 = new Intent(this, (Class<?>) SlotsActivity.class);
                                                    intent2.putExtra("isSlotSave", true);
                                                    EmuFunctionJni.emuKeepInPause(true);
                                                    this.N = true;
                                                    this.M = true;
                                                    startActivityForResult(intent2, 20560);
                                                    break;
                                                default:
                                                    if (d.c.a.o0.d.a(menuItem, "MenuItem", "menuCheats")) {
                                                        Intent intent3 = new Intent(this, (Class<?>) CheatsActivity.class);
                                                        f fVar = this.S;
                                                        if (fVar != null) {
                                                            if (fVar.k) {
                                                                fVar.o = this.u.D0;
                                                            }
                                                            intent3.putExtra("cheatSettings", this.S);
                                                            intent3.putExtra("cheatArgs", this.u.s());
                                                            intent3.putExtra("isGameRunning", true);
                                                            EmuFunctionJni.emuKeepInPause(true);
                                                            this.N = true;
                                                            startActivityForResult(intent3, 1);
                                                        }
                                                    } else if (!d.c.a.o0.d.a(menuItem, "MenuItem", "menuReset")) {
                                                        d.c.a.o0.d.a(this, menuItem);
                                                    } else {
                                                        CharSequence text2 = getText(R.string.confirm_title);
                                                        CharSequence text3 = getText(R.string.confirmMenuResetGame_message);
                                                        this.N = true;
                                                        EmuFunction.pauseEmulator();
                                                        o.a(this, text2, text3, new b(menuItem));
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return super.onContextItemSelected(menuItem);
        }
        i = -1;
        b(i, true);
        return super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onContextMenuClosed(Menu menu) {
        g.a();
        this.L = false;
        if (!this.N && EmuFunction.isEmuPause()) {
            EmuFunction.resumeEmulator();
        }
        super.onContextMenuClosed(menu);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        AppData appData;
        UserPrefs userPrefs;
        GameOverlay gameOverlay;
        d.c.a.l0.n.j jVar;
        d.c.a.l0.n.b bVar;
        d.c.a.l0.j jVar2;
        ArrayList arrayList;
        boolean z;
        float f;
        int i;
        Vibrator vibrator;
        N64Data n64Data;
        StringBuilder sb;
        String str;
        String strB;
        StringBuilder sbA;
        String str2;
        int i2;
        g.a();
        super.onCreate(bundle);
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.r = aVarA;
        if (aVarA.f2600e && Runtime.getRuntime().availableProcessors() > 1) {
            Process.setThreadPriority(-19);
        }
        Intent intent = getIntent();
        this.V = intent.getStringExtra("romPath");
        this.W = intent.getStringExtra("subsystem");
        boolean booleanExtra = intent.getBooleanExtra("isRestarting", true);
        this.X = intent.getBooleanExtra("isSettingHack", false);
        this.T = intent.getStringExtra("cheatArgs");
        this.S = (f) intent.getParcelableExtra("cheatSettings");
        if (bundle != null) {
            this.Y = bundle.getBoolean("BUNDLE_KEY_GAME_STATE");
            this.O = bundle.getBoolean("BUNDLE_KEY_CTX_MENU_STATE");
            this.M = bundle.getBoolean("BUNDLE_KEY_DIALOG_STATE");
        }
        this.q = d.c.a.o0.c.s();
        AppData appData2 = new AppData(this);
        this.s = appData2;
        this.u = new UserPrefs(this, appData2);
        this.v = new Handler();
        if (this.q.r()) {
            this.t = new N64Data(this, this.V, this.s, this.u);
            EmuFunctionJni.setActionVerify(EmuFunctionJni.CB3C9A223CA17A63F0D3E00612FDA159A7());
        }
        if (!booleanExtra && this.q.b().u) {
            File file = new File(this.u.B0.substring(0, this.u.B0.lastIndexOf(".sta")) + ".sys");
            if (file.exists()) {
                this.W = new d.c.a.s0.b(file.getAbsolutePath()).a("subsystem", "ident");
            }
        }
        if (this.K) {
            EmuFunctionJni.sendBuildInfo(this, 0);
            int[] iArrP = this.u.p();
            EmuFunctionJni.CBA8B89CB8986041479305EF85EF92E439(iArrP[0], iArrP[1], iArrP[2], iArrP[3], iArrP[4]);
        }
        File file2 = new File(this.u.J0, ".nomedia");
        if (!file2.exists()) {
            c.h.e.b.a.a(file2.getAbsolutePath());
        }
        File file3 = new File(this.u.K0, ".nomedia");
        if (!file3.exists()) {
            c.h.e.b.a.a(file3.getAbsolutePath());
        }
        this.P = this.u.I0;
        EmuFunction.setOnMessageCallbackListener(this);
        EmuFunction.setOnRenderSizeChangedListener(this);
        this.A = new ArrayList<>();
        if (this.r.h) {
            Controller controller = Controller.getInstance(this);
            this.G = controller;
            o.a(controller, (Context) this);
        }
        d.c.a.l0.b.a(this);
        if (!this.Y) {
            EmuFunction.cbInitInterface();
            EmuFunction.setStartupMode(this.T, booleanExtra);
            if (d.c.a.o0.c.s().r()) {
                h.a(this, false, this.t, this.u);
            }
        }
        setVolumeControlStream(3);
        setTitle(this.u.b(this.q.h()));
        Window window = getWindow();
        window.setFlags(1024, 1024);
        window.setFlags(256, 256);
        window.setFlags(128, 128);
        setRequestedOrientation(this.u.Q);
        setContentView(R.layout.game_activity);
        View viewFindViewById = findViewById(R.id.rootGameLayout);
        this.w = viewFindViewById;
        if (this.u.X) {
            viewFindViewById.setFitsSystemWindows(true);
        }
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.gameSurface);
        this.x = surfaceView;
        surfaceView.getHolder().addCallback(this);
        GameOverlay gameOverlay2 = (GameOverlay) findViewById(R.id.gameOverlay);
        this.y = gameOverlay2;
        EmuFunction.globalsRefresh(this, this.x, gameOverlay2, this.s, this.u, !this.Y);
        registerForContextMenu(this.y);
        SurfaceHolder holder = this.x.getHolder();
        UserPrefs userPrefs2 = this.u;
        holder.setFixedSize(userPrefs2.r0, userPrefs2.s0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        UserPrefs userPrefs3 = this.u;
        layoutParams.width = userPrefs3.t0;
        layoutParams.height = userPrefs3.u0;
        layoutParams.gravity = userPrefs3.R | 1;
        this.x.setLayoutParams(layoutParams);
        if (this.u.k0) {
            k();
            c.b.k.a aVarI = i();
            if (aVarI != null) {
                aVarI.e();
                ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#303030"));
                colorDrawable.setAlpha(this.u.V);
                aVarI.a(colorDrawable);
            }
        }
        UserPrefs userPrefs4 = this.u;
        if (userPrefs4.f1849c) {
            if (this.q.r() && (n64Data = this.t) != null) {
                UserPrefs userPrefs5 = this.u;
                boolean z2 = n64Data.o;
                if (userPrefs5 == null) {
                    throw null;
                }
                if (z2 && userPrefs5.T0.equals("auto")) {
                    userPrefs5.U0 = "both";
                    String strA = "";
                    if (userPrefs5.f1849c) {
                        String string = userPrefs5.x0.getString("touchscreenHeight", "");
                        if (TextUtils.isEmpty(string)) {
                            if (q1.a((Activity) this) || (i2 = userPrefs5.Q) == 1 || i2 == 9) {
                                sbA = d.a.a.a.a.a("both");
                                str2 = "_half";
                            } else {
                                sbA = d.a.a.a.a.a("both");
                                str2 = "_full";
                            }
                            sbA.append(str2);
                            strB = sbA.toString();
                        } else {
                            strB = d.a.a.a.a.b("both", string);
                        }
                        strA = d.a.a.a.a.a(new StringBuilder(), userPrefs5.x1.u, strB);
                    }
                    userPrefs5.q = d.a.a.a.a.b(strA, ".ini");
                    if (userPrefs5.w1.i) {
                        int i3 = userPrefs5.Q;
                        if (i3 == 1 || i3 == 9) {
                            sb = new StringBuilder();
                            sb.append(userPrefs5.M0);
                            sb.append("/custom_touch_");
                            sb.append(userPrefs5.U0);
                            str = "_portrait.ini";
                        } else {
                            sb = new StringBuilder();
                            sb.append(userPrefs5.M0);
                            sb.append("/custom_touch_");
                            sb.append(userPrefs5.U0);
                            str = "_landscape.ini";
                        }
                    } else {
                        int i4 = userPrefs5.Q;
                        if (i4 == 1 || i4 == 9) {
                            sb = new StringBuilder();
                            sb.append(userPrefs5.L0);
                            str = "/custom_touch_portrait.ini";
                        } else {
                            sb = new StringBuilder();
                            sb.append(userPrefs5.L0);
                            str = "/custom_touch_landscape.ini";
                        }
                    }
                    sb.append(str);
                    userPrefs5.r = sb.toString();
                }
            }
            boolean z3 = this.u.g > 0;
            Resources resources = getResources();
            UserPrefs userPrefs6 = this.u;
            this.B = new d.c.a.l0.n.j(resources, userPrefs6.o, userPrefs6.j, userPrefs6.n, z3);
            String strI = this.u.i();
            UserPrefs userPrefs7 = this.u;
            if (userPrefs7.S0) {
                String str3 = userPrefs7.r;
                File file4 = new File(str3);
                if (!file4.exists() || !file4.isFile()) {
                    str3 = strI;
                }
                d.c.a.l0.n.j jVar3 = this.B;
                String str4 = this.s.w;
                UserPrefs userPrefs8 = this.u;
                if (!jVar3.a(str3, str4, userPrefs8.U0, userPrefs8.A())) {
                    d.c.a.l0.n.j jVar4 = this.B;
                    String str5 = this.s.w;
                    UserPrefs userPrefs9 = this.u;
                    jVar4.a(strI, str5, userPrefs9.U0, userPrefs9.A());
                }
            } else {
                this.B.a(strI, this.s.w, userPrefs7.U0, userPrefs7.A());
            }
            UserPrefs userPrefs10 = this.u;
            if (userPrefs10.a1 && userPrefs10.b1 && !this.q.q()) {
                this.u.b();
                d.c.a.l0.n.b bVar2 = new d.c.a.l0.n.b(this, null, null, this.u.f(this.q.k), this.u.U0.equals("analog"), this.u.v(), true);
                this.C = bVar2;
                bVar2.a(this.u.h1);
                bVar2.b(this.u.i1);
                bVar2.a(this.u.j1);
                UserPrefs userPrefs11 = this.u;
                bVar2.a(userPrefs11.k1, userPrefs11.l1);
            }
            UserPrefs userPrefs12 = this.u;
            if ((userPrefs12.n1 || userPrefs12.o1) && !this.q.q()) {
                UserPrefs userPrefs13 = this.u;
                userPrefs13.c(userPrefs13.o1);
                d.c.a.l0.j jVar5 = new d.c.a.l0.j(this, (SensorManager) getSystemService("sensor"), null, this.u.t1, this.u.U0.equals("analog"), this.u.v(), false);
                this.D = jVar5;
                jVar5.u = this.u.q1;
                jVar5.e();
                jVar5.t = this.u.p1;
                jVar5.e();
                jVar5.b(this.u.r1);
                jVar5.a(this.u.s1);
                UserPrefs userPrefs14 = this.u;
                jVar5.a(userPrefs14.u1, userPrefs14.v1);
                this.A.add(this.D);
            }
            UserPrefs userPrefs15 = this.u;
            if (userPrefs15 == null) {
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            String strM = userPrefs15.m();
            if (!TextUtils.isEmpty(strM)) {
                int[] iArrE = userPrefs15.e();
                boolean[] zArrA = m1.a(strM, "~", iArrE.length);
                for (int i5 = 0; i5 < zArrA.length; i5++) {
                    if (zArrA[i5]) {
                        arrayList2.add(Integer.valueOf(iArrE[i5]));
                    }
                }
            }
            gameOverlay = this.y;
            appData = this.s;
            userPrefs = this.u;
            jVar = this.B;
            z = !userPrefs.k;
            f = userPrefs.m;
            i = userPrefs.g;
            bVar = this.C;
            jVar2 = this.D;
            arrayList = arrayList2;
        } else {
            GameOverlay gameOverlay3 = this.y;
            appData = this.s;
            userPrefs = userPrefs4;
            gameOverlay = gameOverlay3;
            jVar = null;
            bVar = null;
            jVar2 = null;
            arrayList = null;
            z = false;
            f = 1.0f;
            i = 0;
        }
        gameOverlay.a(this, appData, userPrefs, jVar, z, f, i, bVar, jVar2, arrayList);
        GameOverlay gameOverlay4 = this.y;
        if (this.s.i) {
            Vibrator vibrator2 = (Vibrator) getSystemService("vibrator");
            EmuFunctionJni.registerVibrator(1, vibrator2);
            vibrator = vibrator2;
        } else {
            vibrator = null;
        }
        if (this.u.f1849c) {
            d.c.a.l0.n.j jVar6 = this.B;
            d.c.a.l0.n.b bVar3 = this.C;
            GameOverlay gameOverlay5 = this.y;
            boolean zV = this.u.v();
            UserPrefs userPrefs16 = this.u;
            l lVar = new l(jVar6, bVar3, gameOverlay4, gameOverlay5, zV, vibrator, userPrefs16.h, userPrefs16.f1850d, userPrefs16.i, false, userPrefs16.V0);
            this.H = lVar;
            this.A.add(lVar);
        }
        this.E = new d.c.a.l0.m.c(gameOverlay4, d.c.a.l0.m.c.a.DEFAULT, this.u.O);
        d.c.a.l0.m.d dVar = new d.c.a.l0.m.d(gameOverlay4, this.G);
        d.c.a.l0.m.b bVar4 = new d.c.a.l0.m.b(gameOverlay4);
        this.F = bVar4;
        l lVar2 = this.H;
        if (lVar2 != null) {
            lVar2.l = bVar4;
        }
        UserPrefs userPrefs17 = this.u;
        if (userPrefs17.s || userPrefs17.W0) {
            ArrayList<d.c.a.l0.a> arrayList3 = this.A;
            UserPrefs userPrefs18 = this.u;
            arrayList3.add(new d.c.a.l0.i(1, userPrefs18.I, userPrefs18.w, userPrefs18.A, userPrefs18.E, this.E, this.F, dVar));
        }
        UserPrefs userPrefs19 = this.u;
        if (userPrefs19.t || userPrefs19.X0) {
            ArrayList<d.c.a.l0.a> arrayList4 = this.A;
            UserPrefs userPrefs20 = this.u;
            arrayList4.add(new d.c.a.l0.i(2, userPrefs20.I, userPrefs20.x, userPrefs20.B, userPrefs20.F, this.E, this.F, dVar));
        }
        UserPrefs userPrefs21 = this.u;
        if (userPrefs21.u || userPrefs21.Y0) {
            ArrayList<d.c.a.l0.a> arrayList5 = this.A;
            UserPrefs userPrefs22 = this.u;
            arrayList5.add(new d.c.a.l0.i(3, userPrefs22.I, userPrefs22.y, userPrefs22.C, userPrefs22.G, this.E, this.F, dVar));
        }
        UserPrefs userPrefs23 = this.u;
        if (userPrefs23.v || userPrefs23.Z0) {
            ArrayList<d.c.a.l0.a> arrayList6 = this.A;
            UserPrefs userPrefs24 = this.u;
            arrayList6.add(new d.c.a.l0.i(4, userPrefs24.I, userPrefs24.z, userPrefs24.D, userPrefs24.H, this.E, this.F, dVar));
        }
        if (bundle != null) {
            boolean z4 = bundle.getBoolean("BUNDLE_KEY_AXIS_TOUCH_STATE", false);
            boolean z5 = bundle.getBoolean("BUNDLE_KEY_AXIS_MOUSE_STATE", false);
            d.c.a.l0.m.b bVar5 = this.F;
            if (bVar5 == null) {
                throw null;
            }
            bVar5.h = z4;
            if (bVar5 == null) {
                throw null;
            }
            bVar5.i = z5;
        }
        this.y.setAxisProvider(this.F);
        this.y.setOnKeyListener(this);
        if (this.q.r()) {
            EmuFunction.addOnFpsChangedListener(this, this.u.Y);
        }
        d.c.a.w0.a aVar = new d.c.a.w0.a(this, this.y, this.s, this.u);
        this.z = aVar;
        if (bundle != null) {
            aVar.m = bundle.getBoolean("BUNDLE_KEY_MENU_OPEN");
            aVar.l = bundle.getLong("BUNDLE_KEY_MENU_STATE");
            aVar.h = bundle.getInt("BUNDLE_KEY_N64_VOLUME");
        } else if (this.X) {
            this.z.l = intent.getLongExtra("menuState", 0L);
        }
        this.v.postDelayed(this.b0, 500L);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x0134  */
    /* JADX WARN: Code duplicated, block: B:40:0x014e A[LOOP:1: B:35:0x012c->B:40:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0157  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0168  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x014a A[SYNTHETIC] */
    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        MenuItem item;
        int i;
        int iKeyAt;
        int i2;
        Drawable icon;
        g.a();
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        this.L = true;
        getMenuInflater().inflate(R.menu.game_activity, contextMenu);
        if (!this.q.o()) {
            contextMenu.removeItem(R.id.menuItem_slotLoad);
            contextMenu.removeItem(R.id.menuItem_slotSave);
            contextMenu.removeItem(R.id.menuItem_fileLoad);
            contextMenu.removeItem(R.id.menuItem_fileSave);
        }
        if (this.u.f1849c) {
            MenuItem menuItemFindItem = contextMenu.findItem(R.id.menuItem_overlay);
            if (this.U) {
                menuItemFindItem.setTitle(R.string.menuItem_showOverlay);
                menuItemFindItem.setIcon(R.drawable.ic_show_overlay);
            }
        } else {
            contextMenu.removeItem(R.id.menuItem_overlay);
        }
        MenuItem menuItemFindItem2 = contextMenu.findItem(R.id.menuItem_audioReverb);
        this.I = menuItemFindItem2;
        this.J = menuItemFindItem2.getSubMenu();
        if (!this.q.r()) {
            contextMenu.removeItem(R.id.menuItem_paks);
            UserPrefs userPrefs = this.u;
            if (userPrefs.e0 && !userPrefs.m0) {
                int iA = userPrefs.a(this.q.k);
                Menu menu = this.J;
                if (menu != null && (item = menu.getItem(iA + 1)) != null) {
                    item.setChecked(true);
                }
            }
            d.c.a.o0.d.a(this, this.s, this.u, contextMenu);
            contextMenu.removeItem(R.id.menuItem_settings);
            contextMenu.removeItem(R.id.menuItem_ctrl_settings);
            contextMenu.removeItem(R.id.menuItem_core_settings);
            if (this.q.o()) {
                contextMenu.add(0, R.id.menuItem_ctrl_settings, 0, getString(R.string.screenInput_title)).setIcon(R.drawable.ic_controller);
                contextMenu.add(0, R.id.menuItem_core_settings, 0, getString(R.string.menuItem_core_settings)).setIcon(R.drawable.ic_core_settings);
                contextMenu.add(0, R.id.menuItem_settings, 0, getString(R.string.menuItem_global_settings)).setIcon(R.drawable.ic_settings);
            }
            if ((this.S != null || !this.q.n()) && d.c.a.o0.d.i != null) {
                for (i = 0; i < d.c.a.o0.d.i.size(); i++) {
                    iKeyAt = d.c.a.o0.d.i.keyAt(i);
                    if (d.c.a.o0.d.i.get(iKeyAt).equals("menuCheats")) {
                        contextMenu.removeItem(iKeyAt);
                        break;
                    }
                }
            }
            this.N = false;
            if (AppData.J) {
                for (i2 = 0; i2 < contextMenu.size(); i2++) {
                    MenuItem item2 = contextMenu.getItem(i2);
                    icon = item2.getIcon();
                    if (icon == null) {
                        icon = new ColorDrawable(0);
                    }
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.menu_item_icon_size);
                    icon.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                    ImageSpan imageSpan = new ImageSpan(icon);
                    StringBuilder sbA = d.a.a.a.a.a("       ");
                    sbA.append((Object) item2.getTitle());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sbA.toString());
                    spannableStringBuilder.setSpan(imageSpan, 1, 2, 0);
                    item2.setTitle(spannableStringBuilder);
                    item2.setIcon((Drawable) null);
                }
            }
            g.b();
        }
        UserPrefs userPrefs2 = this.u;
        a(contextMenu, 4, userPrefs2.N, userPrefs2.j(4));
        UserPrefs userPrefs3 = this.u;
        a(contextMenu, 3, userPrefs3.M, userPrefs3.j(3));
        UserPrefs userPrefs4 = this.u;
        a(contextMenu, 2, userPrefs4.L, userPrefs4.j(2));
        UserPrefs userPrefs5 = this.u;
        a(contextMenu, 1, userPrefs5.K, userPrefs5.j(1));
        contextMenu.removeItem(R.id.menuItem_audioReverb);
        d.c.a.o0.d.a(this, this.s, this.u, contextMenu);
        contextMenu.removeItem(R.id.menuItem_settings);
        contextMenu.removeItem(R.id.menuItem_ctrl_settings);
        contextMenu.removeItem(R.id.menuItem_core_settings);
        if (this.q.o()) {
            contextMenu.add(0, R.id.menuItem_ctrl_settings, 0, getString(R.string.screenInput_title)).setIcon(R.drawable.ic_controller);
            contextMenu.add(0, R.id.menuItem_core_settings, 0, getString(R.string.menuItem_core_settings)).setIcon(R.drawable.ic_core_settings);
            contextMenu.add(0, R.id.menuItem_settings, 0, getString(R.string.menuItem_global_settings)).setIcon(R.drawable.ic_settings);
        }
        if (this.S != null) {
            while (i < d.c.a.o0.d.i.size()) {
                iKeyAt = d.c.a.o0.d.i.keyAt(i);
                if (d.c.a.o0.d.i.get(iKeyAt).equals("menuCheats")) {
                    contextMenu.removeItem(iKeyAt);
                    break;
                }
            }
        } else {
            while (i < d.c.a.o0.d.i.size()) {
                iKeyAt = d.c.a.o0.d.i.keyAt(i);
                if (d.c.a.o0.d.i.get(iKeyAt).equals("menuCheats")) {
                    contextMenu.removeItem(iKeyAt);
                    break;
                }
            }
        }
        this.N = false;
        if (AppData.J) {
            while (i2 < contextMenu.size()) {
                MenuItem item3 = contextMenu.getItem(i2);
                icon = item3.getIcon();
                if (icon == null) {
                    icon = new ColorDrawable(0);
                }
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.menu_item_icon_size);
                icon.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize2);
                ImageSpan imageSpan2 = new ImageSpan(icon);
                StringBuilder sbA2 = d.a.a.a.a.a("       ");
                sbA2.append((Object) item3.getTitle());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sbA2.toString());
                spannableStringBuilder2.setSpan(imageSpan2, 1, 2, 0);
                item3.setTitle(spannableStringBuilder2);
                item3.setIcon((Drawable) null);
            }
        }
        g.b();
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        SurfaceHolder holder;
        g.a();
        super.onDestroy();
        EmuFunction.setOnEmuPauseCallbackListener(null);
        EmuFunction.setOnStateCallbackListener(null);
        EmuFunction.setOnMessageCallbackListener(null);
        EmuFunction.setOnExtractorCallbackListener(null);
        EmuFunction.setOnRenderSizeChangedListener(null);
        EmuFunction.clearOnFpsChangedListener();
        this.v.removeCallbacksAndMessages(null);
        Controller controller = this.G;
        if (controller != null) {
            controller.exit();
        }
        d.c.a.l0.n.j jVar = this.B;
        if (jVar != null) {
            jVar.a();
        }
        SurfaceView surfaceView = this.x;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(this);
        }
        GameOverlay gameOverlay = this.y;
        if (gameOverlay != null) {
            d.c.a.w0.a aVar = gameOverlay.j;
            if (aVar != null) {
                aVar.g();
            }
            GameOverlay.c cVar = gameOverlay.E;
            if (cVar != null) {
                cVar.a();
            }
            gameOverlay.F.removeCallbacksAndMessages(null);
        }
        if (isChangingConfigurations()) {
            return;
        }
        if (this.K) {
            Process.myPid();
            Process.killProcess(Process.myPid());
        }
        if (this.K) {
            SharedPreferences sharedPreferences = this.s.B;
            if (sharedPreferences != null) {
                sharedPreferences.edit().commit();
            }
            this.u.F();
        }
        if (this.u.P != -1) {
            setRequestedOrientation(-1);
        }
        EmuFunction.clearGameState();
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        boolean zA = false;
        boolean z = keyEvent.getAction() == 1;
        d.c.a.l0.m.c cVar = this.E;
        if (cVar != null) {
            zA = cVar.a(i, keyEvent);
            g.b();
        }
        if (zA || !(i == 4 || i == 82 || i == 110)) {
            return zA;
        }
        if (z) {
            d.c.a.w0.a aVar = this.z;
            if (aVar == null || !aVar.n) {
                g.b();
                EmuFunction.pauseEmulator();
                openContextMenu(this.y);
            } else {
                aVar.f();
            }
        }
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
        Controller controller = this.G;
        if (controller != null) {
            controller.onPause();
        }
        d.c.a.l0.j jVar = this.D;
        if (jVar != null) {
            jVar.k.unregisterListener(jVar);
        }
        if (EmuFunction.sCoreThread != null) {
            EmuFunction.pauseEmulator();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        Controller controller = this.G;
        if (controller != null) {
            controller.onResume();
        }
        d.c.a.l0.j jVar = this.D;
        if (jVar != null) {
            jVar.d();
        }
        if (EmuFunction.sCoreThread != null && !this.z.n && !this.M) {
            EmuFunction.resumeEmulator();
            EmuFunctionJni.emuKeepInPause(false);
        }
        k();
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("BUNDLE_KEY_GAME_STATE", this.Y);
        bundle.putBoolean("BUNDLE_KEY_CTX_MENU_STATE", this.L);
        bundle.putBoolean("BUNDLE_KEY_DIALOG_STATE", this.M);
        d.c.a.l0.m.b bVar = this.F;
        if (bVar != null) {
            bundle.putBoolean("BUNDLE_KEY_AXIS_TOUCH_STATE", bVar.h);
            bundle.putBoolean("BUNDLE_KEY_AXIS_MOUSE_STATE", this.F.i);
        }
        d.c.a.w0.a aVar = this.z;
        if (aVar != null) {
            bundle.putBoolean("BUNDLE_KEY_MENU_OPEN", aVar.n);
            long j = aVar.l;
            long j2 = 0;
            if (j == 0) {
                for (d.c.a.w0.a.b bVar2 : aVar.j) {
                    int i = bVar2.f2783e;
                    if (i != -1 && bVar2.f2781c) {
                        j2 |= (long) (1 << (i - 20));
                    }
                }
                bundle.putLong("BUNDLE_KEY_MENU_STATE", j2);
            } else {
                bundle.putLong("BUNDLE_KEY_MENU_STATE", j);
            }
            bundle.putInt("BUNDLE_KEY_N64_VOLUME", aVar.h);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        g.a();
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        g.a();
        if (z) {
            k();
            if (!this.N || EmuFunctionJni.isEmuKeepInPause() || this.z.n) {
                return;
            }
            EmuFunction.resumeEmulator();
            this.N = false;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        g.b();
        if (!this.Y) {
            EmuFunction.setEmulatorWindow(surfaceHolder.getSurface());
            this.Z = true;
            EmuFunction.startupEmulator(this.V, this.W, this.u, this.t, this.X);
            this.Y = true;
            if (EmuFunction.isCbEmuStartupFail()) {
                return;
            }
            if (!this.q.r()) {
                UserPrefs userPrefs = this.u;
                EmuFunctionJni.CB77BFA933E8446B49326149F9EA7A3DAB(userPrefs.p0, userPrefs.q0);
                UserPrefs userPrefs2 = this.u;
                EmuFunctionJni.CBD87D9F3128FB9A64D38067AED7730630(userPrefs2.v0, userPrefs2.w0, userPrefs2.t0, userPrefs2.u0);
                EmuFunction.setAudioReverb();
            }
        } else {
            if (this.Z) {
                return;
            }
            EmuFunction.setEmulatorWindow(surfaceHolder.getSurface());
            this.Z = true;
            if (!this.q.r()) {
                UserPrefs userPrefs3 = this.u;
                EmuFunctionJni.CB77BFA933E8446B49326149F9EA7A3DAB(userPrefs3.p0, userPrefs3.q0);
                UserPrefs userPrefs4 = this.u;
                EmuFunctionJni.CBD87D9F3128FB9A64D38067AED7730630(userPrefs4.v0, userPrefs4.w0, userPrefs4.t0, userPrefs4.u0);
            }
            if (!EmuFunction.isEmuPause() || this.M) {
                return;
            }
        }
        EmuFunction.resumeEmulator();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        g.a();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        g.a();
        if (!EmuFunction.isEmulatorShuttingDown()) {
            g.a("CBLOG_WARNING", "Enter other activity");
            if (!EmuFunction.isEmuPause()) {
                EmuFunction.pauseEmulator();
            }
            this.N = true;
            EmuFunction.unsetEmulatorWindow();
            this.Z = false;
            return;
        }
        EmuFunction.setOnStateCallbackListener(null);
        EmuFunction.cbShutdownInterface(true);
        this.Y = false;
        EmuFunction.destroyEmulatorSurface();
        this.Z = false;
        if (this.K) {
            return;
        }
        EmuFunction.detachN64FrontendLib();
        EmuFunction.unloadN64Libraries();
    }
}
