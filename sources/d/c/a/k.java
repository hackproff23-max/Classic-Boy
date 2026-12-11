package d.c.a;

import com.portableandroid.classicboy.EmuMenuAdvancedActivity;
import d.c.a.v0.c1;

/* JADX INFO: loaded from: classes.dex */
public class k implements c1 {
    public final /* synthetic */ EmuMenuAdvancedActivity a;

    public k(EmuMenuAdvancedActivity emuMenuAdvancedActivity) {
        this.a = emuMenuAdvancedActivity;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        EmuMenuAdvancedActivity emuMenuAdvancedActivity = this.a;
        if (emuMenuAdvancedActivity.y.a(emuMenuAdvancedActivity.B)) {
            this.a.finish();
            EmuMenuAdvancedActivity emuMenuAdvancedActivity2 = this.a;
            emuMenuAdvancedActivity2.startActivity(emuMenuAdvancedActivity2.getIntent());
        }
    }
}
