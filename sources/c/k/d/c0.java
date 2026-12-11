package c.k.d;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1160b;

    public c0(ArrayList arrayList) {
        this.f1160b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0.a((ArrayList<View>) this.f1160b, 4);
    }
}
