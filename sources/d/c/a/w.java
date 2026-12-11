package d.c.a;

import com.portableandroid.classicboy.InputMenuActivity;
import d.c.a.v0.h1;
import d.c.a.v0.i1;

/* JADX INFO: loaded from: classes.dex */
public class w implements i1 {
    public final /* synthetic */ InputMenuActivity a;

    public w(InputMenuActivity inputMenuActivity) {
        this.a = inputMenuActivity;
    }

    @Override // d.c.a.v0.i1
    public /* synthetic */ void a(int i) {
        h1.a(this, i);
    }

    @Override // d.c.a.v0.i1
    public void a(Integer num, int i) {
        if (i == -1) {
            InputMenuActivity inputMenuActivity = this.a;
            inputMenuActivity.A.b("inputSensitivity%1$d", inputMenuActivity.C, num.intValue());
        }
    }
}
