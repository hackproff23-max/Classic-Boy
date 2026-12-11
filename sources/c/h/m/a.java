package c.h.m;

import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;
import c.h.l.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f1114e;
    public int h;
    public int i;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0030a f1111b = new C0030a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f1112c = new AccelerateInterpolator();
    public float[] f = {0.0f, 0.0f};
    public float[] g = {Float.MAX_VALUE, Float.MAX_VALUE};
    public float[] j = {0.0f, 0.0f};
    public float[] k = {0.0f, 0.0f};
    public float[] l = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: c.h.m.a$a, reason: collision with other inner class name */
    public static class C0030a {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1117d;
        public float j;
        public int k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1118e = Long.MIN_VALUE;
        public long i = -1;
        public long f = 0;
        public int g = 0;
        public int h = 0;

        public final float a(long j) {
            if (j < this.f1118e) {
                return 0.0f;
            }
            long j2 = this.i;
            if (j2 < 0 || j < j2) {
                return a.a((j - this.f1118e) / this.a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.j;
            return (a.a(j3 / this.k, 0.0f, 1.0f) * f) + (1.0f - f);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View childAt;
            a aVar = a.this;
            if (aVar.p) {
                if (aVar.n) {
                    aVar.n = false;
                    C0030a c0030a = aVar.f1111b;
                    if (c0030a == null) {
                        throw null;
                    }
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0030a.f1118e = jCurrentAnimationTimeMillis;
                    c0030a.i = -1L;
                    c0030a.f = jCurrentAnimationTimeMillis;
                    c0030a.j = 0.5f;
                    c0030a.g = 0;
                    c0030a.h = 0;
                }
                C0030a c0030a2 = a.this.f1111b;
                if ((c0030a2.i > 0 && AnimationUtils.currentAnimationTimeMillis() > c0030a2.i + ((long) c0030a2.k)) || !a.this.b()) {
                    a.this.p = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.o) {
                    aVar2.o = false;
                    if (aVar2 == null) {
                        throw null;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    aVar2.f1113d.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0030a2.f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0030a2.a(jCurrentAnimationTimeMillis2);
                long j = jCurrentAnimationTimeMillis2 - c0030a2.f;
                c0030a2.f = jCurrentAnimationTimeMillis2;
                float f = j * ((fA * 4.0f) + ((-4.0f) * fA * fA));
                c0030a2.g = (int) (c0030a2.f1116c * f);
                int i = (int) (f * c0030a2.f1117d);
                c0030a2.h = i;
                ListView listView = ((c) a.this).s;
                if (Build.VERSION.SDK_INT >= 19) {
                    listView.scrollListBy(i);
                } else {
                    int firstVisiblePosition = listView.getFirstVisiblePosition();
                    if (firstVisiblePosition != -1 && (childAt = listView.getChildAt(0)) != null) {
                        listView.setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i);
                    }
                }
                p.a(a.this.f1113d, this);
            }
        }
    }

    public a(View view) {
        this.f1113d = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.l;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.k;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        this.h = 1;
        float[] fArr3 = this.g;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.j;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.i = r;
        C0030a c0030a = this.f1111b;
        c0030a.a = 500;
        c0030a.f1115b = 500;
    }

    public static float a(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    public final float a(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.h;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.p && this.h == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    public final float a(int i, float f, float f2, float f3) {
        float fA;
        float interpolation;
        float fA2 = a(this.f[i] * f2, 0.0f, this.g[i]);
        float fA3 = a(f2 - f, fA2) - a(f, fA2);
        if (fA3 >= 0.0f) {
            if (fA3 > 0.0f) {
                interpolation = this.f1112c.getInterpolation(fA3);
            } else {
                fA = 0.0f;
            }
            if (fA == 0.0f) {
                return 0.0f;
            }
            float f4 = this.j[i];
            float f5 = this.k[i];
            float f6 = this.l[i];
            float f7 = f4 * f3;
            return fA > 0.0f ? a(fA * f7, f5, f6) : -a((-fA) * f7, f5, f6);
        }
        interpolation = -this.f1112c.getInterpolation(-fA3);
        fA = a(interpolation, -1.0f, 1.0f);
        if (fA == 0.0f) {
            return 0.0f;
        }
        float f8 = this.j[i];
        float f9 = this.k[i];
        float f10 = this.l[i];
        float f11 = f8 * f3;
        if (fA > 0.0f) {
        }
    }

    public final void a() {
        int i = 0;
        if (this.n) {
            this.p = false;
            return;
        }
        C0030a c0030a = this.f1111b;
        if (c0030a == null) {
            throw null;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - c0030a.f1118e);
        int i3 = c0030a.f1115b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c0030a.k = i;
        c0030a.j = c0030a.a(jCurrentAnimationTimeMillis);
        c0030a.i = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public boolean b() {
        boolean z;
        C0030a c0030a = this.f1111b;
        float f = c0030a.f1117d;
        int iAbs = (int) (f / Math.abs(f));
        float f2 = c0030a.f1116c;
        if (iAbs != 0) {
            ListView listView = ((c) this).s;
            int count = listView.getCount();
            if (count == 0) {
                z = false;
            } else {
                int childCount = listView.getChildCount();
                int firstVisiblePosition = listView.getFirstVisiblePosition();
                int i = firstVisiblePosition + childCount;
                if (iAbs <= 0 ? iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) : i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (!this.q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                a();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    a();
                }
            }
            return false;
        }
        this.o = true;
        this.m = false;
        float fA = a(0, motionEvent.getX(), view.getWidth(), this.f1113d.getWidth());
        float fA2 = a(1, motionEvent.getY(), view.getHeight(), this.f1113d.getHeight());
        C0030a c0030a = this.f1111b;
        c0030a.f1116c = fA;
        c0030a.f1117d = fA2;
        if (!this.p && b()) {
            if (this.f1114e == null) {
                this.f1114e = new b();
            }
            this.p = true;
            this.n = true;
            if (this.m || (i = this.i) <= 0) {
                this.f1114e.run();
            } else {
                p.a(this.f1113d, this.f1114e, i);
            }
            this.m = true;
        }
        return false;
    }
}
