package d.c.a.v0;

import android.app.AlertDialog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements d.c.a.l0.m.a.InterfaceC0092a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f2714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f2715e;

    public k0(boolean z, ArrayList arrayList, g1 g1Var, AlertDialog alertDialog) {
        this.f2712b = z;
        this.f2713c = arrayList;
        this.f2714d = g1Var;
        this.f2715e = alertDialog;
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public void a(int[] iArr, float[] fArr, int i) {
        if (iArr == null || fArr == null) {
            return;
        }
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f2 = fArr[i3];
            if (f2 > f) {
                i2 = iArr[i3];
                f = f2;
            }
        }
        a(i2, f, i);
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public boolean a(int i, float f, int i2) {
        if (!this.f2712b || i < 0) {
            if (i == 0 || f <= 0.5f) {
                return true;
            }
            Iterator it = this.f2713c.iterator();
            while (it.hasNext()) {
                ((d.c.a.l0.m.a) it.next()).a();
            }
        } else {
            if (f != 0.0f) {
                return true;
            }
            Iterator it2 = this.f2713c.iterator();
            while (it2.hasNext()) {
                ((d.c.a.l0.m.a) it2.next()).a();
            }
        }
        this.f2714d.a(i, i2, -1);
        this.f2715e.dismiss();
        return true;
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public boolean a(int i, float f, int i2, int i3, int i4, int i5, int i6) {
        return true;
    }
}
