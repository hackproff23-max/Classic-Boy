package com.portableandroid.classicboy.controllers.mapping;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import c.b.k.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.k;
import d.c.a.l0.l;
import d.c.a.v0.b1;
import d.c.a.v0.h1;
import d.c.a.v0.i1;
import d.c.a.v0.z;
import java.util.Timer;

/* JADX INFO: loaded from: classes.dex */
public class GestureSettingsActivity extends j implements l.a {
    public DpadSettingsOverlay A;
    public Drawable B;
    public Drawable C;
    public ToggleButton E;
    public ProgressBar F;
    public View[] G;
    public View[] H;
    public View[] I;
    public TextView[] J;
    public View K;
    public Point L;
    public PointF M;
    public Button N;
    public Button O;
    public ImageButton[] P;
    public boolean R;
    public boolean S;
    public float T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean[] Y;
    public boolean Z;
    public Handler b0;
    public d.c.a.s0.a q;
    public AppData r;
    public UserPrefs s;
    public d.c.a.l0.n.b t;
    public Timer u;
    public boolean v = false;
    public int w = 0;
    public long x = 0;
    public boolean y = false;
    public boolean z = false;
    public boolean D = false;
    public boolean Q = false;
    public Controller a0 = null;
    public final Runnable c0 = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DpadSettingsOverlay dpadSettingsOverlay;
            GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
            boolean z = !gestureSettingsActivity.v;
            gestureSettingsActivity.v = z;
            int i = gestureSettingsActivity.w + 20;
            gestureSettingsActivity.w = i;
            if (i >= 500) {
                if (gestureSettingsActivity.D) {
                    int i2 = z ? 0 : 4;
                    if (gestureSettingsActivity.R) {
                        for (View view : gestureSettingsActivity.G) {
                            view.setVisibility(i2);
                        }
                    } else {
                        for (View view2 : gestureSettingsActivity.H) {
                            view2.setVisibility(i2);
                        }
                    }
                    for (View view3 : gestureSettingsActivity.I) {
                        view3.setVisibility(i2);
                    }
                }
                GestureSettingsActivity.this.w = 0;
            }
            GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
            if (gestureSettingsActivity2.R) {
                if (gestureSettingsActivity2.y && (dpadSettingsOverlay = gestureSettingsActivity2.A) != null) {
                    PointF pointF = gestureSettingsActivity2.M;
                    dpadSettingsOverlay.a(pointF.x, pointF.y);
                }
            } else if (gestureSettingsActivity2.z && gestureSettingsActivity2.A != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GestureSettingsActivity gestureSettingsActivity3 = GestureSettingsActivity.this;
                if (jCurrentTimeMillis - gestureSettingsActivity3.x >= 17) {
                    gestureSettingsActivity3.A.a(gestureSettingsActivity3.Y);
                    GestureSettingsActivity.this.x = jCurrentTimeMillis;
                }
            }
            GestureSettingsActivity gestureSettingsActivity4 = GestureSettingsActivity.this;
            gestureSettingsActivity4.b0.postDelayed(gestureSettingsActivity4.c0, 20L);
        }
    }

    public class b implements i1 {
        public b() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                GestureSettingsActivity.this.T = num.intValue() / 100.0f;
                GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
                gestureSettingsActivity.t.a(gestureSettingsActivity.T);
                GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
                gestureSettingsActivity2.Q = true;
                gestureSettingsActivity2.p();
                DpadSettingsOverlay dpadSettingsOverlay = GestureSettingsActivity.this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
        }
    }

    public class c implements i1 {
        public c() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                GestureSettingsActivity.this.U = num.intValue();
                GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
                gestureSettingsActivity.t.b(gestureSettingsActivity.U);
                GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
                gestureSettingsActivity2.Q = true;
                gestureSettingsActivity2.r();
                DpadSettingsOverlay dpadSettingsOverlay = GestureSettingsActivity.this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
        }
    }

    public class d implements i1 {
        public d() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                GestureSettingsActivity.this.V = num.intValue();
                GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
                gestureSettingsActivity.t.a(gestureSettingsActivity.V);
                GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
                gestureSettingsActivity2.Q = true;
                gestureSettingsActivity2.q();
                DpadSettingsOverlay dpadSettingsOverlay = GestureSettingsActivity.this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
        }
    }

    public class e implements i1 {
        public e() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                int iIntValue = num.intValue();
                GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
                int i2 = gestureSettingsActivity.X;
                if (iIntValue > i2) {
                    gestureSettingsActivity.W = i2;
                    gestureSettingsActivity.X = num.intValue();
                } else {
                    gestureSettingsActivity.W = num.intValue();
                }
                GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
                gestureSettingsActivity2.t.a(gestureSettingsActivity2.W, gestureSettingsActivity2.X);
                GestureSettingsActivity gestureSettingsActivity3 = GestureSettingsActivity.this;
                gestureSettingsActivity3.Q = true;
                gestureSettingsActivity3.o();
                GestureSettingsActivity.this.n();
                DpadSettingsOverlay dpadSettingsOverlay = GestureSettingsActivity.this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
        }
    }

    public class f implements i1 {
        public f() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                int iIntValue = num.intValue();
                GestureSettingsActivity gestureSettingsActivity = GestureSettingsActivity.this;
                int i2 = gestureSettingsActivity.W;
                int iIntValue2 = num.intValue();
                if (iIntValue < i2) {
                    gestureSettingsActivity.W = iIntValue2;
                    GestureSettingsActivity gestureSettingsActivity2 = GestureSettingsActivity.this;
                    gestureSettingsActivity2.X = gestureSettingsActivity2.W;
                } else {
                    gestureSettingsActivity.X = iIntValue2;
                }
                GestureSettingsActivity gestureSettingsActivity3 = GestureSettingsActivity.this;
                gestureSettingsActivity3.t.a(gestureSettingsActivity3.W, gestureSettingsActivity3.X);
                GestureSettingsActivity gestureSettingsActivity4 = GestureSettingsActivity.this;
                gestureSettingsActivity4.Q = true;
                gestureSettingsActivity4.o();
                GestureSettingsActivity.this.n();
                DpadSettingsOverlay dpadSettingsOverlay = GestureSettingsActivity.this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
        }
    }

    public class g implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1812b;

        public g(SwitchCompat switchCompat) {
            this.f1812b = switchCompat;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1812b.isChecked();
            d.c.a.v0.g.b();
            UserPrefs userPrefs = GestureSettingsActivity.this.s;
            d.a.a.a.a.a(userPrefs.x0, "gestureInputEnabled", this.f1812b.isChecked());
        }
    }

    public class h implements b1 {
        public h() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                GestureSettingsActivity.this.k();
            }
            GestureSettingsActivity.this.finish();
        }
    }

    @Override // d.c.a.l0.l.a
    public void a(float f2, float f3) {
        if (this.R) {
            Log.d(EmuFunctionJni.LOG_TAG, "Analog changed, x=" + f2 + ",y=" + f3);
            TextView textView = this.J[1];
            StringBuilder sb = new StringBuilder();
            sb.append("x=");
            sb.append(f2);
            textView.setText(sb.toString());
            this.J[2].setText("y=" + f3);
            this.F.setProgress((int) (this.t.z * 100.0f));
            PointF pointF = this.M;
            pointF.x = f2;
            pointF.y = f3;
            if (f2 == 0.0f && f3 == 0.0f) {
                this.y = false;
            } else {
                this.y = true;
            }
        }
    }

    @Override // d.c.a.l0.l.a
    public void a(int i, int i2) {
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ void a(int i, int i2, int i3) {
        k.b(this, i, i2, i3);
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ void a(int i, boolean z) {
        k.a(this, i, z);
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean z, int i) {
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean[] zArr) {
        if (!this.R) {
            this.z = false;
            boolean[] zArr2 = this.Y;
            zArr2[3] = false;
            zArr2[2] = false;
            zArr2[1] = false;
            zArr2[0] = false;
            if (zArr[0]) {
                this.J[1].setText(R.string.gestureDirUp);
                this.Y[0] = true;
                this.z = true;
            } else if (zArr[1]) {
                this.J[1].setText(R.string.gestureDirDown);
                this.z = true;
                this.Y[1] = true;
            } else {
                this.J[1].setText("");
            }
            if (zArr[2]) {
                this.z = true;
                this.Y[2] = true;
                this.J[2].setText(R.string.gestureDirLeft);
            } else if (zArr[3]) {
                this.J[2].setText(R.string.gestureDirRight);
                this.z = true;
                this.Y[3] = true;
            } else {
                this.J[2].setText("");
            }
        }
        for (int i = 6; i <= 13; i++) {
            if (zArr[i]) {
                this.P[i - 6].setPressed(true);
            } else {
                this.P[i - 6].setPressed(false);
            }
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ boolean b(int i, int i2, int i3) {
        return k.a(this, i, i2, i3);
    }

    public void buttonAnalogStrokeMax(View view) {
        o.a(this, getText(R.string.gesturesAnalogStrokeMax_button), "%1$d", this.X, this.W, 100, new f());
    }

    public void buttonAnalogStrokeMin(View view) {
        o.a(this, getText(R.string.gesturesAnalogStrokeMin_button), "%1$d", this.W, 2, this.X, new e());
    }

    public void buttonAngleTolerance(View view) {
        o.a(this, getText(R.string.gesturesAngleTolerance_button), "%1$d %%", (int) (this.T * 100.0f), 0, 100, new b());
    }

    public void buttonDebounceTime(View view) {
        o.a(this, getText(R.string.gesturesDebounceTime_button), "%1$d", this.V, 1, 10, new d());
    }

    public void buttonStrokeDeadZone(View view) {
        o.a(this, getText(R.string.gesturesStrokeDeadZone_button), "%1$d", this.U, 2, 100, new c());
    }

    public void buttonToggleDirectionalMode(View view) {
        boolean zIsChecked = ((ToggleButton) view).isChecked();
        this.R = zIsChecked;
        d.c.a.l0.n.b bVar = this.t;
        bVar.f2439b = zIsChecked;
        bVar.d();
        l();
        m();
    }

    public final void k() {
        int iMin = Math.min(this.W, this.X);
        int iMax = Math.max(this.W, this.X);
        UserPrefs userPrefs = this.s;
        userPrefs.x0.edit().putFloat("gesturesAngleTolerance", this.T).apply();
        UserPrefs userPrefs2 = this.s;
        d.a.a.a.a.a(userPrefs2.x0, "gesturesStrokeDeadZone", this.U);
        UserPrefs userPrefs3 = this.s;
        d.a.a.a.a.a(userPrefs3.x0, "gesturesDebounceTime", this.V);
        d.a.a.a.a.a(this.s.x0, "gesturesAnalogStrokeMin", iMin);
        d.a.a.a.a.a(this.s.x0, "gesturesAnalogStrokeMax", iMax);
        this.t.a(this.T);
        this.t.b(this.U);
        this.t.a(this.V);
        this.t.a(iMin, iMax);
    }

    public final void l() {
        if (this.R) {
            this.E.setChecked(true);
            this.N.setEnabled(true);
            this.O.setEnabled(true);
            this.F.setEnabled(true);
            PointF pointF = this.M;
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            DpadSettingsOverlay dpadSettingsOverlay = this.A;
            Drawable drawable = this.C;
            Point point = this.L;
            dpadSettingsOverlay.a(drawable, point.x, point.y);
            this.A.postInvalidate();
            this.y = false;
            return;
        }
        this.E.setChecked(false);
        this.N.setEnabled(false);
        this.O.setEnabled(false);
        this.F.setEnabled(false);
        DpadSettingsOverlay dpadSettingsOverlay2 = this.A;
        Drawable drawable2 = this.B;
        Point point2 = this.L;
        dpadSettingsOverlay2.a(drawable2, point2.x, point2.y);
        this.A.postInvalidate();
        this.z = false;
        boolean[] zArr = this.Y;
        zArr[3] = false;
        zArr[2] = false;
        zArr[1] = false;
        zArr[0] = false;
    }

    public final void m() {
        int i;
        TextView textView;
        int i2;
        int i3 = 8;
        if (this.R) {
            i = 8;
            i3 = 0;
        } else {
            i = 0;
        }
        for (View view : this.G) {
            view.setVisibility(i3);
        }
        for (View view2 : this.H) {
            view2.setVisibility(i);
        }
        if (this.R) {
            textView = this.J[0];
            i2 = R.string.analogStrength;
        } else {
            textView = this.J[0];
            i2 = R.string.digitalDpad;
        }
        textView.setText(i2);
        this.J[1].setText("");
        this.J[2].setText("");
    }

    public final void n() {
        ((Button) findViewById(R.id.analogStrokeMax)).setText(getString(R.string.gesturesAnalogStrokeMax_button) + " : " + this.X);
    }

    public final void o() {
        ((Button) findViewById(R.id.analogStrokeMin)).setText(getString(R.string.gesturesAnalogStrokeMin_button) + " : " + this.W);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d.c.a.v0.g.a();
        String stringExtra = getIntent().getStringExtra("launcher");
        if (stringExtra != null && stringExtra.equals("core")) {
            this.Z = true;
        }
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.q = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.a0 = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.a0);
        }
        this.D = false;
        AppData appData = new AppData(this);
        this.r = appData;
        UserPrefs userPrefs = new UserPrefs(this, appData);
        this.s = userPrefs;
        userPrefs.b();
        if (bundle != null) {
            this.R = bundle.getBoolean("isAnalogDir");
            this.S = bundle.getBoolean("isAnalogOctagonal");
            this.T = bundle.getFloat("angleTolerance");
            this.U = bundle.getInt("strokeDeadZone");
            this.V = bundle.getInt("debounceTime");
            this.X = bundle.getInt("analogStrokeMax");
            this.W = bundle.getInt("analogStrokeMin");
            this.Q = bundle.getBoolean("settingChanged");
        } else {
            if (this.s.U0.equals("analog")) {
                this.R = true;
            } else {
                this.R = false;
            }
            this.S = false;
            UserPrefs userPrefs2 = this.s;
            this.T = userPrefs2.h1;
            this.U = userPrefs2.i1;
            this.V = userPrefs2.j1;
            this.W = userPrefs2.k1;
            this.X = userPrefs2.l1;
            this.Q = false;
        }
        setContentView(R.layout.gesture_settings_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        UserPrefs userPrefs3 = this.s;
        Rect rect = new Rect(0, 0, userPrefs3.p0 >> 1, userPrefs3.q0);
        Rect rect2 = new Rect(rect.right, 0, this.s.p0, rect.bottom);
        View viewFindViewById = findViewById(R.id.gestureInput);
        this.t = new d.c.a.l0.n.b(this, rect, rect2, null, this.R, this.S, true);
        k();
        new l(null, this.t, viewFindViewById, this, this.s.v(), null, 0, false, null, true, "8ways");
        this.A = (DpadSettingsOverlay) findViewById(R.id.dpadOverlay);
        this.L = new Point();
        this.M = new PointF();
        this.Y = new boolean[4];
        getResources();
        this.B = c.h.e.a.c(this, R.drawable.ic_digital_ball);
        this.C = c.h.e.a.c(this, R.drawable.ic_analog_ball);
        this.K = findViewById(R.id.gestureDirInput);
        findViewById(R.id.gestureDirOutput);
        this.E = (ToggleButton) findViewById(R.id.gestureDirMode);
        this.F = (ProgressBar) findViewById(R.id.analogStrength);
        findViewById(R.id.gestureCtrlInput);
        ImageButton[] imageButtonArr = new ImageButton[8];
        this.P = imageButtonArr;
        imageButtonArr[0] = (ImageButton) findViewById(R.id.gestureButton1);
        this.P[1] = (ImageButton) findViewById(R.id.gestureButton2);
        this.P[2] = (ImageButton) findViewById(R.id.gestureButton3);
        this.P[3] = (ImageButton) findViewById(R.id.gestureButton4);
        this.P[4] = (ImageButton) findViewById(R.id.gestureButton5);
        this.P[5] = (ImageButton) findViewById(R.id.gestureButton6);
        this.P[6] = (ImageButton) findViewById(R.id.gestureButton7);
        this.P[7] = (ImageButton) findViewById(R.id.gestureButton8);
        View[] viewArr = new View[4];
        this.G = viewArr;
        viewArr[0] = findViewById(R.id.imageViewAnalog1);
        this.G[1] = findViewById(R.id.imageViewAnalog2);
        this.G[2] = findViewById(R.id.imageViewAnalog3);
        this.G[3] = findViewById(R.id.imageViewAnalog4);
        View[] viewArr2 = new View[4];
        this.H = viewArr2;
        viewArr2[0] = findViewById(R.id.imageViewDigital1);
        this.H[1] = findViewById(R.id.imageViewDigital2);
        this.H[2] = findViewById(R.id.imageViewDigital3);
        this.H[3] = findViewById(R.id.imageViewDigital4);
        View[] viewArr3 = new View[4];
        this.I = viewArr3;
        viewArr3[0] = findViewById(R.id.imageViewButton1);
        this.I[1] = findViewById(R.id.imageViewButton2);
        this.I[2] = findViewById(R.id.imageViewButton3);
        this.I[3] = findViewById(R.id.imageViewButton4);
        TextView[] textViewArr = new TextView[3];
        this.J = textViewArr;
        textViewArr[0] = (TextView) findViewById(R.id.textView1);
        this.J[1] = (TextView) findViewById(R.id.textView2);
        this.J[2] = (TextView) findViewById(R.id.textView3);
        this.N = (Button) findViewById(R.id.analogStrokeMin);
        this.O = (Button) findViewById(R.id.analogStrokeMax);
        m();
        l();
        p();
        r();
        q();
        o();
        n();
        DpadSettingsOverlay dpadSettingsOverlay = this.A;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        this.D = true;
        this.b0 = new Handler();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_gestures, menu);
        boolean z = this.q.f2598c;
        d.c.a.v0.g.b();
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            switchCompat.setChecked(this.s.a1);
            switchCompat.setOnCheckedChangeListener(new g(switchCompat));
            if (this.Z) {
                switchCompat.setEnabled(false);
            }
        } else {
            menu.removeItem(R.id.toggleSwitch);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        d.c.a.v0.g.a();
        Controller controller = this.a0;
        if (controller != null) {
            controller.exit();
        }
        this.b0.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // c.b.k.j, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.Q) {
            o.a(this, getString(R.string.confirm_title), getString(R.string.confirmSaveSettigs), new h());
            return true;
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case android.R.id.home:
                this.f.a();
                return true;
            case R.id.gesturesDefault /* 2131362133 */:
                this.T = 0.8f;
                this.U = 4;
                this.V = 1;
                this.W = 4;
                this.X = 10;
                this.t.a(0.8f);
                this.t.b(this.U);
                this.t.a(this.V);
                this.t.a(this.W, this.X);
                p();
                r();
                q();
                o();
                n();
                DpadSettingsOverlay dpadSettingsOverlay = this.A;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
                this.Q = true;
                return true;
            case R.id.gesturesSave /* 2131362134 */:
                k();
                this.Q = false;
                return true;
            default:
                return false;
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        d.c.a.v0.g.a();
        this.D = false;
        super.onPause();
        Controller controller = this.a0;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        d.c.a.v0.g.a();
        this.D = true;
        super.onResume();
        Controller controller = this.a0;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("isAnalogDir", this.R);
        bundle.putBoolean("isAnalogOctagonal", this.S);
        bundle.putFloat("angleTolerance", this.T);
        bundle.putInt("strokeDeadZone", this.U);
        bundle.putInt("debounceTime", this.V);
        bundle.putInt("analogStrokeMax", this.X);
        bundle.putInt("analogStrokeMin", this.W);
        bundle.putBoolean("settingChanged", this.Q);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStart() {
        super.onStart();
        this.b0.postDelayed(this.c0, 20L);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        d.c.a.v0.g.a();
        super.onStop();
        Timer timer = this.u;
        if (timer != null) {
            timer.cancel();
            this.u.purge();
            this.u = null;
            Log.d(EmuFunctionJni.LOG_TAG, "Cancel timer");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            int[] iArr = new int[2];
            this.K.getLocationInWindow(iArr);
            this.A.getLocationInWindow(new int[2]);
            Rect rect = new Rect();
            this.A.getDrawingRect(rect);
            int width = (this.K.getWidth() / 2) + iArr[0];
            int height = (rect.top + rect.bottom) - (this.K.getHeight() / 2);
            Point point = this.L;
            if (point != null) {
                point.x = width;
                point.y = height;
            }
            DpadSettingsOverlay dpadSettingsOverlay = this.A;
            if (dpadSettingsOverlay != null) {
                Point point2 = dpadSettingsOverlay.f;
                Point point3 = dpadSettingsOverlay.f1807e;
                point3.x = width;
                point2.x = width;
                point3.y = height;
                point2.y = height;
                dpadSettingsOverlay.a();
            }
        }
    }

    public final void p() {
        ((Button) findViewById(R.id.angleToleranceSetting)).setText(getString(R.string.gesturesAngleTolerance_button) + " : " + Math.round(this.T * 100.0f) + "%");
    }

    public final void q() {
        ((Button) findViewById(R.id.debounceTime)).setText(getString(R.string.gesturesDebounceTime_button) + " : " + this.V);
    }

    public final void r() {
        ((Button) findViewById(R.id.strokeDeadZone)).setText(getString(R.string.gesturesStrokeDeadZone_button) + " : " + this.U);
    }
}
