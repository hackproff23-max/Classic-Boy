package d.c.a.l0.n;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import com.portableandroid.classicboy.EmuFunctionJni;
import d.c.a.v0.l;
import d.c.a.v0.q1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends g {
    public int A;
    public int B;
    public final Rect C;
    public final Rect D;
    public final Context E;
    public l[] F;
    public int G;
    public boolean H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2442e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public float j;
    public float k;
    public final float l;
    public int m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public final int[] t;
    public final int[] u;
    public final long[] v;
    public final boolean[] w;
    public final int[] x;
    public PointF y;
    public float z;

    public b(Context context, Rect rect, Rect rect2, String str, boolean z, boolean z2, boolean z3) {
        a(str == null ? "0:4,1:3,2:2,3:1,6:9,7:10,8:11,9:12,10:13,11:14,12:15,13:16,16:6,17:7,18:5,19:8" : str);
        this.f2439b = false;
        this.f2440c = false;
        this.f2441d = true;
        this.f2442e = 0.8f;
        this.h = 4;
        this.i = false;
        this.l = (float) Math.cos(0.7853981633974483d);
        this.m = -1;
        this.t = new int[256];
        this.u = new int[256];
        this.v = new long[256];
        this.w = new boolean[256];
        this.x = new int[256];
        this.y = new PointF();
        this.A = -1;
        this.B = 0;
        this.C = new Rect();
        this.D = new Rect();
        this.G = 0;
        this.H = true;
        this.E = context;
        if (rect != null) {
            Rect rect3 = this.C;
            rect3.left = rect.left;
            rect3.top = rect.top;
            rect3.right = rect.right;
            rect3.bottom = rect.bottom;
        }
        if (rect2 != null) {
            Rect rect4 = this.D;
            rect4.left = rect2.left;
            rect4.top = rect2.top;
            rect4.right = rect2.right;
            rect4.bottom = rect2.bottom;
        }
        for (int i = 0; i < 256; i++) {
            this.t[i] = -1;
            this.u[i] = -1;
            this.v[i] = 0;
            this.w[i] = false;
            this.x[i] = -1;
        }
        this.m = -1;
        this.n = 0.0f;
        double d2 = this.f2442e;
        Double.isNaN(d2);
        this.o = (float) Math.tan(d2 * 0.39269908169872414d);
        double d3 = 1.0f - this.f2442e;
        Double.isNaN(d3);
        this.p = (float) Math.tan((d3 * 0.39269908169872414d) + 0.39269908169872414d);
        double d4 = this.f2442e;
        Double.isNaN(d4);
        this.q = (float) Math.tan((d4 * 0.39269908169872414d) + 0.7853981633974483d);
        double d5 = 1.0f - this.f2442e;
        Double.isNaN(d5);
        this.r = (float) Math.tan((d5 * 0.39269908169872414d) + 1.1780972450961724d);
        this.f2439b = z;
        this.f2440c = z2;
        this.f2441d = z3;
        this.g = q1.a(this.E, 1);
        this.f = q1.a(this.E, 4);
        this.k = q1.a(this.E, 4);
        this.j = q1.a(this.E, 10);
        l[] lVarArr = new l[2];
        this.F = lVarArr;
        lVarArr[0] = new l(this.h);
        this.F[1] = new l(this.h);
        this.H = true;
    }

    public float a(float f) {
        float f2 = this.f2442e;
        if (f2 >= 0.0f && f2 <= 1.0f) {
            this.f2442e = f;
            d();
        }
        return f2;
    }

    public final int a(float f, float f2, boolean z) {
        if (Math.abs(f) <= this.g) {
            return f2 < 0.0f ? 4 : 3;
        }
        if (Math.abs(f2) <= this.g) {
            return f < 0.0f ? 2 : 1;
        }
        try {
            float fAbs = Math.abs(f2) / Math.abs(f);
            float fAbs2 = Math.abs(f2);
            this.s = fAbs2;
            if (fAbs2 < this.r) {
                return -1;
            }
            if (f <= 0.0f || f2 >= 0.0f) {
                if (f >= 0.0f || f2 >= 0.0f) {
                    if (f >= 0.0f || f2 <= 0.0f) {
                        if (fAbs >= this.n && fAbs < this.o) {
                            return 1;
                        }
                        if (z && fAbs >= this.p && fAbs < this.q) {
                            return 7;
                        }
                        if (fAbs >= this.r && fAbs < this.s) {
                            return 3;
                        }
                    } else {
                        if (fAbs >= this.n && fAbs < this.o) {
                            return 2;
                        }
                        if (z && fAbs >= this.p && fAbs < this.q) {
                            return 5;
                        }
                        if (fAbs >= this.r && fAbs < this.s) {
                            return 3;
                        }
                    }
                } else {
                    if (fAbs >= this.n && fAbs < this.o) {
                        return 2;
                    }
                    if (z && fAbs >= this.p && fAbs < this.q) {
                        return 8;
                    }
                    if (fAbs >= this.r && fAbs < this.s) {
                        return 4;
                    }
                }
            } else {
                if (fAbs >= this.n && fAbs < this.o) {
                    return 1;
                }
                if (z && fAbs >= this.p && fAbs < this.q) {
                    return 6;
                }
                if (fAbs >= this.r && fAbs < this.s) {
                    return 4;
                }
            }
            return -1;
        } catch (Exception unused) {
        }
    }

    public int a(int i) {
        int i2 = this.h;
        this.h = i;
        this.F[0] = new l(i);
        this.F[1] = new l(this.h);
        d();
        return i2;
    }

    public void a(int i, int i2) {
        this.j = q1.a(this.E, i2);
        this.k = q1.a(this.E, i);
        d();
    }

    public void a(Rect rect) {
        if (rect != null) {
            Rect rect2 = this.D;
            rect2.left = rect.left;
            rect2.top = rect.top;
            rect2.right = rect.right;
            rect2.bottom = rect.bottom;
        } else {
            this.D.setEmpty();
        }
        d();
    }

    public void a(boolean z) {
        if (EmuFunctionJni.CB22CC01A4A74B0E64C8A6259B2219665F() == 0) {
            z = false;
        }
        this.H = z;
        d();
    }

    public int b(int i) {
        int iB = q1.b(this.E, this.f);
        this.f = q1.a(this.E, i);
        d();
        return iB;
    }

    public ArrayList<Integer> b() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.a.size(); i++) {
            arrayList.add(Integer.valueOf(this.a.get(this.a.keyAt(i))));
        }
        return arrayList;
    }

    public void b(Rect rect) {
        if (rect != null) {
            Rect rect2 = this.C;
            rect2.left = rect.left;
            rect2.top = rect.top;
            rect2.right = rect.right;
            rect2.bottom = rect.bottom;
        } else {
            this.C.setEmpty();
        }
        d();
    }

    public boolean c() {
        return this.f2439b;
    }

    public final void d() {
        for (int i = 0; i < 256; i++) {
            this.t[i] = -1;
            this.u[i] = -1;
            this.v[i] = 0;
            this.w[i] = false;
            this.x[i] = -1;
        }
        this.n = 0.0f;
        double d2 = this.f2442e;
        Double.isNaN(d2);
        this.o = (float) Math.tan(d2 * 0.39269908169872414d);
        double d3 = 1.0f - this.f2442e;
        Double.isNaN(d3);
        this.p = (float) Math.tan((d3 * 0.39269908169872414d) + 0.39269908169872414d);
        double d4 = this.f2442e;
        Double.isNaN(d4);
        this.q = (float) Math.tan((d4 * 0.39269908169872414d) + 0.7853981633974483d);
        double d5 = 1.0f - this.f2442e;
        Double.isNaN(d5);
        this.r = (float) Math.tan((d5 * 0.39269908169872414d) + 1.1780972450961724d);
        this.m = -1;
        this.F[0].a();
        this.F[1].a();
    }
}
