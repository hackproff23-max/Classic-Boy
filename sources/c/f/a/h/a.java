package c.f.a.h;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {
    public int m0 = 0;
    public ArrayList<j> n0 = new ArrayList<>(4);
    public boolean o0 = true;

    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[SYNTHETIC] */
    @Override // c.f.a.h.d
    public void a(int i) {
        c cVar;
        c cVar2;
        c cVar3;
        j jVar;
        d dVar = this.D;
        if (dVar != null && ((e) dVar).g(2)) {
            int i2 = this.m0;
            if (i2 == 0) {
                cVar = this.s;
            } else if (i2 == 1) {
                cVar = this.u;
            } else if (i2 == 2) {
                cVar = this.t;
            } else if (i2 != 3) {
                return;
            } else {
                cVar = this.v;
            }
            j jVar2 = cVar.a;
            jVar2.h = 5;
            int i3 = this.m0;
            if (i3 == 0 || i3 == 1) {
                this.t.a.a((j) null, 0.0f);
                cVar2 = this.v;
            } else {
                this.s.a.a((j) null, 0.0f);
                cVar2 = this.u;
            }
            cVar2.a.a((j) null, 0.0f);
            this.n0.clear();
            for (int i4 = 0; i4 < this.l0; i4++) {
                d dVar2 = this.k0[i4];
                if (this.o0 || dVar2.a()) {
                    int i5 = this.m0;
                    if (i5 == 0) {
                        cVar3 = dVar2.s;
                    } else if (i5 == 1) {
                        cVar3 = dVar2.u;
                    } else if (i5 != 2) {
                        if (i5 != 3) {
                            jVar = null;
                        } else {
                            cVar3 = dVar2.v;
                        }
                        if (jVar != null) {
                            this.n0.add(jVar);
                            jVar.a.add(jVar2);
                        }
                    } else {
                        cVar3 = dVar2.t;
                    }
                    jVar = cVar3.a;
                    if (jVar != null) {
                        this.n0.add(jVar);
                        jVar.a.add(jVar2);
                    }
                }
            }
        }
    }

    @Override // c.f.a.h.d
    public void a(c.f.a.e eVar) {
        c[] cVarArr;
        boolean z;
        c.f.a.g gVar;
        c cVar;
        int i;
        int i2;
        c[] cVarArr2 = this.A;
        cVarArr2[0] = this.s;
        cVarArr2[2] = this.t;
        cVarArr2[1] = this.u;
        cVarArr2[3] = this.v;
        int i3 = 0;
        while (true) {
            cVarArr = this.A;
            if (i3 >= cVarArr.length) {
                break;
            }
            cVarArr[i3].i = eVar.a(cVarArr[i3]);
            i3++;
        }
        int i4 = this.m0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        c cVar2 = cVarArr[i4];
        int i5 = 0;
        while (true) {
            if (i5 >= this.l0) {
                z = false;
                break;
            }
            d dVar = this.k0[i5];
            if ((this.o0 || dVar.a()) && ((((i = this.m0) == 0 || i == 1) && dVar.e() == d.a.MATCH_CONSTRAINT) || (((i2 = this.m0) == 2 || i2 == 3) && dVar.i() == d.a.MATCH_CONSTRAINT))) {
                z = true;
                break;
            }
            i5++;
        }
        int i6 = this.m0;
        if (i6 == 0 || i6 == 1 ? this.D.e() == d.a.WRAP_CONTENT : this.D.i() == d.a.WRAP_CONTENT) {
            z = false;
        }
        for (int i7 = 0; i7 < this.l0; i7++) {
            d dVar2 = this.k0[i7];
            if (this.o0 || dVar2.a()) {
                c.f.a.g gVarA = eVar.a(dVar2.A[this.m0]);
                c[] cVarArr3 = dVar2.A;
                int i8 = this.m0;
                cVarArr3[i8].i = gVarA;
                if (i8 == 0 || i8 == 2) {
                    c.f.a.g gVar2 = cVar2.i;
                    c.f.a.b bVarB = eVar.b();
                    c.f.a.g gVarC = eVar.c();
                    gVarC.f876d = 0;
                    bVarB.b(gVar2, gVarA, gVarC, 0);
                    if (z) {
                        bVarB.f865d.a(eVar.a(1, (String) null), (int) (bVarB.f865d.a(gVarC) * (-1.0f)));
                    }
                    eVar.a(bVarB);
                } else {
                    c.f.a.g gVar3 = cVar2.i;
                    c.f.a.b bVarB2 = eVar.b();
                    c.f.a.g gVarC2 = eVar.c();
                    gVarC2.f876d = 0;
                    bVarB2.a(gVar3, gVarA, gVarC2, 0);
                    if (z) {
                        bVarB2.f865d.a(eVar.a(1, (String) null), (int) (bVarB2.f865d.a(gVarC2) * (-1.0f)));
                    }
                    eVar.a(bVarB2);
                }
            }
        }
        int i9 = this.m0;
        if (i9 == 0) {
            eVar.a(this.u.i, this.s.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.s.i;
            cVar = this.D.u;
        } else if (i9 == 1) {
            eVar.a(this.s.i, this.u.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.s.i;
            cVar = this.D.s;
        } else if (i9 == 2) {
            eVar.a(this.v.i, this.t.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.t.i;
            cVar = this.D.v;
        } else {
            if (i9 != 3) {
                return;
            }
            eVar.a(this.t.i, this.v.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.t.i;
            cVar = this.D.t;
        }
        eVar.a(gVar, cVar.i, 0, 5);
    }

    @Override // c.f.a.h.d
    public boolean a() {
        return true;
    }

    @Override // c.f.a.h.d
    public void m() {
        super.m();
        this.n0.clear();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e A[PHI: r9
      0x004e: PHI (r9v3 float) = (r9v2 float), (r9v4 float) binds: [B:27:0x004c, B:24:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0052 A[SYNTHETIC] */
    @Override // c.f.a.h.d
    public void n() {
        c cVar;
        j jVar;
        int size;
        j jVar2;
        int i;
        int i2;
        c cVar2;
        j jVar3;
        int i3;
        float f;
        c cVar3;
        int i4 = this.m0;
        float f2 = Float.MAX_VALUE;
        if (i4 != 0) {
            if (i4 == 1) {
                cVar3 = this.u;
            } else if (i4 == 2) {
                cVar = this.t;
            } else if (i4 != 3) {
                return;
            } else {
                cVar3 = this.v;
            }
            jVar = cVar3.a;
            f2 = 0.0f;
            size = this.n0.size();
            jVar2 = null;
            for (i = 0; i < size; i++) {
                jVar3 = this.n0.get(i);
                if (jVar3.f917b != 1) {
                    return;
                }
                i3 = this.m0;
                if (i3 != 0 || i3 == 2) {
                    f = jVar3.g;
                    if (f < f2) {
                        jVar2 = jVar3.f;
                        f2 = f;
                    }
                } else {
                    f = jVar3.g;
                    if (f > f2) {
                        jVar2 = jVar3.f;
                        f2 = f;
                    }
                }
            }
            jVar.f = jVar2;
            jVar.g = f2;
            jVar.a();
            i2 = this.m0;
            if (i2 != 0) {
                cVar2 = this.u;
            } else if (i2 != 1) {
                cVar2 = this.s;
            } else if (i2 != 2) {
                cVar2 = this.v;
            } else if (i2 != 3) {
                return;
            } else {
                cVar2 = this.t;
            }
            cVar2.a.a(jVar2, f2);
        }
        cVar = this.s;
        jVar = cVar.a;
        size = this.n0.size();
        jVar2 = null;
        while (i < size) {
            jVar3 = this.n0.get(i);
            if (jVar3.f917b != 1) {
                return;
            }
            i3 = this.m0;
            if (i3 != 0) {
                f = jVar3.g;
                if (f < f2) {
                    jVar2 = jVar3.f;
                    f2 = f;
                }
            } else {
                f = jVar3.g;
                if (f < f2) {
                    jVar2 = jVar3.f;
                    f2 = f;
                }
            }
        }
        jVar.f = jVar2;
        jVar.g = f2;
        jVar.a();
        i2 = this.m0;
        if (i2 != 0) {
            cVar2 = this.u;
        } else if (i2 != 1) {
            cVar2 = this.s;
        } else if (i2 != 2) {
            cVar2 = this.v;
        } else if (i2 != 3) {
            return;
        } else {
            cVar2 = this.t;
        }
        cVar2.a.a(jVar2, f2);
    }
}
