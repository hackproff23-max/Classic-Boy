package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c.b.j;
import c.b.p.i.i;
import c.b.p.i.m;
import c.b.p.i.r;
import c.b.q.d0;
import c.b.q.d1;
import c.b.q.l;
import c.b.q.n;
import c.b.q.p0;
import c.b.q.x0;
import c.b.q.z;
import c.b.q.z0;
import c.h.l.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList<View> E;
    public final ArrayList<View> F;
    public final int[] G;
    public f H;
    public final ActionMenuView.e I;
    public z0 J;
    public c.b.q.c K;
    public d L;
    public m.a M;
    public c.b.p.i.g.a N;
    public boolean O;
    public final Runnable P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActionMenuView f134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageButton f137e;
    public ImageView f;
    public Drawable g;
    public CharSequence h;
    public ImageButton i;
    public View j;
    public Context k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public p0 u;
    public int v;
    public int w;
    public int x;
    public CharSequence y;
    public CharSequence z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.g();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = Toolbar.this.L;
            i iVar = dVar == null ? null : dVar.f141c;
            if (iVar != null) {
                iVar.collapseActionView();
            }
        }
    }

    public class d implements m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.b.p.i.g f140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i f141c;

        public d() {
        }

        @Override // c.b.p.i.m
        public void a(Context context, c.b.p.i.g gVar) {
            i iVar;
            c.b.p.i.g gVar2 = this.f140b;
            if (gVar2 != null && (iVar = this.f141c) != null) {
                gVar2.a(iVar);
            }
            this.f140b = gVar;
        }

        @Override // c.b.p.i.m
        public void a(Parcelable parcelable) {
        }

        @Override // c.b.p.i.m
        public void a(c.b.p.i.g gVar, boolean z) {
        }

        @Override // c.b.p.i.m
        public void a(m.a aVar) {
        }

        @Override // c.b.p.i.m
        public void a(boolean z) {
            if (this.f141c != null) {
                c.b.p.i.g gVar = this.f140b;
                boolean z2 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f140b.getItem(i) == this.f141c) {
                            z2 = true;
                            break;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                a(this.f140b, this.f141c);
            }
        }

        @Override // c.b.p.i.m
        public boolean a(c.b.p.i.g gVar, i iVar) {
            KeyEvent.Callback callback = Toolbar.this.j;
            if (callback instanceof c.b.p.b) {
                ((c.b.p.b) callback).b();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.j);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.i);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.j = null;
            int size = toolbar3.F.size();
            while (true) {
                size--;
                if (size < 0) {
                    toolbar3.F.clear();
                    this.f141c = null;
                    Toolbar.this.requestLayout();
                    iVar.C = false;
                    iVar.n.b(false);
                    return true;
                }
                toolbar3.addView(toolbar3.F.get(size));
            }
        }

        @Override // c.b.p.i.m
        public boolean a(r rVar) {
            return false;
        }

        @Override // c.b.p.i.m
        public int b() {
            return 0;
        }

        @Override // c.b.p.i.m
        public boolean b(c.b.p.i.g gVar, i iVar) {
            Toolbar.this.a();
            ViewParent parent = Toolbar.this.i.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.i);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.i);
            }
            Toolbar.this.j = iVar.getActionView();
            this.f141c = iVar;
            ViewParent parent2 = Toolbar.this.j.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.j);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.a = 8388611 | (toolbar4.o & 112);
                eVarGenerateDefaultLayoutParams.f143b = 2;
                toolbar4.j.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.j);
            }
            Toolbar toolbar6 = Toolbar.this;
            int childCount = toolbar6.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar6.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f143b != 2 && childAt != toolbar6.f134b) {
                    toolbar6.removeViewAt(childCount);
                    toolbar6.F.add(childAt);
                }
            }
            Toolbar.this.requestLayout();
            iVar.C = true;
            iVar.n.b(false);
            KeyEvent.Callback callback = Toolbar.this.j;
            if (callback instanceof c.b.p.b) {
                ((c.b.p.b) callback).a();
            }
            return true;
        }

        @Override // c.b.p.i.m
        public boolean d() {
            return false;
        }

        @Override // c.b.p.i.m
        public Parcelable e() {
            return null;
        }
    }

    public static class e extends c.b.k.a.C0009a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f143b;

        public e(int i, int i2) {
            super(i, i2);
            this.f143b = 0;
            this.a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f143b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f143b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f143b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(e eVar) {
            super((c.b.k.a.C0009a) eVar);
            this.f143b = 0;
            this.f143b = eVar.f143b;
        }

        public e(c.b.k.a.C0009a c0009a) {
            super(c0009a);
            this.f143b = 0;
        }
    }

    public interface f {
    }

    public static class g extends c.j.a.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f145e;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new g[i];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f144d = parcel.readInt();
            this.f145e = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            parcel.writeInt(this.f144d);
            parcel.writeInt(this.f145e ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.a.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = 8388627;
        this.E = new ArrayList<>();
        this.F = new ArrayList<>();
        this.G = new int[2];
        this.I = new a();
        this.P = new b();
        x0 x0VarA = x0.a(getContext(), attributeSet, j.Toolbar, i, 0);
        p.a(this, context, j.Toolbar, attributeSet, x0VarA.f768b, i, 0);
        this.m = x0VarA.g(j.Toolbar_titleTextAppearance, 0);
        this.n = x0VarA.g(j.Toolbar_subtitleTextAppearance, 0);
        this.x = x0VarA.e(j.Toolbar_android_gravity, this.x);
        this.o = x0VarA.e(j.Toolbar_buttonGravity, 48);
        int iB = x0VarA.b(j.Toolbar_titleMargin, 0);
        iB = x0VarA.f(j.Toolbar_titleMargins) ? x0VarA.b(j.Toolbar_titleMargins, iB) : iB;
        this.t = iB;
        this.s = iB;
        this.r = iB;
        this.q = iB;
        int iB2 = x0VarA.b(j.Toolbar_titleMarginStart, -1);
        if (iB2 >= 0) {
            this.q = iB2;
        }
        int iB3 = x0VarA.b(j.Toolbar_titleMarginEnd, -1);
        if (iB3 >= 0) {
            this.r = iB3;
        }
        int iB4 = x0VarA.b(j.Toolbar_titleMarginTop, -1);
        if (iB4 >= 0) {
            this.s = iB4;
        }
        int iB5 = x0VarA.b(j.Toolbar_titleMarginBottom, -1);
        if (iB5 >= 0) {
            this.t = iB5;
        }
        this.p = x0VarA.c(j.Toolbar_maxButtonHeight, -1);
        int iB6 = x0VarA.b(j.Toolbar_contentInsetStart, RecyclerView.UNDEFINED_DURATION);
        int iB7 = x0VarA.b(j.Toolbar_contentInsetEnd, RecyclerView.UNDEFINED_DURATION);
        int iC = x0VarA.c(j.Toolbar_contentInsetLeft, 0);
        int iC2 = x0VarA.c(j.Toolbar_contentInsetRight, 0);
        b();
        p0 p0Var = this.u;
        p0Var.h = false;
        if (iC != Integer.MIN_VALUE) {
            p0Var.f720e = iC;
            p0Var.a = iC;
        }
        if (iC2 != Integer.MIN_VALUE) {
            p0Var.f = iC2;
            p0Var.f717b = iC2;
        }
        if (iB6 != Integer.MIN_VALUE || iB7 != Integer.MIN_VALUE) {
            this.u.a(iB6, iB7);
        }
        this.v = x0VarA.b(j.Toolbar_contentInsetStartWithNavigation, RecyclerView.UNDEFINED_DURATION);
        this.w = x0VarA.b(j.Toolbar_contentInsetEndWithActions, RecyclerView.UNDEFINED_DURATION);
        this.g = x0VarA.b(j.Toolbar_collapseIcon);
        this.h = x0VarA.e(j.Toolbar_collapseContentDescription);
        CharSequence charSequenceE = x0VarA.e(j.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceE)) {
            setTitle(charSequenceE);
        }
        CharSequence charSequenceE2 = x0VarA.e(j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceE2)) {
            setSubtitle(charSequenceE2);
        }
        this.k = getContext();
        setPopupTheme(x0VarA.g(j.Toolbar_popupTheme, 0));
        Drawable drawableB = x0VarA.b(j.Toolbar_navigationIcon);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence charSequenceE3 = x0VarA.e(j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceE3)) {
            setNavigationContentDescription(charSequenceE3);
        }
        Drawable drawableB2 = x0VarA.b(j.Toolbar_logo);
        if (drawableB2 != null) {
            setLogo(drawableB2);
        }
        CharSequence charSequenceE4 = x0VarA.e(j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceE4)) {
            setLogoDescription(charSequenceE4);
        }
        if (x0VarA.f(j.Toolbar_titleTextColor)) {
            setTitleTextColor(x0VarA.a(j.Toolbar_titleTextColor));
        }
        if (x0VarA.f(j.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(x0VarA.a(j.Toolbar_subtitleTextColor));
        }
        if (x0VarA.f(j.Toolbar_menu)) {
            getMenuInflater().inflate(x0VarA.g(j.Toolbar_menu, 0), getMenu());
        }
        x0VarA.f768b.recycle();
    }

    private MenuInflater getMenuInflater() {
        return new c.b.p.f(getContext());
    }

    public final int a(int i) {
        int iL = p.l(this);
        int iA = b.a.a.a.a.a(i, iL) & 7;
        if (iA == 1 || iA == 3 || iA == 5) {
            return iA;
        }
        return iL == 1 ? 5 : 3;
    }

    public final int a(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return b.a.a.a.a.a(marginLayoutParams) + b.a.a.a.a.b(marginLayoutParams);
    }

    public final int a(View view, int i) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = eVar.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.x & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final int a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final int a(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iA = a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iA, iMax + measuredWidth, view.getMeasuredHeight() + iA);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public void a() {
        if (this.i == null) {
            l lVar = new l(getContext(), null, c.b.a.toolbarNavigationButtonStyle);
            this.i = lVar;
            lVar.setImageDrawable(this.g);
            this.i.setContentDescription(this.h);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.a = 8388611 | (this.o & 112);
            eVarGenerateDefaultLayoutParams.f143b = 2;
            this.i.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.i.setOnClickListener(new c());
        }
    }

    public final void a(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void a(View view, boolean z) {
        e eVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            eVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        }
        eVarGenerateLayoutParams.f143b = 1;
        if (!z || this.j == null) {
            addView(view, eVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateLayoutParams);
            this.F.add(view);
        }
    }

    public final void a(List<View> list, int i) {
        boolean z = p.l(this) == 1;
        int childCount = getChildCount();
        int iA = b.a.a.a.a.a(i, p.l(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f143b == 0 && d(childAt) && a(eVar.a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f143b == 0 && d(childAt2) && a(eVar2.a) == iA) {
                list.add(childAt2);
            }
        }
    }

    public final int b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final int b(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iA = a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iA, iMax, view.getMeasuredHeight() + iA);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final void b() {
        if (this.u == null) {
            this.u = new p0();
        }
    }

    public final void c() {
        d();
        ActionMenuView actionMenuView = this.f134b;
        if (actionMenuView.q == null) {
            c.b.p.i.g gVar = (c.b.p.i.g) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new d();
            }
            this.f134b.setExpandedActionViewsExclusive(true);
            gVar.a(this.L, this.k);
        }
    }

    public final boolean c(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        if (this.f134b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f134b = actionMenuView;
            actionMenuView.setPopupTheme(this.l);
            this.f134b.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.f134b;
            m.a aVar = this.M;
            c.b.p.i.g.a aVar2 = this.N;
            actionMenuView2.v = aVar;
            actionMenuView2.w = aVar2;
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.a = 8388613 | (this.o & 112);
            this.f134b.setLayoutParams(eVarGenerateDefaultLayoutParams);
            a((View) this.f134b, false);
        }
    }

    public final boolean d(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void e() {
        if (this.f137e == null) {
            this.f137e = new l(getContext(), null, c.b.a.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.a = 8388611 | (this.o & 112);
            this.f137e.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    public boolean f() {
        ActionMenuView actionMenuView = this.f134b;
        if (actionMenuView != null) {
            c.b.q.c cVar = actionMenuView.u;
            if (cVar != null && cVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        ActionMenuView actionMenuView = this.f134b;
        if (actionMenuView != null) {
            c.b.q.c cVar = actionMenuView.u;
            if (cVar != null && cVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof c.b.k.a.C0009a) {
            return new e((c.b.k.a.C0009a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        p0 p0Var = this.u;
        if (p0Var != null) {
            return p0Var.g ? p0Var.a : p0Var.f717b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        p0 p0Var = this.u;
        if (p0Var != null) {
            return p0Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        p0 p0Var = this.u;
        if (p0Var != null) {
            return p0Var.f717b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        p0 p0Var = this.u;
        if (p0Var != null) {
            return p0Var.g ? p0Var.f717b : p0Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        c.b.p.i.g gVar;
        ActionMenuView actionMenuView = this.f134b;
        return actionMenuView != null && (gVar = actionMenuView.q) != null && gVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.w, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return p.l(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return p.l(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        c();
        return this.f134b.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f137e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f137e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public c.b.q.c getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        c();
        return this.f134b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.z;
    }

    public final TextView getSubtitleTextView() {
        return this.f136d;
    }

    public CharSequence getTitle() {
        return this.y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.r;
    }

    public int getTitleMarginStart() {
        return this.q;
    }

    public int getTitleMarginTop() {
        return this.s;
    }

    public final TextView getTitleTextView() {
        return this.f135c;
    }

    public d0 getWrapper() {
        if (this.J == null) {
            this.J = new z0(this, true);
        }
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.P);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0234  */
    /* JADX WARN: Code duplicated, block: B:101:0x0257  */
    /* JADX WARN: Code duplicated, block: B:103:0x025a  */
    /* JADX WARN: Code duplicated, block: B:104:0x027c  */
    /* JADX WARN: Code duplicated, block: B:106:0x027f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0284  */
    /* JADX WARN: Code duplicated, block: B:110:0x0295 A[LOOP:0: B:109:0x0293->B:110:0x0295, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b7 A[LOOP:1: B:112:0x02b5->B:113:0x02b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02dc A[LOOP:2: B:115:0x02da->B:116:0x02dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x031f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0323  */
    /* JADX WARN: Code duplicated, block: B:125:0x032e A[LOOP:3: B:124:0x032c->B:125:0x032e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0144 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x0181  */
    /* JADX WARN: Code duplicated, block: B:79:0x018d  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x0210  */
    /* JADX WARN: Code duplicated, block: B:93:0x0213  */
    /* JADX WARN: Code duplicated, block: B:95:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0220  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA;
        int iB;
        int iMax;
        int iMin;
        boolean zD;
        boolean zD2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        e eVar;
        e eVar2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iMax3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int iA2;
        int i18;
        int i19;
        int size2;
        int i20;
        ArrayList<View> arrayList;
        int i21;
        int size3;
        int i22;
        int i23;
        int measuredWidth;
        int i24;
        int i25;
        int size4;
        int iA3;
        int i26;
        ImageView imageView;
        View view;
        ActionMenuView actionMenuView;
        ImageButton imageButton;
        boolean z3 = p.l(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (d(this.f137e)) {
            ImageButton imageButton2 = this.f137e;
            if (z3) {
                iB = b(imageButton2, i27, iArr, iMin2);
                iA = paddingLeft;
            } else {
                iA = a(imageButton2, paddingLeft, iArr, iMin2);
            }
            if (d(this.i)) {
                imageButton = this.i;
                if (z3) {
                    iB = b(imageButton, iB, iArr, iMin2);
                } else {
                    iA = a(imageButton, iA, iArr, iMin2);
                }
            }
            if (d(this.f134b)) {
                actionMenuView = this.f134b;
                if (z3) {
                    iA = a(actionMenuView, iA, iArr, iMin2);
                } else {
                    iB = b(actionMenuView, iB, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iA);
            iArr[1] = Math.max(0, currentContentInsetRight - (i27 - iB));
            iMax = Math.max(iA, currentContentInsetLeft);
            iMin = Math.min(iB, i27 - currentContentInsetRight);
            if (d(this.j)) {
                view = this.j;
                if (z3) {
                    iMin = b(view, iMin, iArr, iMin2);
                } else {
                    iMax = a(view, iMax, iArr, iMin2);
                }
            }
            if (d(this.f)) {
                imageView = this.f;
                if (z3) {
                    iMin = b(imageView, iMin, iArr, iMin2);
                } else {
                    iMax = a(imageView, iMax, iArr, iMin2);
                }
            }
            zD = d(this.f135c);
            zD2 = d(this.f136d);
            if (zD) {
                e eVar3 = (e) this.f135c.getLayoutParams();
                measuredHeight = this.f135c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zD2) {
                e eVar4 = (e) this.f136d.getLayoutParams();
                measuredHeight += this.f136d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zD || zD2) {
                if (zD) {
                    textView = this.f135c;
                } else {
                    textView = this.f136d;
                }
                if (zD2) {
                    textView2 = this.f136d;
                } else {
                    textView2 = this.f135c;
                }
                eVar = (e) textView.getLayoutParams();
                eVar2 = (e) textView2.getLayoutParams();
                z2 = (!zD && this.f135c.getMeasuredWidth() > 0) || (zD2 && this.f136d.getMeasuredWidth() > 0);
                i5 = this.x & 112;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
                } else if (i5 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    i14 = this.s;
                    if (iMax3 < i13 + i14) {
                        iMax3 = i13 + i14;
                    } else {
                        i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i17 = this.t;
                        if (i15 < i16 + i17) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.q;
                    } else {
                        i10 = 0;
                    }
                    int i28 = i10 - iArr[1];
                    iMin -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zD) {
                        e eVar5 = (e) this.f135c.getLayoutParams();
                        int measuredWidth2 = iMin - this.f135c.getMeasuredWidth();
                        int measuredHeight2 = this.f135c.getMeasuredHeight() + paddingTop;
                        this.f135c.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.r;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zD2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                        this.f136d.layout(iMin - this.f136d.getMeasuredWidth(), i29, iMin, this.f136d.getMeasuredHeight() + i29);
                        i12 = iMin - this.r;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.q;
                    } else {
                        i7 = 0;
                    }
                    int i30 = i7 - iArr[0];
                    iMax2 = Math.max(0, i30) + iMax;
                    iArr[0] = Math.max(0, -i30);
                    if (zD) {
                        e eVar6 = (e) this.f135c.getLayoutParams();
                        int measuredWidth3 = this.f135c.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.f135c.getMeasuredHeight() + paddingTop;
                        this.f135c.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i8 = iMax2;
                    }
                    if (zD2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f136d.getMeasuredWidth() + iMax2;
                        this.f136d.layout(iMax2, i31, measuredWidth4, this.f136d.getMeasuredHeight() + i31);
                        i9 = measuredWidth4 + this.r;
                    } else {
                        i9 = iMax2;
                    }
                    if (z2) {
                        iMax = Math.max(i8, i9);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                i6 = paddingLeft;
                iMin2 = iMin2;
            }
            a(this.E, 3);
            size = this.E.size();
            iA2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iA2 = a(this.E.get(i18), iA2, iArr, iMin2);
            }
            i19 = iMin2;
            a(this.E, 5);
            size2 = this.E.size();
            for (i20 = 0; i20 < size2; i20++) {
                iMin = b(this.E.get(i20), iMin, iArr, i19);
            }
            a(this.E, 1);
            arrayList = this.E;
            int i32 = iArr[0];
            i21 = iArr[1];
            size3 = arrayList.size();
            i22 = i32;
            i23 = 0;
            measuredWidth = 0;
            while (i23 < size3) {
                View view2 = arrayList.get(i23);
                e eVar7 = (e) view2.getLayoutParams();
                int i33 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i22;
                int i34 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i21;
                int iMax4 = Math.max(0, i33);
                int iMax5 = Math.max(0, i34);
                int iMax6 = Math.max(0, -i33);
                int iMax7 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax4 + iMax5;
                i23++;
                i21 = iMax7;
                i22 = iMax6;
            }
            i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iA2) {
                if (i25 > iMin) {
                    iA2 = i24 - (i25 - iMin);
                } else {
                    iA2 = i24;
                }
            }
            size4 = this.E.size();
            iA3 = iA2;
            for (i26 = 0; i26 < size4; i26++) {
                iA3 = a(this.E.get(i26), iA3, iArr, i19);
            }
            this.E.clear();
        }
        iA = paddingLeft;
        iB = i27;
        if (d(this.i)) {
            imageButton = this.i;
            if (z3) {
                iB = b(imageButton, iB, iArr, iMin2);
            } else {
                iA = a(imageButton, iA, iArr, iMin2);
            }
        }
        if (d(this.f134b)) {
            actionMenuView = this.f134b;
            if (z3) {
                iA = a(actionMenuView, iA, iArr, iMin2);
            } else {
                iB = b(actionMenuView, iB, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iA);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - iB));
        iMax = Math.max(iA, currentContentInsetLeft2);
        iMin = Math.min(iB, i27 - currentContentInsetRight2);
        if (d(this.j)) {
            view = this.j;
            if (z3) {
                iMin = b(view, iMin, iArr, iMin2);
            } else {
                iMax = a(view, iMax, iArr, iMin2);
            }
        }
        if (d(this.f)) {
            imageView = this.f;
            if (z3) {
                iMin = b(imageView, iMin, iArr, iMin2);
            } else {
                iMax = a(imageView, iMax, iArr, iMin2);
            }
        }
        zD = d(this.f135c);
        zD2 = d(this.f136d);
        if (zD) {
            e eVar8 = (e) this.f135c.getLayoutParams();
            measuredHeight = this.f135c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).topMargin + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zD2) {
            e eVar9 = (e) this.f136d.getLayoutParams();
            measuredHeight += this.f136d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar9).topMargin + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
        }
        if (zD) {
            if (zD) {
                textView = this.f135c;
            } else {
                textView = this.f136d;
            }
            if (zD2) {
                textView2 = this.f136d;
            } else {
                textView2 = this.f135c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zD) {
            }
            i5 = this.x & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i14 = this.s;
                if (iMax3 < i13 + i14) {
                    iMax3 = i13 + i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zD) {
                    e eVar10 = (e) this.f135c.getLayoutParams();
                    int measuredWidth5 = iMin - this.f135c.getMeasuredWidth();
                    int measuredHeight4 = this.f135c.getMeasuredHeight() + paddingTop;
                    this.f135c.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.r;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zD2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                    this.f136d.layout(iMin - this.f136d.getMeasuredWidth(), i211, iMin, this.f136d.getMeasuredHeight() + i211);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i35 = i7 - iArr[0];
                iMax2 = Math.max(0, i35) + iMax;
                iArr[0] = Math.max(0, -i35);
                if (zD) {
                    e eVar11 = (e) this.f135c.getLayoutParams();
                    int measuredWidth6 = this.f135c.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.f135c.getMeasuredHeight() + paddingTop;
                    this.f135c.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.r;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zD2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f136d.getMeasuredWidth() + iMax2;
                    this.f136d.layout(iMax2, i36, measuredWidth7, this.f136d.getMeasuredHeight() + i36);
                    i9 = measuredWidth7 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        } else {
            if (zD) {
                textView = this.f135c;
            } else {
                textView = this.f136d;
            }
            if (zD2) {
                textView2 = this.f136d;
            } else {
                textView2 = this.f135c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zD) {
            }
            i5 = this.x & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i14 = this.s;
                if (iMax3 < i13 + i14) {
                    iMax3 = i13 + i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i212 = i10 - iArr[1];
                iMin -= Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zD) {
                    e eVar12 = (e) this.f135c.getLayoutParams();
                    int measuredWidth8 = iMin - this.f135c.getMeasuredWidth();
                    int measuredHeight6 = this.f135c.getMeasuredHeight() + paddingTop;
                    this.f135c.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.r;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zD2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                    this.f136d.layout(iMin - this.f136d.getMeasuredWidth(), i213, iMin, this.f136d.getMeasuredHeight() + i213);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i37 = i7 - iArr[0];
                iMax2 = Math.max(0, i37) + iMax;
                iArr[0] = Math.max(0, -i37);
                if (zD) {
                    e eVar13 = (e) this.f135c.getLayoutParams();
                    int measuredWidth9 = this.f135c.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.f135c.getMeasuredHeight() + paddingTop;
                    this.f135c.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.r;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar13).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zD2) {
                    int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f136d.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f136d.getMeasuredWidth() + iMax2;
                    this.f136d.layout(iMax2, i38, measuredWidth10, this.f136d.getMeasuredHeight() + i38);
                    i9 = measuredWidth10 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        }
        a(this.E, 3);
        size = this.E.size();
        iA2 = iMax;
        while (i18 < size) {
            iA2 = a(this.E.get(i18), iA2, iArr, iMin2);
        }
        i19 = iMin2;
        a(this.E, 5);
        size2 = this.E.size();
        while (i20 < size2) {
            iMin = b(this.E.get(i20), iMin, iArr, i19);
        }
        a(this.E, 1);
        arrayList = this.E;
        int i39 = iArr[0];
        i21 = iArr[1];
        size3 = arrayList.size();
        i22 = i39;
        i23 = 0;
        measuredWidth = 0;
        while (i23 < size3) {
            View view3 = arrayList.get(i23);
            e eVar14 = (e) view3.getLayoutParams();
            int i310 = ((ViewGroup.MarginLayoutParams) eVar14).leftMargin - i22;
            int i311 = ((ViewGroup.MarginLayoutParams) eVar14).rightMargin - i21;
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, i311);
            int iMax10 = Math.max(0, -i310);
            int iMax11 = Math.max(0, -i311);
            measuredWidth += view3.getMeasuredWidth() + iMax8 + iMax9;
            i23++;
            i21 = iMax11;
            i22 = iMax10;
        }
        i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iA2) {
            if (i25 > iMin) {
                iA2 = i24 - (i25 - iMin);
            } else {
                iA2 = i24;
            }
        }
        size4 = this.E.size();
        iA3 = iA2;
        while (i26 < size4) {
            iA3 = a(this.E.get(i26), iA3, iArr, i19);
        }
        this.E.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c2;
        char c3;
        int iA;
        int iMax;
        int iCombineMeasuredStates;
        int iA2;
        int iCombineMeasuredStates2;
        int iMax2;
        int iB;
        int[] iArr = this.G;
        boolean z = true;
        if (d1.a(this)) {
            c2 = 1;
            c3 = 0;
        } else {
            c2 = 0;
            c3 = 1;
        }
        if (d(this.f137e)) {
            a(this.f137e, i, 0, i2, 0, this.p);
            iA = a(this.f137e) + this.f137e.getMeasuredWidth();
            iMax = Math.max(0, b(this.f137e) + this.f137e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f137e.getMeasuredState());
        } else {
            iA = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (d(this.i)) {
            a(this.i, i, 0, i2, 0, this.p);
            iA = a(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(iMax, b(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iA) + 0;
        iArr[c2] = Math.max(0, currentContentInsetStart - iA);
        if (d(this.f134b)) {
            a(this.f134b, i, iMax3, i2, 0, this.p);
            iA2 = a(this.f134b) + this.f134b.getMeasuredWidth();
            iMax = Math.max(iMax, b(this.f134b) + this.f134b.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f134b.getMeasuredState());
        } else {
            iA2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = Math.max(currentContentInsetEnd, iA2) + iMax3;
        iArr[c3] = Math.max(0, currentContentInsetEnd - iA2);
        if (d(this.j)) {
            iMax4 += a(this.j, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, b(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        if (d(this.f)) {
            iMax4 += a(this.f, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, b(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (((e) childAt.getLayoutParams()).f143b == 0 && d(childAt)) {
                iMax4 += a(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, b(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i4 = this.s + this.t;
        int i5 = this.q + this.r;
        if (d(this.f135c)) {
            a(this.f135c, i, iMax4 + i5, i2, i4, iArr);
            int iA3 = a(this.f135c) + this.f135c.getMeasuredWidth();
            iB = b(this.f135c) + this.f135c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f135c.getMeasuredState());
            iMax2 = iA3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iB = 0;
        }
        if (d(this.f136d)) {
            iMax2 = Math.max(iMax2, a(this.f136d, i, iMax4 + i5, i2, iB + i4, iArr));
            iB = b(this.f136d) + this.f136d.getMeasuredHeight() + iB;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f136d.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, iB);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax5;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax4 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.O) {
            z = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            if (d(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z = false;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, z ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f1129b);
        ActionMenuView actionMenuView = this.f134b;
        c.b.p.i.g gVar2 = actionMenuView != null ? actionMenuView.q : null;
        int i = gVar.f144d;
        if (i != 0 && this.L != null && gVar2 != null && (menuItemFindItem = gVar2.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f145e) {
            removeCallbacks(this.P);
            post(this.P);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        b();
        p0 p0Var = this.u;
        boolean z = i == 1;
        if (z == p0Var.g) {
            return;
        }
        p0Var.g = z;
        if (p0Var.h) {
            if (z) {
                int i3 = p0Var.f719d;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = p0Var.f720e;
                }
                p0Var.a = i3;
                i2 = p0Var.f718c;
                if (i2 == Integer.MIN_VALUE) {
                }
            } else {
                int i4 = p0Var.f718c;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = p0Var.f720e;
                }
                p0Var.a = i4;
                i2 = p0Var.f719d;
                if (i2 == Integer.MIN_VALUE) {
                }
            }
            p0Var.f717b = i2;
        }
        p0Var.a = p0Var.f720e;
        i2 = p0Var.f;
        p0Var.f717b = i2;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar;
        g gVar = new g(super.onSaveInstanceState());
        d dVar = this.L;
        if (dVar != null && (iVar = dVar.f141c) != null) {
            gVar.f144d = iVar.a;
        }
        gVar.f145e = f();
        return gVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            a();
        }
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(c.b.l.a.a.c(getContext(), i));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            a();
            this.i.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.i;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.g);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.O = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = RecyclerView.UNDEFINED_DURATION;
        }
        if (i != this.w) {
            this.w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = RecyclerView.UNDEFINED_DURATION;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(c.b.l.a.a.c(getContext(), i));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f == null) {
                this.f = new n(getContext(), null, 0);
            }
            if (!c(this.f)) {
                a((View) this.f, true);
            }
        } else {
            ImageView imageView = this.f;
            if (imageView != null && c(imageView)) {
                removeView(this.f);
                this.F.remove(this.f);
            }
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f == null) {
            this.f = new n(getContext(), null, 0);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            e();
        }
        ImageButton imageButton = this.f137e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(c.b.l.a.a.c(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            e();
            if (!c(this.f137e)) {
                a((View) this.f137e, true);
            }
        } else {
            ImageButton imageButton = this.f137e;
            if (imageButton != null && c(imageButton)) {
                removeView(this.f137e);
                this.F.remove(this.f137e);
            }
        }
        ImageButton imageButton2 = this.f137e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        e();
        this.f137e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.H = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        c();
        this.f134b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.l != i) {
            this.l = i;
            if (i == 0) {
                this.k = getContext();
            } else {
                this.k = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f136d;
            if (textView != null && c(textView)) {
                removeView(this.f136d);
                this.F.remove(this.f136d);
            }
        } else {
            if (this.f136d == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f136d = zVar;
                zVar.setSingleLine();
                this.f136d.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.n;
                if (i != 0) {
                    this.f136d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f136d.setTextColor(colorStateList);
                }
            }
            if (!c(this.f136d)) {
                a((View) this.f136d, true);
            }
        }
        TextView textView2 = this.f136d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        TextView textView = this.f136d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f135c;
            if (textView != null && c(textView)) {
                removeView(this.f135c);
                this.F.remove(this.f135c);
            }
        } else {
            if (this.f135c == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f135c = zVar;
                zVar.setSingleLine();
                this.f135c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.f135c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f135c.setTextColor(colorStateList);
                }
            }
            if (!c(this.f135c)) {
                a((View) this.f135c, true);
            }
        }
        TextView textView2 = this.f135c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.t = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f135c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
