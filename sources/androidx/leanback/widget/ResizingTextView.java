package androidx.leanback.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.widget.TextView;
import b.a.a.a.a;
import c.m.l;

/* JADX INFO: loaded from: classes.dex */
public class ResizingTextView extends TextView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f252e;
    public int f;
    public boolean g;
    public int h;
    public float i;
    public int j;
    public int k;

    public ResizingTextView(Context context) {
        this(context, null);
    }

    public ResizingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public ResizingTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ResizingTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.g = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.lbResizingTextView, i, i2);
        try {
            this.f249b = typedArrayObtainStyledAttributes.getInt(l.lbResizingTextView_resizeTrigger, 1);
            this.f250c = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.lbResizingTextView_resizedTextSize, -1);
            this.f251d = typedArrayObtainStyledAttributes.getBoolean(l.lbResizingTextView_maintainLineSpacing, false);
            this.f252e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(l.lbResizingTextView_resizedPaddingAdjustmentTop, 0);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(l.lbResizingTextView_resizedPaddingAdjustmentBottom, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(int i, int i2) {
        if (isPaddingRelative()) {
            setPaddingRelative(getPaddingStart(), i, getPaddingEnd(), i2);
        } else {
            setPadding(getPaddingLeft(), i, getPaddingRight(), i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3 A[PHI: r2
      0x00d3: PHI (r2v6 boolean) = (r2v2 boolean), (r2v8 boolean) binds: [B:43:0x00d0, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        boolean z2 = true;
        if (!this.g) {
            this.h = (int) getTextSize();
            this.i = getLineSpacingExtra();
            this.j = getPaddingTop();
            this.k = getPaddingBottom();
            this.g = true;
        }
        boolean z3 = false;
        setTextSize(0, this.h);
        setLineSpacing(this.i, getLineSpacingMultiplier());
        a(this.j, this.k);
        super.onMeasure(i, i2);
        Layout layout = getLayout();
        if (layout == null || (this.f249b & 1) <= 0) {
            z = false;
        } else {
            int lineCount = layout.getLineCount();
            int maxLines = getMaxLines();
            if (maxLines <= 1 || lineCount != maxLines) {
                z = false;
            } else {
                z = true;
            }
        }
        int textSize = (int) getTextSize();
        if (z) {
            int i4 = this.f250c;
            if (i4 != -1 && textSize != i4) {
                setTextSize(0, i4);
                z3 = true;
            }
            float f = (this.i + this.h) - this.f250c;
            if (this.f251d && getLineSpacingExtra() != f) {
                setLineSpacing(f, getLineSpacingMultiplier());
                z3 = true;
            }
            int i5 = this.j + this.f252e;
            int i6 = this.k + this.f;
            if (getPaddingTop() == i5 && getPaddingBottom() == i6) {
                z2 = z3;
            } else {
                a(i5, i6);
            }
        } else {
            if (this.f250c != -1 && textSize != (i3 = this.h)) {
                setTextSize(0, i3);
                z3 = true;
            }
            if (this.f251d) {
                float lineSpacingExtra = getLineSpacingExtra();
                float f2 = this.i;
                if (lineSpacingExtra != f2) {
                    setLineSpacing(f2, getLineSpacingMultiplier());
                    z3 = true;
                }
            }
            if (getPaddingTop() == this.j && getPaddingBottom() == this.k) {
                z2 = z3;
            } else {
                a(this.j, this.k);
            }
        }
        if (z2) {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(a.a((TextView) this, callback));
    }
}
