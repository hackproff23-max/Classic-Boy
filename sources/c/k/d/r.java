package c.k.d;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcher.LifecycleOnBackPressedCancellable;
import androidx.fragment.app.Fragment;
import com.amazonaws.services.s3.internal.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public ArrayList<Fragment> A;
    public ArrayList<g> B;
    public v C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1218b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<c.k.d.a> f1220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<Fragment> f1221e;
    public OnBackPressedDispatcher g;
    public o<?> n;
    public k o;
    public Fragment p;
    public Fragment q;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public ArrayList<c.k.d.a> y;
    public ArrayList<Boolean> z;
    public final ArrayList<e> a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f1219c = new z();
    public final p f = new p(this);
    public final c.a.b h = new a(false);
    public final AtomicInteger i = new AtomicInteger();
    public ConcurrentHashMap<Fragment, HashSet<c.h.h.a>> j = new ConcurrentHashMap<>();
    public final h0.a k = new b();
    public final q l = new q(this);
    public int m = -1;
    public n r = null;
    public n s = new c();
    public Runnable D = new d();

    public class a extends c.a.b {
        public a(boolean z) {
            super(z);
        }
    }

    public class b implements h0.a {
        public b() {
        }

        public void a(Fragment fragment, c.h.h.a aVar) {
            if (aVar.b()) {
                return;
            }
            r rVar = r.this;
            HashSet<c.h.h.a> hashSet = rVar.j.get(fragment);
            if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                rVar.j.remove(fragment);
                if (fragment.f187b < 3) {
                    rVar.e(fragment);
                    rVar.a(fragment, fragment.q());
                }
            }
        }

        public void b(Fragment fragment, c.h.h.a aVar) {
            r rVar = r.this;
            if (rVar.j.get(fragment) == null) {
                rVar.j.put(fragment, new HashSet<>());
            }
            rVar.j.get(fragment).add(aVar);
        }
    }

    public class c extends n {
        public c() {
        }

        @Override // c.k.d.n
        public Fragment a(ClassLoader classLoader, String str) {
            o<?> oVar = r.this.n;
            Context context = oVar.f1213c;
            if (oVar != null) {
                return Fragment.a(context, str, (Bundle) null);
            }
            throw null;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.this.d(true);
        }
    }

    public interface e {
        boolean a(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class f implements e {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1226c;

        public f(String str, int i, int i2) {
            this.a = str;
            this.f1225b = i;
            this.f1226c = i2;
        }

        @Override // c.k.d.r.e
        public boolean a(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = r.this.q;
            if (fragment == null || this.f1225b >= 0 || this.a != null || !fragment.i().j()) {
                return r.this.a(arrayList, arrayList2, this.a, this.f1225b, this.f1226c);
            }
            return false;
        }
    }

    public static class g implements Fragment.d {
        public final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.k.d.a f1228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1229c;

        public g(c.k.d.a aVar, boolean z) {
            this.a = z;
            this.f1228b = aVar;
        }

        public void a() {
            boolean z = this.f1229c > 0;
            for (Fragment fragment : this.f1228b.r.f1219c.c()) {
                fragment.a((Fragment.d) null);
                if (z) {
                    Fragment.b bVar = fragment.K;
                    if (bVar == null ? false : bVar.p) {
                        fragment.E();
                    }
                }
            }
            c.k.d.a aVar = this.f1228b;
            aVar.r.a(aVar, this.a, !z, true);
        }
    }

    public static boolean c(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public Fragment a(String str) {
        return this.f1219c.b(str);
    }

    public final void a() {
        this.f1218b = false;
        this.z.clear();
        this.y.clear();
    }

    public final void a(int i) {
        try {
            this.f1218b = true;
            this.f1219c.a(i);
            a(i, false);
            this.f1218b = false;
            d(true);
        } catch (Throwable th) {
            this.f1218b = false;
            throw th;
        }
    }

    public void a(int i, boolean z) {
        o<?> oVar;
        if (this.n == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.m) {
            this.m = i;
            Iterator<Fragment> it = this.f1219c.c().iterator();
            while (it.hasNext()) {
                m(it.next());
            }
            for (Fragment fragment : (ArrayList) this.f1219c.b()) {
                if (fragment != null && !fragment.L) {
                    m(fragment);
                }
            }
            m();
            if (this.t && (oVar = this.n) != null && this.m == 4) {
                c.k.d.e.this.g();
                this.t = false;
            }
        }
    }

    public void a(Configuration configuration) {
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                fragment.F = true;
                fragment.u.a(configuration);
            }
        }
    }

    public void a(Parcelable parcelable) {
        x xVar;
        if (parcelable == null) {
            return;
        }
        u uVar = (u) parcelable;
        if (uVar.f1232b == null) {
            return;
        }
        this.f1219c.f1250b.clear();
        for (w wVar : uVar.f1232b) {
            if (wVar != null) {
                Fragment fragment = this.C.f1236b.get(wVar.f1241c);
                if (fragment != null) {
                    if (c(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    xVar = new x(this.l, fragment, wVar);
                } else {
                    xVar = new x(this.l, this.n.f1213c.getClassLoader(), g(), wVar);
                }
                Fragment fragment2 = xVar.f1244b;
                fragment2.s = this;
                if (c(2)) {
                    StringBuilder sbA = d.a.a.a.a.a("restoreSaveState: active (");
                    sbA.append(fragment2.f);
                    sbA.append("): ");
                    sbA.append(fragment2);
                    Log.v("FragmentManager", sbA.toString());
                }
                xVar.a(this.n.f1213c.getClassLoader());
                this.f1219c.f1250b.put(xVar.f1244b.f, xVar);
                xVar.f1245c = this.m;
            }
        }
        for (Fragment fragment3 : this.C.f1236b.values()) {
            if (!this.f1219c.a(fragment3.f)) {
                if (c(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + uVar.f1232b);
                }
                a(fragment3, 1);
                fragment3.m = true;
                a(fragment3, -1);
            }
        }
        z zVar = this.f1219c;
        ArrayList<String> arrayList = uVar.f1233c;
        zVar.a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                Fragment fragmentB = zVar.b(str);
                if (fragmentB == null) {
                    throw new IllegalStateException(d.a.a.a.a.a("No instantiated fragment for (", str, ")"));
                }
                if (c(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentB);
                }
                zVar.a(fragmentB);
            }
        }
        if (uVar.f1234d != null) {
            this.f1220d = new ArrayList<>(uVar.f1234d.length);
            int i = 0;
            while (true) {
                c.k.d.b[] bVarArr = uVar.f1234d;
                if (i >= bVarArr.length) {
                    break;
                }
                c.k.d.b bVar = bVarArr[i];
                if (bVar == null) {
                    throw null;
                }
                c.k.d.a aVar = new c.k.d.a(this);
                int i2 = 0;
                int i3 = 0;
                while (i2 < bVar.f1150b.length) {
                    a0.a aVar2 = new a0.a();
                    int i4 = i2 + 1;
                    aVar2.a = bVar.f1150b[i2];
                    if (c(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i3 + " base fragment #" + bVar.f1150b[i4]);
                    }
                    String str2 = bVar.f1151c.get(i3);
                    aVar2.f1146b = str2 != null ? this.f1219c.b(str2) : null;
                    aVar2.g = c.n.f.b.values()[bVar.f1152d[i3]];
                    aVar2.h = c.n.f.b.values()[bVar.f1153e[i3]];
                    int[] iArr = bVar.f1150b;
                    int i5 = i4 + 1;
                    int i6 = iArr[i4];
                    aVar2.f1147c = i6;
                    int i7 = i5 + 1;
                    int i8 = iArr[i5];
                    aVar2.f1148d = i8;
                    int i9 = i7 + 1;
                    int i10 = iArr[i7];
                    aVar2.f1149e = i10;
                    int i11 = iArr[i9];
                    aVar2.f = i11;
                    aVar.f1142b = i6;
                    aVar.f1143c = i8;
                    aVar.f1144d = i10;
                    aVar.f1145e = i11;
                    aVar.a(aVar2);
                    i3++;
                    i2 = i9 + 1;
                }
                aVar.f = bVar.f;
                aVar.i = bVar.g;
                aVar.t = bVar.h;
                aVar.g = true;
                aVar.j = bVar.i;
                aVar.k = bVar.j;
                aVar.l = bVar.k;
                aVar.m = bVar.l;
                aVar.n = bVar.m;
                aVar.o = bVar.n;
                aVar.p = bVar.o;
                aVar.a(1);
                if (c(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + aVar.t + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new c.h.k.a("FragmentManager"));
                    aVar.a("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1220d.add(aVar);
                i++;
            }
        } else {
            this.f1220d = null;
        }
        this.i.set(uVar.f1235e);
        String str3 = uVar.f;
        if (str3 != null) {
            Fragment fragmentB2 = this.f1219c.b(str3);
            this.q = fragmentB2;
            g(fragmentB2);
        }
    }

    public void a(Menu menu) {
        if (this.m < 1) {
            return;
        }
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null && !fragment.z) {
                fragment.u.a(menu);
            }
        }
    }

    public void a(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        l(fragment);
        if (fragment.A) {
            return;
        }
        this.f1219c.a(fragment);
        fragment.m = false;
        if (fragment.H == null) {
            fragment.M = false;
        }
        if (j(fragment)) {
            this.t = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0210  */
    /* JADX WARN: Code duplicated, block: B:108:0x0224  */
    /* JADX WARN: Code duplicated, block: B:111:0x0242  */
    /* JADX WARN: Code duplicated, block: B:113:0x0254  */
    /* JADX WARN: Code duplicated, block: B:116:0x026f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0279  */
    /* JADX WARN: Code duplicated, block: B:121:0x027f  */
    /* JADX WARN: Code duplicated, block: B:125:0x028f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0293 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0295  */
    /* JADX WARN: Code duplicated, block: B:130:0x029e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0313  */
    /* JADX WARN: Code duplicated, block: B:145:0x0321  */
    /* JADX WARN: Code duplicated, block: B:148:0x032e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0360  */
    /* JADX WARN: Code duplicated, block: B:158:0x0369  */
    /* JADX WARN: Code duplicated, block: B:161:0x0389  */
    /* JADX WARN: Code duplicated, block: B:163:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:179:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:182:0x040a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0415  */
    /* JADX WARN: Code duplicated, block: B:186:0x042f  */
    /* JADX WARN: Code duplicated, block: B:189:0x043d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0443  */
    /* JADX WARN: Code duplicated, block: B:194:0x046c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0608  */
    /* JADX WARN: Code duplicated, block: B:268:0x0619  */
    /* JADX WARN: Code duplicated, block: B:271:0x061d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0629  */
    /* JADX WARN: Code duplicated, block: B:288:0x0648  */
    /* JADX WARN: Code duplicated, block: B:291:0x0655  */
    /* JADX WARN: Code duplicated, block: B:293:0x065c  */
    /* JADX WARN: Code duplicated, block: B:296:0x0674  */
    /* JADX WARN: Code duplicated, block: B:299:0x0686  */
    /* JADX WARN: Code duplicated, block: B:306:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:310:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:311:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:313:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:319:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:325:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:327:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:329:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:330:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:332:0x0704  */
    /* JADX WARN: Code duplicated, block: B:333:0x070d  */
    /* JADX WARN: Code duplicated, block: B:336:0x0712  */
    /* JADX WARN: Code duplicated, block: B:338:0x0716  */
    /* JADX WARN: Code duplicated, block: B:340:0x071d  */
    /* JADX WARN: Code duplicated, block: B:343:0x073d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0753  */
    /* JADX WARN: Code duplicated, block: B:348:0x077c  */
    /* JADX WARN: Code duplicated, block: B:349:0x077d  */
    /* JADX WARN: Code duplicated, block: B:350:0x0782  */
    /* JADX WARN: Code duplicated, block: B:383:0x02a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x068e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x069a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:293:0x065c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:340:0x071d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v156 */
    /* JADX WARN: Type inference failed for: r1v157 */
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.LayoutInflater, androidx.fragment.app.Fragment, c.k.d.o<?>, c.k.d.r, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(Fragment fragment, int i) {
        ?? r1;
        boolean z;
        boolean z2;
        Fragment fragment2;
        z zVar;
        Fragment fragment3;
        String str;
        Fragment fragment4;
        o<?> oVar;
        v vVar;
        Fragment fragment5;
        boolean z3;
        boolean z4;
        Context context;
        boolean z5;
        Fragment fragment6;
        v vVar2;
        c.n.y yVar;
        Fragment fragmentB;
        boolean z6;
        ViewGroup viewGroup;
        boolean z7;
        Object obj;
        Parcelable parcelable;
        k kVar;
        Fragment fragment7;
        Fragment fragment8;
        View view;
        SparseArray<Parcelable> sparseArray;
        Fragment fragment9;
        ViewGroup viewGroup2;
        View view2;
        Fragment fragment10;
        Fragment fragment11;
        boolean z8;
        int i2;
        Fragment fragment12;
        String resourceName;
        Fragment fragment13;
        View view3;
        Fragment fragment14;
        Fragment fragment15;
        Fragment fragment16;
        x xVar = this.f1219c.f1250b.get(fragment.f);
        if (xVar == null) {
            xVar = new x(this.l, fragment);
            xVar.f1245c = 1;
        }
        x xVar2 = xVar;
        int iMin = xVar2.f1245c;
        Fragment fragment17 = xVar2.f1244b;
        if (fragment17.n) {
            iMin = fragment17.o ? Math.max(iMin, 1) : iMin < 2 ? Math.min(iMin, fragment17.f187b) : Math.min(iMin, 1);
        }
        if (!xVar2.f1244b.l) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment18 = xVar2.f1244b;
        if (fragment18.m) {
            iMin = fragment18.v() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        Fragment fragment19 = xVar2.f1244b;
        if (fragment19.I && fragment19.f187b < 3) {
            iMin = Math.min(iMin, 2);
        }
        int iOrdinal = xVar2.f1244b.Q.ordinal();
        if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 3);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        int iMin2 = Math.min(i, iMin);
        int i3 = fragment.f187b;
        ?? r4 = 0;
        Object obj2 = null;
        Object obj3 = null;
        ?? r5 = 0;
        if (i3 <= iMin2) {
            if (i3 < iMin2 && !this.j.isEmpty()) {
                d(fragment);
            }
            int i4 = fragment.f187b;
            if (i4 != -1) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                            }
                        }
                        if (iMin2 > 3) {
                            if (c(3)) {
                                d.a.a.a.a.a(d.a.a.a.a.a("moveto RESUMED: "), xVar2.f1244b, "FragmentManager");
                            }
                            fragment16 = xVar2.f1244b;
                            fragment16.u.i();
                            fragment16.u.d(true);
                            fragment16.f187b = 4;
                            fragment16.F = false;
                            fragment16.F = true;
                            fragment16.R.a(c.n.f.a.ON_RESUME);
                            if (fragment16.H != null) {
                                fragment16.S.f1211b.a(c.n.f.a.ON_RESUME);
                            }
                            r rVar = fragment16.u;
                            rVar.u = false;
                            rVar.v = false;
                            rVar.a(4);
                            xVar2.a.d(xVar2.f1244b, false);
                            Fragment fragment20 = xVar2.f1244b;
                            fragment20.f188c = null;
                            fragment20.f189d = null;
                        }
                    }
                    if (iMin2 > 2) {
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("moveto STARTED: "), xVar2.f1244b, "FragmentManager");
                        }
                        fragment15 = xVar2.f1244b;
                        fragment15.u.i();
                        fragment15.u.d(true);
                        fragment15.f187b = 3;
                        fragment15.F = false;
                        fragment15.z();
                        if (!fragment15.F) {
                            throw new o0(d.a.a.a.a.a("Fragment ", fragment15, " did not call through to super.onStart()"));
                        }
                        fragment15.R.a(c.n.f.a.ON_START);
                        if (fragment15.H != null) {
                            fragment15.S.f1211b.a(c.n.f.a.ON_START);
                        }
                        r rVar2 = fragment15.u;
                        rVar2.u = false;
                        rVar2.v = false;
                        rVar2.a(3);
                        xVar2.a.e(xVar2.f1244b, false);
                    }
                    if (iMin2 > 3) {
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("moveto RESUMED: "), xVar2.f1244b, "FragmentManager");
                        }
                        fragment16 = xVar2.f1244b;
                        fragment16.u.i();
                        fragment16.u.d(true);
                        fragment16.f187b = 4;
                        fragment16.F = false;
                        fragment16.F = true;
                        fragment16.R.a(c.n.f.a.ON_RESUME);
                        if (fragment16.H != null) {
                            fragment16.S.f1211b.a(c.n.f.a.ON_RESUME);
                        }
                        r rVar3 = fragment16.u;
                        rVar3.u = false;
                        rVar3.v = false;
                        rVar3.a(4);
                        xVar2.a.d(xVar2.f1244b, false);
                        Fragment fragment21 = xVar2.f1244b;
                        fragment21.f188c = null;
                        fragment21.f189d = null;
                    }
                }
                if (iMin2 > -1) {
                    fragment13 = xVar2.f1244b;
                    if (fragment13.n && fragment13.o && !fragment13.q) {
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("moveto CREATE_VIEW: "), xVar2.f1244b, "FragmentManager");
                        }
                        Fragment fragment22 = xVar2.f1244b;
                        fragment22.b(fragment22.e(fragment22.f188c), null, xVar2.f1244b.f188c);
                        view3 = xVar2.f1244b.H;
                        if (view3 != null) {
                            view3.setSaveFromParentEnabled(false);
                            Fragment fragment23 = xVar2.f1244b;
                            fragment23.H.setTag(c.k.b.fragment_container_view_tag, fragment23);
                            fragment14 = xVar2.f1244b;
                            if (fragment14.z) {
                                fragment14.H.setVisibility(8);
                            }
                            Fragment fragment24 = xVar2.f1244b;
                            fragment24.a(fragment24.H, fragment24.f188c);
                            q qVar = xVar2.a;
                            Fragment fragment25 = xVar2.f1244b;
                            qVar.a(fragment25, fragment25.H, fragment25.f188c, false);
                        }
                    }
                }
                if (iMin2 > 1) {
                    kVar = this.o;
                    if (!xVar2.f1244b.n) {
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("moveto CREATE_VIEW: "), xVar2.f1244b, "FragmentManager");
                        }
                        fragment9 = xVar2.f1244b;
                        viewGroup2 = fragment9.G;
                        if (viewGroup2 == null) {
                            i2 = fragment9.x;
                            if (i2 != 0) {
                                viewGroup2 = null;
                            } else {
                                if (i2 != -1) {
                                    StringBuilder sbA = d.a.a.a.a.a("Cannot create fragment ");
                                    sbA.append(xVar2.f1244b);
                                    sbA.append(" for a container view with no id");
                                    throw new IllegalArgumentException(sbA.toString());
                                }
                                viewGroup2 = (ViewGroup) kVar.a(i2);
                                if (viewGroup2 == null) {
                                    fragment12 = xVar2.f1244b;
                                    if (!fragment12.p) {
                                        try {
                                            resourceName = fragment12.o().getResourceName(xVar2.f1244b.x);
                                        } catch (Resources.NotFoundException unused) {
                                            resourceName = "unknown";
                                        }
                                        StringBuilder sbA2 = d.a.a.a.a.a("No view found for id 0x");
                                        sbA2.append(Integer.toHexString(xVar2.f1244b.x));
                                        sbA2.append(" (");
                                        sbA2.append(resourceName);
                                        sbA2.append(") for fragment ");
                                        sbA2.append(xVar2.f1244b);
                                        throw new IllegalArgumentException(sbA2.toString());
                                    }
                                }
                            }
                        }
                        Fragment fragment26 = xVar2.f1244b;
                        fragment26.G = viewGroup2;
                        fragment26.b(fragment26.e(fragment26.f188c), viewGroup2, xVar2.f1244b.f188c);
                        view2 = xVar2.f1244b.H;
                        if (view2 != null) {
                            view2.setSaveFromParentEnabled(false);
                            Fragment fragment27 = xVar2.f1244b;
                            fragment27.H.setTag(c.k.b.fragment_container_view_tag, fragment27);
                            if (viewGroup2 != null) {
                                viewGroup2.addView(xVar2.f1244b.H);
                            }
                            fragment10 = xVar2.f1244b;
                            if (fragment10.z) {
                                fragment10.H.setVisibility(8);
                            }
                            c.h.l.p.D(xVar2.f1244b.H);
                            Fragment fragment28 = xVar2.f1244b;
                            fragment28.a(fragment28.H, fragment28.f188c);
                            q qVar2 = xVar2.a;
                            Fragment fragment29 = xVar2.f1244b;
                            qVar2.a(fragment29, fragment29.H, fragment29.f188c, false);
                            fragment11 = xVar2.f1244b;
                            if (fragment11.H.getVisibility() == 0 || xVar2.f1244b.G == null) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            fragment11.L = z8;
                        }
                    }
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto ACTIVITY_CREATED: "), xVar2.f1244b, "FragmentManager");
                    }
                    fragment7 = xVar2.f1244b;
                    Bundle bundle = fragment7.f188c;
                    fragment7.u.i();
                    fragment7.f187b = 2;
                    fragment7.F = false;
                    fragment7.a(bundle);
                    if (fragment7.F) {
                        throw new o0(d.a.a.a.a.a("Fragment ", fragment7, " did not call through to super.onActivityCreated()"));
                    }
                    r rVar4 = fragment7.u;
                    rVar4.u = false;
                    rVar4.v = false;
                    rVar4.a(2);
                    q qVar3 = xVar2.a;
                    Fragment fragment30 = xVar2.f1244b;
                    qVar3.a(fragment30, fragment30.f188c, false);
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto RESTORE_VIEW_STATE: "), xVar2.f1244b, "FragmentManager");
                    }
                    fragment8 = xVar2.f1244b;
                    view = fragment8.H;
                    if (view != null) {
                        sparseArray = fragment8.f189d;
                        if (sparseArray != null) {
                            view.restoreHierarchyState(sparseArray);
                            fragment8.f189d = null;
                        }
                        fragment8.F = false;
                        fragment8.F = true;
                        if (fragment8.H != null) {
                            fragment8.S.f1211b.a(c.n.f.a.ON_CREATE);
                        }
                    }
                    xVar2.f1244b.f188c = null;
                }
                if (iMin2 > 2) {
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto STARTED: "), xVar2.f1244b, "FragmentManager");
                    }
                    fragment15 = xVar2.f1244b;
                    fragment15.u.i();
                    fragment15.u.d(true);
                    fragment15.f187b = 3;
                    fragment15.F = false;
                    fragment15.z();
                    if (!fragment15.F) {
                        throw new o0(d.a.a.a.a.a("Fragment ", fragment15, " did not call through to super.onStart()"));
                    }
                    fragment15.R.a(c.n.f.a.ON_START);
                    if (fragment15.H != null) {
                        fragment15.S.f1211b.a(c.n.f.a.ON_START);
                    }
                    r rVar5 = fragment15.u;
                    rVar5.u = false;
                    rVar5.v = false;
                    rVar5.a(3);
                    xVar2.a.e(xVar2.f1244b, false);
                }
                if (iMin2 > 3) {
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto RESUMED: "), xVar2.f1244b, "FragmentManager");
                    }
                    fragment16 = xVar2.f1244b;
                    fragment16.u.i();
                    fragment16.u.d(true);
                    fragment16.f187b = 4;
                    fragment16.F = false;
                    fragment16.F = true;
                    fragment16.R.a(c.n.f.a.ON_RESUME);
                    if (fragment16.H != null) {
                        fragment16.S.f1211b.a(c.n.f.a.ON_RESUME);
                    }
                    r rVar6 = fragment16.u;
                    rVar6.u = false;
                    rVar6.v = false;
                    rVar6.a(4);
                    xVar2.a.d(xVar2.f1244b, false);
                    Fragment fragment210 = xVar2.f1244b;
                    fragment210.f188c = null;
                    fragment210.f189d = null;
                }
            } else if (iMin2 > -1) {
                if (c(3)) {
                    Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
                }
                Fragment fragment31 = fragment.h;
                if (fragment31 != null) {
                    if (!fragment31.equals(a(fragment31.f))) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.h + " that does not belong to this FragmentManager!");
                    }
                    Fragment fragment32 = fragment.h;
                    if (fragment32.f187b < 1) {
                        a(fragment32, 1);
                    }
                    fragment.i = fragment.h.f;
                    fragment.h = null;
                }
                String str2 = fragment.i;
                if (str2 != null) {
                    Fragment fragmentB2 = this.f1219c.b(str2);
                    if (fragmentB2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Fragment ");
                        sb.append(fragment);
                        sb.append(" declared target fragment ");
                        throw new IllegalStateException(d.a.a.a.a.a(sb, fragment.i, " that does not belong to this FragmentManager!"));
                    }
                    if (fragmentB2.f187b < 1) {
                        a(fragmentB2, 1);
                    }
                }
                o<?> oVar2 = this.n;
                Fragment fragment33 = this.p;
                Fragment fragment34 = xVar2.f1244b;
                fragment34.t = oVar2;
                fragment34.v = fragment33;
                fragment34.s = this;
                xVar2.a.b(fragment34, oVar2.f1213c, false);
                Fragment fragment35 = xVar2.f1244b;
                fragment35.u.a(fragment35.t, new c.k.d.d(fragment35), fragment35);
                fragment35.f187b = 0;
                fragment35.F = false;
                fragment35.a(fragment35.t.f1213c);
                if (!fragment35.F) {
                    throw new o0(d.a.a.a.a.a("Fragment ", fragment35, " did not call through to super.onAttach()"));
                }
                if (xVar2.f1244b.v == null && c.k.d.e.this == null) {
                    throw null;
                }
                xVar2.a.a(xVar2.f1244b, oVar2.f1213c, false);
            }
            if (iMin2 > 0) {
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("moveto CREATED: "), xVar2.f1244b, "FragmentManager");
                }
                Fragment fragment36 = xVar2.f1244b;
                if (fragment36.P) {
                    Bundle bundle2 = fragment36.f188c;
                    if (bundle2 != null && (parcelable = bundle2.getParcelable("android:support:fragments")) != null) {
                        fragment36.u.a(parcelable);
                        fragment36.u.b();
                    }
                    xVar2.f1244b.f187b = 1;
                } else {
                    xVar2.a.c(fragment36, fragment36.f188c, false);
                    Fragment fragment37 = xVar2.f1244b;
                    Bundle bundle3 = fragment37.f188c;
                    fragment37.u.i();
                    fragment37.f187b = 1;
                    fragment37.F = false;
                    fragment37.U.a(bundle3);
                    fragment37.b(bundle3);
                    fragment37.P = true;
                    if (!fragment37.F) {
                        throw new o0(d.a.a.a.a.a("Fragment ", fragment37, " did not call through to super.onCreate()"));
                    }
                    fragment37.R.a(c.n.f.a.ON_CREATE);
                    q qVar4 = xVar2.a;
                    Fragment fragment38 = xVar2.f1244b;
                    qVar4.b(fragment38, fragment38.f188c, false);
                }
            }
            if (iMin2 > -1) {
                fragment13 = xVar2.f1244b;
                if (fragment13.n) {
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto CREATE_VIEW: "), xVar2.f1244b, "FragmentManager");
                    }
                    Fragment fragment211 = xVar2.f1244b;
                    fragment211.b(fragment211.e(fragment211.f188c), null, xVar2.f1244b.f188c);
                    view3 = xVar2.f1244b.H;
                    if (view3 != null) {
                        view3.setSaveFromParentEnabled(false);
                        Fragment fragment212 = xVar2.f1244b;
                        fragment212.H.setTag(c.k.b.fragment_container_view_tag, fragment212);
                        fragment14 = xVar2.f1244b;
                        if (fragment14.z) {
                            fragment14.H.setVisibility(8);
                        }
                        Fragment fragment213 = xVar2.f1244b;
                        fragment213.a(fragment213.H, fragment213.f188c);
                        q qVar5 = xVar2.a;
                        Fragment fragment214 = xVar2.f1244b;
                        qVar5.a(fragment214, fragment214.H, fragment214.f188c, false);
                    }
                }
            }
            if (iMin2 > 1) {
                kVar = this.o;
                if (!xVar2.f1244b.n) {
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("moveto CREATE_VIEW: "), xVar2.f1244b, "FragmentManager");
                    }
                    fragment9 = xVar2.f1244b;
                    viewGroup2 = fragment9.G;
                    if (viewGroup2 == null) {
                        i2 = fragment9.x;
                        if (i2 != 0) {
                            viewGroup2 = null;
                        } else {
                            if (i2 != -1) {
                                StringBuilder sbA3 = d.a.a.a.a.a("Cannot create fragment ");
                                sbA3.append(xVar2.f1244b);
                                sbA3.append(" for a container view with no id");
                                throw new IllegalArgumentException(sbA3.toString());
                            }
                            viewGroup2 = (ViewGroup) kVar.a(i2);
                            if (viewGroup2 == null) {
                                fragment12 = xVar2.f1244b;
                                if (!fragment12.p) {
                                    resourceName = fragment12.o().getResourceName(xVar2.f1244b.x);
                                    StringBuilder sbA4 = d.a.a.a.a.a("No view found for id 0x");
                                    sbA4.append(Integer.toHexString(xVar2.f1244b.x));
                                    sbA4.append(" (");
                                    sbA4.append(resourceName);
                                    sbA4.append(") for fragment ");
                                    sbA4.append(xVar2.f1244b);
                                    throw new IllegalArgumentException(sbA4.toString());
                                }
                            }
                        }
                    }
                    Fragment fragment215 = xVar2.f1244b;
                    fragment215.G = viewGroup2;
                    fragment215.b(fragment215.e(fragment215.f188c), viewGroup2, xVar2.f1244b.f188c);
                    view2 = xVar2.f1244b.H;
                    if (view2 != null) {
                        view2.setSaveFromParentEnabled(false);
                        Fragment fragment216 = xVar2.f1244b;
                        fragment216.H.setTag(c.k.b.fragment_container_view_tag, fragment216);
                        if (viewGroup2 != null) {
                            viewGroup2.addView(xVar2.f1244b.H);
                        }
                        fragment10 = xVar2.f1244b;
                        if (fragment10.z) {
                            fragment10.H.setVisibility(8);
                        }
                        c.h.l.p.D(xVar2.f1244b.H);
                        Fragment fragment217 = xVar2.f1244b;
                        fragment217.a(fragment217.H, fragment217.f188c);
                        q qVar6 = xVar2.a;
                        Fragment fragment218 = xVar2.f1244b;
                        qVar6.a(fragment218, fragment218.H, fragment218.f188c, false);
                        fragment11 = xVar2.f1244b;
                        if (fragment11.H.getVisibility() == 0) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        fragment11.L = z8;
                    }
                }
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("moveto ACTIVITY_CREATED: "), xVar2.f1244b, "FragmentManager");
                }
                fragment7 = xVar2.f1244b;
                Bundle bundle4 = fragment7.f188c;
                fragment7.u.i();
                fragment7.f187b = 2;
                fragment7.F = false;
                fragment7.a(bundle4);
                if (fragment7.F) {
                    throw new o0(d.a.a.a.a.a("Fragment ", fragment7, " did not call through to super.onActivityCreated()"));
                }
                r rVar7 = fragment7.u;
                rVar7.u = false;
                rVar7.v = false;
                rVar7.a(2);
                q qVar7 = xVar2.a;
                Fragment fragment39 = xVar2.f1244b;
                qVar7.a(fragment39, fragment39.f188c, false);
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("moveto RESTORE_VIEW_STATE: "), xVar2.f1244b, "FragmentManager");
                }
                fragment8 = xVar2.f1244b;
                view = fragment8.H;
                if (view != null) {
                    sparseArray = fragment8.f189d;
                    if (sparseArray != null) {
                        view.restoreHierarchyState(sparseArray);
                        fragment8.f189d = null;
                    }
                    fragment8.F = false;
                    fragment8.F = true;
                    if (fragment8.H != null) {
                        fragment8.S.f1211b.a(c.n.f.a.ON_CREATE);
                    }
                }
                xVar2.f1244b.f188c = null;
            }
            if (iMin2 > 2) {
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("moveto STARTED: "), xVar2.f1244b, "FragmentManager");
                }
                fragment15 = xVar2.f1244b;
                fragment15.u.i();
                fragment15.u.d(true);
                fragment15.f187b = 3;
                fragment15.F = false;
                fragment15.z();
                if (!fragment15.F) {
                    throw new o0(d.a.a.a.a.a("Fragment ", fragment15, " did not call through to super.onStart()"));
                }
                fragment15.R.a(c.n.f.a.ON_START);
                if (fragment15.H != null) {
                    fragment15.S.f1211b.a(c.n.f.a.ON_START);
                }
                r rVar8 = fragment15.u;
                rVar8.u = false;
                rVar8.v = false;
                rVar8.a(3);
                xVar2.a.e(xVar2.f1244b, false);
            }
            if (iMin2 > 3) {
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("moveto RESUMED: "), xVar2.f1244b, "FragmentManager");
                }
                fragment16 = xVar2.f1244b;
                fragment16.u.i();
                fragment16.u.d(true);
                fragment16.f187b = 4;
                fragment16.F = false;
                fragment16.F = true;
                fragment16.R.a(c.n.f.a.ON_RESUME);
                if (fragment16.H != null) {
                    fragment16.S.f1211b.a(c.n.f.a.ON_RESUME);
                }
                r rVar9 = fragment16.u;
                rVar9.u = false;
                rVar9.v = false;
                rVar9.a(4);
                xVar2.a.d(xVar2.f1244b, false);
                Fragment fragment219 = xVar2.f1244b;
                fragment219.f188c = null;
                fragment219.f189d = null;
            }
        } else if (i3 > iMin2) {
            if (i3 == 0) {
                r1 = 0;
            } else if (i3 == 1) {
                z = false;
                r1 = z;
                r4 = r5;
                if (iMin2 < 1) {
                    if (fragment.m || fragment.v()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2 || this.C.a(fragment)) {
                        fragment2 = xVar2.f1244b;
                        if (this.f1219c.a(fragment2.f)) {
                            if (c(2)) {
                                Log.v("FragmentManager", "Removed fragment from active set " + fragment2);
                            }
                            zVar = this.f1219c;
                            if (zVar == null) {
                                throw r5;
                            }
                            fragment3 = xVar2.f1244b;
                            for (x xVar3 : zVar.f1250b.values()) {
                                if (xVar3 != null) {
                                    fragment4 = xVar3.f1244b;
                                    if (fragment3.f.equals(fragment4.i)) {
                                        fragment4.h = fragment3;
                                        fragment4.i = r5;
                                    }
                                }
                            }
                            zVar.f1250b.put(fragment3.f, r5);
                            str = fragment3.i;
                            if (str != null) {
                                fragment3.h = zVar.b(str);
                            }
                            p(fragment2);
                        }
                    } else {
                        String str3 = fragment.i;
                        if (str3 != null && (fragmentB = this.f1219c.b(str3)) != null && fragmentB.B) {
                            fragment.h = fragmentB;
                        }
                    }
                    if (this.j.get(fragment) != null) {
                        fragment.c(iMin2);
                        iMin2 = 1;
                        r1 = z;
                        r4 = r5;
                    } else {
                        oVar = this.n;
                        vVar = this.C;
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("movefrom CREATED: "), xVar2.f1244b, "FragmentManager");
                        }
                        fragment5 = xVar2.f1244b;
                        if (fragment5.m || fragment5.v()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z3 || vVar.a(xVar2.f1244b)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            if (oVar instanceof c.n.z) {
                                z5 = vVar.f;
                            } else {
                                context = oVar.f1213c;
                                if (context instanceof Activity) {
                                    z5 = !((Activity) context).isChangingConfigurations();
                                } else {
                                    z5 = true;
                                }
                            }
                            if (z3 || z5) {
                                fragment6 = xVar2.f1244b;
                                if (vVar == null) {
                                    throw r5;
                                }
                                if (c(3)) {
                                    Log.d("FragmentManager", "Clearing non-config state for " + fragment6);
                                }
                                vVar2 = vVar.f1237c.get(fragment6.f);
                                if (vVar2 != null) {
                                    vVar2.b();
                                    vVar.f1237c.remove(fragment6.f);
                                }
                                yVar = vVar.f1238d.get(fragment6.f);
                                if (yVar != null) {
                                    yVar.a();
                                    vVar.f1238d.remove(fragment6.f);
                                }
                            }
                            Fragment fragment40 = xVar2.f1244b;
                            fragment40.u.c();
                            fragment40.R.a(c.n.f.a.ON_DESTROY);
                            fragment40.f187b = z ? 1 : 0;
                            fragment40.F = z;
                            fragment40.P = z;
                            fragment40.F = true;
                            xVar2.a.a(xVar2.f1244b, z);
                            r1 = z;
                            r4 = r5;
                        } else {
                            xVar2.f1244b.f187b = z ? 1 : 0;
                            r1 = z;
                            r4 = r5;
                        }
                    }
                }
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            if (iMin2 < 4) {
                                if (c(3)) {
                                    d.a.a.a.a.a(d.a.a.a.a.a("movefrom RESUMED: "), xVar2.f1244b, "FragmentManager");
                                }
                                Fragment fragment41 = xVar2.f1244b;
                                fragment41.u.a(3);
                                if (fragment41.H != null) {
                                    fragment41.S.f1211b.a(c.n.f.a.ON_PAUSE);
                                }
                                fragment41.R.a(c.n.f.a.ON_PAUSE);
                                fragment41.f187b = 3;
                                fragment41.F = false;
                                fragment41.F = true;
                                xVar2.a.c(xVar2.f1244b, false);
                            }
                        }
                    }
                    if (iMin2 < 3) {
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("movefrom STARTED: "), xVar2.f1244b, "FragmentManager");
                        }
                        Fragment fragment42 = xVar2.f1244b;
                        r rVar10 = fragment42.u;
                        rVar10.v = true;
                        rVar10.a(2);
                        if (fragment42.H != null) {
                            fragment42.S.f1211b.a(c.n.f.a.ON_STOP);
                        }
                        fragment42.R.a(c.n.f.a.ON_STOP);
                        fragment42.f187b = 2;
                        fragment42.F = false;
                        fragment42.A();
                        if (!fragment42.F) {
                            throw new o0(d.a.a.a.a.a("Fragment ", fragment42, " did not call through to super.onStop()"));
                        }
                        xVar2.a.f(xVar2.f1244b, false);
                    }
                }
                if (iMin2 < 2) {
                    if (c(3)) {
                        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                    }
                    if (fragment.H != null && (!c.k.d.e.this.isFinishing()) && fragment.f189d == null) {
                        xVar2.b();
                    }
                    View view4 = fragment.H;
                    if (view4 == null || (viewGroup = fragment.G) == null) {
                        z6 = false;
                    } else {
                        viewGroup.endViewTransition(view4);
                        fragment.H.clearAnimation();
                        if (fragment.w()) {
                            z6 = false;
                        } else {
                            i iVarA = (this.m <= -1 || this.w || fragment.H.getVisibility() != 0 || fragment.N < 0.0f) ? null : b.a.a.a.a.a(this.n.f1213c, this.o, fragment, false);
                            fragment.N = 0.0f;
                            ViewGroup viewGroup3 = fragment.G;
                            View view5 = fragment.H;
                            if (iVarA != null) {
                                fragment.c(iMin2);
                                h0.a aVar = this.k;
                                View view6 = fragment.H;
                                ViewGroup viewGroup4 = fragment.G;
                                viewGroup4.startViewTransition(view6);
                                c.h.h.a aVar2 = new c.h.h.a();
                                aVar2.a(new c.k.d.f(fragment));
                                b bVar = (b) aVar;
                                bVar.b(fragment, aVar2);
                                if (iVarA.a != null) {
                                    j jVar = new j(iVarA.a, viewGroup4, view6);
                                    fragment.a(fragment.H);
                                    jVar.setAnimationListener(new c.k.d.g(viewGroup4, fragment, bVar, aVar2));
                                    fragment.H.startAnimation(jVar);
                                    z7 = false;
                                    obj = null;
                                } else {
                                    Animator animator = iVarA.f1190b;
                                    fragment.a(animator);
                                    animator.addListener(new h(viewGroup4, view6, fragment, bVar, aVar2));
                                    animator.setTarget(fragment.H);
                                    animator.start();
                                    obj2 = null;
                                    z7 = false;
                                    obj = obj2;
                                }
                            } else {
                                z7 = false;
                                obj = obj2;
                            }
                            viewGroup3.removeView(view5);
                            z6 = z7;
                            obj3 = obj;
                            if (viewGroup3 != fragment.G) {
                                return;
                            }
                        }
                    }
                    if (this.j.get(fragment) == null) {
                        e(fragment);
                        z = z6;
                        r5 = obj3;
                    } else {
                        fragment.c(iMin2);
                        z = z6;
                        r5 = obj3;
                    }
                } else {
                    z = false;
                }
                r1 = z;
                r4 = r5;
                if (iMin2 < 1) {
                    if (fragment.m) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        fragment2 = xVar2.f1244b;
                        if (this.f1219c.a(fragment2.f)) {
                            if (c(2)) {
                                Log.v("FragmentManager", "Removed fragment from active set " + fragment2);
                            }
                            zVar = this.f1219c;
                            if (zVar == null) {
                                throw r5;
                            }
                            fragment3 = xVar2.f1244b;
                            while (r6.hasNext()) {
                                if (xVar3 != null) {
                                    fragment4 = xVar3.f1244b;
                                    if (fragment3.f.equals(fragment4.i)) {
                                        fragment4.h = fragment3;
                                        fragment4.i = r5;
                                    }
                                }
                            }
                            zVar.f1250b.put(fragment3.f, r5);
                            str = fragment3.i;
                            if (str != null) {
                                fragment3.h = zVar.b(str);
                            }
                            p(fragment2);
                        }
                    } else {
                        fragment2 = xVar2.f1244b;
                        if (this.f1219c.a(fragment2.f)) {
                            if (c(2)) {
                                Log.v("FragmentManager", "Removed fragment from active set " + fragment2);
                            }
                            zVar = this.f1219c;
                            if (zVar == null) {
                                throw r5;
                            }
                            fragment3 = xVar2.f1244b;
                            while (r6.hasNext()) {
                                if (xVar3 != null) {
                                    fragment4 = xVar3.f1244b;
                                    if (fragment3.f.equals(fragment4.i)) {
                                        fragment4.h = fragment3;
                                        fragment4.i = r5;
                                    }
                                }
                            }
                            zVar.f1250b.put(fragment3.f, r5);
                            str = fragment3.i;
                            if (str != null) {
                                fragment3.h = zVar.b(str);
                            }
                            p(fragment2);
                        }
                    }
                    if (this.j.get(fragment) != null) {
                        fragment.c(iMin2);
                        iMin2 = 1;
                        r1 = z;
                        r4 = r5;
                    } else {
                        oVar = this.n;
                        vVar = this.C;
                        if (c(3)) {
                            d.a.a.a.a.a(d.a.a.a.a.a("movefrom CREATED: "), xVar2.f1244b, "FragmentManager");
                        }
                        fragment5 = xVar2.f1244b;
                        if (fragment5.m) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            if (oVar instanceof c.n.z) {
                                z5 = vVar.f;
                            } else {
                                context = oVar.f1213c;
                                if (context instanceof Activity) {
                                    z5 = !((Activity) context).isChangingConfigurations();
                                } else {
                                    z5 = true;
                                }
                            }
                            if (z3) {
                                fragment6 = xVar2.f1244b;
                                if (vVar == null) {
                                    throw r5;
                                }
                                if (c(3)) {
                                    Log.d("FragmentManager", "Clearing non-config state for " + fragment6);
                                }
                                vVar2 = vVar.f1237c.get(fragment6.f);
                                if (vVar2 != null) {
                                    vVar2.b();
                                    vVar.f1237c.remove(fragment6.f);
                                }
                                yVar = vVar.f1238d.get(fragment6.f);
                                if (yVar != null) {
                                    yVar.a();
                                    vVar.f1238d.remove(fragment6.f);
                                }
                            } else {
                                fragment6 = xVar2.f1244b;
                                if (vVar == null) {
                                    throw r5;
                                }
                                if (c(3)) {
                                    Log.d("FragmentManager", "Clearing non-config state for " + fragment6);
                                }
                                vVar2 = vVar.f1237c.get(fragment6.f);
                                if (vVar2 != null) {
                                    vVar2.b();
                                    vVar.f1237c.remove(fragment6.f);
                                }
                                yVar = vVar.f1238d.get(fragment6.f);
                                if (yVar != null) {
                                    yVar.a();
                                    vVar.f1238d.remove(fragment6.f);
                                }
                            }
                            Fragment fragment43 = xVar2.f1244b;
                            fragment43.u.c();
                            fragment43.R.a(c.n.f.a.ON_DESTROY);
                            fragment43.f187b = z ? 1 : 0;
                            fragment43.F = z;
                            fragment43.P = z;
                            fragment43.F = true;
                            xVar2.a.a(xVar2.f1244b, z);
                            r1 = z;
                            r4 = r5;
                        } else {
                            xVar2.f1244b.f187b = z ? 1 : 0;
                            r1 = z;
                            r4 = r5;
                        }
                    }
                }
            }
            if (iMin2 < 0) {
                v vVar3 = this.C;
                if (c(3)) {
                    d.a.a.a.a.a(d.a.a.a.a.a("movefrom ATTACHED: "), xVar2.f1244b, "FragmentManager");
                }
                Fragment fragment44 = xVar2.f1244b;
                fragment44.f187b = -1;
                fragment44.F = r1;
                fragment44.y();
                fragment44.O = r4;
                if (!fragment44.F) {
                    throw new o0(d.a.a.a.a.a("Fragment ", fragment44, " did not call through to super.onDetach()"));
                }
                r rVar11 = fragment44.u;
                if (!rVar11.w) {
                    rVar11.c();
                    fragment44.u = new t();
                }
                xVar2.a.b(xVar2.f1244b, r1);
                Fragment fragment45 = xVar2.f1244b;
                fragment45.f187b = -1;
                fragment45.t = r4;
                fragment45.v = r4;
                fragment45.s = r4;
                if ((fragment45.m && !fragment45.v()) || vVar3.a(xVar2.f1244b)) {
                    if (c(3)) {
                        d.a.a.a.a.a(d.a.a.a.a.a("initState called for fragment: "), xVar2.f1244b, "FragmentManager");
                    }
                    Fragment fragment46 = xVar2.f1244b;
                    fragment46.s();
                    fragment46.f = UUID.randomUUID().toString();
                    fragment46.l = r1;
                    fragment46.m = r1;
                    fragment46.n = r1;
                    fragment46.o = r1;
                    fragment46.p = r1;
                    fragment46.r = r1;
                    fragment46.s = r4;
                    fragment46.u = new t();
                    fragment46.t = r4;
                    fragment46.w = r1;
                    fragment46.x = r1;
                    fragment46.y = r4;
                    fragment46.z = r1;
                    fragment46.A = r1;
                }
            }
        }
        if (fragment.f187b != iMin2) {
            if (c(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + iMin2 + " found " + fragment.f187b);
            }
            fragment.f187b = iMin2;
        }
    }

    public void a(Fragment fragment, c.n.f.b bVar) {
        if (fragment.equals(a(fragment.f)) && (fragment.t == null || fragment.s == this)) {
            fragment.Q = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void a(Fragment fragment, boolean z) {
        ViewGroup viewGroupH = h(fragment);
        if (viewGroupH == null || !(viewGroupH instanceof l)) {
            return;
        }
        ((l) viewGroupH).setDrawDisappearingViewsLast(!z);
    }

    public final void a(c.e.c<Fragment> cVar) {
        int i = this.m;
        if (i < 1) {
            return;
        }
        int iMin = Math.min(i, 3);
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment.f187b < iMin) {
                a(fragment, iMin);
                if (fragment.H != null && !fragment.z && fragment.L) {
                    cVar.add(fragment);
                }
            }
        }
    }

    public void a(c.k.d.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.b(z3);
        } else {
            aVar.c();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            h0.a(this, arrayList, arrayList2, 0, 1, true, this.k);
        }
        if (z3) {
            a(this.m, true);
        }
        for (Fragment fragment : (ArrayList) this.f1219c.b()) {
            if (fragment != null && fragment.H != null && fragment.L && aVar.b(fragment.x)) {
                float f2 = fragment.N;
                if (f2 > 0.0f) {
                    fragment.H.setAlpha(f2);
                }
                if (z3) {
                    fragment.N = 0.0f;
                } else {
                    fragment.N = -1.0f;
                    fragment.L = false;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(o<?> oVar, k kVar, Fragment fragment) {
        if (this.n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.n = oVar;
        this.o = kVar;
        this.p = fragment;
        if (fragment != null) {
            n();
        }
        if (oVar instanceof c.a.c) {
            c.a.c cVar = (c.a.c) oVar;
            this.g = cVar.b();
            c.n.j jVar = cVar;
            if (fragment != null) {
                jVar = fragment;
            }
            OnBackPressedDispatcher onBackPressedDispatcher = this.g;
            c.a.b bVar = this.h;
            if (onBackPressedDispatcher == null) {
                throw null;
            }
            c.n.f fVarA = jVar.a();
            if (((c.n.k) fVarA).f1325b != c.n.f.b.DESTROYED) {
                bVar.f443b.add(onBackPressedDispatcher.new LifecycleOnBackPressedCancellable(fVarA, bVar));
            }
        }
        if (fragment != null) {
            v vVar = fragment.s.C;
            v vVar2 = vVar.f1237c.get(fragment.f);
            if (vVar2 == null) {
                vVar2 = new v(vVar.f1239e);
                vVar.f1237c.put(fragment.f, vVar2);
            }
            this.C = vVar2;
            return;
        }
        if (!(oVar instanceof c.n.z)) {
            this.C = new v(false);
            return;
        }
        c.n.y yVarE = ((c.n.z) oVar).e();
        c.n.v vVar3 = v.h;
        String canonicalName = v.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strB = d.a.a.a.a.b("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        c.n.u uVarA = yVarE.a.get(strB);
        if (!v.class.isInstance(uVarA)) {
            uVarA = vVar3 instanceof c.n.w ? ((c.n.w) vVar3).a(strB, v.class) : vVar3.a(v.class);
            c.n.u uVarPut = yVarE.a.put(strB, uVarA);
            if (uVarPut != null) {
                uVarPut.b();
            }
        } else if (vVar3 instanceof c.n.x) {
        }
        this.C = (v) uVarA;
    }

    public void a(e eVar, boolean z) {
        if (!z) {
            if (this.n == null) {
                if (!this.w) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (h()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            if (this.n == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(eVar);
                l();
            }
        }
    }

    public final void a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new c.h.k.a("FragmentManager"));
        o<?> oVar = this.n;
        try {
            if (oVar != null) {
                c.k.d.e.this.dump("  ", null, printWriter, new String[0]);
            } else {
                a("  ", (FileDescriptor) null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strB = d.a.a.a.a.b(str, "    ");
        z zVar = this.f1219c;
        if (zVar == null) {
            throw null;
        }
        String strB2 = d.a.a.a.a.b(str, "    ");
        if (!zVar.f1250b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (x xVar : zVar.f1250b.values()) {
                printWriter.print(str);
                if (xVar != null) {
                    Fragment fragment = xVar.f1244b;
                    printWriter.println(fragment);
                    if (fragment == null) {
                        throw null;
                    }
                    printWriter.print(strB2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(fragment.w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(fragment.x));
                    printWriter.print(" mTag=");
                    printWriter.println(fragment.y);
                    printWriter.print(strB2);
                    printWriter.print("mState=");
                    printWriter.print(fragment.f187b);
                    printWriter.print(" mWho=");
                    printWriter.print(fragment.f);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(fragment.r);
                    printWriter.print(strB2);
                    printWriter.print("mAdded=");
                    printWriter.print(fragment.l);
                    printWriter.print(" mRemoving=");
                    printWriter.print(fragment.m);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(fragment.n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(fragment.o);
                    printWriter.print(strB2);
                    printWriter.print("mHidden=");
                    printWriter.print(fragment.z);
                    printWriter.print(" mDetached=");
                    printWriter.print(fragment.A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(fragment.E);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(strB2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(fragment.B);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(fragment.J);
                    if (fragment.s != null) {
                        printWriter.print(strB2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(fragment.s);
                    }
                    if (fragment.t != null) {
                        printWriter.print(strB2);
                        printWriter.print("mHost=");
                        printWriter.println(fragment.t);
                    }
                    if (fragment.v != null) {
                        printWriter.print(strB2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(fragment.v);
                    }
                    if (fragment.g != null) {
                        printWriter.print(strB2);
                        printWriter.print("mArguments=");
                        printWriter.println(fragment.g);
                    }
                    if (fragment.f188c != null) {
                        printWriter.print(strB2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(fragment.f188c);
                    }
                    if (fragment.f189d != null) {
                        printWriter.print(strB2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(fragment.f189d);
                    }
                    Object objR = fragment.r();
                    if (objR != null) {
                        printWriter.print(strB2);
                        printWriter.print("mTarget=");
                        printWriter.print(objR);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(fragment.j);
                    }
                    if (fragment.m() != 0) {
                        printWriter.print(strB2);
                        printWriter.print("mNextAnim=");
                        printWriter.println(fragment.m());
                    }
                    if (fragment.G != null) {
                        printWriter.print(strB2);
                        printWriter.print("mContainer=");
                        printWriter.println(fragment.G);
                    }
                    if (fragment.H != null) {
                        printWriter.print(strB2);
                        printWriter.print("mView=");
                        printWriter.println(fragment.H);
                    }
                    if (fragment.h() != null) {
                        printWriter.print(strB2);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(fragment.h());
                        printWriter.print(strB2);
                        printWriter.print("mStateAfterAnimating=");
                        printWriter.println(fragment.q());
                    }
                    if (fragment.j() != null) {
                        c.o.a.a.a(fragment).a(strB2, fileDescriptor, printWriter, strArr);
                    }
                    printWriter.print(strB2);
                    printWriter.println("Child " + fragment.u + ":");
                    fragment.u.a(d.a.a.a.a.b(strB2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(Constants.NULL_VERSION_ID);
                }
            }
        }
        int size3 = zVar.a.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                Fragment fragment2 = zVar.a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f1221e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment3 = this.f1221e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<c.k.d.a> arrayList2 = this.f1220d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                c.k.d.a aVar = this.f1220d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.a(strB, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (e) this.a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o);
        if (this.p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.u);
        printWriter.print(" mStopped=");
        printWriter.print(this.v);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.w);
        if (this.t) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.t);
        }
    }

    public final void a(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<g> arrayList3 = this.B;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            g gVar = this.B.get(i);
            if (arrayList == null || gVar.a || (iIndexOf2 = arrayList.indexOf(gVar.f1228b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf2).booleanValue()) {
                if ((gVar.f1229c == 0) || (arrayList != null && gVar.f1228b.a(arrayList, 0, arrayList.size()))) {
                    this.B.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || gVar.a || (iIndexOf = arrayList.indexOf(gVar.f1228b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                        gVar.a();
                    }
                }
                i++;
            } else {
                this.B.remove(i);
                i--;
                size--;
            }
            c.k.d.a aVar = gVar.f1228b;
            aVar.r.a(aVar, gVar.a, false, false);
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0153  */
    public final void a(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2 = arrayList.get(i).p;
        ArrayList<Fragment> arrayList3 = this.A;
        if (arrayList3 == null) {
            this.A = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.A.addAll(this.f1219c.c());
        Fragment fragment = this.q;
        int i6 = i;
        boolean z3 = false;
        while (true) {
            int i7 = 1;
            if (i6 >= i2) {
                this.A.clear();
                if (!z2) {
                    h0.a(this, arrayList, arrayList2, i, i2, false, this.k);
                }
                int i8 = i;
                while (i8 < i2) {
                    c.k.d.a aVar = arrayList.get(i8);
                    if (arrayList2.get(i8).booleanValue()) {
                        aVar.a(-1);
                        aVar.b(i8 == i2 + (-1));
                    } else {
                        aVar.a(1);
                        aVar.c();
                    }
                    i8++;
                }
                if (z2) {
                    c.e.c<Fragment> cVar = new c.e.c<>();
                    a(cVar);
                    i3 = i;
                    int i9 = i2;
                    for (int i10 = i2 - 1; i10 >= i3; i10--) {
                        c.k.d.a aVar2 = arrayList.get(i10);
                        boolean zBooleanValue = arrayList2.get(i10).booleanValue();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= aVar2.a.size()) {
                                z = false;
                            } else if (c.k.d.a.b(aVar2.a.get(i11))) {
                                z = true;
                            } else {
                                i11++;
                            }
                        }
                        if (z && !aVar2.a(arrayList, i10 + 1, i2)) {
                            if (this.B == null) {
                                this.B = new ArrayList<>();
                            }
                            g gVar = new g(aVar2, zBooleanValue);
                            this.B.add(gVar);
                            for (int i12 = 0; i12 < aVar2.a.size(); i12++) {
                                a0.a aVar3 = aVar2.a.get(i12);
                                if (c.k.d.a.b(aVar3)) {
                                    aVar3.f1146b.a(gVar);
                                }
                            }
                            if (zBooleanValue) {
                                aVar2.c();
                            } else {
                                aVar2.b(false);
                            }
                            i9--;
                            if (i10 != i9) {
                                arrayList.remove(i10);
                                arrayList.add(i9, aVar2);
                            }
                            a(cVar);
                        }
                    }
                    int i13 = cVar.f820d;
                    for (int i14 = 0; i14 < i13; i14++) {
                        Fragment fragment2 = (Fragment) cVar.f819c[i14];
                        if (!fragment2.l) {
                            View viewD = fragment2.D();
                            fragment2.N = viewD.getAlpha();
                            viewD.setAlpha(0.0f);
                        }
                    }
                    i4 = i9;
                } else {
                    i3 = i;
                    i4 = i2;
                }
                if (i4 != i3 && z2) {
                    h0.a(this, arrayList, arrayList2, i, i4, true, this.k);
                    a(this.m, true);
                }
                while (i3 < i2) {
                    c.k.d.a aVar4 = arrayList.get(i3);
                    if (arrayList2.get(i3).booleanValue() && aVar4.t >= 0) {
                        aVar4.t = -1;
                    }
                    if (aVar4.q != null) {
                        for (int i15 = 0; i15 < aVar4.q.size(); i15++) {
                            aVar4.q.get(i15).run();
                        }
                        aVar4.q = null;
                    }
                    i3++;
                }
                return;
            }
            c.k.d.a aVar5 = arrayList.get(i6);
            int i16 = 3;
            if (arrayList2.get(i6).booleanValue()) {
                ArrayList<Fragment> arrayList4 = this.A;
                for (int size = aVar5.a.size() - 1; size >= 0; size--) {
                    a0.a aVar6 = aVar5.a.get(size);
                    int i17 = aVar6.a;
                    if (i17 == 1) {
                        arrayList4.remove(aVar6.f1146b);
                    } else if (i17 != 3) {
                        switch (i17) {
                            case 6:
                                arrayList4.add(aVar6.f1146b);
                                break;
                            case 7:
                                arrayList4.remove(aVar6.f1146b);
                                break;
                            case 8:
                                fragment = null;
                                break;
                            case 9:
                                fragment = aVar6.f1146b;
                                break;
                            case 10:
                                aVar6.h = aVar6.g;
                                break;
                        }
                    } else {
                        arrayList4.add(aVar6.f1146b);
                    }
                }
            } else {
                ArrayList<Fragment> arrayList5 = this.A;
                int i18 = 0;
                while (i18 < aVar5.a.size()) {
                    a0.a aVar7 = aVar5.a.get(i18);
                    int i19 = aVar7.a;
                    if (i19 == i7) {
                        i5 = 1;
                        arrayList5.add(aVar7.f1146b);
                    } else {
                        if (i19 == 2) {
                            Fragment fragment3 = aVar7.f1146b;
                            int i20 = fragment3.x;
                            int size2 = arrayList5.size() - 1;
                            boolean z4 = false;
                            while (size2 >= 0) {
                                Fragment fragment4 = arrayList5.get(size2);
                                if (fragment4.x != i20) {
                                    i20 = i20;
                                } else if (fragment4 == fragment3) {
                                    i20 = i20;
                                    z4 = true;
                                } else {
                                    if (fragment4 == fragment) {
                                        aVar5.a.add(i18, new a0.a(9, fragment4));
                                        i18++;
                                        fragment = null;
                                    }
                                    a0.a aVar8 = new a0.a(3, fragment4);
                                    aVar8.f1147c = aVar7.f1147c;
                                    aVar8.f1149e = aVar7.f1149e;
                                    aVar8.f1148d = aVar7.f1148d;
                                    aVar8.f = aVar7.f;
                                    aVar5.a.add(i18, aVar8);
                                    arrayList5.remove(fragment4);
                                    i18++;
                                }
                                size2--;
                                i20 = i20;
                            }
                            if (z4) {
                                aVar5.a.remove(i18);
                                i18--;
                            } else {
                                i5 = 1;
                                aVar7.a = 1;
                                arrayList5.add(fragment3);
                            }
                        } else if (i19 == i16 || i19 == 6) {
                            arrayList5.remove(aVar7.f1146b);
                            Fragment fragment5 = aVar7.f1146b;
                            if (fragment5 == fragment) {
                                aVar5.a.add(i18, new a0.a(9, fragment5));
                                i18++;
                                fragment = null;
                            }
                        } else if (i19 == 7) {
                            i5 = 1;
                            arrayList5.add(aVar7.f1146b);
                        } else if (i19 == 8) {
                            aVar5.a.add(i18, new a0.a(9, fragment));
                            i18++;
                            fragment = aVar7.f1146b;
                        }
                        i5 = 1;
                    }
                    i18 += i5;
                    i16 = 3;
                    i7 = 1;
                }
            }
            z3 = z3 || aVar5.g;
            i6++;
        }
    }

    public void a(boolean z) {
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                fragment.u.a(z);
            }
        }
    }

    public boolean a(Menu menu, MenuInflater menuInflater) {
        if (this.m < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                if (!fragment.z ? fragment.u.a(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.f1221e != null) {
            for (int i = 0; i < this.f1221e.size(); i++) {
                Fragment fragment2 = this.f1221e.get(i);
                if ((arrayList == null || !arrayList.contains(fragment2)) && fragment2 == null) {
                    throw null;
                }
            }
        }
        this.f1221e = arrayList;
        return z;
    }

    public boolean a(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                if (!fragment.z && fragment.u.a(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        ArrayList<c.k.d.a> arrayList3 = this.f1220d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1220d.remove(size));
            arrayList2.add(true);
        } else {
            int i3 = -1;
            if (str != null || i >= 0) {
                int size2 = this.f1220d.size() - 1;
                while (size2 >= 0) {
                    c.k.d.a aVar = this.f1220d.get(size2);
                    if ((str != null && str.equals(aVar.i)) || (i >= 0 && i == aVar.t)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        c.k.d.a aVar2 = this.f1220d.get(size2);
                        if (str == null || !str.equals(aVar2.i)) {
                            if (i < 0 || i != aVar2.t) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            }
            if (i3 == this.f1220d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1220d.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f1220d.remove(size3));
                arrayList2.add(true);
            }
        }
        return true;
    }

    public Fragment b(int i) {
        z zVar = this.f1219c;
        int size = zVar.a.size();
        while (true) {
            size--;
            if (size < 0) {
                for (x xVar : zVar.f1250b.values()) {
                    if (xVar != null) {
                        Fragment fragment = xVar.f1244b;
                        if (fragment.w == i) {
                            return fragment;
                        }
                    }
                }
                return null;
            }
            Fragment fragment2 = zVar.a.get(size);
            if (fragment2 != null && fragment2.w == i) {
                return fragment2;
            }
        }
    }

    public Fragment b(String str) {
        z zVar = this.f1219c;
        if (zVar == null) {
            throw null;
        }
        if (str != null) {
            int size = zVar.a.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Fragment fragment = zVar.a.get(size);
                if (fragment != null && str.equals(fragment.y)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (x xVar : zVar.f1250b.values()) {
            if (xVar != null) {
                Fragment fragment2 = xVar.f1244b;
                if (str.equals(fragment2.y)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public void b() {
        this.u = false;
        this.v = false;
        a(1);
    }

    public void b(Fragment fragment) {
        boolean z;
        if (h()) {
            if (c(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        v vVar = this.C;
        if (vVar.f1236b.containsKey(fragment.f)) {
            z = false;
        } else {
            vVar.f1236b.put(fragment.f, fragment);
            z = true;
        }
        if (z && c(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public void b(e eVar, boolean z) {
        if (z && (this.n == null || this.w)) {
            return;
        }
        c(z);
        if (eVar.a(this.y, this.z)) {
            this.f1218b = true;
            try {
                c(this.y, this.z);
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        n();
        e();
        this.f1219c.a();
    }

    public void b(boolean z) {
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                fragment.u.b(z);
            }
        }
    }

    public boolean b(Menu menu) {
        if (this.m < 1) {
            return false;
        }
        boolean z = false;
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                if (!fragment.z ? fragment.u.b(menu) | false : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public boolean b(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                if (!fragment.z && fragment.u.b(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                return false;
            }
            int size = this.a.size();
            boolean zA = false;
            for (int i = 0; i < size; i++) {
                zA |= this.a.get(i).a(arrayList, arrayList2);
            }
            this.a.clear();
            this.n.f1214d.removeCallbacks(this.D);
            return zA;
        }
    }

    public Fragment c(String str) {
        for (x xVar : this.f1219c.f1250b.values()) {
            if (xVar != null) {
                Fragment fragmentC = xVar.f1244b;
                if (!str.equals(fragmentC.f)) {
                    fragmentC = fragmentC.u.c(str);
                }
                if (fragmentC != null) {
                    return fragmentC;
                }
            }
        }
        return null;
    }

    public void c() {
        this.w = true;
        d(true);
        f();
        a(-1);
        this.n = null;
        this.o = null;
        this.p = null;
        if (this.g != null) {
            Iterator<c.a.a> it = this.h.f443b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.g = null;
        }
    }

    public void c(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.A) {
            fragment.A = false;
            if (fragment.l) {
                return;
            }
            this.f1219c.a(fragment);
            if (c(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (j(fragment)) {
                this.t = true;
            }
        }
    }

    public final void c(ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        a(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).p) {
                if (i2 != i) {
                    a(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).p) {
                        i2++;
                    }
                }
                a(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            a(arrayList, arrayList2, i2, size);
        }
    }

    public final void c(boolean z) {
        if (this.f1218b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.n == null) {
            if (!this.w) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.n.f1214d.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && h()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.y == null) {
            this.y = new ArrayList<>();
            this.z = new ArrayList<>();
        }
        this.f1218b = true;
        try {
            a((ArrayList<c.k.d.a>) null, (ArrayList<Boolean>) null);
        } finally {
            this.f1218b = false;
        }
    }

    public void d() {
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                fragment.F = true;
                fragment.u.d();
            }
        }
    }

    public final void d(Fragment fragment) {
        HashSet<c.h.h.a> hashSet = this.j.get(fragment);
        if (hashSet != null) {
            Iterator<c.h.h.a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            e(fragment);
            this.j.remove(fragment);
        }
    }

    public boolean d(boolean z) {
        c(z);
        boolean z2 = false;
        while (b(this.y, this.z)) {
            this.f1218b = true;
            try {
                c(this.y, this.z);
                a();
                z2 = true;
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        n();
        e();
        this.f1219c.a();
        return z2;
    }

    public final void e() {
        if (this.x) {
            this.x = false;
            m();
        }
    }

    public final void e(Fragment fragment) {
        fragment.u.a(1);
        if (fragment.H != null) {
            n0 n0Var = fragment.S;
            n0Var.f1211b.a(c.n.f.a.ON_DESTROY);
        }
        fragment.f187b = 1;
        fragment.F = false;
        fragment.x();
        if (!fragment.F) {
            throw new o0(d.a.a.a.a.a("Fragment ", fragment, " did not call through to super.onDestroyView()"));
        }
        c.o.a.b.c cVar = ((c.o.a.b) c.o.a.a.a(fragment)).f1337b;
        int iB = cVar.f1339b.b();
        for (int i = 0; i < iB; i++) {
            c.n.j jVar = cVar.f1339b.d(i).j;
        }
        fragment.q = false;
        this.l.g(fragment, false);
        fragment.G = null;
        fragment.H = null;
        fragment.S = null;
        fragment.T.a((c.n.j) null);
        fragment.o = false;
    }

    public final void f() {
        if (this.j.isEmpty()) {
            return;
        }
        for (Fragment fragment : this.j.keySet()) {
            d(fragment);
            a(fragment, fragment.q());
        }
    }

    public void f(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.A) {
            return;
        }
        fragment.A = true;
        if (fragment.l) {
            if (c(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f1219c.b(fragment);
            if (j(fragment)) {
                this.t = true;
            }
            r(fragment);
        }
    }

    public n g() {
        n nVar = this.r;
        if (nVar != null) {
            return nVar;
        }
        Fragment fragment = this.p;
        return fragment != null ? fragment.s.g() : this.s;
    }

    public final void g(Fragment fragment) {
        if (fragment == null || !fragment.equals(a(fragment.f))) {
            return;
        }
        boolean zK = fragment.s.k(fragment);
        Boolean bool = fragment.k;
        if (bool == null || bool.booleanValue() != zK) {
            fragment.k = Boolean.valueOf(zK);
            r rVar = fragment.u;
            rVar.n();
            rVar.g(rVar.q);
        }
    }

    public final ViewGroup h(Fragment fragment) {
        if (fragment.x > 0 && this.o.d()) {
            View viewA = this.o.a(fragment.x);
            if (viewA instanceof ViewGroup) {
                return (ViewGroup) viewA;
            }
        }
        return null;
    }

    public boolean h() {
        return this.u || this.v;
    }

    public void i() {
        if (this.n == null) {
            return;
        }
        this.u = false;
        this.v = false;
        for (Fragment fragment : this.f1219c.c()) {
            if (fragment != null) {
                fragment.u.i();
            }
        }
    }

    public void i(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.z) {
            return;
        }
        fragment.z = true;
        fragment.M = true ^ fragment.M;
        r(fragment);
    }

    public boolean j() {
        d(false);
        c(true);
        Fragment fragment = this.q;
        if (fragment != null && fragment.i().j()) {
            return true;
        }
        boolean zA = a(this.y, this.z, null, -1, 0);
        if (zA) {
            this.f1218b = true;
            try {
                c(this.y, this.z);
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        n();
        e();
        this.f1219c.a();
        return zA;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean j(Fragment fragment) {
        boolean z;
        if (fragment.D && fragment.E) {
            return true;
        }
        r rVar = fragment.u;
        boolean zJ = false;
        for (Fragment fragment2 : (ArrayList) rVar.f1219c.b()) {
            if (fragment2 != null) {
                zJ = rVar.j(fragment2);
            }
            if (zJ) {
                z = true;
                if (z) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        if (z) {
            return true;
        }
        return false;
    }

    public Parcelable k() {
        int size;
        if (this.B != null) {
            while (!this.B.isEmpty()) {
                this.B.remove(0).a();
            }
        }
        f();
        d(true);
        this.u = true;
        z zVar = this.f1219c;
        c.k.d.b[] bVarArr = null;
        if (zVar == null) {
            throw null;
        }
        ArrayList<w> arrayList = new ArrayList<>(zVar.f1250b.size());
        for (x xVar : zVar.f1250b.values()) {
            if (xVar != null) {
                Fragment fragment = xVar.f1244b;
                w wVar = new w(xVar.f1244b);
                if (xVar.f1244b.f187b <= -1 || wVar.n != null) {
                    wVar.n = xVar.f1244b.f188c;
                } else {
                    Bundle bundleA = xVar.a();
                    wVar.n = bundleA;
                    if (xVar.f1244b.i != null) {
                        if (bundleA == null) {
                            wVar.n = new Bundle();
                        }
                        wVar.n.putString("android:target_state", xVar.f1244b.i);
                        int i = xVar.f1244b.j;
                        if (i != 0) {
                            wVar.n.putInt("android:target_req_state", i);
                        }
                    }
                }
                arrayList.add(wVar);
                if (c(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + wVar.n);
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (c(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListD = this.f1219c.d();
        ArrayList<c.k.d.a> arrayList2 = this.f1220d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            bVarArr = new c.k.d.b[size];
            for (int i2 = 0; i2 < size; i2++) {
                bVarArr[i2] = new c.k.d.b(this.f1220d.get(i2));
                if (c(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f1220d.get(i2));
                }
            }
        }
        u uVar = new u();
        uVar.f1232b = arrayList;
        uVar.f1233c = arrayListD;
        uVar.f1234d = bVarArr;
        uVar.f1235e = this.i.get();
        Fragment fragment2 = this.q;
        if (fragment2 != null) {
            uVar.f = fragment2.f;
        }
        return uVar;
    }

    public boolean k(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        r rVar = fragment.s;
        return fragment.equals(rVar.q) && k(rVar.p);
    }

    public void l() {
        synchronized (this.a) {
            boolean z = (this.B == null || this.B.isEmpty()) ? false : true;
            boolean z2 = this.a.size() == 1;
            if (z || z2) {
                this.n.f1214d.removeCallbacks(this.D);
                this.n.f1214d.post(this.D);
                n();
            }
        }
    }

    public void l(Fragment fragment) {
        if (this.f1219c.a(fragment.f)) {
            return;
        }
        x xVar = new x(this.l, fragment);
        xVar.a(this.n.f1213c.getClassLoader());
        this.f1219c.f1250b.put(xVar.f1244b.f, xVar);
        if (fragment.C) {
            if (fragment.B) {
                b(fragment);
            } else {
                p(fragment);
            }
            fragment.C = false;
        }
        xVar.f1245c = this.m;
        if (c(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public final void m() {
        for (Fragment fragment : (ArrayList) this.f1219c.b()) {
            if (fragment != null) {
                n(fragment);
            }
        }
    }

    public void m(Fragment fragment) {
        Animator animator;
        if (!this.f1219c.a(fragment.f)) {
            if (c(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.m + "since it is not added to " + this);
                return;
            }
            return;
        }
        a(fragment, this.m);
        View view = fragment.H;
        if (view != null) {
            z zVar = this.f1219c;
            Fragment fragment2 = null;
            if (zVar == null) {
                throw null;
            }
            ViewGroup viewGroup = fragment.G;
            if (viewGroup != null && view != null) {
                int iIndexOf = zVar.a.indexOf(fragment);
                while (true) {
                    iIndexOf--;
                    if (iIndexOf < 0) {
                        break;
                    }
                    Fragment fragment3 = zVar.a.get(iIndexOf);
                    if (fragment3.G == viewGroup && fragment3.H != null) {
                        fragment2 = fragment3;
                        break;
                    }
                }
            }
            if (fragment2 != null) {
                View view2 = fragment2.H;
                ViewGroup viewGroup2 = fragment.G;
                int iIndexOfChild = viewGroup2.indexOfChild(view2);
                int iIndexOfChild2 = viewGroup2.indexOfChild(fragment.H);
                if (iIndexOfChild2 < iIndexOfChild) {
                    viewGroup2.removeViewAt(iIndexOfChild2);
                    viewGroup2.addView(fragment.H, iIndexOfChild);
                }
            }
            if (fragment.L && fragment.G != null) {
                float f2 = fragment.N;
                if (f2 > 0.0f) {
                    fragment.H.setAlpha(f2);
                }
                fragment.N = 0.0f;
                fragment.L = false;
                i iVarA = b.a.a.a.a.a(this.n.f1213c, this.o, fragment, true);
                if (iVarA != null) {
                    Animation animation = iVarA.a;
                    if (animation != null) {
                        fragment.H.startAnimation(animation);
                    } else {
                        iVarA.f1190b.setTarget(fragment.H);
                        iVarA.f1190b.start();
                    }
                }
            }
        }
        if (fragment.M) {
            if (fragment.H != null) {
                i iVarA2 = b.a.a.a.a.a(this.n.f1213c, this.o, fragment, !fragment.z);
                if (iVarA2 == null || (animator = iVarA2.f1190b) == null) {
                    if (iVarA2 != null) {
                        fragment.H.startAnimation(iVarA2.a);
                        iVarA2.a.start();
                    }
                    fragment.H.setVisibility((!fragment.z || fragment.u()) ? 0 : 8);
                    if (fragment.u()) {
                        fragment.a(false);
                    }
                } else {
                    animator.setTarget(fragment.H);
                    if (!fragment.z) {
                        fragment.H.setVisibility(0);
                    } else if (fragment.u()) {
                        fragment.a(false);
                    } else {
                        ViewGroup viewGroup3 = fragment.G;
                        View view3 = fragment.H;
                        viewGroup3.startViewTransition(view3);
                        iVarA2.f1190b.addListener(new s(this, viewGroup3, view3, fragment));
                    }
                    iVarA2.f1190b.start();
                }
            }
            if (fragment.l && j(fragment)) {
                this.t = true;
            }
            fragment.M = false;
        }
    }

    public final void n() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                this.h.a = true;
                return;
            }
            c.a.b bVar = this.h;
            ArrayList<c.k.d.a> arrayList = this.f1220d;
            bVar.a = (arrayList != null ? arrayList.size() : 0) > 0 && k(this.p);
        }
    }

    public void n(Fragment fragment) {
        if (fragment.I) {
            if (this.f1218b) {
                this.x = true;
            } else {
                fragment.I = false;
                a(fragment, this.m);
            }
        }
    }

    public void o(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.r);
        }
        boolean z = !fragment.v();
        if (!fragment.A || z) {
            this.f1219c.b(fragment);
            if (j(fragment)) {
                this.t = true;
            }
            fragment.m = true;
            r(fragment);
        }
    }

    public void p(Fragment fragment) {
        if (h()) {
            if (c(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.C.f1236b.remove(fragment.f) != null) && c(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public void q(Fragment fragment) {
        if (fragment == null || (fragment.equals(a(fragment.f)) && (fragment.t == null || fragment.s == this))) {
            Fragment fragment2 = this.q;
            this.q = fragment;
            g(fragment2);
            g(this.q);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void r(Fragment fragment) {
        ViewGroup viewGroupH = h(fragment);
        if (viewGroupH != null) {
            if (viewGroupH.getTag(c.k.b.visible_removing_fragment_view_tag) == null) {
                viewGroupH.setTag(c.k.b.visible_removing_fragment_view_tag, fragment);
            }
            ((Fragment) viewGroupH.getTag(c.k.b.visible_removing_fragment_view_tag)).b(fragment.m());
        }
    }

    public void s(Fragment fragment) {
        if (c(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.z) {
            fragment.z = false;
            fragment.M = !fragment.M;
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.p;
        if (fragment == null) {
            o<?> oVar = this.n;
            if (oVar != null) {
                sb.append(oVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.n;
            } else {
                sb.append(Constants.NULL_VERSION_ID);
            }
            sb.append("}}");
            return sb.toString();
        }
        sb.append(fragment.getClass().getSimpleName());
        sb.append("{");
        obj = this.p;
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }
}
