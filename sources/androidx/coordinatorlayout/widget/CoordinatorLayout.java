package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import c.h.l.k;
import c.h.l.l;
import c.h.l.p;
import c.h.l.y;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements c.h.l.h, c.h.l.i {
    public static final String u;
    public static final Class<?>[] v;
    public static final ThreadLocal<Map<String, Constructor<c>>> w;
    public static final Comparator<View> x;
    public static final c.h.k.c<Rect> y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<View> f158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.g.d.a<View> f159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<View> f160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<View> f161e;
    public final int[] f;
    public final int[] g;
    public boolean h;
    public boolean i;
    public int[] j;
    public View k;
    public View l;
    public g m;
    public boolean n;
    public y o;
    public boolean p;
    public Drawable q;
    public ViewGroup.OnHierarchyChangeListener r;
    public l s;
    public final k t;

    public class a implements l {
        public a() {
        }

        @Override // c.h.l.l
        public y a(View view, y yVar) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!b.a.a.a.a.c(coordinatorLayout.o, yVar)) {
                coordinatorLayout.o = yVar;
                boolean z = yVar != null && yVar.d() > 0;
                coordinatorLayout.p = z;
                coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
                if (!yVar.f()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = coordinatorLayout.getChildAt(i);
                        if (p.i(childAt) && ((f) childAt.getLayoutParams()).a != null && yVar.f()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return yVar;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public Parcelable a(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public void a() {
        }

        public void a(f fVar) {
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        }

        @Deprecated
        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            if (i5 == 0) {
                a(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        @Deprecated
        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return a(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.b(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {
        public c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f166e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public View k;
        public View l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public final Rect q;

        public f(int i, int i2) {
            super(i, i2);
            this.f163b = false;
            this.f164c = 0;
            this.f165d = 0;
            this.f166e = -1;
            this.f = -1;
            this.g = 0;
            this.h = 0;
            this.q = new Rect();
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f163b = false;
            this.f164c = 0;
            this.f165d = 0;
            this.f166e = -1;
            this.f = -1;
            this.g = 0;
            this.h = 0;
            this.q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.g.c.CoordinatorLayout_Layout);
            this.f164c = typedArrayObtainStyledAttributes.getInteger(c.g.c.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(c.g.c.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f165d = typedArrayObtainStyledAttributes.getInteger(c.g.c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f166e = typedArrayObtainStyledAttributes.getInteger(c.g.c.CoordinatorLayout_Layout_layout_keyline, -1);
            this.g = typedArrayObtainStyledAttributes.getInt(c.g.c.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.h = typedArrayObtainStyledAttributes.getInt(c.g.c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(c.g.c.CoordinatorLayout_Layout_layout_behavior);
            this.f163b = zHasValue;
            if (zHasValue) {
                this.a = CoordinatorLayout.a(context, attributeSet, typedArrayObtainStyledAttributes.getString(c.g.c.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.a;
            if (cVar != null) {
                cVar.a(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f163b = false;
            this.f164c = 0;
            this.f165d = 0;
            this.f166e = -1;
            this.f = -1;
            this.g = 0;
            this.h = 0;
            this.q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f163b = false;
            this.f164c = 0;
            this.f165d = 0;
            this.f166e = -1;
            this.f = -1;
            this.g = 0;
            this.h = 0;
            this.q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f163b = false;
            this.f164c = 0;
            this.f165d = 0;
            this.f166e = -1;
            this.f = -1;
            this.g = 0;
            this.h = 0;
            this.q = new Rect();
        }

        public void a(int i, boolean z) {
            if (i == 0) {
                this.n = z;
            } else {
                if (i != 1) {
                    return;
                }
                this.o = z;
            }
        }

        public boolean a(int i) {
            if (i == 0) {
                return this.n;
            }
            if (i != 1) {
                return false;
            }
            return this.o;
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.b(0);
            return true;
        }
    }

    public static class h extends c.j.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SparseArray<Parcelable> f168d;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new h[i];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f168d = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f168d.append(iArr[i2], parcelableArray[i2]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            SparseArray<Parcelable> sparseArray = this.f168d;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f168d.keyAt(i2);
                parcelableArr[i2] = this.f168d.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            View view3 = view2;
            float fT = p.t(view);
            float z = Build.VERSION.SDK_INT >= 21 ? view3.getZ() : 0.0f;
            if (fT > z) {
                return -1;
            }
            return fT < z ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        u = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            x = new i();
        } else {
            x = null;
        }
        v = new Class[]{Context.class, AttributeSet.class};
        w = new ThreadLocal<>();
        y = new c.h.k.d(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.g.a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f158b = new ArrayList();
        this.f159c = new c.g.d.a<>();
        this.f160d = new ArrayList();
        this.f161e = new ArrayList();
        this.f = new int[2];
        this.g = new int[2];
        this.t = new k();
        TypedArray typedArrayObtainStyledAttributes = i2 == 0 ? context.obtainStyledAttributes(attributeSet, c.g.c.CoordinatorLayout, 0, c.g.b.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, c.g.c.CoordinatorLayout, i2, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(c.g.c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.j = resources.getIntArray(resourceId);
            float f2 = resources.getDisplayMetrics().density;
            int length = this.j.length;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArr = this.j;
                iArr[i3] = (int) (iArr[i3] * f2);
            }
        }
        this.q = typedArrayObtainStyledAttributes.getDrawable(c.g.c.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        b();
        super.setOnHierarchyChangeListener(new e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(InstructionFileId.DOT)) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(u)) {
            str = u + '.' + str;
        }
        try {
            Map<String, Constructor<c>> map = w.get();
            if (map == null) {
                map = new HashMap<>();
                w.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(v);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e2) {
            throw new RuntimeException(d.a.a.a.a.b("Could not inflate Behavior subclass ", str), e2);
        }
    }

    public static void a(Rect rect) {
        rect.setEmpty();
        y.a(rect);
    }

    public static Rect c() {
        Rect rectA = y.a();
        return rectA == null ? new Rect() : rectA;
    }

    public final int a(int i2) {
        StringBuilder sb;
        int[] iArr = this.j;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i2);
        } else {
            if (i2 >= 0 && i2 < iArr.length) {
                return iArr[i2];
            }
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i2);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    public List<View> a(View view) {
        c.g.d.a<View> aVar = this.f159c;
        int i2 = aVar.f940b.f854d;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList<View> arrayListE = aVar.f940b.e(i3);
            if (arrayListE != null && arrayListE.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(aVar.f940b.c(i3));
            }
        }
        this.f161e.clear();
        if (arrayList != null) {
            this.f161e.addAll(arrayList);
        }
        return this.f161e;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v7 android.view.View
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.a():void");
    }

    public final void a(int i2, Rect rect, Rect rect2, f fVar, int i3, int i4) {
        int iWidth;
        int iHeight;
        int i5 = fVar.f164c;
        if (i5 == 0) {
            i5 = 17;
        }
        int iA = b.a.a.a.a.a(i5, i2);
        int i6 = fVar.f165d;
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            i6 |= 48;
        }
        int iA2 = b.a.a.a.a.a(i6, i2);
        int i7 = iA & 7;
        int i8 = iA & 112;
        int i9 = iA2 & 7;
        int i10 = iA2 & 112;
        if (i9 != 1) {
            iWidth = i9 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i10 != 16) {
            iHeight = i10 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i7 == 1) {
            iWidth -= i3 / 2;
        } else if (i7 != 5) {
            iWidth -= i3;
        }
        if (i8 == 16) {
            iHeight -= i4 / 2;
        } else if (i8 != 80) {
            iHeight -= i4;
        }
        rect2.set(iWidth, iHeight, i3 + iWidth, i4 + iHeight);
    }

    @Override // c.h.l.h
    public void a(View view, int i2) {
        k kVar = this.t;
        if (i2 == 1) {
            kVar.f1074b = 0;
        } else {
            kVar.a = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i2)) {
                c cVar = fVar.a;
                if (cVar != null) {
                    cVar.a(this, childAt, view, i2);
                }
                fVar.a(i2, false);
                fVar.p = false;
            }
        }
        this.l = null;
    }

    public void a(View view, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    @Override // c.h.l.h
    public void a(View view, int i2, int i3, int i4, int i5, int i6) {
        a(view, i2, i3, i4, i5, 0, this.g);
    }

    @Override // c.h.l.i
    public void a(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i6) && (cVar = fVar.a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.a(this, childAt, view, i2, i3, i4, i5, i6, iArr2);
                    int[] iArr3 = this.f;
                    iMax = i4 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i5 > 0 ? Math.max(iMax2, this.f[1]) : Math.min(iMax2, this.f[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            b(1);
        }
    }

    @Override // c.h.l.h
    public void a(View view, int i2, int i3, int[] iArr, int i4) {
        c cVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i4) && (cVar = fVar.a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.a(this, childAt, view, i2, i3, iArr2, i4);
                    int[] iArr3 = this.f;
                    iMax = i2 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f;
                    iMax2 = i3 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            b(1);
        }
    }

    @Override // c.h.l.h
    public void a(View view, View view2, int i2, int i3) {
        k kVar = this.t;
        if (i3 == 1) {
            kVar.f1074b = i2;
        } else {
            kVar.a = i2;
        }
        this.l = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            f fVar = (f) getChildAt(i4).getLayoutParams();
            if (fVar.a(i3)) {
                c cVar = fVar.a;
            }
        }
    }

    public void a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            c.g.d.b.a(this, view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final void a(f fVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i2 + iMax, i3 + iMax2);
    }

    public final void a(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            c cVar = ((f) childAt.getLayoutParams()).a;
            if (cVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    cVar.a(this, childAt, motionEventObtain);
                } else {
                    cVar.b(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((f) getChildAt(i3).getLayoutParams()).m = false;
        }
        this.k = null;
        this.h = false;
    }

    public final boolean a(MotionEvent motionEvent, int i2) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f160d;
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        Comparator<View> comparator = x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zA = false;
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = list.get(i4);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.a;
            if (!(zA || z2) || actionMasked == 0) {
                if (!zA && cVar != null) {
                    if (i2 == 0) {
                        zA = cVar.a(this, view, motionEvent);
                    } else if (i2 == 1) {
                        zA = cVar.b(this, view, motionEvent);
                    }
                    if (zA) {
                        this.k = view;
                    }
                }
                if (fVar.a == null) {
                    fVar.m = false;
                }
                boolean z3 = fVar.m;
                if (z3) {
                    z = true;
                } else {
                    c cVar2 = fVar.a;
                    z = z3 | false;
                    fVar.m = z;
                }
                z2 = z && !z3;
                if (z && !z2) {
                    break;
                }
            } else if (cVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i2 == 0) {
                    cVar.a(this, view, motionEventObtain);
                } else if (i2 == 1) {
                    cVar.b(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zA;
    }

    public boolean a(View view, int i2, int i3) {
        Rect rectC = c();
        c.g.d.b.a(this, view, rectC);
        try {
            return rectC.contains(i2, i3);
        } finally {
            rectC.setEmpty();
            y.a(rectC);
        }
    }

    public List<View> b(View view) {
        ArrayList<View> orDefault = this.f159c.f940b.getOrDefault(view, null);
        this.f161e.clear();
        if (orDefault != null) {
            this.f161e.addAll(orDefault);
        }
        return this.f161e;
    }

    public final void b() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (!p.i(this)) {
            p.a(this, (l) null);
            return;
        }
        if (this.s == null) {
            this.s = new a();
        }
        p.a(this, this.s);
        setSystemUiVisibility(1280);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    public final void b(int i2) {
        int i3;
        Rect rect;
        int i4;
        boolean z;
        boolean z2;
        int width;
        int i5;
        int i6;
        int i7;
        int height;
        int i8;
        int i9;
        int i10;
        c cVar;
        int iL = p.l(this);
        int size = this.f158b.size();
        Rect rectC = c();
        Rect rectC2 = c();
        Rect rectC3 = c();
        int i11 = 0;
        while (i11 < size) {
            View view = this.f158b.get(i11);
            f fVar = (f) view.getLayoutParams();
            if (i2 == 0 && view.getVisibility() == 8) {
                i4 = size;
                rect = rectC3;
                i3 = i11;
            } else {
                int i12 = 0;
                while (i12 < i11) {
                    if (fVar.l == this.f158b.get(i12)) {
                        f fVar2 = (f) view.getLayoutParams();
                        if (fVar2.k != null) {
                            Rect rectC4 = c();
                            Rect rectC5 = c();
                            Rect rectC6 = c();
                            c.g.d.b.a(this, fVar2.k, rectC4);
                            a(view, false, rectC5);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            a(iL, rectC4, rectC6, fVar2, measuredWidth, measuredHeight);
                            boolean z3 = (rectC6.left == rectC5.left && rectC6.top == rectC5.top) ? false : true;
                            a(fVar2, rectC6, measuredWidth, measuredHeight);
                            int i13 = rectC6.left - rectC5.left;
                            int i14 = rectC6.top - rectC5.top;
                            if (i13 != 0) {
                                p.d(view, i13);
                            }
                            if (i14 != 0) {
                                p.e(view, i14);
                            }
                            if (z3 && (cVar = fVar2.a) != null) {
                                cVar.b(this, view, fVar2.k);
                            }
                            rectC4.setEmpty();
                            y.a(rectC4);
                            rectC5.setEmpty();
                            y.a(rectC5);
                            rectC6.setEmpty();
                            y.a(rectC6);
                        }
                    }
                    i12++;
                    fVar = fVar;
                    size = size;
                    i11 = i11;
                    rectC3 = rectC3;
                }
                int i15 = size;
                Rect rect2 = rectC3;
                i3 = i11;
                f fVar3 = fVar;
                a(view, true, rectC2);
                if (fVar3.g != 0 && !rectC2.isEmpty()) {
                    int iA = b.a.a.a.a.a(fVar3.g, iL);
                    int i16 = iA & 112;
                    if (i16 == 48) {
                        rectC.top = Math.max(rectC.top, rectC2.bottom);
                    } else if (i16 == 80) {
                        rectC.bottom = Math.max(rectC.bottom, getHeight() - rectC2.top);
                    }
                    int i17 = iA & 7;
                    if (i17 == 3) {
                        rectC.left = Math.max(rectC.left, rectC2.right);
                    } else if (i17 == 5) {
                        rectC.right = Math.max(rectC.right, getWidth() - rectC2.left);
                    }
                }
                if (fVar3.h != 0 && view.getVisibility() == 0 && p.y(view) && view.getWidth() > 0 && view.getHeight() > 0) {
                    f fVar4 = (f) view.getLayoutParams();
                    c cVar2 = fVar4.a;
                    Rect rectC7 = c();
                    Rect rectC8 = c();
                    rectC8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (cVar2 == null || !cVar2.a(this, view, rectC7)) {
                        rectC7.set(rectC8);
                    } else if (!rectC8.contains(rectC7)) {
                        StringBuilder sbA = d.a.a.a.a.a("Rect should be within the child's bounds. Rect:");
                        sbA.append(rectC7.toShortString());
                        sbA.append(" | Bounds:");
                        sbA.append(rectC8.toShortString());
                        throw new IllegalArgumentException(sbA.toString());
                    }
                    rectC8.setEmpty();
                    y.a(rectC8);
                    if (!rectC7.isEmpty()) {
                        int iA2 = b.a.a.a.a.a(fVar4.h, iL);
                        if ((iA2 & 48) != 48 || (i9 = (rectC7.top - ((ViewGroup.MarginLayoutParams) fVar4).topMargin) - fVar4.j) >= (i10 = rectC.top)) {
                            z = false;
                        } else {
                            d(view, i10 - i9);
                            z = true;
                        }
                        if ((iA2 & 80) == 80 && (height = ((getHeight() - rectC7.bottom) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin) + fVar4.j) < (i8 = rectC.bottom)) {
                            d(view, height - i8);
                            z = true;
                        }
                        if (!z) {
                            d(view, 0);
                        }
                        if ((iA2 & 3) != 3 || (i6 = (rectC7.left - ((ViewGroup.MarginLayoutParams) fVar4).leftMargin) - fVar4.i) >= (i7 = rectC.left)) {
                            z2 = false;
                        } else {
                            c(view, i7 - i6);
                            z2 = true;
                        }
                        if ((iA2 & 5) == 5 && (width = ((getWidth() - rectC7.right) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin) + fVar4.i) < (i5 = rectC.right)) {
                            c(view, width - i5);
                            z2 = true;
                        }
                        if (!z2) {
                            c(view, 0);
                        }
                    }
                    rectC7.setEmpty();
                    y.a(rectC7);
                }
                if (i2 != 2) {
                    rect = rect2;
                    rect.set(((f) view.getLayoutParams()).q);
                    if (rect.equals(rectC2)) {
                        i4 = i15;
                    } else {
                        ((f) view.getLayoutParams()).q.set(rectC2);
                    }
                } else {
                    rect = rect2;
                }
                i4 = i15;
                for (int i18 = i3 + 1; i18 < i4; i18++) {
                    View view2 = this.f158b.get(i18);
                    f fVar5 = (f) view2.getLayoutParams();
                    c cVar3 = fVar5.a;
                    if (cVar3 != null && cVar3.a(this, view2, view)) {
                        if (i2 == 0 && fVar5.p) {
                            fVar5.p = false;
                        } else {
                            boolean zB = i2 != 2 ? cVar3.b(this, view2, view) : true;
                            if (i2 == 1) {
                                fVar5.p = zB;
                            }
                        }
                    }
                }
            }
            i11 = i3 + 1;
            size = i4;
            rectC3 = rect;
        }
        a(rectC);
        a(rectC2);
        a(rectC3);
    }

    public void b(View view, int i2) {
        f fVar = (f) view.getLayoutParams();
        int i3 = 0;
        if (fVar.k == null && fVar.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.k;
        if (view2 != null) {
            Rect rectC = c();
            Rect rectC2 = c();
            try {
                c.g.d.b.a(this, view2, rectC);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                a(i2, rectC, rectC2, fVar2, measuredWidth, measuredHeight);
                a(fVar2, rectC2, measuredWidth, measuredHeight);
                view.layout(rectC2.left, rectC2.top, rectC2.right, rectC2.bottom);
                rectC.setEmpty();
                y.a(rectC);
                rectC2.setEmpty();
                y.a(rectC2);
                return;
            } catch (Throwable th) {
                a(rectC);
                a(rectC2);
                throw th;
            }
        }
        int i4 = fVar.f166e;
        if (i4 >= 0) {
            f fVar3 = (f) view.getLayoutParams();
            int i5 = fVar3.f164c;
            if (i5 == 0) {
                i5 = 8388661;
            }
            int iA = b.a.a.a.a.a(i5, i2);
            int i6 = iA & 7;
            int i7 = iA & 112;
            int width = getWidth();
            int height = getHeight();
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight2 = view.getMeasuredHeight();
            if (i2 == 1) {
                i4 = width - i4;
            }
            int iA2 = a(i4) - measuredWidth2;
            if (i6 == 1) {
                iA2 += measuredWidth2 / 2;
            } else if (i6 == 5) {
                iA2 += measuredWidth2;
            }
            if (i7 == 16) {
                i3 = 0 + (measuredHeight2 / 2);
            } else if (i7 == 80) {
                i3 = measuredHeight2 + 0;
            }
            int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(iA2, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
            int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
            view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        Rect rectC3 = c();
        rectC3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
        if (this.o != null && p.i(this) && !view.getFitsSystemWindows()) {
            rectC3.left = this.o.b() + rectC3.left;
            rectC3.top = this.o.d() + rectC3.top;
            rectC3.right -= this.o.c();
            rectC3.bottom -= this.o.a();
        }
        Rect rectC4 = c();
        int i8 = fVar4.f164c;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int i9 = i8;
        int measuredWidth3 = view.getMeasuredWidth();
        int measuredHeight3 = view.getMeasuredHeight();
        if (Build.VERSION.SDK_INT >= 17) {
            Gravity.apply(i9, measuredWidth3, measuredHeight3, rectC3, rectC4, i2);
        } else {
            Gravity.apply(i9, measuredWidth3, measuredHeight3, rectC3, rectC4);
        }
        view.layout(rectC4.left, rectC4.top, rectC4.right, rectC4.bottom);
        rectC3.setEmpty();
        y.a(rectC3);
        rectC4.setEmpty();
        y.a(rectC4);
    }

    @Override // c.h.l.h
    public boolean b(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.a;
                if (cVar != null) {
                    boolean zA = cVar.a(this, childAt, view, view2, i2, i3);
                    z |= zA;
                    fVar.a(i3, zA);
                } else {
                    fVar.a(i3, false);
                }
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f c(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f163b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.a();
                    }
                    fVar.a = behavior;
                    fVar.f163b = true;
                    if (behavior != null) {
                        behavior.a(fVar);
                    }
                }
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c cVarNewInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        c cVar2 = fVar.a;
                        if (cVar2 != cVarNewInstance) {
                            if (cVar2 != null) {
                                cVar2.a();
                            }
                            fVar.a = cVarNewInstance;
                            fVar.f163b = true;
                            if (cVarNewInstance != null) {
                                cVarNewInstance.a(fVar);
                            }
                        }
                    } catch (Exception e2) {
                        StringBuilder sbA = d.a.a.a.a.a("Default behavior class ");
                        sbA.append(dVar.value().getName());
                        sbA.append(" could not be instantiated. Did you forget a default constructor?");
                        Log.e("CoordinatorLayout", sbA.toString(), e2);
                    }
                }
            }
            fVar.f163b = true;
        }
        return fVar;
    }

    public final void c(View view, int i2) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.i;
        if (i3 != i2) {
            p.d(view, i2 - i3);
            fVar.i = i2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final void d(View view, int i2) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.j;
        if (i3 != i2) {
            p.e(view, i2 - i3);
            fVar.j = i2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        c cVar = ((f) view.getLayoutParams()).a;
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.q;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public final List<View> getDependencySortedChildren() {
        a();
        return Collections.unmodifiableList(this.f158b);
    }

    public final y getLastWindowInsets() {
        return this.o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.t.a();
    }

    public Drawable getStatusBarBackground() {
        return this.q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        if (this.n) {
            if (this.m == null) {
                this.m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.m);
        }
        if (this.o == null && p.i(this)) {
            if (Build.VERSION.SDK_INT >= 20) {
                requestApplyInsets();
            } else {
                requestFitSystemWindows();
            }
        }
        this.i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(false);
        if (this.n && this.m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.m);
        }
        View view = this.l;
        if (view != null) {
            a(view, 0);
        }
        this.i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.p || this.q == null) {
            return;
        }
        y yVar = this.o;
        int iD = yVar != null ? yVar.d() : 0;
        if (iD > 0) {
            this.q.setBounds(0, 0, getWidth(), iD);
            this.q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            a(true);
        }
        boolean zA = a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            a(true);
        }
        return zA;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        c cVar;
        int iL = p.l(this);
        int size = this.f158b.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.f158b.get(i6);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).a) == null || !cVar.a(this, view, iL))) {
                b(view, iL);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0181  */
    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        boolean z;
        int i4;
        int iMax;
        int i5;
        int i6;
        c cVar;
        f fVar;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        a();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            if (i13 >= childCount) {
                z = false;
                break;
            }
            View childAt = getChildAt(i13);
            c.g.d.a<View> aVar = this.f159c;
            int i14 = aVar.f940b.f854d;
            int i15 = 0;
            while (true) {
                if (i15 < i14) {
                    ArrayList<View> arrayListE = aVar.f940b.e(i15);
                    if (arrayListE != null && arrayListE.contains(childAt)) {
                        z2 = true;
                        break;
                    }
                    i15++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                z = true;
                break;
            }
            i13++;
        }
        if (z != this.n) {
            if (z) {
                if (this.i) {
                    if (this.m == null) {
                        this.m = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.m);
                }
                this.n = true;
            } else {
                if (this.i && this.m != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.m);
                }
                this.n = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iL = p.l(this);
        boolean z3 = iL == 1;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i16 = paddingLeft + paddingRight;
        int i17 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z4 = this.o != null && getFitsSystemWindows();
        int size3 = this.f158b.size();
        int i18 = suggestedMinimumWidth;
        int i19 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i20 = 0;
        while (i20 < size3) {
            View view = this.f158b.get(i20);
            if (view.getVisibility() == 8) {
                i11 = i20;
                i8 = size3;
                i9 = paddingLeft;
            } else {
                f fVar2 = (f) view.getLayoutParams();
                int i21 = fVar2.f166e;
                if (i21 < 0 || mode == 0) {
                    i4 = iCombineMeasuredStates;
                } else {
                    int iA = a(i21);
                    int i22 = fVar2.f164c;
                    if (i22 == 0) {
                        i22 = 8388661;
                    }
                    int iA2 = b.a.a.a.a.a(i22, iL) & 7;
                    i4 = iCombineMeasuredStates;
                    if ((iA2 == 3 && !z3) || (iA2 == 5 && z3)) {
                        iMax = Math.max(0, (size - paddingRight) - iA);
                    } else if ((iA2 == 5 && !z3) || (iA2 == 3 && z3)) {
                        iMax = Math.max(0, iA - paddingLeft);
                    }
                    if (z4 || view.getFitsSystemWindows()) {
                        i5 = i2;
                        i6 = i3;
                    } else {
                        int iC = this.o.c() + this.o.b();
                        int iA3 = this.o.a() + this.o.d();
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA3, mode2);
                        i5 = iMakeMeasureSpec;
                        i6 = iMakeMeasureSpec2;
                    }
                    cVar = fVar2.a;
                    if (cVar != null) {
                        fVar = fVar2;
                        i10 = i4;
                        i11 = i20;
                        i7 = i19;
                        i9 = paddingLeft;
                        i12 = i18;
                        i8 = size3;
                        if (!cVar.a(this, view, i5, iMax, i6, 0)) {
                        }
                        f fVar3 = fVar;
                        int iMax2 = Math.max(i12, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin + ((ViewGroup.MarginLayoutParams) fVar3).rightMargin);
                        int iMax3 = Math.max(i7, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) fVar3).topMargin + ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                        i18 = iMax2;
                        i19 = iMax3;
                    } else {
                        fVar = fVar2;
                        i7 = i19;
                        i8 = size3;
                        i9 = paddingLeft;
                        i10 = i4;
                        i11 = i20;
                        i12 = i18;
                    }
                    measureChildWithMargins(view, i5, iMax, i6, 0);
                    f fVar4 = fVar;
                    int iMax4 = Math.max(i12, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin + ((ViewGroup.MarginLayoutParams) fVar4).rightMargin);
                    int iMax5 = Math.max(i7, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) fVar4).topMargin + ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i18 = iMax4;
                    i19 = iMax5;
                }
                iMax = 0;
                if (z4) {
                    i5 = i2;
                    i6 = i3;
                } else {
                    i5 = i2;
                    i6 = i3;
                }
                cVar = fVar2.a;
                if (cVar != null) {
                    fVar = fVar2;
                    i10 = i4;
                    i11 = i20;
                    i7 = i19;
                    i9 = paddingLeft;
                    i12 = i18;
                    i8 = size3;
                    if (!cVar.a(this, view, i5, iMax, i6, 0)) {
                    }
                    f fVar5 = fVar;
                    int iMax6 = Math.max(i12, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) fVar5).leftMargin + ((ViewGroup.MarginLayoutParams) fVar5).rightMargin);
                    int iMax7 = Math.max(i7, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) fVar5).topMargin + ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i18 = iMax6;
                    i19 = iMax7;
                } else {
                    fVar = fVar2;
                    i7 = i19;
                    i8 = size3;
                    i9 = paddingLeft;
                    i10 = i4;
                    i11 = i20;
                    i12 = i18;
                }
                measureChildWithMargins(view, i5, iMax, i6, 0);
                f fVar6 = fVar;
                int iMax8 = Math.max(i12, view.getMeasuredWidth() + i16 + ((ViewGroup.MarginLayoutParams) fVar6).leftMargin + ((ViewGroup.MarginLayoutParams) fVar6).rightMargin);
                int iMax9 = Math.max(i7, view.getMeasuredHeight() + i17 + ((ViewGroup.MarginLayoutParams) fVar6).topMargin + ((ViewGroup.MarginLayoutParams) fVar6).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                i18 = iMax8;
                i19 = iMax9;
            }
            i20 = i11 + 1;
            paddingLeft = i9;
            size3 = i8;
        }
        int i23 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i18, i2, (-16777216) & i23), View.resolveSizeAndState(i19, i3, i23 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onNestedPreFling(View view, float f2, float f3) {
        c cVar;
        int childCount = getChildCount();
        boolean zA = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.a) != null) {
                    zA |= cVar.a(this, childAt, view, f2, f3);
                }
            }
        }
        return zA;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        a(view, i2, i3, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        a(view, i2, i3, i4, i5, 0, this.g);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        a(view, view2, i2, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f1129b);
        SparseArray<Parcelable> sparseArray = hVar.f168d;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar = c(childAt).a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.a(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableA;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).a;
            if (id != -1 && cVar != null && (parcelableA = cVar.a(this, childAt)) != null) {
                sparseArray.append(id, parcelableA);
            }
        }
        hVar.f168d = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return b(view, view2, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, c.h.l.j
    public void onStopNestedScroll(View view) {
        a(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[PHI: r3
      0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0020, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA;
        boolean zB;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.k == null) {
            zA = a(motionEvent, 1);
            if (!zA) {
                zB = false;
            }
            motionEventObtain = null;
            if (this.k == null) {
                zB |= super.onTouchEvent(motionEvent);
            } else if (zA) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                a(false);
            }
            return zB;
        }
        zA = false;
        c cVar = ((f) this.k.getLayoutParams()).a;
        if (cVar != null) {
            zB = cVar.b(this, this.k, motionEvent);
        } else {
            zB = false;
        }
        motionEventObtain = null;
        if (this.k == null) {
            zB |= super.onTouchEvent(motionEvent);
        } else if (zA) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            a(false);
        } else {
            a(false);
        }
        return zB;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        c cVar = ((f) view.getLayoutParams()).a;
        if (cVar == null || !cVar.a(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.h) {
            return;
        }
        a(false);
        this.h = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        b();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.q.setState(getDrawableState());
                }
                b.a.a.a.a.a(this.q, p.l(this));
                this.q.setVisible(getVisibility() == 0, false);
                this.q.setCallback(this);
            }
            p.C(this);
        }
    }

    public void setStatusBarBackgroundColor(int i2) {
        setStatusBarBackground(new ColorDrawable(i2));
    }

    public void setStatusBarBackgroundResource(int i2) {
        setStatusBarBackground(i2 != 0 ? c.h.e.a.c(getContext(), i2) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z = i2 == 0;
        Drawable drawable = this.q;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.q.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.q;
    }
}
