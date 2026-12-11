package c.k.d;

import android.util.Log;
import androidx.fragment.app.Fragment;
import com.amazonaws.util.RuntimeHttpUtils;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends a0 implements r.e {
    public final r r;
    public boolean s;
    public int t;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(r rVar) {
        n nVarG = rVar.g();
        o<?> oVar = rVar.n;
        super(nVarG, oVar != null ? oVar.f1213c.getClassLoader() : null);
        this.t = -1;
        this.r = rVar;
    }

    public static boolean b(a0.a aVar) {
        Fragment fragment = aVar.f1146b;
        if (fragment == null || !fragment.l || fragment.H == null || fragment.A || fragment.z) {
            return false;
        }
        Fragment.b bVar = fragment.K;
        return bVar == null ? false : bVar.p;
    }

    @Override // c.k.d.a0
    public int a() {
        return a(false);
    }

    public int a(boolean z) {
        if (this.s) {
            throw new IllegalStateException("commit already called");
        }
        if (r.c(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new c.h.k.a("FragmentManager"));
            a("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        this.t = this.g ? this.r.i.getAndIncrement() : -1;
        this.r.a(this, z);
        return this.t;
    }

    @Override // c.k.d.a0
    public a0 a(Fragment fragment) {
        r rVar = fragment.s;
        if (rVar == null || rVar == this.r) {
            super.a(fragment);
            return this;
        }
        StringBuilder sbA = d.a.a.a.a.a("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        sbA.append(fragment.toString());
        sbA.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(sbA.toString());
    }

    @Override // c.k.d.a0
    public a0 a(Fragment fragment, c.n.f.b bVar) {
        if (fragment.s != this.r) {
            StringBuilder sbA = d.a.a.a.a.a("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            sbA.append(this.r);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (bVar.a(c.n.f.b.CREATED)) {
            super.a(fragment, bVar);
            return this;
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Cannot set maximum Lifecycle below ");
        sbA2.append(c.n.f.b.CREATED);
        throw new IllegalArgumentException(sbA2.toString());
    }

    public void a(int i) {
        if (this.g) {
            if (r.c(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                a0.a aVar = this.a.get(i2);
                Fragment fragment = aVar.f1146b;
                if (fragment != null) {
                    fragment.r += i;
                    if (r.c(2)) {
                        StringBuilder sbA = d.a.a.a.a.a("Bump nesting of ");
                        sbA.append(aVar.f1146b);
                        sbA.append(" to ");
                        sbA.append(aVar.f1146b.r);
                        Log.v("FragmentManager", sbA.toString());
                    }
                }
            }
        }
    }

    @Override // c.k.d.a0
    public void a(int i, Fragment fragment, String str, int i2) {
        super.a(i, fragment, str, i2);
        fragment.s = this.r;
    }

    public void a(String str, PrintWriter printWriter, boolean z) {
        String string;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f1142b != 0 || this.f1143c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1142b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1143c));
            }
            if (this.f1144d != 0 || this.f1145e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1144d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1145e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        if (this.a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a0.a aVar = this.a.get(i);
            switch (aVar.a) {
                case 0:
                    string = "NULL";
                    break;
                case 1:
                    string = "ADD";
                    break;
                case 2:
                    string = "REPLACE";
                    break;
                case 3:
                    string = "REMOVE";
                    break;
                case 4:
                    string = "HIDE";
                    break;
                case 5:
                    string = "SHOW";
                    break;
                case 6:
                    string = "DETACH";
                    break;
                case 7:
                    string = "ATTACH";
                    break;
                case 8:
                    string = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    string = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    string = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder sbA = d.a.a.a.a.a("cmd=");
                    sbA.append(aVar.a);
                    string = sbA.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(string);
            printWriter.print(RuntimeHttpUtils.SPACE);
            printWriter.println(aVar.f1146b);
            if (z) {
                if (aVar.f1147c != 0 || aVar.f1148d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1147c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1148d));
                }
                if (aVar.f1149e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1149e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    public boolean a(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.a.get(i4).f1146b;
            int i5 = fragment != null ? fragment.x : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.a.get(i7).f1146b;
                        if ((fragment2 != null ? fragment2.x : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    @Override // c.k.d.r.e
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (r.c(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.g) {
            return true;
        }
        r rVar = this.r;
        if (rVar.f1220d == null) {
            rVar.f1220d = new ArrayList<>();
        }
        rVar.f1220d.add(this);
        return true;
    }

    @Override // c.k.d.a0
    public void b() {
        if (this.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.h = false;
        this.r.b((r.e) this, true);
    }

    public void b(boolean z) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            a0.a aVar = this.a.get(size);
            Fragment fragment = aVar.f1146b;
            if (fragment != null) {
                int i = this.f;
                int i2 = 8194;
                if (i != 4097) {
                    i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                }
                if (fragment.K != null || i2 != 0) {
                    fragment.f();
                    fragment.K.f195e = i2;
                }
            }
            switch (aVar.a) {
                case 1:
                    fragment.b(aVar.f);
                    this.r.a(fragment, true);
                    this.r.o(fragment);
                    break;
                case 2:
                default:
                    StringBuilder sbA = d.a.a.a.a.a("Unknown cmd: ");
                    sbA.append(aVar.a);
                    throw new IllegalArgumentException(sbA.toString());
                case 3:
                    fragment.b(aVar.f1149e);
                    this.r.a(fragment);
                    break;
                case 4:
                    fragment.b(aVar.f1149e);
                    this.r.s(fragment);
                    break;
                case 5:
                    fragment.b(aVar.f);
                    this.r.a(fragment, true);
                    this.r.i(fragment);
                    break;
                case 6:
                    fragment.b(aVar.f1149e);
                    this.r.c(fragment);
                    break;
                case 7:
                    fragment.b(aVar.f);
                    this.r.a(fragment, true);
                    this.r.f(fragment);
                    break;
                case 8:
                    this.r.q(null);
                    break;
                case 9:
                    this.r.q(fragment);
                    break;
                case 10:
                    this.r.a(fragment, aVar.g);
                    break;
            }
            if (!this.p && aVar.a != 3 && fragment != null) {
                this.r.m(fragment);
            }
        }
        if (this.p || !z) {
            return;
        }
        r rVar = this.r;
        rVar.a(rVar.m, true);
    }

    public boolean b(int i) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.a.get(i2).f1146b;
            int i3 = fragment != null ? fragment.x : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public void c() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a0.a aVar = this.a.get(i);
            Fragment fragment = aVar.f1146b;
            if (fragment != null) {
                int i2 = this.f;
                if (fragment.K != null || i2 != 0) {
                    fragment.f();
                    fragment.K.f195e = i2;
                }
            }
            switch (aVar.a) {
                case 1:
                    fragment.b(aVar.f1147c);
                    this.r.a(fragment, false);
                    this.r.a(fragment);
                    break;
                case 2:
                default:
                    StringBuilder sbA = d.a.a.a.a.a("Unknown cmd: ");
                    sbA.append(aVar.a);
                    throw new IllegalArgumentException(sbA.toString());
                case 3:
                    fragment.b(aVar.f1148d);
                    this.r.o(fragment);
                    break;
                case 4:
                    fragment.b(aVar.f1148d);
                    this.r.i(fragment);
                    break;
                case 5:
                    fragment.b(aVar.f1147c);
                    this.r.a(fragment, false);
                    this.r.s(fragment);
                    break;
                case 6:
                    fragment.b(aVar.f1148d);
                    this.r.f(fragment);
                    break;
                case 7:
                    fragment.b(aVar.f1147c);
                    this.r.a(fragment, false);
                    this.r.c(fragment);
                    break;
                case 8:
                    this.r.q(fragment);
                    break;
                case 9:
                    this.r.q(null);
                    break;
                case 10:
                    this.r.a(fragment, aVar.h);
                    break;
            }
            if (!this.p && aVar.a != 1 && fragment != null) {
                this.r.m(fragment);
            }
        }
        if (this.p) {
            return;
        }
        r rVar = this.r;
        rVar.a(rVar.m, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.i != null) {
            sb.append(RuntimeHttpUtils.SPACE);
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}
