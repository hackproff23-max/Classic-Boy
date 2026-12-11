package d.c.a.j0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2380c;

    public a(d dVar, int i) {
        this.f2380c = dVar;
        this.f2379b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d.b bVar = this.f2380c.j;
        if (bVar != null) {
            bVar.a(view, this.f2379b);
        }
    }
}
