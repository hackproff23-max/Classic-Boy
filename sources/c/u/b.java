package c.u;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import c.n.e;
import c.n.f;
import c.n.j;
import c.n.k;
import c.u.a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1464b = new a();

    public b(c cVar) {
        this.a = cVar;
    }

    public void a(Bundle bundle) {
        f fVarA = this.a.a();
        if (((k) fVarA).f1325b != f.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        fVarA.a(new Recreator(this.a));
        final a aVar = this.f1464b;
        if (aVar.f1461c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f1460b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        fVarA.a(new e() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // c.n.h
            public void a(j jVar, f.a aVar2) {
                a aVar3;
                boolean z;
                if (aVar2 == f.a.ON_START) {
                    aVar3 = aVar;
                    z = true;
                } else {
                    if (aVar2 != f.a.ON_STOP) {
                        return;
                    }
                    aVar3 = aVar;
                    z = false;
                }
                aVar3.f1463e = z;
            }
        });
        aVar.f1461c = true;
    }

    public void b(Bundle bundle) {
        a aVar = this.f1464b;
        if (aVar == null) {
            throw null;
        }
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f1460b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        c.c.a.b.b<String, a.b>.d dVarA = aVar.a.a();
        while (dVarA.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarA.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
