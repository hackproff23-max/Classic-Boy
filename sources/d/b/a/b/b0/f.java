package d.b.a.b.b0;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f1998b;

    public f(e eVar) {
        this.f1998b = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        e eVar = this.f1998b;
        float rotation = eVar.t.getRotation();
        if (eVar.n == rotation) {
            return true;
        }
        eVar.n = rotation;
        eVar.l();
        return true;
    }
}
