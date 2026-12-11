package c.b.p.i;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import c.b.q.f0;
import c.b.q.m0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {
    public static final int w = c.b.g.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f618e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final m0 j;
    public PopupWindow.OnDismissListener m;
    public View n;
    public View o;
    public m.a p;
    public ViewTreeObserver q;
    public boolean r;
    public boolean s;
    public int t;
    public boolean v;
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public int u = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (q.this.a()) {
                q qVar = q.this;
                if (qVar.j.B) {
                    return;
                }
                View view = qVar.o;
                if (view == null || !view.isShown()) {
                    q.this.dismiss();
                } else {
                    q.this.j.c();
                }
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.q = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.q.removeGlobalOnLayoutListener(qVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i, int i2, boolean z) {
        this.f616c = context;
        this.f617d = gVar;
        this.f = z;
        this.f618e = new f(gVar, LayoutInflater.from(context), this.f, w);
        this.h = i;
        this.i = i2;
        Resources resources = context.getResources();
        this.g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(c.b.d.abc_config_prefDialogWidth));
        this.n = view;
        this.j = new m0(this.f616c, null, this.h, this.i);
        gVar.a(this, context);
    }

    @Override // c.b.p.i.k
    public void a(int i) {
        this.u = i;
    }

    @Override // c.b.p.i.m
    public void a(Parcelable parcelable) {
    }

    @Override // c.b.p.i.k
    public void a(View view) {
        this.n = view;
    }

    @Override // c.b.p.i.k
    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.m = onDismissListener;
    }

    @Override // c.b.p.i.k
    public void a(g gVar) {
    }

    @Override // c.b.p.i.m
    public void a(g gVar, boolean z) {
        if (gVar != this.f617d) {
            return;
        }
        dismiss();
        m.a aVar = this.p;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    @Override // c.b.p.i.m
    public void a(m.a aVar) {
        this.p = aVar;
    }

    @Override // c.b.p.i.m
    public void a(boolean z) {
        this.s = false;
        f fVar = this.f618e;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // c.b.p.i.p
    public boolean a() {
        return !this.r && this.j.a();
    }

    @Override // c.b.p.i.m
    public boolean a(r rVar) {
        boolean z;
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f616c, rVar, this.o, this.f, this.h, this.i);
            lVar.a(this.p);
            boolean zB = k.b(rVar);
            lVar.h = zB;
            k kVar = lVar.j;
            if (kVar != null) {
                kVar.b(zB);
            }
            lVar.k = this.m;
            this.m = null;
            this.f617d.a(false);
            m0 m0Var = this.j;
            int width = m0Var.g;
            int i = !m0Var.j ? 0 : m0Var.h;
            if ((Gravity.getAbsoluteGravity(this.u, c.h.l.p.l(this.n)) & 7) == 5) {
                width += this.n.getWidth();
            }
            if (lVar.b()) {
                z = true;
            } else if (lVar.f == null) {
                z = false;
            } else {
                lVar.a(width, i, true, true);
                z = true;
            }
            if (z) {
                m.a aVar = this.p;
                if (aVar != null) {
                    aVar.a(rVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // c.b.p.i.k
    public void b(int i) {
        this.j.g = i;
    }

    @Override // c.b.p.i.k
    public void b(boolean z) {
        this.f618e.f587d = z;
    }

    @Override // c.b.p.i.p
    public void c() {
        View view;
        boolean z = false;
        if (a()) {
            z = true;
        } else if (!this.r && (view = this.n) != null) {
            this.o = view;
            this.j.C.setOnDismissListener(this);
            m0 m0Var = this.j;
            m0Var.t = this;
            m0Var.a(true);
            View view2 = this.o;
            boolean z2 = this.q == null;
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.q = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.k);
            }
            view2.addOnAttachStateChangeListener(this.l);
            m0 m0Var2 = this.j;
            m0Var2.s = view2;
            m0Var2.m = this.u;
            if (!this.s) {
                this.t = k.a(this.f618e, null, this.f616c, this.g);
                this.s = true;
            }
            this.j.d(this.t);
            this.j.C.setInputMethodMode(2);
            m0 m0Var3 = this.j;
            Rect rect = this.f609b;
            if (m0Var3 == null) {
                throw null;
            }
            m0Var3.A = rect != null ? new Rect(rect) : null;
            this.j.c();
            f0 f0Var = this.j.f698d;
            f0Var.setOnKeyListener(this);
            if (this.v && this.f617d.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f616c).inflate(c.b.g.abc_popup_menu_header_item_layout, (ViewGroup) f0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(this.f617d.m);
                }
                frameLayout.setEnabled(false);
                f0Var.addHeaderView(frameLayout, null, false);
            }
            this.j.a(this.f618e);
            this.j.c();
            z = true;
        }
        if (!z) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // c.b.p.i.k
    public void c(int i) {
        m0 m0Var = this.j;
        m0Var.h = i;
        m0Var.j = true;
    }

    @Override // c.b.p.i.k
    public void c(boolean z) {
        this.v = z;
    }

    @Override // c.b.p.i.m
    public boolean d() {
        return false;
    }

    @Override // c.b.p.i.p
    public void dismiss() {
        if (a()) {
            this.j.dismiss();
        }
    }

    @Override // c.b.p.i.m
    public Parcelable e() {
        return null;
    }

    @Override // c.b.p.i.p
    public ListView g() {
        return this.j.f698d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.r = true;
        this.f617d.a(true);
        ViewTreeObserver viewTreeObserver = this.q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.q = this.o.getViewTreeObserver();
            }
            this.q.removeGlobalOnLayoutListener(this.k);
            this.q = null;
        }
        this.o.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }
}
