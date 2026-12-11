package c.b.k;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import c.b.q.d0;
import c.b.q.q0;
import com.amazonaws.services.s3.internal.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class x extends c.b.k.a implements ActionBarOverlayLayout.d {
    public static final Interpolator A = new AccelerateInterpolator();
    public static final Interpolator B = new DecelerateInterpolator();
    public Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0 f506e;
    public ActionBarContextView f;
    public View g;
    public boolean h;
    public d i;
    public c.b.p.a j;
    public c.b.p.a.InterfaceC0013a k;
    public boolean l;
    public ArrayList<c.b.k.a.b> m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public c.b.p.g u;
    public boolean v;
    public boolean w;
    public final c.h.l.v x;
    public final c.h.l.v y;
    public final c.h.l.x z;

    public class a extends c.h.l.w {
        public a() {
        }

        @Override // c.h.l.v
        public void a(View view) {
            View view2;
            x xVar = x.this;
            if (xVar.p && (view2 = xVar.g) != null) {
                view2.setTranslationY(0.0f);
                x.this.f505d.setTranslationY(0.0f);
            }
            x.this.f505d.setVisibility(8);
            x.this.f505d.setTransitioning(false);
            x xVar2 = x.this;
            xVar2.u = null;
            c.b.p.a.InterfaceC0013a interfaceC0013a = xVar2.k;
            if (interfaceC0013a != null) {
                interfaceC0013a.a(xVar2.j);
                xVar2.j = null;
                xVar2.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = x.this.f504c;
            if (actionBarOverlayLayout != null) {
                c.h.l.p.D(actionBarOverlayLayout);
            }
        }
    }

    public class b extends c.h.l.w {
        public b() {
        }

        @Override // c.h.l.v
        public void a(View view) {
            x xVar = x.this;
            xVar.u = null;
            xVar.f505d.requestLayout();
        }
    }

    public class c implements c.h.l.x {
        public c() {
        }
    }

    public class d extends c.b.p.a implements c.b.p.i.g.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c.b.p.i.g f508e;
        public c.b.p.a.InterfaceC0013a f;
        public WeakReference<View> g;

        public d(Context context, c.b.p.a.InterfaceC0013a interfaceC0013a) {
            this.f507d = context;
            this.f = interfaceC0013a;
            c.b.p.i.g gVar = new c.b.p.i.g(context);
            gVar.l = 1;
            this.f508e = gVar;
            gVar.f592e = this;
        }

        @Override // c.b.p.a
        public void a() {
            x xVar = x.this;
            if (xVar.i != this) {
                return;
            }
            if ((xVar.q || xVar.r) ? false : true) {
                this.f.a(this);
            } else {
                x xVar2 = x.this;
                xVar2.j = this;
                xVar2.k = this.f;
            }
            this.f = null;
            x.this.f(false);
            ActionBarContextView actionBarContextView = x.this.f;
            if (actionBarContextView.l == null) {
                actionBarContextView.b();
            }
            x.this.f506e.j().sendAccessibilityEvent(32);
            x xVar3 = x.this;
            xVar3.f504c.setHideOnContentScrollEnabled(xVar3.w);
            x.this.i = null;
        }

        @Override // c.b.p.a
        public void a(int i) {
            x.this.f.setSubtitle(x.this.a.getResources().getString(i));
        }

        @Override // c.b.p.a
        public void a(View view) {
            x.this.f.setCustomView(view);
            this.g = new WeakReference<>(view);
        }

        @Override // c.b.p.i.g.a
        public void a(c.b.p.i.g gVar) {
            if (this.f == null) {
                return;
            }
            g();
            c.b.q.c cVar = x.this.f.f625e;
            if (cVar != null) {
                cVar.h();
            }
        }

        @Override // c.b.p.a
        public void a(CharSequence charSequence) {
            x.this.f.setSubtitle(charSequence);
        }

        @Override // c.b.p.a
        public void a(boolean z) {
            this.f528c = z;
            x.this.f.setTitleOptional(z);
        }

        @Override // c.b.p.i.g.a
        public boolean a(c.b.p.i.g gVar, MenuItem menuItem) {
            c.b.p.a.InterfaceC0013a interfaceC0013a = this.f;
            if (interfaceC0013a != null) {
                return interfaceC0013a.a(this, menuItem);
            }
            return false;
        }

        @Override // c.b.p.a
        public View b() {
            WeakReference<View> weakReference = this.g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // c.b.p.a
        public void b(int i) {
            x.this.f.setTitle(x.this.a.getResources().getString(i));
        }

        @Override // c.b.p.a
        public void b(CharSequence charSequence) {
            x.this.f.setTitle(charSequence);
        }

        @Override // c.b.p.a
        public Menu c() {
            return this.f508e;
        }

        @Override // c.b.p.a
        public MenuInflater d() {
            return new c.b.p.f(this.f507d);
        }

        @Override // c.b.p.a
        public CharSequence e() {
            return x.this.f.getSubtitle();
        }

        @Override // c.b.p.a
        public CharSequence f() {
            return x.this.f.getTitle();
        }

        @Override // c.b.p.a
        public void g() {
            if (x.this.i != this) {
                return;
            }
            this.f508e.j();
            try {
                this.f.a(this, this.f508e);
            } finally {
                this.f508e.i();
            }
        }

        @Override // c.b.p.a
        public boolean h() {
            return x.this.f.s;
        }
    }

    public x(Activity activity, boolean z) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.t = true;
        this.x = new a();
        this.y = new b();
        this.z = new c();
        View decorView = activity.getWindow().getDecorView();
        a(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public x(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.t = true;
        this.x = new a();
        this.y = new b();
        this.z = new c();
        a(dialog.getWindow().getDecorView());
    }

    @Override // c.b.k.a
    public c.b.p.a a(c.b.p.a.InterfaceC0013a interfaceC0013a) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.a();
        }
        this.f504c.setHideOnContentScrollEnabled(false);
        this.f.b();
        d dVar2 = new d(this.f.getContext(), interfaceC0013a);
        dVar2.f508e.j();
        try {
            boolean zB = dVar2.f.b(dVar2, dVar2.f508e);
            dVar2.f508e.i();
            if (!zB) {
                return null;
            }
            this.i = dVar2;
            dVar2.g();
            this.f.a(dVar2);
            f(true);
            this.f.sendAccessibilityEvent(32);
            return dVar2;
        } catch (Throwable th) {
            dVar2.f508e.i();
            throw th;
        }
    }

    @Override // c.b.k.a
    public void a(int i) {
        this.f506e.setIcon(i);
    }

    public void a(int i, int i2) {
        int iH = this.f506e.h();
        if ((i2 & 4) != 0) {
            this.h = true;
        }
        this.f506e.c((i & i2) | ((i2 ^ (-1)) & iH));
    }

    @Override // c.b.k.a
    public void a(Configuration configuration) {
        g(this.a.getResources().getBoolean(c.b.b.abc_action_bar_embed_tabs));
    }

    @Override // c.b.k.a
    public void a(Drawable drawable) {
        this.f505d.setPrimaryBackground(drawable);
    }

    public final void a(View view) {
        d0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(c.b.f.decor_content_parent);
        this.f504c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(c.b.f.action_bar);
        if (callbackFindViewById instanceof d0) {
            wrapper = (d0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                StringBuilder sbA = d.a.a.a.a.a("Can't make a decor toolbar out of ");
                sbA.append(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : Constants.NULL_VERSION_ID);
                throw new IllegalStateException(sbA.toString());
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f506e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(c.b.f.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(c.b.f.action_bar_container);
        this.f505d = actionBarContainer;
        d0 d0Var = this.f506e;
        if (d0Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(x.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = d0Var.k();
        boolean z = (this.f506e.h() & 4) != 0;
        if (z) {
            this.h = true;
        }
        Context context = this.a;
        this.f506e.a((context.getApplicationInfo().targetSdkVersion < 14) || z);
        g(context.getResources().getBoolean(c.b.b.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, c.b.j.ActionBar, c.b.a.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(c.b.j.ActionBar_hideOnContentScroll, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f504c;
            if (!actionBarOverlayLayout2.i) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.w = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.b.j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            c.h.l.p.a(this.f505d, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // c.b.k.a
    public void a(CharSequence charSequence) {
        this.f506e.setWindowTitle(charSequence);
    }

    @Override // c.b.k.a
    public void a(boolean z) {
        if (z == this.l) {
            return;
        }
        this.l = z;
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            this.m.get(i).a(z);
        }
    }

    @Override // c.b.k.a
    public boolean a(int i, KeyEvent keyEvent) {
        c.b.p.i.g gVar;
        d dVar = this.i;
        if (dVar == null || (gVar = dVar.f508e) == null) {
            return false;
        }
        gVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return gVar.performShortcut(i, keyEvent, 0);
    }

    @Override // c.b.k.a
    public void b(boolean z) {
        if (this.h) {
            return;
        }
        a(z ? 4 : 0, 4);
    }

    @Override // c.b.k.a
    public boolean b() {
        d0 d0Var = this.f506e;
        if (d0Var == null || !d0Var.n()) {
            return false;
        }
        this.f506e.collapseActionView();
        return true;
    }

    @Override // c.b.k.a
    public int c() {
        return this.f506e.h();
    }

    @Override // c.b.k.a
    public void c(boolean z) {
        a(z ? 4 : 0, 4);
    }

    @Override // c.b.k.a
    public Context d() {
        if (this.f503b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(c.b.a.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f503b = new ContextThemeWrapper(this.a, i);
            } else {
                this.f503b = this.a;
            }
        }
        return this.f503b;
    }

    @Override // c.b.k.a
    public void d(boolean z) {
        a(z ? 2 : 0, 2);
    }

    @Override // c.b.k.a
    public void e() {
        if (this.q) {
            return;
        }
        this.q = true;
        h(false);
    }

    @Override // c.b.k.a
    public void e(boolean z) {
        c.b.p.g gVar;
        this.v = z;
        if (z || (gVar = this.u) == null) {
            return;
        }
        gVar.a();
    }

    public void f(boolean z) {
        c.h.l.u uVarA;
        c.h.l.u uVarA2;
        if (z) {
            if (!this.s) {
                this.s = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f504c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                h(false);
            }
        } else if (this.s) {
            this.s = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f504c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            h(false);
        }
        if (!c.h.l.p.y(this.f505d)) {
            if (z) {
                this.f506e.a(4);
                this.f.setVisibility(0);
                return;
            } else {
                this.f506e.a(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            uVarA2 = this.f506e.a(4, 100L);
            uVarA = this.f.a(0, 200L);
        } else {
            uVarA = this.f506e.a(0, 200L);
            uVarA2 = this.f.a(8, 100L);
        }
        c.b.p.g gVar = new c.b.p.g();
        gVar.a.add(uVarA2);
        View view = uVarA2.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = uVarA.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        gVar.a.add(uVarA);
        gVar.b();
    }

    public final void g(boolean z) {
        this.n = z;
        if (z) {
            this.f505d.setTabContainer(null);
            this.f506e.a((q0) null);
        } else {
            this.f506e.a((q0) null);
            this.f505d.setTabContainer(null);
        }
        boolean z2 = this.f506e.l() == 2;
        this.f506e.b(!this.n && z2);
        this.f504c.setHasNonEmbeddedTabs(!this.n && z2);
    }

    public final void h(boolean z) {
        View view;
        View view2;
        View view3;
        if (!(this.s || !(this.q || this.r))) {
            if (this.t) {
                this.t = false;
                c.b.p.g gVar = this.u;
                if (gVar != null) {
                    gVar.a();
                }
                if (this.o != 0 || (!this.v && !z)) {
                    this.x.a(null);
                    return;
                }
                this.f505d.setAlpha(1.0f);
                this.f505d.setTransitioning(true);
                c.b.p.g gVar2 = new c.b.p.g();
                float f = -this.f505d.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.f505d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                c.h.l.u uVarA = c.h.l.p.a(this.f505d);
                uVarA.b(f);
                uVarA.a(this.z);
                if (!gVar2.f553e) {
                    gVar2.a.add(uVarA);
                }
                if (this.p && (view = this.g) != null) {
                    c.h.l.u uVarA2 = c.h.l.p.a(view);
                    uVarA2.b(f);
                    if (!gVar2.f553e) {
                        gVar2.a.add(uVarA2);
                    }
                }
                Interpolator interpolator = A;
                if (!gVar2.f553e) {
                    gVar2.f551c = interpolator;
                }
                if (!gVar2.f553e) {
                    gVar2.f550b = 250L;
                }
                c.h.l.v vVar = this.x;
                if (!gVar2.f553e) {
                    gVar2.f552d = vVar;
                }
                this.u = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.t) {
            return;
        }
        this.t = true;
        c.b.p.g gVar3 = this.u;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f505d.setVisibility(0);
        if (this.o == 0 && (this.v || z)) {
            this.f505d.setTranslationY(0.0f);
            float f2 = -this.f505d.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.f505d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.f505d.setTranslationY(f2);
            c.b.p.g gVar4 = new c.b.p.g();
            c.h.l.u uVarA3 = c.h.l.p.a(this.f505d);
            uVarA3.b(0.0f);
            uVarA3.a(this.z);
            if (!gVar4.f553e) {
                gVar4.a.add(uVarA3);
            }
            if (this.p && (view3 = this.g) != null) {
                view3.setTranslationY(f2);
                c.h.l.u uVarA4 = c.h.l.p.a(this.g);
                uVarA4.b(0.0f);
                if (!gVar4.f553e) {
                    gVar4.a.add(uVarA4);
                }
            }
            Interpolator interpolator2 = B;
            if (!gVar4.f553e) {
                gVar4.f551c = interpolator2;
            }
            if (!gVar4.f553e) {
                gVar4.f550b = 250L;
            }
            c.h.l.v vVar2 = this.y;
            if (!gVar4.f553e) {
                gVar4.f552d = vVar2;
            }
            this.u = gVar4;
            gVar4.b();
        } else {
            this.f505d.setAlpha(1.0f);
            this.f505d.setTranslationY(0.0f);
            if (this.p && (view2 = this.g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.y.a(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f504c;
        if (actionBarOverlayLayout != null) {
            c.h.l.p.D(actionBarOverlayLayout);
        }
    }
}
