package d.c.a.s0;

import android.content.DialogInterface;
import com.portableandroid.classicboy.CheatsActivity;

/* JADX INFO: loaded from: classes.dex */
public class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f2627b;

    public i(k kVar) {
        this.f2627b = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        k.a aVar = this.f2627b.a;
        if (aVar != null) {
            CheatsActivity.d dVar = (CheatsActivity.d) aVar;
            d.c.a.j0.e eVar = dVar.a;
            eVar.o = i;
            if (i == 0) {
                eVar.f2391d = false;
            } else {
                eVar.f2391d = true;
            }
            CheatsActivity.this.E.get(dVar.f1711b).put("select", Boolean.valueOf(dVar.a.f2391d));
            CheatsActivity cheatsActivity = CheatsActivity.this;
            cheatsActivity.C = 0;
            cheatsActivity.F.notifyDataSetChanged();
        }
    }
}
