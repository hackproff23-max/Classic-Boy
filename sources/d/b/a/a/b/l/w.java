package d.b.a.a.b.l;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w extends h implements Handler.Callback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f1954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f1955e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<h.a, x> f1953c = new HashMap<>();
    public final d.b.a.a.b.m.a f = d.b.a.a.b.m.a.a();
    public final long g = 5000;
    public final long h = 300000;

    public w(Context context) {
        this.f1954d = context.getApplicationContext();
        this.f1955e = new d.b.a.a.d.b.d(context.getMainLooper(), this);
    }

    @Override // d.b.a.a.b.l.h
    public final boolean a(h.a aVar, ServiceConnection serviceConnection, String str) {
        boolean z;
        o.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f1953c) {
            x xVar = this.f1953c.get(aVar);
            if (xVar == null) {
                xVar = new x(this, aVar);
                d.b.a.a.b.m.a aVar2 = xVar.g.f;
                xVar.f1959e.a();
                xVar.a.add(serviceConnection);
                xVar.a(str);
                this.f1953c.put(aVar, xVar);
            } else {
                this.f1955e.removeMessages(0, aVar);
                if (xVar.a.contains(serviceConnection)) {
                    String strValueOf = String.valueOf(aVar);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                }
                d.b.a.a.b.m.a aVar3 = xVar.g.f;
                xVar.f1959e.a();
                xVar.a.add(serviceConnection);
                int i = xVar.f1956b;
                if (i == 1) {
                    serviceConnection.onServiceConnected(xVar.f, xVar.f1958d);
                } else if (i == 2) {
                    xVar.a(str);
                }
            }
            z = xVar.f1957c;
        }
        return z;
    }

    @Override // d.b.a.a.b.l.h
    public final void b(h.a aVar, ServiceConnection serviceConnection, String str) {
        o.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f1953c) {
            x xVar = this.f1953c.get(aVar);
            if (xVar == null) {
                String strValueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString());
            }
            if (!xVar.a.contains(serviceConnection)) {
                String strValueOf2 = String.valueOf(aVar);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(strValueOf2);
                throw new IllegalStateException(sb2.toString());
            }
            d.b.a.a.b.m.a aVar2 = xVar.g.f;
            xVar.a.remove(serviceConnection);
            if (xVar.a.isEmpty()) {
                this.f1955e.sendMessageDelayed(this.f1955e.obtainMessage(0, aVar), this.g);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f1953c) {
                h.a aVar = (h.a) message.obj;
                x xVar = this.f1953c.get(aVar);
                if (xVar != null && xVar.a.isEmpty()) {
                    if (xVar.f1957c) {
                        xVar.g.f1955e.removeMessages(1, xVar.f1959e);
                        w wVar = xVar.g;
                        d.b.a.a.b.m.a aVar2 = wVar.f;
                        Context context = wVar.f1954d;
                        if (aVar2 == null) {
                            throw null;
                        }
                        context.unbindService(xVar);
                        xVar.f1957c = false;
                        xVar.f1956b = 2;
                    }
                    this.f1953c.remove(aVar);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f1953c) {
            h.a aVar3 = (h.a) message.obj;
            x xVar2 = this.f1953c.get(aVar3);
            if (xVar2 != null && xVar2.f1956b == 3) {
                String strValueOf = String.valueOf(aVar3);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentName = xVar2.f;
                if (componentName == null) {
                    componentName = aVar3.f1941c;
                }
                if (componentName == null) {
                    componentName = new ComponentName(aVar3.f1940b, "unknown");
                }
                xVar2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
