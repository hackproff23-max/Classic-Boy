package c.s.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {
    public final /* synthetic */ k.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1405d;

    public j(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1405d = kVar;
        this.a = aVar;
        this.f1403b = viewPropertyAnimator;
        this.f1404c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1403b.setListener(null);
        this.f1404c.setAlpha(1.0f);
        this.f1404c.setTranslationX(0.0f);
        this.f1404c.setTranslationY(0.0f);
        this.f1405d.a(this.a.f1406b);
        this.f1405d.r.remove(this.a.f1406b);
        this.f1405d.d();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1405d;
        RecyclerView.d0 d0Var = this.a.f1406b;
        if (kVar == null) {
            throw null;
        }
    }
}
