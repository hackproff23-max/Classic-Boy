package d.b.a.b.n;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import c.h.l.p;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f2132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OverScroller f2133e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public VelocityTracker j;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CoordinatorLayout f2134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f2135c;

        public a(CoordinatorLayout coordinatorLayout, V v) {
            this.f2134b = coordinatorLayout;
            this.f2135c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f2135c == null || (overScroller = c.this.f2133e) == null) {
                return;
            }
            if (overScroller.computeScrollOffset()) {
                c cVar = c.this;
                cVar.c(this.f2134b, this.f2135c, cVar.f2133e.getCurrY());
                p.a(this.f2135c, this);
                return;
            }
            c cVar2 = c.this;
            CoordinatorLayout coordinatorLayout = this.f2134b;
            V v = this.f2135c;
            AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) cVar2;
            if (baseBehavior == null) {
                throw null;
            }
            AppBarLayout appBarLayout = (AppBarLayout) v;
            baseBehavior.a(coordinatorLayout, appBarLayout);
            if (appBarLayout.j) {
                appBarLayout.a(appBarLayout.a(baseBehavior.a(coordinatorLayout)));
            }
        }
    }

    public c() {
        this.g = -1;
        this.i = -1;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = -1;
        this.i = -1;
    }

    public final int a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return b(coordinatorLayout, v, c() - i, i2, i3);
    }

    public abstract boolean a(V v);

    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int iFindPointerIndex;
        if (this.i < 0) {
            this.i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 2 && this.f) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f = false;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (a(v) && coordinatorLayout.a(v, x, y)) {
                this.h = y;
                this.g = motionEvent.getPointerId(0);
                if (this.j == null) {
                    this.j = VelocityTracker.obtain();
                }
            }
        } else if (actionMasked == 1) {
            this.f = false;
            this.g = -1;
            velocityTracker = this.j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.j = null;
            }
        } else if (actionMasked == 2) {
            int i = this.g;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.h) > this.i) {
                    this.f = true;
                    this.h = y2;
                }
            }
        } else if (actionMasked == 3) {
            this.f = false;
            this.g = -1;
            velocityTracker = this.j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.j = null;
            }
        }
        VelocityTracker velocityTracker2 = this.j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return this.f;
    }

    public abstract int b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (this.i < 0) {
            this.i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.j;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    this.j.computeCurrentVelocity(1000);
                    float yVelocity = this.j.getYVelocity(this.g);
                    AppBarLayout appBarLayout = (AppBarLayout) v;
                    int i = -appBarLayout.getTotalScrollRange();
                    Runnable runnable = this.f2132d;
                    if (runnable != null) {
                        v.removeCallbacks(runnable);
                        this.f2132d = null;
                    }
                    if (this.f2133e == null) {
                        this.f2133e = new OverScroller(v.getContext());
                    }
                    this.f2133e.fling(0, b(), 0, Math.round(yVelocity), 0, 0, i, 0);
                    if (this.f2133e.computeScrollOffset()) {
                        a aVar = new a(coordinatorLayout, v);
                        this.f2132d = aVar;
                        p.a(v, aVar);
                    } else {
                        AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this;
                        baseBehavior.a(coordinatorLayout, appBarLayout);
                        if (appBarLayout.j) {
                            appBarLayout.a(appBarLayout.a(baseBehavior.a(coordinatorLayout)));
                        }
                    }
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.g);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y = (int) motionEvent.getY(iFindPointerIndex);
                int i2 = this.h - y;
                if (!this.f) {
                    int iAbs = Math.abs(i2);
                    int i3 = this.i;
                    if (iAbs > i3) {
                        this.f = true;
                        i2 = i2 > 0 ? i2 - i3 : i2 + i3;
                    }
                }
                if (this.f) {
                    this.h = y;
                    a(coordinatorLayout, v, i2, -((AppBarLayout) v).getDownNestedScrollRange(), 0);
                }
            } else if (actionMasked == 3) {
            }
            this.f = false;
            this.g = -1;
            VelocityTracker velocityTracker2 = this.j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.j = null;
            }
        } else {
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (!coordinatorLayout.a(v, x, y2) || !a(v)) {
                return false;
            }
            this.h = y2;
            this.g = motionEvent.getPointerId(0);
            if (this.j == null) {
                this.j = VelocityTracker.obtain();
            }
        }
        VelocityTracker velocityTracker3 = this.j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
        }
        return true;
    }

    public abstract int c();

    public int c(CoordinatorLayout coordinatorLayout, V v, int i) {
        return b(coordinatorLayout, v, i, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
    }
}
