package c.j.b;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import c.h.l.p;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final Interpolator v = new a();
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1137b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f1139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f1140e;
    public float[] f;
    public float[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public int k;
    public VelocityTracker l;
    public float m;
    public float n;
    public int o;
    public OverScroller p;
    public final c q;
    public View r;
    public boolean s;
    public final ViewGroup t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1138c = -1;
    public final Runnable u = new b();

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.c(0);
        }
    }

    public static abstract class c {
        public int a(View view) {
            return 0;
        }

        public abstract int a(View view, int i, int i2);

        public abstract void a(int i);

        public abstract void a(View view, float f, float f2);

        public void a(View view, int i) {
        }

        public abstract void a(View view, int i, int i2, int i3, int i4);

        public int b(View view) {
            return 0;
        }

        public abstract int b(View view, int i, int i2);

        public abstract boolean b(View view, int i);
    }

    public e(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.t = viewGroup;
        this.q = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f1137b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.p = new OverScroller(context, v);
    }

    public final float a(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f > 0.0f ? f3 : -f3;
        }
        return f;
    }

    public final int a(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    public View a(int i, int i2) {
        int childCount = this.t.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return null;
            }
            ViewGroup viewGroup = this.t;
            if (this.q == null) {
                throw null;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
    }

    public void a() {
        this.f1138c = -1;
        float[] fArr = this.f1139d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f1140e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.i, 0);
            Arrays.fill(this.j, 0);
            this.k = 0;
        }
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public final void a(float f, float f2) {
        this.s = true;
        this.q.a(this.r, f, f2);
        this.s = false;
        if (this.a == 1) {
            c(0);
        }
    }

    public final void a(float f, float f2, int i) {
        int i2 = a(f, f2, i, 1) ? 1 : 0;
        if (a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | i2;
            if (this.q == null) {
                throw null;
            }
        }
    }

    public final void a(int i) {
        if (this.f1139d != null) {
            int i2 = 1 << i;
            if ((this.k & i2) != 0) {
                this.f1139d[i] = 0.0f;
                this.f1140e[i] = 0.0f;
                this.f[i] = 0.0f;
                this.g[i] = 0.0f;
                this.h[i] = 0;
                this.i[i] = 0;
                this.j[i] = 0;
                this.k &= i2 ^ (-1);
            }
        }
    }

    public void a(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewA = a((int) x, (int) y);
            b(x, y, pointerId);
            b(viewA, pointerId);
            if ((this.h[pointerId] & 0) != 0 && this.q == null) {
                throw null;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (b(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f1139d[pointerId2];
                            float f2 = y2 - this.f1140e[pointerId2];
                            a(f, f2, pointerId2);
                            if (this.a != 1) {
                                View viewA2 = a((int) x2, (int) y2);
                                if (a(viewA2, f, f2) && b(viewA2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                } else {
                    if (!b(this.f1138c)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f1138c);
                    float x3 = motionEvent.getX(iFindPointerIndex);
                    float y3 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f;
                    int i3 = this.f1138c;
                    int i4 = (int) (x3 - fArr[i3]);
                    int i5 = (int) (y3 - this.g[i3]);
                    int left = this.r.getLeft() + i4;
                    int top = this.r.getTop() + i5;
                    int left2 = this.r.getLeft();
                    int top2 = this.r.getTop();
                    if (i4 != 0) {
                        left = this.q.a(this.r, left, i4);
                        p.d(this.r, left - left2);
                    }
                    int i6 = left;
                    if (i5 != 0) {
                        top = this.q.b(this.r, top, i5);
                        p.e(this.r, top - top2);
                    }
                    int i7 = top;
                    if (i4 != 0 || i5 != 0) {
                        this.q.a(this.r, i6, i7, i6 - left2, i7 - top2);
                    }
                }
                b(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    if (this.a == 1 && pointerId3 == this.f1138c) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i2 >= pointerCount2) {
                                i = -1;
                                break;
                            }
                            int pointerId4 = motionEvent.getPointerId(i2);
                            if (pointerId4 != this.f1138c) {
                                View viewA3 = a((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.r;
                                if (viewA3 == view && b(view, pointerId4)) {
                                    i = this.f1138c;
                                    break;
                                }
                            }
                            i2++;
                        }
                        if (i == -1) {
                            b();
                        }
                    }
                    a(pointerId3);
                    return;
                }
                int pointerId5 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                b(x4, y4, pointerId5);
                if (this.a == 0) {
                    b(a((int) x4, (int) y4), pointerId5);
                    if ((this.h[pointerId5] & 0) != 0 && this.q == null) {
                        throw null;
                    }
                    return;
                }
                int i8 = (int) x4;
                int i9 = (int) y4;
                View view2 = this.r;
                if (view2 != null && i8 >= view2.getLeft() && i8 < view2.getRight() && i9 >= view2.getTop() && i9 < view2.getBottom()) {
                    i2 = 1;
                }
                if (i2 != 0) {
                    b(this.r, pointerId5);
                    return;
                }
                return;
            }
            if (this.a == 1) {
                a(0.0f, 0.0f);
            }
        } else if (this.a == 1) {
            b();
        }
        a();
    }

    public void a(View view, int i) {
        if (view.getParent() != this.t) {
            StringBuilder sbA = d.a.a.a.a.a("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sbA.append(this.t);
            sbA.append(")");
            throw new IllegalArgumentException(sbA.toString());
        }
        this.r = view;
        this.f1138c = i;
        this.q.a(view, i);
        c(1);
    }

    public final boolean a(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (0 & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f1137b;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || this.q != null) {
            return (this.i[i] & i2) == 0 && fAbs > ((float) this.f1137b);
        }
        throw null;
    }

    public final boolean a(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.r.getLeft();
        int top = this.r.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.p.abortAnimation();
            c(0);
            return false;
        }
        View view = this.r;
        int iA = a(i3, (int) this.n, (int) this.m);
        int iA2 = a(i4, (int) this.n, (int) this.m);
        int iAbs = Math.abs(i5);
        int iAbs2 = Math.abs(i6);
        int iAbs3 = Math.abs(iA);
        int iAbs4 = Math.abs(iA2);
        int i7 = iAbs3 + iAbs4;
        int i8 = iAbs + iAbs2;
        if (iA != 0) {
            f = iAbs3;
            f2 = i7;
        } else {
            f = iAbs;
            f2 = i8;
        }
        float f5 = f / f2;
        if (iA2 != 0) {
            f3 = iAbs4;
            f4 = i7;
        } else {
            f3 = iAbs2;
            f4 = i8;
        }
        int iB = b(i5, iA, this.q.a(view));
        this.p.startScroll(left, top, i5, i6, (int) ((b(i6, iA2, this.q.b(view)) * (f3 / f4)) + (iB * f5)));
        c(2);
        return true;
    }

    public final boolean a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.q.a(view) > 0;
        boolean z2 = this.q.b(view) > 0;
        if (z && z2) {
            float f3 = (f2 * f2) + (f * f);
            int i = this.f1137b;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.f1137b);
        }
        return z2 && Math.abs(f2) > ((float) this.f1137b);
    }

    public boolean a(boolean z) {
        if (this.a == 2) {
            boolean zComputeScrollOffset = this.p.computeScrollOffset();
            int currX = this.p.getCurrX();
            int currY = this.p.getCurrY();
            int left = currX - this.r.getLeft();
            int top = currY - this.r.getTop();
            if (left != 0) {
                p.d(this.r, left);
            }
            if (top != 0) {
                p.e(this.r, top);
            }
            if (left != 0 || top != 0) {
                this.q.a(this.r, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.p.getFinalX() && currY == this.p.getFinalY()) {
                this.p.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.t.post(this.u);
                } else {
                    c(0);
                }
            }
        }
        return this.a == 2;
    }

    public final int b(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.t.getWidth();
        float f = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * f) + f;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    public final void b() {
        this.l.computeCurrentVelocity(1000, this.m);
        a(a(this.l.getXVelocity(this.f1138c), this.n, this.m), a(this.l.getYVelocity(this.f1138c), this.n, this.m));
    }

    public final void b(float f, float f2, int i) {
        float[] fArr = this.f1139d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f1139d;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f1140e;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.g;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f1139d = fArr2;
            this.f1140e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
        float[] fArr10 = this.f1139d;
        this.f[i] = f;
        fArr10[i] = f;
        float[] fArr11 = this.f1140e;
        this.g[i] = f2;
        fArr11[i] = f2;
        int[] iArr7 = this.h;
        int i3 = (int) f;
        int i4 = (int) f2;
        int i5 = i3 < this.t.getLeft() + this.o ? 1 : 0;
        if (i4 < this.t.getTop() + this.o) {
            i5 |= 4;
        }
        if (i3 > this.t.getRight() - this.o) {
            i5 |= 2;
        }
        if (i4 > this.t.getBottom() - this.o) {
            i5 |= 8;
        }
        iArr7[i] = i5;
        this.k |= 1 << i;
    }

    public final void b(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (b(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f[pointerId] = x;
                this.g[pointerId] = y;
            }
        }
    }

    public final boolean b(int i) {
        if ((this.k & (1 << i)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public boolean b(int i, int i2) {
        if (this.s) {
            return a(i, i2, (int) this.l.getXVelocity(this.f1138c), (int) this.l.getYVelocity(this.f1138c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean b(View view, int i) {
        if (view == this.r && this.f1138c == i) {
            return true;
        }
        if (view == null || !this.q.b(view, i)) {
            return false;
        }
        this.f1138c = i;
        a(view, i);
        return true;
    }

    public void c(int i) {
        this.t.removeCallbacks(this.u);
        if (this.a != i) {
            this.a = i;
            this.q.a(i);
            if (this.a == 0) {
                this.r = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    public boolean c(MotionEvent motionEvent) {
        View viewA;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            b(x, y, pointerId);
            View viewA2 = a((int) x, (int) y);
            if (viewA2 == this.r && this.a == 2) {
                b(viewA2, pointerId);
            }
            if ((this.h[pointerId] & 0) != 0 && this.q == null) {
                throw null;
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                b(x2, y2, pointerId2);
                int i = this.a;
                if (i == 0) {
                    if ((this.h[pointerId2] & 0) != 0 && this.q == null) {
                        throw null;
                    }
                } else if (i == 2 && (viewA = a((int) x2, (int) y2)) == this.r) {
                    b(viewA, pointerId2);
                }
            } else if (actionMasked == 6) {
                a(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f1139d != null && this.f1140e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 0; i2 < pointerCount; i2++) {
                int pointerId3 = motionEvent.getPointerId(i2);
                if (b(pointerId3)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f1139d[pointerId3];
                    float f2 = y3 - this.f1140e[pointerId3];
                    View viewA3 = a((int) x3, (int) y3);
                    boolean z = viewA3 != null && a(viewA3, f, f2);
                    if (!z) {
                        a(f, f2, pointerId3);
                        if (this.a != 1) {
                            break;
                        }
                    } else {
                        int left = viewA3.getLeft();
                        int i3 = (int) f;
                        int iA = this.q.a(viewA3, left + i3, i3);
                        int top = viewA3.getTop();
                        int i4 = (int) f2;
                        int iB = this.q.b(viewA3, top + i4, i4);
                        int iA2 = this.q.a(viewA3);
                        int iB2 = this.q.b(viewA3);
                        if ((iA2 == 0 || (iA2 > 0 && iA == left)) && (iB2 == 0 || (iB2 > 0 && iB == top))) {
                            break;
                        }
                        a(f, f2, pointerId3);
                        if (this.a != 1 || (z && b(viewA3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            b(motionEvent);
        }
        return this.a == 1;
    }
}
