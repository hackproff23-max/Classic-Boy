package c.h.i;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callable f1038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Handler f1039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.InterfaceC0024c f1040d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f1041b;

        public a(Object obj) {
            this.f1041b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1040d.a(this.f1041b);
        }
    }

    public d(c cVar, Callable callable, Handler handler, c.InterfaceC0024c interfaceC0024c) {
        this.f1038b = callable;
        this.f1039c = handler;
        this.f1040d = interfaceC0024c;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object objCall;
        try {
            objCall = this.f1038b.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f1039c.post(new a(objCall));
    }
}
