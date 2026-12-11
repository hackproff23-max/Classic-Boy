package d.b.a.b.k0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ a a;

    public d(a aVar) {
        this.a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.f2102c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
