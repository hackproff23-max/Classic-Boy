package c.y.a;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.e
public class b extends ViewGroup {
    public static final int[] p = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    public static final int[] q = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f1565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f1566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f1567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f1568e;
    public int f;
    public float g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public final a l;
    public WeakReference<c.y.a.a> m;
    public int n;
    public int o;

    public class a extends DataSetObserver implements ViewPager.j, ViewPager.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1569b;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i) {
            this.f1569b = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            b.this.a(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(ViewPager viewPager, c.y.a.a aVar, c.y.a.a aVar2) {
            b.this.a(aVar, aVar2);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void b(int i) {
            if (this.f1569b == 0) {
                b bVar = b.this;
                bVar.a(bVar.f1565b.getCurrentItem(), b.this.f1565b.getAdapter());
                float f = b.this.g;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                b bVar2 = b.this;
                bVar2.a(bVar2.f1565b.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            b bVar = b.this;
            bVar.a(bVar.f1565b.getCurrentItem(), b.this.f1565b.getAdapter());
            float f = b.this.g;
            if (f < 0.0f) {
                f = 0.0f;
            }
            b bVar2 = b.this;
            bVar2.a(bVar2.f1565b.getCurrentItem(), f, true);
        }
    }

    /* JADX INFO: renamed from: c.y.a.b$b, reason: collision with other inner class name */
    public static class C0052b extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Locale f1571b;

        public C0052b(Context context) {
            this.f1571b = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f1571b);
            }
            return null;
        }
    }

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1;
        this.g = -1.0f;
        this.l = new a();
        TextView textView = new TextView(context);
        this.f1566c = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f1567d = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f1568e = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p);
        boolean z = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            b.a.a.a.a.d(this.f1566c, resourceId);
            b.a.a.a.a.d(this.f1567d, resourceId);
            b.a.a.a.a.d(this.f1568e, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            this.f1566c.setTextSize(0, f);
            this.f1567d.setTextSize(0, f);
            this.f1568e.setTextSize(0, f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.f1566c.setTextColor(color);
            this.f1567d.setTextColor(color);
            this.f1568e.setTextColor(color);
        }
        this.i = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.o = this.f1567d.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f1566c.setEllipsize(TextUtils.TruncateAt.END);
        this.f1567d.setEllipsize(TextUtils.TruncateAt.END);
        this.f1568e.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, q);
            z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f1566c;
        if (z) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f1567d);
            setSingleLineAllCaps(this.f1568e);
        } else {
            textView4.setSingleLine();
            this.f1567d.setSingleLine();
            this.f1568e.setSingleLine();
        }
        this.h = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    public static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C0052b(textView.getContext()));
    }

    public void a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f) {
            a(i, this.f1565b.getAdapter());
        } else if (!z && f == this.g) {
            return;
        }
        this.k = true;
        int measuredWidth = this.f1566c.getMeasuredWidth();
        int measuredWidth2 = this.f1567d.getMeasuredWidth();
        int measuredWidth3 = this.f1568e.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.f1566c.getBaseline();
        int baseline2 = this.f1567d.getBaseline();
        int baseline3 = this.f1568e.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = iMax - baseline;
        int i12 = iMax - baseline2;
        int i13 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f1566c.getMeasuredHeight() + i11, this.f1567d.getMeasuredHeight() + i12), this.f1568e.getMeasuredHeight() + i13);
        int i14 = this.i & 112;
        if (i14 != 16) {
            if (i14 != 80) {
                i3 = i11 + paddingTop;
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
            } else {
                i2 = (height - paddingBottom) - iMax2;
            }
            TextView textView = this.f1567d;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int iMin = Math.min(paddingLeft, (i9 - this.h) - measuredWidth);
            TextView textView2 = this.f1566c;
            textView2.layout(iMin, i3, measuredWidth + iMin, textView2.getMeasuredHeight() + i3);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.h);
            TextView textView3 = this.f1568e;
            textView3.layout(iMax3, i5, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.g = f;
            this.k = false;
        }
        i2 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f1567d;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int iMin2 = Math.min(paddingLeft, (i9 - this.h) - measuredWidth);
        TextView textView5 = this.f1566c;
        textView5.layout(iMin2, i3, measuredWidth + iMin2, textView5.getMeasuredHeight() + i3);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.h);
        TextView textView6 = this.f1568e;
        textView6.layout(iMax4, i5, iMax4 + measuredWidth3, textView6.getMeasuredHeight() + i5);
        this.g = f;
        this.k = false;
    }

    public void a(int i, c.y.a.a aVar) {
        int iA = aVar != null ? aVar.a() : 0;
        this.j = true;
        CharSequence charSequenceA = null;
        this.f1566c.setText((i < 1 || aVar == null) ? null : aVar.a(i - 1));
        this.f1567d.setText((aVar == null || i >= iA) ? null : aVar.a(i));
        int i2 = i + 1;
        if (i2 < iA && aVar != null) {
            charSequenceA = aVar.a(i2);
        }
        this.f1568e.setText(charSequenceA);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), RecyclerView.UNDEFINED_DURATION);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), RecyclerView.UNDEFINED_DURATION);
        this.f1566c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f1567d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f1568e.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f = i;
        if (!this.k) {
            a(i, this.g, false);
        }
        this.j = false;
    }

    public void a(c.y.a.a aVar, c.y.a.a aVar2) {
        if (aVar != null) {
            aVar.a.unregisterObserver(this.l);
            this.m = null;
        }
        if (aVar2 != null) {
            aVar2.a.registerObserver(this.l);
            this.m = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f1565b;
        if (viewPager != null) {
            this.f = -1;
            this.g = -1.0f;
            a(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        c.y.a.a adapter = viewPager.getAdapter();
        a aVar = this.l;
        viewPager.T = aVar;
        if (viewPager.U == null) {
            viewPager.U = new ArrayList();
        }
        viewPager.U.add(aVar);
        this.f1565b = viewPager;
        WeakReference<c.y.a.a> weakReference = this.m;
        a(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f1565b;
        if (viewPager != null) {
            a(viewPager.getAdapter(), (c.y.a.a) null);
            ViewPager viewPager2 = this.f1565b;
            ViewPager.j jVar = viewPager2.T;
            viewPager2.T = null;
            a aVar = this.l;
            List<ViewPager.i> list = viewPager2.U;
            if (list != null) {
                list.remove(aVar);
            }
            this.f1565b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1565b != null) {
            float f = this.g;
            if (f < 0.0f) {
                f = 0.0f;
            }
            a(this.f, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.f1566c.measure(childMeasureSpec2, childMeasureSpec);
        this.f1567d.measure(childMeasureSpec2, childMeasureSpec);
        this.f1568e.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(getMinHeight(), this.f1567d.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.f1567d.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.j) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.i = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.n = i;
        int i2 = (i << 24) | (this.o & 16777215);
        this.f1566c.setTextColor(i2);
        this.f1568e.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.o = i;
        this.f1567d.setTextColor(i);
        int i2 = (this.n << 24) | (this.o & 16777215);
        this.f1566c.setTextColor(i2);
        this.f1568e.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.h = i;
        requestLayout();
    }
}
