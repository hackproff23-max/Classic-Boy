package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import c.s.d.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean H;
    public int I;
    public int[] J;
    public View[] K;
    public final SparseIntArray L;
    public final SparseIntArray M;
    public c N;
    public final Rect O;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f326e;
        public int f;

        public b(int i, int i2) {
            super(i, i2);
            this.f326e = -1;
            this.f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f326e = -1;
            this.f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f326e = -1;
            this.f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f326e = -1;
            this.f = 0;
        }
    }

    public static abstract class c {
        public final SparseIntArray a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f327b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f328c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f329d = false;

        public int a(int i, int i2) {
            if (!this.f329d) {
                return c(i, i2);
            }
            int i3 = this.f327b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iC = c(i, i2);
            this.f327b.put(i, iC);
            return iC;
        }

        public int b(int i, int i2) {
            if (!this.f328c) {
                return i % i2;
            }
            int i3 = this.a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int i4 = i % i2;
            this.a.put(i, i4);
            return i4;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0044  */
        public int c(int i, int i2) {
            int iB;
            int i3;
            int i4;
            if (this.f329d) {
                SparseIntArray sparseIntArray = this.f327b;
                int size = sparseIntArray.size() - 1;
                int i5 = 0;
                while (i5 <= size) {
                    int i6 = (i5 + size) >>> 1;
                    if (sparseIntArray.keyAt(i6) < i) {
                        i5 = i6 + 1;
                    } else {
                        size = i6 - 1;
                    }
                }
                int i7 = i5 - 1;
                int iKeyAt = (i7 < 0 || i7 >= sparseIntArray.size()) ? -1 : sparseIntArray.keyAt(i7);
                if (iKeyAt != -1) {
                    i3 = this.f327b.get(iKeyAt);
                    i4 = iKeyAt + 1;
                    iB = b(iKeyAt, i2) + 1;
                    if (iB == i2) {
                        i3++;
                        iB = 0;
                    }
                } else {
                    iB = 0;
                    i3 = 0;
                    i4 = 0;
                }
            } else {
                iB = 0;
                i3 = 0;
                i4 = 0;
            }
            while (i4 < i) {
                iB++;
                if (iB == i2) {
                    i3++;
                    iB = 0;
                } else if (iB > i2) {
                    i3++;
                    iB = 1;
                }
                i4++;
            }
            return iB + 1 > i2 ? i3 + 1 : i3;
        }
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(i2, z);
        this.H = false;
        this.I = -1;
        this.L = new SparseIntArray();
        this.M = new SparseIntArray();
        this.N = new a();
        this.O = new Rect();
        l(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.H = false;
        this.I = -1;
        this.L = new SparseIntArray();
        this.M = new SparseIntArray();
        this.N = new a();
        this.O = new Rect();
        l(RecyclerView.o.a(context, attributeSet, i, i2).f368b);
    }

    public final void C() {
        View[] viewArr = this.K;
        if (viewArr == null || viewArr.length != this.I) {
            this.K = new View[this.I];
        }
    }

    public final void D() {
        int iJ;
        int iM;
        if (this.s == 1) {
            iJ = this.q - l();
            iM = k();
        } else {
            iJ = this.r - j();
            iM = m();
        }
        k(iJ - iM);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int a(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        D();
        C();
        if (this.s == 1) {
            return 0;
        }
        return c(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return this.I;
        }
        if (a0Var.a() < 1) {
            return 0;
        }
        return a(vVar, a0Var, a0Var.a() - 1) + 1;
    }

    public final int a(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.g) {
            return this.N.a(i, this.I);
        }
        int iA = vVar.a(i);
        if (iA != -1) {
            return this.N.a(iA, this.I);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0121  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public View a(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iD;
        int iD2;
        int i2;
        View view2;
        View view3;
        int i3;
        int i4;
        boolean z;
        RecyclerView.v vVar2 = vVar;
        RecyclerView.a0 a0Var2 = a0Var;
        View viewC = c(view);
        View view4 = null;
        if (viewC == null) {
            return null;
        }
        b bVar = (b) viewC.getLayoutParams();
        int i5 = bVar.f326e;
        int i6 = bVar.f + i5;
        if (super.a(view, i, vVar, a0Var) == null) {
            return null;
        }
        if ((i(i) == 1) != this.x) {
            iD2 = d() - 1;
            iD = -1;
            i2 = -1;
        } else {
            iD = d();
            iD2 = 0;
            i2 = 1;
        }
        boolean z2 = this.s == 1 && z();
        int iA = a(vVar2, a0Var2, iD2);
        int i7 = iD2;
        int i8 = i2;
        int i9 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i10 = -1;
        View view5 = null;
        while (i7 != iD) {
            int i11 = iD;
            int iA2 = a(vVar2, a0Var2, i7);
            View viewC2 = c(i7);
            if (viewC2 == viewC) {
                break;
            }
            if (!viewC2.hasFocusable() || iA2 == iA) {
                b bVar2 = (b) viewC2.getLayoutParams();
                int i12 = bVar2.f326e;
                view2 = viewC;
                int i13 = bVar2.f + i12;
                if (viewC2.hasFocusable() && i12 == i5 && i13 == i6) {
                    return viewC2;
                }
                if (!(viewC2.hasFocusable() && view4 == null) && (viewC2.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i13, i6) - Math.max(i12, i5);
                    if (!viewC2.hasFocusable()) {
                        if (view4 == null) {
                            i3 = iMin;
                            i4 = iA;
                            if (!(this.f367e.a(viewC2, 24579) && this.f.a(viewC2, 24579))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z2 == (i12 > i9)) {
                                        }
                                    }
                                }
                                z = true;
                            }
                            if (z) {
                                if (viewC2.hasFocusable()) {
                                    int i14 = bVar2.f326e;
                                    iMin = Math.min(i13, i6) - Math.max(i12, i5);
                                    i10 = i14;
                                    view5 = view3;
                                    view4 = viewC2;
                                } else {
                                    int i15 = bVar2.f326e;
                                    iMin2 = Math.min(i13, i6) - Math.max(i12, i5);
                                    i9 = i15;
                                    iMin = i3;
                                    view5 = viewC2;
                                }
                            }
                            i7 += i8;
                            vVar2 = vVar;
                            a0Var2 = a0Var;
                            iD = i11;
                            viewC = view2;
                            iA = i4;
                        }
                        z = false;
                        if (z) {
                            if (viewC2.hasFocusable()) {
                                int i16 = bVar2.f326e;
                                iMin = Math.min(i13, i6) - Math.max(i12, i5);
                                i10 = i16;
                                view5 = view3;
                                view4 = viewC2;
                            } else {
                                int i17 = bVar2.f326e;
                                iMin2 = Math.min(i13, i6) - Math.max(i12, i5);
                                i9 = i17;
                                iMin = i3;
                                view5 = viewC2;
                            }
                        }
                        i7 += i8;
                        vVar2 = vVar;
                        a0Var2 = a0Var;
                        iD = i11;
                        viewC = view2;
                        iA = i4;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                            if (z2 == (i12 > i10)) {
                            }
                            if (z) {
                                if (viewC2.hasFocusable()) {
                                    int i18 = bVar2.f326e;
                                    iMin = Math.min(i13, i6) - Math.max(i12, i5);
                                    i10 = i18;
                                    view5 = view3;
                                    view4 = viewC2;
                                } else {
                                    int i19 = bVar2.f326e;
                                    iMin2 = Math.min(i13, i6) - Math.max(i12, i5);
                                    i9 = i19;
                                    iMin = i3;
                                    view5 = viewC2;
                                }
                            }
                            i7 += i8;
                            vVar2 = vVar;
                            a0Var2 = a0Var;
                            iD = i11;
                            viewC = view2;
                            iA = i4;
                        }
                    }
                    i3 = iMin;
                    i4 = iA;
                    z = false;
                    if (z) {
                        if (viewC2.hasFocusable()) {
                            int i110 = bVar2.f326e;
                            iMin = Math.min(i13, i6) - Math.max(i12, i5);
                            i10 = i110;
                            view5 = view3;
                            view4 = viewC2;
                        } else {
                            int i111 = bVar2.f326e;
                            iMin2 = Math.min(i13, i6) - Math.max(i12, i5);
                            i9 = i111;
                            iMin = i3;
                            view5 = viewC2;
                        }
                    }
                    i7 += i8;
                    vVar2 = vVar;
                    a0Var2 = a0Var;
                    iD = i11;
                    viewC = view2;
                    iA = i4;
                } else {
                    view3 = view5;
                }
                i3 = iMin;
                i4 = iA;
                z = true;
                if (z) {
                    if (viewC2.hasFocusable()) {
                        int i112 = bVar2.f326e;
                        iMin = Math.min(i13, i6) - Math.max(i12, i5);
                        i10 = i112;
                        view5 = view3;
                        view4 = viewC2;
                    } else {
                        int i113 = bVar2.f326e;
                        iMin2 = Math.min(i13, i6) - Math.max(i12, i5);
                        i9 = i113;
                        iMin = i3;
                        view5 = viewC2;
                    }
                }
                i7 += i8;
                vVar2 = vVar;
                a0Var2 = a0Var;
                iD = i11;
                viewC = view2;
                iA = i4;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewC;
                view3 = view5;
                i3 = iMin;
                i4 = iA;
            }
            iMin = i3;
            view5 = view3;
            i7 += i8;
            vVar2 = vVar;
            a0Var2 = a0Var;
            iD = i11;
            viewC = view2;
            iA = i4;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (iJ >= 0 && iJ < i3 && b(vVar, a0Var, iJ) == 0) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(Rect rect, int i, int i2) {
        int iA;
        int iA2;
        if (this.J == null) {
            super.a(rect, i, i2);
        }
        int iL = l() + k();
        int iJ = j() + m();
        if (this.s == 1) {
            iA2 = RecyclerView.o.a(i2, rect.height() + iJ, h());
            int[] iArr = this.J;
            iA = RecyclerView.o.a(i, iArr[iArr.length - 1] + iL, i());
        } else {
            iA = RecyclerView.o.a(i, rect.width() + iL, i());
            int[] iArr2 = this.J;
            iA2 = RecyclerView.o.a(i2, iArr2[iArr2.length - 1] + iJ, h());
        }
        this.f364b.setMeasuredDimension(iA, iA2);
    }

    public final void a(View view, int i, int i2, boolean z) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z ? b(view, i, i2, pVar) : a(view, i, i2, pVar)) {
            view.measure(i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i = this.I;
        for (int i2 = 0; i2 < this.I && cVar.a(a0Var) && i > 0; i2++) {
            ((m.b) cVar2).a(cVar.f339d, Math.max(0, cVar.g));
            if (((a) this.N) == null) {
                throw null;
            }
            i--;
            cVar.f339d += cVar.f340e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, c.h.l.z.b bVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.a(view, bVar);
            return;
        }
        b bVar2 = (b) layoutParams;
        int iA = a(vVar, a0Var, bVar2.b());
        if (this.s == 0) {
            i4 = bVar2.f326e;
            i = bVar2.f;
            i3 = 1;
            z = false;
            z2 = false;
            i2 = iA;
        } else {
            i = 1;
            i2 = bVar2.f326e;
            i3 = bVar2.f;
            z = false;
            z2 = false;
            i4 = iA;
        }
        bVar.b(c.h.l.z.b.c.a(i4, i, i2, i3, z, z2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i) {
        D();
        if (a0Var.a() > 0 && !a0Var.g) {
            boolean z = i == 1;
            int iB = b(vVar, a0Var, aVar.f330b);
            if (z) {
                while (iB > 0) {
                    int i2 = aVar.f330b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    aVar.f330b = i3;
                    iB = b(vVar, a0Var, i3);
                }
            } else {
                int iA = a0Var.a() - 1;
                int i4 = aVar.f330b;
                while (i4 < iA) {
                    int i5 = i4 + 1;
                    int iB2 = b(vVar, a0Var, i5);
                    if (iB2 <= iB) {
                        break;
                    }
                    i4 = i5;
                    iB = iB2;
                }
                aVar.f330b = i4;
            }
        }
        C();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0253  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iC;
        int i6;
        int i7;
        int i8;
        int iC2;
        int iC3;
        int i9;
        int iA;
        int iA2;
        View viewA;
        int iE = this.u.e();
        boolean z = iE != 1073741824;
        int i10 = d() > 0 ? this.J[this.I] : 0;
        if (z) {
            D();
        }
        boolean z2 = cVar.f340e == 1;
        int iB = this.I;
        if (!z2) {
            iB = b(vVar, a0Var, cVar.f339d) + c(vVar, a0Var, cVar.f339d);
        }
        int i11 = 0;
        while (i11 < this.I && cVar.a(a0Var) && iB > 0) {
            int i12 = cVar.f339d;
            int iC4 = c(vVar, a0Var, i12);
            if (iC4 > this.I) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + iC4 + " spans but GridLayoutManager has only " + this.I + " spans.");
            }
            iB -= iC4;
            if (iB < 0 || (viewA = cVar.a(vVar)) == null) {
                break;
            }
            this.K[i11] = viewA;
            i11++;
        }
        if (i11 == 0) {
            bVar.f334b = true;
            return;
        }
        if (z2) {
            i3 = i11;
            i2 = 0;
            i = 0;
            i4 = 1;
        } else {
            i = i11 - 1;
            i2 = 0;
            i3 = -1;
            i4 = -1;
        }
        while (i != i3) {
            View view = this.K[i];
            b bVar2 = (b) view.getLayoutParams();
            int iC5 = c(vVar, a0Var, j(view));
            bVar2.f = iC5;
            bVar2.f326e = i2;
            i2 += iC5;
            i += i4;
        }
        int i13 = 0;
        float f = 0.0f;
        for (int i14 = 0; i14 < i11; i14++) {
            View view2 = this.K[i14];
            if (cVar.l == null) {
                if (z2) {
                    b(view2);
                } else {
                    a(view2, 0, false);
                }
            } else if (z2) {
                a(view2);
            } else {
                a(view2, 0, true);
            }
            a(view2, this.O);
            b(view2, iE, false);
            int iB2 = this.u.b(view2);
            if (iB2 > i13) {
                i13 = iB2;
            }
            float fC = (this.u.c(view2) * 1.0f) / ((b) view2.getLayoutParams()).f;
            if (fC > f) {
                f = fC;
            }
        }
        if (z) {
            k(Math.max(Math.round(f * this.I), i10));
            i13 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                View view3 = this.K[i15];
                b(view3, 1073741824, true);
                int iB3 = this.u.b(view3);
                if (iB3 > i13) {
                    i13 = iB3;
                }
            }
        }
        for (int i16 = 0; i16 < i11; i16++) {
            View view4 = this.K[i16];
            if (this.u.b(view4) != i13) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect = bVar3.f371b;
                int i17 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i18 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iF = f(bVar3.f326e, bVar3.f);
                if (this.s == 1) {
                    iA2 = RecyclerView.o.a(iF, 1073741824, i18, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    iA = View.MeasureSpec.makeMeasureSpec(i13 - i17, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i18, 1073741824);
                    iA = RecyclerView.o.a(iF, 1073741824, i17, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    iA2 = iMakeMeasureSpec;
                }
                a(view4, iA2, iA, true);
            }
        }
        bVar.a = i13;
        if (this.s == 1) {
            if (cVar.f == -1) {
                i6 = cVar.f337b;
                i7 = i6 - i13;
            } else {
                int i19 = cVar.f337b;
                i7 = i19;
                i6 = i13 + i19;
            }
            i5 = 0;
            iC = 0;
        } else if (cVar.f == -1) {
            int i20 = cVar.f337b;
            iC = i20 - i13;
            i7 = 0;
            i5 = i20;
            i6 = 0;
        } else {
            int i21 = cVar.f337b;
            i5 = i13 + i21;
            iC = i21;
            i6 = 0;
            i7 = 0;
        }
        int i22 = 0;
        while (i22 < i11) {
            View view5 = this.K[i22];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.s == 1) {
                if (z()) {
                    int iK = k() + this.J[this.I - bVar4.f326e];
                    iC = iK - this.u.c(view5);
                    iC3 = i6;
                    iC2 = iK;
                    i8 = i7;
                } else {
                    int iK2 = k() + this.J[bVar4.f326e];
                    iC3 = i6;
                    i9 = iK2;
                    i8 = i7;
                    iC2 = this.u.c(view5) + iK2;
                }
                a(view5, i9, i8, iC2, iC3);
                if (bVar4.d() || bVar4.c()) {
                    bVar.f335c = true;
                }
                bVar.f336d |= view5.hasFocusable();
                i22++;
                i6 = iC3;
                i5 = iC2;
                i7 = i8;
                iC = i9;
            } else {
                int iM = m() + this.J[bVar4.f326e];
                i8 = iM;
                iC2 = i5;
                iC3 = this.u.c(view5) + iM;
            }
            i9 = iC;
            a(view5, i9, i8, iC2, iC3);
            if (bVar4.d()) {
                bVar.f335c = true;
            } else {
                bVar.f335c = true;
            }
            bVar.f336d |= view5.hasFocusable();
            i22++;
            i6 = iC3;
            i5 = iC2;
            i7 = i8;
            iC = i9;
        }
        Arrays.fill(this.K, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView) {
        this.N.a.clear();
        this.N.f327b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2) {
        this.N.a.clear();
        this.N.f327b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        this.N.a.clear();
        this.N.f327b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.N.a.clear();
        this.N.f327b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        a((String) null);
        if (this.y) {
            this.y = false;
            r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int b(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        D();
        C();
        if (this.s == 0) {
            return 0;
        }
        return c(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return this.I;
        }
        if (a0Var.a() < 1) {
            return 0;
        }
        return a(vVar, a0Var, a0Var.a() - 1) + 1;
    }

    public final int b(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.g) {
            return this.N.b(i, this.I);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iA = vVar.a(i);
        if (iA != -1) {
            return this.N.b(iA, this.I);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final void b(View view, int i, boolean z) {
        int iA;
        int iA2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f371b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iF = f(bVar.f326e, bVar.f);
        if (this.s == 1) {
            iA2 = RecyclerView.o.a(iF, i, i3, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iA = RecyclerView.o.a(this.u.g(), this.p, i2, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iA3 = RecyclerView.o.a(iF, i, i2, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iA4 = RecyclerView.o.a(this.u.g(), this.o, i3, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iA = iA3;
            iA2 = iA4;
        }
        a(view, iA2, iA, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(RecyclerView recyclerView, int i, int i2) {
        this.N.a.clear();
        this.N.f327b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int c(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    public final int c(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.g) {
            if (((a) this.N) != null) {
                return 1;
            }
            throw null;
        }
        int i2 = this.L.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (vVar.a(i) != -1) {
            if (((a) this.N) != null) {
                return 1;
            }
            throw null;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p c() {
        return this.s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void c(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.g) {
            int iD = d();
            for (int i = 0; i < iD; i++) {
                b bVar = (b) c(i).getLayoutParams();
                int iB = bVar.b();
                this.L.put(iB, bVar.f);
                this.M.put(iB, bVar.f326e);
            }
        }
        super.c(vVar, a0Var);
        this.L.clear();
        this.M.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int e(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    public int f(int i, int i2) {
        if (this.s != 1 || !z()) {
            int[] iArr = this.J;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.J;
        int i3 = this.I;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int f(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void g(RecyclerView.a0 a0Var) {
        this.C = null;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D.b();
        this.H = false;
    }

    public final void k(int i) {
        int i2;
        int[] iArr = this.J;
        int i3 = this.I;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.J = iArr;
    }

    public void l(int i) {
        if (i == this.I) {
            return;
        }
        this.H = true;
        if (i < 1) {
            throw new IllegalArgumentException(d.a.a.a.a.a("Span count should be at least 1. Provided ", i));
        }
        this.I = i;
        this.N.a.clear();
        r();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean t() {
        return this.C == null && !this.H;
    }
}
