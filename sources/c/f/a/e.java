package c.f.a;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static int p = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f870c;
    public b[] f;
    public final c l;
    public final a o;
    public int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, g> f869b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f871d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f872e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public g[] m = new g[p];
    public int n = 0;

    public interface a {
        void a(g gVar);
    }

    public e() {
        this.f = null;
        this.f = new b[32];
        e();
        c cVar = new c();
        this.l = cVar;
        this.f870c = new d(cVar);
        this.o = new b(this.l);
    }

    public b a(g gVar, g gVar2, int i, int i2) {
        b bVarB = b();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            bVarB.f863b = i;
        }
        if (z) {
            bVarB.f865d.a(gVar, 1.0f);
            bVarB.f865d.a(gVar2, -1.0f);
        } else {
            bVarB.f865d.a(gVar, -1.0f);
            bVarB.f865d.a(gVar2, 1.0f);
        }
        if (i2 != 6) {
            bVarB.a(this, i2);
        }
        a(bVarB);
        return bVarB;
    }

    public g a(int i, String str) {
        if (this.i + 1 >= this.f872e) {
            d();
        }
        g gVarA = a(g.a.ERROR, str);
        int i2 = this.a + 1;
        this.a = i2;
        this.i++;
        gVarA.f874b = i2;
        gVarA.f876d = i;
        this.l.f868c[i2] = gVarA;
        this.f870c.a(gVarA);
        return gVarA;
    }

    public final g a(g.a aVar, String str) {
        g gVarA = this.l.f867b.a();
        if (gVarA == null) {
            gVarA = new g(aVar);
        } else {
            gVarA.a();
        }
        gVarA.g = aVar;
        int i = this.n;
        int i2 = p;
        if (i >= i2) {
            int i3 = i2 * 2;
            p = i3;
            this.m = (g[]) Arrays.copyOf(this.m, i3);
        }
        g[] gVarArr = this.m;
        int i4 = this.n;
        this.n = i4 + 1;
        gVarArr[i4] = gVarA;
        return gVarA;
    }

    public g a(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.f872e) {
            d();
        }
        if (obj instanceof c.f.a.h.c) {
            c.f.a.h.c cVar = (c.f.a.h.c) obj;
            gVar = cVar.i;
            if (gVar == null) {
                cVar.d();
                gVar = cVar.i;
            }
            int i = gVar.f874b;
            if (i == -1 || i > this.a || this.l.f868c[i] == null) {
                if (gVar.f874b != -1) {
                    gVar.a();
                }
                int i2 = this.a + 1;
                this.a = i2;
                this.i++;
                gVar.f874b = i2;
                gVar.g = g.a.UNRESTRICTED;
                this.l.f868c[i2] = gVar;
            }
        }
        return gVar;
    }

    public final void a() {
        for (int i = 0; i < this.j; i++) {
            b bVar = this.f[i];
            bVar.a.f877e = bVar.f863b;
        }
    }

    public void a(b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        g gVarA;
        if (bVar == null) {
            return;
        }
        boolean z4 = true;
        if (this.j + 1 >= this.k || this.i + 1 >= this.f872e) {
            d();
        }
        if (bVar.f866e) {
            z = false;
        } else {
            c(bVar);
            if (bVar.a == null && bVar.f863b == 0.0f && bVar.f865d.a == 0) {
                return;
            }
            float f = bVar.f863b;
            if (f < 0.0f) {
                bVar.f863b = f * (-1.0f);
                c.f.a.a aVar = bVar.f865d;
                int i = aVar.i;
                for (int i2 = 0; i != -1 && i2 < aVar.a; i2++) {
                    float[] fArr = aVar.h;
                    fArr[i] = fArr[i] * (-1.0f);
                    i = aVar.g[i];
                }
            }
            c.f.a.a aVar2 = bVar.f865d;
            int i3 = aVar2.i;
            int i4 = 0;
            g gVar = null;
            g gVar2 = null;
            float f2 = 0.0f;
            boolean zB = false;
            float f3 = 0.0f;
            boolean zB2 = false;
            for (int i5 = -1; i3 != i5 && i4 < aVar2.a; i5 = -1) {
                float[] fArr2 = aVar2.h;
                float f4 = fArr2[i3];
                g gVar3 = aVar2.f860c.f868c[aVar2.f[i3]];
                if (f4 < 0.0f) {
                    if (f4 > -0.001f) {
                        fArr2[i3] = 0.0f;
                        gVar3.b(aVar2.f859b);
                        f4 = 0.0f;
                    }
                } else if (f4 < 0.001f) {
                    fArr2[i3] = 0.0f;
                    gVar3.b(aVar2.f859b);
                    f4 = 0.0f;
                }
                if (f4 != 0.0f) {
                    if (gVar3.g == g.a.UNRESTRICTED) {
                        if (gVar2 == null || f2 > f4) {
                            zB = aVar2.b(gVar3);
                            gVar2 = gVar3;
                            f2 = f4;
                        } else if (!zB && aVar2.b(gVar3)) {
                            gVar2 = gVar3;
                            f2 = f4;
                            zB = true;
                        }
                    } else if (gVar2 == null && f4 < 0.0f) {
                        if (gVar == null || f3 > f4) {
                            zB2 = aVar2.b(gVar3);
                            gVar = gVar3;
                            f3 = f4;
                        } else if (!zB2 && aVar2.b(gVar3)) {
                            gVar = gVar3;
                            f3 = f4;
                            zB2 = true;
                        }
                    }
                }
                i3 = aVar2.g[i3];
                i4++;
            }
            if (gVar2 != null) {
                gVar = gVar2;
            }
            if (gVar == null) {
                z2 = true;
            } else {
                bVar.b(gVar);
                z2 = false;
            }
            if (bVar.f865d.a == 0) {
                bVar.f866e = true;
            }
            if (z2) {
                if (this.i + 1 >= this.f872e) {
                    d();
                }
                g gVarA2 = a(g.a.SLACK, (String) null);
                int i6 = this.a + 1;
                this.a = i6;
                this.i++;
                gVarA2.f874b = i6;
                this.l.f868c[i6] = gVarA2;
                bVar.a = gVarA2;
                b(bVar);
                b bVar2 = (b) this.o;
                if (bVar2 == null) {
                    throw null;
                }
                bVar2.a = null;
                bVar2.f865d.a();
                int i7 = 0;
                while (true) {
                    c.f.a.a aVar3 = bVar.f865d;
                    if (i7 >= aVar3.a) {
                        break;
                    }
                    bVar2.f865d.a(aVar3.a(i7), bVar.f865d.b(i7), true);
                    i7++;
                }
                b(this.o);
                if (gVarA2.f875c == -1) {
                    if (bVar.a == gVarA2 && (gVarA = bVar.f865d.a((boolean[]) null, gVarA2)) != null) {
                        bVar.b(gVarA);
                    }
                    if (!bVar.f866e) {
                        bVar.a.c(bVar);
                    }
                    this.j--;
                }
                z3 = true;
            } else {
                z3 = false;
            }
            g gVar4 = bVar.a;
            if (gVar4 == null || (gVar4.g != g.a.UNRESTRICTED && bVar.f863b < 0.0f)) {
                z4 = false;
            }
            if (!z4) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        b(bVar);
    }

    public void a(a aVar) {
        float f;
        boolean z;
        c((b) aVar);
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.j) {
                z = false;
                break;
            }
            b[] bVarArr = this.f;
            if (bVarArr[i].a.g != g.a.UNRESTRICTED && bVarArr[i].f863b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                i2++;
                float f2 = Float.MAX_VALUE;
                int i3 = 0;
                int i4 = -1;
                int i5 = -1;
                int i6 = 0;
                while (i3 < this.j) {
                    b bVar = this.f[i3];
                    if (bVar.a.g != g.a.UNRESTRICTED && !bVar.f866e && bVar.f863b < f) {
                        int i7 = 1;
                        while (i7 < this.i) {
                            g gVar = this.l.f868c[i7];
                            float fA = bVar.f865d.a(gVar);
                            if (fA > f) {
                                for (int i8 = 0; i8 < 7; i8++) {
                                    float f3 = gVar.f[i8] / fA;
                                    if ((f3 < f2 && i8 == i6) || i8 > i6) {
                                        i6 = i8;
                                        f2 = f3;
                                        i4 = i3;
                                        i5 = i7;
                                    }
                                }
                            }
                            i7++;
                            f = 0.0f;
                        }
                    }
                    i3++;
                    f = 0.0f;
                }
                if (i4 != -1) {
                    b bVar2 = this.f[i4];
                    bVar2.a.f875c = -1;
                    bVar2.b(this.l.f868c[i5]);
                    g gVar2 = bVar2.a;
                    gVar2.f875c = i4;
                    gVar2.c(bVar2);
                } else {
                    z2 = true;
                }
                if (i2 > this.i / 2) {
                    z2 = true;
                }
                f = 0.0f;
            }
        }
        b(aVar);
        a();
    }

    public void a(g gVar, int i) {
        b bVarB;
        c.f.a.a aVar;
        float f;
        int i2 = gVar.f875c;
        if (i2 != -1) {
            b bVar = this.f[i2];
            if (!bVar.f866e) {
                if (bVar.f865d.a == 0) {
                    bVar.f866e = true;
                } else {
                    bVarB = b();
                    if (i < 0) {
                        bVarB.f863b = i * (-1);
                        aVar = bVarB.f865d;
                        f = 1.0f;
                    } else {
                        bVarB.f863b = i;
                        aVar = bVarB.f865d;
                        f = -1.0f;
                    }
                    aVar.a(gVar, f);
                }
            }
            bVar.f863b = i;
            return;
        }
        bVarB = b();
        bVarB.a = gVar;
        float f2 = i;
        gVar.f877e = f2;
        bVarB.f863b = f2;
        bVarB.f866e = true;
        a(bVarB);
    }

    public void a(g gVar, g gVar2, int i, float f, g gVar3, g gVar4, int i2, int i3) {
        float f2;
        b bVarB = b();
        if (gVar2 == gVar3) {
            bVarB.f865d.a(gVar, 1.0f);
            bVarB.f865d.a(gVar4, 1.0f);
            bVarB.f865d.a(gVar2, -2.0f);
        } else if (f == 0.5f) {
            bVarB.f865d.a(gVar, 1.0f);
            bVarB.f865d.a(gVar2, -1.0f);
            bVarB.f865d.a(gVar3, -1.0f);
            bVarB.f865d.a(gVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                f2 = (-i) + i2;
                bVarB.f863b = f2;
            }
        } else {
            if (f <= 0.0f) {
                bVarB.f865d.a(gVar, -1.0f);
                bVarB.f865d.a(gVar2, 1.0f);
                f2 = i;
            } else if (f >= 1.0f) {
                bVarB.f865d.a(gVar3, -1.0f);
                bVarB.f865d.a(gVar4, 1.0f);
                f2 = i2;
            } else {
                float f3 = 1.0f - f;
                bVarB.f865d.a(gVar, f3 * 1.0f);
                bVarB.f865d.a(gVar2, f3 * (-1.0f));
                bVarB.f865d.a(gVar3, (-1.0f) * f);
                bVarB.f865d.a(gVar4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    bVarB.f863b = (i2 * f) + ((-i) * f3);
                }
            }
            bVarB.f863b = f2;
        }
        if (i3 != 6) {
            bVarB.a(this, i3);
        }
        a(bVarB);
    }

    public void a(g gVar, g gVar2, g gVar3, g gVar4, float f, int i) {
        b bVarB = b();
        bVarB.a(gVar, gVar2, gVar3, gVar4, f);
        if (i != 6) {
            bVarB.a(this, i);
        }
        a(bVarB);
    }

    public final int b(a aVar) {
        boolean z;
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.i * 2) {
                return i2;
            }
            b bVar = (b) aVar;
            g gVar = bVar.a;
            if (gVar != null) {
                this.h[gVar.f874b] = true;
            }
            g gVarA = bVar.f865d.a(this.h, (g) null);
            if (gVarA != null) {
                boolean[] zArr = this.h;
                int i3 = gVarA.f874b;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (gVarA != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    b bVar2 = this.f[i5];
                    if (bVar2.a.g != g.a.UNRESTRICTED && !bVar2.f866e) {
                        c.f.a.a aVar2 = bVar2.f865d;
                        int i6 = aVar2.i;
                        if (i6 == -1) {
                            z = false;
                            break;
                        }
                        int i7 = 0;
                        while (true) {
                            if (i6 == -1 || i7 >= aVar2.a) {
                                z = false;
                                break;
                            }
                            if (aVar2.f[i6] == gVarA.f874b) {
                                z = true;
                                break;
                            }
                            i6 = aVar2.g[i6];
                            i7++;
                        }
                        if (z) {
                            float fA = bVar2.f865d.a(gVarA);
                            if (fA < 0.0f) {
                                float f2 = (-bVar2.f863b) / fA;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar3 = this.f[i4];
                    bVar3.a.f875c = -1;
                    bVar3.b(gVarA);
                    g gVar2 = bVar3.a;
                    gVar2.f875c = i4;
                    gVar2.c(bVar3);
                }
            }
            z2 = true;
        }
        return i2;
    }

    public int b(Object obj) {
        g gVar = ((c.f.a.h.c) obj).i;
        if (gVar != null) {
            return (int) (gVar.f877e + 0.5f);
        }
        return 0;
    }

    public b b() {
        b bVarA = this.l.a.a();
        if (bVarA == null) {
            bVarA = new b(this.l);
        } else {
            bVarA.a = null;
            bVarA.f865d.a();
            bVarA.f863b = 0.0f;
            bVarA.f866e = false;
        }
        g.k++;
        return bVarA;
    }

    public final void b(b bVar) {
        b[] bVarArr = this.f;
        int i = this.j;
        if (bVarArr[i] != null) {
            this.l.a.a(bVarArr[i]);
        }
        b[] bVarArr2 = this.f;
        int i2 = this.j;
        bVarArr2[i2] = bVar;
        g gVar = bVar.a;
        gVar.f875c = i2;
        this.j = i2 + 1;
        gVar.c(bVar);
    }

    public void b(g gVar, g gVar2, int i, int i2) {
        b bVarB = b();
        g gVarC = c();
        gVarC.f876d = 0;
        bVarB.a(gVar, gVar2, gVarC, i);
        if (i2 != 6) {
            bVarB.f865d.a(a(i2, (String) null), (int) (bVarB.f865d.a(gVarC) * (-1.0f)));
        }
        a(bVarB);
    }

    public g c() {
        if (this.i + 1 >= this.f872e) {
            d();
        }
        g gVarA = a(g.a.SLACK, (String) null);
        int i = this.a + 1;
        this.a = i;
        this.i++;
        gVarA.f874b = i;
        this.l.f868c[i] = gVarA;
        return gVarA;
    }

    public final void c(b bVar) {
        g gVar;
        if (this.j > 0) {
            c.f.a.a aVar = bVar.f865d;
            b[] bVarArr = this.f;
            loop0: while (true) {
                int i = aVar.i;
                int i2 = 0;
                while (true) {
                    if (i == -1 || i2 >= aVar.a) {
                        break loop0;
                    }
                    gVar = aVar.f860c.f868c[aVar.f[i]];
                    if (gVar.f875c != -1) {
                        break;
                    }
                    i = aVar.g[i];
                    i2++;
                }
                float f = aVar.h[i];
                aVar.a(gVar, true);
                b bVar2 = bVarArr[gVar.f875c];
                if (!bVar2.f866e) {
                    c.f.a.a aVar2 = bVar2.f865d;
                    int i3 = aVar2.i;
                    for (int i4 = 0; i3 != -1 && i4 < aVar2.a; i4++) {
                        aVar.a(aVar.f860c.f868c[aVar2.f[i3]], aVar2.h[i3] * f, true);
                        i3 = aVar2.g[i3];
                    }
                }
                bVar.f863b = (bVar2.f863b * f) + bVar.f863b;
                bVar2.a.b(bVar);
            }
            if (bVar.f865d.a == 0) {
                bVar.f866e = true;
            }
        }
    }

    public void c(g gVar, g gVar2, int i, int i2) {
        b bVarB = b();
        g gVarC = c();
        gVarC.f876d = 0;
        bVarB.b(gVar, gVar2, gVarC, i);
        if (i2 != 6) {
            bVarB.f865d.a(a(i2, (String) null), (int) (bVarB.f865d.a(gVarC) * (-1.0f)));
        }
        a(bVarB);
    }

    public final void d() {
        int i = this.f871d * 2;
        this.f871d = i;
        this.f = (b[]) Arrays.copyOf(this.f, i);
        c cVar = this.l;
        cVar.f868c = (g[]) Arrays.copyOf(cVar.f868c, this.f871d);
        int i2 = this.f871d;
        this.h = new boolean[i2];
        this.f872e = i2;
        this.k = i2;
    }

    public final void e() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.f;
            if (i >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i];
            if (bVar != null) {
                this.l.a.a(bVar);
            }
            this.f[i] = null;
            i++;
        }
    }

    public void f() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.l;
            g[] gVarArr = cVar.f868c;
            if (i >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i];
            if (gVar != null) {
                gVar.a();
            }
            i++;
        }
        f<g> fVar = cVar.f867b;
        g[] gVarArr2 = this.m;
        int length = this.n;
        if (fVar == null) {
            throw null;
        }
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            g gVar2 = gVarArr2[i2];
            int i3 = fVar.f873b;
            Object[] objArr = fVar.a;
            if (i3 < objArr.length) {
                objArr[i3] = gVar2;
                fVar.f873b = i3 + 1;
            }
        }
        this.n = 0;
        Arrays.fill(this.l.f868c, (Object) null);
        HashMap<String, g> map = this.f869b;
        if (map != null) {
            map.clear();
        }
        this.a = 0;
        b bVar = (b) this.f870c;
        bVar.f865d.a();
        bVar.a = null;
        bVar.f863b = 0.0f;
        this.i = 1;
        for (int i4 = 0; i4 < this.j; i4++) {
            this.f[i4].f864c = false;
        }
        e();
        this.j = 0;
    }
}
