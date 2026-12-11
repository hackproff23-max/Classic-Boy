package d.c.a.q0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2583b;

    public d(e eVar) {
        this.f2583b = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i >= 0) {
            this.f2583b.m = i;
        }
    }
}
