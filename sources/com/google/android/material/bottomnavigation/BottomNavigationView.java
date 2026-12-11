package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import c.b.p.i.g;
import c.b.p.i.m;
import c.b.q.x0;
import c.h.l.p;
import com.portableandroid.classicboy.MainMenuActivity;
import d.b.a.a.b.l.o;
import d.b.a.b.c0.j;
import d.b.a.b.c0.n;
import d.b.a.b.k;
import d.b.a.b.l;
import d.b.a.b.q.e;
import d.b.a.b.q.f;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {
    public static final int i = k.Widget_Design_BottomNavigationView;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f1602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f1603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f1604e;
    public MenuInflater f;
    public c g;
    public b h;

    public class a implements g.a {
        public a() {
        }

        @Override // c.b.p.i.g.a
        public void a(g gVar) {
        }

        @Override // c.b.p.i.g.a
        public boolean a(g gVar, MenuItem menuItem) {
            if (BottomNavigationView.this.h == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                c cVar = BottomNavigationView.this.g;
                return (cVar == null || MainMenuActivity.this.a(menuItem)) ? false : true;
            }
            BottomNavigationView.this.h.a(menuItem);
            return true;
        }
    }

    public interface b {
        void a(MenuItem menuItem);
    }

    public interface c {
    }

    public static class d extends c.j.a.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Bundle f1606d;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new d[i];
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1606d = parcel.readBundle(classLoader);
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            parcel.writeBundle(this.f1606d);
        }
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.b.a.b.b.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i2) {
        e eVar;
        ColorStateList colorStateListA;
        super(j.b(context, attributeSet, i2, i), attributeSet, i2);
        this.f1603d = new f();
        Context context2 = getContext();
        this.f1601b = new d.b.a.b.q.c(context2);
        this.f1602c = new e(context2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f1602c.setLayoutParams(layoutParams);
        f fVar = this.f1603d;
        e eVar2 = this.f1602c;
        fVar.f2172c = eVar2;
        fVar.f2174e = 1;
        eVar2.setPresenter(fVar);
        g gVar = this.f1601b;
        gVar.a(this.f1603d, gVar.a);
        f fVar2 = this.f1603d;
        getContext();
        g gVar2 = this.f1601b;
        fVar2.f2171b = gVar2;
        fVar2.f2172c.z = gVar2;
        int[] iArr = l.BottomNavigationView;
        int i3 = k.Widget_Design_BottomNavigationView;
        int[] iArr2 = {l.BottomNavigationView_itemTextAppearanceInactive, l.BottomNavigationView_itemTextAppearanceActive};
        j.a(context2, attributeSet, i2, i3);
        j.a(context2, attributeSet, iArr, i2, i3, iArr2);
        x0 x0Var = new x0(context2, context2.obtainStyledAttributes(attributeSet, iArr, i2, i3));
        if (x0Var.f(l.BottomNavigationView_itemIconTint)) {
            eVar = this.f1602c;
            colorStateListA = x0Var.a(l.BottomNavigationView_itemIconTint);
        } else {
            eVar = this.f1602c;
            colorStateListA = eVar.a(R.attr.textColorSecondary);
        }
        eVar.setIconTintList(colorStateListA);
        setItemIconSize(x0Var.c(l.BottomNavigationView_itemIconSize, getResources().getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_icon_size)));
        if (x0Var.f(l.BottomNavigationView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(x0Var.g(l.BottomNavigationView_itemTextAppearanceInactive, 0));
        }
        if (x0Var.f(l.BottomNavigationView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(x0Var.g(l.BottomNavigationView_itemTextAppearanceActive, 0));
        }
        if (x0Var.f(l.BottomNavigationView_itemTextColor)) {
            setItemTextColor(x0Var.a(l.BottomNavigationView_itemTextColor));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            d.b.a.b.h0.g gVar3 = new d.b.a.b.h0.g();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                gVar3.a(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar3.f2044b.f2048b = new d.b.a.b.z.a(context2);
            gVar3.j();
            p.a(this, gVar3);
        }
        if (x0Var.f(l.BottomNavigationView_elevation)) {
            p.a(this, x0Var.c(l.BottomNavigationView_elevation, 0));
        }
        b.a.a.a.a.a(getBackground().mutate(), o.a(context2, x0Var, l.BottomNavigationView_backgroundTint));
        setLabelVisibilityMode(x0Var.e(l.BottomNavigationView_labelVisibilityMode, -1));
        setItemHorizontalTranslationEnabled(x0Var.a(l.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        int iG = x0Var.g(l.BottomNavigationView_itemBackground, 0);
        if (iG != 0) {
            this.f1602c.setItemBackgroundRes(iG);
        } else {
            setItemRippleColor(o.a(context2, x0Var, l.BottomNavigationView_itemRippleColor));
        }
        if (x0Var.f(l.BottomNavigationView_menu)) {
            int iG2 = x0Var.g(l.BottomNavigationView_menu, 0);
            this.f1603d.f2173d = true;
            getMenuInflater().inflate(iG2, this.f1601b);
            f fVar3 = this.f1603d;
            fVar3.f2173d = false;
            fVar3.a(true);
        }
        x0Var.f768b.recycle();
        addView(this.f1602c, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            View view = new View(context2);
            view.setBackgroundColor(c.h.e.a.a(context2, d.b.a.b.c.design_bottom_navigation_shadow_color));
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_shadow_height)));
            addView(view);
        }
        this.f1601b.a(new a());
        p.a(this, new d.b.a.b.c0.k(new d.b.a.b.q.g(this), new n(p.p(this), getPaddingTop(), p.o(this), getPaddingBottom())));
        if (!p.x(this)) {
            addOnAttachStateChangeListener(new d.b.a.b.c0.l());
        } else if (Build.VERSION.SDK_INT >= 20) {
            requestApplyInsets();
        } else {
            requestFitSystemWindows();
        }
    }

    private MenuInflater getMenuInflater() {
        if (this.f == null) {
            this.f = new c.b.p.f(getContext());
        }
        return this.f;
    }

    public Drawable getItemBackground() {
        return this.f1602c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f1602c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f1602c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f1602c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f1604e;
    }

    public int getItemTextAppearanceActive() {
        return this.f1602c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f1602c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f1602c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f1602c.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f1601b;
    }

    public int getSelectedItemId() {
        return this.f1602c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof d.b.a.b.h0.g) {
            o.a((View) this, (d.b.a.b.h0.g) background);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.f1129b);
        g gVar = this.f1601b;
        Bundle bundle = dVar.f1606d;
        if (gVar == null) {
            throw null;
        }
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || gVar.v.isEmpty()) {
            return;
        }
        for (WeakReference<m> weakReference : gVar.v) {
            m mVar = weakReference.get();
            if (mVar == null) {
                gVar.v.remove(weakReference);
            } else {
                int iB = mVar.b();
                if (iB > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(iB)) != null) {
                    mVar.a(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableE;
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f1606d = bundle;
        g gVar = this.f1601b;
        if (!gVar.v.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            for (WeakReference<m> weakReference : gVar.v) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    gVar.v.remove(weakReference);
                } else {
                    int iB = mVar.b();
                    if (iB > 0 && (parcelableE = mVar.e()) != null) {
                        sparseArray.put(iB, parcelableE);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return dVar;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        o.a(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f1602c.setItemBackground(drawable);
        this.f1604e = null;
    }

    public void setItemBackgroundResource(int i2) {
        this.f1602c.setItemBackgroundRes(i2);
        this.f1604e = null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        e eVar = this.f1602c;
        if (eVar.j != z) {
            eVar.setItemHorizontalTranslationEnabled(z);
            this.f1603d.a(false);
        }
    }

    public void setItemIconSize(int i2) {
        this.f1602c.setItemIconSize(i2);
    }

    public void setItemIconSizeRes(int i2) {
        setItemIconSize(getResources().getDimensionPixelSize(i2));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f1602c.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2;
        if (this.f1604e == colorStateList) {
            if (colorStateList != null || this.f1602c.getItemBackground() == null) {
                return;
            }
            this.f1602c.setItemBackground(null);
            return;
        }
        this.f1604e = colorStateList;
        if (colorStateList == null) {
            this.f1602c.setItemBackground(null);
            return;
        }
        if (d.b.a.b.f0.b.a) {
            colorStateList2 = new ColorStateList(new int[][]{d.b.a.b.f0.b.j, StateSet.NOTHING}, new int[]{d.b.a.b.f0.b.a(colorStateList, d.b.a.b.f0.b.f), d.b.a.b.f0.b.a(colorStateList, d.b.a.b.f0.b.f2035b)});
        } else {
            int[] iArr = d.b.a.b.f0.b.f;
            int[] iArr2 = d.b.a.b.f0.b.g;
            int[] iArr3 = d.b.a.b.f0.b.h;
            int[] iArr4 = d.b.a.b.f0.b.i;
            int[] iArr5 = d.b.a.b.f0.b.f2035b;
            int[] iArr6 = d.b.a.b.f0.b.f2036c;
            int[] iArr7 = d.b.a.b.f0.b.f2037d;
            int[] iArr8 = d.b.a.b.f0.b.f2038e;
            colorStateList2 = new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, d.b.a.b.f0.b.j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{d.b.a.b.f0.b.a(colorStateList, iArr), d.b.a.b.f0.b.a(colorStateList, iArr2), d.b.a.b.f0.b.a(colorStateList, iArr3), d.b.a.b.f0.b.a(colorStateList, iArr4), 0, d.b.a.b.f0.b.a(colorStateList, iArr5), d.b.a.b.f0.b.a(colorStateList, iArr6), d.b.a.b.f0.b.a(colorStateList, iArr7), d.b.a.b.f0.b.a(colorStateList, iArr8), 0});
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1602c.setItemBackground(new RippleDrawable(colorStateList2, null, null));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5f);
        Drawable drawableE = b.a.a.a.a.e(gradientDrawable);
        b.a.a.a.a.a(drawableE, colorStateList2);
        this.f1602c.setItemBackground(drawableE);
    }

    public void setItemTextAppearanceActive(int i2) {
        this.f1602c.setItemTextAppearanceActive(i2);
    }

    public void setItemTextAppearanceInactive(int i2) {
        this.f1602c.setItemTextAppearanceInactive(i2);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f1602c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i2) {
        if (this.f1602c.getLabelVisibilityMode() != i2) {
            this.f1602c.setLabelVisibilityMode(i2);
            this.f1603d.a(false);
        }
    }

    public void setOnNavigationItemReselectedListener(b bVar) {
        this.h = bVar;
    }

    public void setOnNavigationItemSelectedListener(c cVar) {
        this.g = cVar;
    }

    public void setSelectedItemId(int i2) {
        MenuItem menuItemFindItem = this.f1601b.findItem(i2);
        if (menuItemFindItem == null || this.f1601b.a(menuItemFindItem, this.f1603d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
