package c.n;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class r implements j {
    public static final r j = new r();
    public Handler f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1331b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1332c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1333d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1334e = true;
    public final k g = new k(this);
    public Runnable h = new a();
    public t.a i = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r rVar = r.this;
            if (rVar.f1332c == 0) {
                rVar.f1333d = true;
                rVar.g.a(f.a.ON_PAUSE);
            }
            r rVar2 = r.this;
            if (rVar2.f1331b == 0 && rVar2.f1333d) {
                rVar2.g.a(f.a.ON_STOP);
                rVar2.f1334e = true;
            }
        }
    }

    public class b implements t.a {
        public b() {
        }
    }

    @Override // c.n.j
    public f a() {
        return this.g;
    }

    public void d() {
        int i = this.f1332c + 1;
        this.f1332c = i;
        if (i == 1) {
            if (!this.f1333d) {
                this.f.removeCallbacks(this.h);
            } else {
                this.g.a(f.a.ON_RESUME);
                this.f1333d = false;
            }
        }
    }

    public void e() {
        int i = this.f1331b + 1;
        this.f1331b = i;
        if (i == 1 && this.f1334e) {
            this.g.a(f.a.ON_START);
            this.f1334e = false;
        }
    }
}
