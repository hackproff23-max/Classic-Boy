package c.f.a;

/* JADX WARN: Unexpected interfaces in signature: [c.f.a.f<T>] */
/* JADX INFO: loaded from: classes.dex */
public class f<T> {
    public final Object[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f873b;

    public f(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.a = new Object[i];
    }

    public T a() {
        int i = this.f873b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f873b = i - 1;
        return t;
    }

    public boolean a(T t) {
        int i = this.f873b;
        Object[] objArr = this.a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f873b = i + 1;
        return true;
    }
}
