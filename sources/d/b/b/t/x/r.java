package d.b.b.t.x;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class r implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b.b.q f2329c;

    public r(Class cls, d.b.b.q qVar) {
        this.f2328b = cls;
        this.f2329c = qVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        if (this.f2328b.isAssignableFrom(aVar.a)) {
            return this.f2329c;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Factory[typeHierarchy=");
        sbA.append(this.f2328b.getName());
        sbA.append(",adapter=");
        sbA.append(this.f2329c);
        sbA.append("]");
        return sbA.toString();
    }
}
