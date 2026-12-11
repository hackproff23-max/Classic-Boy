package c.s.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class i extends AnimatorListenerAdapter {
    public final /* synthetic */ k.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1402d;

    public i(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1402d = kVar;
        this.a = aVar;
        this.f1400b = viewPropertyAnimator;
        this.f1401c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1400b.setListener(null);
        this.f1401c.setAlpha(1.0f);
        this.f1401c.setTranslationX(0.0f);
        this.f1401c.setTranslationY(0.0f);
        this.f1402d.a(this.a.a);
        this.f1402d.r.remove(this.a.a);
        this.f1402d.d();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1402d;
        RecyclerView.d0 d0Var = this.a.a;
        if (kVar == null) {
            throw null;
        }
    }
}
