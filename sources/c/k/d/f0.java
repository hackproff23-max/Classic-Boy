package c.k.d;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f1168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f1169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.e.a f1171e;
    public final /* synthetic */ View f;
    public final /* synthetic */ m0 g;
    public final /* synthetic */ Rect h;

    public f0(Fragment fragment, Fragment fragment2, boolean z, c.e.a aVar, View view, m0 m0Var, Rect rect) {
        this.f1168b = fragment;
        this.f1169c = fragment2;
        this.f1170d = z;
        this.f1171e = aVar;
        this.f = view;
        this.g = m0Var;
        this.h = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0.a(this.f1168b, this.f1169c, this.f1170d, (c.e.a<String, View>) this.f1171e, false);
        View view = this.f;
        if (view != null) {
            this.g.a(view, this.h);
        }
    }
}
