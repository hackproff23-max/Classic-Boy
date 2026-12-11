package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import c.s.d.m;
import c.s.d.o;
import c.s.d.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public int A;
    public int B;
    public d C;
    public final a D;
    public final b E;
    public int F;
    public int[] G;
    public int s;
    public c t;
    public t u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public static class a {
        public t a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f333e;

        public a() {
            b();
        }

        public void a() {
            this.f331c = this.f332d ? this.a.b() : this.a.f();
        }

        public void a(View view, int i) {
            if (this.f332d) {
                this.f331c = this.a.h() + this.a.a(view);
            } else {
                this.f331c = this.a.d(view);
            }
            this.f330b = i;
        }

        public void b() {
            this.f330b = -1;
            this.f331c = RecyclerView.UNDEFINED_DURATION;
            this.f332d = false;
            this.f333e = false;
        }

        public void b(View view, int i) {
            int iMin;
            int iH = this.a.h();
            if (iH >= 0) {
                a(view, i);
                return;
            }
            this.f330b = i;
            if (this.f332d) {
                int iB = (this.a.b() - iH) - this.a.a(view);
                this.f331c = this.a.b() - iB;
                if (iB <= 0) {
                    return;
                }
                int iB2 = this.f331c - this.a.b(view);
                int iF = this.a.f();
                int iMin2 = iB2 - (Math.min(this.a.d(view) - iF, 0) + iF);
                if (iMin2 >= 0) {
                    return;
                }
                iMin = Math.min(iB, -iMin2) + this.f331c;
            } else {
                int iD = this.a.d(view);
                int iF2 = iD - this.a.f();
                this.f331c = iD;
                if (iF2 <= 0) {
                    return;
                }
                int iB3 = (this.a.b() - Math.min(0, (this.a.b() - iH) - this.a.a(view))) - (this.a.b(view) + iD);
                if (iB3 >= 0) {
                    return;
                } else {
                    iMin = this.f331c - Math.min(iF2, -iB3);
                }
            }
            this.f331c = iMin;
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a("AnchorInfo{mPosition=");
            sbA.append(this.f330b);
            sbA.append(", mCoordinate=");
            sbA.append(this.f331c);
            sbA.append(", mLayoutFromEnd=");
            sbA.append(this.f332d);
            sbA.append(", mValid=");
            sbA.append(this.f333e);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f336d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f340e;
        public int f;
        public int g;
        public boolean j;
        public int k;
        public boolean m;
        public boolean a = true;
        public int h = 0;
        public int i = 0;
        public List<RecyclerView.d0> l = null;

        public View a(RecyclerView.v vVar) {
            List<RecyclerView.d0> list = this.l;
            if (list == null) {
                View viewB = vVar.b(this.f339d);
                this.f339d += this.f340e;
                return viewB;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = this.l.get(i).a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.d() && this.f339d == pVar.b()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }

        public void a(View view) {
            int iB;
            int size = this.l.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.l.get(i2).a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.d() && (iB = (pVar.b() - this.f339d) * this.f340e) >= 0 && iB < i) {
                    view2 = view3;
                    if (iB == 0) {
                        break;
                    } else {
                        i = iB;
                    }
                }
            }
            this.f339d = view2 == null ? -1 : ((RecyclerView.p) view2.getLayoutParams()).b();
        }

        public boolean a(RecyclerView.a0 a0Var) {
            int i = this.f339d;
            return i >= 0 && i < a0Var.a();
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f343d;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f341b = parcel.readInt();
            this.f342c = parcel.readInt();
            this.f343d = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f341b = dVar.f341b;
            this.f342c = dVar.f342c;
            this.f343d = dVar.f343d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean e() {
            return this.f341b >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f341b);
            parcel.writeInt(this.f342c);
            parcel.writeInt(this.f343d ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i, boolean z) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.C = null;
        this.D = new a();
        this.E = new b();
        this.F = 2;
        this.G = new int[2];
        j(i);
        a((String) null);
        if (z == this.w) {
            return;
        }
        this.w = z;
        r();
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.C = null;
        this.D = new a();
        this.E = new b();
        this.F = 2;
        this.G = new int[2];
        RecyclerView.o.d dVarA = RecyclerView.o.a(context, attributeSet, i, i2);
        j(dVarA.a);
        boolean z = dVarA.f369c;
        a((String) null);
        if (z != this.w) {
            this.w = z;
            r();
        }
        a(dVarA.f370d);
    }

    public boolean A() {
        return this.u.d() == 0 && this.u.a() == 0;
    }

    public final void B() {
        this.x = (this.s == 1 || !z()) ? this.w : !this.w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return 0;
        }
        return c(i, vVar, a0Var);
    }

    public final int a(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iB;
        int iB2 = this.u.b() - i;
        if (iB2 <= 0) {
            return 0;
        }
        int i2 = -c(-iB2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (iB = this.u.b() - i3) <= 0) {
            return i2;
        }
        this.u.a(iB);
        return iB + i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(RecyclerView.a0 a0Var) {
        return h(a0Var);
    }

    public int a(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z) {
        int i = cVar.f338c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            a(vVar, cVar);
        }
        int i3 = cVar.f338c + cVar.h;
        b bVar = this.E;
        while (true) {
            if ((!cVar.m && i3 <= 0) || !cVar.a(a0Var)) {
                break;
            }
            bVar.a = 0;
            bVar.f334b = false;
            bVar.f335c = false;
            bVar.f336d = false;
            a(vVar, a0Var, cVar, bVar);
            if (!bVar.f334b) {
                cVar.f337b = (bVar.a * cVar.f) + cVar.f337b;
                if (!bVar.f335c || cVar.l != null || !a0Var.g) {
                    int i4 = cVar.f338c;
                    int i5 = bVar.a;
                    cVar.f338c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + bVar.a;
                    cVar.g = i7;
                    int i8 = cVar.f338c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    a(vVar, cVar);
                }
                if (z && bVar.f336d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f338c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        if (d() == 0) {
            return null;
        }
        int i2 = (i < j(c(0))) != this.x ? -1 : 1;
        return this.s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public View a(int i, int i2, boolean z, boolean z2) {
        u();
        return (this.s == 0 ? this.f367e : this.f).a(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View a(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i2;
        View viewC;
        B();
        if (d() == 0 || (i2 = i(i)) == Integer.MIN_VALUE) {
            return null;
        }
        u();
        a(i2, (int) (this.u.g() * 0.33333334f), false, a0Var);
        c cVar = this.t;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
        cVar.a = false;
        a(vVar, cVar, a0Var, true);
        if (i2 == -1) {
            viewC = this.x ? c(d() - 1, -1) : c(0, d());
        } else {
            viewC = this.x ? c(0, d()) : c(d() - 1, -1);
        }
        View viewY = i2 == -1 ? y() : x();
        if (!viewY.hasFocusable()) {
            return viewC;
        }
        if (viewC == null) {
            return null;
        }
        return viewY;
    }

    public View a(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2, int i3) {
        u();
        int iF = this.u.f();
        int iB = this.u.b();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewC = c(i);
            int iJ = j(viewC);
            if (iJ >= 0 && iJ < i3) {
                if (((RecyclerView.p) viewC.getLayoutParams()).d()) {
                    if (view2 == null) {
                        view2 = viewC;
                    }
                } else {
                    if (this.u.d(viewC) < iB && this.u.a(viewC) >= iF) {
                        return viewC;
                    }
                    if (view == null) {
                        view = viewC;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public View a(boolean z, boolean z2) {
        int iD;
        int iD2;
        if (this.x) {
            iD = 0;
            iD2 = d();
        } else {
            iD = d() - 1;
            iD2 = -1;
        }
        return a(iD, iD2, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        if (this.s != 0) {
            i = i2;
        }
        if (d() == 0 || i == 0) {
            return;
        }
        u();
        a(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
        a(a0Var, this.t, cVar);
    }

    public final void a(int i, int i2, boolean z, RecyclerView.a0 a0Var) {
        int iF;
        this.t.m = A();
        this.t.f = i;
        int[] iArr = this.G;
        iArr[0] = 0;
        iArr[1] = 0;
        a(a0Var, iArr);
        int iMax = Math.max(0, this.G[0]);
        int iMax2 = Math.max(0, this.G[1]);
        boolean z2 = i == 1;
        this.t.h = z2 ? iMax2 : iMax;
        c cVar = this.t;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            c cVar2 = this.t;
            cVar2.h = this.u.c() + cVar2.h;
            View viewX = x();
            this.t.f340e = this.x ? -1 : 1;
            c cVar3 = this.t;
            int iJ = j(viewX);
            c cVar4 = this.t;
            cVar3.f339d = iJ + cVar4.f340e;
            cVar4.f337b = this.u.a(viewX);
            iF = this.u.a(viewX) - this.u.b();
        } else {
            View viewY = y();
            c cVar5 = this.t;
            cVar5.h = this.u.f() + cVar5.h;
            this.t.f340e = this.x ? 1 : -1;
            c cVar6 = this.t;
            int iJ2 = j(viewY);
            c cVar7 = this.t;
            cVar6.f339d = iJ2 + cVar7.f340e;
            cVar7.f337b = this.u.d(viewY);
            iF = (-this.u.d(viewY)) + this.u.f();
        }
        c cVar8 = this.t;
        cVar8.f338c = i2;
        if (z) {
            cVar8.f338c = i2 - iF;
        }
        this.t.g = iF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(int i, RecyclerView.o.c cVar) {
        boolean z;
        int i2;
        d dVar = this.C;
        if (dVar == null || !dVar.e()) {
            B();
            z = this.x;
            i2 = this.A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.C;
            z = dVar2.f343d;
            i2 = dVar2.f341b;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.F && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.C = (d) parcelable;
            r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(AccessibilityEvent accessibilityEvent) {
        super.a(accessibilityEvent);
        if (d() > 0) {
            accessibilityEvent.setFromIndex(v());
            accessibilityEvent.setToIndex(w());
        }
    }

    public void a(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i = cVar.f339d;
        if (i < 0 || i >= a0Var.a()) {
            return;
        }
        ((m.b) cVar2).a(i, Math.max(0, cVar.g));
    }

    public void a(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int iG = a0Var.a != -1 ? this.u.g() : 0;
        if (this.t.f == -1) {
            i = 0;
        } else {
            i = iG;
            iG = 0;
        }
        iArr[0] = iG;
        iArr[1] = i;
    }

    public final void a(RecyclerView.v vVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                a(i, vVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                a(i3, vVar);
            }
        }
    }

    public final void a(RecyclerView.v vVar, c cVar) {
        if (!cVar.a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            int iD = d();
            if (i < 0) {
                return;
            }
            int iA = (this.u.a() - i) + i2;
            if (this.x) {
                for (int i3 = 0; i3 < iD; i3++) {
                    View viewC = c(i3);
                    if (this.u.d(viewC) < iA || this.u.f(viewC) < iA) {
                        a(vVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iD - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewC2 = c(i5);
                if (this.u.d(viewC2) < iA || this.u.f(viewC2) < iA) {
                    a(vVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iD2 = d();
        if (!this.x) {
            for (int i7 = 0; i7 < iD2; i7++) {
                View viewC3 = c(i7);
                if (this.u.a(viewC3) > i6 || this.u.e(viewC3) > i6) {
                    a(vVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iD2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewC4 = c(i9);
            if (this.u.a(viewC4) > i6 || this.u.e(viewC4) > i6) {
                a(vVar, i8, i9);
                return;
            }
        }
    }

    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }

    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int iK;
        int iC;
        View viewA = cVar.a(vVar);
        if (viewA == null) {
            bVar.f334b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) viewA.getLayoutParams();
        if (cVar.l == null) {
            if (this.x == (cVar.f == -1)) {
                a(viewA, -1, false);
            } else {
                a(viewA, 0, false);
            }
        } else {
            if (this.x == (cVar.f == -1)) {
                a(viewA, -1, true);
            } else {
                a(viewA, 0, true);
            }
        }
        RecyclerView.p pVar2 = (RecyclerView.p) viewA.getLayoutParams();
        Rect itemDecorInsetsForChild = this.f364b.getItemDecorInsetsForChild(viewA);
        int i4 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + 0;
        int i5 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + 0;
        int iA = RecyclerView.o.a(this.q, this.o, l() + k() + ((ViewGroup.MarginLayoutParams) pVar2).leftMargin + ((ViewGroup.MarginLayoutParams) pVar2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) pVar2).width, a());
        int iA2 = RecyclerView.o.a(this.r, this.p, j() + m() + ((ViewGroup.MarginLayoutParams) pVar2).topMargin + ((ViewGroup.MarginLayoutParams) pVar2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) pVar2).height, b());
        if (a(viewA, iA, iA2, pVar2)) {
            viewA.measure(iA, iA2);
        }
        bVar.a = this.u.b(viewA);
        if (this.s == 1) {
            if (z()) {
                iC = this.q - l();
                iK = iC - this.u.c(viewA);
            } else {
                iK = k();
                iC = this.u.c(viewA) + iK;
            }
            int i6 = cVar.f;
            int i7 = cVar.f337b;
            if (i6 == -1) {
                i3 = i7;
                i2 = iC;
                i = i7 - bVar.a;
            } else {
                i = i7;
                i2 = iC;
                i3 = bVar.a + i7;
            }
        } else {
            int iM = m();
            int iC2 = this.u.c(viewA) + iM;
            int i8 = cVar.f;
            int i9 = cVar.f337b;
            if (i8 == -1) {
                i2 = i9;
                i = iM;
                i3 = iC2;
                iK = i9 - bVar.a;
            } else {
                i = iM;
                i2 = bVar.a + i9;
                i3 = iC2;
                iK = i9;
            }
        }
        a(viewA, iK, i, i2, i3);
        if (pVar.d() || pVar.c()) {
            bVar.f335c = true;
        }
        bVar.f336d = viewA.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.a = i;
        a(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, RecyclerView.v vVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(String str) {
        RecyclerView recyclerView;
        if (this.C != null || (recyclerView = this.f364b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    public void a(boolean z) {
        a((String) null);
        if (this.y == z) {
            return;
        }
        this.y = z;
        r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a() {
        return this.s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return 0;
        }
        return c(i, vVar, a0Var);
    }

    public final int b(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iF;
        int iF2 = i - this.u.f();
        if (iF2 <= 0) {
            return 0;
        }
        int i2 = -c(iF2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (iF = i3 - this.u.f()) <= 0) {
            return i2;
        }
        this.u.a(-iF);
        return i2 - iF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View b(int i) {
        int iD = d();
        if (iD == 0) {
            return null;
        }
        int iJ = i - j(c(0));
        if (iJ >= 0 && iJ < iD) {
            View viewC = c(iJ);
            if (j(viewC) == i) {
                return viewC;
            }
        }
        return super.b(i);
    }

    public View b(boolean z, boolean z2) {
        int iD;
        int iD2;
        if (this.x) {
            iD = d() - 1;
            iD2 = -1;
        } else {
            iD = 0;
            iD2 = d();
        }
        return a(iD, iD2, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean b() {
        return this.s == 1;
    }

    public int c(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (d() == 0 || i == 0) {
            return 0;
        }
        u();
        this.t.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        a(i2, iAbs, true, a0Var);
        c cVar = this.t;
        int iA = a(vVar, cVar, a0Var, false) + cVar.g;
        if (iA < 0) {
            return 0;
        }
        if (iAbs > iA) {
            i = i2 * iA;
        }
        this.u.a(-i);
        this.t.k = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int c(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    public View c(int i, int i2) {
        byte b2;
        int i3;
        int i4;
        u();
        if (i2 > i) {
            b2 = 1;
        } else {
            b2 = i2 < i ? (byte) -1 : (byte) 0;
        }
        if (b2 == 0) {
            return c(i);
        }
        if (this.u.d(c(i)) < this.u.f()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return (this.s == 0 ? this.f367e : this.f).a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p c() {
        return new RecyclerView.p(-2, -2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01af  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0208  */
    /* JADX WARN: Code duplicated, block: B:128:0x020b  */
    /* JADX WARN: Code duplicated, block: B:130:0x020f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0216  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        boolean z;
        boolean z2;
        View viewD;
        boolean z3;
        int iF;
        int i;
        int iF2;
        int i2;
        int iB;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iA;
        int i9;
        View viewB;
        int iD;
        int iB2;
        if (!(this.C == null && this.A == -1) && a0Var.a() == 0) {
            b(vVar);
            return;
        }
        d dVar = this.C;
        if (dVar != null && dVar.e()) {
            this.A = this.C.f341b;
        }
        u();
        this.t.a = false;
        B();
        View viewE = e();
        if (!this.D.f333e || this.A != -1 || this.C != null) {
            this.D.b();
            a aVar = this.D;
            aVar.f332d = this.x ^ this.y;
            if (a0Var.g || (i = this.A) == -1) {
                z = false;
            } else if (i < 0 || i >= a0Var.a()) {
                this.A = -1;
                this.B = RecyclerView.UNDEFINED_DURATION;
                z = false;
            } else {
                aVar.f330b = this.A;
                d dVar2 = this.C;
                if (dVar2 != null && dVar2.e()) {
                    boolean z4 = this.C.f343d;
                    aVar.f332d = z4;
                    if (z4) {
                        iB = this.u.b();
                        i3 = this.C.f342c;
                        i4 = iB - i3;
                        aVar.f331c = i4;
                    } else {
                        iF2 = this.u.f();
                        i2 = this.C.f342c;
                        i4 = iF2 + i2;
                        aVar.f331c = i4;
                    }
                } else if (this.B == Integer.MIN_VALUE) {
                    View viewB2 = b(this.A);
                    if (viewB2 != null) {
                        if (this.u.b(viewB2) <= this.u.g()) {
                            if (this.u.d(viewB2) - this.u.f() < 0) {
                                aVar.f331c = this.u.f();
                                aVar.f332d = false;
                            } else if (this.u.b() - this.u.a(viewB2) < 0) {
                                aVar.f331c = this.u.b();
                                aVar.f332d = true;
                            } else {
                                aVar.f331c = aVar.f332d ? this.u.h() + this.u.a(viewB2) : this.u.d(viewB2);
                            }
                        }
                    } else if (d() > 0) {
                        aVar.f332d = (this.A < j(c(0))) == this.x;
                    }
                    aVar.a();
                } else {
                    boolean z5 = this.x;
                    aVar.f332d = z5;
                    if (z5) {
                        iB = this.u.b();
                        i3 = this.B;
                        i4 = iB - i3;
                        aVar.f331c = i4;
                    } else {
                        iF2 = this.u.f();
                        i2 = this.B;
                        i4 = iF2 + i2;
                        aVar.f331c = i4;
                    }
                }
                z = true;
            }
            if (!z) {
                if (d() != 0) {
                    View viewE2 = e();
                    if (viewE2 != null) {
                        RecyclerView.p pVar = (RecyclerView.p) viewE2.getLayoutParams();
                        if (!pVar.d() && pVar.b() >= 0 && pVar.b() < a0Var.a()) {
                            aVar.b(viewE2, j(viewE2));
                        } else {
                            if (this.v == this.y) {
                                if (aVar.f332d) {
                                    if (this.x) {
                                        viewD = d(vVar, a0Var);
                                    } else {
                                        viewD = e(vVar, a0Var);
                                    }
                                } else if (this.x) {
                                    viewD = e(vVar, a0Var);
                                } else {
                                    viewD = d(vVar, a0Var);
                                }
                                if (viewD != null) {
                                    aVar.a(viewD, j(viewD));
                                    if (!a0Var.g && t()) {
                                        if (this.u.d(viewD) < this.u.b() || this.u.a(viewD) < this.u.f()) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            if (aVar.f332d) {
                                                iF = this.u.b();
                                            } else {
                                                iF = this.u.f();
                                            }
                                            aVar.f331c = iF;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        }
                        z2 = true;
                    } else {
                        if (this.v == this.y) {
                            if (aVar.f332d) {
                                if (this.x) {
                                    viewD = d(vVar, a0Var);
                                } else {
                                    viewD = e(vVar, a0Var);
                                }
                            } else if (this.x) {
                                viewD = e(vVar, a0Var);
                            } else {
                                viewD = d(vVar, a0Var);
                            }
                            if (viewD != null) {
                                aVar.a(viewD, j(viewD));
                                if (!a0Var.g) {
                                    if (this.u.d(viewD) < this.u.b()) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        if (aVar.f332d) {
                                            iF = this.u.b();
                                        } else {
                                            iF = this.u.f();
                                        }
                                        aVar.f331c = iF;
                                    }
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    aVar.a();
                    aVar.f330b = this.y ? a0Var.a() - 1 : 0;
                }
            }
            this.D.f333e = true;
        } else if (viewE != null && (this.u.d(viewE) >= this.u.b() || this.u.a(viewE) <= this.u.f())) {
            this.D.b(viewE, j(viewE));
        }
        c cVar = this.t;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.G;
        iArr[0] = 0;
        iArr[1] = 0;
        a(a0Var, iArr);
        int iF3 = this.u.f() + Math.max(0, this.G[0]);
        int iC = this.u.c() + Math.max(0, this.G[1]);
        if (a0Var.g && (i9 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewB = b(i9)) != null) {
            if (this.x) {
                iB2 = this.u.b() - this.u.a(viewB);
                iD = this.B;
            } else {
                iD = this.u.d(viewB) - this.u.f();
                iB2 = this.B;
            }
            int i10 = iB2 - iD;
            if (i10 > 0) {
                iF3 += i10;
            } else {
                iC -= i10;
            }
        }
        a(vVar, a0Var, this.D, (!this.D.f332d ? this.x : !this.x) ? 1 : -1);
        a(vVar);
        this.t.m = A();
        c cVar2 = this.t;
        cVar2.j = a0Var.g;
        cVar2.i = 0;
        a aVar2 = this.D;
        if (aVar2.f332d) {
            e(aVar2.f330b, aVar2.f331c);
            c cVar3 = this.t;
            cVar3.h = iF3;
            a(vVar, cVar3, a0Var, false);
            c cVar4 = this.t;
            i6 = cVar4.f337b;
            int i11 = cVar4.f339d;
            int i12 = cVar4.f338c;
            if (i12 > 0) {
                iC += i12;
            }
            a aVar3 = this.D;
            d(aVar3.f330b, aVar3.f331c);
            c cVar5 = this.t;
            cVar5.h = iC;
            cVar5.f339d += cVar5.f340e;
            a(vVar, cVar5, a0Var, false);
            c cVar6 = this.t;
            i5 = cVar6.f337b;
            int i13 = cVar6.f338c;
            if (i13 > 0) {
                e(i11, i6);
                c cVar7 = this.t;
                cVar7.h = i13;
                a(vVar, cVar7, a0Var, false);
                i6 = this.t.f337b;
            }
        } else {
            d(aVar2.f330b, aVar2.f331c);
            c cVar8 = this.t;
            cVar8.h = iC;
            a(vVar, cVar8, a0Var, false);
            c cVar9 = this.t;
            i5 = cVar9.f337b;
            int i14 = cVar9.f339d;
            int i15 = cVar9.f338c;
            if (i15 > 0) {
                iF3 += i15;
            }
            a aVar4 = this.D;
            e(aVar4.f330b, aVar4.f331c);
            c cVar10 = this.t;
            cVar10.h = iF3;
            cVar10.f339d += cVar10.f340e;
            a(vVar, cVar10, a0Var, false);
            c cVar11 = this.t;
            i6 = cVar11.f337b;
            int i16 = cVar11.f338c;
            if (i16 > 0) {
                d(i14, i5);
                c cVar12 = this.t;
                cVar12.h = i16;
                a(vVar, cVar12, a0Var, false);
                i5 = this.t.f337b;
            }
        }
        if (d() > 0) {
            if (this.x ^ this.y) {
                int iA2 = a(i5, vVar, a0Var, true);
                i7 = i6 + iA2;
                i8 = i5 + iA2;
                iA = b(i7, vVar, a0Var, false);
            } else {
                int iB3 = b(i6, vVar, a0Var, true);
                i7 = i6 + iB3;
                i8 = i5 + iB3;
                iA = a(i8, vVar, a0Var, false);
            }
            i6 = i7 + iA;
            i5 = i8 + iA;
        }
        if (a0Var.k && d() != 0 && !a0Var.g && t()) {
            List<RecyclerView.d0> list = vVar.f380d;
            int size = list.size();
            int iJ = j(c(0));
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 0; i19 < size; i19++) {
                RecyclerView.d0 d0Var = list.get(i19);
                if (!d0Var.j()) {
                    byte b2 = (d0Var.d() < iJ) != this.x ? (byte) -1 : (byte) 1;
                    int iB4 = this.u.b(d0Var.a);
                    if (b2 == -1) {
                        i17 += iB4;
                    } else {
                        i18 += iB4;
                    }
                }
            }
            this.t.l = list;
            if (i17 > 0) {
                e(j(y()), i6);
                c cVar13 = this.t;
                cVar13.h = i17;
                cVar13.f338c = 0;
                cVar13.a((View) null);
                a(vVar, this.t, a0Var, false);
            }
            if (i18 > 0) {
                d(j(x()), i5);
                c cVar14 = this.t;
                cVar14.h = i18;
                cVar14.f338c = 0;
                cVar14.a((View) null);
                a(vVar, this.t, a0Var, false);
            }
            this.t.l = null;
        }
        if (a0Var.g) {
            this.D.b();
        } else {
            t tVar = this.u;
            tVar.f1437b = tVar.g();
        }
        this.v = this.y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int d(RecyclerView.a0 a0Var) {
        return h(a0Var);
    }

    public final View d(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return a(vVar, a0Var, 0, d(), a0Var.a());
    }

    public final void d(int i, int i2) {
        this.t.f338c = this.u.b() - i2;
        this.t.f340e = this.x ? -1 : 1;
        c cVar = this.t;
        cVar.f339d = i;
        cVar.f = 1;
        cVar.f337b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int e(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    public final View e(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return a(vVar, a0Var, d() - 1, -1, a0Var.a());
    }

    public final void e(int i, int i2) {
        this.t.f338c = i2 - this.u.f();
        c cVar = this.t;
        cVar.f339d = i;
        cVar.f340e = this.x ? 1 : -1;
        c cVar2 = this.t;
        cVar2.f = -1;
        cVar2.f337b = i2;
        cVar2.g = RecyclerView.UNDEFINED_DURATION;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int f(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(RecyclerView.a0 a0Var) {
        this.C = null;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D.b();
    }

    public final int h(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        u();
        return b.a.a.a.a.a(a0Var, this.u, b(!this.z, true), a(!this.z, true), this, this.z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(int i) {
        this.A = i;
        this.B = RecyclerView.UNDEFINED_DURATION;
        d dVar = this.C;
        if (dVar != null) {
            dVar.f341b = -1;
        }
        r();
    }

    public int i(int i) {
        if (i == 1) {
            return (this.s != 1 && z()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.s != 1 && z()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.s == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 33) {
            if (this.s == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 66) {
            if (this.s == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 130 && this.s == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    public final int i(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        u();
        return b.a.a.a.a.a(a0Var, this.u, b(!this.z, true), a(!this.z, true), this, this.z, this.x);
    }

    public final int j(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        u();
        return b.a.a.a.a.b(a0Var, this.u, b(!this.z, true), a(!this.z, true), this, this.z);
    }

    public void j(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(d.a.a.a.a.a("invalid orientation:", i));
        }
        a((String) null);
        if (i != this.s || this.u == null) {
            t tVarA = t.a(this, i);
            this.u = tVarA;
            this.D.a = tVarA;
            this.s = i;
            r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean o() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable q() {
        if (this.C != null) {
            return new d(this.C);
        }
        d dVar = new d();
        if (d() > 0) {
            u();
            boolean z = this.v ^ this.x;
            dVar.f343d = z;
            if (z) {
                View viewX = x();
                dVar.f342c = this.u.b() - this.u.a(viewX);
                dVar.f341b = j(viewX);
            } else {
                View viewY = y();
                dVar.f341b = j(viewY);
                dVar.f342c = this.u.d(viewY) - this.u.f();
            }
        } else {
            dVar.f341b = -1;
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean s() {
        boolean z;
        if (this.p != 1073741824 && this.o != 1073741824) {
            int iD = d();
            for (int i = 0; i < iD; i++) {
                ViewGroup.LayoutParams layoutParams = c(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z = true;
                    if (z) {
                        return true;
                    }
                }
            }
            z = false;
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean t() {
        return this.C == null && this.v == this.y;
    }

    public void u() {
        if (this.t == null) {
            this.t = new c();
        }
    }

    public int v() {
        View viewA = a(0, d(), false, true);
        if (viewA == null) {
            return -1;
        }
        return j(viewA);
    }

    public int w() {
        View viewA = a(d() - 1, -1, false, true);
        if (viewA == null) {
            return -1;
        }
        return j(viewA);
    }

    public final View x() {
        return c(this.x ? 0 : d() - 1);
    }

    public final View y() {
        return c(this.x ? d() - 1 : 0);
    }

    public boolean z() {
        return g() == 1;
    }
}
