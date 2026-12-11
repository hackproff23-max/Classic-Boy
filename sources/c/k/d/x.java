package c.k.d;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class x {
    public final q a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fragment f1244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1245c = -1;

    public x(q qVar, Fragment fragment) {
        this.a = qVar;
        this.f1244b = fragment;
    }

    public x(q qVar, Fragment fragment, w wVar) {
        this.a = qVar;
        this.f1244b = fragment;
        fragment.f189d = null;
        fragment.r = 0;
        fragment.o = false;
        fragment.l = false;
        Fragment fragment2 = fragment.h;
        fragment.i = fragment2 != null ? fragment2.f : null;
        Fragment fragment3 = this.f1244b;
        fragment3.h = null;
        Bundle bundle = wVar.n;
        fragment3.f188c = bundle == null ? new Bundle() : bundle;
    }

    public x(q qVar, ClassLoader classLoader, n nVar, w wVar) {
        this.a = qVar;
        this.f1244b = nVar.a(classLoader, wVar.f1240b);
        Bundle bundle = wVar.k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        this.f1244b.f(wVar.k);
        Fragment fragment = this.f1244b;
        fragment.f = wVar.f1241c;
        fragment.n = wVar.f1242d;
        fragment.p = true;
        fragment.w = wVar.f1243e;
        fragment.x = wVar.f;
        fragment.y = wVar.g;
        fragment.B = wVar.h;
        fragment.m = wVar.i;
        fragment.A = wVar.j;
        fragment.z = wVar.l;
        fragment.Q = c.n.f.b.values()[wVar.m];
        Bundle bundle2 = wVar.n;
        if (bundle2 != null) {
            this.f1244b.f188c = bundle2;
        } else {
            this.f1244b.f188c = new Bundle();
        }
        if (r.c(2)) {
            StringBuilder sbA = d.a.a.a.a.a("Instantiated fragment ");
            sbA.append(this.f1244b);
            Log.v("FragmentManager", sbA.toString());
        }
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.f1244b;
        fragment.d(bundle);
        fragment.U.b(bundle);
        Parcelable parcelableK = fragment.u.k();
        if (parcelableK != null) {
            bundle.putParcelable("android:support:fragments", parcelableK);
        }
        this.a.d(this.f1244b, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f1244b.H != null) {
            b();
        }
        if (this.f1244b.f189d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f1244b.f189d);
        }
        if (!this.f1244b.J) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f1244b.J);
        }
        return bundle;
    }

    public void a(ClassLoader classLoader) {
        Bundle bundle = this.f1244b.f188c;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f1244b;
        fragment.f189d = fragment.f188c.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f1244b;
        fragment2.i = fragment2.f188c.getString("android:target_state");
        Fragment fragment3 = this.f1244b;
        if (fragment3.i != null) {
            fragment3.j = fragment3.f188c.getInt("android:target_req_state", 0);
        }
        Fragment fragment4 = this.f1244b;
        Boolean bool = fragment4.f190e;
        if (bool != null) {
            fragment4.J = bool.booleanValue();
            this.f1244b.f190e = null;
        } else {
            fragment4.J = fragment4.f188c.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment5 = this.f1244b;
        if (fragment5.J) {
            return;
        }
        fragment5.I = true;
    }

    public void b() {
        if (this.f1244b.H == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f1244b.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f1244b.f189d = sparseArray;
        }
    }
}
