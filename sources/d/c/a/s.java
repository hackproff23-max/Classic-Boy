package d.c.a;

import com.portableandroid.classicboy.InputMenuActivity;
import d.c.a.v0.c1;

/* JADX INFO: loaded from: classes.dex */
public class s implements c1 {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputMenuActivity f2596b;

    public s(InputMenuActivity inputMenuActivity, String str) {
        this.f2596b = inputMenuActivity;
        this.a = str;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        InputMenuActivity inputMenuActivity = this.f2596b;
        inputMenuActivity.A.b("inputDeadzone%1$d", inputMenuActivity.C, 0);
        InputMenuActivity inputMenuActivity2 = this.f2596b;
        inputMenuActivity2.A.b("inputSensitivity%1$d", inputMenuActivity2.C, 100);
        this.f2596b.D.a(this.a);
        InputMenuActivity inputMenuActivity3 = this.f2596b;
        inputMenuActivity3.A.c(inputMenuActivity3.C, inputMenuActivity3.D.a());
        this.f2596b.k();
    }
}
