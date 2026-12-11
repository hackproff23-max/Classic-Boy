package c.f.a.h;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public List<d> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f912e;
    public List<d> f;
    public List<d> g;
    public HashSet<d> h;
    public HashSet<d> i;
    public List<d> j;
    public List<d> k;

    public f(List<d> list) {
        this.f909b = -1;
        this.f910c = -1;
        this.f911d = false;
        this.f912e = new int[]{-1, -1};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.a = list;
    }

    public f(List<d> list, boolean z) {
        this.f909b = -1;
        this.f910c = -1;
        this.f911d = false;
        this.f912e = new int[]{-1, -1};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.a = list;
        this.f911d = z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    public final void a(d dVar) {
        int iJ;
        int iJ2;
        if (!dVar.b0 || dVar.k()) {
            return;
        }
        boolean z = dVar.u.f888d != null;
        c cVar = (z ? dVar.u : dVar.s).f888d;
        if (cVar != null) {
            d dVar2 = cVar.f886b;
            if (!dVar2.c0) {
                a(dVar2);
            }
            c.EnumC0019c enumC0019c = cVar.f887c;
            if (enumC0019c == c.EnumC0019c.RIGHT) {
                d dVar3 = cVar.f886b;
                iJ = dVar3.j() + dVar3.I;
            } else if (enumC0019c == c.EnumC0019c.LEFT) {
                iJ = cVar.f886b.I;
            } else {
                iJ = 0;
            }
        } else {
            iJ = 0;
        }
        if (z) {
            iJ2 = iJ - dVar.u.a();
        } else {
            iJ2 = iJ + dVar.j() + dVar.s.a();
        }
        dVar.a(iJ2 - dVar.j(), iJ2);
        c cVar2 = dVar.w.f888d;
        if (cVar2 != null) {
            d dVar4 = cVar2.f886b;
            if (!dVar4.c0) {
                a(dVar4);
            }
            d dVar5 = cVar2.f886b;
            int i = (dVar5.J + dVar5.Q) - dVar.Q;
            dVar.c(i, dVar.F + i);
            dVar.c0 = true;
            return;
        }
        boolean z2 = dVar.v.f888d != null;
        c cVar3 = (z2 ? dVar.v : dVar.t).f888d;
        if (cVar3 != null) {
            d dVar6 = cVar3.f886b;
            if (!dVar6.c0) {
                a(dVar6);
            }
            c.EnumC0019c enumC0019c2 = cVar3.f887c;
            if (enumC0019c2 == c.EnumC0019c.BOTTOM) {
                d dVar7 = cVar3.f886b;
                iJ2 = dVar7.J + dVar7.d();
            } else if (enumC0019c2 == c.EnumC0019c.TOP) {
                iJ2 = cVar3.f886b.J;
            }
        }
        int iA = z2 ? iJ2 - dVar.v.a() : iJ2 + dVar.d() + dVar.t.a();
        dVar.c(iA - dVar.d(), iA);
        dVar.c0 = true;
    }

    public void a(d dVar, int i) {
        HashSet<d> hashSet;
        if (i == 0) {
            hashSet = this.h;
        } else if (i != 1) {
            return;
        } else {
            hashSet = this.i;
        }
        hashSet.add(dVar);
    }

    public final void a(ArrayList<d> arrayList, d dVar) {
        d dVar2;
        if (dVar.d0) {
            return;
        }
        arrayList.add(dVar);
        dVar.d0 = true;
        if (dVar.k()) {
            return;
        }
        if (dVar instanceof h) {
            h hVar = (h) dVar;
            int i = hVar.l0;
            for (int i2 = 0; i2 < i; i2++) {
                a(arrayList, hVar.k0[i2]);
            }
        }
        int length = dVar.A.length;
        for (int i3 = 0; i3 < length; i3++) {
            c cVar = dVar.A[i3].f888d;
            if (cVar != null && (dVar2 = cVar.f886b) != dVar.D) {
                a(arrayList, dVar2);
            }
        }
    }
}
