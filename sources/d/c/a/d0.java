package d.c.a;

import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.SettingsActivity;
import com.portableandroid.classicboy.SettingsActivity.d;
import d.c.a.v0.b1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d0 implements b1 {
    public final /* synthetic */ File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f2342b;

    public d0(SettingsActivity settingsActivity, File file) {
        this.f2342b = settingsActivity;
        this.a = file;
    }

    @Override // d.c.a.v0.b1
    public void a(int i) {
        if (i == -1) {
            this.f2342b.new d(2, this.a.getAbsolutePath(), null).execute(2);
        } else {
            SettingsActivity settingsActivity = this.f2342b;
            d.c.a.v0.a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationCancelled));
        }
    }
}
