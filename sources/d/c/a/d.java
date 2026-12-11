package d.c.a;

import com.portableandroid.classicboy.CheatsActivity;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheatsActivity f2341b;

    public d(CheatsActivity cheatsActivity) {
        this.f2341b = cheatsActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2341b.getWindow().clearFlags(128);
    }
}
