package d.b.a.b.c0;

import android.view.View;
import c.h.l.p;
import c.h.l.y;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c.h.l.l {
    public final /* synthetic */ m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f2018b;

    public k(m mVar, n nVar) {
        this.a = mVar;
        this.f2018b = nVar;
    }

    @Override // c.h.l.l
    public y a(View view, y yVar) {
        m mVar = this.a;
        n nVar = this.f2018b;
        int i = nVar.a;
        int i2 = nVar.f2019b;
        int i3 = nVar.f2020c;
        int i4 = nVar.f2021d;
        if (((d.b.a.b.q.g) mVar) == null) {
            throw null;
        }
        p.a(view, i, i2, i3, yVar.a() + i4);
        return yVar;
    }
}
