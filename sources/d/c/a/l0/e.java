package d.c.a.l0;

import com.portableandroid.classicboy.controllers.InputMapActivity;
import d.c.a.v0.e1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class e implements e1 {
    public final /* synthetic */ InputMapActivity a;

    public e(InputMapActivity inputMapActivity) {
        this.a = inputMapActivity;
    }

    @Override // d.c.a.v0.e1
    public void a(File file, int i) {
        if (file == null || i < 0) {
            return;
        }
        InputMapActivity.a(this.a, file);
    }
}
