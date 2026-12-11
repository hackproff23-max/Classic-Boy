package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.h.l.p;
import d.b.a.b.d;
import d.b.a.b.f;
import d.b.a.b.l;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f1641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f1642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1644e;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.SnackbarLayout);
        this.f1643d = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.SnackbarLayout_android_maxWidth, -1);
        this.f1644e = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.SnackbarLayout_maxActionInlineWidth, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f1641b.getPaddingTop() == i2 && this.f1641b.getPaddingBottom() == i3) {
            return z;
        }
        TextView textView = this.f1641b;
        if (!p.A(textView)) {
            textView.setPadding(textView.getPaddingLeft(), i2, textView.getPaddingRight(), i3);
            return true;
        }
        int iP = p.p(textView);
        int iO = p.o(textView);
        if (Build.VERSION.SDK_INT >= 17) {
            textView.setPaddingRelative(iP, i2, iO, i3);
            return true;
        }
        textView.setPadding(iP, i2, iO, i3);
        return true;
    }

    public Button getActionView() {
        return this.f1642c;
    }

    public TextView getMessageView() {
        return this.f1641b;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1641b = (TextView) findViewById(f.snackbar_text);
        this.f1642c = (Button) findViewById(f.snackbar_action);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1643d > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f1643d;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical);
        boolean z = false;
        boolean z2 = this.f1641b.getLayout().getLineCount() > 1;
        if (!z2 || this.f1644e <= 0 || this.f1642c.getMeasuredWidth() <= this.f1644e) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (a(0, dimensionPixelSize, dimensionPixelSize)) {
                z = true;
            }
        } else if (a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            z = true;
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }
}
