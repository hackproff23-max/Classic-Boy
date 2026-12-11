package c.f.a.h;

import com.amazonaws.util.RuntimeHttpUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static float j0 = 0.5f;
    public c[] A;
    public ArrayList<c> B;
    public a[] C;
    public d D;
    public int E;
    public int F;
    public float G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public Object X;
    public int Y;
    public String Z;
    public String a0;
    public boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f902c;
    public boolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f903d;
    public boolean d0;
    public int e0;
    public int f0;
    public float[] g0;
    public d[] h0;
    public d[] i0;
    public c z;
    public int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f901b = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f904e = 0;
    public int f = 0;
    public int[] g = new int[2];
    public int h = 0;
    public int i = 0;
    public float j = 1.0f;
    public int k = 0;
    public int l = 0;
    public float m = 1.0f;
    public int n = -1;
    public float o = 1.0f;
    public f p = null;
    public int[] q = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float r = 0.0f;
    public c s = new c(this, c.EnumC0019c.LEFT);
    public c t = new c(this, c.EnumC0019c.TOP);
    public c u = new c(this, c.EnumC0019c.RIGHT);
    public c v = new c(this, c.EnumC0019c.BOTTOM);
    public c w = new c(this, c.EnumC0019c.BASELINE);
    public c x = new c(this, c.EnumC0019c.CENTER_X);
    public c y = new c(this, c.EnumC0019c.CENTER_Y);

    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        c cVar = new c(this, c.EnumC0019c.CENTER);
        this.z = cVar;
        this.A = new c[]{this.s, this.u, this.t, this.v, this.w, cVar};
        ArrayList<c> arrayList = new ArrayList<>();
        this.B = arrayList;
        a aVar = a.FIXED;
        this.C = new a[]{aVar, aVar};
        this.D = null;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        float f = j0;
        this.V = f;
        this.W = f;
        this.Y = 0;
        this.Z = null;
        this.a0 = null;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = new float[]{-1.0f, -1.0f};
        this.h0 = new d[]{null, null};
        this.i0 = new d[]{null, null};
        arrayList.add(this.s);
        this.B.add(this.t);
        this.B.add(this.u);
        this.B.add(this.v);
        this.B.add(this.x);
        this.B.add(this.y);
        this.B.add(this.z);
        this.B.add(this.w);
    }

    public c a(c.EnumC0019c enumC0019c) {
        switch (enumC0019c) {
            case NONE:
                return null;
            case LEFT:
                return this.s;
            case TOP:
                return this.t;
            case RIGHT:
                return this.u;
            case BOTTOM:
                return this.v;
            case BASELINE:
                return this.w;
            case CENTER:
                return this.z;
            case CENTER_X:
                return this.x;
            case CENTER_Y:
                return this.y;
            default:
                throw new AssertionError(enumC0019c.name());
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0119  */
    /* JADX WARN: Code duplicated, block: B:81:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x0126 A[PHI: r1
      0x0126: PHI (r1v92 int) = (r1v83 int), (r1v95 int), (r1v95 int) binds: [B:81:0x0122, B:49:0x00a7, B:43:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01e7, code lost:
    
        if (r8 != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01f6, code lost:
    
        if (r8 != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01f8, code lost:
    
        r6.a(r3, 1, f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0201, code lost:
    
        r6.f914d = r3;
        r6.f915e = r1;
        r3.a.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r17) {
        /*
            Method dump skipped, instruction units count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.f.a.h.d.a(int):void");
    }

    public void a(int i, int i2) {
        this.I = i;
        int i3 = i2 - i;
        this.E = i3;
        int i4 = this.R;
        if (i3 < i4) {
            this.E = i4;
        }
    }

    public void a(int i, int i2, int i3) {
        if (i3 == 0) {
            this.I = i;
            int i4 = i2 - i;
            this.E = i4;
            int i5 = this.R;
            if (i4 < i5) {
                this.E = i5;
            }
        } else if (i3 == 1) {
            this.J = i;
            int i6 = i2 - i;
            this.F = i6;
            int i7 = this.S;
            if (i6 < i7) {
                this.F = i7;
            }
        }
        this.c0 = true;
    }

    public void a(c.f.a.c cVar) {
        this.s.d();
        this.t.d();
        this.u.d();
        this.v.d();
        this.w.d();
        this.z.d();
        this.x.d();
        this.y.d();
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0202  */
    /* JADX WARN: Code duplicated, block: B:158:0x020e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0212  */
    /* JADX WARN: Code duplicated, block: B:241:0x039c  */
    /* JADX WARN: Code duplicated, block: B:242:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:245:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:246:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:251:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:252:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:254:0x040e  */
    /* JADX WARN: Code duplicated, block: B:257:0x0418  */
    /* JADX WARN: Code duplicated, block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    public void a(c.f.a.e eVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z5;
        c.f.a.e eVar2;
        boolean z6;
        c.f.a.g gVar;
        d dVar;
        c.f.a.g gVarA;
        d dVar2;
        c.f.a.g gVarA2;
        c.f.a.g gVar2;
        d dVar3;
        int i5;
        int i6;
        c.f.a.g gVar3;
        c.f.a.g gVar4;
        c.f.a.g gVar5;
        c.f.a.g gVar6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c.f.a.g gVarA3 = eVar.a(this.s);
        c.f.a.g gVarA4 = eVar.a(this.u);
        c.f.a.g gVarA5 = eVar.a(this.t);
        c.f.a.g gVarA6 = eVar.a(this.v);
        c.f.a.g gVarA7 = eVar.a(this.w);
        d dVar4 = this.D;
        if (dVar4 != null) {
            boolean z7 = dVar4 != null && dVar4.C[0] == a.WRAP_CONTENT;
            d dVar5 = this.D;
            boolean z8 = dVar5 != null && dVar5.C[1] == a.WRAP_CONTENT;
            if (d(0)) {
                ((e) this.D).a(this, 0);
            } else {
                c cVar5 = this.s;
                c cVar6 = cVar5.f888d;
                boolean z9 = (cVar6 != null && cVar6.f888d == cVar5) || ((cVar2 = (cVar = this.u).f888d) != null && cVar2.f888d == cVar);
                if (d(1)) {
                    ((e) this.D).a(this, 1);
                } else {
                    c cVar7 = this.t;
                    c cVar8 = cVar7.f888d;
                    boolean z10 = (cVar8 == null && cVar8.f888d == cVar7) || ((cVar4 = (cVar3 = this.v).f888d) != null && cVar4.f888d == cVar3);
                    if (z7 && this.Y != 8 && this.s.f888d == null && this.u.f888d == null) {
                        eVar.b(eVar.a(this.D.u), gVarA4, 0, 1);
                    }
                    if (z8 && this.Y != 8 && this.t.f888d == null && this.v.f888d == null && this.w == null) {
                        eVar.b(eVar.a(this.D.v), gVarA6, 0, 1);
                    }
                    z = z7;
                    z3 = z8;
                    z2 = z9;
                    z4 = z10;
                }
                if (z7) {
                    eVar.b(eVar.a(this.D.u), gVarA4, 0, 1);
                }
                if (z8) {
                    eVar.b(eVar.a(this.D.v), gVarA6, 0, 1);
                }
                z = z7;
                z3 = z8;
                z2 = z9;
                z4 = z10;
            }
            if (d(1)) {
                ((e) this.D).a(this, 1);
            } else {
                c cVar9 = this.t;
                c cVar10 = cVar9.f888d;
                if (cVar10 == null) {
                }
                if (z7) {
                    eVar.b(eVar.a(this.D.u), gVarA4, 0, 1);
                }
                if (z8) {
                    eVar.b(eVar.a(this.D.v), gVarA6, 0, 1);
                }
                z = z7;
                z3 = z8;
                z2 = z9;
                z4 = z10;
            }
            if (z7) {
                eVar.b(eVar.a(this.D.u), gVarA4, 0, 1);
            }
            if (z8) {
                eVar.b(eVar.a(this.D.v), gVarA6, 0, 1);
            }
            z = z7;
            z3 = z8;
            z2 = z9;
            z4 = z10;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        int i13 = this.E;
        int i14 = this.R;
        if (i13 < i14) {
            i13 = i14;
        }
        int i15 = this.F;
        int i16 = this.S;
        if (i15 < i16) {
            i15 = i16;
        }
        boolean z11 = this.C[0] != a.MATCH_CONSTRAINT;
        boolean z12 = this.C[1] != a.MATCH_CONSTRAINT;
        this.n = this.H;
        float f = this.G;
        this.o = f;
        int i17 = this.f904e;
        int i18 = this.f;
        if (f <= 0.0f || this.Y == 8) {
            i = i13;
            i2 = i15;
            i3 = i17;
            i4 = i18;
            z5 = false;
        } else {
            if (this.C[0] == a.MATCH_CONSTRAINT && i17 == 0) {
                i17 = 3;
            }
            if (this.C[1] == a.MATCH_CONSTRAINT && i18 == 0) {
                i18 = 3;
            }
            a[] aVarArr = this.C;
            a aVar = aVarArr[0];
            a aVar2 = a.MATCH_CONSTRAINT;
            if (aVar == aVar2 && aVarArr[1] == aVar2 && i17 == 3 && i18 == 3) {
                if (this.n == -1) {
                    if (z11 && !z12) {
                        this.n = 0;
                    } else if (!z11 && z12) {
                        this.n = 1;
                        if (this.H == -1) {
                            this.o = 1.0f / this.o;
                        }
                    }
                }
                if (this.n == 0 && (!this.t.b() || !this.v.b())) {
                    i9 = 1;
                } else if (this.n != 1 || (this.s.b() && this.u.b())) {
                    if (this.n == -1 && (!this.t.b() || !this.v.b() || !this.s.b() || !this.u.b())) {
                        if (!this.t.b() && this.v.b()) {
                            i12 = 0;
                        } else if (!this.s.b() && this.u.b()) {
                            this.o = 1.0f / this.o;
                            i12 = 1;
                        }
                        this.n = i12;
                    }
                    if (this.n == -1) {
                        if (!z && !z3) {
                            i11 = 0;
                        } else if (z && z3) {
                            this.o = 1.0f / this.o;
                            i11 = 1;
                        }
                        this.n = i11;
                    }
                    if (this.n == -1) {
                        if (this.h <= 0 && this.k == 0) {
                            i10 = 0;
                        } else if (this.h != 0 && this.k > 0) {
                            this.o = 1.0f / this.o;
                            i10 = 1;
                        }
                        this.n = i10;
                    }
                    if (this.n == -1 && z && z3) {
                        this.o = 1.0f / this.o;
                        this.n = 1;
                    }
                } else {
                    i9 = 0;
                }
                this.n = i9;
                if (this.n == -1) {
                    if (!this.t.b()) {
                        if (!this.s.b()) {
                        }
                    } else if (!this.s.b()) {
                    }
                }
                if (this.n == -1) {
                    if (!z) {
                        if (z) {
                        }
                    } else if (z) {
                    }
                }
                if (this.n == -1) {
                    if (this.h <= 0) {
                        if (this.h != 0) {
                        }
                    } else if (this.h != 0) {
                    }
                }
                if (this.n == -1) {
                    this.o = 1.0f / this.o;
                    this.n = 1;
                }
            } else {
                a[] aVarArr2 = this.C;
                a aVar3 = aVarArr2[0];
                a aVar4 = a.MATCH_CONSTRAINT;
                if (aVar3 == aVar4 && i17 == 3) {
                    this.n = 0;
                    i13 = (int) (this.o * this.F);
                    if (aVarArr2[1] != aVar4) {
                        i = i13;
                        i2 = i15;
                        i4 = i18;
                        z5 = false;
                        i3 = 4;
                    }
                } else {
                    if (this.C[1] == a.MATCH_CONSTRAINT && i18 == 3) {
                        this.n = 1;
                        if (this.H == -1) {
                            this.o = 1.0f / this.o;
                        }
                        i = i13;
                        i2 = (int) (this.o * this.E);
                        i3 = i17;
                        if (this.C[0] != a.MATCH_CONSTRAINT) {
                            z5 = false;
                            i4 = 4;
                        }
                    }
                    i4 = i18;
                    z5 = true;
                }
            }
            i = i13;
            i2 = i15;
            i3 = i17;
            i4 = i18;
            z5 = true;
        }
        int[] iArr = this.g;
        iArr[0] = i3;
        iArr[1] = i4;
        boolean z13 = z5 && ((i8 = this.n) == 0 || i8 == -1);
        boolean z14 = this.C[0] == a.WRAP_CONTENT && (this instanceof e);
        boolean z15 = !this.z.b();
        if (this.a != 2) {
            d dVar6 = this.D;
            c.f.a.g gVarA8 = dVar6 != null ? eVar.a(dVar6.u) : null;
            d dVar7 = this.D;
            a(eVar, z, dVar7 != null ? eVar.a(dVar7.s) : null, gVarA8, this.C[0], z14, this.s, this.u, this.I, i, this.R, this.q[0], this.V, z13, z2, i3, this.h, this.i, this.j, z15);
        }
        if (this.f901b == 2) {
            return;
        }
        boolean z16 = this.C[1] == a.WRAP_CONTENT && (this instanceof e);
        boolean z17 = z5 && ((i7 = this.n) == 1 || i7 == -1);
        int i19 = this.Q;
        if (i19 > 0) {
            j jVar = this.w.a;
            eVar2 = eVar;
            if (jVar.f917b == 1) {
                jVar.a(eVar2);
            } else {
                gVar = gVarA5;
                eVar2.a(gVarA7, gVar, i19, 6);
                c cVar11 = this.w.f888d;
                if (cVar11 != null) {
                    eVar2.a(gVarA7, eVar2.a(cVar11), 0, 6);
                    z6 = false;
                } else {
                    z6 = z15;
                }
            }
            dVar = this.D;
            if (dVar != null) {
                gVarA = eVar2.a(dVar.v);
            } else {
                gVarA = null;
            }
            dVar2 = this.D;
            if (dVar2 != null) {
                gVarA2 = eVar2.a(dVar2.t);
            } else {
                gVarA2 = null;
            }
            boolean z18 = z3;
            gVar2 = gVar;
            a(eVar, z18, gVarA2, gVarA, this.C[1], z16, this.t, this.v, this.J, i2, this.S, this.q[1], this.W, z17, z4, i4, this.k, this.l, this.m, z6);
            if (z5) {
                i5 = 6;
                dVar3 = this;
                i6 = dVar3.n;
                float f2 = dVar3.o;
                if (i6 == 1) {
                    gVar3 = gVarA6;
                    gVar4 = gVar2;
                    gVar5 = gVarA4;
                    gVar6 = gVarA3;
                } else {
                    i5 = 6;
                    gVar3 = gVarA4;
                    gVar4 = gVarA3;
                    gVar5 = gVarA6;
                    gVar6 = gVar2;
                }
                eVar.a(gVar3, gVar4, gVar5, gVar6, f2, i5);
            } else {
                dVar3 = this;
            }
            if (dVar3.z.b()) {
                d dVar8 = dVar3.z.f888d.f886b;
                float radians = (float) Math.toRadians(dVar3.r + 90.0f);
                int iA = dVar3.z.a();
                c.f.a.g gVarA9 = eVar.a(dVar3.a(c.EnumC0019c.LEFT));
                c.f.a.g gVarA10 = eVar.a(dVar3.a(c.EnumC0019c.TOP));
                c.f.a.g gVarA11 = eVar.a(dVar3.a(c.EnumC0019c.RIGHT));
                c.f.a.g gVarA12 = eVar.a(dVar3.a(c.EnumC0019c.BOTTOM));
                c.f.a.g gVarA13 = eVar.a(dVar8.a(c.EnumC0019c.LEFT));
                c.f.a.g gVarA14 = eVar.a(dVar8.a(c.EnumC0019c.TOP));
                c.f.a.g gVarA15 = eVar.a(dVar8.a(c.EnumC0019c.RIGHT));
                c.f.a.g gVarA16 = eVar.a(dVar8.a(c.EnumC0019c.BOTTOM));
                c.f.a.b bVarB = eVar.b();
                double d2 = radians;
                double dSin = Math.sin(d2);
                double d3 = iA;
                Double.isNaN(d3);
                Double.isNaN(d3);
                bVarB.b(gVarA10, gVarA12, gVarA14, gVarA16, (float) (dSin * d3));
                eVar.a(bVarB);
                c.f.a.b bVarB2 = eVar.b();
                double dCos = Math.cos(d2);
                Double.isNaN(d3);
                Double.isNaN(d3);
                bVarB2.b(gVarA9, gVarA11, gVarA13, gVarA15, (float) (dCos * d3));
                eVar.a(bVarB2);
            }
        }
        eVar2 = eVar;
        gVar = gVarA5;
        z6 = z15;
        dVar = this.D;
        if (dVar != null) {
            gVarA = eVar2.a(dVar.v);
        } else {
            gVarA = null;
        }
        dVar2 = this.D;
        if (dVar2 != null) {
            gVarA2 = eVar2.a(dVar2.t);
        } else {
            gVarA2 = null;
        }
        boolean z19 = z3;
        gVar2 = gVar;
        a(eVar, z19, gVarA2, gVarA, this.C[1], z16, this.t, this.v, this.J, i2, this.S, this.q[1], this.W, z17, z4, i4, this.k, this.l, this.m, z6);
        if (z5) {
            i5 = 6;
            dVar3 = this;
            i6 = dVar3.n;
            float f3 = dVar3.o;
            if (i6 == 1) {
                gVar3 = gVarA6;
                gVar4 = gVar2;
                gVar5 = gVarA4;
                gVar6 = gVarA3;
            } else {
                i5 = 6;
                gVar3 = gVarA4;
                gVar4 = gVarA3;
                gVar5 = gVarA6;
                gVar6 = gVar2;
            }
            eVar.a(gVar3, gVar4, gVar5, gVar6, f3, i5);
        } else {
            dVar3 = this;
        }
        if (dVar3.z.b()) {
            d dVar9 = dVar3.z.f888d.f886b;
            float radians2 = (float) Math.toRadians(dVar3.r + 90.0f);
            int iA2 = dVar3.z.a();
            c.f.a.g gVarA17 = eVar.a(dVar3.a(c.EnumC0019c.LEFT));
            c.f.a.g gVarA18 = eVar.a(dVar3.a(c.EnumC0019c.TOP));
            c.f.a.g gVarA19 = eVar.a(dVar3.a(c.EnumC0019c.RIGHT));
            c.f.a.g gVarA110 = eVar.a(dVar3.a(c.EnumC0019c.BOTTOM));
            c.f.a.g gVarA111 = eVar.a(dVar9.a(c.EnumC0019c.LEFT));
            c.f.a.g gVarA112 = eVar.a(dVar9.a(c.EnumC0019c.TOP));
            c.f.a.g gVarA113 = eVar.a(dVar9.a(c.EnumC0019c.RIGHT));
            c.f.a.g gVarA114 = eVar.a(dVar9.a(c.EnumC0019c.BOTTOM));
            c.f.a.b bVarB3 = eVar.b();
            double d4 = radians2;
            double dSin2 = Math.sin(d4);
            double d5 = iA2;
            Double.isNaN(d5);
            Double.isNaN(d5);
            bVarB3.b(gVarA18, gVarA110, gVarA112, gVarA114, (float) (dSin2 * d5));
            eVar.a(bVarB3);
            c.f.a.b bVarB4 = eVar.b();
            double dCos2 = Math.cos(d4);
            Double.isNaN(d5);
            Double.isNaN(d5);
            bVarB4.b(gVarA17, gVarA19, gVarA111, gVarA113, (float) (dCos2 * d5));
            eVar.a(bVarB4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x026f  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x02c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x02d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x02e1  */
    public final void a(c.f.a.e eVar, boolean z, c.f.a.g gVar, c.f.a.g gVar2, a aVar, boolean z2, c cVar, c cVar2, int i, int i2, int i3, int i4, float f, boolean z3, boolean z4, int i5, int i6, int i7, float f2, boolean z5) {
        boolean z6;
        int iMin;
        int i8;
        c.f.a.g gVarA;
        d dVar;
        c.EnumC0019c enumC0019c;
        int i9;
        char c2;
        int i10;
        boolean z7;
        int i11;
        c.f.a.g gVar3;
        boolean z8;
        boolean z9;
        int i12;
        c.f.a.g gVar4;
        c.f.a.g gVar5;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        c.f.a.g gVarA2 = eVar.a(cVar);
        c.f.a.g gVarA3 = eVar.a(cVar2);
        c.f.a.g gVarA4 = eVar.a(cVar.f888d);
        c.f.a.g gVarA5 = eVar.a(cVar2.f888d);
        if (eVar.g) {
            j jVar = cVar.a;
            if (jVar.f917b == 1 && cVar2.a.f917b == 1) {
                jVar.a(eVar);
                cVar2.a.a(eVar);
                if (z4 || !z) {
                    return;
                }
                eVar.b(gVar2, gVarA3, 0, 6);
                return;
            }
        }
        boolean zB = cVar.b();
        boolean zB2 = cVar2.b();
        boolean zB3 = this.z.b();
        int i16 = zB ? 1 : 0;
        if (zB2) {
            i16++;
        }
        if (zB3) {
            i16++;
        }
        int i17 = i16;
        int i18 = z3 ? 3 : i5;
        int iOrdinal = aVar.ordinal();
        int i19 = i17;
        boolean z14 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i18 == 4) ? false : true;
        if (this.Y == 8) {
            iMin = 0;
            z6 = false;
        } else {
            z6 = z14;
            iMin = i2;
        }
        if (z5) {
            if (!zB && !zB2 && !zB3) {
                eVar.a(gVarA2, i);
            } else if (zB && !zB2) {
                eVar.a(gVarA2, gVarA4, cVar.a(), 6);
            }
        }
        if (z6) {
            int i20 = i6;
            int i21 = i7;
            if (i20 == -2) {
                i20 = iMin;
            }
            if (i21 == -2) {
                i21 = iMin;
            }
            if (i20 > 0) {
                eVar.b(gVarA3, gVarA2, i20, 6);
                iMin = Math.max(iMin, i20);
            }
            if (i21 > 0) {
                eVar.c(gVarA3, gVarA2, i21, 6);
                iMin = Math.min(iMin, i21);
            }
            if (i18 != 1) {
                i8 = i21;
                if (i18 == 2) {
                    c.EnumC0019c enumC0019c2 = cVar.f887c;
                    if (enumC0019c2 == c.EnumC0019c.TOP || enumC0019c2 == c.EnumC0019c.BOTTOM) {
                        gVarA = eVar.a(this.D.a(c.EnumC0019c.TOP));
                        dVar = this.D;
                        enumC0019c = c.EnumC0019c.BOTTOM;
                    } else {
                        gVarA = eVar.a(this.D.a(c.EnumC0019c.LEFT));
                        dVar = this.D;
                        enumC0019c = c.EnumC0019c.RIGHT;
                    }
                    c.f.a.b bVarB = eVar.b();
                    i9 = i8;
                    c2 = 2;
                    bVarB.a(gVarA3, gVarA2, eVar.a(dVar.a(enumC0019c)), gVarA, f2);
                    eVar.a(bVarB);
                    z6 = false;
                } else {
                    c2 = 2;
                    i9 = i8;
                }
            } else if (z) {
                eVar.a(gVarA3, gVarA2, iMin, 6);
                c2 = 2;
                i9 = i21;
            } else {
                i8 = i21;
                if (z4) {
                    eVar.a(gVarA3, gVarA2, iMin, 4);
                } else {
                    eVar.a(gVarA3, gVarA2, iMin, 1);
                }
                c2 = 2;
                i9 = i8;
            }
            if (!z6 || i19 == c2 || z3) {
                i10 = i20;
                z7 = z6;
            } else {
                i10 = i20;
                int iMax = Math.max(i10, iMin);
                if (i9 > 0) {
                    iMax = Math.min(i9, iMax);
                }
                eVar.a(gVarA3, gVarA2, iMax, 6);
                z7 = false;
            }
        } else {
            if (z2) {
                eVar.a(gVarA3, gVarA2, 0, 3);
                if (i3 > 0) {
                    eVar.b(gVarA3, gVarA2, i3, 6);
                }
                if (i4 < Integer.MAX_VALUE) {
                    eVar.c(gVarA3, gVarA2, i4, 6);
                }
            } else {
                eVar.a(gVarA3, gVarA2, iMin, 6);
            }
            i10 = i6;
            z7 = z6;
            i18 = i18;
            i19 = i19;
            gVarA5 = gVarA5;
            gVarA4 = gVarA4;
            i9 = i7;
        }
        if (!z5 || z4) {
            if (i19 >= 2 || !z) {
                return;
            }
            eVar.b(gVarA2, gVar, 0, 6);
            eVar.b(gVar2, gVarA3, 0, 6);
            return;
        }
        if (zB || zB2 || zB3) {
            i11 = 0;
            if (!zB || zB2) {
                if (zB || !zB2) {
                    c.f.a.g gVar6 = gVarA5;
                    if (zB && zB2) {
                        if (z7) {
                            if (z && i3 == 0) {
                                eVar.b(gVarA3, gVarA2, 0, 6);
                            }
                            int i22 = i18;
                            if (i22 == 0) {
                                if (i9 > 0 || i10 > 0) {
                                    i15 = 4;
                                    z13 = true;
                                } else {
                                    i15 = 6;
                                    z13 = false;
                                }
                                gVar3 = gVarA4;
                                eVar.a(gVarA2, gVar3, cVar.a(), i15);
                                eVar.a(gVarA3, gVar6, -cVar2.a(), i15);
                                z8 = i9 > 0 || i10 > 0;
                                z9 = z13;
                                i12 = 5;
                            } else {
                                gVar3 = gVarA4;
                                if (i22 == 1) {
                                    z8 = true;
                                    z9 = true;
                                    i12 = 6;
                                } else {
                                    if (i22 == 3) {
                                        int i23 = (z3 || this.n == -1 || i9 > 0) ? 4 : 6;
                                        eVar.a(gVarA2, gVar3, cVar.a(), i23);
                                        eVar.a(gVarA3, gVar6, -cVar2.a(), i23);
                                        z8 = true;
                                        z9 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    i12 = 5;
                                    if (z8) {
                                        z11 = true;
                                        gVar4 = gVar3;
                                        gVar5 = gVarA3;
                                        eVar.a(gVarA2, gVar3, cVar.a(), f, gVar6, gVarA3, cVar2.a(), i12);
                                        z12 = cVar.f888d.f886b instanceof c.f.a.h.a;
                                        boolean z15 = cVar2.f888d.f886b instanceof c.f.a.h.a;
                                        if (!z12 && !z15) {
                                            z10 = z;
                                            i13 = 6;
                                            i14 = 5;
                                        } else if (z12 && z15) {
                                            z11 = z;
                                            i13 = 5;
                                            i14 = 6;
                                            z10 = true;
                                        }
                                        if (z9) {
                                            i13 = 6;
                                            i14 = 6;
                                        }
                                        if ((z7 && z10) || z9) {
                                            eVar.b(gVarA2, gVar4, cVar.a(), i14);
                                        }
                                        if ((z7 && z11) || z9) {
                                            eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                                        }
                                        i11 = 0;
                                        if (z) {
                                            eVar.b(gVarA2, gVar, 0, 6);
                                        }
                                    } else {
                                        gVar4 = gVar3;
                                        gVar5 = gVarA3;
                                    }
                                    z10 = z;
                                    z11 = z10;
                                    i13 = 5;
                                    i14 = 5;
                                    if (z9) {
                                        i13 = 6;
                                        i14 = 6;
                                    }
                                    if (z7) {
                                        eVar.b(gVarA2, gVar4, cVar.a(), i14);
                                    } else {
                                        eVar.b(gVarA2, gVar4, cVar.a(), i14);
                                    }
                                    if (z7) {
                                        eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                                    } else {
                                        eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                                    }
                                    i11 = 0;
                                    if (z) {
                                        eVar.b(gVarA2, gVar, 0, 6);
                                    }
                                }
                            }
                            if (z8) {
                                z11 = true;
                                gVar4 = gVar3;
                                gVar5 = gVarA3;
                                eVar.a(gVarA2, gVar3, cVar.a(), f, gVar6, gVarA3, cVar2.a(), i12);
                                z12 = cVar.f888d.f886b instanceof c.f.a.h.a;
                                boolean z16 = cVar2.f888d.f886b instanceof c.f.a.h.a;
                                if (!z12) {
                                }
                                if (z12) {
                                }
                            } else {
                                gVar4 = gVar3;
                                gVar5 = gVarA3;
                            }
                            z10 = z;
                            z11 = z10;
                            i13 = 5;
                            i14 = 5;
                            if (z9) {
                                i13 = 6;
                                i14 = 6;
                            }
                            if (z7) {
                                eVar.b(gVarA2, gVar4, cVar.a(), i14);
                            } else {
                                eVar.b(gVarA2, gVar4, cVar.a(), i14);
                            }
                            if (z7) {
                                eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                            } else {
                                eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                            }
                            i11 = 0;
                            if (z) {
                                eVar.b(gVarA2, gVar, 0, 6);
                            }
                        } else {
                            gVar3 = gVarA4;
                            z8 = true;
                        }
                        z9 = false;
                        i12 = 5;
                        if (z8) {
                            z11 = true;
                            gVar4 = gVar3;
                            gVar5 = gVarA3;
                            eVar.a(gVarA2, gVar3, cVar.a(), f, gVar6, gVarA3, cVar2.a(), i12);
                            z12 = cVar.f888d.f886b instanceof c.f.a.h.a;
                            boolean z17 = cVar2.f888d.f886b instanceof c.f.a.h.a;
                            if (!z12) {
                            }
                            if (z12) {
                            }
                        } else {
                            gVar4 = gVar3;
                            gVar5 = gVarA3;
                        }
                        z10 = z;
                        z11 = z10;
                        i13 = 5;
                        i14 = 5;
                        if (z9) {
                            i13 = 6;
                            i14 = 6;
                        }
                        if (z7) {
                            eVar.b(gVarA2, gVar4, cVar.a(), i14);
                        } else {
                            eVar.b(gVarA2, gVar4, cVar.a(), i14);
                        }
                        if (z7) {
                            eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                        } else {
                            eVar.c(gVar5, gVar6, -cVar2.a(), i13);
                        }
                        i11 = 0;
                        if (z) {
                            eVar.b(gVarA2, gVar, 0, 6);
                        }
                    }
                } else {
                    eVar.a(gVarA3, gVarA5, -cVar2.a(), 6);
                    if (z) {
                        eVar.b(gVarA2, gVar, 0, 5);
                    }
                }
            } else if (z) {
                eVar.b(gVar2, gVarA3, i11, 5);
            }
            gVar5 = gVarA3;
        } else if (z) {
            i11 = 0;
            eVar.b(gVar2, gVarA3, i11, 5);
            gVar5 = gVarA3;
        } else {
            gVar5 = gVarA3;
            i11 = 0;
        }
        if (z) {
            eVar.b(gVar2, gVar5, i11, 6);
        }
    }

    public void a(c.EnumC0019c enumC0019c, d dVar, c.EnumC0019c enumC0019c2, int i, int i2) {
        a(enumC0019c).a(dVar.a(enumC0019c2), i, i2, c.b.STRONG, 0, true);
    }

    public void a(a aVar) {
        this.C[0] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            f(this.T);
        }
    }

    public boolean a() {
        return this.Y != 8;
    }

    public a b(int i) {
        if (i == 0) {
            return e();
        }
        if (i == 1) {
            return i();
        }
        return null;
    }

    public ArrayList<c> b() {
        return this.B;
    }

    public void b(int i, int i2) {
        this.O = i;
        this.P = i2;
    }

    public void b(c.f.a.e eVar) {
        eVar.a(this.s);
        eVar.a(this.t);
        eVar.a(this.u);
        eVar.a(this.v);
        if (this.Q > 0) {
            eVar.a(this.w);
        }
    }

    public void b(a aVar) {
        this.C[1] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            e(this.U);
        }
    }

    public int c() {
        return this.J + this.F;
    }

    public int c(int i) {
        if (i == 0) {
            return j();
        }
        if (i == 1) {
            return d();
        }
        return 0;
    }

    public void c(int i, int i2) {
        this.J = i;
        int i3 = i2 - i;
        this.F = i3;
        int i4 = this.S;
        if (i3 < i4) {
            this.F = i4;
        }
    }

    public void c(c.f.a.e eVar) {
        int i;
        int i2;
        int iB = eVar.b(this.s);
        int iB2 = eVar.b(this.t);
        int iB3 = eVar.b(this.u);
        int iB4 = eVar.b(this.v);
        int i3 = iB4 - iB2;
        if (iB3 - iB < 0 || i3 < 0 || iB == Integer.MIN_VALUE || iB == Integer.MAX_VALUE || iB2 == Integer.MIN_VALUE || iB2 == Integer.MAX_VALUE || iB3 == Integer.MIN_VALUE || iB3 == Integer.MAX_VALUE || iB4 == Integer.MIN_VALUE || iB4 == Integer.MAX_VALUE) {
            iB4 = 0;
            iB = 0;
            iB2 = 0;
            iB3 = 0;
        }
        int i4 = iB3 - iB;
        int i5 = iB4 - iB2;
        this.I = iB;
        this.J = iB2;
        if (this.Y == 8) {
            this.E = 0;
            this.F = 0;
            return;
        }
        if (this.C[0] == a.FIXED && i4 < (i2 = this.E)) {
            i4 = i2;
        }
        if (this.C[1] == a.FIXED && i5 < (i = this.F)) {
            i5 = i;
        }
        this.E = i4;
        this.F = i5;
        int i6 = this.S;
        if (i5 < i6) {
            this.F = i6;
        }
        int i7 = this.E;
        int i8 = this.R;
        if (i7 < i8) {
            this.E = i8;
        }
        this.c0 = true;
    }

    public int d() {
        if (this.Y == 8) {
            return 0;
        }
        return this.F;
    }

    public final boolean d(int i) {
        int i2 = i * 2;
        c[] cVarArr = this.A;
        if (cVarArr[i2].f888d != null && cVarArr[i2].f888d.f888d != cVarArr[i2]) {
            int i3 = i2 + 1;
            if (cVarArr[i3].f888d != null && cVarArr[i3].f888d.f888d == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public a e() {
        return this.C[0];
    }

    public void e(int i) {
        this.F = i;
        int i2 = this.S;
        if (i < i2) {
            this.F = i2;
        }
    }

    public k f() {
        if (this.f903d == null) {
            this.f903d = new k();
        }
        return this.f903d;
    }

    public void f(int i) {
        this.E = i;
        int i2 = this.R;
        if (i < i2) {
            this.E = i2;
        }
    }

    public k g() {
        if (this.f902c == null) {
            this.f902c = new k();
        }
        return this.f902c;
    }

    public int h() {
        return this.I + this.E;
    }

    public a i() {
        return this.C[1];
    }

    public int j() {
        if (this.Y == 8) {
            return 0;
        }
        return this.E;
    }

    public boolean k() {
        return this.s.a.f917b == 1 && this.u.a.f917b == 1 && this.t.a.f917b == 1 && this.v.a.f917b == 1;
    }

    public void l() {
        this.s.c();
        this.t.c();
        this.u.c();
        this.v.c();
        this.w.c();
        this.x.c();
        this.y.c();
        this.z.c();
        this.D = null;
        this.r = 0.0f;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        float f = j0;
        this.V = f;
        this.W = f;
        a[] aVarArr = this.C;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.X = null;
        this.Y = 0;
        this.a0 = null;
        this.e0 = 0;
        this.f0 = 0;
        float[] fArr = this.g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.a = -1;
        this.f901b = -1;
        int[] iArr = this.q;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f904e = 0;
        this.f = 0;
        this.j = 1.0f;
        this.m = 1.0f;
        this.i = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.h = 0;
        this.k = 0;
        this.n = -1;
        this.o = 1.0f;
        k kVar = this.f902c;
        if (kVar != null) {
            kVar.f917b = 0;
            kVar.a.clear();
            kVar.f916c = 0.0f;
        }
        k kVar2 = this.f903d;
        if (kVar2 != null) {
            kVar2.f917b = 0;
            kVar2.a.clear();
            kVar2.f916c = 0.0f;
        }
        this.p = null;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
    }

    public void m() {
        for (int i = 0; i < 6; i++) {
            this.A[i].a.e();
        }
    }

    public void n() {
    }

    public void o() {
        int i = this.I;
        int i2 = this.J;
        this.M = i;
        this.N = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a0 != null ? d.a.a.a.a.a(d.a.a.a.a.a("type: "), this.a0, RuntimeHttpUtils.SPACE) : "");
        sb.append(this.Z != null ? d.a.a.a.a.a(d.a.a.a.a.a("id: "), this.Z, RuntimeHttpUtils.SPACE) : "");
        sb.append("(");
        sb.append(this.I);
        sb.append(RuntimeHttpUtils.COMMA);
        sb.append(this.J);
        sb.append(") - (");
        sb.append(this.E);
        sb.append(" x ");
        sb.append(this.F);
        sb.append(") wrap: (");
        sb.append(this.T);
        sb.append(" x ");
        sb.append(this.U);
        sb.append(")");
        return sb.toString();
    }
}
