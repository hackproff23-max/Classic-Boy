package c.m.n;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class t extends d {
    public final d.a j = new d.a(0);

    public t() {
        f(1);
    }

    @Override // c.m.n.d
    public final int a(boolean z, int i, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        return this.f1284c ? ((e.b) this.f1283b).a(i) : ((e.b) this.f1283b).a(i) + ((e.b) this.f1283b).b(i);
    }

    @Override // c.m.n.d
    public void a(int i, int i2, RecyclerView.o.c cVar) {
        int iD;
        int iA;
        if (!this.f1284c ? i2 < 0 : i2 > 0) {
            if (this.g == ((e.b) this.f1283b).a() - 1) {
                return;
            }
            iD = c();
            int iB = ((e.b) this.f1283b).b(this.g) + this.f1285d;
            int iA2 = ((e.b) this.f1283b).a(this.g);
            if (this.f1284c) {
                iB = -iB;
            }
            iA = iB + iA2;
        } else {
            if (this.f == 0) {
                return;
            }
            iD = d();
            iA = ((e.b) this.f1283b).a(this.f) + (this.f1284c ? this.f1285d : -this.f1285d);
        }
        ((c.s.d.m.b) cVar).a(iD, Math.abs(iA - i));
    }

    @Override // c.m.n.d
    public final boolean a(int i, boolean z) {
        int iB;
        if (((e.b) this.f1283b).a() == 0) {
            return false;
        }
        if (!z && a(i)) {
            return false;
        }
        int iC = c();
        boolean z2 = false;
        while (iC < ((e.b) this.f1283b).a()) {
            int iA = ((e.b) this.f1283b).a(iC, true, this.a, false);
            if (this.f < 0 || this.g < 0) {
                iB = this.f1284c ? Integer.MAX_VALUE : RecyclerView.UNDEFINED_DURATION;
                this.f = iC;
            } else if (this.f1284c) {
                int i2 = iC - 1;
                iB = (((e.b) this.f1283b).a(i2) - ((e.b) this.f1283b).b(i2)) - this.f1285d;
            } else {
                int i3 = iC - 1;
                iB = this.f1285d + ((e.b) this.f1283b).b(i3) + ((e.b) this.f1283b).a(i3);
            }
            this.g = iC;
            ((e.b) this.f1283b).a(this.a[0], iC, iA, 0, iB);
            if (z || a(i)) {
                return true;
            }
            iC++;
            z2 = true;
        }
        return z2;
    }

    @Override // c.m.n.d
    public final c.e.e[] a(int i, int i2) {
        c.e.e[] eVarArr = this.h;
        c.e.e eVar = eVarArr[0];
        eVar.f826c = eVar.f825b;
        eVarArr[0].a(i);
        this.h[0].a(i2);
        return this.h;
    }

    @Override // c.m.n.d
    public final int b(boolean z, int i, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        return this.f1284c ? ((e.b) this.f1283b).a(i) - ((e.b) this.f1283b).b(i) : ((e.b) this.f1283b).a(i);
    }

    @Override // c.m.n.d
    public final boolean b(int i, boolean z) {
        int iA;
        if (((e.b) this.f1283b).a() == 0) {
            return false;
        }
        if (!z && b(i)) {
            return false;
        }
        int i2 = e.this.x;
        int iD = d();
        boolean z2 = false;
        while (iD >= i2) {
            int iA2 = ((e.b) this.f1283b).a(iD, false, this.a, false);
            if (this.f < 0 || this.g < 0) {
                iA = this.f1284c ? RecyclerView.UNDEFINED_DURATION : Integer.MAX_VALUE;
                this.f = iD;
                this.g = iD;
            } else {
                if (this.f1284c) {
                    iA = ((e.b) this.f1283b).a(iD + 1) + this.f1285d + iA2;
                } else {
                    iA = (((e.b) this.f1283b).a(iD + 1) - this.f1285d) - iA2;
                }
                this.f = iD;
            }
            ((e.b) this.f1283b).a(this.a[0], iD, iA2, 0, iA);
            if (z || b(i)) {
                return true;
            }
            iD--;
            z2 = true;
        }
        return z2;
    }

    public int c() {
        int i = this.g;
        if (i >= 0) {
            return i + 1;
        }
        int i2 = this.i;
        if (i2 != -1) {
            return Math.min(i2, ((e.b) this.f1283b).a() - 1);
        }
        return 0;
    }

    @Override // c.m.n.d
    public final d.a c(int i) {
        return this.j;
    }

    public int d() {
        int i = this.f;
        if (i >= 0) {
            return i - 1;
        }
        int i2 = this.i;
        return i2 != -1 ? Math.min(i2, ((e.b) this.f1283b).a() - 1) : ((e.b) this.f1283b).a() - 1;
    }
}
