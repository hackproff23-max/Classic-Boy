package d.b.a.a.b.k;

/* JADX INFO: loaded from: classes.dex */
public final class f extends UnsupportedOperationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.a.a.b.c f1885b;

    public f(d.b.a.a.b.c cVar) {
        this.f1885b = cVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String strValueOf = String.valueOf(this.f1885b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
        sb.append("Missing ");
        sb.append(strValueOf);
        return sb.toString();
    }
}
