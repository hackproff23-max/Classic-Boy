package c.b.k;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class q implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f479b;

    public class a extends c.h.l.w {
        public a() {
        }

        @Override // c.h.l.v
        public void a(View view) {
            q.this.f479b.p.setAlpha(1.0f);
            q.this.f479b.s.a((c.h.l.v) null);
            q.this.f479b.s = null;
        }

        @Override // c.h.l.w, c.h.l.v
        public void b(View view) {
            q.this.f479b.p.setVisibility(0);
        }
    }

    public q(m mVar) {
        this.f479b = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f479b;
        mVar.q.showAtLocation(mVar.p, 55, 0, 0);
        this.f479b.e();
        if (!this.f479b.j()) {
            this.f479b.p.setAlpha(1.0f);
            this.f479b.p.setVisibility(0);
            return;
        }
        this.f479b.p.setAlpha(0.0f);
        m mVar2 = this.f479b;
        c.h.l.u uVarA = c.h.l.p.a(mVar2.p);
        uVarA.a(1.0f);
        mVar2.s = uVarA;
        c.h.l.u uVar = this.f479b.s;
        a aVar = new a();
        View view = uVar.a.get();
        if (view != null) {
            uVar.a(view, aVar);
        }
    }
}
