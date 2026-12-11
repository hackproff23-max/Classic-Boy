package c.v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class l extends AnimatorListenerAdapter {
    public final /* synthetic */ c.e.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f1511b;

    public l(k kVar, c.e.a aVar) {
        this.f1511b = kVar;
        this.a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.a.remove(animator);
        this.f1511b.x.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1511b.x.add(animator);
    }
}
