package c.v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends c.v.k {
    public static final String[] M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<Drawable, PointF> N = new b(PointF.class, "boundsOrigin");
    public static final Property<k, PointF> O = new C0048c(PointF.class, "topLeft");
    public static final Property<k, PointF> P = new d(PointF.class, "bottomRight");
    public static final Property<View, PointF> Q = new e(PointF.class, "bottomRight");
    public static final Property<View, PointF> R = new f(PointF.class, "topLeft");
    public static final Property<View, PointF> S = new g(PointF.class, "position");
    public static c.v.i T = new c.v.i();
    public int[] J = new int[2];
    public boolean K = false;
    public boolean L = false;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BitmapDrawable f1468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f1469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f1470d;

        public a(c cVar, ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.a = viewGroup;
            this.f1468b = bitmapDrawable;
            this.f1469c = view;
            this.f1470d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.a(this.a).b(this.f1468b);
            b0.a.a(this.f1469c, this.f1470d);
        }
    }

    public static class b extends Property<Drawable, PointF> {
        public Rect a;

        public b(Class cls, String str) {
            super(cls, str);
            this.a = new Rect();
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.a);
            Rect rect = this.a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.a);
            this.a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.a);
        }
    }

    /* JADX INFO: renamed from: c.v.c$c, reason: collision with other inner class name */
    public static class C0048c extends Property<k, PointF> {
        public C0048c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(k kVar, PointF pointF) {
            k kVar2 = kVar;
            PointF pointF2 = pointF;
            if (kVar2 == null) {
                throw null;
            }
            kVar2.a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            kVar2.f1476b = iRound;
            int i = kVar2.f + 1;
            kVar2.f = i;
            if (i == kVar2.g) {
                b0.a(kVar2.f1479e, kVar2.a, iRound, kVar2.f1477c, kVar2.f1478d);
                kVar2.f = 0;
                kVar2.g = 0;
            }
        }
    }

    public static class d extends Property<k, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(k kVar, PointF pointF) {
            k kVar2 = kVar;
            PointF pointF2 = pointF;
            if (kVar2 == null) {
                throw null;
            }
            kVar2.f1477c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            kVar2.f1478d = iRound;
            int i = kVar2.g + 1;
            kVar2.g = i;
            if (kVar2.f == i) {
                b0.a(kVar2.f1479e, kVar2.a, kVar2.f1476b, kVar2.f1477c, iRound);
                kVar2.f = 0;
                kVar2.g = 0;
            }
        }
    }

    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            b0.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            b0.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class g extends Property<View, PointF> {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            b0.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class h extends AnimatorListenerAdapter {
        public final /* synthetic */ k a;
        public k mViewBounds;

        public h(c cVar, k kVar) {
            this.a = kVar;
            this.mViewBounds = this.a;
        }
    }

    public class i extends AnimatorListenerAdapter {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rect f1472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f1473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f1474e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int g;

        public i(c cVar, View view, Rect rect, int i, int i2, int i3, int i4) {
            this.f1471b = view;
            this.f1472c = rect;
            this.f1473d = i;
            this.f1474e = i2;
            this.f = i3;
            this.g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            c.h.l.p.a(this.f1471b, this.f1472c);
            b0.a(this.f1471b, this.f1473d, this.f1474e, this.f, this.g);
        }
    }

    public class j extends n {
        public boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f1475b;

        public j(c cVar, ViewGroup viewGroup) {
            this.f1475b = viewGroup;
        }

        @Override // c.v.n, c.v.k.d
        public void a(c.v.k kVar) {
            b.a.a.a.a.a(this.f1475b, false);
        }

        @Override // c.v.n, c.v.k.d
        public void b(c.v.k kVar) {
            b.a.a.a.a.a(this.f1475b, true);
        }

        @Override // c.v.k.d
        public void d(c.v.k kVar) {
            if (!this.a) {
                b.a.a.a.a.a(this.f1475b, false);
            }
            kVar.b(this);
        }
    }

    public static class k {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f1479e;
        public int f;
        public int g;

        public k(View view) {
            this.f1479e = view;
        }
    }

    @Override // c.v.k
    public Animator a(ViewGroup viewGroup, s sVar, s sVar2) {
        int i2;
        View view;
        int i3;
        ObjectAnimator objectAnimator;
        Animator animatorA;
        Path pathA;
        Property<View, PointF> property;
        s sVarB;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.a;
        Map<String, Object> map2 = sVar2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f1519b;
        if (!(!this.L || ((sVarB = b(viewGroup2, true)) != null ? viewGroup3 == sVarB.f1519b : viewGroup2 == viewGroup3))) {
            int iIntValue = ((Integer) sVar.a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.J);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fB = b0.b(view2);
            b0.a.a(view2, 0.0f);
            (Build.VERSION.SDK_INT >= 18 ? new z(viewGroup) : y.c(viewGroup)).a(bitmapDrawable);
            c.v.f fVar = this.F;
            int[] iArr = this.J;
            Path pathA2 = fVar.a(iIntValue - iArr[0], iIntValue2 - iArr[1], iIntValue3 - iArr[0], iIntValue4 - iArr[1]);
            Property<Drawable, PointF> property2 = N;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, Build.VERSION.SDK_INT >= 21 ? PropertyValuesHolder.ofObject(property2, (TypeConverter) null, pathA2) : PropertyValuesHolder.ofFloat(new c.v.g(property2, pathA2), 0.0f, 1.0f));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(this, viewGroup, bitmapDrawable, view2, fB));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect = (Rect) sVar.a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) sVar2.a.get("android:changeBounds:bounds");
        int i4 = rect.left;
        int i5 = rect2.left;
        int i6 = rect.top;
        int i7 = rect2.top;
        int i8 = rect.right;
        int i9 = rect2.right;
        int i10 = rect.bottom;
        int i11 = rect2.bottom;
        int i12 = i8 - i4;
        int i13 = i10 - i6;
        int i14 = i9 - i5;
        int i15 = i11 - i7;
        Rect rect3 = (Rect) sVar.a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) sVar2.a.get("android:changeBounds:clip");
        if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
            i2 = 0;
        } else {
            i2 = (i4 == i5 && i6 == i7) ? 0 : 1;
            if (i8 != i9 || i10 != i11) {
                i2++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        if (this.K) {
            view = view2;
            b0.a(view, i4, i6, Math.max(i12, i14) + i4, Math.max(i13, i15) + i6);
            ObjectAnimator objectAnimatorA = (i4 == i5 && i6 == i7) ? null : b.a.a.a.a.a(view, S, this.F.a(i4, i6, i5, i7));
            if (rect3 == null) {
                i3 = 0;
                rect3 = new Rect(0, 0, i12, i13);
            } else {
                i3 = 0;
            }
            Rect rect5 = rect4 == null ? new Rect(i3, i3, i14, i15) : rect4;
            if (rect3.equals(rect5)) {
                objectAnimator = null;
            } else {
                c.h.l.p.a(view, rect3);
                c.v.i iVar = T;
                Object[] objArr = new Object[2];
                objArr[i3] = rect3;
                objArr[1] = rect5;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", iVar, objArr);
                objectAnimatorOfObject.addListener(new i(this, view, rect4, i5, i7, i9, i11));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorA = r.a(objectAnimatorA, objectAnimator);
        } else {
            view = view2;
            b0.a(view, i4, i6, i8, i10);
            if (i2 == 2) {
                if (i12 == i14 && i13 == i15) {
                    pathA = this.F.a(i4, i6, i5, i7);
                    property = S;
                } else {
                    k kVar = new k(view);
                    ObjectAnimator objectAnimatorA2 = b.a.a.a.a.a(kVar, O, this.F.a(i4, i6, i5, i7));
                    ObjectAnimator objectAnimatorA3 = b.a.a.a.a.a(kVar, P, this.F.a(i8, i10, i9, i11));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                    animatorSet.addListener(new h(this, kVar));
                    animatorA = animatorSet;
                }
            } else if (i4 == i5 && i6 == i7) {
                pathA = this.F.a(i8, i10, i9, i11);
                property = Q;
            } else {
                pathA = this.F.a(i4, i6, i5, i7);
                property = R;
            }
            animatorA = b.a.a.a.a.a(view, property, pathA);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            b.a.a.a.a.a(viewGroup4, true);
            a(new j(this, viewGroup4));
        }
        return animatorA;
    }

    @Override // c.v.k
    public void a(s sVar) {
        d(sVar);
    }

    @Override // c.v.k
    public String[] b() {
        return M;
    }

    @Override // c.v.k
    public void c(s sVar) {
        d(sVar);
    }

    public final void d(s sVar) {
        View view = sVar.f1519b;
        if (!c.h.l.p.y(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.a.put("android:changeBounds:parent", sVar.f1519b.getParent());
        if (this.L) {
            sVar.f1519b.getLocationInWindow(this.J);
            sVar.a.put("android:changeBounds:windowX", Integer.valueOf(this.J[0]));
            sVar.a.put("android:changeBounds:windowY", Integer.valueOf(this.J[1]));
        }
        if (this.K) {
            sVar.a.put("android:changeBounds:clip", Build.VERSION.SDK_INT >= 18 ? view.getClipBounds() : null);
        }
    }
}
