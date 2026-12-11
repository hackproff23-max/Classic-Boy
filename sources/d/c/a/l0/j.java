package d.c.a.l0;

import android.content.Context;
import android.graphics.PointF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.Display;
import android.view.WindowManager;
import com.portableandroid.classicboy.EmuFunctionJni;
import d.c.a.v0.q1;

/* JADX INFO: loaded from: classes.dex */
public class j extends d.c.a.l0.a implements SensorEventListener {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public WindowManager i;
    public Display j;
    public final SensorManager k;
    public final boolean l;
    public final a m;
    public boolean n;
    public boolean o;
    public float q;
    public float r;
    public float s;
    public int z;
    public PointF p = new PointF();
    public boolean t = false;
    public boolean u = false;
    public float v = 0.8f;
    public float w = 5.0f;
    public float x = 5.0f;
    public float y = 25.0f;
    public d.c.a.v0.l[] E = new d.c.a.v0.l[3];

    public interface a {
        void a(float f, float f2, float f3, float f4);

        void a(boolean[] zArr, float f, float f2);
    }

    public j(Context context, SensorManager sensorManager, a aVar, int i, boolean z, boolean z2, boolean z3) {
        this.o = false;
        this.z = 4;
        this.F = false;
        this.k = sensorManager;
        this.n = z;
        this.m = aVar;
        this.l = z3;
        i = i < 1 ? 1 : i;
        this.z = i;
        this.E[0] = new d.c.a.v0.l(i);
        this.E[1] = new d.c.a.v0.l(i);
        this.E[2] = new d.c.a.v0.l(i);
        this.o = z2;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.i = windowManager;
        this.j = windowManager.getDefaultDisplay();
        this.F = false;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = false;
    }

    public float a(float f) {
        float f2 = this.w;
        this.w = f;
        e();
        return f2;
    }

    public int a(int i) {
        int i2 = this.z;
        this.z = i;
        this.E[0] = new d.c.a.v0.l(i);
        this.E[1] = new d.c.a.v0.l(this.z);
        this.E[2] = new d.c.a.v0.l(this.z);
        e();
        return i2;
    }

    public void a(float f, float f2) {
        this.y = f2;
        this.x = f;
        e();
    }

    public void a(boolean z) {
        if (!this.l && EmuFunctionJni.CB3C80AD49C4FD7AF0A00E9A34BD844E26() == 0) {
            z = false;
        }
        this.F = z;
        if (this.F) {
            e();
            d();
        } else {
            this.k.unregisterListener(this);
            e();
        }
    }

    public float b(float f) {
        float f2 = this.v;
        if (f2 >= 0.0f && f2 <= 1.0f) {
            this.v = f;
            e();
        }
        return f2;
    }

    public void c() {
        d.c.a.l0.a.c cVar;
        int i = 0;
        while (true) {
            cVar = this.f2401b;
            boolean[] zArr = cVar.a;
            if (i >= zArr.length) {
                break;
            }
            zArr[i] = false;
            i++;
        }
        this.q = 0.0f;
        PointF pointF = this.p;
        cVar.f2409b = 0.0f;
        pointF.x = 0.0f;
        cVar.f2410c = 0.0f;
        pointF.y = 0.0f;
        cVar.f2412e = 0.0f;
        cVar.f2411d = 0.0f;
        cVar.g = 0.0f;
        cVar.f = 0.0f;
        cVar.h = 0;
        if (!this.l) {
            a(this.u, this.t, this.n);
        }
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = false;
    }

    public void d() {
        if (this.F) {
            SensorManager sensorManager = this.k;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), 1);
        }
    }

    public final void e() {
        this.E[0].a();
        this.E[1].a();
        this.E[2].a();
        c();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Code duplicated, block: B:48:0x015b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0166  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0173  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177  */
    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f;
        float f2;
        float f3;
        float f4;
        int rotation = this.j.getRotation();
        if (rotation == 0) {
            float[] fArr = sensorEvent.values;
            f = fArr[0];
            f2 = fArr[1];
        } else if (rotation != 1) {
            if (rotation == 2) {
                float[] fArr2 = sensorEvent.values;
                f = -fArr2[0];
                f4 = fArr2[1];
            } else if (rotation != 3) {
                f2 = 0.0f;
                f = 0.0f;
            } else {
                float[] fArr3 = sensorEvent.values;
                f = fArr3[1];
                f4 = fArr3[0];
            }
            f2 = -f4;
        } else {
            float[] fArr4 = sensorEvent.values;
            f = -fArr4[1];
            f2 = fArr4[0];
        }
        float fA = this.E[0].a(f);
        float fA2 = this.E[1].a(f2);
        float fA3 = this.E[2].a(sensorEvent.values[2]);
        float fAtan2 = (float) ((Math.atan2(fA2, fA3) * 180.0d) / 3.141592653589793d);
        this.s = fAtan2;
        float fAtan3 = (float) ((Math.atan2(fA, Math.sqrt((fA3 * fA3) + (fA2 * fA2))) * 180.0d) / 3.141592653589793d);
        this.r = fAtan3;
        if (!this.u) {
            fAtan3 = 0.0f;
        }
        if (!this.t) {
            fAtan2 = 0.0f;
        }
        if (this.n) {
            float fSqrt = (float) Math.sqrt((fAtan3 * fAtan3) + (fAtan2 * fAtan2));
            if (fSqrt > this.x) {
                this.A = false;
                if (this.o) {
                    float fAbs = Math.abs(fAtan2);
                    float fAbs2 = Math.abs(fAtan3);
                    double dAbs = Math.abs(fAbs - fAbs2) / fSqrt;
                    double d2 = this.v;
                    Double.isNaN(d2);
                    if (dAbs < d2 * 0.5d) {
                        fAtan2 = (fAbs / fAtan2) * fSqrt;
                        fAtan3 = (fAbs2 / fAtan3) * fSqrt;
                    } else if (fAbs > fAbs2) {
                        fAtan2 = (fAbs / fAtan2) * fSqrt;
                        fAtan3 = 0.0f;
                    } else {
                        fAtan3 = (fAbs2 / fAtan3) * fSqrt;
                        fAtan2 = 0.0f;
                    }
                }
                float f5 = this.x;
                float fFloatValue = ((Float) q1.a(Float.valueOf((fSqrt - f5) / (this.y - f5)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                this.q = fFloatValue;
                PointF pointF = this.p;
                d.c.a.l0.a.c cVar = this.f2401b;
                float f6 = -fFloatValue;
                float f7 = (fAtan3 * f6) / fSqrt;
                cVar.f2409b = f7;
                pointF.x = f7;
                float f8 = (f6 * fAtan2) / fSqrt;
                cVar.f2410c = f8;
                pointF.y = f8;
            } else if (!this.A) {
                this.q = 0.0f;
                PointF pointF2 = this.p;
                d.c.a.l0.a.c cVar2 = this.f2401b;
                cVar2.f2409b = 0.0f;
                pointF2.x = 0.0f;
                cVar2.f2410c = 0.0f;
                pointF2.y = 0.0f;
                this.A = true;
                this.D = true;
            }
        } else {
            float f9 = this.w;
            if (fAtan3 > f9) {
                boolean[] zArr = this.f2401b.a;
                zArr[2] = true;
                zArr[3] = false;
            } else {
                if (fAtan3 < (-f9)) {
                    boolean[] zArr2 = this.f2401b.a;
                    zArr2[2] = false;
                    zArr2[3] = true;
                } else if (!this.B) {
                    boolean[] zArr3 = this.f2401b.a;
                    zArr3[2] = false;
                    zArr3[3] = false;
                    this.B = true;
                    this.D = true;
                }
                f3 = this.w;
                if (fAtan2 < (-f3)) {
                    boolean[] zArr4 = this.f2401b.a;
                    zArr4[0] = true;
                    zArr4[1] = false;
                } else if (fAtan2 > f3) {
                    boolean[] zArr5 = this.f2401b.a;
                    zArr5[0] = false;
                    zArr5[1] = true;
                } else if (!this.C) {
                    boolean[] zArr6 = this.f2401b.a;
                    zArr6[0] = false;
                    zArr6[1] = false;
                    this.C = true;
                    this.D = true;
                }
                this.C = false;
            }
            this.B = false;
            f3 = this.w;
            if (fAtan2 < (-f3)) {
                boolean[] zArr7 = this.f2401b.a;
                zArr7[0] = true;
                zArr7[1] = false;
            } else if (fAtan2 > f3) {
                boolean[] zArr8 = this.f2401b.a;
                zArr8[0] = false;
                zArr8[1] = true;
            } else if (!this.C) {
                boolean[] zArr9 = this.f2401b.a;
                zArr9[0] = false;
                zArr9[1] = false;
                this.C = true;
                this.D = true;
            }
            this.C = false;
        }
        a aVar = this.m;
        if (aVar != null) {
            if (this.n) {
                d.c.a.l0.a.c cVar3 = this.f2401b;
                aVar.a(cVar3.f2409b, cVar3.f2410c, this.r, this.s);
            } else {
                aVar.a(this.f2401b.a, this.r, this.s);
            }
        }
        if (this.l || !this.F) {
            if (this.F) {
                return;
            }
            c();
        } else {
            if (this.A && this.B && this.C && !this.D) {
                return;
            }
            a(this.u, this.t, this.n);
        }
    }
}
