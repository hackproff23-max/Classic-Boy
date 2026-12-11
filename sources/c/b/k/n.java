package c.b.k;

import android.graphics.Rect;
import android.view.View;
import c.h.l.y;

/* JADX INFO: loaded from: classes.dex */
public class n implements c.h.l.l {
    public final /* synthetic */ m a;

    public n(m mVar) {
        this.a = mVar;
    }

    @Override // c.h.l.l
    public y a(View view, y yVar) {
        int iD = yVar.d();
        int iA = this.a.a(yVar, (Rect) null);
        if (iD != iA) {
            yVar = yVar.a(yVar.b(), iA, yVar.c(), yVar.a());
        }
        return c.h.l.p.b(view, yVar);
    }
}
