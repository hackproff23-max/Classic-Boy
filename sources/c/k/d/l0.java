package c.k.d;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f1210c;

    public l0(m0 m0Var, ArrayList arrayList, Map map) {
        this.f1209b = arrayList;
        this.f1210c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f1209b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f1209b.get(i);
            c.h.l.p.a(view, (String) this.f1210c.get(c.h.l.p.r(view)));
        }
    }
}
