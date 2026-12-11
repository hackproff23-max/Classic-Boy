package d.c.a;

import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.SettingsActivity;
import d.c.a.v0.b1;
import java.util.Map;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class c0 implements b1 {
    public final /* synthetic */ ZipFile a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f2339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f2340c;

    public c0(SettingsActivity settingsActivity, ZipFile zipFile, Map map) {
        this.f2340c = settingsActivity;
        this.a = zipFile;
        this.f2339b = map;
    }

    @Override // d.c.a.v0.b1
    public void a(int i) {
        if (i != -1) {
            SettingsActivity settingsActivity = this.f2340c;
            d.c.a.v0.a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationCancelled));
        } else {
            SettingsActivity settingsActivity2 = this.f2340c;
            ZipFile zipFile = this.a;
            settingsActivity2.a(this.f2339b);
        }
    }
}
