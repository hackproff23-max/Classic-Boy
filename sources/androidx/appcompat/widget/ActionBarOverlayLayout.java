package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import c.b.f;
import c.b.k.x;
import c.b.p.g;
import c.b.p.i.m;
import c.b.q.c0;
import c.b.q.d0;
import c.b.q.d1;
import c.h.l.h;
import c.h.l.i;
import c.h.l.j;
import c.h.l.k;
import c.h.l.p;
import c.h.l.y;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements c0, j, h, i {
    public static final int[] G = {c.b.a.actionBarSize, R.attr.windowContentOverlay};
    public OverScroller A;
    public ViewPropertyAnimator B;
    public final AnimatorListenerAdapter C;
    public final Runnable D;
    public final Runnable E;
    public final k F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f93b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f94c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ContentFrameLayout f95d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContainer f96e;
    public d0 f;
    public Drawable g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public final Rect r;
    public final Rect s;
    public final Rect t;
    public final Rect u;
    public y v;
    public y w;
    public y x;
    public y y;
    public d z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = null;
            actionBarOverlayLayout.l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = null;
            actionBarOverlayLayout.l = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.h();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = actionBarOverlayLayout.f96e.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.C);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.h();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = actionBarOverlayLayout.f96e.animate().translationY(-ActionBarOverlayLayout.this.f96e.getHeight()).setListener(ActionBarOverlayLayout.this.C);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i, int i2) {
            super(i, i2);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94c = 0;
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        y yVar = y.f1092b;
        this.v = yVar;
        this.w = yVar;
        this.x = yVar;
        this.y = yVar;
        this.C = new a();
        this.D = new b();
        this.E = new c();
        a(context);
        this.F = new k();
    }

    @Override // c.b.q.c0
    public void a(int i) {
        i();
        if (i == 2) {
            this.f.m();
        } else if (i == 5) {
            this.f.o();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(G);
        this.f93b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.g = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.h = context.getApplicationInfo().targetSdkVersion < 19;
        this.A = new OverScroller(context);
    }

    @Override // c.b.q.c0
    public void a(Menu menu, m.a aVar) {
        i();
        this.f.a(menu, aVar);
    }

    @Override // c.h.l.h
    public void a(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // c.h.l.h
    public void a(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            int i6 = this.m + i2;
            this.m = i6;
            setActionBarHideOffset(i6);
        }
    }

    @Override // c.h.l.i
    public void a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 == 0) {
            int i6 = this.m + i2;
            this.m = i6;
            setActionBarHideOffset(i6);
        }
    }

    @Override // c.h.l.h
    public void a(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // c.h.l.h
    public void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // c.b.q.c0
    public boolean a() {
        i();
        return this.f.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final boolean a(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        e eVar = (e) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i2;
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (z2) {
            int i3 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i4 = rect.top;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i4;
                z5 = true;
            }
        }
        if (z4) {
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i6 = rect.right;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i6;
                z5 = true;
            }
        }
        if (z3) {
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i8;
                return true;
            }
        }
        return z5;
    }

    @Override // c.b.q.c0
    public boolean b() {
        i();
        return this.f.b();
    }

    @Override // c.h.l.h
    public boolean b(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // c.b.q.c0
    public boolean c() {
        i();
        return this.f.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // c.b.q.c0
    public boolean d() {
        i();
        return this.f.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.g == null || this.h) {
            return;
        }
        if (this.f96e.getVisibility() == 0) {
            translationY = (int) (this.f96e.getTranslationY() + this.f96e.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.g.setBounds(0, translationY, getWidth(), this.g.getIntrinsicHeight() + translationY);
        this.g.draw(canvas);
    }

    @Override // c.b.q.c0
    public void e() {
        i();
        this.f.e();
    }

    @Override // c.b.q.c0
    public boolean f() {
        i();
        return this.f.f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        i();
        boolean zA = a((View) this.f96e, rect, true, true, false, true);
        this.r.set(rect);
        d1.a(this, this.r, this.o);
        if (!this.s.equals(this.r)) {
            this.s.set(this.r);
            zA = true;
        }
        if (!this.p.equals(this.o)) {
            this.p.set(this.o);
            zA = true;
        }
        if (zA) {
            requestLayout();
        }
        return true;
    }

    @Override // c.b.q.c0
    public void g() {
        i();
        this.f.g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f96e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.F.a();
    }

    public CharSequence getTitle() {
        i();
        return this.f.getTitle();
    }

    public void h() {
        removeCallbacks(this.D);
        removeCallbacks(this.E);
        ViewPropertyAnimator viewPropertyAnimator = this.B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void i() {
        d0 wrapper;
        if (this.f95d == null) {
            this.f95d = (ContentFrameLayout) findViewById(f.action_bar_activity_content);
            this.f96e = (ActionBarContainer) findViewById(f.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(f.action_bar);
            if (callbackFindViewById instanceof d0) {
                wrapper = (d0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    StringBuilder sbA = d.a.a.a.a.a("Can't make a decor toolbar out of ");
                    sbA.append(callbackFindViewById.getClass().getSimpleName());
                    throw new IllegalStateException(sbA.toString());
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f = wrapper;
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        i();
        if (windowInsets == null) {
            throw null;
        }
        y yVar = new y(windowInsets);
        boolean zA = a((View) this.f96e, new Rect(yVar.b(), yVar.d(), yVar.c(), yVar.a()), true, true, false, true);
        this.o.setEmpty();
        p.a(this, this.v, this.o);
        Rect rect = this.o;
        y yVarA = yVar.a.a(rect.left, rect.top, rect.right, rect.bottom);
        this.v = yVarA;
        boolean z = true;
        if (!this.w.equals(yVarA)) {
            this.w = this.v;
            zA = true;
        }
        if (this.p.equals(this.o)) {
            z = zA;
        } else {
            this.p.set(this.o);
        }
        if (z) {
            requestLayout();
        }
        return yVar.a.a().a.c().a.b().g();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a(getContext());
        p.D(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        y.c aVar;
        y yVarA;
        i();
        measureChildWithMargins(this.f96e, i, 0, i2, 0);
        e eVar = (e) this.f96e.getLayoutParams();
        int iMax = Math.max(0, this.f96e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f96e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f96e.getMeasuredState());
        boolean z = (p.s(this) & 256) != 0;
        if (z) {
            measuredHeight = this.f93b;
            if (this.j && this.f96e.getTabContainer() != null) {
                measuredHeight += this.f93b;
            }
        } else {
            measuredHeight = this.f96e.getVisibility() != 8 ? this.f96e.getMeasuredHeight() : 0;
        }
        this.q.set(this.o);
        if (Build.VERSION.SDK_INT >= 21) {
            this.x = this.v;
        } else {
            this.t.set(this.r);
        }
        if (!this.i && !z) {
            Rect rect = this.q;
            rect.top += measuredHeight;
            rect.bottom += 0;
            if (Build.VERSION.SDK_INT >= 21) {
                yVarA = this.x.a.a(0, measuredHeight, 0, 0);
                this.x = yVarA;
            }
        } else if (Build.VERSION.SDK_INT >= 21) {
            c.h.f.b bVarA = c.h.f.b.a(this.x.b(), this.x.d() + measuredHeight, this.x.c(), this.x.a() + 0);
            y yVar = this.x;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                aVar = new y.b(yVar);
            } else {
                aVar = i3 >= 20 ? new y.a(yVar) : new y.c(yVar);
            }
            aVar.b(bVarA);
            yVarA = aVar.a();
            this.x = yVarA;
        } else {
            Rect rect2 = this.t;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        a((View) this.f95d, this.q, true, true, true, true);
        if (Build.VERSION.SDK_INT >= 21 && !this.y.equals(this.x)) {
            y yVar2 = this.x;
            this.y = yVar2;
            p.a(this.f95d, yVar2);
        } else if (Build.VERSION.SDK_INT < 21 && !this.u.equals(this.t)) {
            this.u.set(this.t);
            this.f95d.a(this.t);
        }
        measureChildWithMargins(this.f95d, i, 0, i2, 0);
        e eVar2 = (e) this.f95d.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f95d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f95d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f95d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.k || !z) {
            return false;
        }
        this.A.fling(0, 0, 0, (int) f2, 0, 0, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
        if (this.A.getFinalY() > this.f96e.getHeight()) {
            h();
            this.E.run();
        } else {
            h();
            this.D.run();
        }
        this.l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.m + i2;
        this.m = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedScrollAccepted(View view, View view2, int i) {
        x xVar;
        g gVar;
        this.F.a = i;
        this.m = getActionBarHideOffset();
        h();
        d dVar = this.z;
        if (dVar == null || (gVar = (xVar = (x) dVar).u) == null) {
            return;
        }
        gVar.a();
        xVar.u = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f96e.getVisibility() != 0) {
            return false;
        }
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onStopNestedScroll(View view) {
        if (this.k && !this.l) {
            if (this.m <= this.f96e.getHeight()) {
                h();
                postDelayed(this.D, 600L);
            } else {
                h();
                postDelayed(this.E, 600L);
            }
        }
        d dVar = this.z;
        if (dVar != null && ((x) dVar) == null) {
            throw null;
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        i();
        int i2 = this.n ^ i;
        this.n = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        d dVar = this.z;
        if (dVar != null) {
            ((x) dVar).p = !z2;
            if (z || !z2) {
                x xVar = (x) this.z;
                if (xVar.r) {
                    xVar.r = false;
                    xVar.h(true);
                }
            } else {
                x xVar2 = (x) dVar;
                if (!xVar2.r) {
                    xVar2.r = true;
                    xVar2.h(true);
                }
            }
        }
        if ((i2 & 256) == 0 || this.z == null) {
            return;
        }
        p.D(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f94c = i;
        d dVar = this.z;
        if (dVar != null) {
            ((x) dVar).o = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.f96e.setTranslationY(-Math.max(0, Math.min(i, this.f96e.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.z = dVar;
        if (getWindowToken() != null) {
            ((x) this.z).o = this.f94c;
            int i = this.n;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                p.D(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.j = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.k) {
            this.k = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        i();
        this.f.setIcon(i);
    }

    public void setIcon(Drawable drawable) {
        i();
        this.f.setIcon(drawable);
    }

    public void setLogo(int i) {
        i();
        this.f.b(i);
    }

    public void setOverlayMode(boolean z) {
        this.i = z;
        this.h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // c.b.q.c0
    public void setWindowCallback(Window.Callback callback) {
        i();
        this.f.setWindowCallback(callback);
    }

    @Override // c.b.q.c0
    public void setWindowTitle(CharSequence charSequence) {
        i();
        this.f.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
