package d.c.a.i0;

/* JADX INFO: loaded from: classes.dex */
public class c extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f2360b;

    public c(int i, String str) {
        f fVar = new f(i, str);
        super(fVar.f2376b, null);
        this.f2360b = fVar;
    }

    public c(int i, String str, Exception exc) {
        f fVar = new f(i, str);
        super(fVar.f2376b, exc);
        this.f2360b = fVar;
    }
}
