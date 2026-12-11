package d.c.a;

import com.portableandroid.classicboy.EmuMenuActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class g implements d.c.a.q0.e.a {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmuMenuActivity f2351d;

    public g(EmuMenuActivity emuMenuActivity, String str, boolean z, String str2) {
        this.f2351d = emuMenuActivity;
        this.a = str;
        this.f2349b = z;
        this.f2350c = str2;
    }

    public void a(boolean z, boolean z2, boolean z3, File file) throws Throwable {
        if (z && z3) {
            d.c.a.v0.g.b();
            this.f2351d.a(this.a, this.f2349b, false, false, this.f2350c);
        }
    }
}
