package d.b.b.t.x;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class p implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f2323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d.b.b.q f2324d;

    public p(Class cls, Class cls2, d.b.b.q qVar) {
        this.f2322b = cls;
        this.f2323c = cls2;
        this.f2324d = qVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Class<? super T> cls = aVar.a;
        if (cls == this.f2322b || cls == this.f2323c) {
            return this.f2324d;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Factory[type=");
        sbA.append(this.f2323c.getName());
        sbA.append("+");
        sbA.append(this.f2322b.getName());
        sbA.append(",adapter=");
        sbA.append(this.f2324d);
        sbA.append("]");
        return sbA.toString();
    }
}
