package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f2218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2219c;

    public m(g gVar, u uVar) {
        this.f2219c = gVar;
        this.f2218b = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iW = this.f2219c.F().w() - 1;
        if (iW >= 0) {
            this.f2219c.a(this.f2218b.c(iW));
        }
    }
}
