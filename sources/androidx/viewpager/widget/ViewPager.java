package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import c.h.l.p;
import c.h.l.y;
import c.k.d.r;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] b0 = {R.attr.layout_gravity};
    public static final Comparator<f> c0 = new a();
    public static final Interpolator d0 = new b();
    public static final m e0 = new m();
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public int H;
    public VelocityTracker I;
    public int J;
    public int K;
    public int L;
    public int M;
    public EdgeEffect N;
    public EdgeEffect O;
    public boolean P;
    public boolean Q;
    public int R;
    public j S;
    public j T;
    public List<i> U;
    public ArrayList<View> V;
    public final Runnable W;
    public int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<f> f418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f420e;
    public c.y.a.a f;
    public int g;
    public int h;
    public Parcelable i;
    public ClassLoader j;
    public Scroller k;
    public boolean l;
    public k m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public float r;
    public float s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public static class a implements Comparator<f> {
        @Override // java.util.Comparator
        public int compare(f fVar, f fVar2) {
            return fVar.f423b - fVar2.f423b;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager viewPager = ViewPager.this;
            viewPager.e(viewPager.g);
        }
    }

    public class d implements c.h.l.l {
        public final Rect a = new Rect();

        public d() {
        }

        @Override // c.h.l.l
        public y a(View view, y yVar) {
            y yVarB = p.b(view, yVar);
            if (yVarB.f()) {
                return yVarB;
            }
            Rect rect = this.a;
            rect.left = yVarB.b();
            rect.top = yVarB.d();
            rect.right = yVarB.c();
            rect.bottom = yVarB.a();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                y yVarA = p.a(ViewPager.this.getChildAt(i), yVarB);
                rect.left = Math.min(yVarA.b(), rect.left);
                rect.top = Math.min(yVarA.d(), rect.top);
                rect.right = Math.min(yVarA.c(), rect.right);
                rect.bottom = Math.min(yVarA.a(), rect.bottom);
            }
            return yVarB.a(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    public static class f {
        public Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f426e;
    }

    public static class g extends ViewGroup.LayoutParams {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f430e;
        public int f;

        public g() {
            super(-1, -1);
            this.f428c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f428c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.b0);
            this.f427b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class h extends c.h.l.a {
        public h() {
        }

        @Override // c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
            bVar.a.setClassName(ViewPager.class.getName());
            c.y.a.a aVar = ViewPager.this.f;
            bVar.a.setScrollable(aVar != null && aVar.a() > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.a.addAction(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.a.addAction(ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
            }
        }

        @Override // c.h.l.a
        public boolean a(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.a(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.g - 1;
            } else {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.g + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }

        @Override // c.h.l.a
        public void b(View view, AccessibilityEvent accessibilityEvent) {
            c.y.a.a aVar;
            this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            c.y.a.a aVar2 = ViewPager.this.f;
            accessibilityEvent.setScrollable(aVar2 != null && aVar2.a() > 1);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.a());
            accessibilityEvent.setFromIndex(ViewPager.this.g);
            accessibilityEvent.setToIndex(ViewPager.this.g);
        }
    }

    public interface i {
        void a(ViewPager viewPager, c.y.a.a aVar, c.y.a.a aVar2);
    }

    public interface j {
        void a(int i);

        void a(int i, float f, int i2);

        void b(int i);
    }

    public class k extends DataSetObserver {
        public k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.a();
        }
    }

    public static class l extends c.j.a.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Parcelable f433e;
        public ClassLoader f;

        public static class a implements Parcelable.ClassLoaderCreator<l> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new l[i];
            }
        }

        public l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? l.class.getClassLoader() : classLoader;
            this.f432d = parcel.readInt();
            this.f433e = parcel.readParcelable(classLoader);
            this.f = classLoader;
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a("FragmentPager.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" position=");
            sbA.append(this.f432d);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            parcel.writeInt(this.f432d);
            parcel.writeParcelable(this.f433e, i);
        }
    }

    public static class m implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z = gVar.a;
            if (z != gVar2.a) {
                return z ? 1 : -1;
            }
            return gVar.f430e - gVar2.f430e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f418c = new ArrayList<>();
        this.f419d = new f();
        this.f420e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.P = true;
        this.W = new c();
        this.a0 = 0;
        c();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f418c = new ArrayList<>();
        this.f419d = new f();
        this.f420e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.P = true;
        this.W = new c();
        this.a0 = 0;
        c();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.v != z) {
            this.v = z;
        }
    }

    public final Rect a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public f a(int i2, int i3) {
        Fragment fragmentB;
        Fragment.e eVar;
        f fVar = new f();
        fVar.f423b = i2;
        c.k.d.y yVar = (c.k.d.y) this.f;
        if (yVar.f.size() <= i2 || (fragmentB = yVar.f.get(i2)) == null) {
            if (yVar.f1248d == null) {
                r rVar = yVar.f1246b;
                if (rVar == null) {
                    throw null;
                }
                yVar.f1248d = new c.k.d.a(rVar);
            }
            fragmentB = yVar.b(i2);
            if (yVar.f1249e.size() > i2 && (eVar = yVar.f1249e.get(i2)) != null) {
                if (fragmentB.s != null) {
                    throw new IllegalStateException("Fragment already added");
                }
                Bundle bundle = eVar.f196b;
                if (bundle == null) {
                    bundle = null;
                }
                fragmentB.f188c = bundle;
            }
            while (yVar.f.size() <= i2) {
                yVar.f.add(null);
            }
            fragmentB.b(false);
            if (yVar.f1247c == 0) {
                fragmentB.d(false);
            }
            yVar.f.set(i2, fragmentB);
            yVar.f1248d.a(getId(), fragmentB, null, 1);
            if (yVar.f1247c == 1) {
                yVar.f1248d.a(fragmentB, c.n.f.b.STARTED);
            }
        }
        fVar.a = fragmentB;
        if (this.f == null) {
            throw null;
        }
        fVar.f425d = 1.0f;
        if (i3 < 0 || i3 >= this.f418c.size()) {
            this.f418c.add(fVar);
        } else {
            this.f418c.add(i3, fVar);
        }
        return fVar;
    }

    public f a(View view) {
        for (int i2 = 0; i2 < this.f418c.size(); i2++) {
            f fVar = this.f418c.get(i2);
            c.y.a.a aVar = this.f;
            Object obj = fVar.a;
            if (((c.k.d.y) aVar) == null) {
                throw null;
            }
            if (((Fragment) obj).H == view) {
                return fVar;
            }
        }
        return null;
    }

    public void a() {
        int iA = this.f.a();
        this.f417b = iA;
        boolean z = this.f418c.size() < (this.x * 2) + 1 && this.f418c.size() < iA;
        int i2 = this.g;
        for (int i3 = 0; i3 < this.f418c.size(); i3++) {
            f fVar = this.f418c.get(i3);
            c.y.a.a aVar = this.f;
            Object obj = fVar.a;
            if (aVar == null) {
                throw null;
            }
        }
        Collections.sort(this.f418c, c0);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                g gVar = (g) getChildAt(i4).getLayoutParams();
                if (!gVar.a) {
                    gVar.f428c = 0.0f;
                }
            }
            a(i2, false, true, 0);
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void a(int i2, float f2, int i3) {
        int iMax;
        int width;
        int left;
        if (this.R > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.a) {
                    int i5 = gVar.f427b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = iMax;
                    width = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j jVar = this.S;
        if (jVar != null) {
            jVar.a(i2, f2, i3);
        }
        j jVar2 = this.T;
        if (jVar2 != null) {
            jVar2.a(i2, f2, i3);
        }
        this.Q = true;
    }

    public final void a(int i2, int i3, int i4, int i5) {
        int iMin;
        if (i3 <= 0 || this.f418c.isEmpty()) {
            f fVarC = c(this.g);
            iMin = (int) ((fVarC != null ? Math.min(fVarC.f426e, this.s) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                a(false);
            }
        } else if (!this.k.isFinished()) {
            this.k.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4));
        }
        scrollTo(iMin, getScrollY());
    }

    public final void a(int i2, boolean z, int i3, boolean z2) {
        int iMax;
        int scrollX;
        int iAbs;
        f fVarC = c(i2);
        if (fVarC != null) {
            iMax = (int) (Math.max(this.r, Math.min(fVarC.f426e, this.s)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z) {
            if (z2) {
                j jVar = this.S;
                if (jVar != null) {
                    jVar.b(i2);
                }
                j jVar2 = this.T;
                if (jVar2 != null) {
                    jVar2.b(i2);
                }
            }
            a(false);
            scrollTo(iMax, 0);
            d(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.k;
            if ((scroller == null || scroller.isFinished()) ? false : true) {
                scrollX = this.l ? this.k.getCurrX() : this.k.getStartX();
                this.k.abortAnimation();
                setScrollingCacheEnabled(false);
            } else {
                scrollX = getScrollX();
            }
            int i4 = scrollX;
            int scrollY = getScrollY();
            int i5 = iMax - i4;
            int i6 = 0 - scrollY;
            if (i5 == 0 && i6 == 0) {
                a(false);
                e(this.g);
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i7 = clientWidth / 2;
                float f2 = clientWidth;
                float f3 = i7;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i5) * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
                int iAbs2 = Math.abs(i3);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    if (this.f == null) {
                        throw null;
                    }
                    iAbs = (int) (((Math.abs(i5) / ((f2 * 1.0f) + this.n)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.l = false;
                this.k.startScroll(i4, scrollY, i5, i6, iMin);
                p.C(this);
            }
        }
        if (z2) {
            j jVar3 = this.S;
            if (jVar3 != null) {
                jVar3.b(i2);
            }
            j jVar4 = this.T;
            if (jVar4 != null) {
                jVar4.b(i2);
            }
        }
    }

    public void a(int i2, boolean z, boolean z2, int i3) {
        c.y.a.a aVar = this.f;
        if (aVar == null || aVar.a() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.g == i2 && this.f418c.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= this.f.a()) {
            i2 = this.f.a() - 1;
        }
        int i4 = this.x;
        int i5 = this.g;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < this.f418c.size(); i6++) {
                this.f418c.get(i6).f424c = true;
            }
        }
        boolean z3 = this.g != i2;
        if (!this.P) {
            e(i2);
            a(i2, z, i3, z3);
        } else {
            this.g = i2;
            if (z3) {
                b(i2);
            }
            requestLayout();
        }
    }

    public final void a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i2);
            this.H = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void a(boolean z) {
        boolean z2 = this.a0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.k.isFinished()) {
                this.k.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.k.getCurrX();
                int currY = this.k.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        d(currX);
                    }
                }
            }
        }
        this.w = false;
        for (int i2 = 0; i2 < this.f418c.size(); i2++) {
            f fVar = this.f418c.get(i2);
            if (fVar.f424c) {
                fVar.f424c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                p.a(this, this.W);
            } else {
                this.W.run();
            }
        }
    }

    public final boolean a(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.D - f2;
        this.D = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.r * clientWidth;
        float f5 = this.s * clientWidth;
        boolean z3 = false;
        f fVar = this.f418c.get(0);
        ArrayList<f> arrayList = this.f418c;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f423b != 0) {
            f4 = fVar.f426e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (fVar2.f423b != this.f.a() - 1) {
            f5 = fVar2.f426e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.N.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.O.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.D = (scrollX - i2) + this.D;
        scrollTo(i2, getScrollY());
        d(i2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    public boolean a(int i2) {
        boolean zE;
        boolean z;
        View viewFindFocus = findFocus();
        boolean zD = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                StringBuilder sbA = d.a.a.a.a.a("arrowScroll tried to find focus based on non-child current focused view ");
                sbA.append(sb.toString());
                Log.e("ViewPager", sbA.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i2);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i2 == 17 || i2 == 1) {
                zD = d();
            } else if (i2 == 66 || i2 == 2) {
                zD = e();
            }
        } else if (i2 == 17) {
            int i3 = a(this.f420e, viewFindNextFocus).left;
            int i4 = a(this.f420e, viewFindFocus).left;
            if (viewFindFocus == null || i3 < i4) {
                zE = viewFindNextFocus.requestFocus();
            } else {
                zE = d();
            }
            zD = zE;
        } else if (i2 == 66) {
            int i5 = a(this.f420e, viewFindNextFocus).left;
            int i6 = a(this.f420e, viewFindFocus).left;
            if (viewFindFocus == null || i5 > i6) {
                zE = viewFindNextFocus.requestFocus();
            } else {
                zE = e();
            }
            zD = zE;
        }
        if (zD) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return zD;
    }

    public boolean a(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && a(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        f fVarA;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (fVarA = a(childAt)) != null && fVarA.f423b == this.g) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f fVarA;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarA = a(childAt)) != null && fVarA.f423b == this.g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new g();
        }
        g gVar = (g) layoutParams;
        boolean z = gVar.a | (view.getClass().getAnnotation(e.class) != null);
        gVar.a = z;
        if (!this.u) {
            super.addView(view, i2, layoutParams);
        } else {
            if (z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f429d = true;
            addViewInLayout(view, i2, layoutParams);
        }
    }

    public final f b() {
        int i2;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.n / clientWidth : 0.0f;
        f fVar = null;
        float f4 = 0.0f;
        int i3 = -1;
        int i4 = 0;
        boolean z = true;
        while (i4 < this.f418c.size()) {
            f fVar2 = this.f418c.get(i4);
            if (!z && fVar2.f423b != (i2 = i3 + 1)) {
                fVar2 = this.f419d;
                fVar2.f426e = f2 + f4 + f3;
                fVar2.f423b = i2;
                if (this.f == null) {
                    throw null;
                }
                fVar2.f425d = 1.0f;
                i4--;
            }
            f2 = fVar2.f426e;
            float f5 = fVar2.f425d + f2 + f3;
            if (!z && scrollX < f2) {
                return fVar;
            }
            if (scrollX < f5 || i4 == this.f418c.size() - 1) {
                return fVar2;
            }
            i3 = fVar2.f423b;
            f4 = fVar2.f425d;
            i4++;
            fVar = fVar2;
            z = false;
        }
        return fVar;
    }

    public final void b(int i2) {
        j jVar = this.S;
        if (jVar != null) {
            jVar.b(i2);
        }
        j jVar2 = this.T;
        if (jVar2 != null) {
            jVar2.b(i2);
        }
    }

    public final void b(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public f c(int i2) {
        for (int i3 = 0; i3 < this.f418c.size(); i3++) {
            f fVar = this.f418c.get(i3);
            if (fVar.f423b == i2) {
                return fVar;
            }
        }
        return null;
    }

    public void c() {
        setWillNotDraw(false);
        setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        setFocusable(true);
        Context context = getContext();
        this.k = new Scroller(context, d0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f2);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.N = new EdgeEffect(context);
        this.O = new EdgeEffect(context);
        this.L = (int) (25.0f * f2);
        this.M = (int) (2.0f * f2);
        this.A = (int) (f2 * 16.0f);
        p.a(this, new h());
        if (getImportantForAccessibility() == 0) {
            p.h(this, 1);
        }
        p.a(this, new d());
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.f == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i2 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.r));
        }
        return i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.s));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.l = true;
        if (this.k.isFinished() || !this.k.computeScrollOffset()) {
            a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.k.getCurrX();
        int currY = this.k.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!d(currX)) {
                this.k.abortAnimation();
                scrollTo(0, currY);
            }
        }
        p.C(this);
    }

    public boolean d() {
        int i2 = this.g;
        if (i2 <= 0) {
            return false;
        }
        this.w = false;
        a(i2 - 1, true, false, 0);
        return true;
    }

    public final boolean d(int i2) {
        if (this.f418c.size() == 0) {
            if (this.P) {
                return false;
            }
            this.Q = false;
            a(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarB = b();
        int clientWidth = getClientWidth();
        int i3 = this.n;
        int i4 = clientWidth + i3;
        float f2 = clientWidth;
        int i5 = fVarB.f423b;
        float f3 = ((i2 / f2) - fVarB.f426e) / (fVarB.f425d + (i3 / f2));
        this.Q = false;
        a(i5, f3, (int) (i4 * f3));
        if (this.Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zD;
        int i2;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zD = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode != 61) {
                            zD = false;
                        } else if (keyEvent.hasNoModifiers()) {
                            zD = a(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            zD = a(1);
                        } else {
                            zD = false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zD = e();
                    } else {
                        i2 = 66;
                        zD = a(i2);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zD = d();
                } else {
                    i2 = 17;
                    zD = a(i2);
                }
            }
            if (!zD) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarA;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarA = a(childAt)) != null && fVarA.f423b == this.g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        c.y.a.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f) != null && aVar.a() > 1)) {
            if (!this.N.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.r * width);
                this.N.setSize(height, width);
                zDraw = false | this.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.O.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.s + 1.0f)) * width2);
                this.O.setSize(height2, width2);
                zDraw |= this.O.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.N.finish();
            this.O.finish();
        }
        if (zDraw) {
            p.C(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.o;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX WARN: Code duplicated, block: B:207:0x02f5 A[PHI: r5
      0x02f5: PHI (r5v1 int) = (r5v0 int), (r5v10 int) binds: [B:29:0x006b, B:179:0x029b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7 A[PHI: r5 r7 r15
      0x00d7: PHI (r5v41 int) = (r5v6 int), (r5v40 int), (r5v45 int) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r7v20 int) = (r7v19 int), (r7v8 int), (r7v24 int) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r15v4 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0 A[PHI: r5 r7 r15
      0x00e0: PHI (r5v44 int) = (r5v6 int), (r5v40 int), (r5v45 int) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r7v23 int) = (r7v19 int), (r7v8 int), (r7v24 int) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r15v7 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:59:0x00d5, B:56:0x00c7, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x015c A[PHI: r3 r11
      0x015c: PHI (r3v30 float) = (r3v28 float), (r3v29 float), (r3v27 float) binds: [B:94:0x015a, B:91:0x0148, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r11v22 int) = (r11v20 int), (r11v21 int), (r11v19 int) binds: [B:94:0x015a, B:91:0x0148, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[PHI: r3 r11
      0x0165: PHI (r3v32 float) = (r3v28 float), (r3v29 float), (r3v27 float) binds: [B:94:0x015a, B:91:0x0148, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0165: PHI (r11v24 int) = (r11v20 int), (r11v21 int), (r11v19 int) binds: [B:94:0x015a, B:91:0x0148, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    public void e(int i2) {
        f fVarC;
        String hexString;
        f fVarA;
        f fVarA2;
        f fVarA3;
        int i3;
        int i4;
        f fVar;
        f fVar2;
        f fVar3;
        int i5 = this.g;
        if (i5 != i2) {
            fVarC = c(i5);
            this.g = i2;
        } else {
            fVarC = null;
        }
        if (this.f == null || this.w || getWindowToken() == null) {
            return;
        }
        this.f.b(this);
        int i6 = this.x;
        int i7 = 0;
        int iMax = Math.max(0, this.g - i6);
        int iA = this.f.a();
        int iMin = Math.min(iA - 1, this.g + i6);
        if (iA != this.f417b) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sbA = d.a.a.a.a.a("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            sbA.append(this.f417b);
            sbA.append(", found: ");
            sbA.append(iA);
            sbA.append(" Pager id: ");
            sbA.append(hexString);
            sbA.append(" Pager class: ");
            sbA.append(ViewPager.class);
            sbA.append(" Problematic adapter: ");
            sbA.append(this.f.getClass());
            throw new IllegalStateException(sbA.toString());
        }
        int i8 = 0;
        while (true) {
            if (i8 < this.f418c.size()) {
                fVarA = this.f418c.get(i8);
                int i9 = fVarA.f423b;
                int i10 = this.g;
                if (i9 >= i10) {
                    if (i9 != i10) {
                        break;
                    } else {
                        break;
                    }
                }
                i8++;
            }
            fVarA = null;
            break;
        }
        if (fVarA == null && iA > 0) {
            fVarA = a(this.g, i8);
        }
        if (fVarA == null) {
            fVarA2 = null;
        } else {
            int i11 = i8 - 1;
            f fVar4 = i11 >= 0 ? this.f418c.get(i11) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVarA.f425d) + (getPaddingLeft() / clientWidth);
            float f2 = 0.0f;
            for (int i12 = this.g - 1; i12 >= 0; i12--) {
                if (f2 < paddingLeft || i12 >= iMax) {
                    if (fVar4 == null || i12 != fVar4.f423b) {
                        f2 += a(i12, i11 + 1).f425d;
                        i8++;
                        if (i11 >= 0) {
                            fVar3 = this.f418c.get(i11);
                        } else {
                            fVar3 = null;
                        }
                    } else {
                        f2 += fVar4.f425d;
                        i11--;
                        if (i11 >= 0) {
                            fVar3 = this.f418c.get(i11);
                        } else {
                            fVar3 = null;
                        }
                    }
                    fVar4 = fVar3;
                } else {
                    if (fVar4 == null) {
                        break;
                    }
                    if (i12 == fVar4.f423b && !fVar4.f424c) {
                        this.f418c.remove(i11);
                        this.f.a(this, i12, fVar4.a);
                        i11--;
                        i8--;
                        if (i11 >= 0) {
                            fVar3 = this.f418c.get(i11);
                        } else {
                            fVar3 = null;
                        }
                        fVar4 = fVar3;
                    }
                }
            }
            float f3 = fVarA.f425d;
            int i13 = i8 + 1;
            if (f3 < 2.0f) {
                f fVar5 = i13 < this.f418c.size() ? this.f418c.get(i13) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i14 = i13;
                for (int i15 = this.g + 1; i15 < iA; i15++) {
                    if (f3 >= paddingRight && i15 > iMin) {
                        if (fVar5 == null) {
                            break;
                        }
                        if (i15 == fVar5.f423b && !fVar5.f424c) {
                            this.f418c.remove(i14);
                            this.f.a(this, i15, fVar5.a);
                            if (i14 < this.f418c.size()) {
                                fVar5 = this.f418c.get(i14);
                            } else {
                                fVar5 = null;
                            }
                        }
                    } else if (fVar5 == null || i15 != fVar5.f423b) {
                        f fVarA4 = a(i15, i14);
                        i14++;
                        f3 += fVarA4.f425d;
                        if (i14 < this.f418c.size()) {
                            fVar5 = this.f418c.get(i14);
                        } else {
                            fVar5 = null;
                        }
                    } else {
                        f3 += fVar5.f425d;
                        i14++;
                        if (i14 < this.f418c.size()) {
                            fVar5 = this.f418c.get(i14);
                        } else {
                            fVar5 = null;
                        }
                    }
                }
            }
            int iA2 = this.f.a();
            int clientWidth2 = getClientWidth();
            float f4 = clientWidth2 > 0 ? this.n / clientWidth2 : 0.0f;
            if (fVarC != null) {
                int i16 = fVarC.f423b;
                int i17 = fVarA.f423b;
                if (i16 < i17) {
                    float f5 = fVarC.f426e + fVarC.f425d + f4;
                    int i18 = 0;
                    while (true) {
                        i16++;
                        if (i16 > fVarA.f423b || i18 >= this.f418c.size()) {
                            break;
                        }
                        while (true) {
                            fVar2 = this.f418c.get(i18);
                            if (i16 <= fVar2.f423b || i18 >= this.f418c.size() - 1) {
                                break;
                            } else {
                                i18++;
                            }
                        }
                        while (i16 < fVar2.f423b) {
                            if (this.f == null) {
                                throw null;
                            }
                            f5 += 1.0f + f4;
                            i16++;
                        }
                        fVar2.f426e = f5;
                        f5 += fVar2.f425d + f4;
                    }
                } else if (i16 > i17) {
                    int size = this.f418c.size() - 1;
                    float f6 = fVarC.f426e;
                    while (true) {
                        i16--;
                        if (i16 < fVarA.f423b || size < 0) {
                            break;
                        }
                        while (true) {
                            fVar = this.f418c.get(size);
                            if (i16 >= fVar.f423b || size <= 0) {
                                break;
                            } else {
                                size--;
                            }
                        }
                        while (i16 > fVar.f423b) {
                            if (this.f == null) {
                                throw null;
                            }
                            f6 -= 1.0f + f4;
                            i16--;
                        }
                        f6 -= fVar.f425d + f4;
                        fVar.f426e = f6;
                    }
                }
            }
            int size2 = this.f418c.size();
            float f7 = fVarA.f426e;
            int i19 = fVarA.f423b;
            int i20 = i19 - 1;
            this.r = i19 == 0 ? f7 : -3.4028235E38f;
            int i21 = iA2 - 1;
            this.s = fVarA.f423b == i21 ? (fVarA.f426e + fVarA.f425d) - 1.0f : Float.MAX_VALUE;
            int i22 = i8 - 1;
            while (i22 >= 0) {
                f fVar6 = this.f418c.get(i22);
                while (true) {
                    i4 = fVar6.f423b;
                    if (i20 > i4) {
                        i20--;
                        if (this.f == null) {
                            throw null;
                        }
                        f7 -= 1.0f + f4;
                    }
                }
                f7 -= fVar6.f425d + f4;
                fVar6.f426e = f7;
                if (i4 == 0) {
                    this.r = f7;
                }
                i22--;
                i20--;
            }
            float f8 = fVarA.f426e + fVarA.f425d + f4;
            int i23 = fVarA.f423b + 1;
            while (i13 < size2) {
                f fVar7 = this.f418c.get(i13);
                while (true) {
                    i3 = fVar7.f423b;
                    if (i23 < i3) {
                        i23++;
                        if (this.f == null) {
                            throw null;
                        }
                        f8 += 1.0f + f4;
                    }
                }
                if (i3 == i21) {
                    this.s = (fVar7.f425d + f8) - 1.0f;
                }
                fVar7.f426e = f8;
                f8 += fVar7.f425d + f4;
                i13++;
                i23++;
            }
            c.y.a.a aVar = this.f;
            Object obj = fVarA.a;
            c.k.d.y yVar = (c.k.d.y) aVar;
            if (yVar == null) {
                throw null;
            }
            Fragment fragment = (Fragment) obj;
            Fragment fragment2 = yVar.g;
            i7 = 0;
            if (fragment != fragment2) {
                if (fragment2 != null) {
                    fragment2.b(false);
                    if (yVar.f1247c == 1) {
                        if (yVar.f1248d == null) {
                            r rVar = yVar.f1246b;
                            if (rVar == null) {
                                throw null;
                            }
                            yVar.f1248d = new c.k.d.a(rVar);
                        }
                        yVar.f1248d.a(yVar.g, c.n.f.b.STARTED);
                    } else {
                        yVar.g.d(false);
                    }
                    i7 = 0;
                }
                fragment.b(true);
                if (yVar.f1247c == 1) {
                    if (yVar.f1248d == null) {
                        r rVar2 = yVar.f1246b;
                        if (rVar2 == null) {
                            throw null;
                        }
                        yVar.f1248d = new c.k.d.a(rVar2);
                    }
                    fVarA2 = null;
                    yVar.f1248d.a(fragment, c.n.f.b.RESUMED);
                } else {
                    fVarA2 = null;
                    fragment.d(true);
                }
                yVar.g = fragment;
            } else {
                fVarA2 = null;
            }
        }
        this.f.a(this);
        int childCount = getChildCount();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt = getChildAt(i24);
            g gVar = (g) childAt.getLayoutParams();
            gVar.f = i24;
            if (!gVar.a && gVar.f428c == 0.0f && (fVarA3 = a(childAt)) != null) {
                gVar.f428c = fVarA3.f425d;
                gVar.f430e = fVarA3.f423b;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                while (true) {
                    Object parent = viewFindFocus.getParent();
                    if (parent == this) {
                        fVarA2 = a(viewFindFocus);
                        break;
                    } else if (parent == null || !(parent instanceof View)) {
                        break;
                    } else {
                        viewFindFocus = (View) parent;
                    }
                }
            }
            if (fVarA2 == null || fVarA2.f423b != this.g) {
                while (i7 < getChildCount()) {
                    View childAt2 = getChildAt(i7);
                    f fVarA5 = a(childAt2);
                    if (fVarA5 != null && fVarA5.f423b == this.g && childAt2.requestFocus(2)) {
                        return;
                    } else {
                        i7++;
                    }
                }
            }
        }
    }

    public boolean e() {
        c.y.a.a aVar = this.f;
        if (aVar == null || this.g >= aVar.a() - 1) {
            return false;
        }
        int i2 = this.g + 1;
        this.w = false;
        a(i2, true, false, 0);
        return true;
    }

    public final boolean f() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
        this.N.onRelease();
        this.O.onRelease();
        return this.N.isFinished() || this.O.isFinished();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g();
    }

    public c.y.a.a getAdapter() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        return ((g) this.V.get(i3).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.W);
        Scroller scroller = this.k;
        if (scroller != null && !scroller.isFinished()) {
            this.k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f2;
        super.onDraw(canvas);
        if (this.n <= 0 || this.o == null || this.f418c.size() <= 0 || this.f == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f3 = width;
        float f4 = this.n / f3;
        int i2 = 0;
        f fVar = this.f418c.get(0);
        float f5 = fVar.f426e;
        int size = this.f418c.size();
        int i3 = fVar.f423b;
        int i4 = this.f418c.get(size - 1).f423b;
        while (i3 < i4) {
            while (i3 > fVar.f423b && i2 < size) {
                i2++;
                fVar = this.f418c.get(i2);
            }
            if (i3 == fVar.f423b) {
                float f6 = fVar.f426e;
                float f7 = fVar.f425d;
                f2 = (f6 + f7) * f3;
                f5 = f6 + f7 + f4;
            } else {
                if (this.f == null) {
                    throw null;
                }
                f2 = (f5 + 1.0f) * f3;
                f5 = 1.0f + f4 + f5;
            }
            if (this.n + f2 > scrollX) {
                this.o.setBounds(Math.round(f2), this.p, Math.round(this.n + f2), this.q);
                this.o.draw(canvas);
            }
            if (f2 > scrollX + width) {
                return;
            }
            i3++;
            f4 = f4;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            f();
            return false;
        }
        if (action != 0) {
            if (this.y) {
                return true;
            }
            if (this.z) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.F = x;
            this.D = x;
            float y = motionEvent.getY();
            this.G = y;
            this.E = y;
            this.H = motionEvent.getPointerId(0);
            this.z = false;
            this.l = true;
            this.k.computeScrollOffset();
            if (this.a0 != 2 || Math.abs(this.k.getFinalX() - this.k.getCurrX()) <= this.M) {
                a(false);
                this.y = false;
            } else {
                this.k.abortAnimation();
                this.w = false;
                e(this.g);
                this.y = true;
                b(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.H;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f2 = x2 - this.D;
                float fAbs = Math.abs(f2);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.G);
                if (f2 != 0.0f) {
                    float f3 = this.D;
                    if (!((f3 < ((float) this.B) && f2 > 0.0f) || (f3 > ((float) (getWidth() - this.B)) && f2 < 0.0f)) && a(this, false, (int) f2, (int) x2, (int) y2)) {
                        this.D = x2;
                        this.E = y2;
                        this.z = true;
                        return false;
                    }
                }
                if (fAbs > this.C && fAbs * 0.5f > fAbs2) {
                    this.y = true;
                    b(true);
                    setScrollState(1);
                    this.D = f2 > 0.0f ? this.F + this.C : this.F - this.C;
                    this.E = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > this.C) {
                    this.z = true;
                }
                if (this.y && a(x2)) {
                    p.C(this);
                }
            }
        } else if (action == 6) {
            a(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.y;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        f fVarA;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.a) {
                    int i10 = gVar.f427b;
                    int i11 = i10 & 7;
                    int i12 = i10 & 112;
                    if (i11 != 1) {
                        if (i11 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i11 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i6 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i12 != 16) {
                            if (i12 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i12 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i13 = paddingLeft + scrollX;
                            childAt.layout(i13, paddingTop, childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + paddingTop);
                            i8++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i14 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i14;
                        int i15 = paddingLeft + scrollX;
                        childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i16;
                    if (i12 != 16) {
                        if (i12 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i12 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i17 = paddingLeft + scrollX;
                        childAt.layout(i17, paddingTop, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i18 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i18;
                    int i19 = paddingLeft + scrollX;
                    childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + paddingTop);
                    i8++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i6 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.a && (fVarA = a(childAt2)) != null) {
                    float f2 = i20;
                    int i22 = ((int) (fVarA.f426e * f2)) + paddingLeft;
                    if (gVar2.f429d) {
                        gVar2.f429d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f2 * gVar2.f428c), 1073741824), View.MeasureSpec.makeMeasureSpec((i7 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.p = paddingTop;
        this.q = i7 - paddingBottom;
        this.R = i8;
        if (this.P) {
            z2 = false;
            a(this.g, false, 0, false);
        } else {
            z2 = false;
        }
        this.P = z2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af A[SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        g gVar;
        g gVar2;
        int i4;
        int i5;
        int i6;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i2), ViewGroup.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            boolean z = true;
            int i8 = 1073741824;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.a) {
                int i9 = gVar2.f427b;
                int i10 = i9 & 7;
                int i11 = i9 & 112;
                boolean z2 = i11 == 48 || i11 == 80;
                if (i10 != 3 && i10 != 5) {
                    z = false;
                }
                int i12 = RecyclerView.UNDEFINED_DURATION;
                if (z2) {
                    i12 = 1073741824;
                } else {
                    if (z) {
                        i4 = 1073741824;
                    }
                    i5 = ((ViewGroup.LayoutParams) gVar2).width;
                    if (i5 != -2) {
                        if (i5 == -1) {
                            i5 = paddingLeft;
                        }
                        i12 = 1073741824;
                    } else {
                        i5 = paddingLeft;
                    }
                    i6 = ((ViewGroup.LayoutParams) gVar2).height;
                    if (i6 != -2) {
                        i6 = measuredHeight;
                        i8 = i4;
                    } else if (i6 == -1) {
                        i6 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, i12), View.MeasureSpec.makeMeasureSpec(i6, i8));
                    if (z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i4 = RecyclerView.UNDEFINED_DURATION;
                i5 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i5 != -2) {
                    if (i5 == -1) {
                        i5 = paddingLeft;
                    }
                    i12 = 1073741824;
                } else {
                    i5 = paddingLeft;
                }
                i6 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i6 != -2) {
                    i6 = measuredHeight;
                    i8 = i4;
                } else if (i6 == -1) {
                    i6 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, i12), View.MeasureSpec.makeMeasureSpec(i6, i8));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i7++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.u = true;
        e(this.g);
        this.u = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f428c), 1073741824), this.t);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        f fVarA;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
        }
        while (i3 != i5) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (fVarA = a(childAt)) != null && fVarA.f423b == this.g && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.f1129b);
        c.y.a.a aVar = this.f;
        if (aVar != null) {
            aVar.a(lVar.f433e, lVar.f);
            a(lVar.f432d, false, true, 0);
        } else {
            this.h = lVar.f432d;
            this.i = lVar.f433e;
            this.j = lVar.f;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle;
        l lVar = new l(super.onSaveInstanceState());
        lVar.f432d = this.g;
        c.y.a.a aVar = this.f;
        if (aVar != null) {
            c.k.d.y yVar = (c.k.d.y) aVar;
            if (yVar.f1249e.size() > 0) {
                bundle = new Bundle();
                Fragment.e[] eVarArr = new Fragment.e[yVar.f1249e.size()];
                yVar.f1249e.toArray(eVarArr);
                bundle.putParcelableArray("states", eVarArr);
            } else {
                bundle = null;
            }
            for (int i2 = 0; i2 < yVar.f.size(); i2++) {
                Fragment fragment = yVar.f.get(i2);
                if (fragment != null && fragment.t()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    String strA = d.a.a.a.a.a("f", i2);
                    r rVar = yVar.f1246b;
                    if (rVar == null) {
                        throw null;
                    }
                    if (fragment.s != rVar) {
                        rVar.a(new IllegalStateException(d.a.a.a.a.a("Fragment ", fragment, " is not currently in the FragmentManager")));
                        throw null;
                    }
                    bundle.putString(strA, fragment.f);
                }
            }
            lVar.f433e = bundle;
        }
        return lVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.n;
            a(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c.y.a.a aVar;
        int pointerId;
        boolean zF = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f) == null || aVar.a() == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.y) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.H);
                        if (iFindPointerIndex == -1) {
                            zF = f();
                        } else {
                            float x = motionEvent.getX(iFindPointerIndex);
                            float fAbs = Math.abs(x - this.D);
                            float y = motionEvent.getY(iFindPointerIndex);
                            float fAbs2 = Math.abs(y - this.E);
                            if (fAbs > this.C && fAbs > fAbs2) {
                                this.y = true;
                                b(true);
                                float f2 = this.F;
                                this.D = x - f2 > 0.0f ? f2 + this.C : f2 - this.C;
                                this.E = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.y) {
                        zF = false | a(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.D = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        a(motionEvent);
                        this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                    }
                } else if (this.y) {
                    a(this.g, true, 0, false);
                    zF = f();
                }
            } else if (this.y) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, this.K);
                int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                this.w = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                f fVarB = b();
                float f3 = clientWidth;
                float f4 = this.n / f3;
                int iMax = fVarB.f423b;
                float f5 = ((scrollX / f3) - fVarB.f426e) / (fVarB.f425d + f4);
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)) <= this.L || Math.abs(xVelocity) <= this.J) {
                    iMax += (int) (f5 + (iMax >= this.g ? 0.4f : 0.6f));
                } else if (xVelocity <= 0) {
                    iMax++;
                }
                if (this.f418c.size() > 0) {
                    f fVar = this.f418c.get(0);
                    ArrayList<f> arrayList = this.f418c;
                    iMax = Math.max(fVar.f423b, Math.min(iMax, arrayList.get(arrayList.size() - 1).f423b));
                }
                a(iMax, true, true, xVelocity);
                zF = f();
            }
            if (zF) {
                p.C(this);
            }
            return true;
        }
        this.k.abortAnimation();
        this.w = false;
        e(this.g);
        float x2 = motionEvent.getX();
        this.F = x2;
        this.D = x2;
        float y2 = motionEvent.getY();
        this.G = y2;
        this.E = y2;
        pointerId = motionEvent.getPointerId(0);
        this.H = pointerId;
        if (zF) {
            p.C(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(c.y.a.a aVar) {
        c.y.a.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a((DataSetObserver) null);
            this.f.b(this);
            for (int i2 = 0; i2 < this.f418c.size(); i2++) {
                f fVar = this.f418c.get(i2);
                this.f.a(this, fVar.f423b, fVar.a);
            }
            this.f.a(this);
            this.f418c.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((g) getChildAt(i3).getLayoutParams()).a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.g = 0;
            scrollTo(0, 0);
        }
        c.y.a.a aVar3 = this.f;
        this.f = aVar;
        this.f417b = 0;
        if (aVar != null) {
            if (this.m == null) {
                this.m = new k();
            }
            this.f.a(this.m);
            this.w = false;
            boolean z = this.P;
            this.P = true;
            this.f417b = this.f.a();
            if (this.h >= 0) {
                this.f.a(this.i, this.j);
                a(this.h, false, true, 0);
                this.h = -1;
                this.i = null;
                this.j = null;
            } else if (z) {
                requestLayout();
            } else {
                e(this.g);
            }
        }
        List<i> list = this.U;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.U.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.U.get(i4).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i2) {
        this.w = false;
        a(i2, !this.P, false, 0);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.x) {
            this.x = i2;
            e(this.g);
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.S = jVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.n;
        this.n = i2;
        int width = getWidth();
        a(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(c.h.e.a.c(getContext(), i2));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.o = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i2) {
        if (this.a0 == i2) {
            return;
        }
        this.a0 = i2;
        j jVar = this.S;
        if (jVar != null) {
            jVar.a(i2);
        }
        j jVar2 = this.T;
        if (jVar2 != null) {
            jVar2.a(i2);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o;
    }
}
