package c.r;

import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;

/* JADX INFO: loaded from: classes.dex */
public class h implements Preference.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PreferenceGroup f1363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f1364c;

    public h(g gVar, PreferenceGroup preferenceGroup) {
        this.f1364c = gVar;
        this.f1363b = preferenceGroup;
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        this.f1363b.e(Integer.MAX_VALUE);
        g gVar = this.f1364c;
        gVar.g.removeCallbacks(gVar.h);
        gVar.g.post(gVar.h);
        PreferenceGroup.b bVar = this.f1363b.X;
        if (bVar == null) {
            return true;
        }
        bVar.a();
        return true;
    }
}
