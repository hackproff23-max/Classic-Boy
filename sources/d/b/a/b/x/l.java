package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f2216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2217c;

    public l(g gVar, u uVar) {
        this.f2217c = gVar;
        this.f2216b = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iV = this.f2217c.F().v() + 1;
        if (iV < this.f2217c.e0.getAdapter().a()) {
            this.f2217c.a(this.f2216b.c(iV));
        }
    }
}
