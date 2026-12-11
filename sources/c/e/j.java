package c.e;

import com.amazonaws.util.RuntimeHttpUtils;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Object[] f851e;
    public static int f;
    public static Object[] g;
    public static int h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f854d;

    public j() {
        this.f852b = f.a;
        this.f853c = f.f829c;
        this.f854d = 0;
    }

    public j(int i) {
        if (i == 0) {
            this.f852b = f.a;
            this.f853c = f.f829c;
        } else {
            a(i);
        }
        this.f854d = 0;
    }

    public static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (j.class) {
                if (h < 10) {
                    objArr[0] = g;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    g = objArr;
                    h++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (j.class) {
                if (f < 10) {
                    objArr[0] = f851e;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f851e = objArr;
                    f++;
                }
            }
        }
    }

    public int a() {
        int i = this.f854d;
        if (i == 0) {
            return -1;
        }
        try {
            int iA = f.a(this.f852b, i, 0);
            if (iA < 0 || this.f853c[iA << 1] == null) {
                return iA;
            }
            int i2 = iA + 1;
            while (i2 < i && this.f852b[i2] == 0) {
                if (this.f853c[i2 << 1] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = iA - 1; i3 >= 0 && this.f852b[i3] == 0; i3--) {
                if (this.f853c[i3 << 1] == null) {
                    return i3;
                }
            }
            return i2 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int a(Object obj) {
        return obj == null ? a() : a(obj, obj.hashCode());
    }

    public int a(Object obj, int i) {
        int i2 = this.f854d;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = f.a(this.f852b, i2, i);
            if (iA < 0 || obj.equals(this.f853c[iA << 1])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && this.f852b[i3] == i) {
                if (obj.equals(this.f853c[i3 << 1])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && this.f852b[i4] == i; i4--) {
                if (obj.equals(this.f853c[i4 << 1])) {
                    return i4;
                }
            }
            return i3 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public V a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f853c;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public final void a(int i) {
        if (i == 8) {
            synchronized (j.class) {
                if (g != null) {
                    Object[] objArr = g;
                    this.f853c = objArr;
                    g = (Object[]) objArr[0];
                    this.f852b = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    h--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (j.class) {
                if (f851e != null) {
                    Object[] objArr2 = f851e;
                    this.f853c = objArr2;
                    f851e = (Object[]) objArr2[0];
                    this.f852b = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f--;
                    return;
                }
            }
        }
        this.f852b = new int[i];
        this.f853c = new Object[i << 1];
    }

    public int b(Object obj) {
        int i = this.f854d * 2;
        Object[] objArr = this.f853c;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public void b(int i) {
        int i2 = this.f854d;
        int[] iArr = this.f852b;
        if (iArr.length < i) {
            Object[] objArr = this.f853c;
            a(i);
            if (this.f854d > 0) {
                System.arraycopy(iArr, 0, this.f852b, 0, i2);
                System.arraycopy(objArr, 0, this.f853c, 0, i2 << 1);
            }
            a(iArr, objArr, i2);
        }
        if (this.f854d != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public K c(int i) {
        return (K) this.f853c[i << 1];
    }

    public void clear() {
        int i = this.f854d;
        if (i > 0) {
            int[] iArr = this.f852b;
            Object[] objArr = this.f853c;
            this.f852b = f.a;
            this.f853c = f.f829c;
            this.f854d = 0;
            a(iArr, objArr, i);
        }
        if (this.f854d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return a(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return b(obj) >= 0;
    }

    public V d(int i) {
        Object[] objArr = this.f853c;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f854d;
        int i4 = 0;
        if (i3 <= 1) {
            a(this.f852b, objArr, i3);
            this.f852b = f.a;
            this.f853c = f.f829c;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f852b;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int[] iArr2 = this.f852b;
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.f853c;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.f853c;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                int i9 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArr3 = this.f852b;
                Object[] objArr4 = this.f853c;
                a(i9);
                if (i3 != this.f854d) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f852b, 0, i);
                    System.arraycopy(objArr4, 0, this.f853c, 0, i2);
                }
                if (i < i5) {
                    int i10 = i + 1;
                    int i11 = i5 - i;
                    System.arraycopy(iArr3, i10, this.f852b, i, i11);
                    System.arraycopy(objArr4, i10 << 1, this.f853c, i2, i11 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.f854d) {
            throw new ConcurrentModificationException();
        }
        this.f854d = i4;
        return v;
    }

    public V e(int i) {
        return (V) this.f853c[(i << 1) + 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f854d != jVar.f854d) {
                return false;
            }
            for (int i = 0; i < this.f854d; i++) {
                try {
                    K kC = c(i);
                    V vE = e(i);
                    Object obj2 = jVar.get(kC);
                    if (vE == null) {
                        if (obj2 != null || !jVar.containsKey(kC)) {
                            return false;
                        }
                    } else if (!vE.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f854d != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f854d; i2++) {
                try {
                    K kC2 = c(i2);
                    V vE2 = e(i2);
                    Object obj3 = map.get(kC2);
                    if (vE2 == null) {
                        if (obj3 != null || !map.containsKey(kC2)) {
                            return false;
                        }
                    } else if (!vE2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int iA = a(obj);
        return iA >= 0 ? (V) this.f853c[(iA << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.f852b;
        Object[] objArr = this.f853c;
        int i = this.f854d;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.f854d <= 0;
    }

    public V put(K k, V v) {
        int i;
        int iA;
        int i2 = this.f854d;
        if (k == null) {
            iA = a();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iA = a(k, iHashCode);
        }
        if (iA >= 0) {
            int i3 = (iA << 1) + 1;
            Object[] objArr = this.f853c;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = iA ^ (-1);
        if (i2 >= this.f852b.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f852b;
            Object[] objArr2 = this.f853c;
            a(i5);
            if (i2 != this.f854d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f852b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f853c, 0, objArr2.length);
            }
            a(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f852b;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f853c;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f854d - i4) << 1);
        }
        int i7 = this.f854d;
        if (i2 == i7) {
            int[] iArr4 = this.f852b;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f853c;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f854d = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k, V v) {
        V orDefault = getOrDefault(k, null);
        return orDefault == null ? put(k, v) : orDefault;
    }

    public V remove(Object obj) {
        int iA = a(obj);
        if (iA >= 0) {
            return d(iA);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int iA = a(obj);
        if (iA < 0) {
            return false;
        }
        V vE = e(iA);
        if (obj2 != vE && (obj2 == null || !obj2.equals(vE))) {
            return false;
        }
        d(iA);
        return true;
    }

    public V replace(K k, V v) {
        int iA = a(k);
        if (iA >= 0) {
            return a(iA, v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int iA = a(k);
        if (iA < 0) {
            return false;
        }
        V vE = e(iA);
        if (vE != v && (v == null || !v.equals(vE))) {
            return false;
        }
        a(iA, v2);
        return true;
    }

    public int size() {
        return this.f854d;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f854d * 28);
        sb.append('{');
        for (int i = 0; i < this.f854d; i++) {
            if (i > 0) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
            K kC = c(i);
            if (kC != this) {
                sb.append(kC);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vE = e(i);
            if (vE != this) {
                sb.append(vE);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
