package d.c.a.p0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f2562b;

    public e(Runnable runnable) {
        this.f2562b = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        new Thread(this.f2562b, "s3ClientShutdown").start();
    }
}
