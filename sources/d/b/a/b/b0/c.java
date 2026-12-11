package d.b.a.b.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e.f f1983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f1984d;

    public c(e eVar, boolean z, e.f fVar) {
        this.f1984d = eVar;
        this.f1982b = z;
        this.f1983c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f1984d;
        eVar.p = 0;
        eVar.k = null;
        if (this.a) {
            return;
        }
        eVar.t.a(this.f1982b ? 8 : 4, this.f1982b);
        e.f fVar = this.f1983c;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.a.a(bVar.f1981b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1984d.t.a(0, this.f1982b);
        e eVar = this.f1984d;
        eVar.p = 1;
        eVar.k = animator;
        this.a = false;
    }
}
