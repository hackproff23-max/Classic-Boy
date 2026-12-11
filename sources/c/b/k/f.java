package c.b.k;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class f extends ArrayAdapter<CharSequence> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f453c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AlertController.b bVar, Context context, int i, int i2, CharSequence[] charSequenceArr, AlertController.RecycleListView recycleListView) {
        super(context, i, i2, charSequenceArr);
        this.f453c = bVar;
        this.f452b = recycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        boolean[] zArr = this.f453c.y;
        if (zArr != null && zArr[i]) {
            this.f452b.setItemChecked(i, true);
        }
        return view2;
    }
}
