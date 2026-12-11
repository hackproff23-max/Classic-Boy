package c.s.d;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1389c;

    public e(k kVar, ArrayList arrayList) {
        this.f1389c = kVar;
        this.f1388b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (RecyclerView.d0 d0Var : this.f1388b) {
            k kVar = this.f1389c;
            if (kVar == null) {
                throw null;
            }
            View view = d0Var.a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.o.add(d0Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.f360c).setListener(new g(kVar, d0Var, view, viewPropertyAnimatorAnimate)).start();
        }
        this.f1388b.clear();
        this.f1389c.l.remove(this.f1388b);
    }
}
