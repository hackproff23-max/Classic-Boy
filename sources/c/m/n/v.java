package c.m.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends d {
    public c.e.d<a> j = new c.e.d<>(64);
    public int k = -1;
    public Object l;
    public int m;

    public static class a extends d.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1307c;

        public a(int i, int i2, int i3) {
            super(i);
            this.f1306b = i2;
            this.f1307c = i3;
        }
    }

    public final int a(int i, int i2, int i3) {
        int iA;
        boolean z;
        int i4 = this.g;
        if (i4 >= 0 && (i4 != c() || this.g != i - 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.g;
        if (i5 >= 0) {
            iA = i3 - ((e.b) this.f1283b).a(i5);
        } else if (this.j.b() <= 0 || i != c() + 1) {
            iA = 0;
        } else {
            int iC = c();
            while (true) {
                if (iC < this.k) {
                    z = false;
                    break;
                }
                if (c(iC).a == i2) {
                    z = true;
                    break;
                }
                iC--;
            }
            if (!z) {
                iC = c();
            }
            iA = this.f1284c ? (-c(iC).f1307c) - this.f1285d : c(iC).f1307c + this.f1285d;
            for (int i6 = iC + 1; i6 <= c(); i6++) {
                iA -= c(i6).f1306b;
            }
        }
        a aVar = new a(i2, iA, 0);
        c.e.d<a> dVar = this.j;
        a[] aVarArr = dVar.a;
        int i7 = dVar.f823c;
        aVarArr[i7] = aVar;
        int i8 = dVar.f824d & (i7 + 1);
        dVar.f823c = i8;
        if (i8 == dVar.f822b) {
            dVar.a();
        }
        Object obj = this.l;
        if (obj != null) {
            aVar.f1307c = this.m;
            this.l = null;
        } else {
            aVar.f1307c = ((e.b) this.f1283b).a(i, true, this.a, false);
            obj = this.a[0];
        }
        Object obj2 = obj;
        if (this.j.b() == 1) {
            this.g = i;
            this.f = i;
            this.k = i;
        } else {
            int i9 = this.g;
            if (i9 < 0) {
                this.g = i;
                this.f = i;
            } else {
                this.g = i9 + 1;
            }
        }
        ((e.b) this.f1283b).a(obj2, i, aVar.f1307c, i2, i3);
        return aVar.f1307c;
    }

    @Override // c.m.n.d
    public final boolean a(int i, boolean z) {
        boolean zD;
        if (((e.b) this.f1283b).a() == 0) {
            return false;
        }
        if (!z && a(i)) {
            return false;
        }
        try {
            if (c(i, z)) {
                zD = true;
                this.a[0] = null;
            } else {
                zD = d(i, z);
                this.a[0] = null;
            }
            return zD;
        } finally {
            this.a[0] = null;
            this.l = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    @Override // c.m.n.d
    public final c.e.e[] a(int i, int i2) {
        for (int i3 = 0; i3 < this.f1286e; i3++) {
            c.e.e eVar = this.h[i3];
            eVar.f826c = eVar.f825b;
        }
        if (i >= 0) {
            while (i <= i2) {
                c.e.e eVar2 = this.h[c(i).a];
                if (eVar2.a() <= 0) {
                    eVar2.a(i);
                } else {
                    int i4 = eVar2.f825b;
                    int i5 = eVar2.f826c;
                    if (i4 == i5) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    int[] iArr = eVar2.a;
                    int i6 = (i5 - 1) & eVar2.f827d;
                    if (iArr[i6] != i - 1) {
                        eVar2.a(i);
                    } else {
                        if (i4 == i5) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        int i7 = iArr[i6];
                        eVar2.f826c = i6;
                    }
                }
                eVar2.a(i);
                i++;
            }
        }
        return this.h;
    }

    public final int b(int i, int i2, int i3) {
        int i4 = this.f;
        if (i4 >= 0 && (i4 != this.k || i4 != i + 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.k;
        a aVarC = i5 >= 0 ? c(i5) : null;
        int iA = ((e.b) this.f1283b).a(this.k);
        a aVar = new a(i2, 0, 0);
        c.e.d<a> dVar = this.j;
        int i6 = (dVar.f822b - 1) & dVar.f824d;
        dVar.f822b = i6;
        dVar.a[i6] = aVar;
        if (i6 == dVar.f823c) {
            dVar.a();
        }
        Object obj = this.l;
        if (obj != null) {
            aVar.f1307c = this.m;
            this.l = null;
        } else {
            aVar.f1307c = ((e.b) this.f1283b).a(i, false, this.a, false);
            obj = this.a[0];
        }
        Object obj2 = obj;
        this.f = i;
        this.k = i;
        if (this.g < 0) {
            this.g = i;
        }
        int i7 = !this.f1284c ? i3 - aVar.f1307c : i3 + aVar.f1307c;
        if (aVarC != null) {
            aVarC.f1306b = iA - i7;
        }
        ((e.b) this.f1283b).a(obj2, i, aVar.f1307c, i2, i7);
        return aVar.f1307c;
    }

    @Override // c.m.n.d
    public final boolean b(int i, boolean z) {
        boolean zF;
        if (((e.b) this.f1283b).a() == 0) {
            return false;
        }
        if (!z && b(i)) {
            return false;
        }
        try {
            if (e(i, z)) {
                zF = true;
                this.a[0] = null;
            } else {
                zF = f(i, z);
                this.a[0] = null;
            }
            return zF;
        } finally {
            this.a[0] = null;
            this.l = null;
        }
    }

    public final int c() {
        return (this.j.b() + this.k) - 1;
    }

    @Override // c.m.n.d
    public final a c(int i) {
        int i2 = i - this.k;
        if (i2 < 0 || i2 >= this.j.b()) {
            return null;
        }
        c.e.d<a> dVar = this.j;
        if (dVar == null) {
            throw null;
        }
        if (i2 < 0 || i2 >= dVar.b()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return dVar.a[dVar.f824d & (dVar.f822b + i2)];
    }

    public final boolean c(int i, boolean z) {
        int i2;
        int iA;
        int i3;
        if (this.j.b() == 0) {
            return false;
        }
        int iA2 = ((e.b) this.f1283b).a();
        int i4 = this.g;
        if (i4 >= 0) {
            i2 = i4 + 1;
            iA = ((e.b) this.f1283b).a(i4);
        } else {
            int i5 = this.i;
            i2 = i5 != -1 ? i5 : 0;
            if (i2 > c() + 1 || i2 < this.k) {
                c.e.d<a> dVar = this.j;
                dVar.b(dVar.b());
                return false;
            }
            if (i2 > c()) {
                return false;
            }
            iA = Integer.MAX_VALUE;
        }
        int iC = c();
        int i6 = i2;
        while (i6 < iA2 && i6 <= iC) {
            a aVarC = c(i6);
            if (iA != Integer.MAX_VALUE) {
                iA += aVarC.f1306b;
            }
            int i7 = aVarC.a;
            int iA3 = ((e.b) this.f1283b).a(i6, true, this.a, false);
            if (iA3 != aVarC.f1307c) {
                aVarC.f1307c = iA3;
                this.j.a(iC - i6);
                i3 = i6;
            } else {
                i3 = iC;
            }
            this.g = i6;
            if (this.f < 0) {
                this.f = i6;
            }
            ((e.b) this.f1283b).a(this.a[0], i6, iA3, i7, iA);
            if (!z && a(i)) {
                return true;
            }
            if (iA == Integer.MAX_VALUE) {
                iA = ((e.b) this.f1283b).a(i6);
            }
            if (i7 == this.f1286e - 1 && z) {
                return true;
            }
            i6++;
            iC = i3;
        }
        return false;
    }

    public abstract boolean d(int i, boolean z);

    @Override // c.m.n.d
    public void e(int i) {
        super.e(i);
        this.j.a((c() - i) + 1);
        if (this.j.b() == 0) {
            this.k = -1;
        }
    }

    public final boolean e(int i, boolean z) {
        int iA;
        int i2;
        int i3;
        if (this.j.b() == 0) {
            return false;
        }
        int i4 = this.f;
        if (i4 < 0) {
            iA = Integer.MAX_VALUE;
            int i5 = this.i;
            i2 = i5 != -1 ? i5 : 0;
            if (i2 <= c()) {
                int i6 = this.k;
                if (i2 >= i6 - 1) {
                    if (i2 < i6) {
                        return false;
                    }
                    i3 = 0;
                }
            }
            c.e.d<a> dVar = this.j;
            dVar.b(dVar.b());
            return false;
        }
        iA = ((e.b) this.f1283b).a(i4);
        i3 = c(this.f).f1306b;
        i2 = this.f - 1;
        int iMax = Math.max(e.this.x, this.k);
        while (i2 >= iMax) {
            a aVarC = c(i2);
            int i7 = aVarC.a;
            int iA2 = ((e.b) this.f1283b).a(i2, false, this.a, false);
            if (iA2 != aVarC.f1307c) {
                this.j.b((i2 + 1) - this.k);
                this.k = this.f;
                this.l = this.a[0];
                this.m = iA2;
                return false;
            }
            this.f = i2;
            if (this.g < 0) {
                this.g = i2;
            }
            ((e.b) this.f1283b).a(this.a[0], i2, iA2, i7, iA - i3);
            if (!z && b(i)) {
                return true;
            }
            iA = ((e.b) this.f1283b).a(i2);
            i3 = aVarC.f1306b;
            if (i7 == 0 && z) {
                return true;
            }
            i2--;
        }
        return false;
    }

    public abstract boolean f(int i, boolean z);
}
