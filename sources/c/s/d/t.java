package c.s.d;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public final RecyclerView.o a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1437b = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1438c = new Rect();

    public /* synthetic */ t(RecyclerView.o oVar, r rVar) {
        this.a = oVar;
    }

    public static t a(RecyclerView.o oVar, int i) {
        if (i == 0) {
            return new r(oVar);
        }
        if (i == 1) {
            return new s(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int a();

    public abstract int a(View view);

    public abstract void a(int i);

    public abstract int b();

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d();

    public abstract int d(View view);

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public int h() {
        if (Integer.MIN_VALUE == this.f1437b) {
            return 0;
        }
        return g() - this.f1437b;
    }
}
