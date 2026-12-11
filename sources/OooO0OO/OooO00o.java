package OooO0OO;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;
import p001OooO0o0.OooOO0;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO00o implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (OooO0O0.OooO00o().f3OooO00o.contains(activity.getClass().getName())) {
            activity.finish();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        OooO0O0.OooO00o().OooOO0O = null;
        if (OooO0O0.OooO00o().f4OooO0O0 != null) {
            OooOO0 oooOO0 = OooO0O0.OooO00o().f4OooO0O0;
            boolean z = oooOO0.OooO0oO;
            if (z && z) {
                try {
                    try {
                        oooOO0.OooO0oo.removeViewImmediate(oooOO0.f27OooO0O0);
                        oooOO0.OooO0oO = false;
                    } catch (Throwable th) {
                        oooOO0.OooO0oO = false;
                        throw th;
                    }
                } catch (IllegalArgumentException | IllegalStateException | NullPointerException e2) {
                    e2.printStackTrace();
                }
            }
            oooOO0.f28OooO0OO = null;
            if (oooOO0.f27OooO0O0 != null) {
                SpeedMenuControlLayout.f1685OooO0Oo = null;
            }
            oooOO0.f27OooO0O0 = null;
            oooOO0.OooO0oo = null;
            oooOO0.OooO = null;
            oooOO0.f29OooO0Oo = null;
            OooO0O0.OooO00o().f4OooO0O0 = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        OooO0O0.OooO00o().OooOO0O = null;
        OooO0O0.OooO00o().OooOO0O = activity;
        if (OooO0O0.OooO00o().f4OooO0O0 == null && OooO0O0.OooO00o().OooOO0o) {
            OooO0O0.OooO00o().f4OooO0O0 = new OooOO0(activity);
            OooO0O0.OooO00o().f4OooO0O0.OooO00o();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
