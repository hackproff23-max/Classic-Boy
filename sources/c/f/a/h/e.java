package c.f.a.h;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends n {
    public m n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean l0 = false;
    public c.f.a.e m0 = new c.f.a.e();
    public int s0 = 0;
    public int t0 = 0;
    public b[] u0 = new b[4];
    public b[] v0 = new b[4];
    public List<f> w0 = new ArrayList();
    public boolean x0 = false;
    public boolean y0 = false;
    public boolean z0 = false;
    public int A0 = 0;
    public int B0 = 0;
    public int C0 = 7;
    public boolean D0 = false;
    public boolean E0 = false;
    public boolean F0 = false;

    @Override // c.f.a.h.d
    public void a(int i) {
        super.a(i);
        int size = this.k0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.k0.get(i2).a(i);
        }
    }

    public void a(d dVar, int i) {
        if (i == 0) {
            int i2 = this.s0 + 1;
            b[] bVarArr = this.v0;
            if (i2 >= bVarArr.length) {
                this.v0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            this.v0[this.s0] = new b(dVar, 0, this.l0);
            this.s0++;
            return;
        }
        if (i == 1) {
            int i3 = this.t0 + 1;
            b[] bVarArr2 = this.u0;
            if (i3 >= bVarArr2.length) {
                this.u0 = (b[]) Arrays.copyOf(bVarArr2, bVarArr2.length * 2);
            }
            this.u0[this.t0] = new b(dVar, 1, this.l0);
            this.t0++;
        }
    }

    public boolean d(c.f.a.e eVar) {
        a(eVar);
        int size = this.k0.size();
        for (int i = 0; i < size; i++) {
            d dVar = this.k0.get(i);
            if (dVar instanceof e) {
                d.a[] aVarArr = dVar.C;
                d.a aVar = aVarArr[0];
                d.a aVar2 = aVarArr[1];
                if (aVar == d.a.WRAP_CONTENT) {
                    dVar.a(d.a.FIXED);
                }
                if (aVar2 == d.a.WRAP_CONTENT) {
                    dVar.b(d.a.FIXED);
                }
                dVar.a(eVar);
                if (aVar == d.a.WRAP_CONTENT) {
                    dVar.a(aVar);
                }
                if (aVar2 == d.a.WRAP_CONTENT) {
                    dVar.b(aVar2);
                }
            } else {
                if (this.C[0] != d.a.WRAP_CONTENT && dVar.C[0] == d.a.MATCH_PARENT) {
                    int i2 = dVar.s.f889e;
                    int iJ = j() - dVar.u.f889e;
                    c cVar = dVar.s;
                    cVar.i = eVar.a(cVar);
                    c cVar2 = dVar.u;
                    cVar2.i = eVar.a(cVar2);
                    eVar.a(dVar.s.i, i2);
                    eVar.a(dVar.u.i, iJ);
                    dVar.a = 2;
                    dVar.a(i2, iJ);
                }
                if (this.C[1] != d.a.WRAP_CONTENT && dVar.C[1] == d.a.MATCH_PARENT) {
                    int i3 = dVar.t.f889e;
                    int iD = d() - dVar.v.f889e;
                    c cVar3 = dVar.t;
                    cVar3.i = eVar.a(cVar3);
                    c cVar4 = dVar.v;
                    cVar4.i = eVar.a(cVar4);
                    eVar.a(dVar.t.i, i3);
                    eVar.a(dVar.v.i, iD);
                    if (dVar.Q > 0 || dVar.Y == 8) {
                        c cVar5 = dVar.w;
                        cVar5.i = eVar.a(cVar5);
                        eVar.a(dVar.w.i, dVar.Q + i3);
                    }
                    dVar.f901b = 2;
                    dVar.c(i3, iD);
                }
                dVar.a(eVar);
            }
        }
        if (this.s0 > 0) {
            b.a.a.a.a.a(this, eVar, 0);
        }
        if (this.t0 > 0) {
            b.a.a.a.a.a(this, eVar, 1);
        }
        return true;
    }

    public boolean g(int i) {
        return (this.C0 & i) == i;
    }

    @Override // c.f.a.h.n, c.f.a.h.d
    public void l() {
        this.m0.f();
        this.o0 = 0;
        this.q0 = 0;
        this.p0 = 0;
        this.r0 = 0;
        this.w0.clear();
        this.D0 = false;
        super.l();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0252  */
    /* JADX WARN: Code duplicated, block: B:117:0x0266  */
    /* JADX WARN: Code duplicated, block: B:122:0x028c  */
    /* JADX WARN: Code duplicated, block: B:130:0x02af  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:162:0x0366  */
    /* JADX WARN: Code duplicated, block: B:165:0x0377  */
    /* JADX WARN: Code duplicated, block: B:168:0x0394  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:177:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ee A[PHI: r0 r9
      0x03ee: PHI (r0v36 boolean) = (r0v35 boolean), (r0v40 boolean) binds: [B:170:0x03a4, B:184:0x03e9] A[DONT_GENERATE, DONT_INLINE]
      0x03ee: PHI (r9v11 boolean) = (r9v10 boolean), (r9v15 boolean) binds: [B:170:0x03a4, B:184:0x03e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x02f0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v22 */
    @Override // c.f.a.h.n
    public void p() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        d dVar;
        boolean z2;
        int iMax;
        int iMax2;
        ?? r8;
        boolean z3;
        boolean z4;
        boolean z5;
        c.f.a.e eVar;
        char c2;
        int size;
        int i5;
        d dVar2;
        char c3;
        boolean z6;
        List<d> list;
        int i6;
        int i7 = this.I;
        int i8 = this.J;
        int i9 = 0;
        int iMax3 = Math.max(0, j());
        int iMax4 = Math.max(0, d());
        this.E0 = false;
        this.F0 = false;
        if (this.D != null) {
            if (this.n0 == null) {
                this.n0 = new m(this);
            }
            m mVar = this.n0;
            if (mVar == null) {
                throw null;
            }
            mVar.a = this.I;
            mVar.f918b = this.J;
            mVar.f919c = j();
            mVar.f920d = d();
            int size2 = mVar.f921e.size();
            for (int i10 = 0; i10 < size2; i10++) {
                m.a aVar = mVar.f921e.get(i10);
                c cVarA = a(aVar.a.f887c);
                aVar.a = cVarA;
                if (cVarA != null) {
                    aVar.f922b = cVarA.f888d;
                    aVar.f923c = cVarA.a();
                    c cVar = aVar.a;
                    aVar.f924d = cVar.g;
                    i6 = cVar.h;
                } else {
                    aVar.f922b = null;
                    aVar.f923c = 0;
                    aVar.f924d = c.b.STRONG;
                    i6 = 0;
                }
                aVar.f925e = i6;
            }
            this.I = this.o0;
            this.J = this.p0;
            d dVar3 = this.D;
            if (dVar3 != null && (dVar3 instanceof e)) {
            }
            int size3 = this.B.size();
            for (int i11 = 0; i11 < size3; i11++) {
                this.B.get(i11).c();
            }
            a(this.m0.l);
        } else {
            this.I = 0;
            this.J = 0;
        }
        int i12 = 32;
        if (this.C0 != 0) {
            if (!g(8)) {
                q();
            }
            if (!g(32)) {
                if (!g(8)) {
                    a(this.C0);
                }
                s();
            }
            this.m0.g = true;
        } else {
            this.m0.g = false;
        }
        d.a[] aVarArr = this.C;
        d.a aVar2 = aVarArr[1];
        d.a aVar3 = aVarArr[0];
        r();
        if (this.w0.size() == 0) {
            this.w0.clear();
            this.w0.add(0, new f(this.k0));
        }
        int size4 = this.w0.size();
        ArrayList<d> arrayList = this.k0;
        boolean z7 = e() == d.a.WRAP_CONTENT || i() == d.a.WRAP_CONTENT;
        boolean z8 = false;
        int i13 = 0;
        while (i13 < size4 && !this.D0) {
            if (this.w0.get(i13).f911d) {
                i = i8;
                i2 = size4;
            } else {
                if (g(i12)) {
                    if (e() == d.a.FIXED && i() == d.a.FIXED) {
                        f fVar = this.w0.get(i13);
                        if (fVar.j.isEmpty()) {
                            int size5 = fVar.a.size();
                            while (i9 < size5) {
                                d dVar4 = fVar.a.get(i9);
                                int i14 = size5;
                                if (!dVar4.b0) {
                                    fVar.a((ArrayList<d>) fVar.j, dVar4);
                                }
                                i9++;
                                size5 = i14;
                            }
                            fVar.k.clear();
                            fVar.k.addAll(fVar.a);
                            fVar.k.removeAll(fVar.j);
                        }
                        list = fVar.j;
                    } else {
                        list = this.w0.get(i13).a;
                    }
                    this.k0 = (ArrayList) list;
                }
                r();
                int size6 = this.k0.size();
                for (int i15 = 0; i15 < size6; i15++) {
                    d dVar5 = this.k0.get(i15);
                    if (dVar5 instanceof n) {
                        ((n) dVar5).p();
                    }
                }
                boolean z9 = z8;
                int i16 = 0;
                boolean z10 = true;
                while (z10) {
                    boolean z11 = z9;
                    int i17 = i16 + 1;
                    try {
                        this.m0.f();
                        r();
                        b(this.m0);
                        int i18 = 0;
                        while (i18 < size6) {
                            z = z10;
                            try {
                                this.k0.get(i18).b(this.m0);
                                i18++;
                                z10 = z;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                if (!z) {
                                    eVar = this.m0;
                                    boolean[] zArr = i.a;
                                    c2 = 0;
                                    zArr[2] = false;
                                    c(eVar);
                                    size = this.k0.size();
                                    i5 = 0;
                                    while (i5 < size) {
                                        int i19 = size;
                                        dVar2 = this.k0.get(i5);
                                        dVar2.c(eVar);
                                        c.f.a.e eVar2 = eVar;
                                        int i20 = i8;
                                        if (dVar2.C[c2] == d.a.MATCH_CONSTRAINT) {
                                            c3 = 1;
                                        } else {
                                            c3 = 1;
                                        }
                                        if (dVar2.C[c3] != d.a.MATCH_CONSTRAINT) {
                                        }
                                        i5++;
                                        size = i19;
                                        eVar = eVar2;
                                        i8 = i20;
                                        c2 = 0;
                                    }
                                    i3 = i8;
                                } else {
                                    i3 = i8;
                                    c(this.m0);
                                    for (i4 = 0; i4 < size6; i4++) {
                                        dVar = this.k0.get(i4);
                                        if (dVar.C[0] != d.a.MATCH_CONSTRAINT) {
                                            if (dVar.C[1] != d.a.MATCH_CONSTRAINT) {
                                            }
                                        } else {
                                            if (dVar.C[1] != d.a.MATCH_CONSTRAINT) {
                                            }
                                        }
                                    }
                                }
                                if (z7) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                iMax = Math.max(this.R, j());
                                if (iMax > j()) {
                                    f(iMax);
                                    this.C[0] = d.a.FIXED;
                                    z2 = true;
                                    z11 = true;
                                }
                                iMax2 = Math.max(this.S, d());
                                if (iMax2 > d()) {
                                    e(iMax2);
                                    r8 = 1;
                                    this.C[1] = d.a.FIXED;
                                    z2 = true;
                                    z3 = true;
                                } else {
                                    r8 = 1;
                                    z3 = z11;
                                }
                                if (z3) {
                                    z10 = z2;
                                } else {
                                    if (this.C[0] == d.a.WRAP_CONTENT) {
                                        boolean z12 = z3;
                                        z4 = z2;
                                        z5 = z12;
                                    } else {
                                        boolean z13 = z3;
                                        z4 = z2;
                                        z5 = z13;
                                    }
                                    if (this.C[r8] == d.a.WRAP_CONTENT) {
                                    }
                                    boolean z14 = z4;
                                    z3 = z5;
                                    z2 = z14;
                                    z10 = z2;
                                }
                                i16 = i17;
                                z9 = z3;
                                size4 = size4;
                                i8 = i3;
                            }
                        }
                        d(this.m0);
                        try {
                            c.f.a.e eVar3 = this.m0;
                            if (eVar3.g) {
                                int i21 = 0;
                                while (true) {
                                    if (i21 >= eVar3.j) {
                                        z6 = true;
                                        break;
                                    } else {
                                        if (!eVar3.f[i21].f866e) {
                                            z6 = false;
                                            break;
                                        }
                                        i21++;
                                    }
                                }
                                if (z6) {
                                    eVar3.a();
                                } else {
                                    eVar3.a(eVar3.f870c);
                                }
                            } else {
                                eVar3.a(eVar3.f870c);
                            }
                            z = true;
                        } catch (Exception e3) {
                            e = e3;
                            z = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                        }
                    } catch (Exception e4) {
                        e = e4;
                        z = z10;
                    }
                    if (!z) {
                        i3 = i8;
                        c(this.m0);
                        while (i4 < size6) {
                            dVar = this.k0.get(i4);
                            if (dVar.C[0] != d.a.MATCH_CONSTRAINT && dVar.j() < dVar.T) {
                                i.a[2] = true;
                                break;
                            } else {
                                if (dVar.C[1] != d.a.MATCH_CONSTRAINT && dVar.d() < dVar.U) {
                                    i.a[2] = true;
                                    break;
                                }
                            }
                        }
                    } else {
                        eVar = this.m0;
                        boolean[] zArr2 = i.a;
                        c2 = 0;
                        zArr2[2] = false;
                        c(eVar);
                        size = this.k0.size();
                        i5 = 0;
                        while (i5 < size) {
                            int i110 = size;
                            dVar2 = this.k0.get(i5);
                            dVar2.c(eVar);
                            c.f.a.e eVar4 = eVar;
                            int i22 = i8;
                            if (dVar2.C[c2] == d.a.MATCH_CONSTRAINT || dVar2.j() >= dVar2.T) {
                                c3 = 1;
                            } else {
                                c3 = 1;
                                zArr2[2] = true;
                            }
                            if (dVar2.C[c3] != d.a.MATCH_CONSTRAINT && dVar2.d() < dVar2.U) {
                                zArr2[2] = true;
                            }
                            i5++;
                            size = i110;
                            eVar = eVar4;
                            i8 = i22;
                            c2 = 0;
                        }
                        i3 = i8;
                    }
                    if (z7 || i17 >= 8 || !i.a[2]) {
                        z2 = false;
                    } else {
                        int iMax5 = 0;
                        int iMax6 = 0;
                        for (int i23 = 0; i23 < size6; i23++) {
                            d dVar6 = this.k0.get(i23);
                            iMax5 = Math.max(iMax5, dVar6.j() + dVar6.I);
                            iMax6 = Math.max(iMax6, dVar6.d() + dVar6.J);
                        }
                        int iMax7 = Math.max(this.R, iMax5);
                        int iMax8 = Math.max(this.S, iMax6);
                        if (aVar3 != d.a.WRAP_CONTENT || j() >= iMax7) {
                            z2 = false;
                        } else {
                            f(iMax7);
                            this.C[0] = d.a.WRAP_CONTENT;
                            z2 = true;
                            z11 = true;
                        }
                        if (aVar2 == d.a.WRAP_CONTENT && d() < iMax8) {
                            e(iMax8);
                            this.C[1] = d.a.WRAP_CONTENT;
                            z2 = true;
                            z11 = true;
                        }
                    }
                    iMax = Math.max(this.R, j());
                    if (iMax > j()) {
                        f(iMax);
                        this.C[0] = d.a.FIXED;
                        z2 = true;
                        z11 = true;
                    }
                    iMax2 = Math.max(this.S, d());
                    if (iMax2 > d()) {
                        e(iMax2);
                        r8 = 1;
                        this.C[1] = d.a.FIXED;
                        z2 = true;
                        z3 = true;
                    } else {
                        r8 = 1;
                        z3 = z11;
                    }
                    if (z3) {
                        z10 = z2;
                    } else {
                        if (this.C[0] == d.a.WRAP_CONTENT || iMax3 <= 0 || j() <= iMax3) {
                            boolean z15 = z3;
                            z4 = z2;
                            z5 = z15;
                        } else {
                            this.E0 = r8;
                            this.C[0] = d.a.FIXED;
                            f(iMax3);
                            z5 = true;
                            z4 = true;
                        }
                        if (this.C[r8] == d.a.WRAP_CONTENT || iMax4 <= 0 || d() <= iMax4) {
                            boolean z16 = z4;
                            z3 = z5;
                            z2 = z16;
                            z10 = z2;
                        } else {
                            this.F0 = r8;
                            this.C[r8] = d.a.FIXED;
                            e(iMax4);
                            z10 = true;
                            z3 = true;
                        }
                    }
                    i16 = i17;
                    z9 = z3;
                    size4 = size4;
                    i8 = i3;
                }
                i = i8;
                boolean z17 = z9;
                i2 = size4;
                f fVar2 = this.w0.get(i13);
                int size7 = fVar2.k.size();
                for (int i24 = 0; i24 < size7; i24++) {
                    fVar2.a(fVar2.k.get(i24));
                }
                z8 = z17;
            }
            i13++;
            size4 = i2;
            i8 = i;
            i9 = 0;
            i12 = 32;
        }
        int i25 = i8;
        this.k0 = arrayList;
        if (this.D != null) {
            int iMax9 = Math.max(this.R, j());
            int iMax10 = Math.max(this.S, d());
            m mVar2 = this.n0;
            this.I = mVar2.a;
            this.J = mVar2.f918b;
            f(mVar2.f919c);
            e(mVar2.f920d);
            int size8 = mVar2.f921e.size();
            for (int i26 = 0; i26 < size8; i26++) {
                m.a aVar4 = mVar2.f921e.get(i26);
                a(aVar4.a.f887c).a(aVar4.f922b, aVar4.f923c, -1, aVar4.f924d, aVar4.f925e, false);
            }
            f(iMax9 + this.o0 + this.q0);
            e(iMax10 + this.p0 + this.r0);
        } else {
            this.I = i7;
            this.J = i25;
        }
        if (z8) {
            d.a[] aVarArr2 = this.C;
            aVarArr2[0] = aVar3;
            aVarArr2[1] = aVar2;
        }
        a(this.m0.l);
        d dVar7 = this.D;
        e eVar5 = this;
        while (dVar7 != null) {
            d dVar8 = dVar7.D;
            if (dVar7 instanceof e) {
                eVar5 = (e) dVar7;
            }
            dVar7 = dVar8;
        }
        if (this == eVar5) {
            o();
        }
    }

    public void q() {
        int size = this.k0.size();
        m();
        for (int i = 0; i < size; i++) {
            this.k0.get(i).m();
        }
    }

    public final void r() {
        this.s0 = 0;
        this.t0 = 0;
    }

    public void s() {
        j jVar = a(c.EnumC0019c.LEFT).a;
        j jVar2 = a(c.EnumC0019c.TOP).a;
        jVar.a((j) null, 0.0f);
        jVar2.a((j) null, 0.0f);
    }
}
