package c.e;

import com.amazonaws.util.RuntimeHttpUtils;

/* JADX INFO: loaded from: classes.dex */
public class g<E> implements Cloneable {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f830b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f833e;

    public g() {
        int iC = f.c(10);
        this.f831c = new long[iC];
        this.f832d = new Object[iC];
    }

    public E a(int i) {
        if (this.f830b) {
            b();
        }
        return (E) this.f832d[i];
    }

    public E a(long j) {
        return b(j, null);
    }

    public void a() {
        int i = this.f833e;
        Object[] objArr = this.f832d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f833e = 0;
        this.f830b = false;
    }

    public void a(long j, E e2) {
        int i = this.f833e;
        if (i != 0 && j <= this.f831c[i - 1]) {
            c(j, e2);
            return;
        }
        if (this.f830b && this.f833e >= this.f831c.length) {
            b();
        }
        int i2 = this.f833e;
        if (i2 >= this.f831c.length) {
            int iC = f.c(i2 + 1);
            long[] jArr = new long[iC];
            Object[] objArr = new Object[iC];
            long[] jArr2 = this.f831c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f832d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f831c = jArr;
            this.f832d = objArr;
        }
        this.f831c[i2] = j;
        this.f832d[i2] = e2;
        this.f833e = i2 + 1;
    }

    public E b(long j, E e2) {
        int iA = f.a(this.f831c, this.f833e, j);
        if (iA >= 0) {
            Object[] objArr = this.f832d;
            if (objArr[iA] != f) {
                return (E) objArr[iA];
            }
        }
        return e2;
    }

    public final void b() {
        int i = this.f833e;
        long[] jArr = this.f831c;
        Object[] objArr = this.f832d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f830b = false;
        this.f833e = i2;
    }

    public int c() {
        if (this.f830b) {
            b();
        }
        return this.f833e;
    }

    public void c(long j, E e2) {
        int iA = f.a(this.f831c, this.f833e, j);
        if (iA >= 0) {
            this.f832d[iA] = e2;
            return;
        }
        int iA2 = iA ^ (-1);
        if (iA2 < this.f833e) {
            Object[] objArr = this.f832d;
            if (objArr[iA2] == f) {
                this.f831c[iA2] = j;
                objArr[iA2] = e2;
                return;
            }
        }
        if (this.f830b && this.f833e >= this.f831c.length) {
            b();
            iA2 = f.a(this.f831c, this.f833e, j) ^ (-1);
        }
        int i = this.f833e;
        if (i >= this.f831c.length) {
            int iC = f.c(i + 1);
            long[] jArr = new long[iC];
            Object[] objArr2 = new Object[iC];
            long[] jArr2 = this.f831c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f832d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f831c = jArr;
            this.f832d = objArr2;
        }
        int i2 = this.f833e;
        if (i2 - iA2 != 0) {
            long[] jArr3 = this.f831c;
            int i3 = iA2 + 1;
            System.arraycopy(jArr3, iA2, jArr3, i3, i2 - iA2);
            Object[] objArr4 = this.f832d;
            System.arraycopy(objArr4, iA2, objArr4, i3, this.f833e - iA2);
        }
        this.f831c[iA2] = j;
        this.f832d[iA2] = e2;
        this.f833e++;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public g<E> m0clone() {
        try {
            g<E> gVar = (g) super.clone();
            gVar.f831c = (long[]) this.f831c.clone();
            gVar.f832d = (Object[]) this.f832d.clone();
            return gVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f833e * 28);
        sb.append('{');
        for (int i = 0; i < this.f833e; i++) {
            if (i > 0) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
            if (this.f830b) {
                b();
            }
            sb.append(this.f831c[i]);
            sb.append('=');
            E eA = a(i);
            if (eA != this) {
                sb.append(eA);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
