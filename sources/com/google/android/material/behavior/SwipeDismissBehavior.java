package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c.h.l.p;
import c.j.b.e;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f1589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1591d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1592e = 2;
    public float f = 0.5f;
    public float g = 0.0f;
    public float h = 0.5f;
    public final e.c i = new a();

    public class a extends e.c {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1593b = -1;

        public a() {
        }

        @Override // c.j.b.e.c
        public int a(View view) {
            return view.getWidth();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001c  */
        /* JADX WARN: Code duplicated, block: B:9:0x0012  */
        @Override // c.j.b.e.c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            boolean z = p.l(view) == 1;
            int i3 = SwipeDismissBehavior.this.f1592e;
            if (i3 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width2 = view.getWidth() + width;
                }
            } else if (i3 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width2 = view.getWidth() + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return Math.min(Math.max(width, i), width2);
        }

        @Override // c.j.b.e.c
        public void a(int i) {
            b bVar = SwipeDismissBehavior.this.f1589b;
            if (bVar != null) {
                bVar.a(i);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x002c  */
        /* JADX WARN: Code duplicated, block: B:19:0x002e  */
        @Override // c.j.b.e.c
        public void a(View view, float f, float f2) {
            boolean z;
            int i;
            b bVar;
            this.f1593b = -1;
            int width = view.getWidth();
            boolean z2 = false;
            if (f != 0.0f) {
                boolean z3 = p.l(view) == 1;
                int i2 = SwipeDismissBehavior.this.f1592e;
                if (i2 != 2 && (i2 != 0 ? i2 != 1 || (!z3 ? f < 0.0f : f > 0.0f) : !z3 ? f > 0.0f : f < 0.0f)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                if (Math.abs(view.getLeft() - this.a) >= Math.round(view.getWidth() * SwipeDismissBehavior.this.f)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                int left = view.getLeft();
                int i3 = this.a;
                i = left < i3 ? i3 - width : i3 + width;
                z2 = true;
            } else {
                i = this.a;
            }
            if (SwipeDismissBehavior.this.a.b(i, view.getTop())) {
                p.a(view, new c(view, z2));
            } else {
                if (!z2 || (bVar = SwipeDismissBehavior.this.f1589b) == null) {
                    return;
                }
                bVar.a(view);
            }
        }

        @Override // c.j.b.e.c
        public void a(View view, int i) {
            this.f1593b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // c.j.b.e.c
        public void a(View view, int i, int i2, int i3, int i4) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.g) + this.a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.h) + this.a;
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.a(0.0f, 1.0f - ((f - width) / (width2 - width)), 1.0f));
            }
        }

        @Override // c.j.b.e.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // c.j.b.e.c
        public boolean b(View view, int i) {
            int i2 = this.f1593b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.a(view);
        }
    }

    public interface b {
        void a(int i);

        void a(View view);
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f1595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1596c;

        public c(View view, boolean z) {
            this.f1595b = view;
            this.f1596c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            e eVar = SwipeDismissBehavior.this.a;
            if (eVar != null && eVar.a(true)) {
                p.a(this.f1595b, this);
            } else {
                if (!this.f1596c || (bVar = SwipeDismissBehavior.this.f1589b) == null) {
                    return;
                }
                bVar.a(this.f1595b);
            }
        }
    }

    public static float a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    public boolean a(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zA = this.f1590c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zA = coordinatorLayout.a(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f1590c = zA;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1590c = false;
        }
        if (!zA) {
            return false;
        }
        if (this.a == null) {
            this.a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.i);
        }
        return this.a.c(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        e eVar = this.a;
        if (eVar == null) {
            return false;
        }
        eVar.a(motionEvent);
        return true;
    }
}
