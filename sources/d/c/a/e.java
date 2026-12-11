package d.c.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.portableandroid.classicboy.CheatsActivity;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import d.c.a.v0.c1;
import d.c.a.v0.j1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class e implements j1 {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheatsActivity f2343b;

    public class a implements c1 {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            e.this.f2343b.b(this.a.getAbsolutePath(), false);
        }
    }

    public e(CheatsActivity cheatsActivity, String str) {
        this.f2343b = cheatsActivity;
        this.a = str;
    }

    @Override // d.c.a.v0.j1
    public void a(CharSequence charSequence, int i) {
        if (i == -1) {
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = this.a;
            }
            Log.d(EmuFunctionJni.LOG_TAG, "[cheatManualSave] file name: " + ((Object) charSequence));
            CheatsActivity cheatsActivity = this.f2343b;
            StringBuilder sbA = d.a.a.a.a.a(cheatsActivity.r.a((Context) cheatsActivity, "cheats", true), "/");
            sbA.append(charSequence.toString());
            File file = new File(sbA.toString());
            if (file.exists()) {
                d.b.a.a.b.l.o.a(this.f2343b, this.f2343b.getString(R.string.confirm_title), this.f2343b.getString(R.string.confirmOverwriteFile_message, new Object[]{charSequence}), new a(file));
            } else {
                this.f2343b.b(file.getAbsolutePath(), false);
            }
        }
    }
}
