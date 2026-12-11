package p001OooO0o0;

import android.animation.ValueAnimator;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ OooOO0 f15OooO00o;

    public OooO(OooOO0 oooOO0) {
        this.f15OooO00o = oooOO0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        SpeedMenuControlLayout speedMenuControlLayout = this.f15OooO00o.f27OooO0O0;
        if (speedMenuControlLayout != null) {
            speedMenuControlLayout.setTranslationX(iIntValue);
        }
    }
}
