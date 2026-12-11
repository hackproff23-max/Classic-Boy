package d.c.a.v0;

import android.app.AlertDialog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements d.c.a.l0.m.a.InterfaceC0092a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f2704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f2705d;

    public i0(ArrayList arrayList, g1 g1Var, AlertDialog alertDialog) {
        this.f2703b = arrayList;
        this.f2704c = g1Var;
        this.f2705d = alertDialog;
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
        if (i == 0 || f <= 0.5f) {
            return true;
        }
        Iterator it = this.f2703b.iterator();
        while (it.hasNext()) {
            ((d.c.a.l0.m.a) it.next()).a();
        }
        this.f2704c.a(i, i2, -1);
        this.f2705d.dismiss();
        return true;
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public boolean a(int i, float f, int i2, int i3, int i4, int i5, int i6) {
        return true;
    }
}
