package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c.h.l.p;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import d.b.a.a.b.l.o;
import d.b.a.b.f;
import d.b.a.b.l0.c;
import d.b.a.b.l0.e;
import d.b.a.b.m.g;
import d.b.a.b.m.h;
import d.b.a.b.m.i;
import d.b.a.b.w.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f1661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1662e;
    public final int[] f;
    public float g;
    public float h;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f1664c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z, View view, View view2) {
            this.a = z;
            this.f1663b = view;
            this.f1664c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            this.f1663b.setVisibility(4);
            this.f1664c.setAlpha(1.0f);
            this.f1664c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a) {
                this.f1663b.setVisibility(0);
                this.f1664c.setAlpha(0.0f);
                this.f1664c.setVisibility(4);
            }
        }
    }

    public static class b {
        public g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f1665b;
    }

    public FabTransformationBehavior() {
        this.f1660c = new Rect();
        this.f1661d = new RectF();
        this.f1662e = new RectF();
        this.f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1660c = new Rect();
        this.f1661d = new RectF();
        this.f1662e = new RectF();
        this.f = new int[2];
    }

    public final float a(View view, View view2, i iVar) {
        float fCenterX;
        float fCenterX2;
        RectF rectF = this.f1661d;
        RectF rectF2 = this.f1662e;
        a(view, rectF);
        rectF.offset(this.g, this.h);
        a(view2, rectF2);
        float f = 0.0f;
        int i = iVar.a & 7;
        if (i == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i != 3) {
                if (i == 5) {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f + iVar.f2128b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f = fCenterX - fCenterX2;
        return f + iVar.f2128b;
    }

    public final float a(b bVar, h hVar, float f, float f2) {
        long j = hVar.a;
        long j2 = hVar.f2124b;
        h hVarA = bVar.a.a("expansion");
        return d.b.a.b.m.a.a(f, f2, hVar.a().getInterpolation((((hVarA.a + hVarA.f2124b) + 17) - j) / j2));
    }

    public final Pair<h, h> a(float f, float f2, boolean z, b bVar) {
        h hVarA;
        g gVar;
        String str;
        if (f == 0.0f || f2 == 0.0f) {
            hVarA = bVar.a.a("translationXLinear");
            gVar = bVar.a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            hVarA = bVar.a.a("translationXCurveDownwards");
            gVar = bVar.a;
            str = "translationYCurveDownwards";
        } else {
            hVarA = bVar.a.a("translationXCurveUpwards");
            gVar = bVar.a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(hVarA, gVar.a(str));
    }

    public final ViewGroup a(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public final void a(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        animatorCreateCircularReveal.setStartDelay(0L);
        animatorCreateCircularReveal.setDuration(j);
        list.add(animatorCreateCircularReveal);
    }

    public final void a(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void a(CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    public final float b(View view, View view2, i iVar) {
        float fCenterY;
        float fCenterY2;
        RectF rectF = this.f1661d;
        RectF rectF2 = this.f1662e;
        a(view, rectF);
        rectF.offset(this.g, this.h);
        a(view2, rectF2);
        float f = 0.0f;
        int i = iVar.a & 112;
        if (i == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i != 48) {
                if (i == 80) {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f + iVar.f2129c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f = fCenterY - fCenterY2;
        return f + iVar.f2129c;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01a7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet b(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ArrayList arrayList;
        h hVar;
        Animator animatorA;
        b bVar;
        d dVar;
        boolean z3;
        int i;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        View view3;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfInt2;
        ObjectAnimator objectAnimatorOfFloat4;
        Context context = view2.getContext();
        int i2 = z ? d.b.a.b.a.mtrl_fab_transformation_sheet_expand_spec : d.b.a.b.a.mtrl_fab_transformation_sheet_collapse_spec;
        b bVar3 = new b();
        bVar3.a = g.a(context, i2);
        bVar3.f1665b = new i(17, 0.0f, 0.0f);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            float fH = p.h(view2) - p.h(view);
            if (z) {
                if (!z2) {
                    view2.setTranslationZ(-fH);
                }
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
            } else {
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fH);
            }
            bVar3.a.a("elevation").a(objectAnimatorOfFloat4);
            arrayList2.add(objectAnimatorOfFloat4);
        }
        RectF rectF = this.f1661d;
        float fA = a(view, view2, bVar3.f1665b);
        float fB = b(view, view2, bVar3.f1665b);
        Pair<h, h> pairA = a(fA, fB, z, bVar3);
        h hVar2 = (h) pairA.first;
        h hVar3 = (h) pairA.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fA);
                view2.setTranslationY(-fB);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fA2 = a(bVar3, hVar2, -fA, 0.0f);
            float fA3 = a(bVar3, hVar3, -fB, 0.0f);
            Rect rect = this.f1660c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f1661d;
            rectF2.set(rect);
            RectF rectF3 = this.f1662e;
            a(view2, rectF3);
            rectF3.offset(fA2, fA3);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
            objectAnimatorOfFloat2 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fA);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fB);
        }
        hVar2.a(objectAnimatorOfFloat);
        hVar3.a(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat2);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fA4 = a(view, view2, bVar3.f1665b);
        float fB2 = b(view, view2, bVar3.f1665b);
        Pair<h, h> pairA2 = a(fA4, fB2, z, bVar3);
        h hVar4 = (h) pairA2.first;
        h hVar5 = (h) pairA2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            fA4 = this.g;
        }
        fArr[0] = fA4;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            fB2 = this.h;
        }
        fArr2[0] = fB2;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar4.a(objectAnimatorOfFloat7);
        hVar5.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z4 = view2 instanceof d;
        if (z4 && (view instanceof ImageView)) {
            d dVar2 = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.b.a.b.m.d.f2120b, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.b.a.b.m.d.f2120b, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new d.b.a.b.l0.a(this, view2));
                bVar3.a.a("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                arrayList = arrayList3;
                arrayList.add(new d.b.a.b.l0.b(this, dVar2, drawable));
            }
        } else {
            arrayList = arrayList3;
        }
        if (z4) {
            d dVar3 = (d) view2;
            i iVar = bVar3.f1665b;
            RectF rectF4 = this.f1661d;
            RectF rectF5 = this.f1662e;
            a(view, rectF4);
            rectF4.offset(this.g, this.h);
            a(view2, rectF5);
            rectF5.offset(-a(view, view2, iVar), 0.0f);
            float fCenterX = rectF4.centerX() - rectF5.left;
            i iVar2 = bVar3.f1665b;
            RectF rectF6 = this.f1661d;
            RectF rectF7 = this.f1662e;
            a(view, rectF6);
            rectF6.offset(this.g, this.h);
            a(view2, rectF7);
            rectF7.offset(0.0f, -b(view, view2, iVar2));
            float fCenterY = rectF6.centerY() - rectF7.top;
            ((FloatingActionButton) view).a(this.f1660c);
            float fWidth2 = this.f1660c.width() / 2.0f;
            h hVarA = bVar3.a.a("expansion");
            if (z) {
                if (!z2) {
                    dVar3.setRevealInfo(new d.e(fCenterX, fCenterY, fWidth2));
                }
                if (z2) {
                    fWidth2 = dVar3.getRevealInfo().f2185c;
                }
                float fA5 = o.a(fCenterX, fCenterY, 0.0f, 0.0f);
                float fA6 = o.a(fCenterX, fCenterY, fWidth, 0.0f);
                float fA7 = o.a(fCenterX, fCenterY, fWidth, fHeight);
                float fA8 = o.a(fCenterX, fCenterY, 0.0f, fHeight);
                if (fA5 <= fA6 || fA5 <= fA7 || fA5 <= fA8) {
                    fA5 = (fA6 <= fA7 || fA6 <= fA8) ? fA7 > fA8 ? fA7 : fA8 : fA6;
                }
                Animator animatorA2 = o.a(dVar3, fCenterX, fCenterY, fA5);
                animatorA2.addListener(new c(this, dVar3));
                animatorA = animatorA2;
                hVar = hVarA;
                a(view2, hVarA.a, (int) fCenterX, (int) fCenterY, fWidth2, arrayList2);
                bVar = bVar3;
                dVar = dVar3;
            } else {
                hVar = hVarA;
                float f = dVar3.getRevealInfo().f2185c;
                animatorA = o.a(dVar3, fCenterX, fCenterY, fWidth2);
                int i3 = (int) fCenterX;
                int i4 = (int) fCenterY;
                d dVar4 = dVar3;
                a(view2, hVar.a, i3, i4, f, arrayList2);
                long j = hVar.a;
                long j2 = hVar.f2124b;
                g gVar = bVar3.a;
                int i5 = gVar.a.f854d;
                b bVar4 = bVar3;
                long jMax = 0;
                int i6 = 0;
                while (i6 < i5) {
                    int i7 = i5;
                    h hVarE = gVar.a.e(i6);
                    jMax = Math.max(jMax, hVarE.a + hVarE.f2124b);
                    i6++;
                    i5 = i7;
                    dVar4 = dVar4;
                    bVar4 = bVar4;
                    gVar = gVar;
                }
                bVar = bVar4;
                dVar = dVar4;
                if (Build.VERSION.SDK_INT >= 21) {
                    long j3 = j + j2;
                    if (j3 < jMax) {
                        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i3, i4, fWidth2, fWidth2);
                        animatorCreateCircularReveal.setStartDelay(j3);
                        animatorCreateCircularReveal.setDuration(jMax - j3);
                        arrayList2.add(animatorCreateCircularReveal);
                    }
                }
            }
            Animator animator = animatorA;
            hVar.a(animator);
            arrayList2.add(animator);
            arrayList.add(new d.b.a.b.w.a(dVar));
        } else {
            bVar = bVar3;
        }
        if (z4 == 0) {
            z3 = z;
            bVar2 = bVar;
            i = 1;
        } else {
            d dVar5 = (d) view2;
            ColorStateList colorStateListE = p.e(view);
            int colorForState = colorStateListE != null ? colorStateListE.getColorForState(view.getDrawableState(), colorStateListE.getDefaultColor()) : 0;
            int i8 = 16777215 & colorForState;
            z3 = z;
            if (z3) {
                if (!z2) {
                    dVar5.setCircularRevealScrimColor(colorForState);
                }
                i = 1;
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar5, d.C0082d.a, i8);
            } else {
                i = 1;
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar5, d.C0082d.a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(d.b.a.b.m.b.a);
            bVar2 = bVar;
            bVar2.a.a("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if ((view2 instanceof ViewGroup) && !(z4 && d.b.a.b.w.c.a == 0)) {
            View viewFindViewById = view2.findViewById(f.mtrl_child_content_container);
            View childAt = viewFindViewById;
            if (viewFindViewById != null) {
                view3 = childAt;
            } else if ((view2 instanceof e) || (view2 instanceof d.b.a.b.l0.d)) {
                childAt = ((ViewGroup) view2).getChildAt(0);
                view3 = childAt;
            } else {
                view3 = view2;
            }
            ViewGroup viewGroupA = a(view3);
            if (viewGroupA != null) {
                if (z3) {
                    if (!z2) {
                        d.b.a.b.m.c.a.set(viewGroupA, Float.valueOf(0.0f));
                    }
                    Property<ViewGroup, Float> property3 = d.b.a.b.m.c.a;
                    float[] fArr3 = new float[i];
                    fArr3[0] = 1.0f;
                    objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroupA, property3, fArr3);
                } else {
                    Property<ViewGroup, Float> property4 = d.b.a.b.m.c.a;
                    float[] fArr4 = new float[i];
                    fArr4[0] = 0.0f;
                    objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroupA, property4, fArr4);
                }
                bVar2.a.a("contentFade").a(objectAnimatorOfFloat3);
                arrayList2.add(objectAnimatorOfFloat3);
            }
        } else {
            this = this;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        o.a(animatorSet, (List<Animator>) arrayList2);
        animatorSet.addListener(new a(this, z3, view2, view));
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i9));
        }
        return animatorSet;
    }
}
