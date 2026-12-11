package com.portableandroid.classicboy.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.GameActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.l0.l;
import d.c.a.l0.n.i;
import d.c.a.l0.n.j;
import d.c.a.v0.g;
import d.c.a.v0.q1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GameOverlay extends View implements l.a, EmuFunction.OnEmuPauseCallbackListener {
    public static int K = 64;
    public Rect A;
    public Drawable B;
    public boolean C;
    public float D;
    public c E;
    public final Handler F;
    public i.f G;
    public List<Integer> H;
    public final Runnable I;
    public final Runnable J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f1861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppData f1862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UserPrefs f1863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public GameActivity f1864e;
    public j f;
    public d.c.a.l0.n.b g;
    public d.c.a.l0.j h;
    public d.c.a.l0.m.b i;
    public d.c.a.w0.a j;
    public e k;
    public d l;
    public f m;
    public long n;
    public boolean o;
    public int p;
    public int q;
    public float r;
    public int s;
    public boolean t;
    public boolean u;
    public Point v;
    public Drawable w;
    public Drawable[] x;
    public Drawable[] y;
    public Rect z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameOverlay gameOverlay = GameOverlay.this;
            j jVar = gameOverlay.f;
            if (jVar != null) {
                float f = gameOverlay.D;
                if (f >= 1.0d) {
                    jVar.a(false, true);
                    d.c.a.w0.a aVar = GameOverlay.this.j;
                    if (aVar.p) {
                        aVar.p = false;
                        aVar.a(0.0f);
                    }
                    GameOverlay.this.postInvalidate();
                    return;
                }
                jVar.a(f, gameOverlay.j.n ? "MENU" : null);
                GameOverlay.this.f.a(false, false);
                d.c.a.w0.a aVar2 = GameOverlay.this.j;
                if (aVar2.p) {
                    float f2 = aVar2.q;
                    if (f2 > 0.0f) {
                        aVar2.a(f2);
                        aVar2.q -= 0.1f;
                    }
                }
                GameOverlay.this.postInvalidate();
                GameOverlay gameOverlay2 = GameOverlay.this;
                gameOverlay2.D += 0.1f;
                gameOverlay2.F.postDelayed(gameOverlay2.I, 20L);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameOverlay gameOverlay = GameOverlay.this;
            j jVar = gameOverlay.f;
            if (jVar != null) {
                float f = gameOverlay.D;
                if (f <= 0.0f) {
                    jVar.a(true, false);
                    d.c.a.w0.a aVar = GameOverlay.this.j;
                    if (aVar.p) {
                        aVar.p = false;
                        aVar.a(1.0f);
                    }
                    GameOverlay.this.postInvalidate();
                    return;
                }
                jVar.a(f, gameOverlay.j.n ? "MENU" : null);
                d.c.a.w0.a aVar2 = GameOverlay.this.j;
                if (aVar2.p) {
                    float f2 = aVar2.q;
                    if (f2 < 1.0f) {
                        aVar2.a(f2);
                        aVar2.q += 0.1f;
                    }
                }
                GameOverlay.this.postInvalidate();
                GameOverlay gameOverlay2 = GameOverlay.this;
                gameOverlay2.D -= 0.1f;
                gameOverlay2.F.postDelayed(gameOverlay2.J, 20L);
            }
        }
    }

    public class c {
        public Drawable a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Rect f1867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1870e;
        public int f;
        public final CopyOnWriteArrayList<Drawable> g = new CopyOnWriteArrayList<>();
        public final Drawable[] h = new Drawable[10];
        public boolean i;
        public boolean j;
        public int k;

        public c(Context context, int i, int i2, boolean z) {
            this.j = z;
            if (this.j) {
                Drawable drawableC = c.h.e.a.c(context, R.drawable.ic_fps_frame);
                this.a = drawableC;
                drawableC.setAlpha(i);
            }
            if (i2 == 1) {
                this.f1868c = 0;
            } else if (i2 == 2) {
                this.f1868c = 100;
            } else {
                this.f1868c = 50;
            }
            this.f1869d = 50;
            this.f1870e = 25;
            this.k = q1.a(context, 2);
            this.f1867b = new Rect();
            this.h[0] = c.h.e.a.c(context, R.drawable.ic_num_0);
            this.h[0].setAlpha(i);
            this.h[1] = c.h.e.a.c(context, R.drawable.ic_num_1);
            this.h[1].setAlpha(i);
            this.h[2] = c.h.e.a.c(context, R.drawable.ic_num_2);
            this.h[2].setAlpha(i);
            this.h[3] = c.h.e.a.c(context, R.drawable.ic_num_3);
            this.h[3].setAlpha(i);
            this.h[4] = c.h.e.a.c(context, R.drawable.ic_num_4);
            this.h[4].setAlpha(i);
            this.h[5] = c.h.e.a.c(context, R.drawable.ic_num_5);
            this.h[5].setAlpha(i);
            this.h[6] = c.h.e.a.c(context, R.drawable.ic_num_6);
            this.h[6].setAlpha(i);
            this.h[7] = c.h.e.a.c(context, R.drawable.ic_num_7);
            this.h[7].setAlpha(i);
            this.h[8] = c.h.e.a.c(context, R.drawable.ic_num_8);
            this.h[8].setAlpha(i);
            this.h[9] = c.h.e.a.c(context, R.drawable.ic_num_9);
            this.h[9].setAlpha(i);
        }

        public void a() {
            this.a = null;
            int i = 0;
            this.f1868c = 0;
            this.f1870e = 50;
            this.f1869d = 50;
            this.f = 0;
            this.g.clear();
            while (true) {
                Drawable[] drawableArr = this.h;
                if (i >= drawableArr.length) {
                    return;
                }
                drawableArr[i] = null;
                i++;
            }
        }

        public void a(int i, int i2, int i3) {
            Drawable drawable = this.a;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.a.getIntrinsicHeight();
                int i4 = GameOverlay.K;
                if (intrinsicHeight > i4) {
                    intrinsicHeight = i4;
                }
                int i5 = GameOverlay.K;
                int i6 = intrinsicWidth > i5 ? 0 : (i5 - intrinsicWidth) / 2;
                int i7 = this.f1868c;
                if (i7 == 0) {
                    Rect rect = this.f1867b;
                    rect.left = i6;
                    rect.right = i6 + intrinsicWidth;
                } else if (i7 == 100) {
                    Rect rect2 = this.f1867b;
                    rect2.left = (i - intrinsicWidth) - i6;
                    rect2.right = i - i6;
                } else {
                    Rect rect3 = this.f1867b;
                    int i8 = ((int) ((i7 / 100.0f) * i)) - (intrinsicWidth / 2);
                    rect3.left = i8;
                    rect3.right = i8 + intrinsicWidth;
                }
                this.f1867b.top = i3 == 0 ? (GameOverlay.K - intrinsicHeight) / 2 : (i2 - intrinsicHeight) - ((GameOverlay.K - intrinsicHeight) / 2);
                Rect rect4 = this.f1867b;
                rect4.bottom = rect4.top + intrinsicHeight;
                this.a.setBounds(rect4);
            }
            c();
            d();
        }

        public void a(Canvas canvas) {
            if (canvas == null) {
                return;
            }
            Drawable drawable = this.a;
            if (drawable != null && this.j) {
                drawable.draw(canvas);
            }
            Iterator<Drawable> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().draw(canvas);
            }
        }

        public boolean b() {
            return this.i;
        }

        public final void c() {
            int iB;
            String string = Integer.toString(this.f);
            this.g.clear();
            for (int i = 0; i < 3; i++) {
                if (i < string.length() && (iB = c.h.e.b.a.b(string.substring(i, i + 1), -1)) > -1 && iB < 10) {
                    this.g.add(this.h[iB]);
                }
            }
        }

        public final void d() {
            int intrinsicWidth = 0;
            if (this.a != null) {
                Rect rect = this.f1867b;
                int iWidth = rect.left + ((int) ((this.f1869d / 100.0f) * rect.width()));
                Rect rect2 = this.f1867b;
                int iHeight = rect2.top + ((int) ((this.f1870e / 100.0f) * rect2.height()));
                Iterator<Drawable> it = this.g.iterator();
                while (it.hasNext()) {
                    intrinsicWidth += it.next().getIntrinsicWidth();
                }
                int intrinsicWidth2 = iWidth - ((int) (intrinsicWidth / 2.0f));
                for (Drawable drawable : this.g) {
                    int intrinsicHeight = iHeight - (drawable.getIntrinsicHeight() / 2);
                    drawable.setBounds(intrinsicWidth2, intrinsicHeight, drawable.getIntrinsicWidth() + intrinsicWidth2, drawable.getIntrinsicHeight() + intrinsicHeight);
                    intrinsicWidth2 += drawable.getIntrinsicWidth();
                }
                return;
            }
            int intrinsicWidth3 = this.g.get(0).getIntrinsicWidth();
            int intrinsicHeight2 = this.g.get(0).getIntrinsicHeight();
            int i = GameOverlay.K;
            int i2 = this.k;
            float f = intrinsicHeight2;
            float f2 = (i - (i2 * 2)) / f;
            int i3 = (int) (intrinsicWidth3 * f2);
            int i4 = (int) (f * f2);
            Rect rect3 = this.f1867b;
            rect3.left = i2;
            rect3.top = i2;
            int i5 = i4 + i2;
            rect3.bottom = i5;
            Iterator<Drawable> it2 = this.g.iterator();
            int i6 = i2;
            while (it2.hasNext()) {
                int i7 = i6 + i3;
                it2.next().setBounds(i6, i2, i7, i5);
                i6 = i7;
            }
            this.f1867b.right = i6;
        }
    }

    public interface d {
        void a(boolean z);
    }

    public interface e {
    }

    public interface f {
    }

    public GameOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = true;
        this.p = 0;
        this.q = 0;
        this.r = 1.0f;
        this.t = false;
        this.u = false;
        this.I = new a();
        this.J = new b();
        this.f1861b = context;
        this.v = new Point(0, 0);
        requestFocus();
        this.F = new Handler();
    }

    private void setTouchMapButtonsEnabled(boolean z) {
        if (this.f1863d.d1) {
            this.f.a(this.g.b(), z);
            if (this.f1863d.c1) {
                if (this.g.c()) {
                    this.f.a(z);
                } else {
                    this.f.b(z);
                }
            }
        }
    }

    public void a() {
        if (this.C) {
            e eVar = this.k;
            if (eVar != null) {
            }
            this.n = System.currentTimeMillis();
            c();
        }
    }

    @Override // d.c.a.l0.l.a
    public void a(float f2, float f3) {
        j jVar;
        if (this.p <= 0 || !this.o) {
            return;
        }
        this.q++;
        if (f2 == 0.0f && f3 == 0.0f) {
            this.q = 0;
        }
        if (this.q % this.p == 0 && (jVar = this.f) != null && jVar.a(f2, f3)) {
            postInvalidate();
        }
        j jVar2 = this.f;
        if (jVar2 != null) {
            jVar2.b(f2, f3);
            postInvalidate();
        }
    }

    @Override // d.c.a.l0.l.a
    public void a(int i, int i2) {
        i.f fVar;
        if (this.f1863d.f1851e && this.f.g() && !this.j.d()) {
            if (this.o) {
                e eVar = this.k;
                if (eVar != null) {
                }
                c();
                return;
            }
            if (!this.j.b() || (fVar = this.G) == null) {
                return;
            }
            fVar.a(this.f.d());
            this.f.a(false, false);
            this.C = false;
            postInvalidate();
            g.b();
        }
    }

    @Override // d.c.a.l0.l.a
    public void a(int i, int i2, int i3) {
    }

    @Override // d.c.a.l0.l.a
    public void a(int i, boolean z) {
        d.c.a.w0.a aVar = this.j;
        if (aVar != null) {
            aVar.a(i, z);
        }
    }

    @SuppressLint({"NewApi"})
    public void a(GameActivity gameActivity, AppData appData, UserPrefs userPrefs, j jVar, boolean z, float f2, int i, d.c.a.l0.n.b bVar, d.c.a.l0.j jVar2, List<Integer> list) {
        List<Integer> list2;
        this.f1864e = gameActivity;
        this.f1862c = appData;
        this.f1863d = userPrefs;
        this.f = jVar;
        this.g = bVar;
        this.h = jVar2;
        this.H = list;
        this.o = z;
        this.p = i;
        this.r = f2;
        this.s = userPrefs.j;
        K = q1.a(gameActivity, 32);
        this.D = 1.0f;
        AppData appData2 = this.f1862c;
        if (appData2 != null && appData2.i) {
        }
        this.w = c.h.e.a.c(this.f1861b, R.drawable.ic_emu_pause);
        this.E = new c(this.f1861b, this.s, 1, false);
        d.c.a.l0.n.b bVar2 = this.g;
        if (bVar2 != null && !this.f1863d.e1) {
            int i2 = bVar2.c() ? R.drawable.analog_input_frame_lu : R.drawable.digital_input_frame_lu;
            int i3 = this.g.c() ? R.drawable.analog_input_frame_ld : R.drawable.digital_input_frame_ld;
            int i4 = this.g.c() ? R.drawable.analog_input_frame_ru : R.drawable.digital_input_frame_ru;
            int i5 = this.g.c() ? R.drawable.analog_input_frame_rd : R.drawable.digital_input_frame_rd;
            Drawable[] drawableArr = new Drawable[4];
            this.y = drawableArr;
            this.x = new Drawable[4];
            drawableArr[0] = c.h.e.a.c(this.f1861b, R.drawable.button_input_frame_lu);
            this.y[0].setAlpha(this.s);
            this.y[1] = c.h.e.a.c(this.f1861b, R.drawable.button_input_frame_ld);
            this.y[1].setAlpha(this.s);
            this.y[2] = c.h.e.a.c(this.f1861b, R.drawable.button_input_frame_ru);
            this.y[2].setAlpha(this.s);
            this.y[3] = c.h.e.a.c(this.f1861b, R.drawable.button_input_frame_rd);
            this.y[3].setAlpha(this.s);
            this.x[0] = c.h.e.a.c(this.f1861b, i2);
            this.x[0].setAlpha(this.s);
            this.x[1] = c.h.e.a.c(this.f1861b, i3);
            this.x[1].setAlpha(this.s);
            this.x[2] = c.h.e.a.c(this.f1861b, i4);
            this.x[2].setAlpha(this.s);
            this.x[3] = c.h.e.a.c(this.f1861b, i5);
            this.x[3].setAlpha(this.s);
        }
        if (this.h != null) {
            Drawable drawableC = c.h.e.a.c(this.f1861b, R.drawable.ic_mark_sensor);
            this.B = drawableC;
            drawableC.setAlpha(this.s);
            this.u = false;
        }
        j jVar3 = this.f;
        if (jVar3 != null) {
            this.G = jVar3.c();
        }
        if (this.f != null && (list2 = this.H) != null && !list2.isEmpty()) {
            this.f.b(this.H, true);
        }
        EmuFunction.setOnEmuPauseCallbackListener(this);
        this.n = System.currentTimeMillis();
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnEmuPauseCallbackListener
    public void a(boolean z) {
        Drawable drawable = this.w;
        if (drawable == null) {
            return;
        }
        drawable.setAlpha(z ? 128 : 0);
        postInvalidate();
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean z, int i) {
        j jVar = this.f;
        if (jVar == null || !jVar.a(z, i)) {
            return;
        }
        postInvalidate();
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean[] zArr) {
        if (this.p <= 0 || !this.o) {
            return;
        }
        this.f.a(zArr);
        postInvalidate();
    }

    public void b() {
        j jVar = this.f;
        if (jVar != null) {
            Point point = this.v;
            jVar.a(point.x, point.y, 0, 0, q1.a(this, this.f1863d.W), this.r);
        }
    }

    public final void b(int i, int i2) {
        if (this.g == null && this.h == null) {
            return;
        }
        if (this.g != null) {
            c(false);
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            rect.left = 0;
            int i3 = i / 2;
            rect.right = i3;
            rect2.left = i3;
            rect2.right = i;
            if (this.f1863d.g1.equals("half_bottom")) {
                int i4 = i2 / 2;
                rect2.top = i4;
                rect.top = i4;
            } else if (this.f1863d.g1.equals("half_top")) {
                rect2.top = 0;
                rect.top = 0;
                i2 /= 2;
            } else if (this.f1863d.g1.equals("half_middle")) {
                int i5 = i2 / 4;
                rect2.top = i5;
                rect.top = i5;
                i2 -= i5;
            } else {
                rect2.top = 0;
                rect.top = 0;
            }
            rect2.bottom = i2;
            rect.bottom = i2;
            if (this.f1863d.f1) {
                this.z = rect2;
                this.A = rect;
            } else {
                this.z = rect;
                this.A = rect2;
            }
            if (!this.f1863d.c1) {
                this.z = null;
            }
            if (this.z != null && !this.f1863d.e1) {
                int intrinsicWidth = this.x[0].getIntrinsicWidth();
                int intrinsicHeight = this.x[0].getIntrinsicHeight();
                Rect rect3 = new Rect();
                Rect rect4 = this.z;
                int i6 = rect4.left;
                rect3.left = i6;
                int i7 = rect4.top;
                rect3.top = i7;
                rect3.right = i6 + intrinsicWidth;
                rect3.bottom = i7 + intrinsicHeight;
                Rect rect5 = new Rect();
                Rect rect6 = this.z;
                int i8 = rect6.left;
                rect5.left = i8;
                int i9 = rect6.bottom;
                rect5.top = i9 - intrinsicHeight;
                rect5.right = i8 + intrinsicWidth;
                rect5.bottom = i9;
                Rect rect7 = new Rect();
                Rect rect8 = this.z;
                int i10 = rect8.right - intrinsicWidth;
                rect7.left = i10;
                int i11 = rect8.top;
                rect7.top = i11;
                rect7.right = i10 + intrinsicWidth;
                rect7.bottom = i11 + intrinsicHeight;
                Rect rect9 = new Rect();
                Rect rect10 = this.z;
                int i12 = rect10.right;
                rect9.left = i12 - intrinsicWidth;
                int i13 = rect10.bottom;
                rect9.top = i13 - intrinsicHeight;
                rect9.right = i12;
                rect9.bottom = i13;
                this.x[0].setBounds(rect3);
                this.x[1].setBounds(rect5);
                this.x[2].setBounds(rect7);
                this.x[3].setBounds(rect9);
            }
            if (this.A != null && !this.f1863d.e1) {
                int intrinsicWidth2 = this.y[0].getIntrinsicWidth();
                int intrinsicHeight2 = this.y[0].getIntrinsicHeight();
                Rect rect11 = new Rect();
                Rect rect12 = this.A;
                int i14 = rect12.left;
                rect11.left = i14;
                int i15 = rect12.top;
                rect11.top = i15;
                rect11.right = i14 + intrinsicWidth2;
                rect11.bottom = i15 + intrinsicHeight2;
                Rect rect13 = new Rect();
                Rect rect14 = this.A;
                int i16 = rect14.left;
                rect13.left = i16;
                int i17 = rect14.bottom;
                rect13.top = i17 - intrinsicHeight2;
                rect13.right = i16 + intrinsicWidth2;
                rect13.bottom = i17;
                Rect rect15 = new Rect();
                Rect rect16 = this.A;
                int i18 = rect16.right - intrinsicWidth2;
                rect15.left = i18;
                int i19 = rect16.top;
                rect15.top = i19;
                rect15.right = i18 + intrinsicWidth2;
                rect15.bottom = i19 + intrinsicHeight2;
                Rect rect17 = new Rect();
                Rect rect18 = this.A;
                int i20 = rect18.right;
                rect17.left = i20 - intrinsicWidth2;
                int i21 = rect18.bottom;
                rect17.top = i21 - intrinsicHeight2;
                rect17.right = i20;
                rect17.bottom = i21;
                this.y[0].setBounds(rect11);
                this.y[1].setBounds(rect13);
                this.y[2].setBounds(rect15);
                this.y[3].setBounds(rect17);
            }
            this.g.b(this.z);
            this.g.a(this.A);
        }
        if (this.h != null) {
            if (this.B != null) {
                Rect rect19 = new Rect();
                int intrinsicWidth3 = this.B.getIntrinsicWidth();
                int intrinsicHeight3 = this.B.getIntrinsicHeight();
                int iA = q1.a(this.f1864e, 2);
                int iA2 = q1.a(this.f1864e, 32);
                int iA3 = q1.a(this.f1864e, 24);
                if (intrinsicHeight3 < iA3) {
                    float f2 = intrinsicHeight3;
                    float f3 = iA3 / f2;
                    intrinsicWidth3 = (int) (intrinsicWidth3 * f3);
                    intrinsicHeight3 = (int) (f2 * f3);
                }
                if (iA2 > intrinsicHeight3) {
                    iA = (iA2 - intrinsicHeight3) / 2;
                }
                rect19.left = (i - iA) - intrinsicWidth3;
                if (iA2 > intrinsicHeight3) {
                    rect19.top = (iA2 - intrinsicHeight3) / 2;
                }
                int i22 = rect19.left;
                int i23 = intrinsicWidth3 + i22;
                rect19.right = i23;
                int i24 = rect19.top;
                int i25 = intrinsicHeight3 + i24;
                rect19.bottom = i25;
                this.B.setBounds(i22, i24, i23, i25);
            }
            d(false);
        }
    }

    public void b(boolean z) {
        this.o = z;
        if (z) {
            a();
        } else if (this.f1863d.f1851e) {
            this.f.a(true, false);
        }
        postInvalidate();
    }

    @Override // d.c.a.l0.l.a
    public boolean b(int i, int i2, int i3) {
        this.n = System.currentTimeMillis();
        d.c.a.w0.a aVar = this.j;
        if (aVar != null) {
            return aVar.a(i, i2, i3);
        }
        return false;
    }

    public void c() {
        if (this.f == null || !this.C) {
            return;
        }
        this.F.removeCallbacks(this.J);
        this.D = 0.0f;
        this.n = System.currentTimeMillis();
        this.F.post(this.I);
        this.C = false;
    }

    public final void c(int i, int i2) {
        if (this.w != null) {
            Rect rect = new Rect();
            int intrinsicWidth = this.w.getIntrinsicWidth();
            int intrinsicHeight = this.w.getIntrinsicHeight();
            int iA = q1.a(this.f1864e, 60);
            if (intrinsicWidth < iA) {
                float f2 = intrinsicWidth;
                float f3 = iA / f2;
                intrinsicWidth = (int) (f2 * f3);
                intrinsicHeight = (int) (intrinsicHeight * f3);
            }
            int i3 = (i - intrinsicWidth) / 2;
            rect.left = i3;
            int i4 = (i2 - intrinsicHeight) / 2;
            rect.top = i4;
            rect.right = i3 + intrinsicWidth;
            rect.bottom = i4 + intrinsicHeight;
            this.w.setBounds(rect);
        }
    }

    public void c(boolean z) {
        this.t = z;
        UserPrefs userPrefs = this.f1863d;
        d.a.a.a.a.a(userPrefs.x0, d.a.a.a.a.a(new StringBuilder(), userPrefs.R0, "_GestureCustomSwitchOn"), z);
        this.g.a(z);
        setTouchMapButtonsEnabled(!z);
        UserPrefs userPrefs2 = this.f1863d;
        if (!userPrefs2.e1) {
            if (userPrefs2.c1) {
                Drawable[] drawableArr = this.x;
                if (z) {
                    if (drawableArr[0] != null) {
                        drawableArr[0].setAlpha(this.s);
                    }
                    Drawable[] drawableArr2 = this.x;
                    if (drawableArr2[1] != null) {
                        drawableArr2[1].setAlpha(this.s);
                    }
                    Drawable[] drawableArr3 = this.x;
                    if (drawableArr3[2] != null) {
                        drawableArr3[2].setAlpha(this.s);
                    }
                    Drawable[] drawableArr4 = this.x;
                    if (drawableArr4[3] != null) {
                        drawableArr4[3].setAlpha(this.s);
                    }
                } else {
                    if (drawableArr[0] != null) {
                        drawableArr[0].setAlpha(0);
                    }
                    Drawable[] drawableArr5 = this.x;
                    if (drawableArr5[1] != null) {
                        drawableArr5[1].setAlpha(0);
                    }
                    Drawable[] drawableArr6 = this.x;
                    if (drawableArr6[2] != null) {
                        drawableArr6[2].setAlpha(0);
                    }
                    Drawable[] drawableArr7 = this.x;
                    if (drawableArr7[3] != null) {
                        drawableArr7[3].setAlpha(0);
                    }
                }
            }
            Drawable[] drawableArr8 = this.y;
            if (z) {
                if (drawableArr8[0] != null) {
                    drawableArr8[0].setAlpha(this.s);
                }
                Drawable[] drawableArr9 = this.y;
                if (drawableArr9[1] != null) {
                    drawableArr9[1].setAlpha(this.s);
                }
                Drawable[] drawableArr10 = this.y;
                if (drawableArr10[2] != null) {
                    drawableArr10[2].setAlpha(this.s);
                }
                Drawable[] drawableArr11 = this.y;
                if (drawableArr11[3] != null) {
                    drawableArr11[3].setAlpha(this.s);
                }
            } else {
                if (drawableArr8[0] != null) {
                    drawableArr8[0].setAlpha(0);
                }
                Drawable[] drawableArr12 = this.y;
                if (drawableArr12[1] != null) {
                    drawableArr12[1].setAlpha(0);
                }
                Drawable[] drawableArr13 = this.y;
                if (drawableArr13[2] != null) {
                    drawableArr13[2].setAlpha(0);
                }
                Drawable[] drawableArr14 = this.y;
                if (drawableArr14[3] != null) {
                    drawableArr14[3].setAlpha(0);
                }
            }
        }
        d dVar = this.l;
        if (dVar != null) {
            dVar.a(z);
        }
        a();
        postInvalidate();
    }

    public void d() {
        if (this.f == null || this.C) {
            return;
        }
        this.F.removeCallbacks(this.I);
        this.D = 1.0f;
        this.F.post(this.J);
        this.C = true;
    }

    public void d(boolean z) {
        this.u = z;
        UserPrefs userPrefs = this.f1863d;
        d.a.a.a.a.a(userPrefs.x0, d.a.a.a.a.a(new StringBuilder(), userPrefs.R0, "_SensorCustomSwitchOn"), z);
        this.h.a(z);
        f fVar = this.m;
        if (fVar != null && ((d.c.a.w0.a) fVar) == null) {
            throw null;
        }
        a();
        postInvalidate();
    }

    public d.c.a.l0.m.b getAxisProvider() {
        return this.i;
    }

    public Point getDimension() {
        return this.v;
    }

    public i.f getF0MenuElement() {
        return this.G;
    }

    public c getFpsWidget() {
        return this.E;
    }

    public j getTouchMap() {
        return this.f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        i.f fVar;
        if (EmuFunction.isEmulatorShuttingDown() || canvas == null) {
            return;
        }
        d.c.a.w0.a aVar = this.j;
        if (aVar != null && (aVar.d() || this.j.c())) {
            this.j.a(canvas);
            i.f fVar2 = this.G;
            if (fVar2 != null) {
                fVar2.a(canvas);
                return;
            }
            return;
        }
        if (this.g != null && this.o && this.s != 0) {
            UserPrefs userPrefs = this.f1863d;
            if (!userPrefs.e1 && this.t) {
                if (userPrefs.c1) {
                    Drawable[] drawableArr = this.x;
                    if (drawableArr[0] != null) {
                        drawableArr[0].draw(canvas);
                    }
                    Drawable[] drawableArr2 = this.x;
                    if (drawableArr2[1] != null) {
                        drawableArr2[1].draw(canvas);
                    }
                    Drawable[] drawableArr3 = this.x;
                    if (drawableArr3[2] != null) {
                        drawableArr3[2].draw(canvas);
                    }
                    Drawable[] drawableArr4 = this.x;
                    if (drawableArr4[3] != null) {
                        drawableArr4[3].draw(canvas);
                    }
                }
                Drawable[] drawableArr5 = this.y;
                if (drawableArr5[0] != null) {
                    drawableArr5[0].draw(canvas);
                }
                Drawable[] drawableArr6 = this.y;
                if (drawableArr6[1] != null) {
                    drawableArr6[1].draw(canvas);
                }
                Drawable[] drawableArr7 = this.y;
                if (drawableArr7[2] != null) {
                    drawableArr7[2].draw(canvas);
                }
                Drawable[] drawableArr8 = this.y;
                if (drawableArr8[3] != null) {
                    drawableArr8[3].draw(canvas);
                }
            }
        }
        Drawable drawable = this.B;
        if (drawable != null && this.u) {
            drawable.draw(canvas);
        }
        j jVar = this.f;
        if (jVar != null) {
            if (this.o) {
                jVar.c(canvas);
                this.f.a(canvas);
                if (this.p == 0 && this.f1863d.h != 0) {
                    this.f.b(canvas);
                }
            } else if (this.j.b() && !this.f.g() && (fVar = this.G) != null) {
                fVar.a(canvas);
            }
        }
        c cVar = this.E;
        if (cVar != null && cVar.b()) {
            this.E.a(canvas);
        }
        if (!EmuFunction.isEmuPause() || this.w == null) {
            return;
        }
        d.c.a.w0.a aVar2 = this.j;
        if (aVar2 == null || !aVar2.d()) {
            this.w.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        Point point = this.v;
        point.x = i;
        point.y = i2;
        if (this.g != null || this.h != null) {
            b(i, i2);
        }
        if (this.f != null) {
            DisplayMetrics displayMetricsA = q1.a(this, this.f1863d.W);
            if (this.f.e()) {
                RectF rectFA = this.f1863d.a(this.f1864e, i, i2);
                int i5 = this.f1863d.Q;
                this.f.a(this.f1864e, i, i2, rectFA, this.f1863d.m, i5 == 1 || i5 == 9, displayMetricsA, 1);
            }
            this.f.a(i, i2, 0, 0, displayMetricsA, this.r);
        }
        c cVar = this.E;
        if (cVar != null) {
            cVar.a(i, i2, 0);
        }
        d.c.a.w0.a aVar = this.j;
        if (aVar != null) {
            aVar.a(i, i2);
        }
        c(i, i2);
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setAxisProvider(d.c.a.l0.m.b bVar) {
        this.i = bVar;
    }

    public void setGestureSwitchListener(d dVar) {
        this.l = dVar;
    }

    public void setOverlayRevealListener(e eVar) {
        this.k = eVar;
    }

    public void setScreenMenu(d.c.a.w0.a aVar) {
        this.j = aVar;
    }

    public void setSensorSwitchListener(f fVar) {
        this.m = fVar;
    }
}
