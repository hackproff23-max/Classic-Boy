package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f2215b;

    public k(g gVar) {
        this.f2215b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g.d dVar;
        g gVar = this.f2215b;
        g.d dVar2 = gVar.b0;
        if (dVar2 == g.d.YEAR) {
            dVar = g.d.DAY;
        } else if (dVar2 != g.d.DAY) {
            return;
        } else {
            dVar = g.d.YEAR;
        }
        gVar.a(dVar);
    }
}
