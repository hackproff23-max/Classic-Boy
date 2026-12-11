package d.c.a;

import com.portableandroid.classicboy.EmuMenuActivity;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.c1;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h implements c1 {
    public final /* synthetic */ EmuMenuActivity a;

    public h(EmuMenuActivity emuMenuActivity) {
        this.a = emuMenuActivity;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        String strF = this.a.x.f();
        UserPrefs userPrefs = this.a.z;
        String str = strF + "_recentGame";
        for (Map.Entry<String, ?> entry : userPrefs.x0.getAll().entrySet()) {
            if (entry.getKey().startsWith(strF + "_")) {
                userPrefs.x0.edit().remove(entry.getKey()).apply();
                entry.getKey();
                entry.getValue().toString();
                d.c.a.v0.g.b();
            }
        }
        this.a.finish();
        EmuMenuActivity emuMenuActivity = this.a;
        emuMenuActivity.startActivity(emuMenuActivity.getIntent());
    }
}
