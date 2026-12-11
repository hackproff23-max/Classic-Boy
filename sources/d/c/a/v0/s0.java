package d.c.a.v0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f2763b;

    public s0(b1 b1Var) {
        this.f2763b = b1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2763b.a(i);
    }
}
