package c.k.d;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f1205c;

    public k0(m0 m0Var, ArrayList arrayList, Map map) {
        this.f1204b = arrayList;
        this.f1205c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f1204b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f1204b.get(i);
            String strR = c.h.l.p.r(view);
            if (strR != null) {
                Iterator it = this.f1205c.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (strR.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                c.h.l.p.a(view, str);
            }
        }
    }
}
