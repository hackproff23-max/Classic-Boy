package d.b.a.b.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.f f1985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f1986c;

    public d(e eVar, boolean z, e.f fVar) {
        this.f1986c = eVar;
        this.a = z;
        this.f1985b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f1986c;
        eVar.p = 0;
        eVar.k = null;
        e.f fVar = this.f1985b;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.a.b(bVar.f1981b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1986c.t.a(0, this.a);
        e eVar = this.f1986c;
        eVar.p = 2;
        eVar.k = animator;
    }
}
