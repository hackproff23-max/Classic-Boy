package c.s.d;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1387c;

    public d(k kVar, ArrayList arrayList) {
        this.f1387c = kVar;
        this.f1386b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (k.a aVar : this.f1386b) {
            k kVar = this.f1387c;
            if (kVar == null) {
                throw null;
            }
            RecyclerView.d0 d0Var = aVar.a;
            View view = d0Var == null ? null : d0Var.a;
            RecyclerView.d0 d0Var2 = aVar.f1406b;
            View view2 = d0Var2 != null ? d0Var2.a : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f);
                kVar.r.add(aVar.a);
                duration.translationX(aVar.f1409e - aVar.f1407c);
                duration.translationY(aVar.f - aVar.f1408d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                kVar.r.add(aVar.f1406b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f).alpha(1.0f).setListener(new j(kVar, aVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
        this.f1386b.clear();
        this.f1387c.n.remove(this.f1386b);
    }
}
