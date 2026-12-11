package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import c.k.d.n;
import c.k.d.n0;
import c.k.d.o;
import c.k.d.r;
import c.k.d.t;
import c.k.d.v;
import c.n.f;
import c.n.h;
import c.n.j;
import c.n.k;
import c.n.y;
import c.n.z;
import com.amazonaws.util.RuntimeHttpUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, j, z, c.u.c {
    public static final Object V = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public ViewGroup G;
    public View H;
    public boolean I;
    public b K;
    public boolean L;
    public boolean M;
    public float N;
    public LayoutInflater O;
    public boolean P;
    public k R;
    public n0 S;
    public c.u.b U;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<Parcelable> f189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f190e;
    public Bundle g;
    public Fragment h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public r s;
    public o<?> t;
    public Fragment v;
    public int w;
    public int x;
    public String y;
    public boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f187b = -1;
    public String f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public r u = new t();
    public boolean E = true;
    public boolean J = true;
    public f.b Q = f.b.RESUMED;
    public c.n.o<j> T = new c.n.o<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.d();
        }
    }

    public static class b {
        public View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Animator f192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f195e;
        public Object f = null;
        public Object g;
        public Object h;
        public Object i;
        public Object j;
        public Object k;
        public Boolean l;
        public Boolean m;
        public c.h.d.k n;
        public c.h.d.k o;
        public boolean p;
        public d q;
        public boolean r;

        public b() {
            Object obj = Fragment.V;
            this.g = obj;
            this.h = null;
            this.i = obj;
            this.j = null;
            this.k = obj;
            this.n = null;
            this.o = null;
        }
    }

    public static class c extends RuntimeException {
        public c(String str, Exception exc) {
            super(str, exc);
        }
    }

    public interface d {
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f196b;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new e[i];
            }
        }

        public e(Bundle bundle) {
            this.f196b = bundle;
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f196b = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f196b);
        }
    }

    public Fragment() {
        s();
    }

    @Deprecated
    public static Fragment a(Context context, String str, Bundle bundle) {
        try {
            Fragment fragmentNewInstance = n.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.f(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e2) {
            throw new c(d.a.a.a.a.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (InstantiationException e3) {
            throw new c(d.a.a.a.a.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (NoSuchMethodException e4) {
            throw new c(d.a.a.a.a.a("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
        } catch (InvocationTargetException e5) {
            throw new c(d.a.a.a.a.a("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
        }
    }

    public void A() {
        this.F = true;
    }

    public final c.k.d.e B() {
        c.k.d.e eVarG = g();
        if (eVarG != null) {
            return eVarG;
        }
        throw new IllegalStateException(d.a.a.a.a.a("Fragment ", this, " not attached to an activity."));
    }

    public final Context C() {
        Context contextJ = j();
        if (contextJ != null) {
            return contextJ;
        }
        throw new IllegalStateException(d.a.a.a.a.a("Fragment ", this, " not attached to a context."));
    }

    public final View D() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(d.a.a.a.a.a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void E() {
        r rVar = this.s;
        if (rVar == null || rVar.n == null) {
            f().p = false;
        } else if (Looper.myLooper() != this.s.n.f1214d.getLooper()) {
            this.s.n.f1214d.postAtFrontOfQueue(new a());
        } else {
            d();
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // c.n.j
    public f a() {
        return this.R;
    }

    public final String a(int i) {
        return o().getString(i);
    }

    public void a(Animator animator) {
        f().f192b = animator;
    }

    public void a(Context context) {
        this.F = true;
        o<?> oVar = this.t;
        if ((oVar == null ? null : oVar.f1212b) != null) {
            this.F = false;
            this.F = true;
        }
    }

    public void a(Bundle bundle) {
        this.F = true;
    }

    public void a(AttributeSet attributeSet, Bundle bundle) {
        this.F = true;
        o<?> oVar = this.t;
        if ((oVar == null ? null : oVar.f1212b) != null) {
            this.F = false;
            this.F = true;
        }
    }

    public void a(View view) {
        f().a = view;
    }

    public void a(View view, Bundle bundle) {
    }

    public void a(d dVar) {
        f();
        d dVar2 = this.K.q;
        if (dVar == dVar2) {
            return;
        }
        if (dVar != null && dVar2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        b bVar = this.K;
        if (bVar.p) {
            bVar.q = dVar;
        }
        if (dVar != null) {
            ((r.g) dVar).f1229c++;
        }
    }

    public void a(Fragment fragment, int i) {
        r rVar = this.s;
        r rVar2 = fragment != null ? fragment.s : null;
        if (rVar != null && rVar2 != null && rVar != rVar2) {
            throw new IllegalArgumentException(d.a.a.a.a.a("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (Fragment fragmentR = fragment; fragmentR != null; fragmentR = fragmentR.r()) {
            if (fragmentR == this) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment != null) {
            if (this.s == null || fragment.s == null) {
                this.i = null;
                this.h = fragment;
            } else {
                this.i = fragment.f;
            }
            this.j = i;
        }
        this.i = null;
        this.h = null;
        this.j = i;
    }

    public void a(boolean z) {
        f().r = z;
    }

    public void b(int i) {
        if (this.K == null && i == 0) {
            return;
        }
        f().f194d = i;
    }

    public void b(Bundle bundle) {
        Parcelable parcelable;
        this.F = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.u.a(parcelable);
            this.u.b();
        }
        if (this.u.m >= 1) {
            return;
        }
        this.u.b();
    }

    public void b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.i();
        this.q = true;
        this.S = new n0();
        View viewA = a(layoutInflater, viewGroup, bundle);
        this.H = viewA;
        if (viewA == null) {
            if (this.S.f1211b != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.S = null;
        } else {
            n0 n0Var = this.S;
            if (n0Var.f1211b == null) {
                n0Var.f1211b = new k(n0Var);
            }
            this.T.a(this.S);
        }
    }

    public void b(boolean z) {
        if (this.E != z) {
            this.E = z;
        }
    }

    public LayoutInflater c(Bundle bundle) {
        o<?> oVar = this.t;
        if (oVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        c.k.d.e.a aVar = (c.k.d.e.a) oVar;
        LayoutInflater layoutInflaterCloneInContext = c.k.d.e.this.getLayoutInflater().cloneInContext(c.k.d.e.this);
        b.a.a.a.a.b(layoutInflaterCloneInContext, (LayoutInflater.Factory2) this.u.f);
        return layoutInflaterCloneInContext;
    }

    @Override // c.u.c
    public final c.u.a c() {
        return this.U.f1464b;
    }

    public void c(int i) {
        f().f193c = i;
    }

    public void c(boolean z) {
        this.B = z;
        r rVar = this.s;
        if (rVar == null) {
            this.C = true;
        } else if (z) {
            rVar.b(this);
        } else {
            rVar.p(this);
        }
    }

    public void d() {
        b bVar = this.K;
        d dVar = null;
        if (bVar != null) {
            bVar.p = false;
            d dVar2 = bVar.q;
            bVar.q = null;
            dVar = dVar2;
        }
        if (dVar != null) {
            r.g gVar = (r.g) dVar;
            int i = gVar.f1229c - 1;
            gVar.f1229c = i;
            if (i != 0) {
                return;
            }
            gVar.f1228b.r.l();
        }
    }

    public void d(Bundle bundle) {
    }

    @Deprecated
    public void d(boolean z) {
        if (!this.J && z && this.f187b < 3 && this.s != null && t() && this.P) {
            this.s.n(this);
        }
        this.J = z;
        this.I = this.f187b < 3 && !z;
        if (this.f188c != null) {
            this.f190e = Boolean.valueOf(z);
        }
    }

    public LayoutInflater e(Bundle bundle) {
        LayoutInflater layoutInflaterC = c(bundle);
        this.O = layoutInflaterC;
        return layoutInflaterC;
    }

    @Override // c.n.z
    public y e() {
        r rVar = this.s;
        if (rVar == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        v vVar = rVar.C;
        y yVar = vVar.f1238d.get(this.f);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y();
        vVar.f1238d.put(this.f, yVar2);
        return yVar2;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final b f() {
        if (this.K == null) {
            this.K = new b();
        }
        return this.K;
    }

    public void f(Bundle bundle) {
        r rVar = this.s;
        if (rVar != null) {
            if (rVar == null ? false : rVar.h()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.g = bundle;
    }

    public final c.k.d.e g() {
        o<?> oVar = this.t;
        if (oVar == null) {
            return null;
        }
        return (c.k.d.e) oVar.f1212b;
    }

    public View h() {
        b bVar = this.K;
        if (bVar == null) {
            return null;
        }
        return bVar.a;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final r i() {
        if (this.t != null) {
            return this.u;
        }
        throw new IllegalStateException(d.a.a.a.a.a("Fragment ", this, " has not been attached yet."));
    }

    public Context j() {
        o<?> oVar = this.t;
        if (oVar == null) {
            return null;
        }
        return oVar.f1213c;
    }

    public Object k() {
        b bVar = this.K;
        if (bVar == null) {
            return null;
        }
        return bVar.f;
    }

    public Object l() {
        b bVar = this.K;
        if (bVar == null) {
            return null;
        }
        return bVar.h;
    }

    public int m() {
        b bVar = this.K;
        if (bVar == null) {
            return 0;
        }
        return bVar.f194d;
    }

    public final r n() {
        r rVar = this.s;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException(d.a.a.a.a.a("Fragment ", this, " not associated with a fragment manager."));
    }

    public final Resources o() {
        return C().getResources();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        B().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.F = true;
    }

    public Object p() {
        b bVar = this.K;
        if (bVar == null) {
            return null;
        }
        return bVar.j;
    }

    public int q() {
        b bVar = this.K;
        if (bVar == null) {
            return 0;
        }
        return bVar.f193c;
    }

    public final Fragment r() {
        String str;
        Fragment fragment = this.h;
        if (fragment != null) {
            return fragment;
        }
        r rVar = this.s;
        if (rVar == null || (str = this.i) == null) {
            return null;
        }
        return rVar.a(str);
    }

    public final void s() {
        this.R = new k(this);
        this.U = new c.u.b(this);
        if (Build.VERSION.SDK_INT >= 19) {
            this.R.a(new h() { // from class: androidx.fragment.app.Fragment.2
                @Override // c.n.h
                public void a(j jVar, f.a aVar) {
                    View view;
                    if (aVar != f.a.ON_STOP || (view = Fragment.this.H) == null) {
                        return;
                    }
                    view.cancelPendingInputEvents();
                }
            });
        }
    }

    public final boolean t() {
        return this.t != null && this.l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f);
        sb.append(")");
        if (this.w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.w));
        }
        if (this.y != null) {
            sb.append(RuntimeHttpUtils.SPACE);
            sb.append(this.y);
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean u() {
        b bVar = this.K;
        if (bVar == null) {
            return false;
        }
        return bVar.r;
    }

    public final boolean v() {
        return this.r > 0;
    }

    public final boolean w() {
        Fragment fragment = this.v;
        return fragment != null && (fragment.m || fragment.w());
    }

    public void x() {
        this.F = true;
    }

    public void y() {
        this.F = true;
    }

    public void z() {
        this.F = true;
    }
}
