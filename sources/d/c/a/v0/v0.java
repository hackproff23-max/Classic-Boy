package d.c.a.v0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f2766b;

    public v0(c1 c1Var) {
        this.f2766b = c1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        c1 c1Var;
        if (i != -1 || (c1Var = this.f2766b) == null) {
            return;
        }
        c1Var.a();
    }
}
