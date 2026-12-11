package c.h.h;

import c.k.d.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0022a f1010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1011c;

    /* JADX INFO: renamed from: c.h.h.a$a, reason: collision with other inner class name */
    public interface InterfaceC0022a {
    }

    public void a() {
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.f1011c = true;
            InterfaceC0022a interfaceC0022a = this.f1010b;
            if (interfaceC0022a != null) {
                try {
                    ((f) interfaceC0022a).a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1011c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.f1011c = false;
                notifyAll();
            }
        }
    }

    public void a(InterfaceC0022a interfaceC0022a) {
        synchronized (this) {
            while (this.f1011c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f1010b == interfaceC0022a) {
                return;
            }
            this.f1010b = interfaceC0022a;
            if (this.a && interfaceC0022a != null) {
                ((f) interfaceC0022a).a();
            }
        }
    }

    public boolean b() {
        boolean z;
        synchronized (this) {
            z = this.a;
        }
        return z;
    }
}
