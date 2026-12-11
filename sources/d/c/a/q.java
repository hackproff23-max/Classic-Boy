package d.c.a;

import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;
import com.portableandroid.classicboy.R;
import d.c.a.v0.c1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class q implements c1 {
    public final /* synthetic */ File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameActivity f2573b;

    public q(GameActivity gameActivity, File file) {
        this.f2573b = gameActivity;
        this.a = file;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        d.c.a.v0.a0.a(this.f2573b, R.string.toast_overwritingFile, this.a.getName());
        if (this.f2573b.q.r()) {
            EmuFunctionJni.emuSaveFile(this.a.getAbsolutePath());
        } else {
            EmuFunctionJni.CB713E4B8D32A26B4091F426D41F9C602F(this.a.getAbsolutePath(), false);
        }
    }
}
