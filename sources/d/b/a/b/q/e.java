package d.b.a.b.q;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c.b.p.i.n;
import c.h.l.p;
import c.v.q;
import d.b.a.b.c0.i;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class e extends ViewGroup implements n {
    public static final int[] A = {R.attr.state_checked};
    public static final int[] B = {-16842910};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f2167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2170e;
    public final int f;
    public final int g;
    public final View.OnClickListener h;
    public final c.h.k.c<b> i;
    public boolean j;
    public int k;
    public b[] l;
    public int m;
    public int n;
    public ColorStateList o;
    public int p;
    public ColorStateList q;
    public final ColorStateList r;
    public int s;
    public int t;
    public Drawable u;
    public int v;
    public int[] w;
    public SparseArray<d.b.a.b.o.a> x;
    public f y;
    public c.b.p.i.g z;

    public e(Context context) {
        super(context, null);
        this.i = new c.h.k.d(5);
        this.m = 0;
        this.n = 0;
        this.x = new SparseArray<>(5);
        Resources resources = getResources();
        this.f2168c = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_item_max_width);
        this.f2169d = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_item_min_width);
        this.f2170e = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_active_item_max_width);
        this.f = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_active_item_min_width);
        this.g = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_height);
        this.r = a(R.attr.textColorSecondary);
        c.v.b bVar = new c.v.b();
        this.f2167b = bVar;
        bVar.b(0);
        this.f2167b.a(115L);
        this.f2167b.a((TimeInterpolator) new c.l.a.a.b());
        this.f2167b.a(new i());
        this.h = new d(this);
        this.w = new int[5];
    }

    private b getNewItem() {
        b bVarA = this.i.a();
        return bVarA == null ? new b(getContext()) : bVarA;
    }

    private void setBadgeIfNeeded(b bVar) {
        d.b.a.b.o.a aVar;
        int id = bVar.getId();
        if ((id != -1) && (aVar = this.x.get(id)) != null) {
            bVar.setBadge(aVar);
        }
    }

    public ColorStateList a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = c.b.l.a.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(c.b.a.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        return new ColorStateList(new int[][]{B, A, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(B, defaultColor), i2, defaultColor});
    }

    public void a() {
        removeAllViews();
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    this.i.a(bVar);
                    ImageView imageView = bVar.h;
                    if (bVar.a()) {
                        if (imageView != null) {
                            bVar.setClipChildren(true);
                            bVar.setClipToPadding(true);
                            d.b.a.b.o.b.a(bVar.p, imageView, bVar.a(imageView));
                        }
                        bVar.p = null;
                    }
                }
            }
        }
        if (this.z.size() == 0) {
            this.m = 0;
            this.n = 0;
            this.l = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.z.size(); i++) {
            hashSet.add(Integer.valueOf(this.z.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.x.size(); i2++) {
            int iKeyAt = this.x.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.x.delete(iKeyAt);
            }
        }
        this.l = new b[this.z.size()];
        boolean zA = a(this.k, this.z.d().size());
        for (int i3 = 0; i3 < this.z.size(); i3++) {
            this.y.f2173d = true;
            this.z.getItem(i3).setCheckable(true);
            this.y.f2173d = false;
            b newItem = getNewItem();
            this.l[i3] = newItem;
            newItem.setIconTintList(this.o);
            newItem.setIconSize(this.p);
            newItem.setTextColor(this.r);
            newItem.setTextAppearanceInactive(this.s);
            newItem.setTextAppearanceActive(this.t);
            newItem.setTextColor(this.q);
            Drawable drawable = this.u;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.v);
            }
            newItem.setShifting(zA);
            newItem.setLabelVisibilityMode(this.k);
            newItem.a((c.b.p.i.i) this.z.getItem(i3), 0);
            newItem.setItemPosition(i3);
            newItem.setOnClickListener(this.h);
            if (this.m != 0 && this.z.getItem(i3).getItemId() == this.m) {
                this.n = i3;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.z.size() - 1, this.n);
        this.n = iMin;
        this.z.getItem(iMin).setChecked(true);
    }

    @Override // c.b.p.i.n
    public void a(c.b.p.i.g gVar) {
        this.z = gVar;
    }

    public final boolean a(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    public SparseArray<d.b.a.b.o.a> getBadgeDrawables() {
        return this.x;
    }

    public ColorStateList getIconTintList() {
        return this.o;
    }

    public Drawable getItemBackground() {
        b[] bVarArr = this.l;
        return (bVarArr == null || bVarArr.length <= 0) ? this.u : bVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.v;
    }

    public int getItemIconSize() {
        return this.p;
    }

    public int getItemTextAppearanceActive() {
        return this.t;
    }

    public int getItemTextAppearanceInactive() {
        return this.s;
    }

    public ColorStateList getItemTextColor() {
        return this.q;
    }

    public int getLabelVisibilityMode() {
        return this.k;
    }

    public int getSelectedItemId() {
        return this.m;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                if (p.l(this) == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.z.d().size();
        int childCount = getChildCount();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.g, 1073741824);
        if (a(this.k, size2) && this.j) {
            View childAt = getChildAt(this.n);
            int iMax = this.f;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f2170e, RecyclerView.UNDEFINED_DURATION), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i3 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f2169d * i3), Math.min(iMax, this.f2170e));
            int i4 = size - iMin;
            int iMin2 = Math.min(i4 / (i3 == 0 ? 1 : i3), this.f2168c);
            int i5 = i4 - (i3 * iMin2);
            int i6 = 0;
            while (i6 < childCount) {
                if (getChildAt(i6).getVisibility() != 8) {
                    this.w[i6] = i6 == this.n ? iMin : iMin2;
                    if (i5 > 0) {
                        int[] iArr = this.w;
                        iArr[i6] = iArr[i6] + 1;
                        i5--;
                    }
                } else {
                    this.w[i6] = 0;
                }
                i6++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 == 0 ? 1 : size2), this.f2170e);
            int i7 = size - (size2 * iMin3);
            for (int i8 = 0; i8 < childCount; i8++) {
                if (getChildAt(i8).getVisibility() != 8) {
                    int[] iArr2 = this.w;
                    iArr2[i8] = iMin3;
                    if (i7 > 0) {
                        iArr2[i8] = iArr2[i8] + 1;
                        i7--;
                    }
                } else {
                    this.w[i8] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.w[i9], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(this.g, iMakeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<d.b.a.b.o.a> sparseArray) {
        this.x = sparseArray;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.o = colorStateList;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.u = drawable;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.v = i;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(i);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.j = z;
    }

    public void setItemIconSize(int i) {
        this.p = i;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.t = i;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.q;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.s = i;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.q;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.q = colorStateList;
        b[] bVarArr = this.l;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.k = i;
    }

    public void setPresenter(f fVar) {
        this.y = fVar;
    }
}
