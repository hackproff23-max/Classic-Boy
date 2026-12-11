package c.b.k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class g implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController f454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f455c;

    public g(AlertController.b bVar, AlertController alertController) {
        this.f455c = bVar;
        this.f454b = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f455c.u.onClick(this.f454b.f71b, i);
        if (this.f455c.A) {
            return;
        }
        this.f454b.f71b.dismiss();
    }
}
