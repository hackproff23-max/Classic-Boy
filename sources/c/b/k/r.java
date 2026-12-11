package c.b.k;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class r extends c.h.l.w {
    public final /* synthetic */ m a;

    public r(m mVar) {
        this.a = mVar;
    }

    @Override // c.h.l.v
    public void a(View view) {
        this.a.p.setAlpha(1.0f);
        this.a.s.a((c.h.l.v) null);
        this.a.s = null;
    }

    @Override // c.h.l.w, c.h.l.v
    public void b(View view) {
        this.a.p.setVisibility(0);
        this.a.p.sendAccessibilityEvent(32);
        if (this.a.p.getParent() instanceof View) {
            c.h.l.p.D((View) this.a.p.getParent());
        }
    }
}
