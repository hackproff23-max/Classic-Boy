package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import c.b.q.f;
import c.h.l.p;
import d.b.a.a.b.l.o;
import d.b.a.b.c0.j;
import d.b.a.b.h0.g;
import d.b.a.b.h0.n;
import d.b.a.b.k;
import d.b.a.b.l;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, n {
    public static final int[] p = {R.attr.state_checkable};
    public static final int[] q = {R.attr.state_checked};
    public static final int r = k.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.b.a.b.s.a f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<a> f1621e;
    public b f;
    public PorterDuff.Mode g;
    public ColorStateList h;
    public Drawable i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;

    public interface a {
        void a(MaterialButton materialButton, boolean z);
    }

    public interface b {
        void a(MaterialButton materialButton, boolean z);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.b.a.b.b.materialButtonStyle);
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
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        Drawable insetDrawable;
        super(j.b(context, attributeSet, i, r), attributeSet, i);
        this.f1621e = new LinkedHashSet<>();
        this.m = false;
        this.n = false;
        Context context2 = getContext();
        TypedArray typedArrayB = j.b(context2, attributeSet, l.MaterialButton, i, r, new int[0]);
        this.l = typedArrayB.getDimensionPixelSize(l.MaterialButton_iconPadding, 0);
        this.g = o.a(typedArrayB.getInt(l.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.h = o.a(getContext(), typedArrayB, l.MaterialButton_iconTint);
        this.i = o.b(getContext(), typedArrayB, l.MaterialButton_icon);
        this.o = typedArrayB.getInteger(l.MaterialButton_iconGravity, 1);
        this.j = typedArrayB.getDimensionPixelSize(l.MaterialButton_iconSize, 0);
        d.b.a.b.s.a aVar = new d.b.a.b.s.a(this, d.b.a.b.h0.j.a(context2, attributeSet, i, r).a());
        this.f1620d = aVar;
        if (aVar == null) {
            throw null;
        }
        aVar.f2178c = typedArrayB.getDimensionPixelOffset(l.MaterialButton_android_insetLeft, 0);
        aVar.f2179d = typedArrayB.getDimensionPixelOffset(l.MaterialButton_android_insetRight, 0);
        aVar.f2180e = typedArrayB.getDimensionPixelOffset(l.MaterialButton_android_insetTop, 0);
        aVar.f = typedArrayB.getDimensionPixelOffset(l.MaterialButton_android_insetBottom, 0);
        if (typedArrayB.hasValue(l.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArrayB.getDimensionPixelSize(l.MaterialButton_cornerRadius, -1);
            aVar.g = dimensionPixelSize;
            aVar.a(aVar.f2177b.a(dimensionPixelSize));
            aVar.p = true;
        }
        aVar.h = typedArrayB.getDimensionPixelSize(l.MaterialButton_strokeWidth, 0);
        aVar.i = o.a(typedArrayB.getInt(l.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        aVar.j = o.a(aVar.a.getContext(), typedArrayB, l.MaterialButton_backgroundTint);
        aVar.k = o.a(aVar.a.getContext(), typedArrayB, l.MaterialButton_strokeColor);
        aVar.l = o.a(aVar.a.getContext(), typedArrayB, l.MaterialButton_rippleColor);
        aVar.q = typedArrayB.getBoolean(l.MaterialButton_android_checkable, false);
        int dimensionPixelSize2 = typedArrayB.getDimensionPixelSize(l.MaterialButton_elevation, 0);
        int iP = p.p(aVar.a);
        int paddingTop = aVar.a.getPaddingTop();
        int iO = p.o(aVar.a);
        int paddingBottom = aVar.a.getPaddingBottom();
        MaterialButton materialButton = aVar.a;
        g gVar = new g(aVar.f2177b);
        gVar.a(aVar.a.getContext());
        b.a.a.a.a.a((Drawable) gVar, aVar.j);
        PorterDuff.Mode mode = aVar.i;
        if (mode != null) {
            b.a.a.a.a.a((Drawable) gVar, mode);
        }
        gVar.a(aVar.h, aVar.k);
        g gVar2 = new g(aVar.f2177b);
        gVar2.setTint(0);
        gVar2.a(aVar.h, aVar.n ? o.a((View) aVar.a, d.b.a.b.b.colorSurface) : 0);
        if (d.b.a.b.s.a.s) {
            g gVar3 = new g(aVar.f2177b);
            aVar.m = gVar3;
            b.a.a.a.a.b(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(d.b.a.b.f0.b.a(aVar.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), aVar.f2178c, aVar.f2180e, aVar.f2179d, aVar.f), aVar.m);
            aVar.r = rippleDrawable;
            z = true;
            insetDrawable = rippleDrawable;
        } else {
            d.b.a.b.f0.a aVar2 = new d.b.a.b.f0.a(aVar.f2177b);
            aVar.m = aVar2;
            b.a.a.a.a.a((Drawable) aVar2, d.b.a.b.f0.b.a(aVar.l));
            z = true;
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, aVar.m});
            aVar.r = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, aVar.f2178c, aVar.f2180e, aVar.f2179d, aVar.f);
        }
        materialButton.setInternalBackground(insetDrawable);
        g gVarB = aVar.b();
        if (gVarB != null) {
            gVarB.a(dimensionPixelSize2);
        }
        p.a(aVar.a, iP + aVar.f2178c, paddingTop + aVar.f2180e, iO + aVar.f2179d, paddingBottom + aVar.f);
        typedArrayB.recycle();
        setCompoundDrawablePadding(this.l);
        a(this.i == null ? false : z);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    public final void a(boolean z) {
        Drawable drawable = this.i;
        boolean z2 = false;
        if (drawable != null) {
            Drawable drawableMutate = b.a.a.a.a.e(drawable).mutate();
            this.i = drawableMutate;
            b.a.a.a.a.a(drawableMutate, this.h);
            PorterDuff.Mode mode = this.g;
            if (mode != null) {
                b.a.a.a.a.a(this.i, mode);
            }
            int intrinsicWidth = this.j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.i;
            int i = this.k;
            drawable2.setBounds(i, 0, intrinsicWidth + i, intrinsicHeight);
        }
        int i2 = this.o;
        boolean z3 = i2 == 1 || i2 == 2;
        if (z) {
            Drawable drawable3 = this.i;
            if (z3) {
                b.a.a.a.a.a(this, drawable3, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            } else {
                b.a.a.a.a.a(this, (Drawable) null, (Drawable) null, drawable3, (Drawable) null);
                return;
            }
        }
        Drawable[] drawableArrA = b.a.a.a.a.a((TextView) this);
        Drawable drawable4 = drawableArrA[0];
        Drawable drawable5 = drawableArrA[2];
        if ((z3 && drawable4 != this.i) || (!z3 && drawable5 != this.i)) {
            z2 = true;
        }
        if (z2) {
            Drawable drawable6 = this.i;
            if (z3) {
                b.a.a.a.a.a(this, drawable6, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                b.a.a.a.a.a(this, (Drawable) null, (Drawable) null, drawable6, (Drawable) null);
            }
        }
    }

    public boolean a() {
        d.b.a.b.s.a aVar = this.f1620d;
        return aVar != null && aVar.q;
    }

    public final boolean b() {
        d.b.a.b.s.a aVar = this.f1620d;
        return (aVar == null || aVar.o) ? false : true;
    }

    public final void c() {
        if (this.i == null || getLayout() == null) {
            return;
        }
        int i = this.o;
        if (i == 1 || i == 3) {
            this.k = 0;
            a(false);
            return;
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        int iMin = Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
        int intrinsicWidth = this.j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.i.getIntrinsicWidth();
        }
        int measuredWidth = (((((getMeasuredWidth() - iMin) - p.o(this)) - intrinsicWidth) - this.l) - p.p(this)) / 2;
        if ((p.l(this) == 1) != (this.o == 4)) {
            measuredWidth = -measuredWidth;
        }
        if (this.k != measuredWidth) {
            this.k = measuredWidth;
            a(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.f1620d.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.i;
    }

    public int getIconGravity() {
        return this.o;
    }

    public int getIconPadding() {
        return this.l;
    }

    public int getIconSize() {
        return this.j;
    }

    public ColorStateList getIconTint() {
        return this.h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.g;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f1620d.l;
        }
        return null;
    }

    public d.b.a.b.h0.j getShapeAppearanceModel() {
        if (b()) {
            return this.f1620d.f2177b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f1620d.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f1620d.h;
        }
        return 0;
    }

    @Override // c.b.q.f, c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f1620d.j : super.getSupportBackgroundTintList();
    }

    @Override // c.b.q.f, c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f1620d.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.m;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o.a((View) this, this.f1620d.b());
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (a()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        if (this.m) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // c.b.q.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.m);
    }

    @Override // c.b.q.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(this.m);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // c.b.q.f, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d.b.a.b.s.a aVar;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT != 21 || (aVar = this.f1620d) == null) {
            return;
        }
        int i5 = i4 - i2;
        int i6 = i3 - i;
        Drawable drawable = aVar.m;
        if (drawable != null) {
            drawable.setBounds(aVar.f2178c, aVar.f2180e, i6 - aVar.f2179d, i5 - aVar.f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    @Override // c.b.q.f, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        c();
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!b()) {
            super.setBackgroundColor(i);
            return;
        }
        d.b.a.b.s.a aVar = this.f1620d;
        if (aVar.b() != null) {
            aVar.b().setTint(i);
        }
    }

    @Override // c.b.q.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (b()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "Do not set the background; MaterialButton manages its own background drawable.");
            d.b.a.b.s.a aVar = this.f1620d;
            aVar.o = true;
            aVar.a.setSupportBackgroundTintList(aVar.j);
            aVar.a.setSupportBackgroundTintMode(aVar.i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // c.b.q.f, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.f1620d.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.m != z) {
            this.m = z;
            refreshDrawableState();
            if (this.n) {
                return;
            }
            this.n = true;
            Iterator<a> it = this.f1621e.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.m);
            }
            this.n = false;
        }
    }

    public void setCornerRadius(int i) {
        if (b()) {
            d.b.a.b.s.a aVar = this.f1620d;
            if (aVar.p && aVar.g == i) {
                return;
            }
            aVar.g = i;
            aVar.p = true;
            aVar.a(aVar.f2177b.a(i));
        }
    }

    public void setCornerRadiusResource(int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (b()) {
            g gVarB = this.f1620d.b();
            g.b bVar = gVarB.f2044b;
            if (bVar.o != f) {
                bVar.o = f;
                gVarB.j();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.i != drawable) {
            this.i = drawable;
            a(true);
        }
    }

    public void setIconGravity(int i) {
        if (this.o != i) {
            this.o = i;
            c();
        }
    }

    public void setIconPadding(int i) {
        if (this.l != i) {
            this.l = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.j != i) {
            this.j = i;
            a(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            a(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.g != mode) {
            this.g = mode;
            a(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(c.b.l.a.a.b(getContext(), i));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            d.b.a.b.s.a aVar = this.f1620d;
            if (aVar.l != colorStateList) {
                aVar.l = colorStateList;
                if (d.b.a.b.s.a.s && (aVar.a.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) aVar.a.getBackground()).setColor(d.b.a.b.f0.b.a(colorStateList));
                } else {
                    if (d.b.a.b.s.a.s || !(aVar.a.getBackground() instanceof d.b.a.b.f0.a)) {
                        return;
                    }
                    ((d.b.a.b.f0.a) aVar.a.getBackground()).setTintList(d.b.a.b.f0.b.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (b()) {
            setRippleColor(c.b.l.a.a.b(getContext(), i));
        }
    }

    @Override // d.b.a.b.h0.n
    public void setShapeAppearanceModel(d.b.a.b.h0.j jVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f1620d.a(jVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            d.b.a.b.s.a aVar = this.f1620d;
            aVar.n = z;
            aVar.d();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            d.b.a.b.s.a aVar = this.f1620d;
            if (aVar.k != colorStateList) {
                aVar.k = colorStateList;
                aVar.d();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (b()) {
            setStrokeColor(c.b.l.a.a.b(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (b()) {
            d.b.a.b.s.a aVar = this.f1620d;
            if (aVar.h != i) {
                aVar.h = i;
                aVar.d();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // c.b.q.f, c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        d.b.a.b.s.a aVar = this.f1620d;
        if (aVar.j != colorStateList) {
            aVar.j = colorStateList;
            if (aVar.b() != null) {
                b.a.a.a.a.a((Drawable) aVar.b(), aVar.j);
            }
        }
    }

    @Override // c.b.q.f, c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        d.b.a.b.s.a aVar = this.f1620d;
        if (aVar.i != mode) {
            aVar.i = mode;
            if (aVar.b() == null || aVar.i == null) {
                return;
            }
            b.a.a.a.a.a((Drawable) aVar.b(), aVar.i);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.m);
    }
}
