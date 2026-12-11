package d.c.a.l0;

import com.portableandroid.classicboy.controllers.InputMapActivity;
import d.c.a.v0.c1;

/* JADX INFO: loaded from: classes.dex */
public class d implements c1 {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputMapActivity f2416b;

    public d(InputMapActivity inputMapActivity, String str) {
        this.f2416b = inputMapActivity;
        this.a = str;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        InputMapActivity inputMapActivity = this.f2416b;
        inputMapActivity.E.a(inputMapActivity.C.k, inputMapActivity.G, 0);
        InputMapActivity inputMapActivity2 = this.f2416b;
        inputMapActivity2.E.b(inputMapActivity2.C.k, inputMapActivity2.G, 100);
        this.f2416b.H.a(this.a);
        InputMapActivity inputMapActivity3 = this.f2416b;
        inputMapActivity3.E.a(inputMapActivity3.C.k, inputMapActivity3.G, inputMapActivity3.H.a());
        this.f2416b.k();
    }
}
