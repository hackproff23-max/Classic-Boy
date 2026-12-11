package com.portableandroid.classicboy.controllers.mapping;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import c.b.k.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.v0.a0;
import d.c.a.v0.h1;
import d.c.a.v0.i1;
import d.c.a.v0.z;

/* JADX INFO: loaded from: classes.dex */
public class SensorSettingsActivity extends j implements d.c.a.l0.j.a {
    public ToggleButton A;
    public ProgressBar B;
    public TextView[] C;
    public TextView D;
    public TextView E;
    public CheckBox F;
    public CheckBox G;
    public CheckBox H;
    public View I;
    public Point J;
    public PointF K;
    public Button L;
    public Button M;
    public Button N;
    public Button O;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public int Y;
    public d.c.a.s0.a q;
    public AppData r;
    public UserPrefs s;
    public boolean t;
    public d.c.a.l0.j u;
    public SensorManager v;
    public DpadSettingsOverlay x;
    public Drawable y;
    public Drawable z;
    public long w = 0;
    public boolean P = false;
    public Controller Z = null;

    public class a implements i1 {
        public a() {
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                SensorSettingsActivity.this.U = num.intValue() / 100.0f;
                SensorSettingsActivity sensorSettingsActivity = SensorSettingsActivity.this;
                sensorSettingsActivity.u.b(sensorSettingsActivity.U);
                SensorSettingsActivity sensorSettingsActivity2 = SensorSettingsActivity.this;
                sensorSettingsActivity2.P = true;
                sensorSettingsActivity2.q();
            }
            SensorSettingsActivity.this.u.d();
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
                SensorSettingsActivity.this.V = num.intValue();
                SensorSettingsActivity sensorSettingsActivity = SensorSettingsActivity.this;
                sensorSettingsActivity.u.a(sensorSettingsActivity.V);
                SensorSettingsActivity sensorSettingsActivity2 = SensorSettingsActivity.this;
                sensorSettingsActivity2.P = true;
                sensorSettingsActivity2.p();
            }
            SensorSettingsActivity.this.u.d();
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
                SensorSettingsActivity.this.Y = num.intValue();
                SensorSettingsActivity sensorSettingsActivity = SensorSettingsActivity.this;
                sensorSettingsActivity.u.a(sensorSettingsActivity.Y);
                SensorSettingsActivity sensorSettingsActivity2 = SensorSettingsActivity.this;
                sensorSettingsActivity2.P = true;
                sensorSettingsActivity2.r();
            }
            SensorSettingsActivity.this.u.d();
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
                float fIntValue = num.intValue();
                SensorSettingsActivity sensorSettingsActivity = SensorSettingsActivity.this;
                float f = sensorSettingsActivity.X;
                if (fIntValue > f) {
                    sensorSettingsActivity.W = f;
                    sensorSettingsActivity.X = num.intValue();
                } else {
                    sensorSettingsActivity.W = num.intValue();
                }
                SensorSettingsActivity sensorSettingsActivity2 = SensorSettingsActivity.this;
                sensorSettingsActivity2.u.a(sensorSettingsActivity2.W, sensorSettingsActivity2.X);
                SensorSettingsActivity sensorSettingsActivity3 = SensorSettingsActivity.this;
                sensorSettingsActivity3.P = true;
                sensorSettingsActivity3.o();
                SensorSettingsActivity.this.n();
                DpadSettingsOverlay dpadSettingsOverlay = SensorSettingsActivity.this.x;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
            SensorSettingsActivity.this.u.d();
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
                float fIntValue = num.intValue();
                SensorSettingsActivity sensorSettingsActivity = SensorSettingsActivity.this;
                float f = sensorSettingsActivity.W;
                float fIntValue2 = num.intValue();
                if (fIntValue < f) {
                    sensorSettingsActivity.W = fIntValue2;
                    SensorSettingsActivity sensorSettingsActivity2 = SensorSettingsActivity.this;
                    sensorSettingsActivity2.X = sensorSettingsActivity2.W;
                } else {
                    sensorSettingsActivity.X = fIntValue2;
                }
                SensorSettingsActivity sensorSettingsActivity3 = SensorSettingsActivity.this;
                sensorSettingsActivity3.u.a(sensorSettingsActivity3.W, sensorSettingsActivity3.X);
                SensorSettingsActivity sensorSettingsActivity4 = SensorSettingsActivity.this;
                sensorSettingsActivity4.P = true;
                sensorSettingsActivity4.o();
                SensorSettingsActivity.this.n();
                DpadSettingsOverlay dpadSettingsOverlay = SensorSettingsActivity.this.x;
                if (dpadSettingsOverlay != null) {
                    dpadSettingsOverlay.b();
                }
            }
            SensorSettingsActivity.this.u.d();
        }
    }

    public class f implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1815c;

        public f(SwitchCompat switchCompat, String str) {
            this.f1814b = switchCompat;
            this.f1815c = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1814b.isChecked();
            d.c.a.v0.g.b();
            SensorSettingsActivity.this.s.b(this.f1815c, this.f1814b.isChecked());
        }
    }

    public class g implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1817b;

        public g(SwitchCompat switchCompat) {
            this.f1817b = switchCompat;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1817b.isChecked();
            d.c.a.v0.g.b();
            UserPrefs userPrefs = SensorSettingsActivity.this.s;
            d.a.a.a.a.a(userPrefs.x0, "sensorInputEnabled", this.f1817b.isChecked());
        }
    }

    @Override // d.c.a.l0.j.a
    public void a(float f2, float f3, float f4, float f5) {
        if (this.Q) {
            b(f4, f5);
            this.C[1].setText("x=" + f2);
            this.C[2].setText("y=" + f3);
            this.B.setProgress((int) (this.u.q * 100.0f));
            PointF pointF = this.K;
            pointF.x = f2;
            pointF.y = f3;
            if (this.x != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.w >= 17) {
                    this.x.a(f2, f3);
                    this.w = jCurrentTimeMillis;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // d.c.a.l0.j.a
    public void a(boolean[] zArr, float f2, float f3) {
        TextView textView;
        int i;
        TextView textView2;
        int i2;
        if (this.Q) {
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if (!zArr[0]) {
            if (zArr[1]) {
                textView = this.C[2];
                i = R.string.gestureDirDown;
            } else {
                this.C[2].setText("");
            }
            if (zArr[2]) {
                if (zArr[3]) {
                    textView2 = this.C[1];
                    i2 = R.string.gestureDirRight;
                } else {
                    this.C[1].setText("");
                    z2 = z;
                }
                b(f2, f3);
                if (z2 || this.x == null) {
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.w >= 17) {
                    this.x.a(zArr);
                    this.w = jCurrentTimeMillis;
                    return;
                }
                return;
            }
            textView2 = this.C[1];
            i2 = R.string.gestureDirLeft;
            textView2.setText(i2);
            b(f2, f3);
            if (z2) {
            }
        }
        textView = this.C[2];
        i = R.string.gestureDirUp;
        textView.setText(i);
        z = true;
        if (zArr[2]) {
            if (zArr[3]) {
                textView2 = this.C[1];
                i2 = R.string.gestureDirRight;
            } else {
                this.C[1].setText("");
                z2 = z;
            }
            b(f2, f3);
            if (z2) {
            }
        }
        textView2 = this.C[1];
        i2 = R.string.gestureDirLeft;
        textView2.setText(i2);
        b(f2, f3);
        if (z2) {
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    public final void b(float f2, float f3) {
        if (this.D != null) {
            this.D.setText(getString(R.string.sensorAnglePitch) + " : " + f2);
        }
        if (this.E != null) {
            this.E.setText(getString(R.string.sensorAngleRoll) + " : " + f3);
        }
    }

    public void buttonAnalogStrokeMax(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        o.a(this, getText(R.string.sensorAnalogStrokeMax_button), "%1$d", Math.round(this.X), Math.round(this.W), 90, new e());
    }

    public void buttonAnalogStrokeMin(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        o.a(this, getText(R.string.sensorAnalogStrokeMin_button), "%1$d", Math.round(this.W), 1, Math.round(this.X), new d());
    }

    public void buttonAngleDeadZone(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        o.a(this, getText(R.string.gesturesStrokeDeadZone_button), "%1$d", Math.round(this.V), 1, 90, new b());
    }

    public void buttonAngleTolerance(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        o.a(this, getText(R.string.gesturesAngleTolerance_button), "%1$d %%", (int) (this.U * 100.0f), 0, 100, new a());
    }

    public void buttonCheckOctagonal(View view) {
        if (((CheckBox) view).isChecked()) {
            this.R = true;
            this.N.setEnabled(true);
        } else {
            this.R = false;
            this.N.setEnabled(false);
        }
        this.P = true;
        d.c.a.l0.j jVar = this.u;
        jVar.o = this.R;
        jVar.e();
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
    }

    public void buttonCheckPitch(View view) {
        if (((CheckBox) view).isChecked()) {
            this.T = true;
        } else {
            this.T = false;
        }
        d.c.a.l0.j jVar = this.u;
        jVar.u = this.T;
        jVar.e();
        this.P = true;
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
    }

    public void buttonCheckRoll(View view) {
        if (((CheckBox) view).isChecked()) {
            this.S = true;
        } else {
            this.S = false;
        }
        d.c.a.l0.j jVar = this.u;
        jVar.t = this.S;
        jVar.e();
        this.P = true;
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
    }

    public void buttonDebounceTime(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        o.a(this, getText(R.string.gesturesDebounceTime_button), "%1$d", this.Y, 1, 10, new c());
    }

    public void buttonToggleDirectionalMode(View view) {
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
        d.c.a.l0.j jVar = this.u;
        jVar.k.unregisterListener(jVar);
        boolean zIsChecked = ((ToggleButton) view).isChecked();
        this.Q = zIsChecked;
        d.c.a.l0.j jVar2 = this.u;
        jVar2.n = zIsChecked;
        jVar2.e();
        m();
        s();
        this.u.d();
    }

    public final void k() {
        float fMin = Math.min(this.W, this.X);
        float fMax = Math.max(this.W, this.X);
        String strA = this.t ? d.a.a.a.a.a(new StringBuilder(), this.s.R0, "_") : "";
        this.s.b(d.a.a.a.a.b(strA, "sensorPitchEnabled"), this.T);
        this.s.b(d.a.a.a.a.b(strA, "sensorRollEnabled"), this.S);
        this.s.a(d.a.a.a.a.b(strA, "sensorAngleTolerance"), this.U);
        this.s.a(d.a.a.a.a.b(strA, "sensorAngleDeadZone"), this.V);
        this.s.c(d.a.a.a.a.b(strA, "sensorDebounceTime"), this.Y);
        this.s.a(strA + "sensorAnalogStrokeMin", fMin);
        this.s.a(strA + "sensorAnalogStrokeMax", fMax);
        d.c.a.l0.j jVar = this.u;
        jVar.u = this.T;
        jVar.e();
        d.c.a.l0.j jVar2 = this.u;
        jVar2.t = this.S;
        jVar2.e();
        this.u.b(this.U);
        this.u.a(this.V);
        this.u.a(this.Y);
        this.u.a(fMin, fMax);
    }

    public final void l() {
        q();
        p();
        r();
        o();
        n();
        this.G.setChecked(this.T);
        this.F.setChecked(this.S);
        DpadSettingsOverlay dpadSettingsOverlay = this.x;
        if (dpadSettingsOverlay != null) {
            dpadSettingsOverlay.b();
        }
    }

    public final void m() {
        DpadSettingsOverlay dpadSettingsOverlay;
        Drawable drawable;
        if (this.Q) {
            this.A.setChecked(true);
            this.O.setEnabled(false);
            this.L.setEnabled(true);
            this.M.setEnabled(true);
            if (this.R) {
                this.N.setEnabled(true);
            } else {
                this.N.setEnabled(false);
            }
            this.H.setEnabled(true);
            this.B.setEnabled(true);
            PointF pointF = this.K;
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            dpadSettingsOverlay = this.x;
            drawable = this.z;
        } else {
            this.A.setChecked(false);
            this.O.setEnabled(true);
            this.L.setEnabled(false);
            this.M.setEnabled(false);
            this.N.setEnabled(false);
            this.H.setEnabled(false);
            this.B.setEnabled(false);
            dpadSettingsOverlay = this.x;
            drawable = this.y;
        }
        Point point = this.J;
        dpadSettingsOverlay.a(drawable, point.x, point.y);
        this.x.postInvalidate();
    }

    public final void n() {
        ((Button) findViewById(R.id.analogStrokeMax)).setText(getString(R.string.sensorAnalogStrokeMax_button) + " : " + this.X);
    }

    public final void o() {
        ((Button) findViewById(R.id.analogStrokeMin)).setText(getString(R.string.sensorAnalogStrokeMin_button) + " : " + this.W);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        int intExtra;
        d.c.a.v0.g.a();
        super.onCreate(bundle);
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.q = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.Z = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.Z);
        }
        AppData appData = new AppData(this);
        this.r = appData;
        this.s = new UserPrefs(this, appData);
        Intent intent = getIntent();
        if (intent.hasExtra("EXTRA_PLAYER") && (intExtra = intent.getIntExtra("EXTRA_PLAYER", -1)) >= 0 && intExtra == this.s.P0) {
            this.t = true;
        }
        this.s.c(this.t);
        if (bundle != null) {
            this.Q = bundle.getBoolean("isAnalogDir");
            this.R = bundle.getBoolean("isAnalogOctagonal");
            this.T = bundle.getBoolean("isPitchEnabled");
            this.S = bundle.getBoolean("isRollEnabled");
            this.U = bundle.getFloat("angleTolerance");
            this.V = bundle.getFloat("angleDeadZone");
            this.Y = bundle.getInt("debounceTime");
            this.X = bundle.getFloat("analogStrokeMax");
            this.W = bundle.getFloat("analogStrokeMin");
            this.P = bundle.getBoolean("settingChanged");
        } else {
            if (this.s.U0.equals("analog")) {
                this.Q = true;
            } else {
                this.Q = false;
            }
            this.R = this.s.v();
            UserPrefs userPrefs = this.s;
            this.T = userPrefs.q1;
            this.S = userPrefs.p1;
            this.U = userPrefs.r1;
            this.V = userPrefs.s1;
            this.Y = userPrefs.t1;
            this.W = userPrefs.u1;
            this.X = userPrefs.v1;
            this.P = false;
        }
        setContentView(R.layout.sensor_settings_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        this.x = (DpadSettingsOverlay) findViewById(R.id.dpadOverlay);
        this.J = new Point();
        this.K = new PointF();
        getResources();
        this.y = c.h.e.a.c(this, R.drawable.ic_digital_ball);
        this.z = c.h.e.a.c(this, R.drawable.ic_analog_ball);
        this.I = findViewById(R.id.sensorDirView);
        this.A = (ToggleButton) findViewById(R.id.sensorDirMode);
        this.B = (ProgressBar) findViewById(R.id.analogStrength);
        this.D = (TextView) findViewById(R.id.textViewPitch);
        this.E = (TextView) findViewById(R.id.textViewRoll);
        CheckBox checkBox = (CheckBox) findViewById(R.id.selectLeftRight);
        this.G = checkBox;
        checkBox.setChecked(this.T);
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.selectUpDown);
        this.F = checkBox2;
        checkBox2.setChecked(this.S);
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.selectOctagonal);
        this.H = checkBox3;
        checkBox3.setChecked(this.R);
        TextView[] textViewArr = new TextView[3];
        this.C = textViewArr;
        textViewArr[0] = (TextView) findViewById(R.id.textView1);
        this.C[1] = (TextView) findViewById(R.id.textView2);
        this.C[2] = (TextView) findViewById(R.id.textView3);
        this.L = (Button) findViewById(R.id.analogStrokeMin);
        this.M = (Button) findViewById(R.id.analogStrokeMax);
        this.N = (Button) findViewById(R.id.angleToleranceSetting);
        this.O = (Button) findViewById(R.id.angleDeadZone);
        s();
        m();
        l();
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        this.v = sensorManager;
        if (sensorManager.getDefaultSensor(1) == null) {
            a0.a(this, "Acceleromenter not found.");
            finish();
        } else {
            d.c.a.l0.j jVar = new d.c.a.l0.j(this, this.v, this, this.Y, this.Q, this.R, true);
            this.u = jVar;
            jVar.a(true);
            k();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_gestures, menu);
        boolean z = this.q.f2598c;
        d.c.a.v0.g.b();
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            if (this.t) {
                String strA = d.a.a.a.a.a(new StringBuilder(), this.s.R0, "_SensorInputEnabled");
                switchCompat.setChecked(this.s.a(strA, true));
                switchCompat.setOnCheckedChangeListener(new f(switchCompat, strA));
            } else {
                switchCompat.setChecked(this.s.t());
                switchCompat.setOnCheckedChangeListener(new g(switchCompat));
            }
        } else {
            menu.removeItem(R.id.toggleSwitch);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        d.c.a.v0.g.a();
        k();
        Controller controller = this.Z;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case android.R.id.home:
                this.f.a();
                return true;
            case R.id.gesturesDefault /* 2131362133 */:
                this.U = 0.8f;
                this.V = 5.0f;
                this.Y = 4;
                this.W = 5.0f;
                this.X = 25.0f;
                this.S = false;
                this.T = true;
                d.c.a.l0.j jVar = this.u;
                jVar.u = true;
                jVar.e();
                d.c.a.l0.j jVar2 = this.u;
                jVar2.t = this.S;
                jVar2.e();
                this.u.b(this.U);
                this.u.a(this.V);
                this.u.a(this.Y);
                this.u.a(this.W, this.X);
                l();
                this.P = true;
                return true;
            case R.id.gesturesSave /* 2131362134 */:
                k();
                this.P = false;
                return true;
            default:
                return false;
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        d.c.a.v0.g.a();
        super.onPause();
        Controller controller = this.Z;
        if (controller != null) {
            controller.onPause();
        }
        d.c.a.l0.j jVar = this.u;
        if (jVar != null) {
            jVar.k.unregisterListener(jVar);
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        d.c.a.v0.g.a();
        super.onResume();
        Controller controller = this.Z;
        if (controller != null) {
            controller.onResume();
        }
        d.c.a.l0.j jVar = this.u;
        if (jVar != null) {
            jVar.d();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("isAnalogDir", this.Q);
        bundle.putBoolean("isAnalogOctagonal", this.R);
        bundle.putBoolean("isPitchEnabled", this.T);
        bundle.putBoolean("isRollEnabled", this.S);
        bundle.putFloat("angleTolerance", this.U);
        bundle.putFloat("angleDeadZone", this.V);
        bundle.putInt("debounceTime", this.Y);
        bundle.putFloat("analogStrokeMax", this.X);
        bundle.putFloat("analogStrokeMin", this.W);
        bundle.putBoolean("settingChanged", this.P);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStart() {
        d.c.a.v0.g.a();
        super.onStart();
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        d.c.a.v0.g.a();
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            int[] iArr = new int[2];
            this.I.getLocationInWindow(iArr);
            int width = (this.I.getWidth() / 2) + iArr[0];
            int height = this.I.getHeight() / 2;
            Point point = this.J;
            if (point != null) {
                point.x = width;
                point.y = height;
            }
            DpadSettingsOverlay dpadSettingsOverlay = this.x;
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
        ((Button) findViewById(R.id.angleDeadZone)).setText(getString(R.string.sensorAngleDeadZone_button) + " : " + this.V);
    }

    public final void q() {
        ((Button) findViewById(R.id.angleToleranceSetting)).setText(getString(R.string.sensorAngleTolerance_button) + " : " + Math.round(this.U * 100.0f) + "%");
    }

    public final void r() {
        ((Button) findViewById(R.id.debounceTime)).setText(getString(R.string.gesturesDebounceTime_button) + " : " + this.Y);
    }

    public final void s() {
        TextView textView;
        int i;
        if (this.Q) {
            textView = this.C[0];
            i = R.string.analogStrength;
        } else {
            textView = this.C[0];
            i = R.string.digitalDpad;
        }
        textView.setText(i);
        this.C[1].setText("");
        this.C[2].setText("");
    }
}
