package d.c.a.s0;

import android.view.View;
import android.widget.AdapterView;
import com.portableandroid.classicboy.CheatsActivity;

/* JADX INFO: loaded from: classes.dex */
public class j implements AdapterView.OnItemLongClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f2628b;

    public j(k kVar) {
        this.f2628b = kVar;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        k.a aVar = this.f2628b.a;
        if (aVar == null || ((CheatsActivity.d) aVar) != null) {
            return true;
        }
        throw null;
    }
}
