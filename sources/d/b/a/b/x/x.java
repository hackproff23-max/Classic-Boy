package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class x implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f2237c;

    public x(y yVar, int i) {
        this.f2237c = yVar;
        this.f2236b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f2237c.f2238c.a(r.a(this.f2236b, this.f2237c.f2238c.a0.f2225d));
        this.f2237c.f2238c.a(g.d.DAY);
    }
}
