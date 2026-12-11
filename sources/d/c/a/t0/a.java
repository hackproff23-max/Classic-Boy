package d.c.a.t0;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.l1;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2640e;
    public File f;
    public Drawable g;
    public float h;
    public boolean i;
    public Activity j;

    public a(UserPrefs userPrefs, int i, int i2) {
        if (userPrefs == null || i >= 10 || i < 0) {
            return;
        }
        Activity activity = userPrefs.a;
        this.j = activity;
        this.a = i;
        this.f2637b = i2;
        this.f2638c = i == 0 ? activity.getString(R.string.quick_save) : activity.getString(R.string.slot_title, new Object[]{Integer.valueOf(i)});
        File file = new File(userPrefs.f1848b);
        String str = userPrefs.J0 + "/" + c.h.e.b.a.b(file) + InstructionFileId.DOT + userPrefs.R0 + ".sta" + i;
        File file2 = new File(str);
        this.f = file2;
        if (!file2.exists() || !this.f.isFile()) {
            str = userPrefs.J0 + "/" + file.getName() + InstructionFileId.DOT + userPrefs.R0 + ".sta" + i;
            this.f = new File(str);
        }
        File file3 = new File(d.a.a.a.a.b(str, ".png"));
        l1 l1Var = null;
        if (this.f.exists() && file3.exists()) {
            l1 l1Var2 = new l1(this.j.getResources(), file3.getAbsolutePath());
            if (l1Var2.f2721b != null) {
                l1Var = l1Var2;
            }
        }
        this.h = 1.0f;
        if (l1Var == null) {
            Drawable drawableC = c.h.e.a.c(this.j, R.drawable.ic_screen_dummy);
            this.g = drawableC;
            drawableC.setAlpha(128);
            this.f2639d = this.j.getResources().getString(R.string.slot_empty);
            this.i = true;
            return;
        }
        this.g = l1Var.f2721b;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        int i3 = cVarS.b().i;
        int i4 = cVarS.b().j;
        int intrinsicWidth = this.g.getIntrinsicWidth();
        int intrinsicHeight = this.g.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float f = intrinsicWidth / intrinsicHeight;
            float f2 = i3 / i4;
            if (f != f2) {
                this.h = f2 / f;
            }
        }
        long jLastModified = this.f.lastModified();
        if (jLastModified != 0) {
            this.f2639d = SimpleDateFormat.getDateTimeInstance().format(new Date(jLastModified));
        }
        this.i = false;
    }
}
