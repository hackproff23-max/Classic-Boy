package d.b.a.b.n;

import android.view.View;
import c.h.l.p;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2144e;
    public boolean f = true;
    public boolean g = true;

    public f(View view) {
        this.a = view;
    }

    public void a() {
        View view = this.a;
        p.e(view, this.f2143d - (view.getTop() - this.f2141b));
        View view2 = this.a;
        p.d(view2, this.f2144e - (view2.getLeft() - this.f2142c));
    }
}
