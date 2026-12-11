package d.c.a.v0;

import android.content.DialogInterface;
import com.portableandroid.classicboy.controllers.mapping.GestureMapActivity;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f2726b;

    public m0(f1 f1Var) {
        this.f2726b = f1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        d.c.a.l0.n.c cVar = (d.c.a.l0.n.c) this.f2726b;
        if (cVar == null) {
            throw null;
        }
        if (i != -2) {
            if (i == -1) {
                GestureMapActivity gestureMapActivity = cVar.f2443b;
                int i2 = gestureMapActivity.H;
                if (i2 > 0 && i2 <= 16) {
                    gestureMapActivity.D.a(i2, cVar.a);
                }
            } else {
                cVar.f2443b.D.b(cVar.a);
            }
            GestureMapActivity gestureMapActivity2 = cVar.f2443b;
            gestureMapActivity2.B.b(gestureMapActivity2.z.k, gestureMapActivity2.D.a());
            GestureMapActivity.a(cVar.f2443b);
        }
    }
}
