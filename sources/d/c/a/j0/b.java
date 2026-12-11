package d.c.a.j0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2382c;

    public b(d dVar, int i) {
        this.f2382c = dVar;
        this.f2381b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d.b bVar = this.f2382c.j;
        if (bVar != null) {
            bVar.c(view, this.f2381b);
        }
    }
}
