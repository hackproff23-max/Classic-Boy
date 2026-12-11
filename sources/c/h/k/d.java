package c.h.k;

/* JADX INFO: loaded from: classes.dex */
public class d<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1064c;

    public d(int i) {
        super(i);
        this.f1064c = new Object();
    }

    @Override // c.h.k.c
    public T a() {
        T t;
        synchronized (this.f1064c) {
            t = (T) super.a();
        }
        return t;
    }

    @Override // c.h.k.c
    public boolean a(T t) {
        boolean zA;
        synchronized (this.f1064c) {
            zA = super.a(t);
        }
        return zA;
    }
}
