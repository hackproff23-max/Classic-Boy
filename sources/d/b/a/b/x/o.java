package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f2222b;

    public o(n nVar) {
        this.f2222b = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f2222b.x0.toggle();
        n nVar = this.f2222b;
        nVar.a(nVar.x0);
        this.f2222b.G();
    }
}
