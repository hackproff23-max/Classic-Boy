package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import c.n.e;
import c.n.f;
import c.n.j;
import c.n.k;
import c.u.c;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class Recreator implements e {
    public final c a;

    public static final class a implements c.u.a.b {
        public final Set<String> a = new HashSet();

        public a(c.u.a aVar) {
            if (aVar.a.b("androidx.savedstate.Restarter", this) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }

        @Override // c.u.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.a = cVar;
    }

    @Override // c.n.h
    public void a(j jVar, f.a aVar) {
        if (aVar != f.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        ((k) jVar.a()).a.remove(this);
        c.u.a aVarC = this.a.c();
        if (!aVarC.f1461c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = aVarC.f1460b;
        Bundle bundle2 = null;
        if (bundle != null) {
            Bundle bundle3 = bundle.getBundle("androidx.savedstate.Restarter");
            aVarC.f1460b.remove("androidx.savedstate.Restarter");
            if (aVarC.f1460b.isEmpty()) {
                aVarC.f1460b = null;
            }
            bundle2 = bundle3;
        }
        if (bundle2 == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundle2.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(c.u.a.InterfaceC0047a.class);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((c.u.a.InterfaceC0047a) declaredConstructor.newInstance(new Object[0])).a(this.a);
                    } catch (Exception e2) {
                        throw new RuntimeException(d.a.a.a.a.b("Failed to instantiate ", str), e2);
                    }
                } catch (NoSuchMethodException e3) {
                    StringBuilder sbA = d.a.a.a.a.a("Class");
                    sbA.append(clsAsSubclass.getSimpleName());
                    sbA.append(" must have default constructor in order to be automatically recreated");
                    throw new IllegalStateException(sbA.toString(), e3);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(d.a.a.a.a.a("Class ", str, " wasn't found"), e4);
            }
        }
    }
}
