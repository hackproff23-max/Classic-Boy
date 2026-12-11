package d.b.a.b.q;

import android.view.View;
import c.b.p.i.i;

/* JADX INFO: loaded from: classes.dex */
public class d implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2166b;

    public d(e eVar) {
        this.f2166b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i itemData = ((b) view).getItemData();
        e eVar = this.f2166b;
        if (eVar.z.a(itemData, eVar.y, 0)) {
            return;
        }
        itemData.setChecked(true);
    }
}
