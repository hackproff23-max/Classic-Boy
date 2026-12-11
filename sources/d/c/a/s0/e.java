package d.c.a.s0;

import com.portableandroid.classicboy.settings.N64Data;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2614e = false;
    public final boolean f;

    public e(m mVar) {
        this.a = mVar.a("ParallelMode", "True").equals("True");
        this.f2611b = N64Data.a(mVar, "WorkerThreads", 1);
        this.f2612c = N64Data.a(mVar, "viMode", 0);
        this.f2613d = N64Data.a(mVar, "viInterpolation", 0);
        this.f = mVar.a("viHideOverscan", "False").equals("True");
    }
}
