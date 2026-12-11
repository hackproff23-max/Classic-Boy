package c.m.n;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f1283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1286e;
    public c.e.e[] h;
    public Object[] a = new Object[1];
    public int f = -1;
    public int g = -1;
    public int i = -1;

    public static class a {
        public int a;

        public a(int i) {
            this.a = i;
        }
    }

    public interface b {
    }

    public abstract int a(boolean z, int i, int[] iArr);

    public final int a(boolean z, int[] iArr) {
        return a(z, this.f1284c ? this.f : this.g, iArr);
    }

    public void a(int i, int i2, RecyclerView.o.c cVar) {
    }

    public boolean a() {
        return a(this.f1284c ? Integer.MAX_VALUE : RecyclerView.UNDEFINED_DURATION, true);
    }

    public final boolean a(int i) {
        if (this.g < 0) {
            return false;
        }
        if (this.f1284c) {
            if (b(true, (int[]) null) > i + this.f1285d) {
                return false;
            }
        } else if (a(false, (int[]) null) < i - this.f1285d) {
            return false;
        }
        return true;
    }

    public abstract boolean a(int i, boolean z);

    public abstract c.e.e[] a(int i, int i2);

    public abstract int b(boolean z, int i, int[] iArr);

    public final int b(boolean z, int[] iArr) {
        return b(z, this.f1284c ? this.g : this.f, iArr);
    }

    public final void b() {
        if (this.g < this.f) {
            this.g = -1;
            this.f = -1;
        }
    }

    public final boolean b(int i) {
        if (this.g < 0) {
            return false;
        }
        if (this.f1284c) {
            if (a(false, (int[]) null) < i - this.f1285d) {
                return false;
            }
        } else if (b(true, (int[]) null) > i + this.f1285d) {
            return false;
        }
        return true;
    }

    public abstract boolean b(int i, boolean z);

    public abstract a c(int i);

    public final int d(int i) {
        a aVarC = c(i);
        if (aVarC == null) {
            return -1;
        }
        return aVarC.a;
    }

    public void e(int i) {
        int i2;
        if (i >= 0 && (i2 = this.g) >= 0) {
            if (i2 >= i) {
                this.g = i - 1;
            }
            b();
            if (this.f < 0) {
                this.i = i;
            }
        }
    }

    public void f(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.f1286e == i) {
            return;
        }
        this.f1286e = i;
        this.h = new c.e.e[i];
        for (int i2 = 0; i2 < this.f1286e; i2++) {
            this.h[i2] = new c.e.e();
        }
    }
}
