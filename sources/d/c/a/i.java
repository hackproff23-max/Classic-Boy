package d.c.a;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.portableandroid.classicboy.EmuMenuActivity;
import com.portableandroid.classicboy.settings.UserPrefs;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmuMenuActivity f2359b;

    public i(EmuMenuActivity emuMenuActivity) {
        this.f2359b = emuMenuActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        d.c.a.v0.g.b();
        ArrayList<String> arrayList = this.f2359b.H;
        if (arrayList != null) {
            try {
                String str = arrayList.get(i);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                File file = new File(str);
                if (file.exists() && file.isFile()) {
                    this.f2359b.z.d(str);
                    this.f2359b.z = new UserPrefs(this.f2359b, this.f2359b.y);
                    this.f2359b.l();
                }
            } catch (IndexOutOfBoundsException e2) {
                e2.printStackTrace();
            }
        }
    }
}
