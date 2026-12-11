package c.u;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Recreator.a f1462d;
    public c.c.a.b.b<String, b> a = new c.c.a.b.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1463e = true;

    /* JADX INFO: renamed from: c.u.a$a, reason: collision with other inner class name */
    public interface InterfaceC0047a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public void a(Class<? extends InterfaceC0047a> cls) {
        if (!this.f1463e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1462d == null) {
            this.f1462d = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar = this.f1462d;
            aVar.a.add(cls.getName());
        } catch (NoSuchMethodException e2) {
            StringBuilder sbA = d.a.a.a.a.a("Class");
            sbA.append(cls.getSimpleName());
            sbA.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(sbA.toString(), e2);
        }
    }
}
