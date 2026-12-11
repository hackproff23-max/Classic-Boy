package c.b.k;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f447d;

    public c(AlertController alertController, View view, View view2) {
        this.f447d = alertController;
        this.f445b = view;
        this.f446c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.a(this.f447d.A, this.f445b, this.f446c);
    }
}
