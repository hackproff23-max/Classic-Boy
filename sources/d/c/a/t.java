package d.c.a;

import com.portableandroid.classicboy.InputMenuActivity;
import d.c.a.v0.e1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class t implements e1 {
    public final /* synthetic */ InputMenuActivity a;

    public t(InputMenuActivity inputMenuActivity) {
        this.a = inputMenuActivity;
    }

    @Override // d.c.a.v0.e1
    public void a(File file, int i) {
        if (file == null || i < 0) {
            return;
        }
        InputMenuActivity.a(this.a, file);
    }
}
