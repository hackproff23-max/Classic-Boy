package d.b.a.a.b.l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ServiceConnection {
    public final Set<ServiceConnection> a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1956b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f1958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h.a f1959e;
    public ComponentName f;
    public final /* synthetic */ w g;

    public x(w wVar, h.a aVar) {
        this.g = wVar;
        this.f1959e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    public final void a(String str) {
        boolean z;
        this.f1956b = 3;
        w wVar = this.g;
        d.b.a.a.b.m.a aVar = wVar.f;
        Context context = wVar.f1954d;
        Intent intentA = this.f1959e.a();
        int i = this.f1959e.f1942d;
        if (aVar == null) {
            throw null;
        }
        ComponentName component = intentA.getComponent();
        boolean zBindService = false;
        if (component == null) {
            z = false;
        } else {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((d.b.a.a.b.n.b.b(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (z) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        } else {
            zBindService = context.bindService(intentA, this, i);
        }
        this.f1957c = zBindService;
        if (zBindService) {
            Message messageObtainMessage = this.g.f1955e.obtainMessage(1, this.f1959e);
            w wVar2 = this.g;
            wVar2.f1955e.sendMessageDelayed(messageObtainMessage, wVar2.h);
            return;
        }
        this.f1956b = 2;
        try {
            d.b.a.a.b.m.a aVar2 = this.g.f;
            Context context2 = this.g.f1954d;
            if (aVar2 == null) {
                throw null;
            }
            context2.unbindService(this);
        } catch (IllegalArgumentException unused2) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f1953c) {
            this.g.f1955e.removeMessages(1, this.f1959e);
            this.f1958d = iBinder;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onServiceConnected(componentName, iBinder);
            }
            this.f1956b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f1953c) {
            this.g.f1955e.removeMessages(1, this.f1959e);
            this.f1958d = null;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected(componentName);
            }
            this.f1956b = 2;
        }
    }
}
