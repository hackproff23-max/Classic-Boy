package d.c.a;

import android.content.Context;
import android.content.Intent;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.EntryActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.SettingsActivity;
import d.c.a.v0.c1;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements c1 {
    public final /* synthetic */ SettingsActivity a;

    public f0(SettingsActivity settingsActivity) {
        this.a = settingsActivity;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        int[] iArrP;
        SettingsActivity settingsActivity = this.a;
        settingsActivity.z.unregisterOnSharedPreferenceChangeListener(settingsActivity);
        boolean z = false;
        if (!EmuFunction.isFullVersion() || this.a.y.B()) {
            iArrP = null;
        } else {
            iArrP = this.a.y.p();
            if (iArrP[0] == 0 && iArrP[1] == 0 && iArrP[2] == 0 && iArrP[3] == 0 && iArrP[4] == 0) {
                EmuFunctionJni.CBFAA3864E8FDAA2AA39EE3F1012D468CD(iArrP);
            }
            z = true;
        }
        this.a.z.edit().clear().apply();
        c.r.j.a((Context) this.a, R.xml.preferences_settings, true);
        c.r.j.a((Context) this.a, R.xml.preferences_settings_input, true);
        c.r.j.a((Context) this.a, R.xml.preferences_settings_input_tp, true);
        if (z) {
            this.a.y.a(iArrP);
            this.a.y.C();
        }
        this.a.finishAffinity();
        this.a.startActivity(new Intent(this.a, (Class<?>) EntryActivity.class));
    }
}
