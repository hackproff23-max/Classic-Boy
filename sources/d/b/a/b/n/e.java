package d.b.a.b.n;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class e<V extends View> extends CoordinatorLayout.c<V> {
    public f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2140c;

    public e() {
        this.f2139b = 0;
        this.f2140c = 0;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2139b = 0;
        this.f2140c = 0;
    }

    public boolean a(int i) {
        f fVar = this.a;
        if (fVar == null) {
            this.f2139b = i;
            return false;
        }
        if (!fVar.f || fVar.f2143d == i) {
            return false;
        }
        fVar.f2143d = i;
        fVar.a();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        b(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new f(v);
        }
        f fVar = this.a;
        fVar.f2141b = fVar.a.getTop();
        fVar.f2142c = fVar.a.getLeft();
        this.a.a();
        int i2 = this.f2139b;
        if (i2 != 0) {
            f fVar2 = this.a;
            if (fVar2.f && fVar2.f2143d != i2) {
                fVar2.f2143d = i2;
                fVar2.a();
            }
            this.f2139b = 0;
        }
        int i3 = this.f2140c;
        if (i3 == 0) {
            return true;
        }
        f fVar3 = this.a;
        if (fVar3.g && fVar3.f2144e != i3) {
            fVar3.f2144e = i3;
            fVar3.a();
        }
        this.f2140c = 0;
        return true;
    }

    public int b() {
        f fVar = this.a;
        if (fVar != null) {
            return fVar.f2143d;
        }
        return 0;
    }

    public void b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.b(v, i);
    }
}
