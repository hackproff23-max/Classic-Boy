package p000OooO0Oo;

import OooO00o.OooO00o;
import OooO0OO.OooO0O0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class OooOO0 implements View.OnClickListener {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ int f13OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final /* synthetic */ Context f14OooO0O0;

    public /* synthetic */ OooOO0(Context context, int i) {
        this.f13OooO00o = i;
        this.f14OooO0O0 = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f13OooO00o;
        Context context = this.f14OooO0O0;
        switch (i) {
            case 0:
                Intent intent = new Intent();
                intent.setAction(OooO00o.OooO0OO("RWa82i8GihRNZqzNLhvAW0d8sccuQbhzYV8=\n", "JAjYqEBv7jo=\n"));
                intent.setData(Uri.parse(OooO0O0.OooO00o().OooO0o));
                context.startActivity(intent);
                break;
            case 1:
                Intent intent2 = new Intent();
                intent2.setAction(OooO00o.OooO0OO("geR4yq1f6cmJ5GjdrEKjhoP+ddesGNuupd0=\n", "4IocuMI2jec=\n"));
                intent2.setData(Uri.parse(OooO0O0.OooO00o().OooO0oo));
                context.startActivity(intent2);
                break;
            default:
                Intent intent3 = new Intent();
                intent3.setAction(OooO00o.OooO0OO("XA+R8R1XhHhUD4HmHErON14VnOwcELYfeDY=\n", "PWH1g3I+4FY=\n"));
                intent3.setData(Uri.parse(OooO0O0.OooO00o().OooOO0));
                context.startActivity(intent3);
                break;
        }
    }
}
