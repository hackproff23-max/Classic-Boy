package d.b.a.a.b.l;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import d.b.a.a.b.k.g.p;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends IInterface> {
    public static final d.b.a.a.b.c[] u = new d.b.a.a.b.c[0];
    public z a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.b.a.a.b.l.h f1920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1921d;
    public m g;
    public c h;
    public T i;
    public j k;
    public final a m;
    public final InterfaceC0069b n;
    public final int o;
    public final String p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1922e = new Object();
    public final Object f = new Object();
    public final ArrayList<h<?>> j = new ArrayList<>();
    public int l = 1;
    public d.b.a.a.b.a q = null;
    public boolean r = false;
    public volatile t s = null;
    public AtomicInteger t = new AtomicInteger(0);

    public interface a {
    }

    /* JADX INFO: renamed from: d.b.a.a.b.l.b$b, reason: collision with other inner class name */
    public interface InterfaceC0069b {
    }

    public interface c {
        void a(d.b.a.a.b.a aVar);
    }

    public class d implements c {
        public d() {
        }

        @Override // d.b.a.a.b.l.b.c
        public void a(d.b.a.a.b.a aVar) {
            if (aVar.e()) {
                b bVar = b.this;
                bVar.a((d.b.a.a.b.l.j) null, ((d.b.a.a.b.l.g) bVar).v);
            } else {
                InterfaceC0069b interfaceC0069b = b.this.n;
                if (interfaceC0069b != null) {
                    ((s) interfaceC0069b).a.a(aVar);
                }
            }
        }
    }

    public interface e {
    }

    public abstract class f extends h<Boolean> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f1924e;

        public f(int i, Bundle bundle) {
            super(true);
            this.f1923d = i;
            this.f1924e = bundle;
        }

        public abstract void a(d.b.a.a.b.a aVar);

        @Override // d.b.a.a.b.l.b.h
        public final /* synthetic */ void a(Boolean bool) {
            if (bool == null) {
                b.this.b(1, null);
                return;
            }
            int i = this.f1923d;
            if (i == 0) {
                if (d()) {
                    return;
                }
                b.this.b(1, null);
                a(new d.b.a.a.b.a(8, null));
                return;
            }
            if (i == 10) {
                b.this.b(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), b.this.m(), b.this.l()));
            }
            b.this.b(1, null);
            Bundle bundle = this.f1924e;
            a(new d.b.a.a.b.a(this.f1923d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        }

        public abstract boolean d();
    }

    public final class g extends d.b.a.a.d.b.d {
        public g(Looper looper) {
            super(looper);
        }

        public static void a(Message message) {
            h hVar = (h) message.obj;
            if (((f) hVar) == null) {
                throw null;
            }
            hVar.b();
        }

        public static boolean b(Message message) {
            int i = message.what;
            return i == 2 || i == 1 || i == 7;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0033  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (b.this.t.get() != message.arg1) {
                if (b(message)) {
                    a(message);
                    return;
                }
                return;
            }
            int i = message.what;
            if (i != 1 && i != 7) {
                if (i == 4) {
                    if (b.this == null) {
                        throw null;
                    }
                } else if (i == 5) {
                }
                if (!b.this.a()) {
                    a(message);
                    return;
                }
            } else if (!b.this.a()) {
                a(message);
                return;
            }
            int i2 = message.what;
            if (i2 == 4) {
                b.this.q = new d.b.a.a.b.a(message.arg2);
                if (b.b(b.this)) {
                    b bVar = b.this;
                    if (!bVar.r) {
                        bVar.b(3, null);
                        return;
                    }
                }
                d.b.a.a.b.a aVar = b.this.q;
                if (aVar == null) {
                    aVar = new d.b.a.a.b.a(8);
                }
                b.this.h.a(aVar);
                if (b.this == null) {
                    throw null;
                }
                System.currentTimeMillis();
                return;
            }
            if (i2 == 5) {
                d.b.a.a.b.a aVar2 = b.this.q;
                if (aVar2 == null) {
                    aVar2 = new d.b.a.a.b.a(8);
                }
                b.this.h.a(aVar2);
                if (b.this == null) {
                    throw null;
                }
                System.currentTimeMillis();
                return;
            }
            if (i2 == 3) {
                Object obj = message.obj;
                b.this.h.a(new d.b.a.a.b.a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
                if (b.this == null) {
                    throw null;
                }
                System.currentTimeMillis();
                return;
            }
            if (i2 == 6) {
                b.this.b(5, null);
                a aVar3 = b.this.m;
                if (aVar3 != null) {
                    ((r) aVar3).a.a(message.arg2);
                }
                if (b.this == null) {
                    throw null;
                }
                System.currentTimeMillis();
                b.this.a(5, 1, null);
                return;
            }
            if (i2 == 2 && !b.this.c()) {
                a(message);
                return;
            }
            if (b(message)) {
                ((h) message.obj).c();
                return;
            }
            int i3 = message.what;
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i3);
            Log.wtf("GmsClient", sb.toString(), new Exception());
        }
    }

    public abstract class h<TListener> {
        public TListener a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1925b = false;

        public h(TListener tlistener) {
            this.a = tlistener;
        }

        public final void a() {
            synchronized (this) {
                this.a = null;
            }
        }

        public abstract void a(TListener tlistener);

        public final void b() {
            a();
            synchronized (b.this.j) {
                b.this.j.remove(this);
            }
        }

        public final void c() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.a;
                if (this.f1925b) {
                    String strValueOf = String.valueOf(this);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(strValueOf);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            }
            if (tlistener != null) {
                try {
                    a(tlistener);
                } catch (RuntimeException e2) {
                    throw e2;
                }
            }
            synchronized (this) {
                this.f1925b = true;
            }
            b();
        }
    }

    public static final class i extends d.b.a.a.b.l.k.a {
        public b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1927b;

        public i(b bVar, int i) {
            this.a = bVar;
            this.f1927b = i;
        }

        public final void a(int i, IBinder iBinder, Bundle bundle) {
            o.a(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
            b bVar = this.a;
            int i2 = this.f1927b;
            Handler handler = bVar.f1921d;
            handler.sendMessage(handler.obtainMessage(1, i2, -1, new k(i, iBinder, bundle)));
            this.a = null;
        }
    }

    public final class j implements ServiceConnection {
        public final int a;

        public j(int i) {
            this.a = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b bVar = b.this;
            if (iBinder == null) {
                b.a(bVar);
                return;
            }
            synchronized (bVar.f) {
                b bVar2 = b.this;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                bVar2.g = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof m)) ? new d.b.a.a.b.l.l(iBinder) : (m) iInterfaceQueryLocalInterface;
            }
            b bVar3 = b.this;
            int i = this.a;
            Handler handler = bVar3.f1921d;
            handler.sendMessage(handler.obtainMessage(7, i, -1, new l(0)));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (b.this.f) {
                b.this.g = null;
            }
            Handler handler = b.this.f1921d;
            handler.sendMessage(handler.obtainMessage(6, this.a, 1));
        }
    }

    public final class k extends f {
        public final IBinder g;

        public k(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.g = iBinder;
        }

        @Override // d.b.a.a.b.l.b.f
        public final void a(d.b.a.a.b.a aVar) {
            InterfaceC0069b interfaceC0069b = b.this.n;
            if (interfaceC0069b != null) {
                ((s) interfaceC0069b).a.a(aVar);
            }
            if (b.this == null) {
                throw null;
            }
            int i = aVar.f1872c;
            System.currentTimeMillis();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // d.b.a.a.b.l.b.f
        public final boolean d() {
            try {
                String interfaceDescriptor = this.g.getInterfaceDescriptor();
                if (!b.this.l().equals(interfaceDescriptor)) {
                    String strL = b.this.l();
                    StringBuilder sb = new StringBuilder(String.valueOf(interfaceDescriptor).length() + String.valueOf(strL).length() + 34);
                    sb.append("service descriptor mismatch: ");
                    sb.append(strL);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface iInterfaceA = b.this.a(this.g);
                if (iInterfaceA == null || !(b.this.a(2, 4, iInterfaceA) || b.this.a(3, 4, iInterfaceA))) {
                    return false;
                }
                b bVar = b.this;
                bVar.q = null;
                a aVar = bVar.m;
                if (aVar == null) {
                    return true;
                }
                ((r) aVar).a.a((Bundle) null);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    public final class l extends f {
        public l(int i) {
            super(i, null);
        }

        @Override // d.b.a.a.b.l.b.f
        public final void a(d.b.a.a.b.a aVar) {
            b bVar = b.this;
            if (bVar == null) {
                throw null;
            }
            bVar.h.a(aVar);
            if (b.this == null) {
                throw null;
            }
            int i = aVar.f1872c;
            System.currentTimeMillis();
        }

        @Override // d.b.a.a.b.l.b.f
        public final boolean d() {
            b.this.h.a(d.b.a.a.b.a.f);
            return true;
        }
    }

    public b(Context context, Looper looper, d.b.a.a.b.l.h hVar, d.b.a.a.b.e eVar, int i2, a aVar, InterfaceC0069b interfaceC0069b, String str) {
        o.a(context, "Context must not be null");
        this.f1919b = context;
        o.a(looper, "Looper must not be null");
        o.a(hVar, "Supervisor must not be null");
        this.f1920c = hVar;
        o.a(eVar, "API availability must not be null");
        this.f1921d = new g(looper);
        this.o = i2;
        this.m = aVar;
        this.n = interfaceC0069b;
        this.p = str;
    }

    public static /* synthetic */ void a(b bVar) {
        int i2;
        if (bVar.o()) {
            i2 = 5;
            bVar.r = true;
        } else {
            i2 = 4;
        }
        Handler handler = bVar.f1921d;
        handler.sendMessage(handler.obtainMessage(i2, bVar.t.get(), 16));
    }

    public static /* synthetic */ boolean b(b bVar) {
        if (bVar.r || TextUtils.isEmpty(bVar.l()) || TextUtils.isEmpty(null)) {
            return false;
        }
        try {
            Class.forName(bVar.l());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public abstract T a(IBinder iBinder);

    public void a(int i2, T t) {
    }

    public void a(c cVar) {
        o.a(cVar, "Connection progress callbacks cannot be null.");
        this.h = cVar;
        b(2, null);
    }

    public void a(e eVar) {
        p pVar = (p) eVar;
        pVar.a.l.l.post(new d.b.a.a.b.k.g.o(pVar));
    }

    public void a(d.b.a.a.b.l.j jVar, Set<Scope> set) {
        Bundle bundleK = k();
        d.b.a.a.b.l.f fVar = new d.b.a.a.b.l.f(this.o);
        fVar.f1938e = this.f1919b.getPackageName();
        fVar.h = bundleK;
        if (set != null) {
            fVar.g = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (h()) {
            Account account = ((d.b.a.a.b.l.g) this).w;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            fVar.i = account;
            if (jVar != null) {
                fVar.f = jVar.asBinder();
            }
        }
        d.b.a.a.b.c[] cVarArr = u;
        fVar.j = cVarArr;
        fVar.k = cVarArr;
        try {
            synchronized (this.f) {
                if (this.g != null) {
                    this.g.a(new i(this, this.t.get()), fVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            Handler handler = this.f1921d;
            handler.sendMessage(handler.obtainMessage(6, this.t.get(), 1));
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.t.get();
            Handler handler2 = this.f1921d;
            handler2.sendMessage(handler2.obtainMessage(1, i2, -1, new k(8, null, null)));
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.t.get();
            Handler handler3 = this.f1921d;
            handler3.sendMessage(handler3.obtainMessage(1, i3, -1, new k(8, null, null)));
        }
    }

    public boolean a() {
        boolean z;
        synchronized (this.f1922e) {
            z = this.l == 2 || this.l == 3;
        }
        return z;
    }

    public final boolean a(int i2, int i3, T t) {
        synchronized (this.f1922e) {
            if (this.l != i2) {
                return false;
            }
            b(i3, t);
            return true;
        }
    }

    public final void b(int i2, T t) {
        o.a((i2 == 4) == (t != null));
        synchronized (this.f1922e) {
            this.l = i2;
            this.i = t;
            a(i2, t);
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    if (this.k != null && this.a != null) {
                        String str = this.a.a;
                        String str2 = this.a.f1960b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 70 + String.valueOf(str2).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str);
                        sb.append(" on ");
                        sb.append(str2);
                        Log.e("GmsClient", sb.toString());
                        d.b.a.a.b.l.h hVar = this.f1920c;
                        String str3 = this.a.a;
                        String str4 = this.a.f1960b;
                        int i3 = this.a.f1961c;
                        j jVar = this.k;
                        String strN = n();
                        if (hVar == null) {
                            throw null;
                        }
                        hVar.b(new d.b.a.a.b.l.h.a(str3, str4, i3), jVar, strN);
                        this.t.incrementAndGet();
                    }
                    this.k = new j(this.t.get());
                    z zVar = new z("com.google.android.gms", m(), false);
                    this.a = zVar;
                    if (!this.f1920c.a(new d.b.a.a.b.l.h.a(zVar.a, zVar.f1960b, zVar.f1961c), this.k, n())) {
                        String str5 = this.a.a;
                        String str6 = this.a.f1960b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + String.valueOf(str6).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on ");
                        sb2.append(str6);
                        Log.e("GmsClient", sb2.toString());
                        int i4 = this.t.get();
                        Handler handler = this.f1921d;
                        handler.sendMessage(handler.obtainMessage(7, i4, -1, new l(16)));
                    }
                } else if (i2 == 4) {
                    System.currentTimeMillis();
                }
            } else if (this.k != null) {
                d.b.a.a.b.l.h hVar2 = this.f1920c;
                String str7 = this.a.a;
                String str8 = this.a.f1960b;
                int i5 = this.a.f1961c;
                j jVar2 = this.k;
                String strN2 = n();
                if (hVar2 == null) {
                    throw null;
                }
                hVar2.b(new d.b.a.a.b.l.h.a(str7, str8, i5), jVar2, strN2);
                this.k = null;
            }
        }
    }

    public final d.b.a.a.b.c[] b() {
        t tVar = this.s;
        if (tVar == null) {
            return null;
        }
        return tVar.f1952c;
    }

    public boolean c() {
        boolean z;
        synchronized (this.f1922e) {
            z = this.l == 4;
        }
        return z;
    }

    public String d() {
        z zVar;
        if (!c() || (zVar = this.a) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return zVar.f1960b;
    }

    public void f() {
        this.t.incrementAndGet();
        synchronized (this.j) {
            int size = this.j.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.j.get(i2).a();
            }
            this.j.clear();
        }
        synchronized (this.f) {
            this.g = null;
        }
        b(1, null);
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return true;
    }

    public Bundle k() {
        return new Bundle();
    }

    public abstract String l();

    public abstract String m();

    public final String n() {
        String str = this.p;
        return str == null ? this.f1919b.getClass().getName() : str;
    }

    public final boolean o() {
        boolean z;
        synchronized (this.f1922e) {
            z = this.l == 3;
        }
        return z;
    }
}
