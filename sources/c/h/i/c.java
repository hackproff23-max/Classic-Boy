package c.h.i;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f1030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f1031c;
    public final int f;
    public final int g;
    public final String h;
    public final Object a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler.Callback f1033e = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1032d = 0;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                c.this.a();
                return true;
            }
            if (i != 1) {
                return true;
            }
            c.this.a((Runnable) message.obj);
            return true;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f1034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Callable f1035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ReentrantLock f1036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f1037e;
        public final /* synthetic */ Condition f;

        public b(c cVar, AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f1034b = atomicReference;
            this.f1035c = callable;
            this.f1036d = reentrantLock;
            this.f1037e = atomicBoolean;
            this.f = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1034b.set(this.f1035c.call());
            } catch (Exception unused) {
            }
            this.f1036d.lock();
            try {
                this.f1037e.set(false);
                this.f.signal();
            } finally {
                this.f1036d.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: c.h.i.c$c, reason: collision with other inner class name */
    public interface InterfaceC0024c<T> {
        void a(T t);
    }

    public c(String str, int i, int i2) {
        this.h = str;
        this.g = i;
        this.f = i2;
    }

    public <T> T a(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        b(new b(this, atomicReference, callable, reentrantLock, atomicBoolean, conditionNewCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                T t = (T) atomicReference.get();
                reentrantLock.unlock();
                return t;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    T t2 = (T) atomicReference.get();
                    reentrantLock.unlock();
                    return t2;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void a() {
        synchronized (this.a) {
            if (this.f1031c.hasMessages(1)) {
                return;
            }
            this.f1030b.quit();
            this.f1030b = null;
            this.f1031c = null;
        }
    }

    public void a(Runnable runnable) {
        runnable.run();
        synchronized (this.a) {
            this.f1031c.removeMessages(0);
            this.f1031c.sendMessageDelayed(this.f1031c.obtainMessage(0), this.f);
        }
    }

    public final void b(Runnable runnable) {
        synchronized (this.a) {
            if (this.f1030b == null) {
                HandlerThread handlerThread = new HandlerThread(this.h, this.g);
                this.f1030b = handlerThread;
                handlerThread.start();
                this.f1031c = new Handler(this.f1030b.getLooper(), this.f1033e);
                this.f1032d++;
            }
            this.f1031c.removeMessages(0);
            this.f1031c.sendMessage(this.f1031c.obtainMessage(1, runnable));
        }
    }
}
