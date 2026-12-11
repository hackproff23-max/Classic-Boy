package c.h.e.c;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Typeface f983b;

        public a(Typeface typeface) {
            this.f983b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.f983b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f985b;

        public b(int i) {
            this.f985b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.f985b);
        }
    }

    public abstract void a(int i);

    public final void a(int i, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new b(i));
    }

    public abstract void a(Typeface typeface);

    public final void a(Typeface typeface, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new a(typeface));
    }
}
