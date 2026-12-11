package d.c.a.v0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f2764b;

    public t0(c1 c1Var) {
        this.f2764b = c1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            this.f2764b.a();
        }
    }
}
