package d.b.a.b.k0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ h a;

    public m(h hVar) {
        this.a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.f2102c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
