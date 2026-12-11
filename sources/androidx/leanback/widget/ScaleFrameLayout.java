package androidx.leanback.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ScaleFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f255d;

    public ScaleFrameLayout(Context context) {
        this(context, null);
    }

    public ScaleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaleFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f253b = 1.0f;
        this.f254c = 1.0f;
        this.f255d = 1.0f;
    }

    public static int a(int i, float f) {
        return f == 1.0f ? i : View.MeasureSpec.makeMeasureSpec((int) ((View.MeasureSpec.getSize(i) / f) + 0.5f), View.MeasureSpec.getMode(i));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setScaleX(this.f255d);
        view.setScaleY(this.f255d);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        boolean zAddViewInLayout = super.addViewInLayout(view, i, layoutParams, z);
        if (zAddViewInLayout) {
            view.setScaleX(this.f255d);
            view.setScaleY(this.f255d);
        }
        return zAddViewInLayout;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int paddingTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ScaleFrameLayout scaleFrameLayout = this;
        int childCount = getChildCount();
        int layoutDirection = getLayoutDirection();
        float width = layoutDirection == 1 ? getWidth() - getPivotX() : getPivotX();
        if (scaleFrameLayout.f253b != 1.0f) {
            int paddingLeft2 = getPaddingLeft();
            float f = scaleFrameLayout.f253b;
            paddingLeft = paddingLeft2 + ((int) ((width - (width / f)) + 0.5f));
            i5 = (int) ((((i3 - i) - width) / f) + width + 0.5f);
        } else {
            paddingLeft = getPaddingLeft();
            i5 = i3 - i;
        }
        int paddingRight = i5 - getPaddingRight();
        float pivotY = getPivotY();
        if (scaleFrameLayout.f254c != 1.0f) {
            int paddingTop2 = getPaddingTop();
            float f2 = scaleFrameLayout.f254c;
            paddingTop = paddingTop2 + ((int) ((pivotY - (pivotY / f2)) + 0.5f));
            i6 = (int) ((((i4 - i2) - pivotY) / f2) + pivotY + 0.5f);
        } else {
            paddingTop = getPaddingTop();
            i6 = i4 - i2;
        }
        int paddingBottom = i6 - getPaddingBottom();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = scaleFrameLayout.getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 8388659;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i12, layoutDirection);
                int i13 = i12 & 112;
                int i14 = absoluteGravity & 7;
                if (i14 != 1) {
                    if (i14 != 5) {
                        i8 = layoutParams.leftMargin + paddingLeft;
                    } else {
                        i7 = paddingRight - measuredWidth;
                    }
                    if (i13 != 16) {
                        if (i13 == 48 && i13 == 80) {
                            i9 = paddingBottom - measuredHeight;
                        } else {
                            i10 = layoutParams.topMargin + paddingTop;
                        }
                        childAt.layout(i8, i10, measuredWidth + i8, measuredHeight + i10);
                        childAt.setPivotX(width - i8);
                        childAt.setPivotY(pivotY - i10);
                    } else {
                        i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                    }
                    i10 = i9 - layoutParams.bottomMargin;
                    childAt.layout(i8, i10, measuredWidth + i8, measuredHeight + i10);
                    childAt.setPivotX(width - i8);
                    childAt.setPivotY(pivotY - i10);
                } else {
                    i7 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                }
                i8 = i7 - layoutParams.rightMargin;
                if (i13 != 16) {
                    if (i13 == 48) {
                    }
                    i10 = layoutParams.topMargin + paddingTop;
                    childAt.layout(i8, i10, measuredWidth + i8, measuredHeight + i10);
                    childAt.setPivotX(width - i8);
                    childAt.setPivotY(pivotY - i10);
                } else {
                    i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                }
                i10 = i9 - layoutParams.bottomMargin;
                childAt.layout(i8, i10, measuredWidth + i8, measuredHeight + i10);
                childAt.setPivotX(width - i8);
                childAt.setPivotY(pivotY - i10);
            }
            i11++;
            scaleFrameLayout = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f253b == 1.0f && this.f254c == 1.0f) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(a(i, this.f253b), a(i2, this.f254c));
            setMeasuredDimension((int) ((getMeasuredWidth() * this.f253b) + 0.5f), (int) ((getMeasuredHeight() * this.f254c) + 0.5f));
        }
    }

    public void setChildScale(float f) {
        if (this.f255d != f) {
            this.f255d = f;
            for (int i = 0; i < getChildCount(); i++) {
                getChildAt(i).setScaleX(f);
                getChildAt(i).setScaleY(f);
            }
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        throw new UnsupportedOperationException();
    }

    public void setLayoutScaleX(float f) {
        if (f != this.f253b) {
            this.f253b = f;
            requestLayout();
        }
    }

    public void setLayoutScaleY(float f) {
        if (f != this.f254c) {
            this.f254c = f;
            requestLayout();
        }
    }
}
