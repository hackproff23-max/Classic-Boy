package d.c.a;

import com.portableandroid.classicboy.MainMenuActivity;
import com.portableandroid.classicboy.R;
import d.c.a.v0.b1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class z implements b1 {
    public final /* synthetic */ d.c.a.v0.n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainMenuActivity f2793e;

    public class a implements d.c.a.v0.n.d {
        public a() {
        }

        @Override // d.c.a.v0.n.d
        public void a(String str, boolean z) {
            File file = new File(str);
            if (z) {
                MainMenuActivity mainMenuActivity = z.this.f2793e;
                MainMenuActivity.a(mainMenuActivity, file, mainMenuActivity.getString(R.string.pathSelectedGame_title), z.this.f2790b);
            } else {
                z zVar = z.this;
                zVar.f2793e.a(zVar.f2790b, file.getParent(), str);
            }
        }
    }

    public z(MainMenuActivity mainMenuActivity, d.c.a.v0.n nVar, int i, String str, String str2) {
        this.f2793e = mainMenuActivity;
        this.a = nVar;
        this.f2790b = i;
        this.f2791c = str;
        this.f2792d = str2;
    }

    @Override // d.c.a.v0.b1
    public void a(int i) {
        if (i == -1 && this.a.d()) {
            this.a.a(new a());
        } else {
            this.f2793e.a(this.f2790b, this.f2791c, this.f2792d);
        }
    }
}
