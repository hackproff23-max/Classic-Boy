package d.b.a.a.b.k.g;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class d implements Handler.Callback {
    public static final Status m = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status n = new Status(4, "The user must be signed in to make this API call.");
    public static final Object o = new Object();
    public static d p;
    public long a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1892b = 120000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1893c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f1894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.b.a.a.b.d f1895e;
    public final d.b.a.a.b.l.i f;
    public final AtomicInteger g;
    public final Map<d.b.a.a.b.k.g.a<?>, a<?>> h;
    public i i;
    public final Set<d.b.a.a.b.k.g.a<?>> j;
    public final Set<d.b.a.a.b.k.g.a<?>> k;
    public final Handler l;

    public class a<O extends d.b.a.a.b.k.a.c> implements d.b.a.a.b.k.d, d.b.a.a.b.k.e, c0 {
        public final Queue<t> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.b.a.a.b.k.a.e f1896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d.b.a.a.b.k.g.a<O> f1897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d0 f1898d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Set<a0> f1899e;
        public final Map<g<?>, s> f;
        public final int g;
        public final v h;
        public boolean i;
        public final List<c> j;
        public d.b.a.a.b.a k;
        public final /* synthetic */ d l;

        /* JADX WARN: Multi-variable type inference failed */
        public final d.b.a.a.b.c a(d.b.a.a.b.c[] cVarArr) {
            if (cVarArr == null || cVarArr.length == 0) {
                return null;
            }
            d.b.a.a.b.c[] cVarArrB = this.f1896b.b();
            if (cVarArrB == null) {
                cVarArrB = new d.b.a.a.b.c[0];
            }
            c.e.a aVar = new c.e.a(cVarArrB.length);
            for (d.b.a.a.b.c cVar : cVarArrB) {
                aVar.put(cVar.f1877b, Long.valueOf(cVar.e()));
            }
            for (d.b.a.a.b.c cVar2 : cVarArr) {
                if (!aVar.containsKey(cVar2.f1877b) || ((Long) aVar.get(cVar2.f1877b)).longValue() < cVar2.e()) {
                    return cVar2;
                }
            }
            return null;
        }

        public final void a() {
            d.b.a.a.b.l.o.a(this.l.l);
            if (this.f1896b.c() || this.f1896b.a()) {
                return;
            }
            d dVar = this.l;
            d.b.a.a.b.l.i iVar = dVar.f;
            Context context = dVar.f1894d;
            d.b.a.a.b.k.a.e eVar = this.f1896b;
            if (iVar == null) {
                throw null;
            }
            d.b.a.a.b.l.o.a(context);
            d.b.a.a.b.l.o.a(eVar);
            int iA = 0;
            if (eVar.i()) {
                int iJ = eVar.j();
                int i = iVar.a.get(iJ, -1);
                if (i != -1) {
                    iA = i;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= iVar.a.size()) {
                            iA = i;
                            break;
                        }
                        int iKeyAt = iVar.a.keyAt(i2);
                        if (iKeyAt > iJ && iVar.a.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iA == -1) {
                        iA = iVar.f1943b.a(context, iJ);
                    }
                    iVar.a.put(iJ, iA);
                }
            }
            if (iA != 0) {
                a(new d.b.a.a.b.a(iA, null));
                return;
            }
            b bVar = this.l.new b(this.f1896b, this.f1897c);
            if (this.f1896b.h()) {
                v vVar = this.h;
                d.b.a.a.e.e eVar2 = vVar.f;
                if (eVar2 != null) {
                    eVar2.f();
                }
                vVar.f1917e.f = Integer.valueOf(System.identityHashCode(vVar));
                d.b.a.a.b.k.a.AbstractC0066a<? extends d.b.a.a.e.e, d.b.a.a.e.a> abstractC0066a = vVar.f1915c;
                Context context2 = vVar.a;
                Looper looper = vVar.f1914b.getLooper();
                d.b.a.a.b.l.c cVar = vVar.f1917e;
                vVar.f = (d.b.a.a.e.e) abstractC0066a.a(context2, looper, cVar, cVar.f1934e, vVar, vVar);
                vVar.g = bVar;
                Set<Scope> set = vVar.f1916d;
                if (set == null || set.isEmpty()) {
                    vVar.f1914b.post(new u(vVar));
                } else {
                    vVar.f.g();
                }
            }
            this.f1896b.a(bVar);
        }

        @Override // d.b.a.a.b.k.g.c
        public final void a(int i) {
            if (Looper.myLooper() == this.l.l.getLooper()) {
                d();
            } else {
                this.l.l.post(new n(this));
            }
        }

        @Override // d.b.a.a.b.k.g.c
        public final void a(Bundle bundle) {
            if (Looper.myLooper() == this.l.l.getLooper()) {
                c();
            } else {
                this.l.l.post(new m(this));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Status status) {
            d.b.a.a.b.l.o.a(this.l.l);
            Iterator<t> it = this.a.iterator();
            while (it.hasNext()) {
                d.b.a.a.f.a<T> aVar = ((y) it.next()).a;
                aVar.a.a((Exception) new d.b.a.a.b.k.b(status));
            }
            this.a.clear();
        }

        @Override // d.b.a.a.b.k.g.h
        public final void a(d.b.a.a.b.a aVar) {
            d.b.a.a.e.e eVar;
            d.b.a.a.b.l.o.a(this.l.l);
            v vVar = this.h;
            if (vVar != null && (eVar = vVar.f) != null) {
                eVar.f();
            }
            g();
            this.l.f.a.clear();
            c(aVar);
            if (aVar.f1872c == 4) {
                a(d.n);
                return;
            }
            if (this.a.isEmpty()) {
                this.k = aVar;
                return;
            }
            b(aVar);
            if (this.l.a(aVar, this.g)) {
                return;
            }
            if (aVar.f1872c == 18) {
                this.i = true;
            }
            if (!this.i) {
                throw null;
            }
            Handler handler = this.l.l;
            handler.sendMessageDelayed(Message.obtain(handler, 9, this.f1897c), this.l.a);
        }

        public final void a(t tVar) {
            d.b.a.a.b.l.o.a(this.l.l);
            if (this.f1896b.c()) {
                if (b(tVar)) {
                    i();
                    return;
                } else {
                    this.a.add(tVar);
                    return;
                }
            }
            this.a.add(tVar);
            d.b.a.a.b.a aVar = this.k;
            if (aVar != null) {
                if ((aVar.f1872c == 0 || aVar.f1873d == null) ? false : true) {
                    a(this.k);
                    return;
                }
            }
            a();
        }

        public final boolean a(boolean z) {
            d.b.a.a.b.l.o.a(this.l.l);
            if (!this.f1896b.c() || this.f.size() != 0) {
                return false;
            }
            d0 d0Var = this.f1898d;
            if (!((d0Var.a.isEmpty() && d0Var.f1905b.isEmpty()) ? false : true)) {
                this.f1896b.f();
                return true;
            }
            if (z) {
                i();
            }
            return false;
        }

        public final boolean b() {
            return this.f1896b.h();
        }

        public final boolean b(d.b.a.a.b.a aVar) {
            synchronized (d.o) {
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean b(t tVar) {
            if (!(tVar instanceof k)) {
                c(tVar);
                return true;
            }
            k kVar = (k) tVar;
            z zVar = (z) kVar;
            if (zVar == null || this.f.get(zVar.f1918b) != null) {
                throw null;
            }
            d.b.a.a.b.c cVarA = a((d.b.a.a.b.c[]) null);
            if (cVarA == null) {
                c(tVar);
                return true;
            }
            if (this.f.get(zVar.f1918b) != null) {
                throw null;
            }
            ((y) kVar).a.a.a((Exception) new d.b.a.a.b.k.f(cVarA));
            return false;
        }

        public final void c() {
            g();
            c(d.b.a.a.b.a.f);
            h();
            Iterator<s> it = this.f.values().iterator();
            if (it.hasNext()) {
                it.next();
                throw null;
            }
            e();
            i();
        }

        public final void c(d.b.a.a.b.a aVar) {
            Iterator<a0> it = this.f1899e.iterator();
            if (!it.hasNext()) {
                this.f1899e.clear();
                return;
            }
            it.next();
            if (b.a.a.a.a.b(aVar, d.b.a.a.b.a.f)) {
                this.f1896b.d();
            }
            throw null;
        }

        public final void c(t tVar) {
            b();
            if (((z) tVar) == null) {
                throw null;
            }
            try {
                tVar.a((a<?>) this);
            } catch (DeadObjectException unused) {
                a(1);
                this.f1896b.f();
            }
        }

        public final void d() {
            g();
            this.i = true;
            d0 d0Var = this.f1898d;
            if (d0Var == null) {
                throw null;
            }
            d0Var.a(true, x.a);
            Handler handler = this.l.l;
            handler.sendMessageDelayed(Message.obtain(handler, 9, this.f1897c), this.l.a);
            Handler handler2 = this.l.l;
            handler2.sendMessageDelayed(Message.obtain(handler2, 11, this.f1897c), this.l.f1892b);
            this.l.f.a.clear();
        }

        public final void e() {
            ArrayList arrayList = new ArrayList(this.a);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t tVar = (t) obj;
                if (!this.f1896b.c()) {
                    return;
                }
                if (b(tVar)) {
                    this.a.remove(tVar);
                }
            }
        }

        public final void f() {
            d.b.a.a.b.l.o.a(this.l.l);
            a(d.m);
            d0 d0Var = this.f1898d;
            if (d0Var == null) {
                throw null;
            }
            d0Var.a(false, d.m);
            for (g gVar : (g[]) this.f.keySet().toArray(new g[this.f.size()])) {
                a(new z(gVar, new d.b.a.a.f.a()));
            }
            c(new d.b.a.a.b.a(4));
            if (this.f1896b.c()) {
                this.f1896b.a(new p(this));
            }
        }

        public final void g() {
            d.b.a.a.b.l.o.a(this.l.l);
            this.k = null;
        }

        public final void h() {
            if (this.i) {
                this.l.l.removeMessages(11, this.f1897c);
                this.l.l.removeMessages(9, this.f1897c);
                this.i = false;
            }
        }

        public final void i() {
            this.l.l.removeMessages(12, this.f1897c);
            Handler handler = this.l.l;
            handler.sendMessageDelayed(handler.obtainMessage(12, this.f1897c), this.l.f1893c);
        }
    }

    public class b implements w, d.b.a.a.b.l.b.c {
        public final d.b.a.a.b.k.a.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.b.a.a.b.k.g.a<?> f1900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d.b.a.a.b.l.j f1901c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Set<Scope> f1902d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1903e = false;

        public b(d.b.a.a.b.k.a.e eVar, d.b.a.a.b.k.g.a<?> aVar) {
            this.a = eVar;
            this.f1900b = aVar;
        }

        @Override // d.b.a.a.b.l.b.c
        public final void a(d.b.a.a.b.a aVar) {
            d.this.l.post(new q(this, aVar));
        }

        public final void b(d.b.a.a.b.a aVar) {
            a<?> aVar2 = d.this.h.get(this.f1900b);
            d.b.a.a.b.l.o.a(aVar2.l.l);
            aVar2.f1896b.f();
            aVar2.a(aVar);
        }
    }

    public static class c {
        public final d.b.a.a.b.k.g.a<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.b.a.a.b.c f1904b;

        public final boolean equals(Object obj) {
            if (obj != null && (obj instanceof c)) {
                c cVar = (c) obj;
                if (b.a.a.a.a.b(this.a, cVar.a) && b.a.a.a.a.b(this.f1904b, cVar.f1904b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.f1904b});
        }

        public final String toString() {
            d.b.a.a.b.l.n nVarC = b.a.a.a.a.c(this);
            nVarC.a(TransferTable.COLUMN_KEY, this.a);
            nVarC.a("feature", this.f1904b);
            return nVarC.toString();
        }
    }

    public d(Context context, Looper looper, d.b.a.a.b.d dVar) {
        new AtomicInteger(1);
        this.g = new AtomicInteger(0);
        this.h = new ConcurrentHashMap(5, 0.75f, 1);
        this.i = null;
        this.j = new c.e.c();
        this.k = new c.e.c();
        this.f1894d = context;
        this.l = new d.b.a.a.d.a.b(looper, this);
        this.f1895e = dVar;
        this.f = new d.b.a.a.b.l.i(dVar);
        Handler handler = this.l;
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static d a(Context context) {
        d dVar;
        synchronized (o) {
            if (p == null) {
                HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                handlerThread.start();
                p = new d(context.getApplicationContext(), handlerThread.getLooper(), d.b.a.a.b.d.f1881c);
            }
            dVar = p;
        }
        return dVar;
    }

    public final void a(d.b.a.a.b.k.c<?> cVar) {
        if (cVar == null) {
            throw null;
        }
        a<?> aVar = this.h.get(null);
        if (aVar != null) {
            if (aVar.b()) {
                this.k.add(null);
            }
            aVar.a();
            return;
        }
        new LinkedList();
        new HashSet();
        new HashMap();
        new ArrayList();
        this.l.getLooper();
        if (cVar == null) {
            throw null;
        }
        d.b.a.a.e.a aVar2 = d.b.a.a.e.a.j;
        new c.e.c().addAll(Collections.emptySet());
        throw null;
    }

    public final boolean a(d.b.a.a.b.a aVar, int i) {
        d.b.a.a.b.d dVar = this.f1895e;
        Context context = this.f1894d;
        PendingIntent activity = null;
        if (dVar == null) {
            throw null;
        }
        if ((aVar.f1872c == 0 || aVar.f1873d == null) ? false : true) {
            activity = aVar.f1873d;
        } else {
            Intent intentA = dVar.a(context, aVar.f1872c, (String) null);
            if (intentA != null) {
                activity = PendingIntent.getActivity(context, 0, intentA, 134217728);
            }
        }
        if (activity == null) {
            return false;
        }
        dVar.a(context, aVar.f1872c, GoogleApiActivity.a(context, activity, i));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x022e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0238  */
    /* JADX WARN: Code duplicated, block: B:90:0x0272  */
    /* JADX WARN: Code duplicated, block: B:91:0x0273  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 d.b.a.a.b.k.g.d$a<?>, still in use, count: 2, list:
          (r3v6 d.b.a.a.b.k.g.d$a<?>) from 0x0226: IGET (r3v6 d.b.a.a.b.k.g.d$a<?>) A[WRAPPED] d.b.a.a.b.k.g.d.a.g int
          (r3v6 d.b.a.a.b.k.g.d$a<?>) from 0x022c: PHI (r3 I:??) = (r3v3 d.b.a.a.b.k.g.d$a<?>), (r3v6 d.b.a.a.b.k.g.d$a<?>) binds: [B:85:0x022b, B:131:0x022c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r9) {
        /*
            Method dump skipped, instruction units count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.b.a.a.b.k.g.d.handleMessage(android.os.Message):boolean");
    }
}
