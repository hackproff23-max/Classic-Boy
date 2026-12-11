package c.f.a.h;

/* JADX INFO: loaded from: classes.dex */
public class j extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f915e;
    public j f;
    public float g;
    public j i;
    public int h = 0;
    public k j = null;
    public int k = 1;
    public k l = null;
    public int m = 1;

    public j(c cVar) {
        this.f913c = cVar;
    }

    public String a(int i) {
        if (i == 1) {
            return "DIRECT";
        }
        if (i == 2) {
            return "CENTER";
        }
        if (i == 3) {
            return "MATCH";
        }
        if (i == 4) {
            return "CHAIN";
        }
        return i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public void a(int i, j jVar, int i2) {
        this.h = i;
        this.f914d = jVar;
        this.f915e = i2;
        jVar.a.add(this);
    }

    public void a(c.f.a.e eVar) {
        c.f.a.g gVar = this.f913c.i;
        j jVar = this.f;
        if (jVar == null) {
            eVar.a(gVar, (int) (this.g + 0.5f));
        } else {
            eVar.a(gVar, eVar.a(jVar.f913c), (int) (this.g + 0.5f), 6);
        }
    }

    public void a(j jVar, float f) {
        if (this.f917b == 0 || !(this.f == jVar || this.g == f)) {
            this.f = jVar;
            this.g = f;
            if (this.f917b == 1) {
                b();
            }
            a();
        }
    }

    public void a(j jVar, int i) {
        this.f914d = jVar;
        this.f915e = i;
        jVar.a.add(this);
    }

    public void a(j jVar, int i, k kVar) {
        this.f914d = jVar;
        jVar.a.add(this);
        this.j = kVar;
        this.k = i;
        kVar.a.add(this);
    }

    @Override // c.f.a.h.l
    public void d() {
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        j jVar5;
        j jVar6;
        float f;
        j jVar7;
        float fJ;
        float f2;
        j jVar8;
        float f3;
        boolean z = true;
        if (this.f917b == 1 || this.h == 4) {
            return;
        }
        k kVar = this.j;
        if (kVar != null) {
            if (kVar.f917b != 1) {
                return;
            } else {
                this.f915e = this.k * kVar.f916c;
            }
        }
        k kVar2 = this.l;
        if (kVar2 != null) {
            if (kVar2.f917b != 1) {
                return;
            } else {
                float f4 = kVar2.f916c;
            }
        }
        if (this.h == 1 && ((jVar8 = this.f914d) == null || jVar8.f917b == 1)) {
            j jVar9 = this.f914d;
            if (jVar9 == null) {
                this.f = this;
                f3 = this.f915e;
            } else {
                this.f = jVar9.f;
                f3 = jVar9.g + this.f915e;
            }
            this.g = f3;
            a();
            return;
        }
        if (this.h == 2 && (jVar4 = this.f914d) != null && jVar4.f917b == 1 && (jVar5 = this.i) != null && (jVar6 = jVar5.f914d) != null && jVar6.f917b == 1) {
            this.f = jVar4.f;
            jVar5.f = jVar6.f;
            c.EnumC0019c enumC0019c = this.f913c.f887c;
            int i = 0;
            if (enumC0019c != c.EnumC0019c.RIGHT && enumC0019c != c.EnumC0019c.BOTTOM) {
                z = false;
            }
            if (z) {
                f = this.f914d.g;
                jVar7 = this.i.f914d;
            } else {
                f = this.i.f914d.g;
                jVar7 = this.f914d;
            }
            float f5 = f - jVar7.g;
            c cVar = this.f913c;
            c.EnumC0019c enumC0019c2 = cVar.f887c;
            if (enumC0019c2 == c.EnumC0019c.LEFT || enumC0019c2 == c.EnumC0019c.RIGHT) {
                fJ = f5 - this.f913c.f886b.j();
                f2 = this.f913c.f886b.V;
            } else {
                fJ = f5 - cVar.f886b.d();
                f2 = this.f913c.f886b.W;
            }
            int iA = this.f913c.a();
            int iA2 = this.i.f913c.a();
            if (this.f913c.f888d == this.i.f913c.f888d) {
                f2 = 0.5f;
                iA2 = 0;
            } else {
                i = iA;
            }
            float f6 = i;
            float f7 = iA2;
            float f8 = (fJ - f6) - f7;
            if (z) {
                j jVar10 = this.i;
                jVar10.g = (f8 * f2) + jVar10.f914d.g + f7;
                this.g = (this.f914d.g - f6) - ((1.0f - f2) * f8);
            } else {
                this.g = (f8 * f2) + this.f914d.g + f6;
                j jVar11 = this.i;
                jVar11.g = (jVar11.f914d.g - f7) - ((1.0f - f2) * f8);
            }
        } else if (this.h != 3 || (jVar = this.f914d) == null || jVar.f917b != 1 || (jVar2 = this.i) == null || (jVar3 = jVar2.f914d) == null || jVar3.f917b != 1) {
            if (this.h == 5) {
                this.f913c.f886b.n();
                return;
            }
            return;
        } else {
            this.f = jVar.f;
            jVar2.f = jVar3.f;
            this.g = jVar.g + this.f915e;
            jVar2.g = jVar3.g + jVar2.f915e;
        }
        a();
        this.i.a();
    }

    public void e() {
        this.f917b = 0;
        this.a.clear();
        this.f914d = null;
        this.f915e = 0.0f;
        this.j = null;
        this.k = 1;
        this.l = null;
        this.m = 1;
        this.f = null;
        this.g = 0.0f;
        this.i = null;
        this.h = 0;
    }

    public String toString() {
        StringBuilder sbA;
        String str;
        if (this.f917b != 1) {
            sbA = d.a.a.a.a.a("{ ");
            sbA.append(this.f913c);
            str = " UNRESOLVED} type: ";
        } else if (this.f == this) {
            sbA = d.a.a.a.a.a("[");
            sbA.append(this.f913c);
            sbA.append(", RESOLVED: ");
            sbA.append(this.g);
            str = "]  type: ";
        } else {
            sbA = d.a.a.a.a.a("[");
            sbA.append(this.f913c);
            sbA.append(", RESOLVED: ");
            sbA.append(this.f);
            sbA.append(":");
            sbA.append(this.g);
            str = "] type: ";
        }
        sbA.append(str);
        sbA.append(a(this.h));
        return sbA.toString();
    }
}
