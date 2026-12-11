package d.b.a.b.n;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import c.h.l.p;
import c.h.l.y;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends e<View> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2138e;
    public int f;
    public int g;

    public d() {
        this.f2137d = new Rect();
        this.f2138e = new Rect();
        this.f = 0;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2137d = new Rect();
        this.f2138e = new Rect();
        this.f = 0;
    }

    public final int a(View view) {
        int i;
        if (this.g == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).a;
            int iC = cVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) cVar).c() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iC > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = 1.0f + (iC / i);
            }
        }
        int i2 = this.g;
        return b.a.a.a.a.a((int) (f * i2), 0, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        y lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if (i5 != -1 && i5 != -2) {
            return false;
        }
        AppBarLayout appBarLayoutA = ((AppBarLayout.ScrollingViewBehavior) this).a(coordinatorLayout.a(view));
        if (appBarLayoutA == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (p.i(appBarLayoutA) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.a() + lastWindowInsets.d();
        }
        coordinatorLayout.a(view, i, i2, View.MeasureSpec.makeMeasureSpec((size + appBarLayoutA.getTotalScrollRange()) - appBarLayoutA.getMeasuredHeight(), i5 == -1 ? 1073741824 : RecyclerView.UNDEFINED_DURATION), i4);
        return true;
    }

    @Override // d.b.a.b.n.e
    public void b(CoordinatorLayout coordinatorLayout, View view, int i) {
        int bottom;
        AppBarLayout appBarLayoutA = ((AppBarLayout.ScrollingViewBehavior) this).a(coordinatorLayout.a(view));
        if (appBarLayoutA != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            Rect rect = this.f2137d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, appBarLayoutA.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((appBarLayoutA.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
            y lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && p.i(coordinatorLayout) && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
            Rect rect2 = this.f2138e;
            int i2 = fVar.f164c;
            int i3 = i2 == 0 ? 8388659 : i2;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (Build.VERSION.SDK_INT >= 17) {
                Gravity.apply(i3, measuredWidth, measuredHeight, rect, rect2, i);
            } else {
                Gravity.apply(i3, measuredWidth, measuredHeight, rect, rect2);
            }
            int iA = a(appBarLayoutA);
            view.layout(rect2.left, rect2.top - iA, rect2.right, rect2.bottom - iA);
            bottom = rect2.top - appBarLayoutA.getBottom();
        } else {
            coordinatorLayout.b(view, i);
            bottom = 0;
        }
        this.f = bottom;
    }
}
