package d.b.a.a.b.k.g;

import d.b.a.a.b.k.a.c;

/* JADX INFO: loaded from: classes.dex */
public final class a<O extends d.b.a.a.b.k.a.c> {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.a.a.b.k.a<O> f1886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f1887c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return !aVar.a && b.a.a.a.a.b((Object) null, aVar.f1886b) && b.a.a.a.a.b((Object) null, aVar.f1887c);
    }

    public final int hashCode() {
        return 0;
    }
}
