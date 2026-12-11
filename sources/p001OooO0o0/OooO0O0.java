package p001OooO0o0;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO0O0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ OooO0o f16OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final /* synthetic */ WindowManager f17OooO0O0;

    /* JADX INFO: renamed from: OooO0OO, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f18OooO0OO;

    /* JADX INFO: renamed from: OooO0Oo, reason: collision with root package name */
    public final /* synthetic */ View f19OooO0Oo;

    /* JADX INFO: renamed from: OooO0o0, reason: collision with root package name */
    public final /* synthetic */ OooO0OO f20OooO0o0;

    public OooO0O0(OooO0OO oooO0OO, OooO0o oooO0o, WindowManager windowManager, WindowManager.LayoutParams layoutParams, SpeedMenuControlLayout speedMenuControlLayout) {
        this.f20OooO0o0 = oooO0OO;
        this.f16OooO00o = oooO0o;
        this.f17OooO0O0 = windowManager;
        this.f18OooO0OO = layoutParams;
        this.f19OooO0Oo = speedMenuControlLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        WindowManager windowManager;
        WindowManager.LayoutParams layoutParams;
        View view2;
        OooO0o oooO0o = this.f16OooO00o;
        if (oooO0o != null) {
            int action = motionEvent.getAction();
            OooOO0 oooOO0 = oooO0o.f25OooO00o;
            if (action == 0) {
                oooOO0.f30OooO0o0.removeCallbacks(oooOO0.f26OooO00o);
                SpeedMenuControlLayout speedMenuControlLayout = oooOO0.f27OooO0O0;
                if (speedMenuControlLayout != null) {
                    if (speedMenuControlLayout.getAnimation() != null) {
                        oooOO0.f27OooO0O0.clearAnimation();
                    }
                    oooOO0.f27OooO0O0.setTranslationX(0.0f);
                }
            } else if (action == 1 || action == 3) {
                WindowManager.LayoutParams layoutParams2 = oooOO0.OooO;
                if (layoutParams2 != null) {
                    int i = layoutParams2.x;
                    int i2 = oooOO0.OooO0o;
                    if (i > i2 / 2) {
                        ImageView imageView = oooOO0.f29OooO0Oo;
                        oooOO0.OooO.x = i2 - (imageView != null ? imageView.getMeasuredWidth() / 2 : 10);
                    } else {
                        layoutParams2.x = 0;
                    }
                    if (oooOO0.OooO0oO) {
                        oooOO0.OooO0oo.updateViewLayout(oooOO0.f27OooO0O0, oooOO0.OooO);
                    }
                }
                oooOO0.f30OooO0o0.postDelayed(oooOO0.f26OooO00o, 3000L);
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        OooO0OO oooO0OO = this.f20OooO0o0;
        if (actionMasked == 0) {
            oooO0OO.getClass();
            view.getX();
            motionEvent.getRawX();
            view.getY();
            motionEvent.getRawY();
            view.getX();
            view.getY();
            oooO0OO.f21OooO00o = motionEvent.getRawX();
            oooO0OO.f22OooO0O0 = motionEvent.getRawY();
            oooO0OO.f23OooO0OO = motionEvent.getRawX();
            oooO0OO.f24OooO0Oo = motionEvent.getRawY();
            return true;
        }
        if (actionMasked == 1) {
            int rawX = (int) (motionEvent.getRawX() - oooO0OO.f21OooO00o);
            int rawY = (int) (motionEvent.getRawY() - oooO0OO.f22OooO0O0);
            if (Math.abs(rawX) < 10 && Math.abs(rawY) < 10) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            return false;
        }
        int rawX2 = (int) (motionEvent.getRawX() - oooO0OO.f23OooO0OO);
        int rawY2 = (int) (motionEvent.getRawY() - oooO0OO.f24OooO0Oo);
        oooO0OO.f23OooO0OO = motionEvent.getRawX();
        oooO0OO.f24OooO0Oo = motionEvent.getRawY();
        if ((Math.abs(rawX2) >= 10 || Math.abs(rawY2) >= 10) && (windowManager = this.f17OooO0O0) != null && (layoutParams = this.f18OooO0OO) != null && (view2 = this.f19OooO0Oo) != null) {
            int i3 = layoutParams.x;
            int i4 = layoutParams.y;
            layoutParams.x = i3 + rawX2;
            layoutParams.y = i4 + rawY2;
            windowManager.updateViewLayout(view2, layoutParams);
        }
        return true;
    }
}
