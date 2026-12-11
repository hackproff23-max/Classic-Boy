package com.portableandroid.classicboy.controllers.mapping;

import android.annotation.TargetApi;
import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import c.b.k.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.n.h;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.d0;
import d.c.a.v0.e0;
import d.c.a.v0.g;
import d.c.a.v0.i1;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class TouchMapActivity extends j implements View.OnTouchListener {
    public String A;
    public int B;
    public int C;
    public int D;
    public Paint E;
    public Paint F;
    public View G;
    public d.c.a.l0.n.j H;
    public h[] I;
    public h J;
    public h K;
    public Point M;
    public boolean N;
    public float O;
    public Point P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Vibrator V;
    public boolean W;
    public int X;
    public d.c.a.s0.a q;
    public AppData r;
    public UserPrefs s;
    public Button t;
    public RectF u;
    public RectF v;
    public Paint w;
    public RectF x;
    public Paint y;
    public Paint z;
    public h L = null;
    public Controller T = null;
    public Handler U = new Handler();
    public final Object Y = new Object();
    public final Runnable Z = new b();
    public final Runnable a0 = new d();

    public class a implements b1 {
        public a() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i != -1) {
                TouchMapActivity touchMapActivity = TouchMapActivity.this;
                int i2 = touchMapActivity.s.Q;
                if (i2 == 1 || i2 == 9) {
                    TouchMapActivity.this.setRequestedOrientation(0);
                    return;
                } else {
                    touchMapActivity.setRequestedOrientation(1);
                    return;
                }
            }
            TouchMapActivity touchMapActivity2 = TouchMapActivity.this;
            d.c.a.l0.n.j jVar = touchMapActivity2.H;
            if (jVar == null || !jVar.a(touchMapActivity2.s.r, touchMapActivity2.C, touchMapActivity2.D)) {
                return;
            }
            TouchMapActivity.this.l();
            TouchMapActivity touchMapActivity3 = TouchMapActivity.this;
            a0.a(touchMapActivity3, R.string.toast_savingFile, touchMapActivity3.getString(R.string.touchscreenCustomFile));
            TouchMapActivity touchMapActivity4 = TouchMapActivity.this;
            touchMapActivity4.U.postDelayed(touchMapActivity4.Z, 800L);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchMapActivity touchMapActivity = TouchMapActivity.this;
            int i = touchMapActivity.s.Q;
            if (i == 1 || i == 9) {
                TouchMapActivity.this.setRequestedOrientation(0);
            } else {
                touchMapActivity.setRequestedOrientation(1);
            }
        }
    }

    public class c implements b1 {
        public c() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                TouchMapActivity touchMapActivity = TouchMapActivity.this;
                d.c.a.l0.n.j jVar = touchMapActivity.H;
                if (jVar == null || !jVar.a(touchMapActivity.s.r, touchMapActivity.C, touchMapActivity.D)) {
                    return;
                } else {
                    TouchMapActivity.this.setResult(-1, new Intent());
                }
            }
            TouchMapActivity.this.finish();
        }
    }

    public class d implements Runnable {

        public class a implements i1 {
            public a() {
            }

            @Override // d.c.a.v0.i1
            public void a(int i) {
                TouchMapActivity touchMapActivity = TouchMapActivity.this;
                h hVar = touchMapActivity.L;
                if (hVar != null) {
                    hVar.a(i / 100.0f, touchMapActivity.C, touchMapActivity.D);
                }
            }

            @Override // d.c.a.v0.i1
            public void a(Integer num, int i) {
                float fIntValue = num.intValue() / 100.0f;
                TouchMapActivity touchMapActivity = TouchMapActivity.this;
                h hVar = touchMapActivity.L;
                if (hVar == null) {
                    return;
                }
                if (i == -1) {
                    String str = "Set scale = " + num + ", real = " + fIntValue;
                    g.b();
                    TouchMapActivity touchMapActivity2 = TouchMapActivity.this;
                    if (touchMapActivity2.O != fIntValue) {
                        touchMapActivity2.L.a(fIntValue, touchMapActivity2.C, touchMapActivity2.D);
                        TouchMapActivity.this.N = true;
                    }
                } else {
                    float f = touchMapActivity.O;
                    if (f != fIntValue) {
                        hVar.a(f, touchMapActivity.C, touchMapActivity.D);
                        TouchMapActivity touchMapActivity3 = TouchMapActivity.this;
                        Point point = touchMapActivity3.P;
                        if (point != null) {
                            h hVar2 = touchMapActivity3.L;
                            int i2 = point.x;
                            int i3 = point.y;
                            hVar2.f2448b.a(i2, i3);
                            hVar2.f2449c.a(i2, i3);
                        }
                    }
                }
                synchronized (TouchMapActivity.this.Y) {
                    TouchMapActivity.this.L.i = false;
                    if (TouchMapActivity.this.O != fIntValue) {
                        TouchMapActivity.this.L.h = true;
                    } else {
                        TouchMapActivity.this.L.h = false;
                    }
                }
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = TouchMapActivity.this.L;
            if (hVar == null || hVar.i) {
                return;
            }
            g.b();
            TouchMapActivity touchMapActivity = TouchMapActivity.this;
            Vibrator vibrator = touchMapActivity.V;
            if (vibrator != null) {
                vibrator.cancel();
                boolean z = AppData.O;
                Vibrator vibrator2 = touchMapActivity.V;
                if (z) {
                    vibrator2.vibrate(VibrationEffect.createOneShot(50L, 100));
                } else {
                    vibrator2.vibrate(50L);
                }
            }
            TouchMapActivity touchMapActivity2 = TouchMapActivity.this;
            h hVar2 = touchMapActivity2.L;
            hVar2.i = true;
            touchMapActivity2.W = false;
            Point point = touchMapActivity2.M;
            int i = point.x;
            int i2 = point.y;
            Point point2 = hVar2.j;
            point2.x = i;
            point2.y = i2;
            CharSequence text = touchMapActivity2.getText(R.string.touchscreenScale_title);
            TouchMapActivity touchMapActivity3 = TouchMapActivity.this;
            h hVar3 = touchMapActivity3.L;
            touchMapActivity3.O = hVar3.f2451e;
            touchMapActivity3.P = hVar3.f2448b.a();
            ColorDrawable colorDrawable = new ColorDrawable(-12303292);
            colorDrawable.setAlpha(128);
            TouchMapActivity touchMapActivity4 = TouchMapActivity.this;
            int i3 = (int) (touchMapActivity4.O * 100.0f);
            a aVar = new a();
            View viewInflate = ((LayoutInflater) touchMapActivity4.getSystemService("layout_inflater")).inflate(R.layout.seek_bar_preference, (ViewGroup) null);
            SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.seekbar);
            TextView textView = (TextView) viewInflate.findViewById(R.id.textFeedback);
            String str = TextUtils.isEmpty("%1$d %%") ? "%1$d" : "%1$d %%";
            textView.setText(String.format(str, Integer.valueOf(i3)));
            seekBar.setMax(350);
            seekBar.setProgress(i3 - 50);
            seekBar.setOnSeekBarChangeListener(new d0(textView, str, 50, aVar));
            AlertDialog alertDialogCreate = o.a(touchMapActivity4, text, (CharSequence) null, new e0(aVar, seekBar, 50)).setView(viewInflate).create();
            alertDialogCreate.getWindow().setBackgroundDrawable(colorDrawable);
            alertDialogCreate.show();
        }
    }

    public class e extends SurfaceView implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Runnable f1823d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Canvas canvasLockCanvas = null;
                try {
                    canvasLockCanvas = e.this.getHolder().lockCanvas(null);
                    synchronized (TouchMapActivity.this.Y) {
                        e.this.a(canvasLockCanvas);
                    }
                    if (canvasLockCanvas != null) {
                        e.this.getHolder().unlockCanvasAndPost(canvasLockCanvas);
                    }
                    e eVar = e.this;
                    int i = eVar.f1821b + 1;
                    eVar.f1821b = i;
                    if (i >= 10) {
                        eVar.f1821b = 0;
                        boolean z = !eVar.f1822c;
                        eVar.f1822c = z;
                        h hVar = TouchMapActivity.this.L;
                        if (hVar != null && hVar.i) {
                            hVar.h = z;
                        }
                    }
                    e eVar2 = e.this;
                    TouchMapActivity.this.U.postDelayed(eVar2.f1823d, 20L);
                } catch (Throwable th) {
                    if (canvasLockCanvas != null) {
                        e.this.getHolder().unlockCanvasAndPost(canvasLockCanvas);
                    }
                    throw th;
                }
            }
        }

        public e(Context context) {
            super(context);
            this.f1823d = new a();
            getHolder().addCallback(this);
        }

        public void a(Canvas canvas) {
            float f;
            if (canvas != null) {
                canvas.drawColor(-16777216);
                TouchMapActivity touchMapActivity = TouchMapActivity.this;
                canvas.drawRect(touchMapActivity.v, touchMapActivity.w);
                TouchMapActivity touchMapActivity2 = TouchMapActivity.this;
                canvas.drawRect(touchMapActivity2.x, touchMapActivity2.y);
                TouchMapActivity touchMapActivity3 = TouchMapActivity.this;
                String str = touchMapActivity3.A;
                float fWidth = touchMapActivity3.x.width() / 2.0f;
                float fHeight = TouchMapActivity.this.x.height();
                TouchMapActivity touchMapActivity4 = TouchMapActivity.this;
                canvas.drawText(str, fWidth, fHeight - touchMapActivity4.B, touchMapActivity4.z);
                TouchMapActivity touchMapActivity5 = TouchMapActivity.this;
                if (touchMapActivity5 == null) {
                    throw null;
                }
                int iA = q1.a(touchMapActivity5, 16);
                float f2 = touchMapActivity5.D / 2;
                float f3 = touchMapActivity5.C;
                canvas.drawLine(0.0f, f2, f3, f2, touchMapActivity5.E);
                for (float f4 = f2; f4 >= 0.0f; f4 -= iA) {
                    canvas.drawLine(0.0f, f4, f3, f4, touchMapActivity5.F);
                }
                while (true) {
                    f = touchMapActivity5.D;
                    if (f2 > f) {
                        break;
                    }
                    canvas.drawLine(0.0f, f2, f3, f2, touchMapActivity5.F);
                    f2 += iA;
                }
                float f5 = touchMapActivity5.C / 2;
                canvas.drawLine(f5, 0.0f, f5, f, touchMapActivity5.E);
                for (float f6 = f5; f6 >= 0.0f; f6 -= iA) {
                    canvas.drawLine(f6, 0.0f, f6, f, touchMapActivity5.F);
                }
                while (f5 <= touchMapActivity5.C) {
                    canvas.drawLine(f5, 0.0f, f5, f, touchMapActivity5.F);
                    f5 += iA;
                }
                for (h hVar : TouchMapActivity.this.I) {
                    if (hVar != null) {
                        hVar.a(canvas);
                    }
                }
                h hVar2 = TouchMapActivity.this.J;
                if (hVar2 != null) {
                    hVar2.a(canvas);
                }
                h hVar3 = TouchMapActivity.this.K;
                if (hVar3 != null) {
                    hVar3.a(canvas);
                }
            }
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            TouchMapActivity touchMapActivity = TouchMapActivity.this;
            touchMapActivity.C = i;
            touchMapActivity.D = i2;
            touchMapActivity.x.set(0.0f, 0.0f, i - 1, q1.a(touchMapActivity, 30));
            TouchMapActivity touchMapActivity2 = TouchMapActivity.this;
            touchMapActivity2.v = touchMapActivity2.s.a(touchMapActivity2, i, i2);
            TouchMapActivity touchMapActivity3 = TouchMapActivity.this;
            touchMapActivity3.z.setTextSize(q1.a(touchMapActivity3, 20));
            TouchMapActivity touchMapActivity4 = TouchMapActivity.this;
            if (touchMapActivity4.H != null) {
                DisplayMetrics displayMetricsA = q1.a(this, touchMapActivity4.s.W);
                TouchMapActivity touchMapActivity5 = TouchMapActivity.this;
                if (touchMapActivity5.H.u) {
                    int i5 = touchMapActivity5.s.Q;
                    boolean z = i5 == 1 || i5 == 9;
                    TouchMapActivity touchMapActivity6 = TouchMapActivity.this;
                    touchMapActivity6.H.a(touchMapActivity6, i, i2, touchMapActivity6.v, touchMapActivity6.s.m, z, displayMetricsA, 1);
                }
                TouchMapActivity touchMapActivity7 = TouchMapActivity.this;
                touchMapActivity7.H.a(i, i2, 0, 0, displayMetricsA, touchMapActivity7.s.m);
                TouchMapActivity touchMapActivity8 = TouchMapActivity.this;
                float f = touchMapActivity8.H.f2454d;
                Log.i(EmuFunctionJni.LOG_TAG, "Apply external scaling factor = " + f);
                for (h hVar : touchMapActivity8.I) {
                    if (hVar != null) {
                        hVar.f = f;
                    }
                }
                h hVar2 = touchMapActivity8.J;
                if (hVar2 != null) {
                    hVar2.f = f;
                }
                h hVar3 = touchMapActivity8.K;
                if (hVar3 != null) {
                    hVar3.f = f;
                }
            }
            super.onSizeChanged(i, i2, i3, i4);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            g.a();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            g.a();
            TouchMapActivity.this.U.postDelayed(this.f1823d, 20L);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            TouchMapActivity.this.U.removeCallbacks(this.f1823d);
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    public final void k() {
        View decorView = getWindow().getDecorView();
        if (decorView != null) {
            decorView.setSystemUiVisibility((AppData.K && this.s.W) ? 5894 : 1);
        }
    }

    public final void l() {
        int i = this.s.Q;
        if (i == 1 || i == 9) {
            this.R = true;
        } else {
            this.S = true;
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    @TargetApi(11)
    public void onCreate(Bundle bundle) {
        g.a();
        super.onCreate(bundle);
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.q = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.T = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.T);
        }
        AppData appData = new AppData(this);
        this.r = appData;
        this.s = new UserPrefs(this, appData);
        Window window = getWindow();
        if (this.s.k0) {
            window.requestFeature(9);
        } else {
            window.requestFeature(1);
        }
        window.setFlags(1024, 1024);
        window.setFlags(256, 256);
        window.setFlags(128, 128);
        setRequestedOrientation(this.s.Q);
        if (bundle != null) {
            this.Q = bundle.getBoolean("BUNDLE_KEY_RUN");
            this.R = bundle.getBoolean("BUNDLE_KEY_SAVE_PORT");
            this.S = bundle.getBoolean("BUNDLE_KEY_SAVE_LAND");
        }
        this.s = new UserPrefs(this, this.r);
        File file = new File(this.s.M0);
        if (!file.exists() || file.isFile()) {
            file.mkdirs();
        }
        RectF rectFA = this.s.a(this, 0, 0);
        this.v = rectFA;
        this.C = (int) ((rectFA.right - rectFA.left) + 1.0f);
        this.D = (int) ((rectFA.bottom - rectFA.top) + 1.0f);
        this.x = new RectF(0.0f, 0.0f, this.C - 1, q1.a(this, 32));
        Paint paint = new Paint();
        this.y = paint;
        paint.setColor(-3790808);
        this.y.setAlpha(128);
        this.y.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.z = paint2;
        paint2.setColor(-3355444);
        this.z.setTextAlign(Paint.Align.CENTER);
        this.A = getString(R.string.touchscreenCustomReservedArea);
        this.B = q1.a(this, 8);
        Paint paint3 = new Paint();
        this.w = paint3;
        paint3.setColor(-7829368);
        this.w.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.E = paint4;
        paint4.setColor(-3355444);
        this.E.setStyle(Paint.Style.STROKE);
        this.E.setStrokeWidth(q1.a(this, 2));
        this.E.setAlpha(64);
        Paint paint5 = new Paint();
        this.F = paint5;
        paint5.setColor(-3355444);
        this.F.setStyle(Paint.Style.STROKE);
        this.F.setStrokeWidth(q1.a(this, 1));
        this.F.setAlpha(64);
        this.G = new e(this);
        setContentView(R.layout.touch_map_activity);
        if (this.s.X) {
            findViewById(R.id.rootLayout).setFitsSystemWindows(true);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.contentView);
        this.G.setLayoutParams(new WindowManager.LayoutParams(-1, -1, 17));
        frameLayout.addView(this.G);
        this.G.setOnTouchListener(this);
        this.t = (Button) findViewById(R.id.rotateButton);
        this.u = new RectF();
        if (this.s.k0) {
            k();
            ActionBar actionBar = getActionBar();
            if (actionBar != null) {
                actionBar.hide();
                ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#303030"));
                colorDrawable.setAlpha(this.s.V);
                actionBar.setBackgroundDrawable(colorDrawable);
            }
        }
        boolean z = this.s.g > 0;
        Resources resources = getResources();
        UserPrefs userPrefs = this.s;
        this.H = new d.c.a.l0.n.j(resources, userPrefs.o, userPrefs.j, 1, z);
        String strI = this.s.i();
        boolean z2 = this.s.Q == 1 && this.R;
        if (this.s.Q == 0 && this.S) {
            z2 = true;
        }
        UserPrefs userPrefs2 = this.s;
        if (userPrefs2.S0 || z2) {
            String str = this.s.r;
            File file2 = new File(str);
            if (!file2.exists() || !file2.isFile()) {
                str = strI;
            }
            d.c.a.l0.n.j jVar = this.H;
            String str2 = this.r.w;
            UserPrefs userPrefs3 = this.s;
            if (!jVar.a(str, str2, userPrefs3.U0, userPrefs3.A())) {
                d.c.a.l0.n.j jVar2 = this.H;
                String str3 = this.r.w;
                UserPrefs userPrefs4 = this.s;
                jVar2.a(strI, str3, userPrefs4.U0, userPrefs4.A());
            }
        } else {
            this.H.a(strI, this.r.w, userPrefs2.U0, userPrefs2.A());
        }
        this.I = this.H.b(1.0f);
        this.J = this.H.a(1.0f);
        this.K = this.H.c(1.0f);
        if (this.r.i) {
            this.V = (Vibrator) getSystemService("vibrator");
        }
        this.X = q1.a(this, 2);
        this.L = null;
        this.M = new Point(-1, -1);
        this.N = false;
        if (this.Q) {
            return;
        }
        a0.a((Activity) this, true, getString(R.string.toast_longPressForScale, new Object[0]));
        this.Q = true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        g.a();
        Controller controller = this.T;
        if (controller != null) {
            controller.exit();
        }
        d.c.a.l0.n.j jVar = this.H;
        if (jVar != null) {
            jVar.a();
        }
        this.U.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // c.b.k.j, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) throws Throwable {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        g.b();
        if (!this.N) {
            finish();
            return true;
        }
        if (new File(this.s.r).exists()) {
            o.a(this, getString(R.string.confirm_title), getString(R.string.confirmOverwriteFile_message, new Object[]{getString(R.string.touchscreenCustomFile)}), new c());
            return true;
        }
        d.c.a.l0.n.j jVar = this.H;
        if (jVar != null) {
            jVar.a(this.s.r, this.C, this.D);
            setResult(-1, new Intent());
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        g.a();
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onOptionsMenuClosed(Menu menu) {
        g.a();
        super.onOptionsMenuClosed(menu);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
        Controller controller = this.T;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        g.a();
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        Controller controller = this.T;
        if (controller != null) {
            controller.onResume();
        }
    }

    public void onRotateButtonClick(View view) {
        g.b();
        if (!this.N) {
            int i = this.s.Q;
            if (i == 1 || i == 9) {
                setRequestedOrientation(0);
                return;
            } else {
                setRequestedOrientation(1);
                return;
            }
        }
        if (new File(this.s.r).exists()) {
            o.a(this, getString(R.string.confirm_title), getString(R.string.confirmOverwriteFile_message, new Object[]{getString(R.string.touchscreenCustomFile)}), new a());
            return;
        }
        d.c.a.l0.n.j jVar = this.H;
        if (jVar == null || !jVar.a(this.s.r, this.C, this.D)) {
            return;
        }
        l();
        a0.a(this, getString(R.string.toast_savingFile, new Object[]{getString(R.string.touchscreenCustomFile)}));
        new Handler().postDelayed(this.Z, 800L);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("BUNDLE_KEY_RUN", this.Q);
        bundle.putBoolean("BUNDLE_KEY_SAVE_PORT", this.R);
        bundle.putBoolean("BUNDLE_KEY_SAVE_LAND", this.S);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        h hVar;
        h hVar2;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            h[] hVarArr = this.I;
            int length = hVarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    hVar2 = hVarArr[i];
                    if (hVar2 != null && hVar2.a(x2, y2)) {
                        break;
                    }
                    i++;
                } else {
                    h hVar3 = this.J;
                    if (hVar3 != null && hVar3.a(x2, y2)) {
                        hVar2 = this.J;
                        break;
                    }
                    h hVar4 = this.K;
                    if (hVar4 != null && hVar4.a(x2, y2)) {
                        hVar2 = this.K;
                        break;
                    }
                    hVar2 = null;
                    break;
                }
            }
            if (hVar2 != null) {
                h hVar5 = this.L;
                if (hVar2 != hVar5) {
                    if (hVar5 != null) {
                        hVar5.h = false;
                        this.L = hVar2;
                    } else {
                        this.L = hVar2;
                    }
                    hVar2.h = true;
                    Point point = this.M;
                    point.x = x;
                    point.y = y;
                }
                if (this.L != null) {
                    this.U.removeCallbacks(this.a0);
                    this.U.postDelayed(this.a0, 1500L);
                    this.W = true;
                }
            } else {
                h hVar6 = this.L;
                if (hVar6 != null && !hVar6.i) {
                    hVar6.h = false;
                    this.L = null;
                    Point point2 = this.M;
                    point2.x = -1;
                    point2.y = -1;
                    this.U.removeCallbacks(this.a0);
                }
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                h hVar7 = this.L;
                if (hVar7 != null && !hVar7.i) {
                    hVar7.h = false;
                    this.L = null;
                }
                this.U.removeCallbacks(this.a0);
            } else if (actionMasked == 2 && (hVar = this.L) != null && !hVar.i) {
                if (this.W) {
                    Point point3 = this.M;
                    int i2 = point3.x;
                    int i3 = point3.y;
                    int iSqrt = (int) Math.sqrt(((y - i3) * (y - i3)) + ((x - i2) * (x - i2)));
                    g.b();
                    if (iSqrt < this.X) {
                        return true;
                    }
                }
                if (Math.abs(x - this.M.x) > 1 || Math.abs(y - this.M.y) > 1) {
                    this.U.removeCallbacks(this.a0);
                }
                int x3 = (int) motionEvent.getX();
                int y3 = (int) motionEvent.getY();
                Point point4 = this.M;
                if (point4.x >= 0 && point4.y >= 0) {
                    Point pointA = this.L.f2448b.a();
                    Point point5 = this.M;
                    int i4 = x3 - point5.x;
                    int i5 = y3 - point5.y;
                    int i6 = pointA.x + i4;
                    int i7 = pointA.y + i5;
                    if (Math.abs(i4) >= 1 || Math.abs(i5) >= 1) {
                        this.N = true;
                        if (!this.u.contains(i6, i7)) {
                            h hVar8 = this.L;
                            hVar8.f2448b.a(i6, i7, this.C, this.D);
                            Point pointA2 = hVar8.f2448b.a();
                            hVar8.f2449c.a(pointA2.x, pointA2.y);
                        }
                    }
                    Point point6 = this.M;
                    point6.x = x3;
                    point6.y = y3;
                }
            }
            this.W = false;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        g.b();
        super.onWindowFocusChanged(z);
        if (z) {
            k();
        }
        int[] iArr = new int[2];
        this.t.getLocationInWindow(iArr);
        this.u.set(iArr[0], iArr[1], this.t.getWidth() + iArr[0], this.t.getHeight() + iArr[1]);
    }
}
