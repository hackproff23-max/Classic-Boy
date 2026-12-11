package c.k.d;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0.a f1161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f1162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.h.h.a f1163d;

    public d0(h0.a aVar, Fragment fragment, c.h.h.a aVar2) {
        this.f1161b = aVar;
        this.f1162c = fragment;
        this.f1163d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((r.b) this.f1161b).a(this.f1162c, this.f1163d);
    }
}
