package d.b.a.b.i0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f2084c;
    public final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2085b = new Handler(Looper.getMainLooper(), new a());

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            e.this.a((c) message.obj);
            return true;
        }
    }

    public interface b {
        void a(int i);
    }

    public static class c {
        public final WeakReference<b> a;
    }

    public void a(b bVar) {
        synchronized (this.a) {
        }
    }

    public void a(c cVar) {
        synchronized (this.a) {
            if (cVar == null || cVar == null) {
                b bVar = cVar.a.get();
                if (bVar != null) {
                    this.f2085b.removeCallbacksAndMessages(cVar);
                    bVar.a(2);
                }
            }
        }
    }

    public void b(b bVar) {
        synchronized (this.a) {
        }
    }
}
