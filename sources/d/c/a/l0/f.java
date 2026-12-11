package d.c.a.l0;

import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.controllers.InputMapActivity;
import d.b.a.a.b.l.o;
import d.c.a.v0.c1;
import d.c.a.v0.j1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class f implements j1 {
    public final /* synthetic */ InputMapActivity a;

    public class a implements c1 {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            InputMapActivity.b(f.this.a, this.a);
        }
    }

    public f(InputMapActivity inputMapActivity) {
        this.a = inputMapActivity;
    }

    @Override // d.c.a.v0.j1
    public void a(CharSequence charSequence, int i) {
        if (i == -1) {
            String string = charSequence.toString();
            File file = new File(d.a.a.a.a.a(new StringBuilder(), this.a.E.M0, "/", string));
            if (file.exists()) {
                o.a(this.a, this.a.getString(R.string.confirm_title), this.a.getString(R.string.confirmOverwriteFile_message, new Object[]{string}), new a(file));
            } else {
                InputMapActivity.b(this.a, file);
            }
        }
    }
}
