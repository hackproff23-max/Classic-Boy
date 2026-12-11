package d.b.a.b.l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.FabTransformationBehavior;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {
    public final /* synthetic */ d.b.a.b.w.d a;

    public c(FabTransformationBehavior fabTransformationBehavior, d.b.a.b.w.d dVar) {
        this.a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d.b.a.b.w.d.e revealInfo = this.a.getRevealInfo();
        revealInfo.f2185c = Float.MAX_VALUE;
        this.a.setRevealInfo(revealInfo);
    }
}
