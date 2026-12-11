package d.b.b.t.x;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class o implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b.b.q f2321c;

    public o(Class cls, d.b.b.q qVar) {
        this.f2320b = cls;
        this.f2321c = qVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        if (aVar.a == this.f2320b) {
            return this.f2321c;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Factory[type=");
        sbA.append(this.f2320b.getName());
        sbA.append(",adapter=");
        sbA.append(this.f2321c);
        sbA.append("]");
        return sbA.toString();
    }
}
