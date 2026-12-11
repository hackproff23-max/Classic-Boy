package OooO0O0;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.hm.speedremoveads.LaunchActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO00o implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ TextView f1OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f2OooO0O0;

    public OooO00o(LaunchActivity launchActivity, TextView textView) {
        this.f2OooO0O0 = launchActivity;
        this.f1OooO00o = textView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        String[] strArr = this.f2OooO0O0.OooO0O0;
        this.f1OooO00o.setText(String.format(strArr[iIntValue % strArr.length], new Object[0]));
    }
}
