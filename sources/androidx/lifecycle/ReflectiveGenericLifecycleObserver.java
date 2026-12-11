package androidx.lifecycle;

import c.n.a;
import c.n.f;
import c.n.h;
import c.n.j;

/* JADX INFO: loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements h {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.C0038a f300b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.f300b = a.f1317c.a(obj.getClass());
    }

    @Override // c.n.h
    public void a(j jVar, f.a aVar) {
        a.C0038a c0038a = this.f300b;
        Object obj = this.a;
        a.C0038a.a(c0038a.a.get(aVar), jVar, aVar, obj);
        a.C0038a.a(c0038a.a.get(f.a.ON_ANY), jVar, aVar, obj);
    }
}
