package d.c.a;

import com.portableandroid.classicboy.InputMenuActivity;
import com.portableandroid.classicboy.R;
import d.c.a.v0.c1;
import d.c.a.v0.j1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class u implements j1 {
    public final /* synthetic */ InputMenuActivity a;

    public class a implements c1 {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            InputMenuActivity.b(u.this.a, this.a);
        }
    }

    public u(InputMenuActivity inputMenuActivity) {
        this.a = inputMenuActivity;
    }

    @Override // d.c.a.v0.j1
    public void a(CharSequence charSequence, int i) {
        if (i == -1) {
            String string = charSequence.toString();
            File file = new File(d.a.a.a.a.a(new StringBuilder(), this.a.A.N0, "/", string));
            if (file.exists()) {
                d.b.a.a.b.l.o.a(this.a, this.a.getString(R.string.confirm_title), this.a.getString(R.string.confirmOverwriteFile_message, new Object[]{string}), new a(file));
            } else {
                InputMenuActivity.b(this.a, file);
            }
        }
    }
}
