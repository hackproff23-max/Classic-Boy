package c.b.q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;

/* JADX INFO: loaded from: classes.dex */
public class z0 implements d0 {
    public Toolbar a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f786e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public c n;
    public int o;
    public int p;
    public Drawable q;

    public class a extends c.h.l.w {
        public boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f787b;

        public a(int i) {
            this.f787b = i;
        }

        @Override // c.h.l.v
        public void a(View view) {
            if (this.a) {
                return;
            }
            z0.this.a.setVisibility(this.f787b);
        }

        @Override // c.h.l.w, c.h.l.v
        public void b(View view) {
            z0.this.a.setVisibility(0);
        }

        @Override // c.h.l.w, c.h.l.v
        public void c(View view) {
            this.a = true;
        }
    }

    public z0(Toolbar toolbar, boolean z) {
        int i;
        Drawable drawable;
        int i2 = c.b.h.abc_action_bar_up_description;
        this.o = 0;
        this.p = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        x0 x0VarA = x0.a(toolbar.getContext(), null, c.b.j.ActionBar, c.b.a.actionBarStyle, 0);
        this.q = x0VarA.b(c.b.j.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence charSequenceE = x0VarA.e(c.b.j.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceE)) {
                this.h = true;
                this.i = charSequenceE;
                if ((this.f783b & 8) != 0) {
                    this.a.setTitle(charSequenceE);
                }
            }
            CharSequence charSequenceE2 = x0VarA.e(c.b.j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceE2)) {
                this.j = charSequenceE2;
                if ((this.f783b & 8) != 0) {
                    this.a.setSubtitle(charSequenceE2);
                }
            }
            Drawable drawableB = x0VarA.b(c.b.j.ActionBar_logo);
            if (drawableB != null) {
                this.f = drawableB;
                r();
            }
            Drawable drawableB2 = x0VarA.b(c.b.j.ActionBar_icon);
            if (drawableB2 != null) {
                this.f786e = drawableB2;
                r();
            }
            if (this.g == null && (drawable = this.q) != null) {
                this.g = drawable;
                q();
            }
            c(x0VarA.d(c.b.j.ActionBar_displayOptions, 0));
            int iG = x0VarA.g(c.b.j.ActionBar_customNavigationLayout, 0);
            if (iG != 0) {
                View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(iG, (ViewGroup) this.a, false);
                View view = this.f785d;
                if (view != null && (this.f783b & 16) != 0) {
                    this.a.removeView(view);
                }
                this.f785d = viewInflate;
                if (viewInflate != null && (this.f783b & 16) != 0) {
                    this.a.addView(viewInflate);
                }
                c(this.f783b | 16);
            }
            int iF = x0VarA.f(c.b.j.ActionBar_height, 0);
            if (iF > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = iF;
                this.a.setLayoutParams(layoutParams);
            }
            int iB = x0VarA.b(c.b.j.ActionBar_contentInsetStart, -1);
            int iB2 = x0VarA.b(c.b.j.ActionBar_contentInsetEnd, -1);
            if (iB >= 0 || iB2 >= 0) {
                Toolbar toolbar2 = this.a;
                int iMax = Math.max(iB, 0);
                int iMax2 = Math.max(iB2, 0);
                toolbar2.b();
                toolbar2.u.a(iMax, iMax2);
            }
            int iG2 = x0VarA.g(c.b.j.ActionBar_titleTextStyle, 0);
            if (iG2 != 0) {
                Toolbar toolbar3 = this.a;
                Context context = toolbar3.getContext();
                toolbar3.m = iG2;
                TextView textView = toolbar3.f135c;
                if (textView != null) {
                    textView.setTextAppearance(context, iG2);
                }
            }
            int iG3 = x0VarA.g(c.b.j.ActionBar_subtitleTextStyle, 0);
            if (iG3 != 0) {
                Toolbar toolbar4 = this.a;
                Context context2 = toolbar4.getContext();
                toolbar4.n = iG3;
                TextView textView2 = toolbar4.f136d;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, iG3);
                }
            }
            int iG4 = x0VarA.g(c.b.j.ActionBar_popupTheme, 0);
            if (iG4 != 0) {
                this.a.setPopupTheme(iG4);
            }
        } else {
            if (this.a.getNavigationIcon() != null) {
                i = 15;
                this.q = this.a.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f783b = i;
        }
        x0VarA.f768b.recycle();
        if (i2 != this.p) {
            this.p = i2;
            if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
                int i3 = this.p;
                this.k = i3 != 0 ? k().getString(i3) : null;
                p();
            }
        }
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new y0(this));
    }

    @Override // c.b.q.d0
    public c.h.l.u a(int i, long j) {
        c.h.l.u uVarA = c.h.l.p.a(this.a);
        uVarA.a(i == 0 ? 1.0f : 0.0f);
        uVarA.a(j);
        a aVar = new a(i);
        View view = uVarA.a.get();
        if (view != null) {
            uVarA.a(view, aVar);
        }
        return uVarA;
    }

    @Override // c.b.q.d0
    public void a(int i) {
        this.a.setVisibility(i);
    }

    @Override // c.b.q.d0
    public void a(Drawable drawable) {
        c.h.l.p.a(this.a, drawable);
    }

    @Override // c.b.q.d0
    public void a(Menu menu, c.b.p.i.m.a aVar) {
        c.b.p.i.i iVar;
        if (this.n == null) {
            c cVar = new c(this.a.getContext());
            this.n = cVar;
            cVar.j = c.b.f.action_menu_presenter;
        }
        c cVar2 = this.n;
        cVar2.f = aVar;
        Toolbar toolbar = this.a;
        c.b.p.i.g gVar = (c.b.p.i.g) menu;
        if (gVar == null && toolbar.f134b == null) {
            return;
        }
        toolbar.d();
        c.b.p.i.g gVar2 = toolbar.f134b.q;
        if (gVar2 == gVar) {
            return;
        }
        if (gVar2 != null) {
            gVar2.a(toolbar.K);
            gVar2.a(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = toolbar.new d();
        }
        cVar2.s = true;
        if (gVar != null) {
            gVar.a(cVar2, toolbar.k);
            gVar.a(toolbar.L, toolbar.k);
        } else {
            cVar2.a(toolbar.k, (c.b.p.i.g) null);
            Toolbar.d dVar = toolbar.L;
            c.b.p.i.g gVar3 = dVar.f140b;
            if (gVar3 != null && (iVar = dVar.f141c) != null) {
                gVar3.a(iVar);
            }
            dVar.f140b = null;
            cVar2.a(true);
            toolbar.L.a(true);
        }
        toolbar.f134b.setPopupTheme(toolbar.l);
        toolbar.f134b.setPresenter(cVar2);
        toolbar.K = cVar2;
    }

    @Override // c.b.q.d0
    public void a(c.b.p.i.m.a aVar, c.b.p.i.g.a aVar2) {
        Toolbar toolbar = this.a;
        toolbar.M = aVar;
        toolbar.N = aVar2;
        ActionMenuView actionMenuView = toolbar.f134b;
        if (actionMenuView != null) {
            actionMenuView.v = aVar;
            actionMenuView.w = aVar2;
        }
    }

    @Override // c.b.q.d0
    public void a(q0 q0Var) {
        View view = this.f784c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.f784c);
            }
        }
        this.f784c = q0Var;
        if (q0Var == null || this.o != 2) {
            return;
        }
        this.a.addView(q0Var, 0);
        Toolbar.e eVar = (Toolbar.e) this.f784c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) eVar).width = -2;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        eVar.a = 8388691;
        q0Var.setAllowCollapse(true);
    }

    @Override // c.b.q.d0
    public void a(boolean z) {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // c.b.q.d0
    public boolean a() {
        boolean z;
        ActionMenuView actionMenuView = this.a.f134b;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.u;
        if (cVar == null) {
            z = false;
        } else {
            if (cVar.x != null || cVar.g()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // c.b.q.d0
    public void b(int i) {
        this.f = i != 0 ? c.b.l.a.a.c(k(), i) : null;
        r();
    }

    @Override // c.b.q.d0
    public void b(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override // c.b.q.d0
    public boolean b() {
        return this.a.f();
    }

    @Override // c.b.q.d0
    public void c(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f783b ^ i;
        this.f783b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    p();
                }
                q();
            }
            if ((i2 & 3) != 0) {
                r();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.setTitle(this.i);
                    toolbar = this.a;
                    charSequence = this.j;
                } else {
                    charSequence = null;
                    this.a.setTitle((CharSequence) null);
                    toolbar = this.a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.f785d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.a.addView(view);
            } else {
                this.a.removeView(view);
            }
        }
    }

    @Override // c.b.q.d0
    public boolean c() {
        ActionMenuView actionMenuView = this.a.f134b;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.u;
        return cVar != null && cVar.c();
    }

    @Override // c.b.q.d0
    public void collapseActionView() {
        Toolbar.d dVar = this.a.L;
        c.b.p.i.i iVar = dVar == null ? null : dVar.f141c;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // c.b.q.d0
    public boolean d() {
        return this.a.g();
    }

    @Override // c.b.q.d0
    public void e() {
        this.m = true;
    }

    @Override // c.b.q.d0
    public boolean f() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f134b) != null && actionMenuView.t;
    }

    @Override // c.b.q.d0
    public void g() {
        c cVar;
        ActionMenuView actionMenuView = this.a.f134b;
        if (actionMenuView == null || (cVar = actionMenuView.u) == null) {
            return;
        }
        cVar.a();
    }

    @Override // c.b.q.d0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // c.b.q.d0
    public int h() {
        return this.f783b;
    }

    @Override // c.b.q.d0
    public Menu i() {
        return this.a.getMenu();
    }

    @Override // c.b.q.d0
    public ViewGroup j() {
        return this.a;
    }

    @Override // c.b.q.d0
    public Context k() {
        return this.a.getContext();
    }

    @Override // c.b.q.d0
    public int l() {
        return this.o;
    }

    @Override // c.b.q.d0
    public void m() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // c.b.q.d0
    public boolean n() {
        Toolbar.d dVar = this.a.L;
        return (dVar == null || dVar.f141c == null) ? false : true;
    }

    @Override // c.b.q.d0
    public void o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public final void p() {
        if ((this.f783b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.a.setNavigationContentDescription(this.p);
            } else {
                this.a.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void q() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f783b & 4) != 0) {
            toolbar = this.a;
            drawable = this.g;
            if (drawable == null) {
                drawable = this.q;
            }
        } else {
            toolbar = this.a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void r() {
        Drawable drawable;
        int i = this.f783b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.f786e;
        }
        this.a.setLogo(drawable);
    }

    @Override // c.b.q.d0
    public void setIcon(int i) {
        this.f786e = i != 0 ? c.b.l.a.a.c(k(), i) : null;
        r();
    }

    @Override // c.b.q.d0
    public void setIcon(Drawable drawable) {
        this.f786e = drawable;
        r();
    }

    @Override // c.b.q.d0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // c.b.q.d0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        this.i = charSequence;
        if ((this.f783b & 8) != 0) {
            this.a.setTitle(charSequence);
        }
    }
}
