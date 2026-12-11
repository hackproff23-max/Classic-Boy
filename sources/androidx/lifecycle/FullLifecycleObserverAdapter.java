package androidx.lifecycle;

import c.n.c;
import c.n.f;
import c.n.h;
import c.n.j;

/* JADX INFO: loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements h {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f291b;

    public FullLifecycleObserverAdapter(c cVar, h hVar) {
        this.a = cVar;
        this.f291b = hVar;
    }

    @Override // c.n.h
    public void a(j jVar, f.a aVar) {
        switch (aVar) {
            case ON_CREATE:
                this.a.c(jVar);
                break;
            case ON_START:
                this.a.f(jVar);
                break;
            case ON_RESUME:
                this.a.a(jVar);
                break;
            case ON_PAUSE:
                this.a.d(jVar);
                break;
            case ON_STOP:
                this.a.e(jVar);
                break;
            case ON_DESTROY:
                this.a.b(jVar);
                break;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        h hVar = this.f291b;
        if (hVar != null) {
            hVar.a(jVar, aVar);
        }
    }
}
