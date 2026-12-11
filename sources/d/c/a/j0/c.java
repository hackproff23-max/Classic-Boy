package d.c.a.j0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2384c;

    public c(d dVar, int i) {
        this.f2384c = dVar;
        this.f2383b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d.b bVar = this.f2384c.j;
        if (bVar != null) {
            bVar.c(view, this.f2383b);
        }
    }
}
