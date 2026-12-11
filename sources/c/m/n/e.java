package c.m.n;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.FocusFinder;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends RecyclerView.o {
    public static final Rect k0 = new Rect();
    public static int[] l0 = new int[2];
    public int[] A;
    public RecyclerView.v B;
    public c I;
    public C0037e J;
    public int L;
    public int N;
    public int O;
    public int P;
    public int[] Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int X;
    public c.m.n.d Z;
    public int d0;
    public int e0;
    public c.m.n.c h0;
    public final c.m.n.a t;
    public RecyclerView.a0 w;
    public int x;
    public int y;
    public int s = 10;
    public int u = 0;
    public c.s.d.t v = new c.s.d.r(this);
    public final SparseIntArray z = new SparseIntArray();
    public int C = 221696;
    public n D = null;
    public ArrayList<o> E = null;
    public m F = null;
    public int G = -1;
    public int H = 0;
    public int K = 0;
    public int W = 8388659;
    public int Y = 1;
    public int a0 = 0;
    public final a0 b0 = new a0();
    public final i c0 = new i();
    public int[] f0 = new int[2];
    public final z g0 = new z();
    public final Runnable i0 = new a();
    public c.m.n.d.b j0 = new b();
    public int M = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.r();
        }
    }

    public class b implements c.m.n.d.b {
        public b() {
        }

        public int a() {
            return e.this.w.a() + e.this.x;
        }

        public int a(int i) {
            e eVar = e.this;
            View viewB = eVar.b(i - eVar.x);
            e eVar2 = e.this;
            return (eVar2.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0 ? eVar2.s(viewB) : eVar2.t(viewB);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00c4 -> B:54:0x00c6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:39:0x009c
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        public int a(int r9, boolean r10, java.lang.Object[] r11, boolean r12) {
            /*
                Method dump skipped, instruction units count: 345
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: c.m.n.e.b.a(int, boolean, java.lang.Object[], boolean):int");
        }

        public void a(Object obj, int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            C0037e c0037e;
            int i7;
            View view = (View) obj;
            if (i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE) {
                e eVar = e.this;
                boolean z = eVar.Z.f1284c;
                a0 a0Var = eVar.b0;
                if (z) {
                    a0.a aVar = a0Var.f1265d;
                    i4 = aVar.i - aVar.k;
                } else {
                    i4 = a0Var.f1265d.j;
                }
            }
            if (!e.this.Z.f1284c) {
                i6 = i2 + i4;
                i5 = i4;
            } else {
                i5 = i4 - i2;
                i6 = i4;
            }
            int iL = e.this.l(i3);
            e eVar2 = e.this;
            int i8 = (iL + eVar2.b0.f1266e.j) - eVar2.N;
            z zVar = eVar2.g0;
            if (zVar.f1316c != null) {
                SparseArray<Parcelable> sparseArrayB = zVar.f1316c.b(Integer.toString(i));
                if (sparseArrayB != null) {
                    view.restoreHierarchyState(sparseArrayB);
                }
            }
            e.this.a(i3, view, i5, i6, i8);
            e eVar3 = e.this;
            if (!eVar3.w.g) {
                eVar3.J();
            }
            e eVar4 = e.this;
            if ((eVar4.C & 3) != 1 && (c0037e = eVar4.J) != null) {
                if (c0037e.s && (i7 = c0037e.t) != 0) {
                    c0037e.t = e.this.a(true, i7);
                }
                int i9 = c0037e.t;
                if (i9 == 0 || ((i9 > 0 && e.this.A()) || (c0037e.t < 0 && e.this.z()))) {
                    c0037e.a = e.this.G;
                    c0037e.b();
                }
            }
            e eVar5 = e.this;
            if (eVar5.F != null) {
                RecyclerView.d0 childViewHolder = eVar5.t.getChildViewHolder(view);
                e eVar6 = e.this;
                eVar6.F.a(eVar6.t, view, i, childViewHolder == null ? -1L : childViewHolder.f357e);
            }
        }

        public int b(int i) {
            e eVar = e.this;
            return eVar.u(eVar.b(i - eVar.x));
        }

        public void c(int i) {
            e eVar = e.this;
            View viewB = eVar.b(i - eVar.x);
            e eVar2 = e.this;
            if ((eVar2.C & 3) == 1) {
                eVar2.a(viewB, eVar2.B);
            } else {
                eVar2.b(viewB, eVar2.B);
            }
        }
    }

    public abstract class c extends c.s.d.o {
        public boolean q;

        public c() {
            super(e.this.t.getContext());
        }

        @Override // c.s.d.o, androidx.recyclerview.widget.RecyclerView.z
        public void a() {
            this.p = 0;
            this.o = 0;
            this.k = null;
            if (!this.q) {
                c();
            }
            e eVar = e.this;
            if (eVar.I == this) {
                eVar.I = null;
            }
            e eVar2 = e.this;
            if (eVar2.J == this) {
                eVar2.J = null;
            }
        }

        @Override // c.s.d.o, androidx.recyclerview.widget.RecyclerView.z
        public void a(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            int i;
            int i2;
            if (e.this.a(view, (View) null, e.l0)) {
                if (e.this.u == 0) {
                    int[] iArr = e.l0;
                    i2 = iArr[0];
                    i = iArr[1];
                } else {
                    int[] iArr2 = e.l0;
                    int i3 = iArr2[1];
                    i = iArr2[0];
                    i2 = i3;
                }
                aVar.a(i2, i, c((int) Math.sqrt((i * i) + (i2 * i2))), this.j);
            }
        }

        public void c() {
            View viewB = b(this.a);
            if (viewB == null) {
                int i = this.a;
                if (i >= 0) {
                    e.this.a(i, 0, false, 0);
                    return;
                }
                return;
            }
            e eVar = e.this;
            int i2 = eVar.G;
            int i3 = this.a;
            if (i2 != i3) {
                eVar.G = i3;
            }
            if (e.this.n()) {
                e.this.C |= 32;
                viewB.requestFocus();
                e.this.C &= -33;
            }
            e.this.w();
            e.this.x();
        }

        @Override // c.s.d.o
        public int d(int i) {
            int iD = super.d(i);
            int i2 = e.this.b0.f1265d.i;
            if (i2 <= 0) {
                return iD;
            }
            float f = (30.0f / i2) * i;
            return ((float) iD) < f ? (int) f : iD;
        }
    }

    public static final class d extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1288e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int[] k;
        public j l;

        public d(int i, int i2) {
            super(i, i2);
        }

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public d(RecyclerView.p pVar) {
            super(pVar);
        }

        public d(d dVar) {
            super((RecyclerView.p) dVar);
        }

        public int a(View view) {
            return (view.getWidth() - this.f1288e) - this.g;
        }
    }

    /* JADX INFO: renamed from: c.m.n.e$e, reason: collision with other inner class name */
    public final class C0037e extends c {
        public final boolean s;
        public int t;

        public C0037e(int i, boolean z) {
            super();
            this.t = i;
            this.s = z;
            this.a = -2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.z
        public PointF a(int i) {
            int i2 = this.t;
            if (i2 == 0) {
                return null;
            }
            int i3 = ((e.this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) == 0 ? i2 >= 0 : i2 <= 0) ? 1 : -1;
            return e.this.u == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
        }

        @Override // c.s.d.o
        public void a(RecyclerView.z.a aVar) {
            if (this.t == 0) {
                return;
            }
            super.a(aVar);
        }

        @Override // c.m.n.e.c
        public void c() {
            super.c();
            this.t = 0;
            View viewB = b(this.a);
            if (viewB != null) {
                e.this.a(viewB, true);
            }
        }
    }

    public static final class f implements Parcelable {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f1290c;

        public static class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public f[] newArray(int i) {
                return new f[i];
            }
        }

        public f() {
            this.f1290c = Bundle.EMPTY;
        }

        public f(Parcel parcel) {
            this.f1290c = Bundle.EMPTY;
            this.f1289b = parcel.readInt();
            this.f1290c = parcel.readBundle(e.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1289b);
            parcel.writeBundle(this.f1290c);
        }
    }

    public e(c.m.n.a aVar) {
        this.t = aVar;
        if (this.l) {
            this.l = false;
            this.m = 0;
            RecyclerView recyclerView = this.f364b;
            if (recyclerView != null) {
                recyclerView.mRecycler.d();
            }
        }
    }

    public boolean A() {
        int iF = f();
        return iF == 0 || this.t.findViewHolderForAdapterPosition(iF - 1) != null;
    }

    public boolean B() {
        return this.Z != null;
    }

    public final void C() {
        this.B = null;
        this.w = null;
        this.x = 0;
        this.y = 0;
    }

    public final void D() {
        this.Z.b((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0 ? this.d0 + this.e0 + this.y : (-this.e0) - this.y, false);
    }

    public final void E() {
        int i = this.C;
        if ((65600 & i) == 65536) {
            c.m.n.d dVar = this.Z;
            int i2 = this.G;
            int i3 = (i & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0 ? -this.e0 : this.d0 + this.e0;
            while (true) {
                int i4 = dVar.g;
                if (i4 >= dVar.f && i4 > i2) {
                    boolean z = false;
                    if (dVar.f1284c ? ((b) dVar.f1283b).a(i4) <= i3 : ((b) dVar.f1283b).a(i4) >= i3) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                    ((b) dVar.f1283b).c(dVar.g);
                    dVar.g--;
                } else {
                    break;
                }
            }
            dVar.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public final void F() {
        int i = this.C;
        if ((65600 & i) == 65536) {
            c.m.n.d dVar = this.Z;
            int i2 = this.G;
            int i3 = (i & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0 ? this.d0 + this.e0 : -this.e0;
            while (true) {
                int i4 = dVar.g;
                int i5 = dVar.f;
                if (i4 >= i5 && i5 < i2) {
                    int iB = ((b) dVar.f1283b).b(i5);
                    boolean z = false;
                    if (dVar.f1284c) {
                        if (((b) dVar.f1283b).a(dVar.f) - iB >= i3) {
                            z = true;
                        }
                    } else {
                        if (((b) dVar.f1283b).a(dVar.f) + iB <= i3) {
                            z = true;
                        }
                    }
                    if (!z) {
                        break;
                    }
                    ((b) dVar.f1283b).c(dVar.f);
                    dVar.f++;
                } else {
                    break;
                }
            }
            dVar.b();
        }
    }

    public final void G() {
        int iD = d();
        for (int i = 0; i < iD; i++) {
            w(c(i));
        }
    }

    public void H() {
        int iB = 0;
        if (d() > 0) {
            iB = this.Z.f - ((d) c(0).getLayoutParams()).b();
        }
        this.x = iB;
    }

    public final void I() {
        int i = (this.C & (-1025)) | (b(false) ? 1024 : 0);
        this.C = i;
        if ((i & 1024) != 0) {
            c.h.l.p.a(this.t, this.i0);
        }
    }

    public void J() {
        int i;
        int i2;
        int iA;
        int i3;
        int iP;
        int iP2;
        if (this.w.a() == 0) {
            return;
        }
        if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) == 0) {
            i3 = this.Z.g;
            int iA2 = this.w.a() - 1;
            i = this.Z.f;
            i2 = iA2;
            iA = 0;
        } else {
            c.m.n.d dVar = this.Z;
            int i4 = dVar.f;
            i = dVar.g;
            i2 = 0;
            iA = this.w.a() - 1;
            i3 = i4;
        }
        if (i3 < 0 || i < 0) {
            return;
        }
        boolean z = i3 == i2;
        boolean z2 = i == iA;
        if (z || !this.b0.f1265d.c() || z2 || !this.b0.f1265d.d()) {
            int iA3 = Integer.MAX_VALUE;
            if (z) {
                iA3 = this.Z.a(true, l0);
                View viewB = b(l0[1]);
                iP = p(viewB);
                int[] iArr = ((d) viewB.getLayoutParams()).k;
                if (iArr != null && iArr.length > 0) {
                    iP = (iArr[iArr.length - 1] - iArr[0]) + iP;
                }
            } else {
                iP = Integer.MAX_VALUE;
            }
            int iB = RecyclerView.UNDEFINED_DURATION;
            if (z2) {
                iB = this.Z.b(false, l0);
                iP2 = p(b(l0[1]));
            } else {
                iP2 = RecyclerView.UNDEFINED_DURATION;
            }
            this.b0.f1265d.a(iB, iA3, iP2, iP);
        }
    }

    public final void K() {
        a0.a aVar = this.b0.f1266e;
        int i = aVar.j - this.N;
        int iY = y() + i;
        aVar.a(i, iY, i, iY);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if ((this.C & 512) == 0 || !B()) {
            return 0;
        }
        d(vVar, a0Var);
        this.C = (this.C & (-4)) | 2;
        int iN = this.u == 0 ? n(i) : o(i);
        C();
        this.C &= -4;
        return iN;
    }

    public int a(View view, View view2) {
        j jVar;
        if (view == null || view2 == null || (jVar = ((d) view.getLayoutParams()).l) == null) {
            return 0;
        }
        j.a[] aVarArr = jVar.a;
        if (aVarArr.length <= 1) {
            return 0;
        }
        while (view2 != view) {
            int id = view2.getId();
            if (id != -1) {
                for (int i = 1; i < aVarArr.length; i++) {
                    j.a aVar = aVarArr[i];
                    int i2 = aVar.f1294b;
                    if (i2 == -1) {
                        i2 = aVar.a;
                    }
                    if (i2 == id) {
                        return i;
                    }
                }
            }
            view2 = (View) view2.getParent();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        c.m.n.d dVar;
        return (this.u != 1 || (dVar = this.Z) == null) ? super.a(vVar, a0Var) : dVar.f1286e;
    }

    public int a(boolean z, int i) {
        c.m.n.d dVar = this.Z;
        if (dVar == null) {
            return i;
        }
        int i2 = this.G;
        int iD = i2 != -1 ? dVar.d(i2) : -1;
        View view = null;
        int iD2 = d();
        for (int i3 = 0; i3 < iD2 && i != 0; i3++) {
            int i4 = i > 0 ? i3 : (iD2 - 1) - i3;
            View viewC = c(i4);
            if (k(viewC)) {
                int i5 = i(i4);
                int iD3 = this.Z.d(i5);
                if (iD == -1) {
                    i2 = i5;
                    view = viewC;
                    iD = iD3;
                } else if (iD3 == iD && ((i > 0 && i5 > i2) || (i < 0 && i5 < i2))) {
                    i = i > 0 ? i - 1 : i + 1;
                    i2 = i5;
                    view = viewC;
                }
            }
        }
        if (view != null) {
            if (z) {
                if (n()) {
                    this.C |= 32;
                    view.requestFocus();
                    this.C &= -33;
                }
                this.G = i2;
                this.H = 0;
            } else {
                a(view, true);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View a(View view, int i) {
        View viewFindNextFocus;
        if ((this.C & 32768) != 0) {
            return view;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus2 = null;
        if (i == 2 || i == 1) {
            if (b()) {
                viewFindNextFocus2 = focusFinder.findNextFocus(this.t, view, i == 2 ? 130 : 33);
            }
            if (a()) {
                viewFindNextFocus = focusFinder.findNextFocus(this.t, view, (g() == 1) ^ (i == 2) ? 66 : 17);
            } else {
                viewFindNextFocus = viewFindNextFocus2;
            }
        } else {
            viewFindNextFocus = focusFinder.findNextFocus(this.t, view, i);
        }
        if (viewFindNextFocus != null) {
            return viewFindNextFocus;
        }
        if (this.t.getDescendantFocusability() == 393216) {
            return this.t.getParent().focusSearch(view, i);
        }
        int iJ = j(i);
        boolean z = this.t.getScrollState() != 0;
        if (iJ == 1) {
            if (z || (this.C & 4096) == 0) {
                viewFindNextFocus = view;
            }
            if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) != 0 && !A()) {
                a(true);
                viewFindNextFocus = view;
            }
        } else if (iJ == 0) {
            if (z || (this.C & 2048) == 0) {
                viewFindNextFocus = view;
            }
            if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) != 0 && !z()) {
                a(false);
                viewFindNextFocus = view;
            }
        } else if (iJ == 3) {
        }
        if (viewFindNextFocus != null) {
            return viewFindNextFocus;
        }
        View viewFocusSearch = this.t.getParent().focusSearch(view, i);
        if (viewFocusSearch != null) {
            return viewFocusSearch;
        }
        return view != null ? view : this.t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(Context context, AttributeSet attributeSet) {
        return new d(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof d) {
            return new d((d) layoutParams);
        }
        if (layoutParams instanceof RecyclerView.p) {
            return new d((RecyclerView.p) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        try {
            d(null, a0Var);
            if (this.u != 0) {
                i = i2;
            }
            if (d() != 0 && i != 0) {
                this.Z.a(i < 0 ? -this.e0 : this.d0 + this.e0, i, cVar);
            }
        } finally {
            C();
        }
    }

    public void a(int i, int i2, boolean z, int i3) {
        this.L = i3;
        View viewB = b(i);
        boolean z2 = !p();
        if (!z2 || this.t.isLayoutRequested() || viewB == null || l(viewB) != i) {
            int i4 = this.C;
            if ((i4 & 512) == 0 || (i4 & 64) != 0) {
                this.G = i;
                this.H = i2;
                this.K = RecyclerView.UNDEFINED_DURATION;
                return;
            }
            if (z && !this.t.isLayoutRequested()) {
                this.G = i;
                this.H = i2;
                this.K = RecyclerView.UNDEFINED_DURATION;
                if (!B()) {
                    StringBuilder sbA = d.a.a.a.a.a("GridLayoutManager:");
                    sbA.append(this.t.getId());
                    Log.w(sbA.toString(), "setSelectionSmooth should not be called before first layout pass");
                    return;
                }
                c.m.n.f fVar = new c.m.n.f(this);
                fVar.a = i;
                a(fVar);
                int i5 = fVar.a;
                if (i5 != this.G) {
                    this.G = i5;
                    this.H = 0;
                    return;
                }
                return;
            }
            if (!z2) {
                c cVar = this.I;
                if (cVar != null) {
                    cVar.q = true;
                }
                this.t.stopScroll();
            }
            if (this.t.isLayoutRequested() || viewB == null || l(viewB) != i) {
                this.G = i;
                this.H = i2;
                this.K = RecyclerView.UNDEFINED_DURATION;
                this.C |= 256;
                r();
                return;
            }
        }
        this.C |= 32;
        a(viewB, z);
        this.C &= -33;
    }

    public void a(int i, View view, int i2, int i3, int i4) {
        int iK;
        int iM = this.u == 0 ? m(view) : n(view);
        int i5 = this.P;
        if (i5 > 0) {
            iM = Math.min(iM, i5);
        }
        int i6 = this.W;
        int i7 = i6 & 112;
        int absoluteGravity = (this.C & 786432) != 0 ? Gravity.getAbsoluteGravity(i6 & 8388615, 1) : i6 & 7;
        if ((this.u != 0 || i7 != 48) && (this.u != 1 || absoluteGravity != 3)) {
            if ((this.u == 0 && i7 == 80) || (this.u == 1 && absoluteGravity == 5)) {
                iK = k(i) - iM;
            } else if ((this.u == 0 && i7 == 16) || (this.u == 1 && absoluteGravity == 1)) {
                iK = (k(i) - iM) / 2;
            }
            i4 += iK;
        }
        int i8 = iM + i4;
        if (this.u != 0) {
            int i9 = i4;
            i4 = i2;
            i2 = i9;
            i8 = i3;
            i3 = i8;
        }
        d dVar = (d) view.getLayoutParams();
        a(view, i2, i4, i3, i8);
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, k0);
        Rect rect = k0;
        int i10 = i2 - rect.left;
        int i11 = i4 - rect.top;
        int i12 = rect.right - i3;
        int i13 = rect.bottom - i8;
        dVar.f1288e = i10;
        dVar.f = i11;
        dVar.g = i12;
        dVar.h = i13;
        w(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(int i, RecyclerView.o.c cVar) {
        int i2 = this.t.k;
        if (i == 0 || i2 == 0) {
            return;
        }
        int iMax = Math.max(0, Math.min(this.G - ((i2 - 1) / 2), i - i2));
        for (int i3 = iMax; i3 < i && i3 < iMax + i2; i3++) {
            ((c.s.d.m.b) cVar).a(i3, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(Parcelable parcelable) {
        if (parcelable instanceof f) {
            f fVar = (f) parcelable;
            this.G = fVar.f1289b;
            this.K = 0;
            z zVar = this.g0;
            Bundle bundle = fVar.f1290c;
            c.e.h<String, SparseArray<Parcelable>> hVar = zVar.f1316c;
            if (hVar != null && bundle != null) {
                hVar.a(-1);
                for (String str : bundle.keySet()) {
                    zVar.f1316c.a(str, bundle.getSparseParcelableArray(str));
                }
            }
            this.C |= 256;
            r();
        }
    }

    public final void a(View view, View view2, boolean z, int i, int i2) {
        if ((this.C & 64) != 0) {
            return;
        }
        int iL = l(view);
        int iA = a(view, view2);
        if (iL != this.G || iA != this.H) {
            this.G = iL;
            this.H = iA;
            this.K = 0;
            if ((this.C & 3) != 1) {
                w();
            }
            if (this.t.a()) {
                this.t.invalidate();
            }
        }
        if (view == null) {
            return;
        }
        if (!view.hasFocus() && this.t.hasFocus()) {
            view.requestFocus();
        }
        if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) == 0 && z) {
            return;
        }
        if (!a(view, view2, l0) && i == 0 && i2 == 0) {
            return;
        }
        int[] iArr = l0;
        int i3 = iArr[0] + i;
        int i4 = iArr[1] + i2;
        if ((this.C & 3) == 1) {
            n(i3);
            o(i4);
            return;
        }
        if (this.u != 0) {
            i3 = i4;
            i4 = i3;
        }
        if (z) {
            this.t.smoothScrollBy(i3, i4);
        } else {
            this.t.scrollBy(i3, i4);
            x();
        }
    }

    public void a(View view, boolean z) {
        a(view, view == null ? null : view.findFocus(), z, 0, 0);
    }

    public void a(View view, boolean z, int i, int i2) {
        a(view, view == null ? null : view.findFocus(), z, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.g gVar, RecyclerView.g gVar2) {
        if (gVar != null) {
            this.Z = null;
            this.Q = null;
            this.C &= -1025;
            this.G = -1;
            this.K = 0;
            this.g0.b();
        }
        if (gVar2 instanceof c.m.n.c) {
            this.h0 = (c.m.n.c) gVar2;
        } else {
            this.h0 = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2) {
        int size;
        int size2;
        int mode;
        int iK;
        int iL;
        int iY;
        d(vVar, a0Var);
        if (this.u == 0) {
            size2 = View.MeasureSpec.getSize(i);
            size = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i2);
            iK = m();
            iL = j();
        } else {
            size = View.MeasureSpec.getSize(i);
            size2 = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i);
            iK = k();
            iL = l();
        }
        int i3 = iL + iK;
        this.R = size;
        int i4 = this.O;
        if (i4 == -2) {
            int i5 = this.Y;
            if (i5 == 0) {
                i5 = 1;
            }
            this.X = i5;
            this.P = 0;
            int[] iArr = this.Q;
            if (iArr == null || iArr.length != i5) {
                this.Q = new int[this.X];
            }
            if (this.w.g) {
                H();
            }
            b(true);
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(y() + i3, this.R);
            } else if (mode == 0) {
                iY = y();
                size = iY + i3;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException("wrong spec");
                }
                size = this.R;
            }
        } else {
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    if (i4 == 0) {
                        i4 = size - i3;
                    }
                    this.P = i4;
                    int i6 = this.Y;
                    if (i6 == 0) {
                        i6 = 1;
                    }
                    this.X = i6;
                    iY = ((i6 - 1) * this.V) + (this.P * i6);
                    size = iY + i3;
                } else if (mode != 1073741824) {
                    throw new IllegalStateException("wrong spec");
                }
            }
            if (this.Y == 0 && this.O == 0) {
                this.X = 1;
                this.P = size - i3;
            } else {
                int i7 = this.Y;
                if (i7 == 0) {
                    int i8 = this.O;
                    this.P = i8;
                    int i9 = this.V;
                    this.X = (size + i9) / (i8 + i9);
                } else {
                    int i10 = this.O;
                    this.X = i7;
                    if (i10 == 0) {
                        i10 = ((size - i3) - ((i7 - 1) * this.V)) / i7;
                    }
                    this.P = i10;
                }
            }
            if (mode == Integer.MIN_VALUE) {
                int i11 = this.P;
                int i12 = this.X;
                int i13 = ((i12 - 1) * this.V) + (i11 * i12) + i3;
                if (i13 < size) {
                    size = i13;
                }
            }
        }
        if (this.u == 0) {
            this.f364b.setMeasuredDimension(size2, size);
        } else {
            this.f364b.setMeasuredDimension(size, size2);
        }
        C();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, c.h.l.z.b bVar) {
        int i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.Z == null || !(layoutParams instanceof d)) {
            return;
        }
        int iA = ((d) layoutParams).a();
        int iD = iA >= 0 ? this.Z.d(iA) : -1;
        if (iD < 0) {
            return;
        }
        int i2 = iA / this.Z.f1286e;
        if (this.u == 0) {
            i = iD;
            iD = i2;
        } else {
            i = i2;
        }
        bVar.b(c.h.l.z.b.c.a(i, 1, iD, 1, false, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, c.h.l.z.b bVar) {
        c.m.n.d dVar;
        c.m.n.d dVar2;
        c.h.l.z.b.a aVar;
        c.h.l.z.b.a aVar2;
        d(vVar, a0Var);
        int iA = a0Var.a();
        boolean z = (this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0;
        if (iA > 1 && !m(0)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.u == 0) {
                    aVar2 = z ? c.h.l.z.b.a.n : c.h.l.z.b.a.l;
                } else {
                    aVar2 = c.h.l.z.b.a.k;
                }
                bVar.a(aVar2);
            } else {
                bVar.a.addAction(ProgressReportingInputStream.NOTIFICATION_THRESHOLD);
            }
            bVar.a.setScrollable(true);
        }
        if (iA > 1 && !m(iA - 1)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.u == 0) {
                    aVar = z ? c.h.l.z.b.a.l : c.h.l.z.b.a.n;
                } else {
                    aVar = c.h.l.z.b.a.m;
                }
                bVar.a(aVar);
            } else {
                bVar.a.addAction(4096);
            }
            bVar.a.setScrollable(true);
        }
        bVar.a(c.h.l.z.b.C0028b.a((this.u != 0 || (dVar2 = this.Z) == null) ? super.b(vVar, a0Var) : dVar2.f1286e, (this.u != 1 || (dVar = this.Z) == null) ? super.a(vVar, a0Var) : dVar.f1286e, false, 0));
        C();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.z zVar) {
        c cVar = this.I;
        if (cVar != null) {
            cVar.q = true;
        }
        super.a(zVar);
        if (zVar.f386e && (zVar instanceof c)) {
            c cVar2 = (c) zVar;
            this.I = cVar2;
            if (cVar2 instanceof C0037e) {
                this.J = (C0037e) cVar2;
                return;
            }
        } else {
            this.I = null;
        }
        this.J = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView) {
        this.K = 0;
        this.g0.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2) {
        c.m.n.d dVar;
        int i3;
        int i4 = this.G;
        if (i4 != -1 && (dVar = this.Z) != null && dVar.f >= 0 && (i3 = this.K) != Integer.MIN_VALUE && i <= i4 + i3) {
            this.K = i3 + i2;
        }
        this.g0.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6 = this.G;
        if (i6 != -1 && (i4 = this.K) != Integer.MIN_VALUE) {
            int i7 = i6 + i4;
            if (i > i7 || i7 >= i + i3) {
                if (i < i7 && i2 > i7 - i3) {
                    i5 = this.K - i3;
                } else if (i > i7 && i2 < i7) {
                    i5 = this.K + i3;
                }
                this.K = i5;
            } else {
                this.K = (i2 - i) + i4;
            }
        }
        this.g0.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        b(i, 0, true, 0);
    }

    public void a(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, int i2) {
        ArrayList<o> arrayList = this.E;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c.m.n.b0.a.C0036a c0036a = (c.m.n.b0.a.C0036a) this.E.get(size);
            if (c0036a == null) {
                throw null;
            }
            int iIndexOf = c.m.n.b0.a.this.f1273d.indexOf(recyclerView);
            c.m.n.b0.a.this.a(iIndexOf, true);
            if (d0Var != null) {
                c.m.n.b0.a.this.a(iIndexOf, c.m.n.b0.a.this.f1274e.get(iIndexOf).f1278b + i);
            }
        }
    }

    public final void a(boolean z) {
        if (z) {
            if (A()) {
                return;
            }
        } else if (z()) {
            return;
        }
        C0037e c0037e = this.J;
        if (c0037e == null) {
            this.t.stopScroll();
            C0037e c0037e2 = new C0037e(z ? 1 : -1, this.X > 1);
            this.K = 0;
            a(c0037e2);
            return;
        }
        if (z) {
            int i = c0037e.t;
            if (i < e.this.s) {
                c0037e.t = i + 1;
                return;
            }
            return;
        }
        int i2 = c0037e.t;
        if (i2 > (-e.this.s)) {
            c0037e.t = i2 - 1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a() {
        return this.u == 0 || this.X > 1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    public boolean a(View view, View view2, int[] iArr) {
        View viewB;
        int i;
        int iA;
        int iO;
        int iA2;
        int i2 = this.a0;
        if (i2 != 1 && i2 != 2) {
            int iA3 = this.b0.f1265d.a(p(view));
            if (view2 != null && (iA2 = a(view, view2)) != 0) {
                int[] iArr2 = ((d) view.getLayoutParams()).k;
                iA3 += iArr2[iA2] - iArr2[0];
            }
            int iO2 = o(view);
            int i3 = iA3 + this.L;
            if (i3 == 0 && iO2 == 0) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
            iArr[0] = i3;
            iArr[1] = iO2;
            return true;
        }
        int iL = l(view);
        int iD = this.v.d(view);
        int iA4 = this.v.a(view);
        a0.a aVar = this.b0.f1265d;
        int i4 = aVar.j;
        int iB = aVar.b();
        int iD2 = this.Z.d(iL);
        View viewB2 = null;
        if (iD < i4) {
            if (this.a0 == 2) {
                View view3 = view;
                while (true) {
                    c.m.n.d dVar = this.Z;
                    if (!dVar.b(dVar.f1284c ? RecyclerView.UNDEFINED_DURATION : Integer.MAX_VALUE, true)) {
                        viewB = null;
                        viewB2 = view3;
                        break;
                    }
                    c.m.n.d dVar2 = this.Z;
                    c.e.e eVar = dVar2.a(dVar2.f, iL)[iD2];
                    View viewB3 = b(eVar.b(0));
                    if (iA4 - t(viewB3) > iB) {
                        if (eVar.a() <= 2) {
                            viewB = null;
                            viewB2 = viewB3;
                            break;
                        }
                        viewB = null;
                        viewB2 = b(eVar.b(2));
                        break;
                    }
                    view3 = viewB3;
                }
            } else {
                viewB = viewB2;
                viewB2 = view;
            }
        } else if (iA4 <= iB + i4) {
            viewB = null;
        } else if (this.a0 == 2) {
            do {
                c.m.n.d dVar3 = this.Z;
                c.e.e eVar2 = dVar3.a(iL, dVar3.g)[iD2];
                viewB = b(eVar2.b(eVar2.a() - 1));
                if (s(viewB) - iD > iB) {
                    viewB = null;
                    break;
                }
            } while (u());
            if (viewB == null) {
                viewB2 = viewB;
                viewB = viewB2;
                viewB2 = view;
            }
        } else {
            viewB = view;
        }
        if (viewB2 == null) {
            if (viewB != null) {
                iA = this.v.a(viewB);
                i4 += iB;
            } else {
                i = 0;
            }
            if (viewB2 != null) {
                view = viewB2;
            } else if (viewB != null) {
                view = viewB;
            }
            iO = o(view);
            if (i != 0 && iO == 0) {
                return false;
            }
            iArr[0] = i;
            iArr[1] = iO;
            return true;
        }
        iA = this.v.d(viewB2);
        i = iA - i4;
        if (viewB2 != null) {
            view = viewB2;
        } else if (viewB != null) {
            view = viewB;
        }
        iO = o(view);
        if (i != 0) {
        }
        iArr[0] = i;
        iArr[1] = iO;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, Bundle bundle) {
        if (!((this.C & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) != 0)) {
            return true;
        }
        d(vVar, a0Var);
        boolean z = (this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0;
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.u == 0) {
                if (i == c.h.l.z.b.a.l.a()) {
                    if (z) {
                        i = 4096;
                    } else {
                        i = ProgressReportingInputStream.NOTIFICATION_THRESHOLD;
                    }
                } else if (i == c.h.l.z.b.a.n.a()) {
                    if (z) {
                        i = ProgressReportingInputStream.NOTIFICATION_THRESHOLD;
                    } else {
                        i = 4096;
                    }
                }
            } else if (i == c.h.l.z.b.a.k.a()) {
                i = ProgressReportingInputStream.NOTIFICATION_THRESHOLD;
            } else if (i == c.h.l.z.b.a.m.a()) {
                i = 4096;
            }
        }
        if (i == 4096) {
            a(true);
            a(false, 1);
        } else if (i == 8192) {
            a(false);
            a(false, -1);
        }
        C();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView recyclerView, View view, View view2) {
        if ((this.C & 32768) == 0 && l(view) != -1 && (this.C & 35) == 0) {
            a(view, view2, true, 0, 0);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int i3;
        View viewC;
        int i4;
        View viewC2;
        if ((this.C & 32768) != 0) {
            return true;
        }
        if (!recyclerView.hasFocus()) {
            int size = arrayList.size();
            if (this.a0 != 0) {
                a0.a aVar = this.b0.f1265d;
                int i5 = aVar.j;
                int iB = aVar.b() + i5;
                int iD = d();
                for (int i6 = 0; i6 < iD; i6++) {
                    View viewC3 = c(i6);
                    if (viewC3.getVisibility() == 0 && this.v.d(viewC3) >= i5 && this.v.a(viewC3) <= iB) {
                        viewC3.addFocusables(arrayList, i, i2);
                    }
                }
                if (arrayList.size() == size) {
                    int iD2 = d();
                    for (int i7 = 0; i7 < iD2; i7++) {
                        View viewC4 = c(i7);
                        if (viewC4.getVisibility() == 0) {
                            viewC4.addFocusables(arrayList, i, i2);
                        }
                    }
                }
            } else {
                View viewB = b(this.G);
                if (viewB != null) {
                    viewB.addFocusables(arrayList, i, i2);
                }
            }
            if (arrayList.size() == size && recyclerView.isFocusable()) {
                arrayList.add(recyclerView);
            }
        } else {
            if (this.J != null) {
                return true;
            }
            int iJ = j(i);
            View viewFindFocus = recyclerView.findFocus();
            c.m.n.a aVar2 = this.t;
            if (aVar2 == null || viewFindFocus == aVar2 || (viewC2 = c(viewFindFocus)) == null) {
                i3 = -1;
                break;
            }
            int iD3 = d();
            i3 = 0;
            while (true) {
                if (i3 >= iD3) {
                    i3 = -1;
                    break;
                }
                if (c(i3) == viewC2) {
                    break;
                }
                i3++;
            }
            int i8 = i(i3);
            View viewB2 = i8 == -1 ? null : b(i8);
            if (viewB2 != null) {
                viewB2.addFocusables(arrayList, i, i2);
            }
            if (this.Z == null || d() == 0) {
                return true;
            }
            if ((iJ == 3 || iJ == 2) && this.Z.f1286e <= 1) {
                return true;
            }
            c.m.n.d dVar = this.Z;
            int i9 = (dVar == null || viewB2 == null) ? -1 : dVar.c(i8).a;
            int size2 = arrayList.size();
            int i10 = (iJ == 1 || iJ == 3) ? 1 : -1;
            int iD4 = i10 > 0 ? d() - 1 : 0;
            int iD5 = i3 == -1 ? i10 > 0 ? 0 : d() - 1 : i3 + i10;
            while (true) {
                if (i10 <= 0) {
                    if (iD5 < iD4) {
                        break;
                    }
                    viewC = c(iD5);
                    if (viewC.getVisibility() != 0) {
                    }
                    iD5 += i10;
                } else {
                    if (iD5 > iD4) {
                        break;
                    }
                    viewC = c(iD5);
                    if (viewC.getVisibility() != 0 && viewC.hasFocusable()) {
                        if (viewB2 == null) {
                            viewC.addFocusables(arrayList, i, i2);
                            if (arrayList.size() > size2) {
                                break;
                            }
                        } else {
                            int i11 = i(iD5);
                            c.m.n.d.a aVarC = this.Z.c(i11);
                            if (aVarC != null) {
                                if (iJ == 1) {
                                    if (aVarC.a == i9 && i11 > i8) {
                                        viewC.addFocusables(arrayList, i, i2);
                                        if (arrayList.size() > size2) {
                                            break;
                                        }
                                    }
                                } else if (iJ == 0) {
                                    if (aVarC.a == i9 && i11 < i8) {
                                        viewC.addFocusables(arrayList, i, i2);
                                        if (arrayList.size() > size2) {
                                            break;
                                        }
                                    }
                                } else if (iJ == 3) {
                                    int i12 = aVarC.a;
                                    if (i12 != i9) {
                                        if (i12 < i9) {
                                            break;
                                        }
                                        viewC.addFocusables(arrayList, i, i2);
                                    }
                                } else if (iJ == 2 && (i4 = aVarC.a) != i9) {
                                    if (i4 > i9) {
                                        break;
                                    }
                                    viewC.addFocusables(arrayList, i, i2);
                                }
                            }
                        }
                    }
                    iD5 += i10;
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if ((this.C & 512) == 0 || !B()) {
            return 0;
        }
        this.C = (this.C & (-4)) | 2;
        d(vVar, a0Var);
        int iN = this.u == 1 ? n(i) : o(i);
        C();
        this.C &= -4;
        return iN;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        c.m.n.d dVar;
        return (this.u != 0 || (dVar = this.Z) == null) ? super.b(vVar, a0Var) : dVar.f1286e;
    }

    public void b(int i, int i2, boolean z, int i3) {
        if ((this.G == i || i == -1) && i2 == this.H && i3 == this.L) {
            return;
        }
        a(i, i2, z, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        d dVar = (d) view.getLayoutParams();
        rect.left += dVar.f1288e;
        rect.top += dVar.f;
        rect.right -= dVar.g;
        rect.bottom -= dVar.h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(RecyclerView.v vVar) {
        for (int iD = d() - 1; iD >= 0; iD--) {
            a(iD, vVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(RecyclerView recyclerView, int i, int i2) {
        c.m.n.d dVar;
        int i3;
        int i4;
        int i5 = this.G;
        if (i5 != -1 && (dVar = this.Z) != null && dVar.f >= 0 && (i3 = this.K) != Integer.MIN_VALUE && i <= (i4 = i5 + i3)) {
            if (i + i2 > i4) {
                int i6 = (i - i4) + i3;
                this.K = i6;
                this.G = i5 + i6;
                this.K = RecyclerView.UNDEFINED_DURATION;
            } else {
                this.K = i3 - i2;
            }
        }
        this.g0.b();
    }

    public void b(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, int i2) {
        ArrayList<o> arrayList = this.E;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (this.E.get(size) == null) {
                throw null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean b() {
        return this.u == 1 || this.X > 1;
    }

    public final boolean b(boolean z) {
        if (this.P != 0 || this.Q == null) {
            return false;
        }
        c.m.n.d dVar = this.Z;
        c.e.e[] eVarArrA = dVar == null ? null : dVar.a(dVar.f, dVar.g);
        boolean z2 = false;
        int i = -1;
        for (int i2 = 0; i2 < this.X; i2++) {
            c.e.e eVar = eVarArrA == null ? null : eVarArrA[i2];
            int iA = eVar == null ? 0 : eVar.a();
            int i3 = -1;
            for (int i4 = 0; i4 < iA; i4 += 2) {
                int iB = eVar.b(i4 + 1);
                for (int iB2 = eVar.b(i4); iB2 <= iB; iB2++) {
                    View viewB = b(iB2 - this.x);
                    if (viewB != null) {
                        if (z) {
                            v(viewB);
                        }
                        int iM = this.u == 0 ? m(viewB) : n(viewB);
                        if (iM > i3) {
                            i3 = iM;
                        }
                    }
                }
            }
            int iA2 = this.w.a();
            if (!this.t.hasFixedSize() && z && i3 < 0 && iA2 > 0) {
                if (i < 0) {
                    int i5 = this.G;
                    if (i5 < 0) {
                        i5 = 0;
                    } else if (i5 >= iA2) {
                        i5 = iA2 - 1;
                    }
                    if (d() > 0) {
                        int iD = this.t.getChildViewHolder(c(0)).d();
                        int iD2 = this.t.getChildViewHolder(c(d() - 1)).d();
                        if (i5 >= iD && i5 <= iD2) {
                            i5 = i5 - iD <= iD2 - i5 ? iD - 1 : iD2 + 1;
                            if (i5 < 0 && iD2 < iA2 - 1) {
                                i5 = iD2 + 1;
                            } else if (i5 >= iA2 && iD > 0) {
                                i5 = iD - 1;
                            }
                        }
                    }
                    if (i5 >= 0 && i5 < iA2) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                        int[] iArr = this.f0;
                        View view = this.B.a(i5, false, RecyclerView.FOREVER_NS).a;
                        if (view != null) {
                            d dVar2 = (d) view.getLayoutParams();
                            a(view, k0);
                            int i6 = ((ViewGroup.MarginLayoutParams) dVar2).leftMargin + ((ViewGroup.MarginLayoutParams) dVar2).rightMargin;
                            Rect rect = k0;
                            view.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, l() + k() + i6 + rect.left + rect.right, ((ViewGroup.MarginLayoutParams) dVar2).width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, j() + m() + ((ViewGroup.MarginLayoutParams) dVar2).topMargin + ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin + rect.top + rect.bottom, ((ViewGroup.MarginLayoutParams) dVar2).height));
                            iArr[0] = n(view);
                            iArr[1] = m(view);
                            this.B.a(view);
                        }
                        i = this.u == 0 ? this.f0[1] : this.f0[0];
                    }
                }
                if (i >= 0) {
                    i3 = i;
                }
            }
            if (i3 < 0) {
                i3 = 0;
            }
            int[] iArr2 = this.Q;
            if (iArr2[i2] != i3) {
                iArr2[i2] = i3;
                z2 = true;
            }
        }
        return z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p c() {
        return new d(-2, -2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01de  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:118:0x0210  */
    /* JADX WARN: Code duplicated, block: B:119:0x0212  */
    /* JADX WARN: Code duplicated, block: B:123:0x027d  */
    /* JADX WARN: Code duplicated, block: B:125:0x029b  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x030f  */
    /* JADX WARN: Code duplicated, block: B:137:0x031b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0320  */
    /* JADX WARN: Code duplicated, block: B:142:0x0341 A[LOOP:2: B:124:0x0299->B:142:0x0341, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0364  */
    /* JADX WARN: Code duplicated, block: B:147:0x036d A[LOOP:3: B:146:0x036b->B:147:0x036d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0385  */
    /* JADX WARN: Code duplicated, block: B:155:0x0396 A[LOOP:4: B:153:0x038e->B:155:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x039a A[LOOP:5: B:156:0x039a->B:331:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:162:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:175:0x03dd A[LOOP:12: B:175:0x03dd->B:351:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:189:0x0413 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0415  */
    /* JADX WARN: Code duplicated, block: B:193:0x041f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0426  */
    /* JADX WARN: Code duplicated, block: B:198:0x042d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0433  */
    /* JADX WARN: Code duplicated, block: B:205:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x047f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0483  */
    /* JADX WARN: Code duplicated, block: B:225:0x0486  */
    /* JADX WARN: Code duplicated, block: B:227:0x0489 A[LOOP:10: B:226:0x0487->B:227:0x0489, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0494  */
    /* JADX WARN: Code duplicated, block: B:233:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:236:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:238:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:239:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:241:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:243:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:247:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:249:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:250:0x0501  */
    /* JADX WARN: Code duplicated, block: B:253:0x051f  */
    /* JADX WARN: Code duplicated, block: B:254:0x0524  */
    /* JADX WARN: Code duplicated, block: B:258:0x052f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0535  */
    /* JADX WARN: Code duplicated, block: B:261:0x0538  */
    /* JADX WARN: Code duplicated, block: B:263:0x0545  */
    /* JADX WARN: Code duplicated, block: B:265:0x054d  */
    /* JADX WARN: Code duplicated, block: B:266:0x054f  */
    /* JADX WARN: Code duplicated, block: B:269:0x0560  */
    /* JADX WARN: Code duplicated, block: B:270:0x0565  */
    /* JADX WARN: Code duplicated, block: B:275:0x0585  */
    /* JADX WARN: Code duplicated, block: B:276:0x058a  */
    /* JADX WARN: Code duplicated, block: B:293:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:295:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:300:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:302:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:307:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:311:0x0609 A[PHI: r0 r1
      0x0609: PHI (r0v41 int) = (r0v37 int), (r0v44 int) binds: [B:310:0x0607, B:298:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x0609: PHI (r1v49 int) = (r1v45 int), (r1v53 int) binds: [B:310:0x0607, B:298:0x05d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:324:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x03a9 A[EDGE_INSN: B:328:0x03a9->B:161:0x03a9 BREAK  A[LOOP:4: B:153:0x038e->B:155:0x0396], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x043f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i;
        int i2;
        c.m.n.d dVar;
        int i3;
        c.m.n.d tVar;
        boolean z;
        boolean z2;
        int i4;
        View view;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View viewB;
        int iD;
        int i13;
        c.m.n.d dVar2;
        int i14;
        int i15;
        int i16;
        int left;
        int right;
        int i17;
        List<RecyclerView.d0> list;
        int size;
        int[] iArr;
        int[] iArr2;
        int length;
        int i18;
        int i19;
        c.m.n.d dVar3;
        int[] iArr3;
        SparseIntArray sparseIntArray;
        int i20;
        int iBinarySearch;
        int i21;
        int iBinarySearch2;
        int i22;
        int iA;
        int i23;
        int i24;
        int iA2;
        int i25;
        int iB;
        int i26;
        int i27;
        int i28;
        int iA3;
        int iC;
        int iD2;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z3;
        int i34;
        int i35;
        c.m.n.d dVar4;
        View viewC;
        c.m.n.d.a aVarC;
        int iU;
        View view2;
        int iM;
        int i36;
        c.m.n.d dVar5;
        int i37;
        c.m.n.d.a aVarC2;
        if (this.X != 0 && a0Var.a() >= 0) {
            if ((this.C & 64) != 0 && d() > 0) {
                this.C |= 128;
                return;
            }
            int i38 = this.C;
            if ((i38 & 512) == 0) {
                this.Z = null;
                this.Q = null;
                this.C = i38 & (-1025);
                b(vVar);
                return;
            }
            this.C = (i38 & (-4)) | 1;
            d(vVar, a0Var);
            boolean z4 = a0Var.g;
            int iMax = RecyclerView.UNDEFINED_DURATION;
            if (z4) {
                H();
                int iD3 = d();
                if (this.Z != null && iD3 > 0) {
                    int i39 = this.t.getChildViewHolder(c(0)).f356d;
                    int i40 = this.t.getChildViewHolder(c(iD3 - 1)).f356d;
                    int iMin = Integer.MAX_VALUE;
                    for (int i41 = 0; i41 < iD3; i41++) {
                        View viewC2 = c(i41);
                        d dVar6 = (d) viewC2.getLayoutParams();
                        int childAdapterPosition = this.t.getChildAdapterPosition(viewC2);
                        if (dVar6.c() || dVar6.d() || viewC2.isLayoutRequested() || ((!viewC2.hasFocus() && this.G == dVar6.a()) || ((viewC2.hasFocus() && this.G != dVar6.a()) || childAdapterPosition < i39 || childAdapterPosition > i40))) {
                            iMin = Math.min(iMin, this.v.d(viewC2));
                            iMax = Math.max(iMax, this.v.a(viewC2));
                        }
                    }
                    if (iMax > iMin) {
                        this.y = iMax - iMin;
                    }
                    v();
                    D();
                }
                this.C &= -4;
                C();
                return;
            }
            if (a0Var.k) {
                this.z.clear();
                int iD4 = d();
                for (int i42 = 0; i42 < iD4; i42++) {
                    int i43 = this.t.getChildViewHolder(c(i42)).f356d;
                    if (i43 >= 0 && (aVarC2 = this.Z.c(i43)) != null) {
                        this.z.put(i43, aVarC2.a);
                    }
                }
            }
            boolean z5 = !p() && this.a0 == 0;
            int i44 = this.G;
            if (i44 != -1 && (i37 = this.K) != Integer.MIN_VALUE) {
                this.G = i44 + i37;
                this.H = 0;
            }
            this.K = 0;
            View viewB2 = b(this.G);
            int i45 = this.G;
            int i46 = this.H;
            boolean zHasFocus = this.t.hasFocus();
            c.m.n.d dVar7 = this.Z;
            int i47 = dVar7 != null ? dVar7.f : -1;
            c.m.n.d dVar8 = this.Z;
            int i48 = dVar8 != null ? dVar8.g : -1;
            if (this.u == 0) {
                i2 = a0Var.o;
                i = a0Var.p;
            } else {
                i = a0Var.o;
                i2 = a0Var.p;
            }
            int i49 = i;
            int i50 = i2;
            int i51 = i49;
            int iA4 = this.w.a();
            if (iA4 == 0) {
                this.G = -1;
            } else {
                int i52 = this.G;
                if (i52 < iA4) {
                    if (i52 == -1 && iA4 > 0) {
                        this.G = 0;
                    }
                    if (this.w.f && (dVar5 = this.Z) != null && dVar5.f >= 0 && (this.C & 256) == 0 && dVar5.f1286e == this.X) {
                        a0 a0Var2 = this.b0;
                        a0.a aVar = a0Var2.f1264c;
                        aVar.i = this.q;
                        a0Var2.f1263b.i = this.r;
                        int iK = k();
                        int iL = l();
                        aVar.j = iK;
                        aVar.k = iL;
                        a0.a aVar2 = this.b0.f1263b;
                        int iM2 = m();
                        int iJ = j();
                        aVar2.j = iM2;
                        aVar2.k = iJ;
                        this.d0 = this.b0.f1265d.i;
                        K();
                        this.Z.f1285d = this.U;
                        z2 = true;
                    } else {
                        int i53 = this.C & (-257);
                        this.C = i53;
                        dVar = this.Z;
                        if (dVar != null || this.X != dVar.f1286e) {
                            i3 = this.X;
                            if (i3 == 1) {
                                tVar = new t();
                            } else {
                                w wVar = new w();
                                wVar.f(i3);
                                tVar = wVar;
                            }
                            this.Z = tVar;
                            tVar.f1283b = this.j0;
                            if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tVar.f1284c = z;
                        } else if (((i53 & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) != this.Z.f1284c) {
                            i3 = this.X;
                            if (i3 == 1) {
                                tVar = new t();
                            } else {
                                w wVar2 = new w();
                                wVar2.f(i3);
                                tVar = wVar2;
                            }
                            this.Z = tVar;
                            tVar.f1283b = this.j0;
                            if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tVar.f1284c = z;
                        }
                        a0 a0Var3 = this.b0;
                        a0.a aVar3 = a0Var3.f1265d;
                        aVar3.f1267b = RecyclerView.UNDEFINED_DURATION;
                        aVar3.a = Integer.MAX_VALUE;
                        a0.a aVar4 = a0Var3.f1264c;
                        aVar4.i = this.q;
                        a0Var3.f1263b.i = this.r;
                        int iK2 = k();
                        int iL2 = l();
                        aVar4.j = iK2;
                        aVar4.k = iL2;
                        a0.a aVar5 = this.b0.f1263b;
                        int iM3 = m();
                        int iJ2 = j();
                        aVar5.j = iM3;
                        aVar5.k = iJ2;
                        this.d0 = this.b0.f1265d.i;
                        this.N = 0;
                        K();
                        this.Z.f1285d = this.U;
                        a(this.B);
                        c.m.n.d dVar9 = this.Z;
                        dVar9.g = -1;
                        dVar9.f = -1;
                        a0.a aVar6 = this.b0.f1265d;
                        aVar6.f1267b = RecyclerView.UNDEFINED_DURATION;
                        aVar6.f1269d = RecyclerView.UNDEFINED_DURATION;
                        aVar6.a = Integer.MAX_VALUE;
                        aVar6.f1268c = Integer.MAX_VALUE;
                        z2 = false;
                    }
                    if (!z2) {
                        this.C |= 4;
                        this.Z.i = this.G;
                        iD2 = d();
                        int i54 = this.Z.f;
                        this.C &= -9;
                        i29 = i54;
                        i30 = 0;
                        while (true) {
                            if (i30 < iD2) {
                                i31 = i29;
                                i32 = iD2;
                                i4 = i51;
                                view = viewB2;
                                i5 = i45;
                                i6 = i46;
                                i33 = i30;
                                i7 = i50;
                                z3 = false;
                                break;
                            }
                            viewC = c(i30);
                            if (i29 != l(viewC) || (aVarC = this.Z.c(i29)) == null) {
                                i31 = i29;
                                i32 = iD2;
                                i4 = i51;
                                view = viewB2;
                                i5 = i45;
                                i6 = i46;
                                i33 = i30;
                                i7 = i50;
                            } else {
                                int iL3 = (l(aVarC.a) + this.b0.f1266e.j) - this.N;
                                int iT = t(viewC);
                                view = viewB2;
                                iU = u(viewC);
                                i32 = iD2;
                                if (((d) viewC.getLayoutParams()).a.n()) {
                                    this.C |= 8;
                                    a(this.B, this.a.b(viewC), viewC);
                                    viewC = this.B.a(i29, false, RecyclerView.FOREVER_NS).a;
                                    a(viewC, i30, false);
                                }
                                view2 = viewC;
                                v(view2);
                                if (this.u == 0) {
                                    iM = n(view2);
                                } else {
                                    iM = m(view2);
                                }
                                i36 = iM;
                                int i55 = iT + i36;
                                int i56 = aVarC.a;
                                i6 = i46;
                                i33 = i30;
                                i31 = i29;
                                i4 = i51;
                                i5 = i45;
                                i7 = i50;
                                a(i56, view2, iT, i55, iL3);
                                if (iU == i36) {
                                    i30 = i33 + 1;
                                    i29 = i31 + 1;
                                    i51 = i4;
                                    i50 = i7;
                                    viewB2 = view;
                                    i45 = i5;
                                    iD2 = i32;
                                    i46 = i6;
                                }
                            }
                            z3 = true;
                            break;
                        }
                        if (z3) {
                            int i57 = this.Z.g;
                            for (i34 = i32 - 1; i34 >= i33; i34--) {
                                a(c(i34), this.B);
                            }
                            this.Z.e(i31);
                            if ((this.C & 65536) != 0) {
                                v();
                                i35 = this.G;
                                if (i35 >= 0 && i35 <= i57) {
                                    while (true) {
                                        dVar4 = this.Z;
                                        if (dVar4.g < this.G) {
                                            break;
                                        } else {
                                            dVar4.a();
                                        }
                                    }
                                }
                            } else {
                                while (this.Z.a() && this.Z.g < i57) {
                                }
                            }
                        }
                        J();
                        K();
                    } else {
                        i4 = i51;
                        view = viewB2;
                        i5 = i45;
                        i6 = i46;
                        i7 = i50;
                        int i58 = this.C & (-5);
                        this.C = i58;
                        int i59 = i58 & (-17);
                        if (zHasFocus) {
                            i8 = 16;
                        } else {
                            i8 = 0;
                        }
                        this.C = i59 | i8;
                        if (z5 && (i47 < 0 || (i9 = this.G) > i48 || i9 < i47)) {
                            i47 = this.G;
                            i48 = i47;
                        }
                        this.Z.i = i47;
                        if (i48 == -1) {
                            while (this.Z.a() && b(i48) == null) {
                            }
                        }
                    }
                    while (true) {
                        J();
                        c.m.n.d dVar10 = this.Z;
                        i10 = dVar10.f;
                        int i60 = dVar10.g;
                        i11 = -i7;
                        i12 = -i4;
                        viewB = b(this.G);
                        if (viewB != null && z5) {
                            a(viewB, false, i11, i12);
                        }
                        if (viewB == null && zHasFocus && !viewB.hasFocus()) {
                            viewB.requestFocus();
                        } else if (!zHasFocus && !this.t.hasFocus()) {
                            if (viewB == null && viewB.hasFocusable()) {
                                this.t.focusableViewAvailable(viewB);
                                break;
                            }
                            iD = d();
                            for (i13 = 0; i13 < iD; i13++) {
                                viewB = c(i13);
                                if (viewB == null && viewB.hasFocusable()) {
                                    this.t.focusableViewAvailable(viewB);
                                    break;
                                }
                            }
                            if (z5 && viewB != null && viewB.hasFocus()) {
                                a(viewB, false, i11, i12);
                            }
                        }
                        v();
                        D();
                        dVar2 = this.Z;
                        if (dVar2.f != i10 && dVar2.g == i60) {
                            break;
                        }
                        i5 = i5;
                        i6 = i6;
                        view = view;
                    }
                    F();
                    E();
                    if (a0Var.k && (size = (list = this.B.f380d).size()) != 0) {
                        iArr = this.A;
                        if (iArr != null || size > iArr.length) {
                            iArr2 = this.A;
                            if (iArr2 == null) {
                                length = 16;
                            } else {
                                length = iArr2.length;
                            }
                            while (length < size) {
                                length <<= 1;
                            }
                            this.A = new int[length];
                        }
                        i19 = 0;
                        for (i18 = 0; i18 < size; i18++) {
                            iC = list.get(i18).c();
                            if (iC >= 0) {
                                this.A[i19] = iC;
                                i19++;
                            }
                        }
                        if (i19 > 0) {
                            Arrays.sort(this.A, 0, i19);
                            dVar3 = this.Z;
                            iArr3 = this.A;
                            sparseIntArray = this.z;
                            i20 = dVar3.g;
                            if (i20 >= 0) {
                                iBinarySearch = Arrays.binarySearch(iArr3, 0, i19, i20);
                            } else {
                                iBinarySearch = 0;
                            }
                            if (iBinarySearch < 0) {
                                if (dVar3.f1284c) {
                                    iB = (((b) dVar3.f1283b).a(i20) - ((b) dVar3.f1283b).b(i20)) - dVar3.f1285d;
                                } else {
                                    iB = dVar3.f1285d + ((b) dVar3.f1283b).b(i20) + ((b) dVar3.f1283b).a(i20);
                                }
                                i26 = iB;
                                for (i25 = (-iBinarySearch) - 1; i25 < i19; i25++) {
                                    int i61 = iArr3[i25];
                                    i27 = sparseIntArray.get(i61);
                                    if (i27 < 0) {
                                        i28 = 0;
                                    } else {
                                        i28 = i27;
                                    }
                                    iA3 = ((b) dVar3.f1283b).a(i61, true, dVar3.a, true);
                                    ((b) dVar3.f1283b).a(dVar3.a[0], i61, iA3, i28, i26);
                                    if (dVar3.f1284c) {
                                        i26 = (i26 - iA3) - dVar3.f1285d;
                                    } else {
                                        i26 = i26 + iA3 + dVar3.f1285d;
                                    }
                                }
                            }
                            i21 = dVar3.f;
                            if (i21 >= 0) {
                                iBinarySearch2 = Arrays.binarySearch(iArr3, 0, i19, i21);
                            } else {
                                iBinarySearch2 = 0;
                            }
                            if (iBinarySearch2 < 0) {
                                iA = ((b) dVar3.f1283b).a(i21);
                                for (i22 = (-iBinarySearch2) - 2; i22 >= 0; i22--) {
                                    int i62 = iArr3[i22];
                                    i23 = sparseIntArray.get(i62);
                                    if (i23 < 0) {
                                        i24 = 0;
                                    } else {
                                        i24 = i23;
                                    }
                                    iA2 = ((b) dVar3.f1283b).a(i62, false, dVar3.a, true);
                                    if (dVar3.f1284c) {
                                        iA = iA + dVar3.f1285d + iA2;
                                    } else {
                                        iA = (iA - dVar3.f1285d) - iA2;
                                    }
                                    ((b) dVar3.f1283b).a(dVar3.a[0], i62, iA2, i24, iA);
                                }
                            }
                        }
                        this.z.clear();
                    }
                    i14 = this.C;
                    if ((i14 & 1024) != 0) {
                        this.C = i14 & (-1025);
                    } else {
                        I();
                    }
                    if (((this.C & 4) == 0 && ((i17 = this.G) != i5 || this.H != i6 || b(i17) != view || (this.C & 8) != 0)) || (this.C & 20) == 16) {
                        w();
                    }
                    x();
                    i15 = this.C;
                    if ((i15 & 64) != 0) {
                        if (this.u == 1) {
                            i16 = -this.r;
                            if (d() > 0 && (left = c(0).getTop()) < 0) {
                                i16 += left;
                            }
                        } else if ((i15 & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                            i16 = this.q;
                            if (d() > 0 && (right = c(0).getRight()) > i16) {
                                i16 = right;
                            }
                        } else {
                            i16 = -this.q;
                            if (d() > 0 && (left = c(0).getLeft()) < 0) {
                                i16 += left;
                            }
                        }
                        n(i16);
                    }
                    this.C &= -4;
                    C();
                }
                this.G = iA4 - 1;
            }
            this.H = 0;
            if (this.w.f) {
                int i510 = this.C & (-257);
                this.C = i510;
                dVar = this.Z;
                if (dVar != null) {
                    i3 = this.X;
                    if (i3 == 1) {
                        tVar = new t();
                    } else {
                        w wVar3 = new w();
                        wVar3.f(i3);
                        tVar = wVar3;
                    }
                    this.Z = tVar;
                    tVar.f1283b = this.j0;
                    if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tVar.f1284c = z;
                } else {
                    i3 = this.X;
                    if (i3 == 1) {
                        tVar = new t();
                    } else {
                        w wVar4 = new w();
                        wVar4.f(i3);
                        tVar = wVar4;
                    }
                    this.Z = tVar;
                    tVar.f1283b = this.j0;
                    if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tVar.f1284c = z;
                }
                a0 a0Var4 = this.b0;
                a0.a aVar7 = a0Var4.f1265d;
                aVar7.f1267b = RecyclerView.UNDEFINED_DURATION;
                aVar7.a = Integer.MAX_VALUE;
                a0.a aVar8 = a0Var4.f1264c;
                aVar8.i = this.q;
                a0Var4.f1263b.i = this.r;
                int iK3 = k();
                int iL4 = l();
                aVar8.j = iK3;
                aVar8.k = iL4;
                a0.a aVar9 = this.b0.f1263b;
                int iM4 = m();
                int iJ3 = j();
                aVar9.j = iM4;
                aVar9.k = iJ3;
                this.d0 = this.b0.f1265d.i;
                this.N = 0;
                K();
                this.Z.f1285d = this.U;
                a(this.B);
                c.m.n.d dVar11 = this.Z;
                dVar11.g = -1;
                dVar11.f = -1;
                a0.a aVar10 = this.b0.f1265d;
                aVar10.f1267b = RecyclerView.UNDEFINED_DURATION;
                aVar10.f1269d = RecyclerView.UNDEFINED_DURATION;
                aVar10.a = Integer.MAX_VALUE;
                aVar10.f1268c = Integer.MAX_VALUE;
                z2 = false;
            } else {
                int i511 = this.C & (-257);
                this.C = i511;
                dVar = this.Z;
                if (dVar != null) {
                    i3 = this.X;
                    if (i3 == 1) {
                        tVar = new t();
                    } else {
                        w wVar5 = new w();
                        wVar5.f(i3);
                        tVar = wVar5;
                    }
                    this.Z = tVar;
                    tVar.f1283b = this.j0;
                    if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tVar.f1284c = z;
                } else {
                    i3 = this.X;
                    if (i3 == 1) {
                        tVar = new t();
                    } else {
                        w wVar6 = new w();
                        wVar6.f(i3);
                        tVar = wVar6;
                    }
                    this.Z = tVar;
                    tVar.f1283b = this.j0;
                    if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tVar.f1284c = z;
                }
                a0 a0Var5 = this.b0;
                a0.a aVar11 = a0Var5.f1265d;
                aVar11.f1267b = RecyclerView.UNDEFINED_DURATION;
                aVar11.a = Integer.MAX_VALUE;
                a0.a aVar12 = a0Var5.f1264c;
                aVar12.i = this.q;
                a0Var5.f1263b.i = this.r;
                int iK4 = k();
                int iL5 = l();
                aVar12.j = iK4;
                aVar12.k = iL5;
                a0.a aVar13 = this.b0.f1263b;
                int iM5 = m();
                int iJ4 = j();
                aVar13.j = iM5;
                aVar13.k = iJ4;
                this.d0 = this.b0.f1265d.i;
                this.N = 0;
                K();
                this.Z.f1285d = this.U;
                a(this.B);
                c.m.n.d dVar12 = this.Z;
                dVar12.g = -1;
                dVar12.f = -1;
                a0.a aVar14 = this.b0.f1265d;
                aVar14.f1267b = RecyclerView.UNDEFINED_DURATION;
                aVar14.f1269d = RecyclerView.UNDEFINED_DURATION;
                aVar14.a = Integer.MAX_VALUE;
                aVar14.f1268c = Integer.MAX_VALUE;
                z2 = false;
            }
            if (!z2) {
                i4 = i51;
                view = viewB2;
                i5 = i45;
                i6 = i46;
                i7 = i50;
                int i512 = this.C & (-5);
                this.C = i512;
                int i513 = i512 & (-17);
                if (zHasFocus) {
                    i8 = 16;
                } else {
                    i8 = 0;
                }
                this.C = i513 | i8;
                if (z5) {
                    i47 = this.G;
                    i48 = i47;
                }
                this.Z.i = i47;
                if (i48 == -1) {
                    break;
                } else {
                    while (this.Z.a()) {
                    }
                }
            } else {
                this.C |= 4;
                this.Z.i = this.G;
                iD2 = d();
                int i514 = this.Z.f;
                this.C &= -9;
                i29 = i514;
                i30 = 0;
                while (true) {
                    if (i30 < iD2) {
                        i31 = i29;
                        i32 = iD2;
                        i4 = i51;
                        view = viewB2;
                        i5 = i45;
                        i6 = i46;
                        i33 = i30;
                        i7 = i50;
                        z3 = false;
                        break;
                    }
                    viewC = c(i30);
                    if (i29 != l(viewC)) {
                        int iL6 = (l(aVarC.a) + this.b0.f1266e.j) - this.N;
                        int iT2 = t(viewC);
                        view = viewB2;
                        iU = u(viewC);
                        i32 = iD2;
                        if (((d) viewC.getLayoutParams()).a.n()) {
                            this.C |= 8;
                            a(this.B, this.a.b(viewC), viewC);
                            viewC = this.B.a(i29, false, RecyclerView.FOREVER_NS).a;
                            a(viewC, i30, false);
                        }
                        view2 = viewC;
                        v(view2);
                        if (this.u == 0) {
                            iM = n(view2);
                        } else {
                            iM = m(view2);
                        }
                        i36 = iM;
                        int i515 = iT2 + i36;
                        int i516 = aVarC.a;
                        i6 = i46;
                        i33 = i30;
                        i31 = i29;
                        i4 = i51;
                        i5 = i45;
                        i7 = i50;
                        a(i516, view2, iT2, i515, iL6);
                        if (iU == i36) {
                            z3 = true;
                            break;
                        }
                        i30 = i33 + 1;
                        i29 = i31 + 1;
                        i51 = i4;
                        i50 = i7;
                        viewB2 = view;
                        i45 = i5;
                        iD2 = i32;
                        i46 = i6;
                    }
                    i31 = i29;
                    i32 = iD2;
                    i4 = i51;
                    view = viewB2;
                    i5 = i45;
                    i6 = i46;
                    i33 = i30;
                    i7 = i50;
                    z3 = true;
                    break;
                    if (z3) {
                        int i517 = this.Z.g;
                        while (i34 >= i33) {
                            a(c(i34), this.B);
                        }
                        this.Z.e(i31);
                        if ((this.C & 65536) != 0) {
                            v();
                            i35 = this.G;
                            if (i35 >= 0) {
                                while (true) {
                                    dVar4 = this.Z;
                                    if (dVar4.g < this.G) {
                                        break;
                                        break;
                                    }
                                    dVar4.a();
                                }
                            }
                        } else {
                            while (this.Z.a()) {
                            }
                        }
                    }
                    J();
                    K();
                }
            }
            while (true) {
                J();
                c.m.n.d dVar13 = this.Z;
                i10 = dVar13.f;
                int i63 = dVar13.g;
                i11 = -i7;
                i12 = -i4;
                viewB = b(this.G);
                if (viewB != null) {
                    a(viewB, false, i11, i12);
                }
                if (viewB == null) {
                    if (!zHasFocus) {
                        if (viewB == null) {
                            iD = d();
                            while (i13 < iD) {
                                viewB = c(i13);
                                if (viewB == null) {
                                }
                            }
                        } else {
                            iD = d();
                            while (i13 < iD) {
                                viewB = c(i13);
                                if (viewB == null) {
                                }
                            }
                        }
                        if (z5) {
                            a(viewB, false, i11, i12);
                        }
                    }
                } else if (!zHasFocus) {
                    if (viewB == null) {
                        iD = d();
                        while (i13 < iD) {
                            viewB = c(i13);
                            if (viewB == null) {
                            }
                        }
                    } else {
                        iD = d();
                        while (i13 < iD) {
                            viewB = c(i13);
                            if (viewB == null) {
                            }
                        }
                    }
                    if (z5) {
                        a(viewB, false, i11, i12);
                    }
                }
                v();
                D();
                dVar2 = this.Z;
                if (dVar2.f != i10) {
                }
                i5 = i5;
                i6 = i6;
                view = view;
            }
            F();
            E();
            if (a0Var.k) {
                iArr = this.A;
                if (iArr != null) {
                    iArr2 = this.A;
                    if (iArr2 == null) {
                        length = 16;
                    } else {
                        length = iArr2.length;
                    }
                    while (length < size) {
                        length <<= 1;
                    }
                    this.A = new int[length];
                } else {
                    iArr2 = this.A;
                    if (iArr2 == null) {
                        length = 16;
                    } else {
                        length = iArr2.length;
                    }
                    while (length < size) {
                        length <<= 1;
                    }
                    this.A = new int[length];
                }
                i19 = 0;
                while (i18 < size) {
                    iC = list.get(i18).c();
                    if (iC >= 0) {
                        this.A[i19] = iC;
                        i19++;
                    }
                }
                if (i19 > 0) {
                    Arrays.sort(this.A, 0, i19);
                    dVar3 = this.Z;
                    iArr3 = this.A;
                    sparseIntArray = this.z;
                    i20 = dVar3.g;
                    if (i20 >= 0) {
                        iBinarySearch = Arrays.binarySearch(iArr3, 0, i19, i20);
                    } else {
                        iBinarySearch = 0;
                    }
                    if (iBinarySearch < 0) {
                        if (dVar3.f1284c) {
                            iB = (((b) dVar3.f1283b).a(i20) - ((b) dVar3.f1283b).b(i20)) - dVar3.f1285d;
                        } else {
                            iB = dVar3.f1285d + ((b) dVar3.f1283b).b(i20) + ((b) dVar3.f1283b).a(i20);
                        }
                        i26 = iB;
                        while (i25 < i19) {
                            int i64 = iArr3[i25];
                            i27 = sparseIntArray.get(i64);
                            if (i27 < 0) {
                                i28 = 0;
                            } else {
                                i28 = i27;
                            }
                            iA3 = ((b) dVar3.f1283b).a(i64, true, dVar3.a, true);
                            ((b) dVar3.f1283b).a(dVar3.a[0], i64, iA3, i28, i26);
                            if (dVar3.f1284c) {
                                i26 = (i26 - iA3) - dVar3.f1285d;
                            } else {
                                i26 = i26 + iA3 + dVar3.f1285d;
                            }
                        }
                    }
                    i21 = dVar3.f;
                    if (i21 >= 0) {
                        iBinarySearch2 = Arrays.binarySearch(iArr3, 0, i19, i21);
                    } else {
                        iBinarySearch2 = 0;
                    }
                    if (iBinarySearch2 < 0) {
                        iA = ((b) dVar3.f1283b).a(i21);
                        while (i22 >= 0) {
                            int i65 = iArr3[i22];
                            i23 = sparseIntArray.get(i65);
                            if (i23 < 0) {
                                i24 = 0;
                            } else {
                                i24 = i23;
                            }
                            iA2 = ((b) dVar3.f1283b).a(i65, false, dVar3.a, true);
                            if (dVar3.f1284c) {
                                iA = iA + dVar3.f1285d + iA2;
                            } else {
                                iA = (iA - dVar3.f1285d) - iA2;
                            }
                            ((b) dVar3.f1283b).a(dVar3.a[0], i65, iA2, i24, iA);
                        }
                    }
                }
                this.z.clear();
            }
            i14 = this.C;
            if ((i14 & 1024) != 0) {
                this.C = i14 & (-1025);
            } else {
                I();
            }
            if ((this.C & 4) == 0) {
                w();
            } else {
                w();
            }
            x();
            i15 = this.C;
            if ((i15 & 64) != 0) {
                if (this.u == 1) {
                    i16 = -this.r;
                    if (d() > 0) {
                        i16 += left;
                    }
                } else if ((i15 & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    i16 = this.q;
                    if (d() > 0) {
                        i16 = right;
                    }
                } else {
                    i16 = -this.q;
                    if (d() > 0) {
                        i16 += left;
                    }
                }
                n(i16);
            }
            this.C &= -4;
            C();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c(RecyclerView recyclerView, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            z zVar = this.g0;
            c.e.h<String, SparseArray<Parcelable>> hVar = zVar.f1316c;
            if (hVar != null && hVar.b() != 0) {
                zVar.f1316c.b(Integer.toString(i));
            }
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int d(View view) {
        return super.d(view) - ((d) view.getLayoutParams()).h;
    }

    public final void d(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.B != null || this.w != null) {
            Log.e("GridLayoutManager", "Recycler information was not released, bug!");
        }
        this.B = vVar;
        this.w = a0Var;
        this.x = 0;
        this.y = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int e(View view) {
        return super.e(view) + ((d) view.getLayoutParams()).f1288e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(RecyclerView.a0 a0Var) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int h(View view) {
        return super.h(view) - ((d) view.getLayoutParams()).g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(int i) {
        b(i, 0, false, 0);
    }

    public final int i(int i) {
        return l(c(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int i(View view) {
        return super.i(view) + ((d) view.getLayoutParams()).f;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0023 A[RETURN, SYNTHETIC] */
    public final int j(int i) {
        int i2 = this.u;
        if (i2 == 0) {
            if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            return 17;
                        }
                        return 3;
                    }
                    if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        return 0;
                    }
                }
                return 2;
            }
            if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) == 0) {
                return 0;
            }
            return 1;
        }
        if (i2 == 1) {
            if (i == 17) {
                if ((this.C & 524288) == 0) {
                    return 2;
                }
                return 3;
            }
            if (i == 33) {
                return 0;
            }
            if (i == 66) {
                if ((this.C & 524288) == 0) {
                    return 3;
                }
                return 2;
            }
            if (i == 130) {
                return 1;
            }
        }
        return 17;
    }

    public final int k(int i) {
        int i2 = this.P;
        if (i2 != 0) {
            return i2;
        }
        int[] iArr = this.Q;
        if (iArr == null) {
            return 0;
        }
        return iArr[i];
    }

    public boolean k(View view) {
        return view.getVisibility() == 0 && (!n() || view.hasFocusable());
    }

    public int l(int i) {
        int iK = 0;
        if ((this.C & 524288) != 0) {
            for (int i2 = this.X - 1; i2 > i; i2--) {
                iK += k(i2) + this.V;
            }
            return iK;
        }
        int iK2 = 0;
        while (iK < i) {
            iK2 += k(iK) + this.V;
            iK++;
        }
        return iK2;
    }

    public final int l(View view) {
        d dVar;
        if (view == null || (dVar = (d) view.getLayoutParams()) == null || dVar.d()) {
            return -1;
        }
        return dVar.a();
    }

    public int m(View view) {
        d dVar = (d) view.getLayoutParams();
        return f(view) + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
    }

    public boolean m(int i) {
        RecyclerView.d0 d0VarFindViewHolderForAdapterPosition = this.t.findViewHolderForAdapterPosition(i);
        return d0VarFindViewHolderForAdapterPosition != null && d0VarFindViewHolderForAdapterPosition.a.getLeft() >= 0 && d0VarFindViewHolderForAdapterPosition.a.getRight() <= this.t.getWidth() && d0VarFindViewHolderForAdapterPosition.a.getTop() >= 0 && d0VarFindViewHolderForAdapterPosition.a.getBottom() <= this.t.getHeight();
    }

    public final int n(int i) {
        int i2;
        int i3 = this.C;
        if ((i3 & 64) == 0 && (i3 & 3) != 1 && (i <= 0 ? !(i >= 0 || this.b0.f1265d.d() || i >= (i2 = this.b0.f1265d.f1269d)) : !(this.b0.f1265d.c() || i <= (i2 = this.b0.f1265d.f1268c)))) {
            i = i2;
        }
        if (i == 0) {
            return 0;
        }
        int i4 = -i;
        int iD = d();
        if (this.u == 1) {
            for (int i5 = 0; i5 < iD; i5++) {
                c(i5).offsetTopAndBottom(i4);
            }
        } else {
            for (int i6 = 0; i6 < iD; i6++) {
                c(i6).offsetLeftAndRight(i4);
            }
        }
        if ((this.C & 3) == 1) {
            J();
            return i;
        }
        int iD2 = d();
        if ((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) == 0 ? i >= 0 : i <= 0) {
            v();
        } else {
            D();
        }
        boolean z = d() > iD2;
        int iD3 = d();
        if ((262144 & this.C) == 0 ? i >= 0 : i <= 0) {
            F();
        } else {
            E();
        }
        if (z | (d() < iD3)) {
            I();
        }
        this.t.invalidate();
        J();
        return i;
    }

    public int n(View view) {
        d dVar = (d) view.getLayoutParams();
        return g(view) + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
    }

    public final int o(int i) {
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = -i;
        int iD = d();
        if (this.u == 0) {
            while (i2 < iD) {
                c(i2).offsetTopAndBottom(i3);
                i2++;
            }
        } else {
            while (i2 < iD) {
                c(i2).offsetLeftAndRight(i3);
                i2++;
            }
        }
        this.N += i;
        K();
        this.t.invalidate();
        return i;
    }

    public final int o(View view) {
        return this.b0.f1266e.a(this.u == 0 ? r(view) : q(view));
    }

    public final int p(View view) {
        return this.u == 0 ? q(view) : r(view);
    }

    public void p(int i) {
        a0.a aVar;
        if (i == 0 || i == 1) {
            this.u = i;
            this.v = c.s.d.t.a(this, i);
            a0 a0Var = this.b0;
            a0Var.a = i;
            if (i == 0) {
                a0Var.f1265d = a0Var.f1264c;
                aVar = a0Var.f1263b;
            } else {
                a0Var.f1265d = a0Var.f1263b;
                aVar = a0Var.f1264c;
            }
            a0Var.f1266e = aVar;
            i iVar = this.c0;
            iVar.a = i;
            iVar.f1293d = i == 0 ? iVar.f1292c : iVar.f1291b;
            this.C |= 256;
        }
    }

    public final int q(View view) {
        d dVar = (d) view.getLayoutParams();
        if (dVar != null) {
            return view.getLeft() + dVar.f1288e + dVar.i;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable q() {
        Bundle bundle;
        f fVar = new f();
        fVar.f1289b = this.G;
        z zVar = this.g0;
        c.e.h<String, SparseArray<Parcelable>> hVar = zVar.f1316c;
        if (hVar == null || hVar.b() == 0) {
            bundle = null;
        } else {
            Map<String, SparseArray<Parcelable>> mapC = zVar.f1316c.c();
            bundle = new Bundle();
            for (Map.Entry entry : ((LinkedHashMap) mapC).entrySet()) {
                bundle.putSparseParcelableArray((String) entry.getKey(), (SparseArray) entry.getValue());
            }
        }
        int iD = d();
        for (int i = 0; i < iD; i++) {
            View viewC = c(i);
            int iL = l(viewC);
            if (iL != -1 && this.g0.a != 0) {
                String string = Integer.toString(iL);
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                viewC.saveHierarchyState(sparseArray);
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray(string, sparseArray);
            }
        }
        fVar.f1290c = bundle;
        return fVar;
    }

    public void q(int i) {
        if (i < 0 && i != -2) {
            throw new IllegalArgumentException(d.a.a.a.a.a("Invalid row height: ", i));
        }
        this.O = i;
    }

    public final int r(View view) {
        d dVar = (d) view.getLayoutParams();
        if (dVar != null) {
            return view.getTop() + dVar.f + dVar.j;
        }
        throw null;
    }

    public int s(View view) {
        return this.v.a(view);
    }

    public int t(View view) {
        return this.v.d(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean t() {
        return true;
    }

    public int u(View view) {
        b(view, k0);
        return this.u == 0 ? k0.width() : k0.height();
    }

    public final boolean u() {
        return this.Z.a();
    }

    public final void v() {
        this.Z.a((this.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) != 0 ? (-this.e0) - this.y : this.d0 + this.e0 + this.y, false);
    }

    public void v(View view) {
        int childMeasureSpec;
        int childMeasureSpec2;
        d dVar = (d) view.getLayoutParams();
        a(view, k0);
        int i = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
        Rect rect = k0;
        int i2 = i + rect.left + rect.right;
        int i3 = ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin + rect.top + rect.bottom;
        int iMakeMeasureSpec = this.O == -2 ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(this.P, 1073741824);
        int i4 = this.u;
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        if (i4 == 0) {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, i2, ((ViewGroup.MarginLayoutParams) dVar).width);
            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i3, ((ViewGroup.MarginLayoutParams) dVar).height);
        } else {
            int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, i3, ((ViewGroup.MarginLayoutParams) dVar).height);
            childMeasureSpec = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i2, ((ViewGroup.MarginLayoutParams) dVar).width);
            childMeasureSpec2 = childMeasureSpec3;
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void w() {
        if (this.D == null) {
            ArrayList<o> arrayList = this.E;
            if (!(arrayList != null && arrayList.size() > 0)) {
                return;
            }
        }
        int i = this.G;
        View viewB = i == -1 ? null : b(i);
        if (viewB != null) {
            RecyclerView.d0 childViewHolder = this.t.getChildViewHolder(viewB);
            n nVar = this.D;
            if (nVar != null) {
                nVar.a(this.t, viewB, this.G, childViewHolder == null ? -1L : childViewHolder.f357e);
            }
            a(this.t, childViewHolder, this.G, this.H);
        } else {
            n nVar2 = this.D;
            if (nVar2 != null) {
                nVar2.a(this.t, null, -1, -1L);
            }
            a(this.t, (RecyclerView.d0) null, -1, 0);
        }
        if ((this.C & 3) == 1 || this.t.isLayoutRequested()) {
            return;
        }
        int iD = d();
        for (int i2 = 0; i2 < iD; i2++) {
            if (c(i2).isLayoutRequested()) {
                c.h.l.p.a(this.t, this.i0);
                return;
            }
        }
    }

    public final void w(View view) {
        d dVar = (d) view.getLayoutParams();
        j jVar = dVar.l;
        if (jVar == null) {
            i.a aVar = this.c0.f1292c;
            dVar.i = k.a(view, aVar, aVar.f);
        } else {
            int i = this.u;
            j.a[] aVarArr = jVar.a;
            int[] iArr = dVar.k;
            if (iArr == null || iArr.length != aVarArr.length) {
                dVar.k = new int[aVarArr.length];
            }
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                dVar.k[i2] = k.a(view, aVarArr[i2], i);
            }
            int[] iArr2 = dVar.k;
            if (i == 0) {
                dVar.i = iArr2[0];
            } else {
                dVar.j = iArr2[0];
            }
            if (this.u != 0) {
                i.a aVar2 = this.c0.f1292c;
                dVar.i = k.a(view, aVar2, aVar2.f);
                return;
            }
        }
        i.a aVar3 = this.c0.f1291b;
        dVar.j = k.a(view, aVar3, aVar3.f);
    }

    public void x() {
        ArrayList<o> arrayList = this.E;
        if (arrayList != null && arrayList.size() > 0) {
            int i = this.G;
            View viewB = i == -1 ? null : b(i);
            if (viewB != null) {
                b(this.t, this.t.getChildViewHolder(viewB), this.G, this.H);
                return;
            }
            n nVar = this.D;
            if (nVar != null) {
                nVar.a(this.t, null, -1, -1L);
            }
            b(this.t, (RecyclerView.d0) null, -1, 0);
        }
    }

    public final int y() {
        int i = (this.C & 524288) != 0 ? 0 : this.X - 1;
        return k(i) + l(i);
    }

    public boolean z() {
        return f() == 0 || this.t.findViewHolderForAdapterPosition(0) != null;
    }
}
