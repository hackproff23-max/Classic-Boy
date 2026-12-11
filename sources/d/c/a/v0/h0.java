package d.c.a.v0;

import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f2698c;

    public h0(ArrayList arrayList, g1 g1Var) {
        this.f2697b = arrayList;
        this.f2698c = g1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Iterator it = this.f2697b.iterator();
        while (it.hasNext()) {
            ((d.c.a.l0.m.a) it.next()).a();
        }
        this.f2698c.a(0, 0, i);
    }
}
