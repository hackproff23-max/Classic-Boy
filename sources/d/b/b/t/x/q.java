package d.b.b.t.x;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class q implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f2326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d.b.b.q f2327d;

    public q(Class cls, Class cls2, d.b.b.q qVar) {
        this.f2325b = cls;
        this.f2326c = cls2;
        this.f2327d = qVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Class<? super T> cls = aVar.a;
        if (cls == this.f2325b || cls == this.f2326c) {
            return this.f2327d;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Factory[type=");
        sbA.append(this.f2325b.getName());
        sbA.append("+");
        sbA.append(this.f2326c.getName());
        sbA.append(",adapter=");
        sbA.append(this.f2327d);
        sbA.append("]");
        return sbA.toString();
    }
}
