package c.r;

import android.content.Context;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Preference {
    public long Q;

    public b(Context context, List<Preference> list, long j) {
        super(context);
        this.H = q.expand_button;
        c(o.ic_arrow_down_24dp);
        b((CharSequence) this.f308b.getString(r.expand_button_title));
        if (999 != this.h) {
            this.h = 999;
            h();
        }
        ArrayList arrayList = new ArrayList();
        CharSequence string = null;
        for (Preference preference : list) {
            CharSequence charSequence = preference.j;
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequence)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.L)) {
                if (z) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string = string == null ? charSequence : this.f308b.getString(r.summary_collapsed_preference_list, string, charSequence);
            }
        }
        a(string);
        this.Q = j + 1000000;
    }

    @Override // androidx.preference.Preference
    public long a() {
        return this.Q;
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
        lVar.u = false;
    }
}
