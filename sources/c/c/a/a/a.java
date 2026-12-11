package c.c.a.a;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f789c;
    public c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f790b;

    public a() {
        b bVar = new b();
        this.f790b = bVar;
        this.a = bVar;
    }

    public static a b() {
        if (f789c != null) {
            return f789c;
        }
        synchronized (a.class) {
            if (f789c == null) {
                f789c = new a();
            }
        }
        return f789c;
    }

    @Override // c.c.a.a.c
    public boolean a() {
        return this.a.a();
    }
}
