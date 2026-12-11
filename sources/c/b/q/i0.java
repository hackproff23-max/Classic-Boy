package c.b.q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f684e;
    public int f;
    public int g;
    public float h;
    public boolean i;
    public int[] j;
    public int[] k;
    public Drawable l;
    public int m;
    public int n;
    public int o;
    public int p;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f685b;

        public a(int i, int i2) {
            super(i, i2);
            this.f685b = -1;
            this.a = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f685b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.b.j.LinearLayoutCompat_Layout);
            this.a = typedArrayObtainStyledAttributes.getFloat(c.b.j.LinearLayoutCompat_Layout_android_layout_weight, 0.0f);
            this.f685b = typedArrayObtainStyledAttributes.getInt(c.b.j.LinearLayoutCompat_Layout_android_layout_gravity, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f685b = -1;
        }
    }

    public i0(Context context) {
        this(context, null);
    }

    public i0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i0(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.f681b = true;
        this.f682c = -1;
        this.f683d = 0;
        this.f = 8388659;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.b.j.LinearLayoutCompat, i, 0);
        c.h.l.p.a(this, context, c.b.j.LinearLayoutCompat, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(c.b.j.LinearLayoutCompat_android_orientation, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(c.b.j.LinearLayoutCompat_android_gravity, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(c.b.j.LinearLayoutCompat_android_baselineAligned, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.h = typedArrayObtainStyledAttributes.getFloat(c.b.j.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f682c = typedArrayObtainStyledAttributes.getInt(c.b.j.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.i = typedArrayObtainStyledAttributes.getBoolean(c.b.j.LinearLayoutCompat_measureWithLargestChild, false);
        int i4 = c.b.j.LinearLayoutCompat_divider;
        setDividerDrawable((!typedArrayObtainStyledAttributes.hasValue(i4) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i4, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(i4) : c.b.l.a.a.c(context, resourceId));
        this.o = typedArrayObtainStyledAttributes.getInt(c.b.j.LinearLayoutCompat_showDividers, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.b.j.LinearLayoutCompat_dividerPadding, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a(Canvas canvas, int i) {
        this.l.setBounds(getPaddingLeft() + this.p, i, (getWidth() - getPaddingRight()) - this.p, this.n + i);
        this.l.draw(canvas);
    }

    public boolean a(int i) {
        if (i == 0) {
            return (this.o & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.o & 4) != 0;
        }
        if ((this.o & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public void b(Canvas canvas, int i) {
        this.l.setBounds(i, getPaddingTop() + this.p, this.m + i, (getHeight() - getPaddingBottom()) - this.p);
        this.l.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    public a generateDefaultLayoutParams() {
        int i = this.f684e;
        if (i == 0) {
            return new a(-2, -2);
        }
        if (i == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f682c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f682c;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f682c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f683d;
        if (this.f684e == 1 && (i = this.f & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.g) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.g;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f682c;
    }

    public Drawable getDividerDrawable() {
        return this.l;
    }

    public int getDividerPadding() {
        return this.p;
    }

    public int getDividerWidth() {
        return this.m;
    }

    public int getGravity() {
        return this.f;
    }

    public int getOrientation() {
        return this.f684e;
    }

    public int getShowDividers() {
        return this.o;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int bottom;
        if (this.l == null) {
            return;
        }
        int i = 0;
        if (this.f684e == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i < virtualChildCount) {
                View childAt = getChildAt(i);
                if (childAt != null && childAt.getVisibility() != 8 && a(i)) {
                    a(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.n);
                }
                i++;
            }
            if (a(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.n;
                } else {
                    bottom = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin;
                }
                a(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = d1.a(this);
        while (i < virtualChildCount2) {
            View childAt3 = getChildAt(i);
            if (childAt3 != null && childAt3.getVisibility() != 8 && a(i)) {
                a aVar = (a) childAt3.getLayoutParams();
                b(canvas, zA ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.m);
            }
            i++;
        }
        if (a(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft();
                    paddingRight = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.m;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.m;
            }
            b(canvas, right);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182  */
    /* JADX WARN: Code duplicated, block: B:73:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int baseline;
        int i8;
        int i9;
        int measuredHeight;
        int paddingTop;
        int i10;
        int i11;
        int i12 = 8;
        int i13 = 5;
        if (this.f684e == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i14 = i3 - i;
            int paddingRight = i14 - getPaddingRight();
            int paddingRight2 = (i14 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i15 = this.f;
            int i16 = i15 & 112;
            int i17 = 8388615 & i15;
            if (i16 != 16) {
                paddingTop = i16 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.g;
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.g) / 2);
            }
            int i18 = 0;
            while (i18 < virtualChildCount) {
                View childAt = getChildAt(i18);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i12) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i19 = aVar.f685b;
                    if (i19 < 0) {
                        i19 = i17;
                    }
                    int iA = b.a.a.a.a.a(i19, c.h.l.p.l(this)) & 7;
                    if (iA != 1) {
                        if (iA != i13) {
                            i11 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft2;
                        } else {
                            i10 = paddingRight - measuredWidth;
                        }
                        if (a(i18)) {
                            paddingTop += this.n;
                        }
                        int i20 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        int i21 = i20 + 0;
                        childAt.layout(i11, i21, measuredWidth + i11, measuredHeight2 + i21);
                        i18 += 0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + 0 + i20;
                    } else {
                        i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                    }
                    i11 = i10 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    if (a(i18)) {
                        paddingTop += this.n;
                    }
                    int i22 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                    int i23 = i22 + 0;
                    childAt.layout(i11, i23, measuredWidth + i11, measuredHeight2 + i23);
                    i18 += 0;
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + 0 + i22;
                }
                i18++;
                i12 = 8;
                i13 = 5;
            }
            return;
        }
        boolean zA = d1.a(this);
        int paddingTop2 = getPaddingTop();
        int i24 = i4 - i2;
        int paddingBottom = i24 - getPaddingBottom();
        int paddingBottom2 = (i24 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i25 = this.f;
        int i26 = 8388615 & i25;
        int i27 = i25 & 112;
        boolean z2 = this.f681b;
        int[] iArr = this.j;
        int[] iArr2 = this.k;
        int iA2 = b.a.a.a.a.a(i26, c.h.l.p.l(this));
        if (iA2 != 1) {
            paddingLeft = iA2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.g;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.g) / 2);
        }
        if (zA) {
            i5 = virtualChildCount2 - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i28 = paddingLeft;
        int i29 = 0;
        while (i29 < virtualChildCount2) {
            int i30 = (i6 * i29) + i5;
            View childAt2 = getChildAt(i30);
            if (childAt2 == null) {
                i28 += 0;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    if (z2) {
                        i7 = virtualChildCount2;
                        baseline = ((ViewGroup.MarginLayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i8 = aVar2.f685b;
                        if (i8 < 0) {
                            i8 = i27;
                        }
                        i9 = i8 & 112;
                        if (i9 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        } else if (i9 != 48) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i9 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (a(i30)) {
                            i28 += this.m;
                        }
                        int i31 = i28 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        int i32 = i31 + 0;
                        childAt2.layout(i32, measuredHeight, measuredWidth2 + i32, measuredHeight3 + measuredHeight);
                        i28 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i31;
                        i29 += 0;
                    } else {
                        i7 = virtualChildCount2;
                    }
                    i8 = aVar2.f685b;
                    if (i8 < 0) {
                        i8 = i27;
                    }
                    i9 = i8 & 112;
                    if (i9 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                    } else if (i9 != 48) {
                        measuredHeight = ((ViewGroup.MarginLayoutParams) aVar2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i9 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (a(i30)) {
                        i28 += this.m;
                    }
                    int i33 = i28 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    int i34 = i33 + 0;
                    childAt2.layout(i34, measuredHeight, measuredWidth2 + i34, measuredHeight3 + measuredHeight);
                    i28 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i33;
                    i29 += 0;
                }
                i29++;
                i5 = i5;
                virtualChildCount2 = i7;
                i27 = i27;
            }
            i7 = virtualChildCount2;
            i29++;
            i5 = i5;
            virtualChildCount2 = i7;
            i27 = i27;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:154:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:215:0x0490  */
    /* JADX WARN: Code duplicated, block: B:216:0x0495  */
    /* JADX WARN: Code duplicated, block: B:219:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:220:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:223:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:226:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:232:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:241:0x0540  */
    /* JADX WARN: Code duplicated, block: B:247:0x054f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0557 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x0559  */
    /* JADX WARN: Code duplicated, block: B:253:0x0562  */
    /* JADX WARN: Code duplicated, block: B:255:0x0566  */
    /* JADX WARN: Code duplicated, block: B:282:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:284:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:285:0x0603  */
    /* JADX WARN: Code duplicated, block: B:287:0x060b  */
    /* JADX WARN: Code duplicated, block: B:288:0x060e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0618  */
    /* JADX WARN: Code duplicated, block: B:291:0x0624  */
    /* JADX WARN: Code duplicated, block: B:317:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:319:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:322:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:324:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:338:0x072a  */
    /* JADX WARN: Code duplicated, block: B:368:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:370:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:374:0x0813  */
    /* JADX WARN: Code duplicated, block: B:382:0x0825  */
    /* JADX WARN: Code duplicated, block: B:385:0x0857  */
    /* JADX WARN: Code duplicated, block: B:388:0x085c  */
    /* JADX WARN: Code duplicated, block: B:391:0x087e  */
    /* JADX WARN: Code duplicated, block: B:393:0x088d  */
    /* JADX WARN: Code duplicated, block: B:395:0x0899  */
    /* JADX WARN: Code duplicated, block: B:397:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:398:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:434:0x08bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c2;
        int i3;
        float f;
        int i4;
        int iCombineMeasuredStates;
        int i5;
        int i6;
        int i7;
        char c3;
        View childAt;
        int i8;
        int i9;
        int baseline;
        int measuredWidth;
        int iMakeMeasureSpec;
        int i10;
        int i11;
        View childAt2;
        a aVar;
        int i12;
        int i13;
        View childAt3;
        a aVar2;
        int i14;
        int iMax;
        int i15;
        int i16;
        float f2;
        int i17;
        int i18;
        int i19;
        int iMax2;
        int i20;
        int i21;
        boolean z;
        boolean z2;
        a aVar3;
        int measuredWidth2;
        int i22;
        boolean z3;
        int i23;
        boolean z4;
        int i24;
        int measuredHeight;
        boolean z5;
        int baseline2;
        int i25;
        int i26;
        boolean z6;
        boolean z7;
        int measuredHeight2;
        int iMax3;
        int i27;
        a aVar4;
        boolean z8;
        int i28;
        boolean z9;
        int iMax4;
        int i29 = this.f684e;
        int i30 = -2;
        int i31 = RecyclerView.UNDEFINED_DURATION;
        int i32 = 8;
        float f3 = 0.0f;
        int i33 = 1073741824;
        int i34 = 0;
        if (i29 == 1) {
            this.g = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i35 = this.f682c;
            boolean z10 = this.i;
            int i36 = 0;
            int iMax5 = 0;
            int iMax6 = 0;
            int i37 = 0;
            int iMax7 = 0;
            float f4 = 0.0f;
            boolean z11 = false;
            boolean z12 = true;
            boolean z13 = false;
            int i38 = 0;
            while (i36 < virtualChildCount) {
                View childAt4 = getChildAt(i36);
                if (childAt4 == null) {
                    this.g += i34;
                } else {
                    if (childAt4.getVisibility() == i32) {
                        i36 += 0;
                    } else {
                        if (a(i36)) {
                            this.g += this.n;
                        }
                        a aVar5 = (a) childAt4.getLayoutParams();
                        float f5 = aVar5.a;
                        f4 += f5;
                        if (mode2 == i33 && ((ViewGroup.MarginLayoutParams) aVar5).height == 0 && f5 > f3) {
                            int i39 = this.g;
                            this.g = Math.max(i39, ((ViewGroup.MarginLayoutParams) aVar5).topMargin + i39 + ((ViewGroup.MarginLayoutParams) aVar5).bottomMargin);
                            i35 = i35;
                            aVar4 = aVar5;
                            z8 = true;
                        } else {
                            if (((ViewGroup.MarginLayoutParams) aVar5).height != 0 || aVar5.a <= f3) {
                                i27 = RecyclerView.UNDEFINED_DURATION;
                            } else {
                                ((ViewGroup.MarginLayoutParams) aVar5).height = i30;
                                i27 = 0;
                            }
                            int i40 = f4 == f3 ? this.g : 0;
                            aVar4 = aVar5;
                            measureChildWithMargins(childAt4, i, 0, i2, i40);
                            if (i27 != i31) {
                                ((ViewGroup.MarginLayoutParams) aVar4).height = i27;
                            }
                            int measuredHeight3 = childAt4.getMeasuredHeight();
                            int i41 = this.g;
                            this.g = Math.max(i41, i41 + measuredHeight3 + ((ViewGroup.MarginLayoutParams) aVar4).topMargin + ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin + 0);
                            int i42 = iMax5;
                            if (z10) {
                                iMax5 = Math.max(measuredHeight3, i42);
                            }
                            z8 = z11;
                        }
                        if (i35 >= 0 && i35 == i36 + 1) {
                            this.f683d = this.g;
                        }
                        if (i36 < i35 && aVar4.a > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i28 = mode;
                        if (i28 == 1073741824 || ((ViewGroup.MarginLayoutParams) aVar4).width != -1) {
                            z9 = false;
                        } else {
                            z9 = true;
                            z13 = true;
                        }
                        int i43 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin + ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                        int measuredWidth3 = childAt4.getMeasuredWidth() + i43;
                        iMax4 = Math.max(i37, measuredWidth3);
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(i38, childAt4.getMeasuredState());
                        boolean z14 = z12 && ((ViewGroup.MarginLayoutParams) aVar4).width == -1;
                        if (aVar4.a > 0.0f) {
                            if (!z9) {
                                i43 = measuredWidth3;
                            }
                            iMax6 = Math.max(iMax6, i43);
                        } else {
                            int i44 = iMax6;
                            if (!z9) {
                                i43 = measuredWidth3;
                            }
                            iMax7 = Math.max(iMax7, i43);
                            iMax6 = i44;
                        }
                        i36 += 0;
                        z11 = z8;
                        z12 = z14;
                        i38 = iCombineMeasuredStates2;
                    }
                    i36++;
                    mode = i28;
                    i37 = iMax4;
                    i35 = i35;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i34 = 0;
                    i30 = -2;
                    i31 = RecyclerView.UNDEFINED_DURATION;
                    i32 = 8;
                    f3 = 0.0f;
                    i33 = 1073741824;
                }
                i35 = i35;
                mode2 = mode2;
                i28 = mode;
                virtualChildCount = virtualChildCount;
                iMax4 = i37;
                i36++;
                mode = i28;
                i37 = iMax4;
                i35 = i35;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i34 = 0;
                i30 = -2;
                i31 = RecyclerView.UNDEFINED_DURATION;
                i32 = 8;
                f3 = 0.0f;
                i33 = 1073741824;
            }
            int i45 = mode2;
            int i46 = mode;
            int i47 = virtualChildCount;
            int i48 = iMax5;
            int i49 = iMax6;
            int iMax8 = i37;
            int iMax9 = iMax7;
            int iCombineMeasuredStates3 = i38;
            if (this.g > 0 && a(i47)) {
                this.g += this.n;
            }
            int i50 = i45;
            if (z10 && (i50 == Integer.MIN_VALUE || i50 == 0)) {
                int i51 = 0;
                this.g = 0;
                int i52 = 0;
                while (i52 < i47) {
                    View childAt5 = getChildAt(i52);
                    if (childAt5 == null) {
                        iMax3 = this.g + i51;
                    } else {
                        if (childAt5.getVisibility() == 8) {
                            i52 += 0;
                        } else {
                            a aVar6 = (a) childAt5.getLayoutParams();
                            int i53 = this.g;
                            iMax3 = Math.max(i53, i53 + i48 + ((ViewGroup.MarginLayoutParams) aVar6).topMargin + ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin + 0);
                        }
                        i52++;
                        i51 = 0;
                    }
                    this.g = iMax3;
                    i52++;
                    i51 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.g;
            this.g = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, 0);
            int i54 = (16777215 & iResolveSizeAndState) - this.g;
            if (z11 || (i54 != 0 && f4 > 0.0f)) {
                float f6 = this.h;
                if (f6 > 0.0f) {
                    f4 = f6;
                }
                this.g = 0;
                int i55 = 0;
                while (i55 < i47) {
                    View childAt6 = getChildAt(i55);
                    if (childAt6.getVisibility() != 8) {
                        a aVar7 = (a) childAt6.getLayoutParams();
                        float f7 = aVar7.a;
                        if (f7 > 0.0f) {
                            int i56 = (int) ((i54 * f7) / f4);
                            f4 -= f7;
                            int i57 = i54 - i56;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) aVar7).leftMargin + ((ViewGroup.MarginLayoutParams) aVar7).rightMargin, ((ViewGroup.MarginLayoutParams) aVar7).width);
                            if (((ViewGroup.MarginLayoutParams) aVar7).height != 0 || i50 != 1073741824) {
                                measuredHeight2 = childAt6.getMeasuredHeight() + i56;
                                if (measuredHeight2 < 0) {
                                    measuredHeight2 = 0;
                                }
                            } else if (i56 > 0) {
                                measuredHeight2 = i56;
                            } else {
                                measuredHeight2 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt6.getMeasuredState() & (-256));
                            i54 = i57;
                        }
                        int i58 = ((ViewGroup.MarginLayoutParams) aVar7).leftMargin + ((ViewGroup.MarginLayoutParams) aVar7).rightMargin;
                        int measuredWidth4 = childAt6.getMeasuredWidth() + i58;
                        iMax8 = Math.max(iMax8, measuredWidth4);
                        if (i46 != 1073741824) {
                            i25 = i54;
                            i26 = -1;
                            z6 = ((ViewGroup.MarginLayoutParams) aVar7).width == -1;
                            if (!z6) {
                                i58 = measuredWidth4;
                            }
                            iMax9 = Math.max(iMax9, i58);
                            if (z12 || ((ViewGroup.MarginLayoutParams) aVar7).width != i26) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            int i59 = this.g;
                            this.g = Math.max(i59, childAt6.getMeasuredHeight() + i59 + ((ViewGroup.MarginLayoutParams) aVar7).topMargin + ((ViewGroup.MarginLayoutParams) aVar7).bottomMargin + 0);
                            z12 = z7;
                            i54 = i25;
                        } else {
                            i25 = i54;
                            i26 = -1;
                        }
                        if (!z6) {
                            i58 = measuredWidth4;
                        }
                        iMax9 = Math.max(iMax9, i58);
                        if (z12) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        int i510 = this.g;
                        this.g = Math.max(i510, childAt6.getMeasuredHeight() + i510 + ((ViewGroup.MarginLayoutParams) aVar7).topMargin + ((ViewGroup.MarginLayoutParams) aVar7).bottomMargin + 0);
                        z12 = z7;
                        i54 = i25;
                    }
                    i55++;
                    i50 = i50;
                }
                this.g = getPaddingBottom() + getPaddingTop() + this.g;
            } else {
                iMax9 = Math.max(iMax9, i49);
                if (z10 && i50 != 1073741824) {
                    for (int i60 = 0; i60 < i47; i60++) {
                        View childAt7 = getChildAt(i60);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((a) childAt7.getLayoutParams()).a > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i48, 1073741824));
                        }
                    }
                }
            }
            int i61 = iMax8;
            if (z12 || i46 == 1073741824) {
                iMax9 = i61;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax9, getSuggestedMinimumWidth()), i, iCombineMeasuredStates3), iResolveSizeAndState);
            if (z13) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i62 = 0; i62 < i47; i62++) {
                    View childAt8 = getChildAt(i62);
                    if (childAt8.getVisibility() != 8) {
                        a aVar8 = (a) childAt8.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) aVar8).width == -1) {
                            int i63 = ((ViewGroup.MarginLayoutParams) aVar8).height;
                            ((ViewGroup.MarginLayoutParams) aVar8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i2, 0);
                            ((ViewGroup.MarginLayoutParams) aVar8).height = i63;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.g = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.j == null || this.k == null) {
            this.j = new int[4];
            this.k = new int[4];
        }
        int[] iArr = this.j;
        int[] iArr2 = this.k;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z15 = this.f681b;
        boolean z16 = this.i;
        boolean z17 = mode3 == 1073741824;
        int iMax10 = 0;
        float f8 = 0.0f;
        int i64 = 0;
        int i65 = 0;
        int iMax11 = 0;
        int i66 = 0;
        int iMax12 = 0;
        boolean z18 = false;
        boolean z19 = true;
        boolean z20 = false;
        while (i65 < virtualChildCount2) {
            View childAt9 = getChildAt(i65);
            if (childAt9 == null) {
                this.g += 0;
                i15 = iMax10;
                i16 = i64;
            } else {
                i15 = iMax10;
                i16 = i64;
                if (childAt9.getVisibility() == 8) {
                    i65 += 0;
                } else {
                    if (a(i65)) {
                        this.g += this.m;
                    }
                    a aVar9 = (a) childAt9.getLayoutParams();
                    float f9 = aVar9.a;
                    float f10 = f8 + f9;
                    if (mode3 == 1073741824 && ((ViewGroup.MarginLayoutParams) aVar9).width == 0 && f9 > 0.0f) {
                        if (z17) {
                            this.g = ((ViewGroup.MarginLayoutParams) aVar9).leftMargin + ((ViewGroup.MarginLayoutParams) aVar9).rightMargin + this.g;
                        } else {
                            int i67 = this.g;
                            this.g = Math.max(i67, ((ViewGroup.MarginLayoutParams) aVar9).leftMargin + i67 + ((ViewGroup.MarginLayoutParams) aVar9).rightMargin);
                        }
                        if (z15) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            aVar3 = aVar9;
                            i19 = i15;
                            iMax2 = i16;
                            i21 = i65;
                            z = z16;
                            z2 = z15;
                        } else {
                            aVar3 = aVar9;
                            i19 = i15;
                            iMax2 = i16;
                            i21 = i65;
                            i23 = 1073741824;
                            z = z16;
                            z2 = z15;
                            z3 = true;
                        }
                        if (mode4 == i23 && ((ViewGroup.MarginLayoutParams) aVar3).height == -1) {
                            z4 = true;
                            z20 = true;
                        } else {
                            z4 = false;
                        }
                        i24 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i24;
                        int iCombineMeasuredStates4 = View.combineMeasuredStates(i66, childAt9.getMeasuredState());
                        if (!z2 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i68 = aVar3.f685b;
                            if (i68 < 0) {
                                i68 = this.f;
                            }
                            int i69 = (((i68 & 112) >> 4) & (-2)) >> 1;
                            iArr[i69] = Math.max(iArr[i69], baseline2);
                            iArr2[i69] = Math.max(iArr2[i69], measuredHeight - baseline2);
                        }
                        int iMax13 = Math.max(iMax12, measuredHeight);
                        if (z19 || ((ViewGroup.MarginLayoutParams) aVar3).height != -1) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (aVar3.a > 0.0f) {
                            if (z4) {
                                measuredHeight = i24;
                            }
                            iMax10 = Math.max(i19, measuredHeight);
                        } else {
                            int i70 = i19;
                            if (z4) {
                                measuredHeight = i24;
                            }
                            iMax2 = Math.max(iMax2, measuredHeight);
                            iMax10 = i70;
                        }
                        i65 = i21 + 0;
                        iMax12 = iMax13;
                        i66 = iCombineMeasuredStates4;
                        z18 = z3;
                        z19 = z5;
                        f8 = f10;
                        i64 = iMax2;
                    } else {
                        int i71 = i65;
                        if (((ViewGroup.MarginLayoutParams) aVar9).width == 0) {
                            f2 = 0.0f;
                            if (aVar9.a > 0.0f) {
                                ((ViewGroup.MarginLayoutParams) aVar9).width = -2;
                                i17 = 0;
                            }
                            if (f10 == f2) {
                                i18 = this.g;
                            } else {
                                i18 = 0;
                            }
                            i19 = i15;
                            iMax2 = i16;
                            i20 = i17;
                            i21 = i71;
                            z = z16;
                            z2 = z15;
                            measureChildWithMargins(childAt9, i, i18, i2, 0);
                            if (i20 != Integer.MIN_VALUE) {
                                aVar3 = aVar9;
                                ((ViewGroup.MarginLayoutParams) aVar3).width = i20;
                            } else {
                                aVar3 = aVar9;
                            }
                            measuredWidth2 = childAt9.getMeasuredWidth();
                            i22 = this.g;
                            if (z17) {
                                this.g = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0 + i22;
                            } else {
                                this.g = Math.max(i22, i22 + measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0);
                            }
                            if (z) {
                                iMax11 = Math.max(measuredWidth2, iMax11);
                            }
                        } else {
                            f2 = 0.0f;
                        }
                        i17 = RecyclerView.UNDEFINED_DURATION;
                        if (f10 == f2) {
                            i18 = this.g;
                        } else {
                            i18 = 0;
                        }
                        i19 = i15;
                        iMax2 = i16;
                        i20 = i17;
                        i21 = i71;
                        z = z16;
                        z2 = z15;
                        measureChildWithMargins(childAt9, i, i18, i2, 0);
                        if (i20 != Integer.MIN_VALUE) {
                            aVar3 = aVar9;
                            ((ViewGroup.MarginLayoutParams) aVar3).width = i20;
                        } else {
                            aVar3 = aVar9;
                        }
                        measuredWidth2 = childAt9.getMeasuredWidth();
                        i22 = this.g;
                        if (z17) {
                            this.g = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0 + i22;
                        } else {
                            this.g = Math.max(i22, i22 + measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0);
                        }
                        if (z) {
                            iMax11 = Math.max(measuredWidth2, iMax11);
                        }
                    }
                    z3 = z18;
                    i23 = 1073741824;
                    if (mode4 == i23) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    i24 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i24;
                    int iCombineMeasuredStates5 = View.combineMeasuredStates(i66, childAt9.getMeasuredState());
                    if (!z2) {
                    }
                    int iMax14 = Math.max(iMax12, measuredHeight);
                    if (z19) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (aVar3.a > 0.0f) {
                        if (z4) {
                            measuredHeight = i24;
                        }
                        iMax10 = Math.max(i19, measuredHeight);
                    } else {
                        int i72 = i19;
                        if (z4) {
                            measuredHeight = i24;
                        }
                        iMax2 = Math.max(iMax2, measuredHeight);
                        iMax10 = i72;
                    }
                    i65 = i21 + 0;
                    iMax12 = iMax14;
                    i66 = iCombineMeasuredStates5;
                    z18 = z3;
                    z19 = z5;
                    f8 = f10;
                    i64 = iMax2;
                }
                i65++;
                z16 = z;
                z15 = z2;
            }
            z2 = z15;
            iMax10 = i15;
            i64 = i16;
            z = z16;
            i65++;
            z16 = z;
            z15 = z2;
        }
        boolean z21 = z16;
        boolean z22 = z15;
        int i73 = i64;
        int i74 = iMax10;
        int iMax15 = i73;
        if (this.g > 0 && a(virtualChildCount2)) {
            this.g += this.m;
        }
        if (iArr[1] == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c2 = 3;
            if (iArr[3] != -1) {
            }
            if (z21 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                i12 = 0;
                this.g = 0;
                i13 = 0;
                while (i13 < virtualChildCount2) {
                    childAt3 = getChildAt(i13);
                    if (childAt3 == null) {
                        iMax = this.g + i12;
                    } else {
                        if (childAt3.getVisibility() == 8) {
                            i13 += 0;
                        } else {
                            aVar2 = (a) childAt3.getLayoutParams();
                            i14 = this.g;
                            if (z17) {
                                this.g = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i14;
                            } else {
                                iMax = Math.max(i14, i14 + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0);
                            }
                        }
                        i13++;
                        i12 = 0;
                    }
                    this.g = iMax;
                    i13++;
                    i12 = 0;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.g;
            this.g = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
            i3 = (16777215 & iResolveSizeAndState2) - this.g;
            if (!z18 || (i3 != 0 && f8 > 0.0f)) {
                f = this.h;
                if (f > 0.0f) {
                    f8 = f;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.g = 0;
                i4 = i3;
                iCombineMeasuredStates = i66;
                int iMax16 = -1;
                i5 = 0;
                while (i5 < virtualChildCount2) {
                    childAt = getChildAt(i5);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        virtualChildCount2 = virtualChildCount2;
                        i8 = i4;
                    } else {
                        a aVar10 = (a) childAt.getLayoutParams();
                        float f11 = aVar10.a;
                        if (f11 > 0.0f) {
                            int i75 = (int) ((i4 * f11) / f8);
                            float f12 = f8 - f11;
                            int i76 = i4 - i75;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) aVar10).topMargin + ((ViewGroup.MarginLayoutParams) aVar10).bottomMargin, ((ViewGroup.MarginLayoutParams) aVar10).height);
                            if (((ViewGroup.MarginLayoutParams) aVar10).width != 0 || mode3 != 1073741824) {
                                measuredWidth = childAt.getMeasuredWidth() + i75;
                                if (measuredWidth < 0) {
                                    measuredWidth = 0;
                                }
                            } else if (i75 > 0) {
                                measuredWidth = i75;
                            } else {
                                measuredWidth = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec2);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState() & (-16777216));
                            f8 = f12;
                            i8 = i76;
                        } else {
                            i8 = i4;
                        }
                        if (z17) {
                            this.g = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) aVar10).leftMargin + ((ViewGroup.MarginLayoutParams) aVar10).rightMargin + 0 + this.g;
                        } else {
                            int i77 = this.g;
                            this.g = Math.max(i77, childAt.getMeasuredWidth() + i77 + ((ViewGroup.MarginLayoutParams) aVar10).leftMargin + ((ViewGroup.MarginLayoutParams) aVar10).rightMargin + 0);
                        }
                        boolean z23 = mode4 != 1073741824 && ((ViewGroup.MarginLayoutParams) aVar10).height == -1;
                        int i78 = ((ViewGroup.MarginLayoutParams) aVar10).topMargin + ((ViewGroup.MarginLayoutParams) aVar10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i78;
                        iMax16 = Math.max(iMax16, measuredHeight4);
                        if (!z23) {
                            i78 = measuredHeight4;
                        }
                        iMax15 = Math.max(iMax15, i78);
                        if (z19) {
                            i9 = -1;
                            boolean z24 = ((ViewGroup.MarginLayoutParams) aVar10).height == -1;
                            if (!z22 && (baseline = childAt.getBaseline()) != i9) {
                                int i79 = aVar10.f685b;
                                if (i79 < 0) {
                                    i79 = this.f;
                                }
                                int i80 = (((i79 & 112) >> 4) & (-2)) >> 1;
                                iArr[i80] = Math.max(iArr[i80], baseline);
                                iArr2[i80] = Math.max(iArr2[i80], measuredHeight4 - baseline);
                            }
                            z19 = z24;
                            f8 = f8;
                        } else {
                            i9 = -1;
                        }
                        if (!z22) {
                        }
                        z19 = z24;
                        f8 = f8;
                    }
                    i5++;
                    virtualChildCount2 = virtualChildCount2;
                    i4 = i8;
                }
                i6 = i2;
                i7 = virtualChildCount2;
                this.g = getPaddingRight() + getPaddingLeft() + this.g;
                if (iArr[1] != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c3 = 3;
                    if (iArr[3] == -1) {
                        iMax12 = iMax16;
                    }
                    if (z19 || mode4 == 1073741824) {
                        iMax15 = iMax12;
                    }
                    setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
                    if (z20) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                        i10 = i7;
                        for (i11 = 0; i11 < i10; i11++) {
                            childAt2 = getChildAt(i11);
                            if (childAt2.getVisibility() != 8) {
                                aVar = (a) childAt2.getLayoutParams();
                                if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                                    int i81 = ((ViewGroup.MarginLayoutParams) aVar).width;
                                    ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                    measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                                    ((ViewGroup.MarginLayoutParams) aVar).width = i81;
                                }
                            }
                        }
                    }
                }
                c3 = 3;
                iMax12 = Math.max(iMax16, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
                if (z19) {
                    iMax15 = iMax12;
                } else {
                    iMax15 = iMax12;
                }
                setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
                if (z20) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    i10 = i7;
                    while (i11 < i10) {
                        childAt2 = getChildAt(i11);
                        if (childAt2.getVisibility() != 8) {
                            aVar = (a) childAt2.getLayoutParams();
                            if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                                int i82 = ((ViewGroup.MarginLayoutParams) aVar).width;
                                ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                                ((ViewGroup.MarginLayoutParams) aVar).width = i82;
                            }
                        }
                    }
                }
            }
            iMax15 = Math.max(iMax15, i74);
            if (z21 && mode3 != 1073741824) {
                for (int i83 = 0; i83 < virtualChildCount2; i83++) {
                    View childAt10 = getChildAt(i83);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((a) childAt10.getLayoutParams()).a > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax11, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = i2;
            i7 = virtualChildCount2;
            iCombineMeasuredStates = i66;
            if (z19) {
                iMax15 = iMax12;
            } else {
                iMax15 = iMax12;
            }
            setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
            if (z20) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                i10 = i7;
                while (i11 < i10) {
                    childAt2 = getChildAt(i11);
                    if (childAt2.getVisibility() != 8) {
                        aVar = (a) childAt2.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                            int i84 = ((ViewGroup.MarginLayoutParams) aVar).width;
                            ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                            ((ViewGroup.MarginLayoutParams) aVar).width = i84;
                        }
                    }
                }
            }
        }
        c2 = 3;
        iMax12 = Math.max(iMax12, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z21) {
            i12 = 0;
            this.g = 0;
            i13 = 0;
            while (i13 < virtualChildCount2) {
                childAt3 = getChildAt(i13);
                if (childAt3 == null) {
                    iMax = this.g + i12;
                } else {
                    if (childAt3.getVisibility() == 8) {
                        i13 += 0;
                    } else {
                        aVar2 = (a) childAt3.getLayoutParams();
                        i14 = this.g;
                        if (z17) {
                            this.g = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i14;
                        } else {
                            iMax = Math.max(i14, i14 + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0);
                        }
                    }
                    i13++;
                    i12 = 0;
                }
                this.g = iMax;
                i13++;
                i12 = 0;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.g;
        this.g = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        i3 = (16777215 & iResolveSizeAndState3) - this.g;
        if (z18) {
            f = this.h;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.g = 0;
            i4 = i3;
            iCombineMeasuredStates = i66;
            int iMax17 = -1;
            i5 = 0;
            while (i5 < virtualChildCount2) {
                childAt = getChildAt(i5);
                if (childAt != null) {
                    virtualChildCount2 = virtualChildCount2;
                    i8 = i4;
                } else {
                    virtualChildCount2 = virtualChildCount2;
                    i8 = i4;
                }
                i5++;
                virtualChildCount2 = virtualChildCount2;
                i4 = i8;
            }
            i6 = i2;
            i7 = virtualChildCount2;
            this.g = getPaddingRight() + getPaddingLeft() + this.g;
            if (iArr[1] != -1) {
                c3 = 3;
            } else {
                c3 = 3;
            }
            iMax12 = Math.max(iMax17, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        } else {
            f = this.h;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.g = 0;
            i4 = i3;
            iCombineMeasuredStates = i66;
            int iMax18 = -1;
            i5 = 0;
            while (i5 < virtualChildCount2) {
                childAt = getChildAt(i5);
                if (childAt != null) {
                    virtualChildCount2 = virtualChildCount2;
                    i8 = i4;
                } else {
                    virtualChildCount2 = virtualChildCount2;
                    i8 = i4;
                }
                i5++;
                virtualChildCount2 = virtualChildCount2;
                i4 = i8;
            }
            i6 = i2;
            i7 = virtualChildCount2;
            this.g = getPaddingRight() + getPaddingLeft() + this.g;
            if (iArr[1] != -1) {
                c3 = 3;
            } else {
                c3 = 3;
            }
            iMax12 = Math.max(iMax18, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z19) {
            iMax15 = iMax12;
        } else {
            iMax15 = iMax12;
        }
        setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState3, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
        if (z20) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            i10 = i7;
            while (i11 < i10) {
                childAt2 = getChildAt(i11);
                if (childAt2.getVisibility() != 8) {
                    aVar = (a) childAt2.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                        int i85 = ((ViewGroup.MarginLayoutParams) aVar).width;
                        ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                        ((ViewGroup.MarginLayoutParams) aVar).width = i85;
                    }
                }
            }
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f681b = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f682c = i;
            return;
        }
        StringBuilder sbA = d.a.a.a.a.a("base aligned child index out of range (0, ");
        sbA.append(getChildCount());
        sbA.append(")");
        throw new IllegalArgumentException(sbA.toString());
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.l) {
            return;
        }
        this.l = drawable;
        if (drawable != null) {
            this.m = drawable.getIntrinsicWidth();
            this.n = drawable.getIntrinsicHeight();
        } else {
            this.m = 0;
            this.n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.p = i;
    }

    public void setGravity(int i) {
        if (this.f != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f;
        if ((8388615 & i3) != i2) {
            this.f = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.i = z;
    }

    public void setOrientation(int i) {
        if (this.f684e != i) {
            this.f684e = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.o) {
            requestLayout();
        }
        this.o = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f;
        if ((i3 & 112) != i2) {
            this.f = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.h = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
