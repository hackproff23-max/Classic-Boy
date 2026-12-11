package d.c.a.l0.n;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import d.c.a.v0.l1;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l1 f2448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l1 f2449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2451e;
    public float f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Point j;

    public h(String str, l1 l1Var, l1 l1Var2) {
        this.f2450d = 255;
        this.f2451e = 1.0f;
        this.f = 1.0f;
        this.j = new Point();
        this.a = str;
        this.f2448b = l1Var;
        this.f2449c = l1Var2;
        l1Var.a(255);
        this.f2449c.a(0);
    }

    public h(String str, l1 l1Var, l1 l1Var2, float f, float f2) {
        this.f2450d = 255;
        this.f2451e = 1.0f;
        this.f = 1.0f;
        this.j = new Point();
        this.a = str;
        this.f2448b = l1Var;
        this.f2449c = l1Var2;
        this.h = false;
        l1Var.a(255);
        this.f2449c.a(0);
        this.f = f;
        this.f2451e = f2;
        this.i = false;
    }

    public PointF a() {
        l1 l1Var = this.f2448b;
        if (l1Var == null) {
            throw null;
        }
        PointF pointF = new PointF();
        float f = l1Var.h;
        double d2 = l1Var.f2722c;
        double d3 = l1Var.g;
        Double.isNaN(d2);
        Double.isNaN(d2);
        pointF.x = f + ((float) ((d2 * d3) / 2.0d));
        float f2 = l1Var.i;
        double d4 = l1Var.f2723d;
        Double.isNaN(d4);
        Double.isNaN(d4);
        pointF.y = f2 + ((float) ((d4 * d3) / 2.0d));
        return pointF;
    }

    public void a(float f, int i, int i2) {
        this.f2451e = f;
        Point pointA = this.f2448b.a();
        this.f2448b.a(this.f * f);
        this.f2449c.a(f * this.f);
        this.f2448b.a(pointA.x, pointA.y, i, i2);
        Point pointA2 = this.f2448b.a();
        this.f2449c.a(pointA2.x, pointA2.y);
    }

    public void a(int i) {
        if (this.f2450d != i) {
            this.f2450d = i;
            BitmapDrawable bitmapDrawable = this.f2448b.f2721b;
            if (bitmapDrawable != null) {
                bitmapDrawable.setAlpha(i);
            }
        }
    }

    public void a(Canvas canvas) {
        l1 l1Var;
        int i;
        BitmapDrawable bitmapDrawable = this.f2448b.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.draw(canvas);
        }
        if (this.h) {
            l1Var = this.f2449c;
            i = this.f2450d;
        } else {
            l1Var = this.f2449c;
            i = 0;
        }
        l1Var.a(i);
        BitmapDrawable bitmapDrawable2 = this.f2449c.f2721b;
        if (bitmapDrawable2 != null) {
            bitmapDrawable2.draw(canvas);
        }
    }

    public void a(l1 l1Var) {
        int i = l1Var.k;
        if (i == 0 || this.f2448b.k != i) {
            l1 l1Var2 = this.f2448b;
            if (l1Var2 == null) {
                throw null;
            }
            Point point = new Point();
            point.x = l1Var2.h;
            point.y = l1Var2.i;
            Rect rect = this.f2448b.j;
            l1Var.g = this.f2451e * this.f;
            l1Var.a(this.f2450d);
            int i2 = point.x;
            int i3 = point.y;
            l1Var.h = i2;
            l1Var.i = i3;
            l1Var.a(rect);
            this.f2448b.b();
            this.f2448b = l1Var;
        }
    }

    public boolean a(int i, int i2) {
        if (this.g) {
            return false;
        }
        return this.f2448b.j.contains(i, i2);
    }
}
