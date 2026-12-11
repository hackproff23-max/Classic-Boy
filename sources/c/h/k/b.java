package c.h.k;

/* JADX INFO: loaded from: classes.dex */
public class b<F, S> {
    public final F a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f1062b;

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return b.a.a.a.a.c(bVar.a, (Object) null) && b.a.a.a.a.c(bVar.f1062b, (Object) null);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "Pair{null null}";
    }
}
