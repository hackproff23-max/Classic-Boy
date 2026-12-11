package c.h.k;

/* JADX WARN: Unexpected interfaces in signature: [c.h.k.c<T>] */
/* JADX INFO: loaded from: classes.dex */
public class c<T> {
    public final Object[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1063b;

    public c(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.a = new Object[i];
    }

    public T a() {
        int i = this.f1063b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f1063b = i - 1;
        return t;
    }

    public boolean a(T t) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f1063b) {
                z = false;
                break;
            }
            if (this.a[i] == t) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i2 = this.f1063b;
        Object[] objArr = this.a;
        if (i2 >= objArr.length) {
            return false;
        }
        objArr[i2] = t;
        this.f1063b = i2 + 1;
        return true;
    }
}
