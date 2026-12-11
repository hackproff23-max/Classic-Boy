package d.b.a.a.b.k.g;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.b.a.a.b.a f1909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b f1910c;

    public q(d.b bVar, d.b.a.a.b.a aVar) {
        this.f1910c = bVar;
        this.f1909b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.b.a.a.b.a aVar;
        d.b.a.a.b.l.j jVar;
        d.b bVar = this.f1910c;
        d.a<?> aVar2 = d.this.h.get(bVar.f1900b);
        if (aVar2 == null) {
            return;
        }
        if (this.f1909b.e()) {
            d.b bVar2 = this.f1910c;
            bVar2.f1903e = true;
            if (bVar2.a.h()) {
                d.b bVar3 = this.f1910c;
                if (!bVar3.f1903e || (jVar = bVar3.f1901c) == null) {
                    return;
                }
                bVar3.a.a(jVar, bVar3.f1902d);
                return;
            }
            try {
                this.f1910c.a.a(null, this.f1910c.a.e());
                return;
            } catch (SecurityException e2) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
                aVar = new d.b.a.a.b.a(10);
            }
        } else {
            aVar = this.f1909b;
        }
        aVar2.a(aVar);
    }
}
