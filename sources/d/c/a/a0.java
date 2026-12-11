package d.c.a;

import com.portableandroid.classicboy.MainMenuActivity;
import d.c.a.v0.e1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements e1 {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainMenuActivity f2335c;

    public a0(MainMenuActivity mainMenuActivity, int i, String str) {
        this.f2335c = mainMenuActivity;
        this.a = i;
        this.f2334b = str;
    }

    @Override // d.c.a.v0.e1
    public void a(File file, int i) {
        if (i >= 0) {
            if (file.isFile()) {
                this.f2335c.a(this.a, file.getParent(), file.getAbsolutePath());
            } else {
                MainMenuActivity.a(this.f2335c, file, this.f2334b, this.a);
            }
        }
    }
}
