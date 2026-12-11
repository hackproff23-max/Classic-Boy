package c.k.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f1181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0.a f1182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.h.h.a f1183e;

    public h(ViewGroup viewGroup, View view, Fragment fragment, h0.a aVar, c.h.h.a aVar2) {
        this.a = viewGroup;
        this.f1180b = view;
        this.f1181c = fragment;
        this.f1182d = aVar;
        this.f1183e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.a.endViewTransition(this.f1180b);
        Fragment.b bVar = this.f1181c.K;
        Animator animator2 = bVar == null ? null : bVar.f192b;
        this.f1181c.a((Animator) null);
        if (animator2 == null || this.a.indexOfChild(this.f1180b) >= 0) {
            return;
        }
        ((r.b) this.f1182d).a(this.f1181c, this.f1183e);
    }
}
