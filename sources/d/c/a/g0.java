package d.c.a;

import android.content.Context;
import android.content.DialogInterface;
import com.portableandroid.classicboy.SettingsActivity;
import d.c.a.v0.c1;
import d.c.a.v0.v0;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f2354d;

    public class a implements c1 {
        public a(g0 g0Var) {
        }

        @Override // d.c.a.v0.c1
        public void a() {
        }
    }

    public g0(SettingsActivity settingsActivity, String str, String str2) {
        this.f2354d = settingsActivity;
        this.f2352b = str;
        this.f2353c = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -3) {
            d.b.a.a.b.l.o.a((Context) this.f2354d, (CharSequence) this.f2352b, (CharSequence) this.f2353c, true, (DialogInterface.OnClickListener) new v0(new a(this))).create().show();
        } else if (i == -1) {
            d.c.a.v0.k kVar = new d.c.a.v0.k(this.f2354d.getAssets());
            SettingsActivity settingsActivity = this.f2354d;
            kVar.a(settingsActivity, 0, settingsActivity.x.l);
        }
    }
}
