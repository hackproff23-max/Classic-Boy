package d.c.a.k0;

import android.os.Bundle;
import c.r.f;
import c.r.j;

/* JADX INFO: loaded from: classes.dex */
public class d extends f {
    @Override // c.r.f
    public void a(Bundle bundle, String str) {
        Bundle bundle2 = this.g;
        if (bundle2 == null) {
            return;
        }
        String string = bundle2.getString("STATE_SHATED_PREFS_NAME");
        int i = bundle2.getInt("STATE_RESOURCE_ID");
        if (string != null) {
            j jVar = this.X;
            jVar.f = string;
            jVar.f1370c = null;
        }
        if (str == null) {
            d(i);
        } else {
            a(i, str);
        }
        c.a.c cVarG = g();
        if (cVarG instanceof c.d) {
            ((c.d) cVarG).a(bundle, str);
        }
    }
}
