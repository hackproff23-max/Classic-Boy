package c.b.k;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f451d;

    public e(AlertController alertController, View view, View view2) {
        this.f451d = alertController;
        this.f449b = view;
        this.f450c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.a(this.f451d.g, this.f449b, this.f450c);
    }
}
