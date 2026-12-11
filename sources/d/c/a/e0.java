package d.c.a;

import android.text.TextUtils;
import androidx.preference.Preference;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.SettingsActivity;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.c1;
import d.c.a.v0.j1;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements j1 {
    public final /* synthetic */ CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Preference f2345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f2347d;

    public class a implements c1 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            if (TextUtils.isEmpty(this.a)) {
                d.a.a.a.a.a(e0.this.f2347d.y.x0, "actionUserName", "");
                e0 e0Var = e0.this;
                e0Var.f2345b.a((CharSequence) e0Var.f2346c);
            } else {
                UserPrefs userPrefs = e0.this.f2347d.y;
                d.a.a.a.a.a(userPrefs.x0, "actionUserName", this.a);
                e0.this.f2345b.a((CharSequence) this.a);
            }
        }
    }

    public e0(SettingsActivity settingsActivity, CharSequence charSequence, Preference preference, String str) {
        this.f2347d = settingsActivity;
        this.a = charSequence;
        this.f2345b = preference;
        this.f2346c = str;
    }

    @Override // d.c.a.v0.j1
    public void a(CharSequence charSequence, int i) {
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        if (i != -1 || this.a.toString().equals(strTrim)) {
            return;
        }
        d.b.a.a.b.l.o.a(this.f2347d, this.f2347d.getString(R.string.confirm_title), this.f2347d.getString(R.string.confirmChangeUsername, new Object[]{strTrim}), new a(strTrim));
    }
}
