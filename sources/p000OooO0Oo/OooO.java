package p000OooO0Oo;

import android.content.Context;
import android.view.View;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO implements View.OnClickListener {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ int f11OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final /* synthetic */ SpeedMenuControlLayout f12OooO0O0;

    public /* synthetic */ OooO(SpeedMenuControlLayout speedMenuControlLayout, Context context, int i) {
        this.f11OooO00o = i;
        this.f12OooO0O0 = speedMenuControlLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f11OooO00o;
        SpeedMenuControlLayout speedMenuControlLayout = this.f12OooO0O0;
        switch (i) {
            case 0:
                speedMenuControlLayout.OooO00o(true);
                break;
            default:
                speedMenuControlLayout.OooO00o(false);
                break;
        }
    }
}
