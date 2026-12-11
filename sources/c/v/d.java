package c.v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends h0 {

    public class a extends n {
        public final /* synthetic */ View a;

        public a(d dVar, View view) {
            this.a = view;
        }

        @Override // c.v.k.d
        public void d(k kVar) {
            b0.a.a(this.a, 1.0f);
            b0.a.a(this.a);
            kVar.b(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {
        public final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1483b = false;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.a.a(this.a, 1.0f);
            if (this.f1483b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (c.h.l.p.v(this.a) && this.a.getLayerType() == 0) {
                this.f1483b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public d(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.J = i;
    }

    public final Animator a(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        b0.a.a(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, b0.f1467d, f2);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // c.v.h0
    public Animator a(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        Float f;
        b0.a.c(view);
        return a(view, (sVar == null || (f = (Float) sVar.a.get("android:fade:transitionAlpha")) == null) ? 1.0f : f.floatValue(), 0.0f);
    }

    @Override // c.v.k
    public void c(s sVar) {
        d(sVar);
        sVar.a.put("android:fade:transitionAlpha", Float.valueOf(b0.b(sVar.f1519b)));
    }
}
