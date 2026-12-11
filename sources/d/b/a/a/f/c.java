package d.b.a.a.f;

import d.b.a.a.b.l.o;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public final class c<TResult> {
    public final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<TResult> f1976b = new b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TResult f1978d;

    public final boolean a(Exception exc) {
        o.a(exc, "Exception must not be null");
        synchronized (this.a) {
            if (this.f1977c) {
                return false;
            }
            this.f1977c = true;
            this.f1976b.a(this);
            return true;
        }
    }

    public final boolean a(TResult tresult) {
        synchronized (this.a) {
            if (this.f1977c) {
                return false;
            }
            this.f1977c = true;
            this.f1978d = tresult;
            this.f1976b.a(this);
            return true;
        }
    }
}
