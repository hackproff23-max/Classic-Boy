package d.c.a;

import com.portableandroid.classicboy.EmuMenuControllerActivity;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.c1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class l implements c1 {
    public final /* synthetic */ EmuMenuControllerActivity a;

    public l(EmuMenuControllerActivity emuMenuControllerActivity) {
        this.a = emuMenuControllerActivity;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        EmuMenuControllerActivity emuMenuControllerActivity = this.a;
        UserPrefs userPrefs = emuMenuControllerActivity.y;
        String strF = emuMenuControllerActivity.w.f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strF + "_TouchscreenCustomEnabled");
        arrayList.add(strF + "_GesturesCustomEnabled");
        arrayList.add(strF + "_SensorInputEnabled");
        arrayList.add(strF + "_TouchscreenCustomDirModeNew");
        arrayList.add(strF + "_TouchscreenCustomDirWays");
        arrayList.add(strF + "_AnalogDpadOctagonConstraints");
        arrayList.add(strF + "_TouchscreenCustomButtonsSel");
        arrayList.add(strF + "_InputMapCustomEnabled1");
        arrayList.add(strF + "_InputMapCustomEnabled2");
        arrayList.add(strF + "_InputMapCustomEnabled3");
        arrayList.add(strF + "_InputMapCustomEnabled4");
        if (userPrefs.a(arrayList)) {
            this.a.finish();
            EmuMenuControllerActivity emuMenuControllerActivity2 = this.a;
            emuMenuControllerActivity2.startActivity(emuMenuControllerActivity2.getIntent());
        }
    }
}
