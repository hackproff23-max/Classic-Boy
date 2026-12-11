package c.k.d;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1203e;
    public final /* synthetic */ ArrayList f;

    public j0(m0 m0Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f1200b = i;
        this.f1201c = arrayList;
        this.f1202d = arrayList2;
        this.f1203e = arrayList3;
        this.f = arrayList4;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f1200b; i++) {
            c.h.l.p.a((View) this.f1201c.get(i), (String) this.f1202d.get(i));
            c.h.l.p.a((View) this.f1203e.get(i), (String) this.f.get(i));
        }
    }
}
