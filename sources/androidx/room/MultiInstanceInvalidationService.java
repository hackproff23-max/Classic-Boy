package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f410b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, String> f411c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RemoteCallbackList<c.t.a> f412d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.t.b.a f413e = new b();

    public class a extends RemoteCallbackList<c.t.a> {
        public a() {
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(IInterface iInterface, Object obj) {
            MultiInstanceInvalidationService.this.f411c.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    public class b extends c.t.b.a {
        public b() {
        }

        public int a(c.t.a aVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f412d) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.f410b + 1;
                multiInstanceInvalidationService.f410b = i;
                if (MultiInstanceInvalidationService.this.f412d.register(aVar, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.f411c.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService.this.f410b--;
                return 0;
            }
        }

        public void a(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f412d) {
                try {
                    String str = MultiInstanceInvalidationService.this.f411c.get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f412d.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            int iIntValue = ((Integer) MultiInstanceInvalidationService.this.f412d.getBroadcastCookie(i2)).intValue();
                            String str2 = MultiInstanceInvalidationService.this.f411c.get(Integer.valueOf(iIntValue));
                            if (i != iIntValue && str.equals(str2)) {
                                try {
                                    ((c.t.a) MultiInstanceInvalidationService.this.f412d.getBroadcastItem(i2)).a(strArr);
                                } catch (RemoteException e2) {
                                    Log.w("ROOM", "Error invoking a remote callback", e2);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f412d.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f412d.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void a(c.t.a aVar, int i) {
            synchronized (MultiInstanceInvalidationService.this.f412d) {
                MultiInstanceInvalidationService.this.f412d.unregister(aVar);
                MultiInstanceInvalidationService.this.f411c.remove(Integer.valueOf(i));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f413e;
    }
}
