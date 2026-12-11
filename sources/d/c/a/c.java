package d.c.a;

import com.portableandroid.classicboy.CheatsActivity;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheatsActivity f2338b;

    public c(CheatsActivity cheatsActivity) {
        this.f2338b = cheatsActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2338b.getWindow().setFlags(128, 128);
    }
}
