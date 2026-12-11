package c.k.d;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends c.y.a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f1246b;
    public boolean h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f1248d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<Fragment.e> f1249e = new ArrayList<>();
    public ArrayList<Fragment> f = new ArrayList<>();
    public Fragment g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1247c = 0;

    @Deprecated
    public y(r rVar) {
        this.f1246b = rVar;
    }

    @Override // c.y.a.a
    public void a(Parcelable parcelable, ClassLoader classLoader) {
        Fragment fragmentB;
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f1249e.clear();
            this.f.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f1249e.add((Fragment.e) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    r rVar = this.f1246b;
                    if (rVar == null) {
                        throw null;
                    }
                    String string = bundle.getString(str);
                    if (string == null) {
                        fragmentB = null;
                    } else {
                        fragmentB = rVar.f1219c.b(string);
                        if (fragmentB == null) {
                            rVar.a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
                            throw null;
                        }
                    }
                    if (fragmentB != null) {
                        while (this.f.size() <= i) {
                            this.f.add(null);
                        }
                        fragmentB.b(false);
                        this.f.set(i, fragmentB);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // c.y.a.a
    public void a(ViewGroup viewGroup) {
        a0 a0Var = this.f1248d;
        if (a0Var != null) {
            if (!this.h) {
                try {
                    this.h = true;
                    a0Var.b();
                    this.h = false;
                } catch (Throwable th) {
                    this.h = false;
                    throw th;
                }
            }
            this.f1248d = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    @Override // c.y.a.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment.e eVar;
        Bundle bundleA;
        Fragment fragment = (Fragment) obj;
        if (this.f1248d == null) {
            r rVar = this.f1246b;
            if (rVar == null) {
                throw null;
            }
            this.f1248d = new a(rVar);
        }
        while (this.f1249e.size() <= i) {
            this.f1249e.add(null);
        }
        ArrayList<Fragment.e> arrayList = this.f1249e;
        if (fragment.t()) {
            r rVar2 = this.f1246b;
            x xVar = rVar2.f1219c.f1250b.get(fragment.f);
            if (xVar == null || !xVar.f1244b.equals(fragment)) {
                rVar2.a(new IllegalStateException(d.a.a.a.a.a("Fragment ", fragment, " is not currently in the FragmentManager")));
                throw null;
            }
            if (xVar.f1244b.f187b <= -1 || (bundleA = xVar.a()) == null) {
                eVar = null;
            } else {
                eVar = new Fragment.e(bundleA);
            }
        } else {
            eVar = null;
        }
        arrayList.set(i, eVar);
        this.f.set(i, null);
        this.f1248d.a(fragment);
        if (fragment.equals(this.g)) {
            this.g = null;
        }
    }

    public abstract Fragment b(int i);

    @Override // c.y.a.a
    public void b(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
