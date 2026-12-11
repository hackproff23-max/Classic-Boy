package c.f.a;

import com.amazonaws.util.RuntimeHttpUtils;

/* JADX INFO: loaded from: classes.dex */
public class b implements e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f865d;
    public g a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f863b = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f866e = false;

    public b(c cVar) {
        this.f865d = new a(this, cVar);
    }

    public b a(e eVar, int i) {
        this.f865d.a(eVar.a(i, "ep"), 1.0f);
        this.f865d.a(eVar.a(i, "em"), -1.0f);
        return this;
    }

    public b a(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f863b = i;
        }
        if (z) {
            this.f865d.a(gVar, 1.0f);
            this.f865d.a(gVar2, -1.0f);
            this.f865d.a(gVar3, -1.0f);
        } else {
            this.f865d.a(gVar, -1.0f);
            this.f865d.a(gVar2, 1.0f);
            this.f865d.a(gVar3, 1.0f);
        }
        return this;
    }

    public b a(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f865d.a(gVar, -1.0f);
        this.f865d.a(gVar2, 1.0f);
        this.f865d.a(gVar3, f);
        this.f865d.a(gVar4, -f);
        return this;
    }

    @Override // c.f.a.e.a
    public void a(g gVar) {
        int i = gVar.f876d;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f865d.a(gVar, f);
    }

    public b b(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f863b = i;
        }
        if (z) {
            this.f865d.a(gVar, 1.0f);
            this.f865d.a(gVar2, -1.0f);
            this.f865d.a(gVar3, 1.0f);
        } else {
            this.f865d.a(gVar, -1.0f);
            this.f865d.a(gVar2, 1.0f);
            this.f865d.a(gVar3, -1.0f);
        }
        return this;
    }

    public b b(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f865d.a(gVar3, 0.5f);
        this.f865d.a(gVar4, 0.5f);
        this.f865d.a(gVar, -0.5f);
        this.f865d.a(gVar2, -0.5f);
        this.f863b = -f;
        return this;
    }

    public void b(g gVar) {
        g gVar2 = this.a;
        if (gVar2 != null) {
            this.f865d.a(gVar2, -1.0f);
            this.a = null;
        }
        float fA = this.f865d.a(gVar, true) * (-1.0f);
        this.a = gVar;
        if (fA == 1.0f) {
            return;
        }
        this.f863b /= fA;
        a aVar = this.f865d;
        int i = aVar.i;
        for (int i2 = 0; i != -1 && i2 < aVar.a; i2++) {
            float[] fArr = aVar.h;
            fArr[i] = fArr[i] / fA;
            i = aVar.g[i];
        }
    }

    public String toString() {
        String string;
        boolean z;
        StringBuilder sbA;
        String str;
        StringBuilder sb;
        if (this.a == null) {
            string = "0";
        } else {
            StringBuilder sbA2 = d.a.a.a.a.a("");
            sbA2.append(this.a);
            string = sbA2.toString();
        }
        String strB = d.a.a.a.a.b(string, " = ");
        if (this.f863b != 0.0f) {
            StringBuilder sbA3 = d.a.a.a.a.a(strB);
            sbA3.append(this.f863b);
            strB = sbA3.toString();
            z = true;
        } else {
            z = false;
        }
        int i = this.f865d.a;
        for (int i2 = 0; i2 < i; i2++) {
            g gVarA = this.f865d.a(i2);
            if (gVarA != null) {
                float fB = this.f865d.b(i2);
                if (fB != 0.0f) {
                    String string2 = gVarA.toString();
                    if (z) {
                        if (fB > 0.0f) {
                            strB = d.a.a.a.a.b(strB, " + ");
                        } else {
                            sbA = d.a.a.a.a.a(strB);
                            str = " - ";
                            sbA.append(str);
                            strB = sbA.toString();
                            fB *= -1.0f;
                        }
                    } else if (fB < 0.0f) {
                        sbA = d.a.a.a.a.a(strB);
                        str = "- ";
                        sbA.append(str);
                        strB = sbA.toString();
                        fB *= -1.0f;
                    }
                    if (fB == 1.0f) {
                        sb = new StringBuilder();
                    } else {
                        sb = new StringBuilder();
                        sb.append(strB);
                        sb.append(fB);
                        strB = RuntimeHttpUtils.SPACE;
                    }
                    strB = d.a.a.a.a.a(sb, strB, string2);
                    z = true;
                }
            }
        }
        return !z ? d.a.a.a.a.b(strB, "0.0") : strB;
    }
}
