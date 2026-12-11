package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c.b.q.g;
import c.h.j.e;
import c.h.l.p;
import com.portableandroid.classicboy.EmuFunction;
import d.b.a.a.b.l.o;
import d.b.a.b.e0.d;
import d.b.a.b.h0.n;
import d.b.a.b.j;
import d.b.a.b.k;
import d.b.a.b.l;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends g implements d.b.a.b.v.b.a, n {
    public static final Rect u = new Rect();
    public static final int[] v = {R.attr.state_selected};
    public static final int[] w = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d.b.a.b.v.b f1622e;
    public InsetDrawable f;
    public RippleDrawable g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public final b q;
    public final Rect r;
    public final RectF s;
    public final d t;

    public class a extends d {
        public a() {
        }

        @Override // d.b.a.b.e0.d
        public void a(int i) {
        }

        @Override // d.b.a.b.e0.d
        public void a(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            d.b.a.b.v.b bVar = chip.f1622e;
            chip.setText(bVar.C0 ? bVar.E : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends c.j.b.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // c.j.b.a
        public void a(int i, c.h.l.z.b bVar) {
            if (i != 1) {
                bVar.a.setContentDescription("");
                bVar.a.setBoundsInParent(Chip.u);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = j.mtrl_chip_close_icon_content_description;
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                closeIconContentDescription = context.getString(i2, objArr).trim();
            }
            bVar.a.setContentDescription(closeIconContentDescription);
            bVar.a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            bVar.a(c.h.l.z.b.a.f1107e);
            bVar.a.setEnabled(Chip.this.isEnabled());
        }

        @Override // c.j.b.a
        public void a(List<Integer> list) {
            boolean z = false;
            list.add(0);
            if (Chip.this.b()) {
                d.b.a.b.v.b bVar = Chip.this.f1622e;
                if (bVar != null && bVar.J) {
                    z = true;
                }
                if (z) {
                    list.add(1);
                }
            }
        }

        @Override // c.j.b.a
        public boolean a(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.q.a(1, 1);
                }
            }
            return z;
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.b.a.b.b.chipStyle);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x025e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x030b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0318  */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        TextUtils.TruncateAt truncateAt;
        TypedArray typedArrayB;
        boolean zHasValue;
        b bVar;
        int resourceId;
        super(context, attributeSet, i);
        this.r = new Rect();
        this.s = new RectF();
        this.t = new a();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        int i2 = k.Widget_MaterialComponents_Chip_Action;
        d.b.a.b.v.b bVar2 = new d.b.a.b.v.b(context, attributeSet, i, i2);
        TypedArray typedArrayB2 = d.b.a.b.c0.j.b(bVar2.c0, attributeSet, l.Chip, i, i2, new int[0]);
        bVar2.E0 = typedArrayB2.hasValue(l.Chip_shapeAppearance);
        ColorStateList colorStateListA = o.a(bVar2.c0, typedArrayB2, l.Chip_chipSurfaceColor);
        if (bVar2.x != colorStateListA) {
            bVar2.x = colorStateListA;
            bVar2.onStateChange(bVar2.getState());
        }
        bVar2.c(o.a(bVar2.c0, typedArrayB2, l.Chip_chipBackgroundColor));
        bVar2.f(typedArrayB2.getDimension(l.Chip_chipMinHeight, 0.0f));
        if (typedArrayB2.hasValue(l.Chip_chipCornerRadius)) {
            bVar2.c(typedArrayB2.getDimension(l.Chip_chipCornerRadius, 0.0f));
        }
        bVar2.e(o.a(bVar2.c0, typedArrayB2, l.Chip_chipStrokeColor));
        bVar2.h(typedArrayB2.getDimension(l.Chip_chipStrokeWidth, 0.0f));
        bVar2.g(o.a(bVar2.c0, typedArrayB2, l.Chip_rippleColor));
        bVar2.a(typedArrayB2.getText(l.Chip_android_text));
        Context context2 = bVar2.c0;
        int i3 = l.Chip_android_textAppearance;
        bVar2.a((!typedArrayB2.hasValue(i3) || (resourceId = typedArrayB2.getResourceId(i3, 0)) == 0) ? null : new d.b.a.b.e0.b(context2, resourceId));
        int i4 = typedArrayB2.getInt(l.Chip_android_ellipsize, 0);
        if (i4 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                bVar2.c(typedArrayB2.getBoolean(l.Chip_chipIconVisible, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    bVar2.c(typedArrayB2.getBoolean(l.Chip_chipIconEnabled, false));
                }
                bVar2.c(o.b(bVar2.c0, typedArrayB2, l.Chip_chipIcon));
                bVar2.d(o.a(bVar2.c0, typedArrayB2, l.Chip_chipIconTint));
                bVar2.e(typedArrayB2.getDimension(l.Chip_chipIconSize, 0.0f));
                bVar2.d(typedArrayB2.getBoolean(l.Chip_closeIconVisible, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    bVar2.d(typedArrayB2.getBoolean(l.Chip_closeIconEnabled, false));
                }
                bVar2.d(o.b(bVar2.c0, typedArrayB2, l.Chip_closeIcon));
                bVar2.f(o.a(bVar2.c0, typedArrayB2, l.Chip_closeIconTint));
                bVar2.j(typedArrayB2.getDimension(l.Chip_closeIconSize, 0.0f));
                bVar2.a(typedArrayB2.getBoolean(l.Chip_android_checkable, false));
                bVar2.b(typedArrayB2.getBoolean(l.Chip_checkedIconVisible, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    bVar2.b(typedArrayB2.getBoolean(l.Chip_checkedIconEnabled, false));
                }
                bVar2.b(o.b(bVar2.c0, typedArrayB2, l.Chip_checkedIcon));
                bVar2.S = d.b.a.b.m.g.a(bVar2.c0, typedArrayB2, l.Chip_showMotionSpec);
                bVar2.T = d.b.a.b.m.g.a(bVar2.c0, typedArrayB2, l.Chip_hideMotionSpec);
                bVar2.g(typedArrayB2.getDimension(l.Chip_chipStartPadding, 0.0f));
                bVar2.m(typedArrayB2.getDimension(l.Chip_iconStartPadding, 0.0f));
                bVar2.l(typedArrayB2.getDimension(l.Chip_iconEndPadding, 0.0f));
                bVar2.o(typedArrayB2.getDimension(l.Chip_textStartPadding, 0.0f));
                bVar2.n(typedArrayB2.getDimension(l.Chip_textEndPadding, 0.0f));
                bVar2.k(typedArrayB2.getDimension(l.Chip_closeIconStartPadding, 0.0f));
                bVar2.i(typedArrayB2.getDimension(l.Chip_closeIconEndPadding, 0.0f));
                bVar2.d(typedArrayB2.getDimension(l.Chip_chipEndPadding, 0.0f));
                bVar2.D0 = typedArrayB2.getDimensionPixelSize(l.Chip_android_maxWidth, Integer.MAX_VALUE);
                typedArrayB2.recycle();
                if (attributeSet != null) {
                    TypedArray typedArrayB3 = d.b.a.b.c0.j.b(context, attributeSet, l.Chip, i, k.Widget_MaterialComponents_Chip_Action, new int[0]);
                    this.n = typedArrayB3.getBoolean(l.Chip_ensureMinTouchTargetSize, false);
                    this.p = (int) Math.ceil(typedArrayB3.getDimension(l.Chip_chipMinTouchTargetSize, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                    typedArrayB3.recycle();
                }
                setChipDrawable(bVar2);
                bVar2.a(p.h(this));
                typedArrayB = d.b.a.b.c0.j.b(context, attributeSet, l.Chip, i, k.Widget_MaterialComponents_Chip_Action, new int[0]);
                if (Build.VERSION.SDK_INT < 23) {
                    setTextColor(o.a(context, typedArrayB, l.Chip_android_textColor));
                }
                zHasValue = typedArrayB.hasValue(l.Chip_shapeAppearance);
                typedArrayB.recycle();
                bVar = new b(this);
                this.q = bVar;
                if (Build.VERSION.SDK_INT >= 24) {
                    p.a(this, bVar);
                } else {
                    e();
                }
                if (!zHasValue && Build.VERSION.SDK_INT >= 21) {
                    setOutlineProvider(new d.b.a.b.v.a(this));
                }
                setChecked(this.j);
                setText(bVar2.E);
                setEllipsize(bVar2.B0);
                setIncludeFontPadding(false);
                i();
                if (!this.f1622e.C0) {
                    setSingleLine();
                }
                setGravity(8388627);
                h();
                if (this.n) {
                    setMinHeight(this.p);
                }
                this.o = p.l(this);
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        bVar2.B0 = truncateAt;
        bVar2.c(typedArrayB2.getBoolean(l.Chip_chipIconVisible, false));
        if (attributeSet != null) {
            bVar2.c(typedArrayB2.getBoolean(l.Chip_chipIconEnabled, false));
        }
        bVar2.c(o.b(bVar2.c0, typedArrayB2, l.Chip_chipIcon));
        bVar2.d(o.a(bVar2.c0, typedArrayB2, l.Chip_chipIconTint));
        bVar2.e(typedArrayB2.getDimension(l.Chip_chipIconSize, 0.0f));
        bVar2.d(typedArrayB2.getBoolean(l.Chip_closeIconVisible, false));
        if (attributeSet != null) {
            bVar2.d(typedArrayB2.getBoolean(l.Chip_closeIconEnabled, false));
        }
        bVar2.d(o.b(bVar2.c0, typedArrayB2, l.Chip_closeIcon));
        bVar2.f(o.a(bVar2.c0, typedArrayB2, l.Chip_closeIconTint));
        bVar2.j(typedArrayB2.getDimension(l.Chip_closeIconSize, 0.0f));
        bVar2.a(typedArrayB2.getBoolean(l.Chip_android_checkable, false));
        bVar2.b(typedArrayB2.getBoolean(l.Chip_checkedIconVisible, false));
        if (attributeSet != null) {
            bVar2.b(typedArrayB2.getBoolean(l.Chip_checkedIconEnabled, false));
        }
        bVar2.b(o.b(bVar2.c0, typedArrayB2, l.Chip_checkedIcon));
        bVar2.S = d.b.a.b.m.g.a(bVar2.c0, typedArrayB2, l.Chip_showMotionSpec);
        bVar2.T = d.b.a.b.m.g.a(bVar2.c0, typedArrayB2, l.Chip_hideMotionSpec);
        bVar2.g(typedArrayB2.getDimension(l.Chip_chipStartPadding, 0.0f));
        bVar2.m(typedArrayB2.getDimension(l.Chip_iconStartPadding, 0.0f));
        bVar2.l(typedArrayB2.getDimension(l.Chip_iconEndPadding, 0.0f));
        bVar2.o(typedArrayB2.getDimension(l.Chip_textStartPadding, 0.0f));
        bVar2.n(typedArrayB2.getDimension(l.Chip_textEndPadding, 0.0f));
        bVar2.k(typedArrayB2.getDimension(l.Chip_closeIconStartPadding, 0.0f));
        bVar2.i(typedArrayB2.getDimension(l.Chip_closeIconEndPadding, 0.0f));
        bVar2.d(typedArrayB2.getDimension(l.Chip_chipEndPadding, 0.0f));
        bVar2.D0 = typedArrayB2.getDimensionPixelSize(l.Chip_android_maxWidth, Integer.MAX_VALUE);
        typedArrayB2.recycle();
        if (attributeSet != null) {
            TypedArray typedArrayB4 = d.b.a.b.c0.j.b(context, attributeSet, l.Chip, i, k.Widget_MaterialComponents_Chip_Action, new int[0]);
            this.n = typedArrayB4.getBoolean(l.Chip_ensureMinTouchTargetSize, false);
            this.p = (int) Math.ceil(typedArrayB4.getDimension(l.Chip_chipMinTouchTargetSize, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
            typedArrayB4.recycle();
        }
        setChipDrawable(bVar2);
        bVar2.a(p.h(this));
        typedArrayB = d.b.a.b.c0.j.b(context, attributeSet, l.Chip, i, k.Widget_MaterialComponents_Chip_Action, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(o.a(context, typedArrayB, l.Chip_android_textColor));
        }
        zHasValue = typedArrayB.hasValue(l.Chip_shapeAppearance);
        typedArrayB.recycle();
        bVar = new b(this);
        this.q = bVar;
        if (Build.VERSION.SDK_INT >= 24) {
            p.a(this, bVar);
        } else {
            e();
        }
        if (!zHasValue) {
            setOutlineProvider(new d.b.a.b.v.a(this));
        }
        setChecked(this.j);
        setText(bVar2.E);
        setEllipsize(bVar2.B0);
        setIncludeFontPadding(false);
        i();
        if (!this.f1622e.C0) {
            setSingleLine();
        }
        setGravity(8388627);
        h();
        if (this.n) {
            setMinHeight(this.p);
        }
        this.o = p.l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.s.setEmpty();
        if (b()) {
            d.b.a.b.v.b bVar = this.f1622e;
            bVar.c(bVar.getBounds(), this.s);
        }
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.r.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.r;
    }

    private d.b.a.b.e0.b getTextAppearance() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.j0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.l != z) {
            this.l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
        }
    }

    @Override // d.b.a.b.v.b.a
    public void a() {
        a(this.p);
        f();
        h();
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public boolean a(int i) {
        this.p = i;
        if (!this.n) {
            d();
            return false;
        }
        int iMax = Math.max(0, i - ((int) this.f1622e.z));
        int iMax2 = Math.max(0, i - this.f1622e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            d();
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f = new InsetDrawable((Drawable) this.f1622e, i2, i3, i2, i3);
        return true;
    }

    public final boolean b() {
        d.b.a.b.v.b bVar = this.f1622e;
        return (bVar == null || bVar.n() == null) ? false : true;
    }

    public boolean c() {
        d.b.a.b.v.b bVar = this.f1622e;
        return bVar != null && bVar.P;
    }

    public final void d() {
        if (this.f != null) {
            this.f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int i;
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = c.j.b.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.q)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = c.j.b.a.class.getDeclaredMethod("f", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.q, Integer.valueOf(RecyclerView.UNDEFINED_DURATION));
                    z = true;
                } else {
                    z = false;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            }
        } else {
            z = false;
        }
        if (!z) {
            b bVar = this.q;
            if (bVar.h.isEnabled() && bVar.h.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    int i2 = (Chip.this.b() && Chip.this.getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY())) ? 1 : 0;
                    int i3 = bVar.m;
                    if (i3 != i2) {
                        bVar.m = i2;
                        bVar.a(i2, 128);
                        bVar.a(i3, 256);
                    }
                    if (i2 != Integer.MIN_VALUE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (action == 10 && (i = bVar.m) != Integer.MIN_VALUE) {
                    if (i != Integer.MIN_VALUE) {
                        bVar.m = RecyclerView.UNDEFINED_DURATION;
                        bVar.a(RecyclerView.UNDEFINED_DURATION, 128);
                        bVar.a(i, 256);
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!z2 && !super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        b bVar = this.q;
        if (bVar == null) {
            throw null;
        }
        boolean zA = false;
        int i2 = 0;
        zA = false;
        zA = false;
        zA = false;
        zA = false;
        zA = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i2 < repeatCount && bVar.a(i3, (Rect) null)) {
                                    i2++;
                                    z = true;
                                }
                                zA = z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = bVar.l;
                                if (i != Integer.MIN_VALUE) {
                                    bVar.a(i, 16, (Bundle) null);
                                }
                                zA = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = bVar.l;
                    if (i != Integer.MIN_VALUE) {
                        bVar.a(i, 16, (Bundle) null);
                    }
                    zA = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zA = bVar.a(2, (Rect) null);
            } else if (keyEvent.hasModifiers(1)) {
                zA = bVar.a(1, (Rect) null);
            }
        }
        if (!zA || this.q.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // c.b.q.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d.b.a.b.v.b bVar = this.f1622e;
        boolean zB = false;
        int i = 0;
        zB = false;
        if (bVar != null && d.b.a.b.v.b.f(bVar.K)) {
            d.b.a.b.v.b bVar2 = this.f1622e;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.m) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.l) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.k) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.m) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.l) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.k) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            zB = bVar2.b(iArr);
        }
        if (zB) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001d  */
    public final void e() {
        b bVar;
        if (Build.VERSION.SDK_INT >= 24) {
            return;
        }
        if (b()) {
            d.b.a.b.v.b bVar2 = this.f1622e;
            if (bVar2 != null && bVar2.J) {
                bVar = this.q;
            } else {
                bVar = null;
            }
        } else {
            bVar = null;
        }
        p.a(this, bVar);
    }

    public final void f() {
        if (d.b.a.b.f0.b.a) {
            g();
            return;
        }
        this.f1622e.e(true);
        p.a(this, getBackgroundDrawable());
        if (getBackgroundDrawable() == this.f && this.f1622e.getCallback() == null) {
            this.f1622e.setCallback(this.f);
        }
    }

    public final void g() {
        this.g = new RippleDrawable(d.b.a.b.f0.b.a(this.f1622e.D), getBackgroundDrawable(), null);
        this.f1622e.e(false);
        p.a(this, this.g);
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.f1622e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.R;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.m();
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f1622e;
    }

    public float getChipEndPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.b0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || (drawable = bVar.G) == null) {
            return null;
        }
        return b.a.a.a.a.d(drawable);
    }

    public float getChipIconSize() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.U;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.n();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.O;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.a0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.N;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.M;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.B0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.q;
        if (bVar.l == 1 || bVar.k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public d.b.a.b.m.g getHideMotionSpec() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.T;
        }
        return null;
    }

    public float getIconEndPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.W;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.V;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.D;
        }
        return null;
    }

    public d.b.a.b.h0.j getShapeAppearanceModel() {
        return this.f1622e.f2044b.a;
    }

    public d.b.a.b.m.g getShowMotionSpec() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.S;
        }
        return null;
    }

    public float getTextEndPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.Y;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            return bVar.X;
        }
        return 0.0f;
    }

    public final void h() {
        d.b.a.b.v.b bVar;
        if (TextUtils.isEmpty(getText()) || (bVar = this.f1622e) == null) {
            return;
        }
        int iL = (int) (bVar.l() + bVar.b0 + bVar.Y);
        d.b.a.b.v.b bVar2 = this.f1622e;
        p.a(this, (int) (bVar2.k() + bVar2.U + bVar2.X), getPaddingTop(), iL, getPaddingBottom());
    }

    public final void i() {
        TextPaint paint = getPaint();
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        d.b.a.b.e0.b textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.a(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o.a((View) this, (d.b.a.b.h0.g) this.f1622e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        if (c()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        b bVar = this.q;
        int i2 = bVar.l;
        if (i2 != Integer.MIN_VALUE) {
            bVar.b(i2);
        }
        if (z) {
            bVar.a(i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (c() || isClickable()) {
            str = c() ? "android.widget.CompoundButton" : "android.widget.Button";
        } else {
            str = "android.view.View";
        }
        accessibilityNodeInfo.setClassName(str);
        accessibilityNodeInfo.setCheckable(c());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), EmuFunction.CB_SIGNAL_GROUP_COMMAND);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.o != i) {
            this.o = i;
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.q.a(1, 1);
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // c.b.q.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // c.b.q.g, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    public void setCheckableResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.a(bVar.c0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null) {
            this.j = z;
            return;
        }
        if (bVar.P) {
            boolean zIsChecked = isChecked();
            super.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.b(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.b(c.b.l.a.a.c(bVar.c0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.b(bVar.c0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.b(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.y == colorStateList) {
            return;
        }
        bVar.y = colorStateList;
        bVar.onStateChange(bVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(c.b.l.a.a.b(bVar.c0, i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(d.b.a.b.v.b bVar) {
        d.b.a.b.v.b bVar2 = this.f1622e;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.A0 = new WeakReference<>(null);
            }
            this.f1622e = bVar;
            bVar.C0 = false;
            if (bVar == null) {
                throw null;
            }
            bVar.A0 = new WeakReference<>(this);
            a(this.p);
            f();
        }
    }

    public void setChipEndPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.b0 == f) {
            return;
        }
        bVar.b0 = f;
        bVar.invalidateSelf();
        bVar.o();
    }

    public void setChipEndPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(Drawable drawable) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(c.b.l.a.a.c(bVar.c0, i));
        }
    }

    public void setChipIconSize(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.e(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.e(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(c.b.l.a.a.b(bVar.c0, i));
        }
    }

    public void setChipIconVisible(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(bVar.c0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.c(z);
        }
    }

    public void setChipMinHeight(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.z == f) {
            return;
        }
        bVar.z = f;
        bVar.invalidateSelf();
        bVar.o();
    }

    public void setChipMinHeightResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.f(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.U == f) {
            return;
        }
        bVar.U = f;
        bVar.invalidateSelf();
        bVar.o();
    }

    public void setChipStartPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.g(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.e(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.e(c.b.l.a.a.b(bVar.c0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.h(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.h(bVar.c0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.O == charSequence) {
            return;
        }
        c.h.j.a aVarA = c.h.j.a.a();
        c.h.j.d dVar = aVarA.f1046c;
        if (charSequence == null) {
            spannableStringBuilder = null;
        } else {
            boolean zA = ((e.d) dVar).a(charSequence, 0, charSequence.length());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String str2 = "";
            if ((aVarA.f1045b & 2) != 0) {
                boolean zA2 = ((e.d) (zA ? e.f1055b : e.a)).a(charSequence, 0, charSequence.length());
                if (aVarA.a || !(zA2 || c.h.j.a.a(charSequence) == 1)) {
                    str = (!aVarA.a || (zA2 && c.h.j.a.a(charSequence) != -1)) ? "" : c.h.j.a.f;
                } else {
                    str = c.h.j.a.f1044e;
                }
                spannableStringBuilder2.append((CharSequence) str);
            }
            if (zA != aVarA.a) {
                spannableStringBuilder2.append(zA ? (char) 8235 : (char) 8234);
                spannableStringBuilder2.append(charSequence);
                spannableStringBuilder2.append((char) 8236);
            } else {
                spannableStringBuilder2.append(charSequence);
            }
            boolean zA3 = ((e.d) (zA ? e.f1055b : e.a)).a(charSequence, 0, charSequence.length());
            if (!aVarA.a && (zA3 || c.h.j.a.b(charSequence) == 1)) {
                str2 = c.h.j.a.f1044e;
            } else if (aVarA.a && (!zA3 || c.h.j.a.b(charSequence) == -1)) {
                str2 = c.h.j.a.f;
            }
            spannableStringBuilder2.append((CharSequence) str2);
            spannableStringBuilder = spannableStringBuilder2;
        }
        bVar.O = spannableStringBuilder;
        bVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.i(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.i(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(c.b.l.a.a.c(bVar.c0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.j(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.j(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.k(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.k(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.f(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.f(c.b.l.a.a.b(bVar.c0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.d(z);
        }
        e();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            d.b.a.b.h0.g.b bVar2 = bVar.f2044b;
            if (bVar2.o != f) {
                bVar2.o = f;
                bVar.j();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f1622e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.B0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.n = z;
        a(this.p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(d.b.a.b.m.g gVar) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.T = gVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.T = d.b.a.b.m.g.a(bVar.c0, i);
        }
    }

    public void setIconEndPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.l(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.l(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.m(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.m(bVar.c0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f1622e != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.D0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.g(colorStateList);
        }
        if (this.f1622e.y0) {
            return;
        }
        g();
    }

    public void setRippleColorResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.g(c.b.l.a.a.b(bVar.c0, i));
            if (this.f1622e.y0) {
                return;
            }
            g();
        }
    }

    @Override // d.b.a.b.h0.n
    public void setShapeAppearanceModel(d.b.a.b.h0.j jVar) {
        d.b.a.b.v.b bVar = this.f1622e;
        bVar.f2044b.a = jVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(d.b.a.b.m.g gVar) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.S = gVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.S = d.b.a.b.m.g.a(bVar.c0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f1622e == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(this.f1622e.C0 ? null : charSequence, bufferType);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.a(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.j0.a(new d.b.a.b.e0.b(bVar.c0, i), bVar.c0);
        }
        i();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.j0.a(new d.b.a.b.e0.b(bVar.c0, i), bVar.c0);
        }
        i();
    }

    public void setTextAppearance(d.b.a.b.e0.b bVar) {
        d.b.a.b.v.b bVar2 = this.f1622e;
        if (bVar2 != null) {
            bVar2.j0.a(bVar, bVar2.c0);
        }
        i();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.Y == f) {
            return;
        }
        bVar.Y = f;
        bVar.invalidateSelf();
        bVar.o();
    }

    public void setTextEndPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.n(bVar.c0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar == null || bVar.X == f) {
            return;
        }
        bVar.X = f;
        bVar.invalidateSelf();
        bVar.o();
    }

    public void setTextStartPaddingResource(int i) {
        d.b.a.b.v.b bVar = this.f1622e;
        if (bVar != null) {
            bVar.o(bVar.c0.getResources().getDimension(i));
        }
    }
}
