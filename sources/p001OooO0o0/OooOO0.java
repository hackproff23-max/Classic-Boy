package p001OooO0o0;

import OooO00o.OooO00o;
import OooO0OO.OooO0o;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.ImageView;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class OooOO0 {
    public WindowManager.LayoutParams OooO;

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final OooO0o f26OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public SpeedMenuControlLayout f27OooO0O0;

    /* JADX INFO: renamed from: OooO0OO, reason: collision with root package name */
    public Context f28OooO0OO;

    /* JADX INFO: renamed from: OooO0Oo, reason: collision with root package name */
    public ImageView f29OooO0Oo;
    public final int OooO0o;

    /* JADX INFO: renamed from: OooO0o0, reason: collision with root package name */
    public final Handler f30OooO0o0;
    public boolean OooO0oO;
    public WindowManager OooO0oo;

    public OooOO0(Activity activity) {
        this.f29OooO0Oo = null;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f30OooO0o0 = handler;
        OooO0o oooO0o = new OooO0o(this, 1);
        this.f26OooO00o = oooO0o;
        this.f28OooO0OO = activity;
        this.OooO0oo = (WindowManager) activity.getSystemService(OooO00o.OooO0OO("5n3vSEvt\n", "kRSBLCSasjU=\n"));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.OooO = layoutParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.packageName = activity.getPackageName();
        this.OooO.flags = 40;
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            this.OooO.flags = 1320;
        }
        this.OooO.gravity = 8388659;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.OooO0oo.getDefaultDisplay().getMetrics(displayMetrics);
        this.OooO0o = displayMetrics.widthPixels;
        this.OooO.y = displayMetrics.heightPixels / 5;
        if (SpeedMenuControlLayout.f1685OooO0Oo == null) {
            synchronized (SpeedMenuControlLayout.class) {
                if (SpeedMenuControlLayout.f1685OooO0Oo == null) {
                    SpeedMenuControlLayout.f1685OooO0Oo = new SpeedMenuControlLayout(activity);
                }
            }
        }
        SpeedMenuControlLayout speedMenuControlLayout = SpeedMenuControlLayout.f1685OooO0Oo;
        this.f27OooO0O0 = speedMenuControlLayout;
        ImageView logoView = speedMenuControlLayout.getLogoView();
        this.f29OooO0Oo = logoView;
        SpeedMenuControlLayout speedMenuControlLayout2 = this.f27OooO0O0;
        if (speedMenuControlLayout2 != null) {
            logoView.setOnTouchListener(new OooO0O0(new OooO0OO(), new OooO0o(this), this.OooO0oo, this.OooO, speedMenuControlLayout2));
        }
        handler.postDelayed(oooO0o, 3000L);
    }

    public final void OooO00o() {
        boolean z = this.OooO0oO;
        if (z) {
            if (z) {
                this.OooO0oo.updateViewLayout(this.f27OooO0O0, this.OooO);
                return;
            }
            return;
        }
        Context context = this.f28OooO0OO;
        if ((context instanceof Activity) && (((Activity) context).isFinishing() || ((Activity) this.f28OooO0OO).isDestroyed())) {
            return;
        }
        try {
            if (this.f27OooO0O0.getParent() != null) {
                this.OooO0oo.removeViewImmediate(this.f27OooO0O0);
            }
            this.OooO0oo.addView(this.f27OooO0O0, this.OooO);
            this.OooO0oO = true;
        } catch (WindowManager.BadTokenException | IllegalArgumentException | IllegalStateException | NullPointerException e2) {
            e2.printStackTrace();
        }
    }
}
