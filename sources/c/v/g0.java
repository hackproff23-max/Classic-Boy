package c.v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends AnimatorListenerAdapter {
    public final /* synthetic */ w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1494b;

    public g0(h0 h0Var, w wVar, View view) {
        this.a = wVar;
        this.f1494b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.a.b(this.f1494b);
    }
}
