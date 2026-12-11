package c.k.d;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0.a f1154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f1155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.h.h.a f1156d;

    public b0(h0.a aVar, Fragment fragment, c.h.h.a aVar2) {
        this.f1154b = aVar;
        this.f1155c = fragment;
        this.f1156d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((r.b) this.f1154b).a(this.f1155c, this.f1156d);
    }
}
