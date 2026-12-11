package androidx.lifecycle;

import c.c.a.b.b;
import c.n.f;
import c.n.h;
import c.n.j;
import c.n.k;
import c.n.p;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    public static final Object i = new Object();
    public boolean g;
    public boolean h;
    public final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b<p<? super T>, LiveData<T>.a> f292b = new b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f293c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f295e = i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f294d = i;
    public int f = -1;

    public class LifecycleBoundObserver extends LiveData<T>.a implements h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final j f296e;
        public final /* synthetic */ LiveData f;

        @Override // c.n.h
        public void a(j jVar, f.a aVar) {
            if (((k) this.f296e.a()).f1325b == f.b.DESTROYED) {
                this.f.a(this.a);
            } else {
                a(((k) this.f296e.a()).f1325b.a(f.b.STARTED));
            }
        }
    }

    public abstract class a {
        public final p<? super T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LiveData f299d;

        public void a(boolean z) {
            if (z == this.f297b) {
                return;
            }
            this.f297b = z;
            boolean z2 = this.f299d.f293c == 0;
            this.f299d.f293c += this.f297b ? 1 : -1;
            if (z2 && this.f297b) {
                this.f299d.a();
            }
            LiveData liveData = this.f299d;
            if (liveData.f293c == 0 && !this.f297b) {
                liveData.b();
            }
            if (this.f297b) {
                this.f299d.b(this);
            }
        }
    }

    public static void a(String str) {
        if (!c.c.a.a.a.b().a.a()) {
            throw new IllegalStateException(d.a.a.a.a.a("Cannot invoke ", str, " on a background thread"));
        }
    }

    public void a() {
    }

    public final void a(LiveData<T>.a aVar) {
        if (aVar.f297b) {
            if (!((k) ((LifecycleBoundObserver) aVar).f296e.a()).f1325b.a(f.b.STARTED)) {
                aVar.a(false);
                return;
            }
            int i2 = aVar.f298c;
            int i3 = this.f;
            if (i2 >= i3) {
                return;
            }
            aVar.f298c = i3;
            aVar.a.a((Object) this.f294d);
        }
    }

    public void a(p<? super T> pVar) {
        a("removeObserver");
        LiveData<T>.a aVarRemove = this.f292b.remove(pVar);
        if (aVarRemove == null) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = (LifecycleBoundObserver) aVarRemove;
        ((k) lifecycleBoundObserver.f296e.a()).a.remove(lifecycleBoundObserver);
        aVarRemove.a(false);
    }

    public void b() {
    }

    public void b(LiveData<T>.a aVar) {
        if (this.g) {
            this.h = true;
            return;
        }
        this.g = true;
        do {
            this.h = false;
            if (aVar != null) {
                a(aVar);
                aVar = null;
            } else {
                b<p<? super T>, LiveData<T>.a>.d dVarA = this.f292b.a();
                while (dVarA.hasNext()) {
                    a((a) ((Map.Entry) dVarA.next()).getValue());
                    if (this.h) {
                        break;
                    }
                }
            }
        } while (this.h);
        this.g = false;
    }
}
