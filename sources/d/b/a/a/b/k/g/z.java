package d.b.a.a.b.k.g;

/* JADX INFO: loaded from: classes.dex */
public final class z extends y<Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g<?> f1918b;

    public z(g<?> gVar, d.b.a.a.f.a<Boolean> aVar) {
        super(4, aVar);
        this.f1918b = gVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // d.b.a.a.b.k.g.y
    public final void b(d.a<?> aVar) {
        if (aVar.f.remove(this.f1918b) != null) {
            throw null;
        }
        this.a.a.a((TResult) false);
    }
}
