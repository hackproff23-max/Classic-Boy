package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c.h.l.p;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.Constants;
import d.b.a.a.b.l.o;
import d.b.a.b.h0.g;
import d.b.a.b.h0.j;
import d.b.a.b.k;
import d.b.a.b.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public static final int J = k.Widget_Design_BottomSheet_Modal;
    public WeakReference<V> A;
    public WeakReference<View> B;
    public final ArrayList<d> C;
    public VelocityTracker D;
    public int E;
    public int F;
    public boolean G;
    public Map<View, Integer> H;
    public final c.j.b.e.c I;
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1610e;
    public int f;
    public boolean g;
    public g h;
    public j i;
    public boolean j;
    public ValueAnimator k;
    public int l;
    public int m;
    public int n;
    public float o;
    public int p;
    public float q;
    public boolean r;
    public boolean s;
    public int t;
    public c.j.b.e u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1612c;

        public a(View view, int i) {
            this.f1611b = view;
            this.f1612c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.a(this.f1611b, this.f1612c);
        }
    }

    public class b extends c.j.b.e.c {
        public b() {
        }

        @Override // c.j.b.e.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // c.j.b.e.c
        public void a(int i) {
            if (i == 1) {
                BottomSheetBehavior.this.d(1);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
        
            if (java.lang.Math.abs(r8 - r6.a.n) < java.lang.Math.abs(r8 - r6.a.p)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
        
            if (java.lang.Math.abs(r8 - r0) < java.lang.Math.abs(r8 - r6.a.p)) goto L31;
         */
        @Override // c.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(android.view.View r7, float r8, float r9) {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b.a(android.view.View, float, float):void");
        }

        @Override // c.j.b.e.c
        public void a(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.a(i2);
        }

        @Override // c.j.b.e.c
        public int b(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.r ? bottomSheetBehavior.z : bottomSheetBehavior.p;
        }

        @Override // c.j.b.e.c
        public int b(View view, int i, int i2) {
            int iC = BottomSheetBehavior.this.c();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return b.a.a.a.a.a(i, iC, bottomSheetBehavior.r ? bottomSheetBehavior.z : bottomSheetBehavior.p);
        }

        @Override // c.j.b.e.c
        public boolean b(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.t;
            if (i2 == 1 || bottomSheetBehavior.G) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.E == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.B;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.A;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public class c implements c.h.l.z.d {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }
    }

    public static abstract class d {
        public abstract void a(View view, float f);

        public abstract void a(View view, int i);
    }

    public static class e extends c.j.a.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1616e;
        public boolean f;
        public boolean g;
        public boolean h;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new e[i];
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1615d = parcel.readInt();
            this.f1616e = parcel.readInt();
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
            this.h = parcel.readInt() == 1;
        }

        public e(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f1615d = bottomSheetBehavior.t;
            this.f1616e = bottomSheetBehavior.f1609d;
            this.f = bottomSheetBehavior.f1607b;
            this.g = bottomSheetBehavior.r;
            this.h = bottomSheetBehavior.s;
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            parcel.writeInt(this.f1615d);
            parcel.writeInt(this.f1616e);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f1617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1618c;

        public f(View view, int i) {
            this.f1617b = view;
            this.f1618c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.j.b.e eVar = BottomSheetBehavior.this.u;
            if (eVar != null && eVar.a(true)) {
                p.a(this.f1617b, this);
                return;
            }
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (bottomSheetBehavior.t == 2) {
                bottomSheetBehavior.d(this.f1618c);
            }
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.f1607b = true;
        this.o = 0.5f;
        this.q = -1.0f;
        this.t = 4;
        this.C = new ArrayList<>();
        this.I = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = 0;
        this.f1607b = true;
        this.o = 0.5f;
        this.q = -1.0f;
        this.t = 4;
        this.C = new ArrayList<>();
        this.I = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.BottomSheetBehavior_Layout);
        this.g = typedArrayObtainStyledAttributes.hasValue(l.BottomSheetBehavior_Layout_shapeAppearance);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(l.BottomSheetBehavior_Layout_backgroundTint);
        if (zHasValue) {
            a(context, attributeSet, zHasValue, o.a(context, typedArrayObtainStyledAttributes, l.BottomSheetBehavior_Layout_backgroundTint));
        } else {
            a(context, attributeSet, zHasValue, (ColorStateList) null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.k.addUpdateListener(new d.b.a.b.r.a(this));
        if (Build.VERSION.SDK_INT >= 21) {
            this.q = typedArrayObtainStyledAttributes.getDimension(l.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(l.BottomSheetBehavior_Layout_behavior_peekHeight);
        b((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(l.BottomSheetBehavior_Layout_behavior_peekHeight, -1) : i);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_hideable, false);
        if (this.r != z) {
            this.r = z;
            if (!z && this.t == 5) {
                c(4);
            }
            d();
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_fitToContents, true);
        if (this.f1607b != z2) {
            this.f1607b = z2;
            if (this.A != null) {
                b();
            }
            d((this.f1607b && this.t == 6) ? 3 : this.t);
            d();
        }
        this.s = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_skipCollapsed, false);
        this.a = typedArrayObtainStyledAttributes.getInt(l.BottomSheetBehavior_Layout_behavior_saveFlags, 0);
        float f2 = typedArrayObtainStyledAttributes.getFloat(l.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f);
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.o = f2;
        int i2 = typedArrayObtainStyledAttributes.getInt(l.BottomSheetBehavior_Layout_behavior_expandedOffset, 0);
        if (i2 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.l = i2;
        typedArrayObtainStyledAttributes.recycle();
        this.f1608c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable a(CoordinatorLayout coordinatorLayout, V v) {
        return new e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    public View a(View view) {
        if (p.z(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewA = a(viewGroup.getChildAt(i));
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a() {
        this.A = null;
        this.u = null;
    }

    public void a(int i) {
        float f2;
        float fC;
        V v = this.A.get();
        if (v == null || this.C.isEmpty()) {
            return;
        }
        int i2 = this.p;
        if (i > i2) {
            f2 = i2 - i;
            fC = this.z - i2;
        } else {
            f2 = i2 - i;
            fC = i2 - c();
        }
        float f3 = f2 / fC;
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            this.C.get(i3).a(v, f3);
        }
    }

    public final void a(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.g) {
            this.i = j.a(context, attributeSet, d.b.a.b.b.bottomSheetStyle, J).a();
            g gVar = new g(this.i);
            this.h = gVar;
            gVar.f2044b.f2048b = new d.b.a.b.z.a(context);
            gVar.j();
            if (z && colorStateList != null) {
                this.h.a(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.h.setTint(typedValue.data);
        }
    }

    public void a(View view, int i) {
        int iC;
        int i2;
        if (i == 4) {
            iC = this.p;
        } else if (i == 6) {
            iC = this.n;
            if (this.f1607b && iC <= (i2 = this.m)) {
                i = 3;
                iC = i2;
            }
        } else if (i == 3) {
            iC = c();
        } else {
            if (!this.r || i != 5) {
                throw new IllegalArgumentException(d.a.a.a.a.a("Illegal state argument: ", i));
            }
            iC = this.z;
        }
        a(view, i, iC, false);
    }

    public void a(View view, int i, int i2, boolean z) {
        boolean zA;
        if (z) {
            zA = this.u.b(view.getLeft(), i2);
        } else {
            c.j.b.e eVar = this.u;
            int left = view.getLeft();
            eVar.r = view;
            eVar.f1138c = -1;
            zA = eVar.a(left, i2, 0, 0);
            if (!zA && eVar.a == 0 && eVar.r != null) {
                eVar.r = null;
            }
        }
        if (!zA) {
            d(i);
            return;
        }
        d(2);
        f(i);
        p.a(view, new f(view, i));
    }

    public final void a(V v, c.h.l.z.b.a aVar, int i) {
        p.a(v, aVar, null, new c(i));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout.f fVar) {
        this.A = null;
        this.u = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        e eVar = (e) parcelable;
        Parcelable parcelable2 = eVar.f1129b;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f1609d = eVar.f1616e;
            }
            int i2 = this.a;
            if (i2 == -1 || (i2 & 2) == 2) {
                this.f1607b = eVar.f;
            }
            int i3 = this.a;
            if (i3 == -1 || (i3 & 4) == 4) {
                this.r = eVar.g;
            }
            int i4 = this.a;
            if (i4 == -1 || (i4 & 8) == 8) {
                this.s = eVar.h;
            }
        }
        int i5 = eVar.f1615d;
        if (i5 == 1 || i5 == 2) {
            this.t = 4;
        } else {
            this.t = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int top;
        int iC;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (v.getTop() == c()) {
            d(3);
            return;
        }
        WeakReference<View> weakReference = this.B;
        if (weakReference != null && view == weakReference.get() && this.x) {
            if (this.w > 0) {
                iC = c();
            } else if (this.r) {
                VelocityTracker velocityTracker = this.D;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f1608c);
                    yVelocity = this.D.getYVelocity(this.E);
                }
                if (a(v, yVelocity)) {
                    iC = this.z;
                    i3 = 5;
                } else if (this.w == 0) {
                    top2 = v.getTop();
                    if (this.f1607b) {
                        i2 = this.n;
                        if (top2 < i2) {
                            if (top2 < Math.abs(top2 - this.p)) {
                                iC = this.l;
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.p)) {
                            iC = this.p;
                            i3 = 4;
                        }
                        iC = this.n;
                        i3 = 6;
                    } else if (Math.abs(top2 - this.m) < Math.abs(top2 - this.p)) {
                        iC = this.m;
                    } else {
                        iC = this.p;
                        i3 = 4;
                    }
                } else {
                    if (!this.f1607b) {
                        top = v.getTop();
                        if (Math.abs(top - this.n) < Math.abs(top - this.p)) {
                            iC = this.n;
                            i3 = 6;
                        }
                    }
                    iC = this.p;
                    i3 = 4;
                }
            } else if (this.w == 0) {
                top2 = v.getTop();
                if (this.f1607b) {
                    i2 = this.n;
                    if (top2 < i2) {
                        if (top2 < Math.abs(top2 - this.p)) {
                            iC = this.l;
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.p)) {
                        iC = this.p;
                        i3 = 4;
                    }
                    iC = this.n;
                    i3 = 6;
                } else if (Math.abs(top2 - this.m) < Math.abs(top2 - this.p)) {
                    iC = this.m;
                } else {
                    iC = this.p;
                    i3 = 4;
                }
            } else {
                if (!this.f1607b) {
                    top = v.getTop();
                    if (Math.abs(top - this.n) < Math.abs(top - this.p)) {
                        iC = this.n;
                        i3 = 6;
                    }
                }
                iC = this.p;
                i3 = 4;
            }
            a((View) v, i3, iC, false);
            this.x = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.B;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            if (i5 < c()) {
                iArr[1] = top - c();
                p.e(v, -iArr[1]);
                i4 = 3;
                d(i4);
            } else {
                iArr[1] = i2;
                p.e(v, -i2);
                d(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.p;
            if (i5 <= i6 || this.r) {
                iArr[1] = i2;
                p.e(v, -i2);
                d(1);
            } else {
                iArr[1] = top - i6;
                p.e(v, -iArr[1]);
                i4 = 4;
                d(i4);
            }
        }
        a(v.getTop());
        this.w = i2;
        this.x = true;
    }

    public final void a(boolean z) {
        int iIntValue;
        WeakReference<V> weakReference = this.A;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.H != null) {
                    return;
                } else {
                    this.H = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.A.get()) {
                    Map<View, Integer> map = this.H;
                    if (z) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        iIntValue = 4;
                    } else if (map != null && map.containsKey(childAt)) {
                        iIntValue = this.H.get(childAt).intValue();
                    }
                    p.h(childAt, iIntValue);
                }
            }
            if (z) {
                return;
            }
            this.H = null;
        }
    }

    public boolean a(View view, float f2) {
        if (this.s) {
            return true;
        }
        if (view.getTop() < this.p) {
            return false;
        }
        return Math.abs(((f2 * 0.1f) + ((float) view.getTop())) - ((float) this.p)) / ((float) this.f1609d) > 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iC;
        g gVar;
        if (p.i(coordinatorLayout) && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.A == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(d.b.a.b.d.design_bottom_sheet_peek_height_min);
            this.A = new WeakReference<>(v);
            if (this.g && (gVar = this.h) != null) {
                v.setBackground(gVar);
            }
            g gVar2 = this.h;
            if (gVar2 != null) {
                float fH = this.q;
                if (fH == -1.0f) {
                    fH = p.h(v);
                }
                gVar2.a(fH);
                boolean z = this.t == 3;
                this.j = z;
                this.h.b(z ? 0.0f : 1.0f);
            }
            d();
            if (v.getImportantForAccessibility() == 0) {
                p.h(v, 1);
            }
        }
        if (this.u == null) {
            this.u = new c.j.b.e(coordinatorLayout.getContext(), coordinatorLayout, this.I);
        }
        int top = v.getTop();
        coordinatorLayout.b(v, i);
        this.y = coordinatorLayout.getWidth();
        int height = coordinatorLayout.getHeight();
        this.z = height;
        this.m = Math.max(0, height - v.getHeight());
        this.n = (int) ((1.0f - this.o) * this.z);
        b();
        int i2 = this.t;
        if (i2 == 3) {
            iC = c();
        } else if (i2 == 6) {
            iC = this.n;
        } else {
            if (!this.r || i2 != 5) {
                int i3 = this.t;
                if (i3 == 4) {
                    iC = this.p;
                } else if (i3 == 1 || i3 == 2) {
                    p.e(v, top - v.getTop());
                }
                this.B = new WeakReference<>(a(v));
                return true;
            }
            iC = this.z;
        }
        p.e(v, iC);
        this.B = new WeakReference<>(a(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        c.j.b.e eVar;
        if (!v.isShown()) {
            this.v = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.E = -1;
            VelocityTracker velocityTracker = this.D;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.D = null;
            }
        }
        if (this.D == null) {
            this.D = VelocityTracker.obtain();
        }
        this.D.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.F = (int) motionEvent.getY();
            if (this.t != 2) {
                WeakReference<View> weakReference = this.B;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.a(view, x, this.F)) {
                    this.E = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.G = true;
                }
            }
            this.v = this.E == -1 && !coordinatorLayout.a(v, x, this.F);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.G = false;
            this.E = -1;
            if (this.v) {
                this.v = false;
                return false;
            }
        }
        if (!this.v && (eVar = this.u) != null && eVar.c(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.B;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.v || this.t == 1 || coordinatorLayout.a(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.u == null || Math.abs(((float) this.F) - motionEvent.getY()) <= ((float) this.u.f1137b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f2, float f3) {
        WeakReference<View> weakReference = this.B;
        return (weakReference == null || view != weakReference.get() || this.t == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.w = 0;
        this.x = false;
        return (i & 2) != 0;
    }

    public final void b() {
        int iMax = this.f1610e ? Math.max(this.f, this.z - ((this.y * 9) / 16)) : this.f1609d;
        if (this.f1607b) {
            this.p = Math.max(this.z - iMax, this.m);
        } else {
            this.p = this.z - iMax;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public void b(int i) {
        V v;
        boolean z = true;
        if (i == -1) {
            if (this.f1610e) {
                z = false;
            } else {
                this.f1610e = true;
            }
        } else if (this.f1610e || this.f1609d != i) {
            this.f1610e = false;
            this.f1609d = Math.max(0, i);
        } else {
            z = false;
        }
        if (!z || this.A == null) {
            return;
        }
        b();
        if (this.t != 4 || (v = this.A.get()) == null) {
            return;
        }
        v.requestLayout();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.t == 1 && actionMasked == 0) {
            return true;
        }
        c.j.b.e eVar = this.u;
        if (eVar != null) {
            eVar.a(motionEvent);
        }
        if (actionMasked == 0) {
            this.E = -1;
            VelocityTracker velocityTracker = this.D;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.D = null;
            }
        }
        if (this.D == null) {
            this.D = VelocityTracker.obtain();
        }
        this.D.addMovement(motionEvent);
        if (actionMasked == 2 && !this.v) {
            float fAbs = Math.abs(this.F - motionEvent.getY());
            c.j.b.e eVar2 = this.u;
            if (fAbs > eVar2.f1137b) {
                eVar2.a(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.v;
    }

    public final int c() {
        return this.f1607b ? this.m : this.l;
    }

    public void c(int i) {
        if (i == this.t) {
            return;
        }
        if (this.A != null) {
            e(i);
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.r && i == 5)) {
            this.t = i;
        }
    }

    public final void d() {
        V v;
        int i;
        c.h.l.z.b.a aVar;
        WeakReference<V> weakReference = this.A;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        p.f(v, 524288);
        p.f(v, AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        p.f(v, Constants.MB);
        if (this.r && this.t != 5) {
            a(v, c.h.l.z.b.a.j, 5);
        }
        int i2 = this.t;
        if (i2 == 3) {
            i = this.f1607b ? 4 : 6;
            aVar = c.h.l.z.b.a.i;
        } else {
            if (i2 != 4) {
                if (i2 != 6) {
                    return;
                }
                a(v, c.h.l.z.b.a.i, 4);
                a(v, c.h.l.z.b.a.h, 3);
                return;
            }
            i = this.f1607b ? 3 : 6;
            aVar = c.h.l.z.b.a.h;
        }
        a(v, aVar, i);
    }

    public void d(int i) {
        V v;
        if (this.t == i) {
            return;
        }
        this.t = i;
        WeakReference<V> weakReference = this.A;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 6 || i == 3) {
            a(true);
        } else if (i == 5 || i == 4) {
            a(false);
        }
        f(i);
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            this.C.get(i2).a((View) v, i);
        }
        d();
    }

    public final void e(int i) {
        V v = this.A.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && p.x(v)) {
            v.post(new a(v, i));
        } else {
            a((View) v, i);
        }
    }

    public final void f(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.j != z) {
            this.j = z;
            if (this.h == null || (valueAnimator = this.k) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.k.reverse();
                return;
            }
            float f2 = z ? 0.0f : 1.0f;
            this.k.setFloatValues(1.0f - f2, f2);
            this.k.start();
        }
    }
}
