package d.c.a;

import com.portableandroid.classicboy.InputMenuActivity;
import d.c.a.v0.g1;

/* JADX INFO: loaded from: classes.dex */
public class r implements g1 {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputMenuActivity f2593b;

    public r(InputMenuActivity inputMenuActivity, int i) {
        this.f2593b = inputMenuActivity;
        this.a = i;
    }

    @Override // d.c.a.v0.g1
    public void a(int i, int i2, int i3) {
        if (i3 == -2 || this.f2593b.E.contains(Integer.valueOf(i))) {
            return;
        }
        if (i3 == -1) {
            this.f2593b.D.a(i, this.a);
            InputMenuActivity inputMenuActivity = this.f2593b;
            inputMenuActivity.A.I.a(i2, inputMenuActivity.C);
            this.f2593b.A.E();
        } else {
            this.f2593b.D.b(this.a);
        }
        InputMenuActivity inputMenuActivity2 = this.f2593b;
        inputMenuActivity2.A.c(inputMenuActivity2.C, inputMenuActivity2.D.a());
        this.f2593b.k();
    }
}
