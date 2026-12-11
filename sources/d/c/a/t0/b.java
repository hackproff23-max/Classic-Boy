package d.c.a.t0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2642c;

    public b(d dVar, int i) {
        this.f2642c = dVar;
        this.f2641b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d.b bVar = this.f2642c.j;
        if (bVar != null) {
            bVar.b(view, this.f2641b);
        }
    }
}
