package d.c.a.t0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2644c;

    public c(d dVar, int i) {
        this.f2644c = dVar;
        this.f2643b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d.b bVar = this.f2644c.j;
        if (bVar != null) {
            bVar.d(view, this.f2643b);
        }
    }
}
