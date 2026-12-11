package c.m.m;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.transition.Transition;
import android.view.View;
import c.m.f;

/* JADX INFO: loaded from: classes.dex */
public class a extends AnimatorListenerAdapter implements Transition.TransitionListener {
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1258e;
    public float f;
    public float g;
    public final float h;
    public final float i;

    public a(View view, View view2, int i, int i2, float f, float f2) {
        this.f1255b = view;
        this.a = view2;
        this.f1256c = i - Math.round(view.getTranslationX());
        this.f1257d = i2 - Math.round(this.f1255b.getTranslationY());
        this.h = f;
        this.i = f2;
        int[] iArr = (int[]) this.a.getTag(f.transitionPosition);
        this.f1258e = iArr;
        if (iArr != null) {
            this.a.setTag(f.transitionPosition, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f1258e == null) {
            this.f1258e = new int[2];
        }
        this.f1258e[0] = Math.round(this.f1255b.getTranslationX() + this.f1256c);
        this.f1258e[1] = Math.round(this.f1255b.getTranslationY() + this.f1257d);
        this.a.setTag(f.transitionPosition, this.f1258e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        this.f = this.f1255b.getTranslationX();
        this.g = this.f1255b.getTranslationY();
        this.f1255b.setTranslationX(this.h);
        this.f1255b.setTranslationY(this.i);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        this.f1255b.setTranslationX(this.f);
        this.f1255b.setTranslationY(this.g);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        this.f1255b.setTranslationX(this.h);
        this.f1255b.setTranslationY(this.i);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
    }
}
