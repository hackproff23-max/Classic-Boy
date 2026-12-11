package d.b.a.b.k0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class j implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f2100b;

    public j(h hVar) {
        this.f2100b = hVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        this.f2100b.a.setEndIconActivated(z);
        if (z) {
            return;
        }
        h.a(this.f2100b, false);
        this.f2100b.g = false;
    }
}
