package d.c.a.l0;

import com.portableandroid.classicboy.controllers.InputMapActivity;
import d.c.a.v0.h1;
import d.c.a.v0.i1;

/* JADX INFO: loaded from: classes.dex */
public class h implements i1 {
    public final /* synthetic */ InputMapActivity a;

    public h(InputMapActivity inputMapActivity) {
        this.a = inputMapActivity;
    }

    @Override // d.c.a.v0.i1
    public /* synthetic */ void a(int i) {
        h1.a(this, i);
    }

    @Override // d.c.a.v0.i1
    public void a(Integer num, int i) {
        if (i == -1) {
            InputMapActivity inputMapActivity = this.a;
            inputMapActivity.E.b(inputMapActivity.C.k, inputMapActivity.G, num.intValue());
        }
    }
}
