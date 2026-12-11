package d.c.a.l0;

import com.portableandroid.classicboy.controllers.InputMapActivity;
import d.c.a.v0.g1;

/* JADX INFO: loaded from: classes.dex */
public class c implements g1 {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputMapActivity f2415b;

    public c(InputMapActivity inputMapActivity, int i) {
        this.f2415b = inputMapActivity;
        this.a = i;
    }

    @Override // d.c.a.v0.g1
    public void a(int i, int i2, int i3) {
        if (i3 == -2 || this.f2415b.I.contains(Integer.valueOf(i))) {
            return;
        }
        if (i3 == -1) {
            this.f2415b.H.a(i, this.a);
            InputMapActivity inputMapActivity = this.f2415b;
            inputMapActivity.E.I.a(i2, inputMapActivity.G);
            this.f2415b.E.E();
        } else {
            this.f2415b.H.b(this.a);
        }
        InputMapActivity inputMapActivity2 = this.f2415b;
        inputMapActivity2.E.a(inputMapActivity2.C.k, inputMapActivity2.G, inputMapActivity2.H.a());
        this.f2415b.k();
    }
}
