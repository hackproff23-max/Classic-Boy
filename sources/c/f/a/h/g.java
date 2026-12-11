package c.f.a.h;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g extends d {
    public float k0 = -1.0f;
    public int l0 = -1;
    public int m0 = -1;
    public c n0 = this.t;
    public int o0 = 0;
    public boolean p0 = false;

    public g() {
        this.B.clear();
        this.B.add(this.n0);
        int length = this.A.length;
        for (int i = 0; i < length; i++) {
            this.A[i] = this.n0;
        }
    }

    @Override // c.f.a.h.d
    public c a(c.EnumC0019c enumC0019c) {
        switch (enumC0019c) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
            case RIGHT:
                if (this.o0 == 1) {
                    return this.n0;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.o0 == 0) {
                    return this.n0;
                }
                break;
        }
        throw new AssertionError(enumC0019c.name());
    }

    @Override // c.f.a.h.d
    public void a(int i) {
        int i2;
        j jVar;
        c cVar;
        j jVar2;
        c cVar2;
        c cVar3;
        j jVar3;
        int i3;
        d dVar = this.D;
        if (dVar == null) {
            return;
        }
        if (this.o0 == 1) {
            this.t.a.a(1, dVar.t.a, 0);
            this.v.a.a(1, dVar.t.a, 0);
            int i4 = this.l0;
            if (i4 != -1) {
                this.s.a.a(1, dVar.s.a, i4);
                jVar2 = this.u.a;
                cVar3 = dVar.s;
                jVar3 = cVar3.a;
                i3 = this.l0;
            } else {
                int i5 = this.m0;
                if (i5 == -1) {
                    if (this.k0 == -1.0f || dVar.e() != d.a.FIXED) {
                        return;
                    }
                    i2 = (int) (dVar.E * this.k0);
                    this.s.a.a(1, dVar.s.a, i2);
                    jVar = this.u.a;
                    cVar = dVar.s;
                    jVar.a(1, cVar.a, i2);
                    return;
                }
                this.s.a.a(1, dVar.u.a, -i5);
                jVar2 = this.u.a;
                cVar2 = dVar.u;
                jVar3 = cVar2.a;
                i3 = -this.m0;
            }
        } else {
            this.s.a.a(1, dVar.s.a, 0);
            this.u.a.a(1, dVar.s.a, 0);
            int i6 = this.l0;
            if (i6 != -1) {
                this.t.a.a(1, dVar.t.a, i6);
                jVar2 = this.v.a;
                cVar3 = dVar.t;
                jVar3 = cVar3.a;
                i3 = this.l0;
            } else {
                int i7 = this.m0;
                if (i7 == -1) {
                    if (this.k0 == -1.0f || dVar.i() != d.a.FIXED) {
                        return;
                    }
                    i2 = (int) (dVar.F * this.k0);
                    this.t.a.a(1, dVar.t.a, i2);
                    jVar = this.v.a;
                    cVar = dVar.t;
                    jVar.a(1, cVar.a, i2);
                    return;
                }
                this.t.a.a(1, dVar.v.a, -i7);
                jVar2 = this.v.a;
                cVar2 = dVar.v;
                jVar3 = cVar2.a;
                i3 = -this.m0;
            }
        }
        jVar2.a(1, jVar3, i3);
    }

    @Override // c.f.a.h.d
    public void a(c.f.a.e eVar) {
        e eVar2 = (e) this.D;
        if (eVar2 == null) {
            return;
        }
        c cVarA = eVar2.a(c.EnumC0019c.LEFT);
        c cVarA2 = eVar2.a(c.EnumC0019c.RIGHT);
        d dVar = this.D;
        boolean z = dVar != null && dVar.C[0] == d.a.WRAP_CONTENT;
        if (this.o0 == 0) {
            cVarA = eVar2.a(c.EnumC0019c.TOP);
            cVarA2 = eVar2.a(c.EnumC0019c.BOTTOM);
            d dVar2 = this.D;
            z = dVar2 != null && dVar2.C[1] == d.a.WRAP_CONTENT;
        }
        if (this.l0 != -1) {
            c.f.a.g gVarA = eVar.a(this.n0);
            eVar.a(gVarA, eVar.a(cVarA), this.l0, 6);
            if (z) {
                eVar.b(eVar.a(cVarA2), gVarA, 0, 5);
                return;
            }
            return;
        }
        if (this.m0 != -1) {
            c.f.a.g gVarA2 = eVar.a(this.n0);
            c.f.a.g gVarA3 = eVar.a(cVarA2);
            eVar.a(gVarA2, gVarA3, -this.m0, 6);
            if (z) {
                eVar.b(gVarA2, eVar.a(cVarA), 0, 5);
                eVar.b(gVarA3, gVarA2, 0, 5);
                return;
            }
            return;
        }
        if (this.k0 != -1.0f) {
            c.f.a.g gVarA4 = eVar.a(this.n0);
            c.f.a.g gVarA5 = eVar.a(cVarA);
            c.f.a.g gVarA6 = eVar.a(cVarA2);
            float f = this.k0;
            boolean z2 = this.p0;
            c.f.a.b bVarB = eVar.b();
            if (z2) {
                bVarB.a(eVar, 0);
            }
            bVarB.f865d.a(gVarA4, -1.0f);
            bVarB.f865d.a(gVarA5, 1.0f - f);
            bVarB.f865d.a(gVarA6, f);
            eVar.a(bVarB);
        }
    }

    @Override // c.f.a.h.d
    public boolean a() {
        return true;
    }

    @Override // c.f.a.h.d
    public ArrayList<c> b() {
        return this.B;
    }

    @Override // c.f.a.h.d
    public void c(c.f.a.e eVar) {
        if (this.D == null) {
            return;
        }
        int iB = eVar.b(this.n0);
        if (this.o0 == 1) {
            this.I = iB;
            this.J = 0;
            e(this.D.d());
            f(0);
            return;
        }
        this.I = 0;
        this.J = iB;
        f(this.D.j());
        e(0);
    }

    public void g(int i) {
        if (this.o0 == i) {
            return;
        }
        this.o0 = i;
        this.B.clear();
        this.n0 = this.o0 == 1 ? this.s : this.t;
        this.B.add(this.n0);
        int length = this.A.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.A[i2] = this.n0;
        }
    }
}
