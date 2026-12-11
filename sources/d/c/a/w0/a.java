package d.c.a.w0;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.os.Handler;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import com.portableandroid.classicboy.view.GameOverlay;
import d.c.a.l0.n.h;
import d.c.a.l0.n.i;
import d.c.a.l0.n.j;
import d.c.a.o0.c;
import d.c.a.v0.a0;
import d.c.a.v0.g;
import d.c.a.v0.l1;
import d.c.a.v0.q1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a implements GameOverlay.e, EmuFunction.OnFpsChangedListener, GameOverlay.f {
    public b A;
    public b B;
    public b C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GameActivity f2775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UserPrefs f2776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GameOverlay f2777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2778e;
    public GameOverlay.c f;
    public float g;
    public int h;
    public final Handler i;
    public boolean n;
    public boolean p;
    public float q;
    public b r;
    public b s;
    public b t;
    public b u;
    public b v;
    public b w;
    public b x;
    public b y;
    public b z;
    public List<b> j = new ArrayList();
    public Rect k = new Rect();
    public Runnable D = new RunnableC0102a();
    public boolean o = true;
    public long l = 0;
    public boolean m = false;

    /* JADX INFO: renamed from: d.c.a.w0.a$a, reason: collision with other inner class name */
    public class RunnableC0102a implements Runnable {
        public RunnableC0102a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.l != 0) {
                for (int i = 0; i < 64; i++) {
                    a aVar = a.this;
                    if ((aVar.l & ((long) (1 << i))) != 0) {
                        aVar.a(i + 20);
                        a.this.f2777d.postInvalidate();
                    }
                }
                a.this.l = 0L;
            }
            a aVar2 = a.this;
            if (aVar2.n != aVar2.m) {
                aVar2.f();
            }
            GameActivity gameActivity = a.this.f2775b;
            if (gameActivity.O != gameActivity.L) {
                g.b();
                EmuFunction.pauseEmulator();
                gameActivity.openContextMenu(gameActivity.y);
            }
        }
    }

    public class b {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f2780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2782d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2783e;
        public int f = 0;
        public int g = 0;

        public b(String str, h hVar, boolean z) {
            Integer num;
            this.a = str;
            this.f2780b = hVar;
            this.f2781c = z;
            HashMap<String, Integer> map = i.B;
            this.f2783e = (map == null || (num = map.get(str)) == null) ? -1 : num.intValue();
            if (hVar != null) {
                hVar.a((int) (a.this.g * 255.0f));
            }
        }

        public void a() {
            l1 l1Var;
            int i;
            boolean z = !this.f2781c;
            this.f2781c = z;
            h hVar = this.f2780b;
            if (hVar != null) {
                if (!z || (i = this.g) == 0) {
                    int i2 = this.f;
                    if (i2 == 0) {
                        return;
                    }
                    hVar = this.f2780b;
                    l1Var = new l1(a.this.f2775b, i2);
                } else {
                    l1Var = new l1(a.this.f2775b, i);
                }
                hVar.a(l1Var);
            }
        }

        public void a(boolean z) {
            boolean z2 = !z;
            this.f2782d = z2;
            h hVar = this.f2780b;
            hVar.g = z2;
            if (z2) {
                BitmapDrawable bitmapDrawable = hVar.f2448b.f2721b;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
                    return;
                }
                return;
            }
            BitmapDrawable bitmapDrawable2 = hVar.f2448b.f2721b;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.setColorFilter(null);
            }
        }
    }

    public a(GameActivity gameActivity, GameOverlay gameOverlay, AppData appData, UserPrefs userPrefs) {
        this.f2775b = gameActivity;
        this.f2777d = gameOverlay;
        this.f2776c = userPrefs;
        gameOverlay.setOverlayRevealListener(this);
        this.f2778e = c.s();
        this.g = this.f2776c.l / 100.0f;
        this.i = new Handler();
        boolean z = this.f2778e.b().v;
        GameActivity gameActivity2 = this.f2775b;
        b bVar = new b("F1", new h("F1", new l1(gameActivity2, R.drawable.ic_f1_lock_rotation_on), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.r = bVar;
        bVar.f = R.drawable.ic_f1_lock_rotation_on;
        bVar.g = R.drawable.ic_f1_lock_rotation_off;
        this.j.add(bVar);
        if (this.f2776c.P != -1) {
            this.r.a(false);
        }
        b bVar2 = new b("F2", new h("F2", new l1(gameActivity2, R.drawable.ic_f2_dpad_analog_on), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.s = bVar2;
        bVar2.f = R.drawable.ic_f2_dpad_analog_on;
        bVar2.g = R.drawable.ic_f2_dpad_analog_off;
        this.j.add(bVar2);
        if (this.f2776c.U0.equals("both")) {
            this.s.a(false);
        }
        b bVar3 = new b("F3", new h("F3", new l1(gameActivity2, R.drawable.ic_f3_speaker_off), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.t = bVar3;
        bVar3.f = R.drawable.ic_f3_speaker_off;
        bVar3.g = R.drawable.ic_f3_speaker_on;
        this.j.add(bVar3);
        if (!this.f2776c.l0) {
            this.t.a(false);
        }
        if (z) {
            b bVar4 = new b("F6", new h("F6", new l1(gameActivity2, R.drawable.ic_f6_button_off), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            this.w = bVar4;
            bVar4.f = R.drawable.ic_f6_button_off;
            bVar4.g = R.drawable.ic_f6_button_on;
            this.j.add(bVar4);
            b bVar5 = new b("F7", new h("F7", new l1(gameActivity2, R.drawable.ic_f7_layout_switch), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            this.x = bVar5;
            this.j.add(bVar5);
            b bVar6 = new b("F8", new h("F8", new l1(gameActivity2, R.drawable.ic_f8_screens_switch), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            this.y = bVar6;
            this.j.add(bVar6);
        } else {
            if (this.f2776c.j()) {
                b bVar7 = new b("F4", new h("F4", new l1(gameActivity2, R.drawable.ic_f4_gesture_on), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
                this.u = bVar7;
                bVar7.f = R.drawable.ic_f4_gesture_on;
                bVar7.g = R.drawable.ic_f4_gesture_off;
            } else {
                this.u = new b("F4", new h("F4", new l1(gameActivity2, R.drawable.ic_f4_gesture_lock), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            }
            this.j.add(this.u);
            if (!(this.f2777d.g != null)) {
                this.u.a(false);
            }
            if (this.f2776c.j()) {
                b bVar8 = new b("F5", new h("F5", new l1(gameActivity2, R.drawable.ic_f5_sensor_on), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
                this.v = bVar8;
                bVar8.f = R.drawable.ic_f5_sensor_on;
                bVar8.g = R.drawable.ic_f5_sensor_off;
            } else {
                this.v = new b("F5", new h("F5", new l1(gameActivity2, R.drawable.ic_f5_sensor_lock), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            }
            this.j.add(this.v);
            if (!(this.f2777d.h != null)) {
                this.v.a(false);
            }
            b bVar9 = new b("F9", new h("F9", new l1(gameActivity2, R.drawable.ic_f9_fps_on), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
            this.z = bVar9;
            bVar9.f = R.drawable.ic_f9_fps_on;
            bVar9.g = R.drawable.ic_f9_fps_off;
            this.j.add(bVar9);
            if (this.f2776c.Z) {
                this.z.a(false);
            }
        }
        b bVar10 = new b("F10", new h("F10", new l1(gameActivity2, R.drawable.ic_f10_save), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.A = bVar10;
        this.j.add(bVar10);
        b bVar11 = new b("F11", this.f2776c.j() ? new h("F11", new l1(gameActivity2, R.drawable.ic_f11_load), new l1(gameActivity2, R.drawable.ic_fxx_focus)) : new h("F11", new l1(gameActivity2, R.drawable.ic_f11_load_lock), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.B = bVar11;
        this.j.add(bVar11);
        b bVar12 = new b("FXX", new h("FXX", new l1(gameActivity2, R.drawable.ic_fxx_menu_more), new l1(gameActivity2, R.drawable.ic_fxx_focus)), false);
        this.C = bVar12;
        this.j.add(bVar12);
        GameOverlay.c fpsWidget = this.f2777d.getFpsWidget();
        this.f = fpsWidget;
        UserPrefs userPrefs2 = this.f2776c;
        if (userPrefs2.Z && fpsWidget != null) {
            fpsWidget.i = true;
            EmuFunction.addOnFpsChangedListener(this, userPrefs2.Y);
        }
        this.f2777d.setScreenMenu(this);
        this.q = 1.0f;
    }

    public long a() {
        long j = 0;
        for (b bVar : this.j) {
            int i = bVar.f2783e;
            if (i != -1 && bVar.f2781c) {
                j |= (long) (1 << (i - 20));
            }
        }
        return j;
    }

    public void a(float f) {
        for (b bVar : this.j) {
            bVar.f2780b.a((int) (a.this.g * f * 255.0f));
        }
    }

    public void a(int i) {
        GameActivity gameActivity;
        int i2;
        GameActivity gameActivity2;
        int i3;
        GameActivity gameActivity3;
        int i4;
        int i5;
        GameActivity gameActivity4;
        int i6;
        GameActivity gameActivity5;
        int i7;
        GameActivity gameActivity6;
        int i8;
        GameActivity gameActivity7;
        int i9;
        switch (i) {
            case 21:
                boolean z = !this.r.f2782d;
                g.b();
                if (z) {
                    this.r.a();
                    if (this.r.f2781c) {
                        this.f2775b.setRequestedOrientation(this.f2776c.Q);
                        gameActivity = this.f2775b;
                        i2 = R.string.toast_screenMenu_lockRotation;
                    } else {
                        if (this.f2776c.P == -1) {
                            this.f2775b.setRequestedOrientation(-1);
                        }
                        gameActivity = this.f2775b;
                        i2 = R.string.toast_screenMenu_unlockRotation;
                    }
                    a0.a((Activity) gameActivity, true, gameActivity.getString(i2));
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 22:
                if (!(!this.s.f2782d)) {
                    g.b();
                } else {
                    if (!this.f2777d.t) {
                        g.b();
                        this.s.a();
                        j touchMap = this.f2777d.getTouchMap();
                        int iB = touchMap.b();
                        if (iB == 1) {
                            if (touchMap.a(new d.c.a.s0.b(this.f2776c.i())) == 2) {
                                this.f2777d.b();
                                this.f2777d.a();
                                gameActivity2 = this.f2775b;
                                i3 = R.string.toast_screenMenu_dpadAnalog;
                                a0.a((Activity) gameActivity2, true, gameActivity2.getString(i3));
                            }
                        } else if (iB == 2 && touchMap.a(new d.c.a.s0.b(this.f2776c.i())) == 1) {
                            this.f2777d.a();
                            this.f2777d.b();
                            gameActivity2 = this.f2775b;
                            i3 = R.string.toast_screenMenu_dpadDigital;
                            a0.a((Activity) gameActivity2, true, gameActivity2.getString(i3));
                        }
                        if (!this.n) {
                        }
                    } else if (!this.n) {
                    }
                    f();
                }
                break;
            case 23:
                boolean z2 = !this.t.f2782d;
                g.b();
                if (z2) {
                    this.t.a();
                    if (this.t.f2781c) {
                        if (this.f2778e.r()) {
                            this.h = EmuFunctionJni.emuGetVolume();
                            EmuFunctionJni.emuSetVolume(0);
                            AudioManager audioManager = (AudioManager) this.f2775b.getSystemService("audio");
                            if (audioManager != null) {
                                this.h = audioManager.getStreamVolume(3);
                                audioManager.setStreamVolume(3, 0, 0);
                            }
                        } else {
                            EmuFunctionJni.CB76936E9F4C3CE3D404BA84AF2AD5122C(true);
                        }
                        gameActivity3 = this.f2775b;
                        i4 = R.string.toast_screenMenu_disableSound;
                    } else {
                        if (!this.f2778e.r() || (i5 = this.h) == 0) {
                            EmuFunctionJni.CB76936E9F4C3CE3D404BA84AF2AD5122C(false);
                        } else {
                            EmuFunctionJni.emuSetVolume(i5);
                            AudioManager audioManager2 = (AudioManager) this.f2775b.getSystemService("audio");
                            if (audioManager2 != null) {
                                audioManager2.setStreamVolume(3, this.h, 0);
                                this.h = 0;
                            }
                        }
                        gameActivity3 = this.f2775b;
                        i4 = R.string.toast_screenMenu_enableSound;
                    }
                    a0.a((Activity) gameActivity3, true, gameActivity3.getString(i4));
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 24:
                boolean z3 = !this.u.f2782d;
                g.b();
                if (z3) {
                    if (!this.f2776c.j()) {
                        EmuFunctionJni.msgActivity = this.f2775b;
                        EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
                        EmuFunctionJni.msgActivity = null;
                    } else {
                        this.u.a();
                        this.f2777d.c(this.u.f2781c);
                        if (this.u.f2781c) {
                            gameActivity4 = this.f2775b;
                            i6 = R.string.toast_gestureControllerOn;
                        } else {
                            gameActivity4 = this.f2775b;
                            i6 = R.string.toast_gestureControllerOff;
                        }
                        a0.a(gameActivity4, gameActivity4.getString(i6));
                        if (this.n) {
                            f();
                        }
                    }
                    break;
                }
                break;
            case 25:
                boolean z4 = !this.v.f2782d;
                g.b();
                if (z4) {
                    if (!this.f2776c.j()) {
                        EmuFunctionJni.msgActivity = this.f2775b;
                        EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
                        EmuFunctionJni.msgActivity = null;
                    } else {
                        this.v.a();
                        this.f2777d.d(this.v.f2781c);
                        if (this.v.f2781c) {
                            gameActivity5 = this.f2775b;
                            i7 = R.string.toast_sensorControllerOn;
                        } else {
                            gameActivity5 = this.f2775b;
                            i7 = R.string.toast_sensorControllerOff;
                        }
                        a0.a(gameActivity5, gameActivity5.getString(i7));
                        if (this.n) {
                            f();
                        }
                    }
                    break;
                }
                break;
            case 26:
                boolean z5 = !this.w.f2782d;
                g.b();
                if (z5) {
                    this.w.a();
                    if (this.w.f2781c) {
                        this.f2777d.b(false);
                        this.f2775b.H.f2402c |= 1;
                        d.c.a.l0.a.b();
                        gameActivity6 = this.f2775b;
                        i8 = R.string.toast_screenMenu_disableOverlay;
                    } else {
                        this.f2777d.b(true);
                        gameActivity6 = this.f2775b;
                        gameActivity6.H.f2402c &= -2;
                        i8 = R.string.toast_screenMenu_enableOverlay;
                    }
                    a0.a((Activity) gameActivity6, true, gameActivity6.getString(i8));
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 27:
                boolean z6 = !this.x.f2782d;
                g.b();
                if (z6) {
                    this.x.a();
                    if (this.x.f2781c) {
                        EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, "menuItemToggleLayout", 1, null, null);
                    } else {
                        EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, "menuItemToggleLayout", 0, null, null);
                    }
                    GameActivity gameActivity8 = this.f2775b;
                    a0.a((Activity) gameActivity8, true, gameActivity8.getString(R.string.toast_screenMenu_switchScreenLayout));
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 28:
                boolean z7 = !this.y.f2782d;
                g.b();
                if (z7) {
                    this.y.a();
                    if (this.y.f2781c) {
                        EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, "menuItemSwapScreen", 1, null, null);
                    } else {
                        EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, "menuItemSwapScreen", 0, null, null);
                    }
                    GameActivity gameActivity9 = this.f2775b;
                    a0.a((Activity) gameActivity9, true, gameActivity9.getString(R.string.toast_screenMenu_swapScreenPosition));
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 29:
                boolean z8 = !this.z.f2782d;
                g.b();
                if (z8) {
                    this.z.a();
                    if (this.z.f2781c) {
                        GameOverlay.c cVar = this.f;
                        if (cVar != null) {
                            cVar.i = true;
                            EmuFunction.addOnFpsChangedListener(this, this.f2776c.Y);
                            gameActivity7 = this.f2775b;
                            i9 = R.string.toast_screenMenu_enableFPS;
                            a0.a((Activity) gameActivity7, true, gameActivity7.getString(i9));
                        }
                    } else {
                        GameOverlay.c cVar2 = this.f;
                        if (cVar2 != null) {
                            cVar2.i = false;
                            EmuFunction.addOnFpsChangedListener(this, 0);
                            gameActivity7 = this.f2775b;
                            i9 = R.string.toast_screenMenu_disableFPS;
                            a0.a((Activity) gameActivity7, true, gameActivity7.getString(i9));
                        }
                    }
                    if (this.n) {
                        f();
                    }
                    break;
                }
                break;
            case 30:
                if (!(!this.A.f2782d)) {
                    g.b();
                } else {
                    GameActivity gameActivity10 = this.f2775b;
                    if (gameActivity10 != null) {
                        gameActivity10.m();
                    }
                    e();
                }
                break;
            case 31:
                if (!(!this.B.f2782d)) {
                    g.b();
                } else if (!this.f2776c.j()) {
                    EmuFunctionJni.msgActivity = this.f2775b;
                    EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(3);
                    EmuFunctionJni.msgActivity = null;
                } else {
                    GameActivity gameActivity11 = this.f2775b;
                    if (gameActivity11 != null) {
                        gameActivity11.l();
                    }
                    e();
                }
                break;
            case 32:
                e();
                this.f2775b.openContextMenu(this.f2777d);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    public void a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int size = this.j.size();
        int iA = q1.a(this.f2775b, 10);
        int i7 = 5;
        if (i <= i2) {
            if (size < 9) {
                i7 = 2;
            } else if (size < 16) {
                i7 = 3;
            } else if (size < 25) {
                i7 = 4;
            }
        } else if (size <= 4) {
            i7 = 2;
        } else if (size <= 9) {
            i7 = 3;
        } else if (size <= 16) {
            i7 = 4;
        } else if (size > 25) {
            i7 = 6;
        }
        boolean z = true;
        int iRound = Math.round(size / i7) + (size % i7 != 0 ? 1 : 0);
        g.b();
        int iA2 = q1.a(this.f2775b, 70);
        int i8 = iA2 * i7;
        if (i8 >= i || (i3 = iA2 * iRound) >= i2) {
            while (true) {
                if (iA2 < iA) {
                    z = false;
                    break;
                } else if (iA2 * i7 < i && iA2 * iRound < i2) {
                    break;
                } else {
                    iA2--;
                }
            }
            if (!z) {
                this.o = false;
                this.n = false;
                g.a("CBLOG_ERROR", "Screen too small to fit in the overlay menu!");
            }
            this.i.postDelayed(this.D, 100L);
        }
        if (i2 > i) {
            float f = i;
            if ((i - i3) / f > 0.5f && (i6 = ((int) (f * 0.5f)) - i3) > 0) {
                i5 = i6 / iRound;
                iA2 += i5;
            }
        } else {
            float f2 = i2;
            if ((i2 - i8) / f2 > 0.5f && (i4 = ((int) (f2 * 0.5f)) - i8) > 0) {
                i5 = i4 / i7;
                iA2 += i5;
            }
        }
        int i9 = iA2 * i7;
        int i10 = iA2 * iRound;
        this.k.set((i - i9) / 2, (i2 - i10) / 2, (i9 / 2) + (i / 2), (i10 / 2) + (i2 / 2));
        Rect rect = this.k;
        Point point = new Point(rect.left, rect.top);
        for (int i11 = 0; i11 < i7; i11++) {
            for (int i12 = 0; i12 < iRound; i12++) {
                int i13 = (i11 * iRound) + i12;
                if (i13 >= this.j.size()) {
                    break;
                }
                b bVar = this.j.get(i13);
                int i14 = (i12 * iA2) + point.x;
                int i15 = (i11 * iA2) + point.y;
                Rect rect2 = new Rect(i14, i15, i14 + iA2, i15 + iA2);
                h hVar = bVar.f2780b;
                hVar.f2448b.a(rect2);
                hVar.f2449c.a(rect2);
                bVar.f2780b.a(Math.round(this.g * 255.0f));
            }
        }
        this.i.postDelayed(this.D, 100L);
    }

    public void a(int i, boolean z) {
        if (!this.o || i != 20 || z || this.p) {
            return;
        }
        f();
    }

    public void a(Canvas canvas) {
        if (this.o) {
            Iterator<b> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().f2780b.a(canvas);
            }
        }
    }

    public boolean a(int i, int i2, int i3) {
        boolean zContains = false;
        if (this.o && this.n) {
            if (this.k.contains(i2, i3)) {
                if (i == 1) {
                    for (b bVar : this.j) {
                        if (bVar.f2780b.a(i2, i3)) {
                            g.b();
                            a(bVar.f2783e);
                        }
                        bVar.f2780b.h = false;
                    }
                } else {
                    for (b bVar2 : this.j) {
                        if (bVar2.f2780b.a(i2, i3)) {
                            g.b();
                            bVar2.f2780b.h = true;
                        } else {
                            bVar2.f2780b.h = false;
                        }
                    }
                }
                GameOverlay gameOverlay = this.f2777d;
                Rect rect = this.k;
                gameOverlay.postInvalidate(rect.left, rect.top, rect.right, rect.bottom);
                return true;
            }
            i.f f0MenuElement = this.f2777d.getF0MenuElement();
            if (f0MenuElement != null) {
                l1 l1Var = f0MenuElement.f2474d;
                if (l1Var != null && !f0MenuElement.j) {
                    zContains = l1Var.j.contains(i2, i3);
                }
                return !zContains;
            }
        }
        return false;
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnFpsChangedListener
    public void b(int i) {
        GameOverlay.c cVar = this.f;
        if (cVar != null) {
            if (cVar == null) {
                throw null;
            }
            int iIntValue = ((Integer) q1.a((int) Integer.valueOf(i), 0, 9999)).intValue();
            if (cVar.f == iIntValue) {
                return;
            }
            cVar.f = iIntValue;
            cVar.c();
            cVar.d();
            GameOverlay gameOverlay = GameOverlay.this;
            Rect rect = cVar.f1867b;
            gameOverlay.postInvalidate(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public boolean b() {
        return this.o;
    }

    public boolean c() {
        return this.p;
    }

    public boolean d() {
        return this.n;
    }

    public void e() {
        g.b();
        this.n = false;
        this.p = true;
        this.q = 1.0f;
        a(1.0f);
        this.f2777d.a();
    }

    public void f() {
        g.b();
        boolean z = !this.n;
        this.n = z;
        this.p = true;
        if (z) {
            if (!EmuFunction.isEmuPause()) {
                EmuFunction.pauseEmulator();
            }
            this.q = 0.0f;
            a(0.0f);
            this.f2777d.d();
            return;
        }
        this.q = 1.0f;
        a(1.0f);
        if (EmuFunction.isEmuPause()) {
            EmuFunction.resumeEmulator();
        }
        this.f2777d.a();
    }

    public void g() {
        AudioManager audioManager;
        this.i.removeCallbacksAndMessages(null);
        EmuFunction.clearOnFpsChangedListener();
        if (!this.f2778e.r() || this.h == 0 || (audioManager = (AudioManager) this.f2775b.getSystemService("audio")) == null) {
            return;
        }
        audioManager.setStreamVolume(3, this.h, 0);
        g.b();
    }
}
