package d.b.a.b.k0;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class k implements AutoCompleteTextView.OnDismissListener {
    public final /* synthetic */ h a;

    public k(h hVar) {
        this.a = hVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        h hVar = this.a;
        hVar.g = true;
        hVar.i = System.currentTimeMillis();
        h.a(this.a, false);
    }
}
