package c.e;

import com.amazonaws.util.RuntimeHttpUtils;

/* JADX INFO: loaded from: classes.dex */
public class k<E> implements Cloneable {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f858e;

    public k() {
        this(10);
    }

    public k(int i) {
        this.f855b = false;
        if (i == 0) {
            this.f856c = f.a;
            this.f857d = f.f829c;
        } else {
            int iB = f.b(i);
            this.f856c = new int[iB];
            this.f857d = new Object[iB];
        }
    }

    public E a(int i) {
        return b(i, null);
    }

    public final void a() {
        int i = this.f858e;
        int[] iArr = this.f856c;
        Object[] objArr = this.f857d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f855b = false;
        this.f858e = i2;
    }

    public void a(int i, E e2) {
        int i2 = this.f858e;
        if (i2 != 0 && i <= this.f856c[i2 - 1]) {
            c(i, e2);
            return;
        }
        if (this.f855b && this.f858e >= this.f856c.length) {
            a();
        }
        int i3 = this.f858e;
        if (i3 >= this.f856c.length) {
            int iB = f.b(i3 + 1);
            int[] iArr = new int[iB];
            Object[] objArr = new Object[iB];
            int[] iArr2 = this.f856c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f857d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f856c = iArr;
            this.f857d = objArr;
        }
        this.f856c[i3] = i;
        this.f857d[i3] = e2;
        this.f858e = i3 + 1;
    }

    public int b() {
        if (this.f855b) {
            a();
        }
        return this.f858e;
    }

    public int b(int i) {
        if (this.f855b) {
            a();
        }
        return this.f856c[i];
    }

    public E b(int i, E e2) {
        int iA = f.a(this.f856c, this.f858e, i);
        if (iA >= 0) {
            Object[] objArr = this.f857d;
            if (objArr[iA] != f) {
                return (E) objArr[iA];
            }
        }
        return e2;
    }

    public void c(int i) {
        int iA = f.a(this.f856c, this.f858e, i);
        if (iA >= 0) {
            Object[] objArr = this.f857d;
            Object obj = objArr[iA];
            Object obj2 = f;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f855b = true;
            }
        }
    }

    public void c(int i, E e2) {
        int iA = f.a(this.f856c, this.f858e, i);
        if (iA >= 0) {
            this.f857d[iA] = e2;
            return;
        }
        int iA2 = iA ^ (-1);
        if (iA2 < this.f858e) {
            Object[] objArr = this.f857d;
            if (objArr[iA2] == f) {
                this.f856c[iA2] = i;
                objArr[iA2] = e2;
                return;
            }
        }
        if (this.f855b && this.f858e >= this.f856c.length) {
            a();
            iA2 = f.a(this.f856c, this.f858e, i) ^ (-1);
        }
        int i2 = this.f858e;
        if (i2 >= this.f856c.length) {
            int iB = f.b(i2 + 1);
            int[] iArr = new int[iB];
            Object[] objArr2 = new Object[iB];
            int[] iArr2 = this.f856c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f857d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f856c = iArr;
            this.f857d = objArr2;
        }
        int i3 = this.f858e;
        if (i3 - iA2 != 0) {
            int[] iArr3 = this.f856c;
            int i4 = iA2 + 1;
            System.arraycopy(iArr3, iA2, iArr3, i4, i3 - iA2);
            Object[] objArr4 = this.f857d;
            System.arraycopy(objArr4, iA2, objArr4, i4, this.f858e - iA2);
        }
        this.f856c[iA2] = i;
        this.f857d[iA2] = e2;
        this.f858e++;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public k<E> m1clone() {
        try {
            k<E> kVar = (k) super.clone();
            kVar.f856c = (int[]) this.f856c.clone();
            kVar.f857d = (Object[]) this.f857d.clone();
            return kVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public E d(int i) {
        if (this.f855b) {
            a();
        }
        return (E) this.f857d[i];
    }

    public String toString() {
        if (b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f858e * 28);
        sb.append('{');
        for (int i = 0; i < this.f858e; i++) {
            if (i > 0) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
            sb.append(b(i));
            sb.append('=');
            E eD = d(i);
            if (eD != this) {
                sb.append(eD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
