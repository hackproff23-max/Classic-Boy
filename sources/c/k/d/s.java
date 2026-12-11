package c.k.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class s extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f1231c;

    public s(r rVar, ViewGroup viewGroup, View view, Fragment fragment) {
        this.a = viewGroup;
        this.f1230b = view;
        this.f1231c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.a.endViewTransition(this.f1230b);
        animator.removeListener(this);
        Fragment fragment = this.f1231c;
        View view = fragment.H;
        if (view == null || !fragment.z) {
            return;
        }
        view.setVisibility(8);
    }
}
