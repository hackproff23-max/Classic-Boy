package c.b.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends c.b.p.i.b {
    public int A;
    public d k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public int t;
    public final SparseBooleanArray u;
    public e v;
    public a w;
    public RunnableC0016c x;
    public b y;
    public final f z;

    public class a extends c.b.p.i.l {
        public a(Context context, c.b.p.i.r rVar, View view) {
            super(context, rVar, view, false, c.b.a.actionOverflowMenuStyle, 0);
            if (!rVar.B.d()) {
                View view2 = c.this.k;
                this.f = view2 == null ? (View) c.this.i : view2;
            }
            a(c.this.z);
        }

        @Override // c.b.p.i.l
        public void c() {
            c cVar = c.this;
            cVar.w = null;
            cVar.A = 0;
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: c.b.q.c$c, reason: collision with other inner class name */
    public class RunnableC0016c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f643b;

        public RunnableC0016c(e eVar) {
            this.f643b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b.p.i.g.a aVar;
            c.b.p.i.g gVar = c.this.f563d;
            if (gVar != null && (aVar = gVar.f592e) != null) {
                aVar.a(gVar);
            }
            View view = (View) c.this.i;
            if (view != null && view.getWindowToken() != null && this.f643b.d()) {
                c.this.v = this.f643b;
            }
            c.this.x = null;
        }
    }

    public class d extends n implements ActionMenuView.a {

        public class a extends h0 {
            public a(View view, c cVar) {
                super(view);
            }

            @Override // c.b.q.h0
            public c.b.p.i.p b() {
                e eVar = c.this.v;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // c.b.q.h0
            public boolean c() {
                c.this.h();
                return true;
            }

            @Override // c.b.q.h0
            public boolean d() {
                c cVar = c.this;
                if (cVar.x != null) {
                    return false;
                }
                cVar.c();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, c.b.a.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            b.a.a.a.a.a((View) this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.h();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                b.a.a.a.a.a(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class e extends c.b.p.i.l {
        public e(Context context, c.b.p.i.g gVar, View view, boolean z) {
            super(context, gVar, view, z, c.b.a.actionOverflowMenuStyle, 0);
            this.g = 8388613;
            a(c.this.z);
        }

        @Override // c.b.p.i.l
        public void c() {
            c.b.p.i.g gVar = c.this.f563d;
            if (gVar != null) {
                gVar.a(true);
            }
            c.this.v = null;
            super.c();
        }
    }

    public class f implements c.b.p.i.m.a {
        public f() {
        }

        @Override // c.b.p.i.m.a
        public void a(c.b.p.i.g gVar, boolean z) {
            if (gVar instanceof c.b.p.i.r) {
                gVar.c().a(false);
            }
            c.b.p.i.m.a aVar = c.this.f;
            if (aVar != null) {
                aVar.a(gVar, z);
            }
        }

        @Override // c.b.p.i.m.a
        public boolean a(c.b.p.i.g gVar) {
            if (gVar == null) {
                return false;
            }
            c.this.A = ((c.b.p.i.r) gVar).B.getItemId();
            c.b.p.i.m.a aVar = c.this.f;
            if (aVar != null) {
                return aVar.a(gVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f647b;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public g[] newArray(int i) {
                return new g[i];
            }
        }

        public g() {
        }

        public g(Parcel parcel) {
            this.f647b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f647b);
        }
    }

    public c(Context context) {
        super(context, c.b.g.abc_action_menu_layout, c.b.g.abc_action_menu_item_layout);
        this.u = new SparseBooleanArray();
        this.z = new f();
    }

    @Override // c.b.p.i.b
    public View a(c.b.p.i.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.c()) {
            actionView = super.a(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.C ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (actionMenuView == null) {
            throw null;
        }
        if (!(layoutParams instanceof ActionMenuView.c)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // c.b.p.i.m
    public void a(Context context, c.b.p.i.g gVar) {
        this.f562c = context;
        LayoutInflater.from(context);
        this.f563d = gVar;
        Resources resources = context.getResources();
        if (!this.o) {
            this.n = Build.VERSION.SDK_INT < 19 ? true ^ ViewConfiguration.get(context).hasPermanentMenuKey() : true;
        }
        int i = 2;
        this.p = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.r = i;
        int measuredWidth = this.p;
        if (this.n) {
            if (this.k == null) {
                d dVar = new d(this.f561b);
                this.k = dVar;
                if (this.m) {
                    dVar.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = measuredWidth;
        this.t = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // c.b.p.i.m
    public void a(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i = ((g) parcelable).f647b) > 0 && (menuItemFindItem = this.f563d.findItem(i)) != null) {
            a((c.b.p.i.r) menuItemFindItem.getSubMenu());
        }
    }

    @Override // c.b.p.i.m
    public void a(c.b.p.i.g gVar, boolean z) {
        a();
        c.b.p.i.m.a aVar = this.f;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    @Override // c.b.p.i.b, c.b.p.i.m
    public void a(boolean z) {
        ArrayList<c.b.p.i.i> arrayList;
        super.a(z);
        ((View) this.i).requestLayout();
        c.b.p.i.g gVar = this.f563d;
        boolean z2 = false;
        if (gVar != null) {
            gVar.a();
            ArrayList<c.b.p.i.i> arrayList2 = gVar.i;
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                c.h.l.b bVar = arrayList2.get(i).A;
            }
        }
        c.b.p.i.g gVar2 = this.f563d;
        if (gVar2 != null) {
            gVar2.a();
            arrayList = gVar2.j;
        } else {
            arrayList = null;
        }
        if (this.n && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z2 = !arrayList.get(0).C;
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        d dVar = this.k;
        if (z2) {
            if (dVar == null) {
                this.k = new d(this.f561b);
            }
            ViewGroup viewGroup = (ViewGroup) this.k.getParent();
            if (viewGroup != this.i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                d dVar2 = this.k;
                ActionMenuView.c cVarGenerateDefaultLayoutParams = actionMenuView.generateDefaultLayoutParams();
                cVarGenerateDefaultLayoutParams.f99c = true;
                actionMenuView.addView(dVar2, cVarGenerateDefaultLayoutParams);
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.k);
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.n);
    }

    public boolean a() {
        return c() | f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.p.i.b, c.b.p.i.m
    public boolean a(c.b.p.i.r rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        c.b.p.i.r rVar2 = rVar;
        while (true) {
            c.b.p.i.g gVar = rVar2.A;
            if (gVar == this.f563d) {
                break;
            }
            rVar2 = (c.b.p.i.r) gVar;
        }
        c.b.p.i.i iVar = rVar2.B;
        ViewGroup viewGroup = (ViewGroup) this.i;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof c.b.p.i.n.a) && ((c.b.p.i.n.a) childAt).getItemData() == iVar) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        this.A = rVar.B.getItemId();
        int size = rVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = rVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        a aVar = new a(this.f562c, rVar, view);
        this.w = aVar;
        aVar.h = z;
        c.b.p.i.k kVar = aVar.j;
        if (kVar != null) {
            kVar.b(z);
        }
        if (!this.w.d()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        c.b.p.i.m.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a(rVar);
        }
        return true;
    }

    public boolean c() {
        Object obj;
        RunnableC0016c runnableC0016c = this.x;
        if (runnableC0016c != null && (obj = this.i) != null) {
            ((View) obj).removeCallbacks(runnableC0016c);
            this.x = null;
            return true;
        }
        e eVar = this.v;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.p.i.m
    public boolean d() {
        ArrayList<c.b.p.i.i> arrayListD;
        int size;
        int i;
        boolean z;
        c.b.p.i.g gVar = this.f563d;
        View view = null;
        if (gVar != null) {
            arrayListD = gVar.d();
            size = arrayListD.size();
        } else {
            arrayListD = null;
            size = 0;
        }
        int i2 = this.r;
        int i3 = this.q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.i;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = 1;
            if (i4 >= size) {
                break;
            }
            c.b.p.i.i iVar = arrayListD.get(i4);
            if ((iVar.y & 2) == 2) {
                i6++;
            } else if ((iVar.y & 1) == 1) {
                i5++;
            } else {
                z2 = true;
            }
            if (this.s && iVar.C) {
                i2 = 0;
            }
            i4++;
        }
        if (this.n && (z2 || i5 + i6 > i2)) {
            i2--;
        }
        int i7 = i2 - i6;
        SparseBooleanArray sparseBooleanArray = this.u;
        sparseBooleanArray.clear();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            c.b.p.i.i iVar2 = arrayListD.get(i8);
            if ((iVar2.y & i) == i) {
                View viewA = a(iVar2, view, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i9 == 0) {
                    i9 = measuredWidth;
                }
                int i10 = iVar2.f596b;
                if (i10 != 0) {
                    sparseBooleanArray.put(i10, z);
                }
                iVar2.c(z);
            } else {
                if ((iVar2.y & z) == z) {
                    int i11 = iVar2.f596b;
                    boolean z3 = sparseBooleanArray.get(i11);
                    boolean z4 = (i7 > 0 || z3) && i3 > 0;
                    if (z4) {
                        View viewA2 = a(iVar2, view, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i9 == 0) {
                            i9 = measuredWidth2;
                        }
                        z4 &= i3 + i9 > 0;
                    }
                    boolean z5 = z4;
                    if (z5 && i11 != 0) {
                        sparseBooleanArray.put(i11, z);
                    } else if (z3) {
                        sparseBooleanArray.put(i11, false);
                        for (int i12 = 0; i12 < i8; i12++) {
                            c.b.p.i.i iVar3 = arrayListD.get(i12);
                            if (iVar3.f596b == i11) {
                                if (iVar3.d()) {
                                    i7++;
                                }
                                iVar3.c(false);
                            }
                        }
                    }
                    if (z5) {
                        i7--;
                    }
                    iVar2.c(z5);
                } else {
                    iVar2.c(false);
                }
                i8++;
                view = null;
                i = 2;
                z = 1;
            }
            i8++;
            view = null;
            i = 2;
            z = 1;
        }
        return true;
    }

    @Override // c.b.p.i.m
    public Parcelable e() {
        g gVar = new g();
        gVar.f647b = this.A;
        return gVar;
    }

    public boolean f() {
        a aVar = this.w;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b()) {
            return true;
        }
        aVar.j.dismiss();
        return true;
    }

    public boolean g() {
        e eVar = this.v;
        return eVar != null && eVar.b();
    }

    public boolean h() {
        c.b.p.i.g gVar;
        if (!this.n || g() || (gVar = this.f563d) == null || this.i == null || this.x != null) {
            return false;
        }
        gVar.a();
        if (gVar.j.isEmpty()) {
            return false;
        }
        RunnableC0016c runnableC0016c = new RunnableC0016c(new e(this.f562c, this.f563d, this.k, true));
        this.x = runnableC0016c;
        ((View) this.i).post(runnableC0016c);
        super.a((c.b.p.i.r) null);
        return true;
    }
}
