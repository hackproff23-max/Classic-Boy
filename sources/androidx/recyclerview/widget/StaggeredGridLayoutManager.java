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
import c.s.d.n;
import c.s.d.o;
import c.s.d.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public BitSet B;
    public boolean G;
    public boolean H;
    public e I;
    public int J;
    public int[] O;
    public int s;
    public f[] t;
    public t u;
    public t v;
    public int w;
    public int x;
    public final n y;
    public boolean z;
    public boolean A = false;
    public int C = -1;
    public int D = RecyclerView.UNDEFINED_DURATION;
    public d E = new d();
    public int F = 2;
    public final Rect K = new Rect();
    public final b L = new b();
    public boolean M = false;
    public boolean N = true;
    public final Runnable P = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.u();
        }
    }

    public class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f395e;
        public int[] f;

        public b() {
            b();
        }

        public void a() {
            this.f392b = this.f393c ? StaggeredGridLayoutManager.this.u.b() : StaggeredGridLayoutManager.this.u.f();
        }

        public void b() {
            this.a = -1;
            this.f392b = RecyclerView.UNDEFINED_DURATION;
            this.f393c = false;
            this.f394d = false;
            this.f395e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f396e;
        public boolean f;

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {
        public int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f397b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0005a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f398b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f399c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f400d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f401e;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0005a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public a[] newArray(int i) {
                    return new a[i];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f398b = parcel.readInt();
                this.f399c = parcel.readInt();
                this.f401e = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f400d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder sbA = d.a.a.a.a.a("FullSpanItem{mPosition=");
                sbA.append(this.f398b);
                sbA.append(", mGapDir=");
                sbA.append(this.f399c);
                sbA.append(", mHasUnwantedGapAfter=");
                sbA.append(this.f401e);
                sbA.append(", mGapPerSpan=");
                sbA.append(Arrays.toString(this.f400d));
                sbA.append('}');
                return sbA.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f398b);
                parcel.writeInt(this.f399c);
                parcel.writeInt(this.f401e ? 1 : 0);
                int[] iArr = this.f400d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f400d);
                }
            }
        }

        public a a(int i, int i2, int i3, boolean z) {
            List<a> list = this.f397b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.f397b.get(i4);
                int i5 = aVar.f398b;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || aVar.f399c == i3 || (z && aVar.f401e))) {
                    return aVar;
                }
            }
            return null;
        }

        public void a() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f397b = null;
        }

        public void a(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public void a(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            List<a> list = this.f397b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f397b.get(size);
                int i4 = aVar.f398b;
                if (i4 >= i) {
                    aVar.f398b = i4 + i2;
                }
            }
        }

        public void a(a aVar) {
            if (this.f397b == null) {
                this.f397b = new ArrayList();
            }
            int size = this.f397b.size();
            for (int i = 0; i < size; i++) {
                a aVar2 = this.f397b.get(i);
                if (aVar2.f398b == aVar.f398b) {
                    this.f397b.remove(i);
                }
                if (aVar2.f398b >= aVar.f398b) {
                    this.f397b.add(i, aVar);
                    return;
                }
            }
            this.f397b.add(aVar);
        }

        public int b(int i) {
            List<a> list = this.f397b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f397b.get(size).f398b >= i) {
                        this.f397b.remove(size);
                    }
                }
            }
            return d(i);
        }

        public void b(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            List<a> list = this.f397b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f397b.get(size);
                int i4 = aVar.f398b;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f397b.remove(size);
                    } else {
                        aVar.f398b = i4 - i2;
                    }
                }
            }
        }

        public a c(int i) {
            List<a> list = this.f397b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f397b.get(size);
                if (aVar.f398b == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        public int d(int i) {
            int i2;
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            if (this.f397b != null) {
                a aVarC = c(i);
                if (aVarC != null) {
                    this.f397b.remove(aVarC);
                }
                int size = this.f397b.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i3 = -1;
                        break;
                    }
                    if (this.f397b.get(i3).f398b >= i) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1) {
                    a aVar = this.f397b.get(i3);
                    this.f397b.remove(i3);
                    i2 = aVar.f398b;
                } else {
                    i2 = -1;
                }
            } else {
                i2 = -1;
            }
            if (i2 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int i4 = i2 + 1;
            Arrays.fill(this.a, i, i4, -1);
            return i4;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f405e;
        public int f;
        public int[] g;
        public List<d.a> h;
        public boolean i;
        public boolean j;
        public boolean k;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f402b = parcel.readInt();
            this.f403c = parcel.readInt();
            int i = parcel.readInt();
            this.f404d = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f405e = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f404d = eVar.f404d;
            this.f402b = eVar.f402b;
            this.f403c = eVar.f403c;
            this.f405e = eVar.f405e;
            this.f = eVar.f;
            this.g = eVar.g;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.h = eVar.h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f402b);
            parcel.writeInt(this.f403c);
            parcel.writeInt(this.f404d);
            if (this.f404d > 0) {
                parcel.writeIntArray(this.f405e);
            }
            parcel.writeInt(this.f);
            if (this.f > 0) {
                parcel.writeIntArray(this.g);
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeList(this.h);
        }
    }

    public class f {
        public ArrayList<View> a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f406b = RecyclerView.UNDEFINED_DURATION;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f407c = RecyclerView.UNDEFINED_DURATION;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f408d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f409e;

        public f(int i) {
            this.f409e = i;
        }

        public int a(int i) {
            int i2 = this.f407c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            a();
            return this.f407c;
        }

        public int a(int i, int i2, boolean z) {
            int iF = StaggeredGridLayoutManager.this.u.f();
            int iB = StaggeredGridLayoutManager.this.u.b();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.a.get(i);
                int iD = StaggeredGridLayoutManager.this.u.d(view);
                int iA = StaggeredGridLayoutManager.this.u.a(view);
                boolean z2 = false;
                boolean z3 = !z ? iD >= iB : iD > iB;
                if (!z ? iA > iF : iA >= iF) {
                    z2 = true;
                }
                if (z3 && z2 && (iD < iF || iA > iB)) {
                    return StaggeredGridLayoutManager.this.j(view);
                }
                i += i3;
            }
            return -1;
        }

        public View a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.a.size() - 1;
                while (size >= 0) {
                    View view2 = this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.z && staggeredGridLayoutManager.j(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.z && staggeredGridLayoutManager2.j(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.z && staggeredGridLayoutManager3.j(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.z && staggeredGridLayoutManager4.j(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public void a() {
            d.a aVarC;
            ArrayList<View> arrayList = this.a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarB = b(view);
            this.f407c = StaggeredGridLayoutManager.this.u.a(view);
            if (cVarB.f && (aVarC = StaggeredGridLayoutManager.this.E.c(cVarB.b())) != null && aVarC.f399c == 1) {
                int i = this.f407c;
                int i2 = this.f409e;
                int[] iArr = aVarC.f400d;
                this.f407c = i + (iArr == null ? 0 : iArr[i2]);
            }
        }

        public void a(View view) {
            c cVarB = b(view);
            cVarB.f396e = this;
            this.a.add(view);
            this.f407c = RecyclerView.UNDEFINED_DURATION;
            if (this.a.size() == 1) {
                this.f406b = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarB.d() || cVarB.c()) {
                this.f408d = StaggeredGridLayoutManager.this.u.b(view) + this.f408d;
            }
        }

        public int b(int i) {
            int i2 = this.f406b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            b();
            return this.f406b;
        }

        public c b(View view) {
            return (c) view.getLayoutParams();
        }

        public void b() {
            d.a aVarC;
            View view = this.a.get(0);
            c cVarB = b(view);
            this.f406b = StaggeredGridLayoutManager.this.u.d(view);
            if (cVarB.f && (aVarC = StaggeredGridLayoutManager.this.E.c(cVarB.b())) != null && aVarC.f399c == -1) {
                int i = this.f406b;
                int i2 = this.f409e;
                int[] iArr = aVarC.f400d;
                this.f406b = i - (iArr != null ? iArr[i2] : 0);
            }
        }

        public void c() {
            this.a.clear();
            this.f406b = RecyclerView.UNDEFINED_DURATION;
            this.f407c = RecyclerView.UNDEFINED_DURATION;
            this.f408d = 0;
        }

        public void c(View view) {
            c cVarB = b(view);
            cVarB.f396e = this;
            this.a.add(0, view);
            this.f406b = RecyclerView.UNDEFINED_DURATION;
            if (this.a.size() == 1) {
                this.f407c = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarB.d() || cVarB.c()) {
                this.f408d = StaggeredGridLayoutManager.this.u.b(view) + this.f408d;
            }
        }

        public int d() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.z) {
                size = this.a.size() - 1;
                size2 = -1;
            } else {
                size = 0;
                size2 = this.a.size();
            }
            return a(size, size2, true);
        }

        public int e() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.z) {
                size = 0;
                size2 = this.a.size();
            } else {
                size = this.a.size() - 1;
                size2 = -1;
            }
            return a(size, size2, true);
        }

        public void f() {
            int size = this.a.size();
            View viewRemove = this.a.remove(size - 1);
            c cVarB = b(viewRemove);
            cVarB.f396e = null;
            if (cVarB.d() || cVarB.c()) {
                this.f408d -= StaggeredGridLayoutManager.this.u.b(viewRemove);
            }
            if (size == 1) {
                this.f406b = RecyclerView.UNDEFINED_DURATION;
            }
            this.f407c = RecyclerView.UNDEFINED_DURATION;
        }

        public void g() {
            View viewRemove = this.a.remove(0);
            c cVarB = b(viewRemove);
            cVarB.f396e = null;
            if (this.a.size() == 0) {
                this.f407c = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarB.d() || cVarB.c()) {
                this.f408d -= StaggeredGridLayoutManager.this.u.b(viewRemove);
            }
            this.f406b = RecyclerView.UNDEFINED_DURATION;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = -1;
        this.z = false;
        RecyclerView.o.d dVarA = RecyclerView.o.a(context, attributeSet, i, i2);
        int i3 = dVarA.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a((String) null);
        if (i3 != this.w) {
            this.w = i3;
            t tVar = this.u;
            this.u = this.v;
            this.v = tVar;
            r();
        }
        int i4 = dVarA.f368b;
        a((String) null);
        if (i4 != this.s) {
            this.E.a();
            r();
            this.s = i4;
            this.B = new BitSet(this.s);
            this.t = new f[this.s];
            for (int i5 = 0; i5 < this.s; i5++) {
                this.t[i5] = new f(i5);
            }
            r();
        }
        boolean z = dVarA.f369c;
        a((String) null);
        e eVar = this.I;
        if (eVar != null && eVar.i != z) {
            eVar.i = z;
        }
        this.z = z;
        r();
        this.y = new n();
        this.u = t.a(this, this.w);
        this.v = t.a(this, 1 - this.w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return c(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(RecyclerView.a0 a0Var) {
        return h(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int a(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.w == 1 ? this.s : super.a(vVar, a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01df  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3 A[LOOP:6: B:106:0x01ef->B:108:0x01f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0213  */
    /* JADX WARN: Code duplicated, block: B:143:0x027b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0282  */
    /* JADX WARN: Code duplicated, block: B:149:0x0286  */
    /* JADX WARN: Code duplicated, block: B:152:0x028c A[LOOP:2: B:150:0x0288->B:152:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0294  */
    /* JADX WARN: Code duplicated, block: B:154:0x029a  */
    /* JADX WARN: Code duplicated, block: B:156:0x029e  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a4 A[LOOP:3: B:157:0x02a0->B:159:0x02a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:177:0x0309  */
    /* JADX WARN: Code duplicated, block: B:178:0x0318  */
    /* JADX WARN: Code duplicated, block: B:181:0x0328  */
    /* JADX WARN: Code duplicated, block: B:182:0x0330  */
    /* JADX WARN: Code duplicated, block: B:185:0x0342  */
    /* JADX WARN: Code duplicated, block: B:191:0x035b  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b1 A[EDGE_INSN: B:209:0x02b1->B:161:0x02b1 BREAK  A[LOOP:2: B:150:0x0288->B:152:0x028c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x02b1 A[EDGE_INSN: B:210:0x02b1->B:161:0x02b1 BREAK  A[LOOP:3: B:157:0x02a0->B:159:0x02a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x017f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x0188  */
    /* JADX WARN: Code duplicated, block: B:89:0x0195  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a9 A[LOOP:1: B:92:0x01a5->B:94:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cc  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    public final int a(RecyclerView.v vVar, n nVar, RecyclerView.a0 a0Var) {
        f fVar;
        int iA;
        boolean z;
        int iA2;
        int iB;
        int i;
        int i2;
        d.a aVar;
        int i3;
        boolean z2;
        int i4;
        int iF;
        int iB2;
        int iB3;
        c cVar;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        int iA3;
        d.a aVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        char c2 = 0;
        ?? r10 = 1;
        this.B.set(0, this.s, true);
        int i10 = this.y.i ? nVar.f1434e == 1 ? Integer.MAX_VALUE : RecyclerView.UNDEFINED_DURATION : nVar.f1434e == 1 ? nVar.g + nVar.f1431b : nVar.f - nVar.f1431b;
        c(nVar.f1434e, i10);
        int iB4 = this.A ? this.u.b() : this.u.f();
        boolean z6 = false;
        while (true) {
            int i11 = nVar.f1432c;
            if (!(i11 >= 0 && i11 < a0Var.a()) || (!this.y.i && this.B.isEmpty())) {
                break;
            }
            View viewB = vVar.b(nVar.f1432c);
            nVar.f1432c += nVar.f1433d;
            c cVar2 = (c) viewB.getLayoutParams();
            int iB5 = cVar2.b();
            int[] iArr = this.E.a;
            int i12 = (iArr == null || iB5 >= iArr.length) ? -1 : iArr[iB5];
            boolean z7 = i12 == -1;
            if (z7) {
                if (cVar2.f) {
                    fVar = this.t[c2];
                } else {
                    if (l(nVar.f1434e)) {
                        i8 = this.s - r10;
                        i7 = -1;
                        i9 = -1;
                    } else {
                        i7 = this.s;
                        i8 = 0;
                        i9 = 1;
                    }
                    f fVar2 = null;
                    if (nVar.f1434e == r10) {
                        int iF2 = this.u.f();
                        int i13 = Integer.MAX_VALUE;
                        while (i8 != i7) {
                            f fVar3 = this.t[i8];
                            int iA4 = fVar3.a(iF2);
                            if (iA4 < i13) {
                                fVar2 = fVar3;
                                i13 = iA4;
                            }
                            i8 += i9;
                        }
                    } else {
                        int iB6 = this.u.b();
                        int i14 = RecyclerView.UNDEFINED_DURATION;
                        while (i8 != i7) {
                            f fVar4 = this.t[i8];
                            int iB7 = fVar4.b(iB6);
                            if (iB7 > i14) {
                                fVar2 = fVar4;
                                i14 = iB7;
                            }
                            i8 += i9;
                        }
                    }
                    fVar = fVar2;
                }
                d dVar = this.E;
                dVar.a(iB5);
                dVar.a[iB5] = fVar.f409e;
            } else {
                fVar = this.t[i12];
            }
            f fVar5 = fVar;
            cVar2.f396e = fVar5;
            if (nVar.f1434e == r10) {
                a(viewB, -1, false);
            } else {
                a(viewB, 0, false);
            }
            if (cVar2.f) {
                if (this.w == r10) {
                    iA = this.J;
                } else {
                    a(viewB, RecyclerView.o.a(this.q, this.o, l() + k(), ((ViewGroup.MarginLayoutParams) cVar2).width, (boolean) r10), this.J, false);
                }
                if (nVar.f1434e == r10) {
                    if (cVar2.f) {
                        iA3 = j(iB4);
                    } else {
                        iA3 = fVar5.a(iB4);
                    }
                    int iB8 = this.u.b(viewB) + iA3;
                    if (z7 && cVar2.f) {
                        aVar2 = new d.a();
                        aVar2.f400d = new int[this.s];
                        for (i6 = 0; i6 < this.s; i6++) {
                            aVar2.f400d[i6] = iA3 - this.t[i6].a(iA3);
                        }
                        aVar2.f399c = -1;
                        aVar2.f398b = iB5;
                        this.E.a(aVar2);
                    }
                    i2 = iA3;
                    i = iB8;
                } else {
                    if (cVar2.f) {
                        iB = k(iB4);
                    } else {
                        iB = fVar5.b(iB4);
                    }
                    int iB9 = iB - this.u.b(viewB);
                    if (z7 && cVar2.f) {
                        aVar = new d.a();
                        aVar.f400d = new int[this.s];
                        for (i3 = 0; i3 < this.s; i3++) {
                            aVar.f400d[i3] = this.t[i3].b(iB) - iB;
                        }
                        aVar.f399c = 1;
                        aVar.f398b = iB5;
                        this.E.a(aVar);
                    }
                    i = iB;
                    i2 = iB9;
                }
                if (cVar2.f || nVar.f1433d != -1) {
                    z2 = true;
                } else {
                    z2 = true;
                    if (z7) {
                        this.M = true;
                    } else {
                        if (nVar.f1434e == 1) {
                            int iA5 = this.t[0].a(RecyclerView.UNDEFINED_DURATION);
                            int i15 = 1;
                            while (true) {
                                if (i15 >= this.s) {
                                    z2 = true;
                                    z5 = true;
                                    break;
                                }
                                if (this.t[i15].a(RecyclerView.UNDEFINED_DURATION) != iA5) {
                                    z2 = true;
                                    z5 = false;
                                    break;
                                }
                                i15++;
                            }
                            z4 = !z5;
                        } else {
                            int iB10 = this.t[0].b(RecyclerView.UNDEFINED_DURATION);
                            int i16 = 1;
                            while (true) {
                                if (i16 >= this.s) {
                                    z2 = true;
                                    z3 = true;
                                    break;
                                }
                                if (this.t[i16].b(RecyclerView.UNDEFINED_DURATION) != iB10) {
                                    z2 = true;
                                    z3 = false;
                                    break;
                                }
                                i16++;
                            }
                            z4 = z3 ^ z2;
                        }
                        if (z4) {
                            d.a aVarC = this.E.c(iB5);
                            if (aVarC != null) {
                                aVarC.f401e = z2;
                            }
                            this.M = z2;
                        }
                    }
                    if (nVar.f1434e == z2) {
                        if (cVar2.f) {
                            i5 = this.s;
                            while (true) {
                                i5--;
                                if (i5 >= 0) {
                                    break;
                                }
                                this.t[i5].a(viewB);
                            }
                        } else {
                            cVar2.f396e.a(viewB);
                        }
                    } else if (cVar2.f) {
                        i4 = this.s;
                        while (true) {
                            i4--;
                            if (i4 >= 0) {
                                break;
                            }
                            this.t[i4].c(viewB);
                        }
                    } else {
                        cVar2.f396e.c(viewB);
                    }
                    if (y() || this.w != 1) {
                        if (cVar2.f) {
                            iF = this.v.f();
                        } else {
                            iF = (fVar5.f409e * this.x) + this.v.f();
                        }
                        iB2 = iF;
                        iB3 = this.v.b(viewB) + iF;
                    } else {
                        int iB11 = cVar2.f ? this.v.b() : this.v.b() - (((this.s - 1) - fVar5.f409e) * this.x);
                        iB3 = iB11;
                        iB2 = iB11 - this.v.b(viewB);
                    }
                    if (this.w == 1) {
                        a(viewB, iB2, i2, iB3, i);
                        cVar = cVar2;
                    } else {
                        int i17 = i2;
                        int i18 = i;
                        cVar = cVar2;
                        a(viewB, i17, iB2, i18, iB3);
                    }
                    if (cVar.f) {
                        c(this.y.f1434e, i10);
                    } else {
                        a(fVar5, this.y.f1434e, i10);
                    }
                    a(vVar, this.y);
                    if (!this.y.h && viewB.hasFocusable()) {
                        if (cVar.f) {
                            this.B.clear();
                        } else {
                            this.B.set(fVar5.f409e, false);
                        }
                    }
                    z6 = true;
                    c2 = 0;
                    r10 = 1;
                }
                if (nVar.f1434e == z2) {
                    if (cVar2.f) {
                        i5 = this.s;
                        while (true) {
                            i5--;
                            if (i5 >= 0) {
                                break;
                                break;
                            }
                            this.t[i5].a(viewB);
                        }
                    } else {
                        cVar2.f396e.a(viewB);
                    }
                } else if (cVar2.f) {
                    i4 = this.s;
                    while (true) {
                        i4--;
                        if (i4 >= 0) {
                            break;
                            break;
                        }
                        this.t[i4].c(viewB);
                    }
                } else {
                    cVar2.f396e.c(viewB);
                }
                if (y()) {
                    if (cVar2.f) {
                        iF = this.v.f();
                    } else {
                        iF = (fVar5.f409e * this.x) + this.v.f();
                    }
                    iB2 = iF;
                    iB3 = this.v.b(viewB) + iF;
                } else {
                    if (cVar2.f) {
                        iF = this.v.f();
                    } else {
                        iF = (fVar5.f409e * this.x) + this.v.f();
                    }
                    iB2 = iF;
                    iB3 = this.v.b(viewB) + iF;
                }
                if (this.w == 1) {
                    a(viewB, iB2, i2, iB3, i);
                    cVar = cVar2;
                } else {
                    int i19 = i2;
                    int i110 = i;
                    cVar = cVar2;
                    a(viewB, i19, iB2, i110, iB3);
                }
                if (cVar.f) {
                    c(this.y.f1434e, i10);
                } else {
                    a(fVar5, this.y.f1434e, i10);
                }
                a(vVar, this.y);
                if (!this.y.h) {
                }
                z6 = true;
                c2 = 0;
                r10 = 1;
            } else {
                if (this.w == r10) {
                    iA = RecyclerView.o.a(this.x, this.o, 0, ((ViewGroup.MarginLayoutParams) cVar2).width, false);
                } else {
                    iA = RecyclerView.o.a(this.q, this.o, l() + k(), ((ViewGroup.MarginLayoutParams) cVar2).width, (boolean) r10);
                    z = false;
                    iA2 = RecyclerView.o.a(this.x, this.p, 0, ((ViewGroup.MarginLayoutParams) cVar2).height, false);
                }
                a(viewB, iA, iA2, z);
                if (nVar.f1434e == r10) {
                    if (cVar2.f) {
                        iA3 = j(iB4);
                    } else {
                        iA3 = fVar5.a(iB4);
                    }
                    int iB12 = this.u.b(viewB) + iA3;
                    if (z7) {
                        aVar2 = new d.a();
                        aVar2.f400d = new int[this.s];
                        while (i6 < this.s) {
                            aVar2.f400d[i6] = iA3 - this.t[i6].a(iA3);
                        }
                        aVar2.f399c = -1;
                        aVar2.f398b = iB5;
                        this.E.a(aVar2);
                    }
                    i2 = iA3;
                    i = iB12;
                } else {
                    if (cVar2.f) {
                        iB = k(iB4);
                    } else {
                        iB = fVar5.b(iB4);
                    }
                    int iB13 = iB - this.u.b(viewB);
                    if (z7) {
                        aVar = new d.a();
                        aVar.f400d = new int[this.s];
                        while (i3 < this.s) {
                            aVar.f400d[i3] = this.t[i3].b(iB) - iB;
                        }
                        aVar.f399c = 1;
                        aVar.f398b = iB5;
                        this.E.a(aVar);
                    }
                    i = iB;
                    i2 = iB13;
                }
                if (cVar2.f) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (nVar.f1434e == z2) {
                    if (cVar2.f) {
                        i5 = this.s;
                        while (true) {
                            i5--;
                            if (i5 >= 0) {
                                break;
                                break;
                            }
                            this.t[i5].a(viewB);
                        }
                    } else {
                        cVar2.f396e.a(viewB);
                    }
                } else if (cVar2.f) {
                    i4 = this.s;
                    while (true) {
                        i4--;
                        if (i4 >= 0) {
                            break;
                            break;
                        }
                        this.t[i4].c(viewB);
                    }
                } else {
                    cVar2.f396e.c(viewB);
                }
                if (y()) {
                    if (cVar2.f) {
                        iF = this.v.f();
                    } else {
                        iF = (fVar5.f409e * this.x) + this.v.f();
                    }
                    iB2 = iF;
                    iB3 = this.v.b(viewB) + iF;
                } else {
                    if (cVar2.f) {
                        iF = this.v.f();
                    } else {
                        iF = (fVar5.f409e * this.x) + this.v.f();
                    }
                    iB2 = iF;
                    iB3 = this.v.b(viewB) + iF;
                }
                if (this.w == 1) {
                    a(viewB, iB2, i2, iB3, i);
                    cVar = cVar2;
                } else {
                    int i111 = i2;
                    int i112 = i;
                    cVar = cVar2;
                    a(viewB, i111, iB2, i112, iB3);
                }
                if (cVar.f) {
                    c(this.y.f1434e, i10);
                } else {
                    a(fVar5, this.y.f1434e, i10);
                }
                a(vVar, this.y);
                if (!this.y.h) {
                }
                z6 = true;
                c2 = 0;
                r10 = 1;
            }
            iA2 = RecyclerView.o.a(this.r, this.p, j() + m(), ((ViewGroup.MarginLayoutParams) cVar2).height, (boolean) r10);
            z = false;
            a(viewB, iA, iA2, z);
            if (nVar.f1434e == r10) {
                if (cVar2.f) {
                    iA3 = j(iB4);
                } else {
                    iA3 = fVar5.a(iB4);
                }
                int iB14 = this.u.b(viewB) + iA3;
                if (z7) {
                    aVar2 = new d.a();
                    aVar2.f400d = new int[this.s];
                    while (i6 < this.s) {
                        aVar2.f400d[i6] = iA3 - this.t[i6].a(iA3);
                    }
                    aVar2.f399c = -1;
                    aVar2.f398b = iB5;
                    this.E.a(aVar2);
                }
                i2 = iA3;
                i = iB14;
            } else {
                if (cVar2.f) {
                    iB = k(iB4);
                } else {
                    iB = fVar5.b(iB4);
                }
                int iB15 = iB - this.u.b(viewB);
                if (z7) {
                    aVar = new d.a();
                    aVar.f400d = new int[this.s];
                    while (i3 < this.s) {
                        aVar.f400d[i3] = this.t[i3].b(iB) - iB;
                    }
                    aVar.f399c = 1;
                    aVar.f398b = iB5;
                    this.E.a(aVar);
                }
                i = iB;
                i2 = iB15;
            }
            if (cVar2.f) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (nVar.f1434e == z2) {
                if (cVar2.f) {
                    i5 = this.s;
                    while (true) {
                        i5--;
                        if (i5 >= 0) {
                            break;
                            break;
                        }
                        this.t[i5].a(viewB);
                    }
                } else {
                    cVar2.f396e.a(viewB);
                }
            } else if (cVar2.f) {
                i4 = this.s;
                while (true) {
                    i4--;
                    if (i4 >= 0) {
                        break;
                        break;
                    }
                    this.t[i4].c(viewB);
                }
            } else {
                cVar2.f396e.c(viewB);
            }
            if (y()) {
                if (cVar2.f) {
                    iF = this.v.f();
                } else {
                    iF = (fVar5.f409e * this.x) + this.v.f();
                }
                iB2 = iF;
                iB3 = this.v.b(viewB) + iF;
            } else {
                if (cVar2.f) {
                    iF = this.v.f();
                } else {
                    iF = (fVar5.f409e * this.x) + this.v.f();
                }
                iB2 = iF;
                iB3 = this.v.b(viewB) + iF;
            }
            if (this.w == 1) {
                a(viewB, iB2, i2, iB3, i);
                cVar = cVar2;
            } else {
                int i113 = i2;
                int i114 = i;
                cVar = cVar2;
                a(viewB, i113, iB2, i114, iB3);
            }
            if (cVar.f) {
                c(this.y.f1434e, i10);
            } else {
                a(fVar5, this.y.f1434e, i10);
            }
            a(vVar, this.y);
            if (!this.y.h) {
            }
            z6 = true;
            c2 = 0;
            r10 = 1;
        }
        if (!z6) {
            a(vVar, this.y);
        }
        int iF3 = this.y.f1434e == -1 ? this.u.f() - k(this.u.f()) : j(this.u.b()) - this.u.b();
        if (iF3 > 0) {
            return Math.min(nVar.f1431b, iF3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        int i2 = i(i);
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.w == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = i2;
        }
        return pointF;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0030  */
    /* JADX WARN: Code duplicated, block: B:30:0x003e  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View a(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewC;
        int i2;
        View viewA;
        if (d() == 0 || (viewC = c(view)) == null) {
            return null;
        }
        z();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.w == 0 : !(i != 130 || this.w != 1)) {
                            i2 = 1;
                        }
                    } else if (this.w == 1) {
                        i2 = -1;
                    }
                    i2 = RecyclerView.UNDEFINED_DURATION;
                } else if (this.w == 0) {
                    i2 = -1;
                } else {
                    i2 = RecyclerView.UNDEFINED_DURATION;
                }
            } else if (this.w != 1 && y()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.w != 1 && y()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewC.getLayoutParams();
        boolean z = cVar.f;
        f fVar = cVar.f396e;
        int iW = i2 == 1 ? w() : v();
        b(iW, a0Var);
        m(i2);
        n nVar = this.y;
        nVar.f1432c = nVar.f1433d + iW;
        nVar.f1431b = (int) (this.u.g() * 0.33333334f);
        n nVar2 = this.y;
        nVar2.h = true;
        nVar2.a = false;
        a(vVar, nVar2, a0Var);
        this.G = this.A;
        if (!z && (viewA = fVar.a(iW, i2)) != null && viewA != viewC) {
            return viewA;
        }
        if (l(i2)) {
            for (int i3 = this.s - 1; i3 >= 0; i3--) {
                View viewA2 = this.t[i3].a(iW, i2);
                if (viewA2 != null && viewA2 != viewC) {
                    return viewA2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.s; i4++) {
                View viewA3 = this.t[i4].a(iW, i2);
                if (viewA3 != null && viewA3 != viewC) {
                    return viewA3;
                }
            }
        }
        boolean z2 = (this.z ^ true) == (i2 == -1);
        if (!z) {
            View viewB = b(z2 ? fVar.d() : fVar.e());
            if (viewB != null && viewB != viewC) {
                return viewB;
            }
        }
        if (l(i2)) {
            for (int i5 = this.s - 1; i5 >= 0; i5--) {
                if (i5 != fVar.f409e) {
                    f[] fVarArr = this.t;
                    View viewB2 = b(z2 ? fVarArr[i5].d() : fVarArr[i5].e());
                    if (viewB2 != null && viewB2 != viewC) {
                        return viewB2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.s; i6++) {
                f[] fVarArr2 = this.t;
                View viewB3 = b(z2 ? fVarArr2[i6].d() : fVarArr2[i6].e());
                if (viewB3 != null && viewB3 != viewC) {
                    return viewB3;
                }
            }
        }
        return null;
    }

    public View a(boolean z) {
        int iF = this.u.f();
        int iB = this.u.b();
        View view = null;
        for (int iD = d() - 1; iD >= 0; iD--) {
            View viewC = c(iD);
            int iD2 = this.u.d(viewC);
            int iA = this.u.a(viewC);
            if (iA > iF && iD2 < iB) {
                if (iA <= iB || !z) {
                    return viewC;
                }
                if (view == null) {
                    view = viewC;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p a(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int iA;
        int iB;
        if (this.w != 0) {
            i = i2;
        }
        if (d() == 0 || i == 0) {
            return;
        }
        a(i, a0Var);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.s) {
            this.O = new int[this.s];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.s; i4++) {
            n nVar = this.y;
            if (nVar.f1433d == -1) {
                iA = nVar.f;
                iB = this.t[i4].b(iA);
            } else {
                iA = this.t[i4].a(nVar.g);
                iB = this.y.g;
            }
            int i5 = iA - iB;
            if (i5 >= 0) {
                this.O[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.O, 0, i3);
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = this.y.f1432c;
            if (!(i7 >= 0 && i7 < a0Var.a())) {
                return;
            }
            ((m.b) cVar).a(this.y.f1432c, this.O[i6]);
            n nVar2 = this.y;
            nVar2.f1432c += nVar2.f1433d;
        }
    }

    public void a(int i, RecyclerView.a0 a0Var) {
        int iV;
        int i2;
        if (i > 0) {
            iV = w();
            i2 = 1;
        } else {
            iV = v();
            i2 = -1;
        }
        this.y.a = true;
        b(iV, a0Var);
        m(i2);
        n nVar = this.y;
        nVar.f1432c = iV + nVar.f1433d;
        nVar.f1431b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(Rect rect, int i, int i2) {
        int iA;
        int iA2;
        int iL = l() + k();
        int iJ = j() + m();
        if (this.w == 1) {
            iA2 = RecyclerView.o.a(i2, rect.height() + iJ, h());
            iA = RecyclerView.o.a(i, (this.x * this.s) + iL, i());
        } else {
            iA = RecyclerView.o.a(i, rect.width() + iL, i());
            iA2 = RecyclerView.o.a(i2, (this.x * this.s) + iJ, h());
        }
        this.f364b.setMeasuredDimension(iA, iA2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.I = (e) parcelable;
            r();
        }
    }

    public final void a(View view, int i, int i2, boolean z) {
        a(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int iD = d(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int iD2 = d(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z ? b(view, iD, iD2, cVar) : a(view, iD, iD2, cVar)) {
            view.measure(iD, iD2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(AccessibilityEvent accessibilityEvent) {
        super.a(accessibilityEvent);
        if (d() > 0) {
            View viewB = b(false);
            View viewA = a(false);
            if (viewB == null || viewA == null) {
                return;
            }
            int iJ = j(viewB);
            int iJ2 = j(viewA);
            if (iJ < iJ2) {
                accessibilityEvent.setFromIndex(iJ);
                accessibilityEvent.setToIndex(iJ2);
            } else {
                accessibilityEvent.setFromIndex(iJ2);
                accessibilityEvent.setToIndex(iJ);
            }
        }
    }

    public final void a(RecyclerView.v vVar, int i) {
        for (int iD = d() - 1; iD >= 0; iD--) {
            View viewC = c(iD);
            if (this.u.d(viewC) < i || this.u.f(viewC) < i) {
                return;
            }
            c cVar = (c) viewC.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].f();
                }
            } else if (cVar.f396e.a.size() == 1) {
                return;
            } else {
                cVar.f396e.f();
            }
            b(viewC, vVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, c.h.l.z.b bVar) {
        c.h.l.z.b.c cVarA;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.a(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.w == 0) {
            f fVar = cVar.f396e;
            cVarA = c.h.l.z.b.c.a(fVar == null ? -1 : fVar.f409e, cVar.f ? this.s : 1, -1, -1, false, false);
        } else {
            f fVar2 = cVar.f396e;
            cVarA = c.h.l.z.b.c.a(-1, -1, fVar2 == null ? -1 : fVar2.f409e, cVar.f ? this.s : 1, false, false);
        }
        bVar.b(cVarA);
    }

    public final void a(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iB;
        int iJ = j(RecyclerView.UNDEFINED_DURATION);
        if (iJ != Integer.MIN_VALUE && (iB = this.u.b() - iJ) > 0) {
            int i = iB - (-c(-iB, vVar, a0Var));
            if (!z || i <= 0) {
                return;
            }
            this.u.a(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r6.f1434e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(androidx.recyclerview.widget.RecyclerView.v r5, c.s.d.n r6) {
        /*
            r4 = this;
            boolean r0 = r6.a
            if (r0 == 0) goto L7c
            boolean r0 = r6.i
            if (r0 == 0) goto La
            goto L7c
        La:
            int r0 = r6.f1431b
            r1 = -1
            if (r0 != 0) goto L1f
            int r0 = r6.f1434e
            if (r0 != r1) goto L19
        L13:
            int r6 = r6.g
        L15:
            r4.a(r5, r6)
            goto L7c
        L19:
            int r6 = r6.f
        L1b:
            r4.b(r5, r6)
            goto L7c
        L1f:
            int r0 = r6.f1434e
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L50
            int r0 = r6.f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.t
            r1 = r1[r2]
            int r1 = r1.b(r0)
        L2f:
            int r2 = r4.s
            if (r3 >= r2) goto L41
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.t
            r2 = r2[r3]
            int r2 = r2.b(r0)
            if (r2 <= r1) goto L3e
            r1 = r2
        L3e:
            int r3 = r3 + 1
            goto L2f
        L41:
            int r0 = r0 - r1
            if (r0 >= 0) goto L45
            goto L13
        L45:
            int r1 = r6.g
            int r6 = r6.f1431b
            int r6 = java.lang.Math.min(r0, r6)
            int r6 = r1 - r6
            goto L15
        L50:
            int r0 = r6.g
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.t
            r1 = r1[r2]
            int r1 = r1.a(r0)
        L5a:
            int r2 = r4.s
            if (r3 >= r2) goto L6c
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.t
            r2 = r2[r3]
            int r2 = r2.a(r0)
            if (r2 >= r1) goto L69
            r1 = r2
        L69:
            int r3 = r3 + 1
            goto L5a
        L6c:
            int r0 = r6.g
            int r1 = r1 - r0
            if (r1 >= 0) goto L72
            goto L19
        L72:
            int r0 = r6.f
            int r6 = r6.f1431b
            int r6 = java.lang.Math.min(r1, r6)
            int r6 = r6 + r0
            goto L1b
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(androidx.recyclerview.widget.RecyclerView$v, c.s.d.n):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView) {
        this.E.a();
        r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2) {
        c(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        c(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        c(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.a = i;
        a(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(RecyclerView recyclerView, RecyclerView.v vVar) {
        Runnable runnable = this.P;
        RecyclerView recyclerView2 = this.f364b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i = 0; i < this.s; i++) {
            this.t[i].c();
        }
        recyclerView.requestLayout();
    }

    public final void a(f fVar, int i, int i2) {
        int i3 = fVar.f408d;
        if (i == -1) {
            int i4 = fVar.f406b;
            if (i4 == Integer.MIN_VALUE) {
                fVar.b();
                i4 = fVar.f406b;
            }
            if (i4 + i3 > i2) {
                return;
            }
        } else {
            int i5 = fVar.f407c;
            if (i5 == Integer.MIN_VALUE) {
                fVar.a();
                i5 = fVar.f407c;
            }
            if (i5 - i3 < i2) {
                return;
            }
        }
        this.B.set(fVar.f409e, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a(String str) {
        RecyclerView recyclerView;
        if (this.I != null || (recyclerView = this.f364b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a() {
        return this.w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return c(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int b(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.w == 0 ? this.s : super.b(vVar, a0Var);
    }

    public View b(boolean z) {
        int iF = this.u.f();
        int iB = this.u.b();
        int iD = d();
        View view = null;
        for (int i = 0; i < iD; i++) {
            View viewC = c(i);
            int iD2 = this.u.d(viewC);
            if (this.u.a(viewC) > iF && iD2 < iB) {
                if (iD2 >= iF || !z) {
                    return viewC;
                }
                if (view == null) {
                    view = viewC;
                }
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    public final void b(int i, RecyclerView.a0 a0Var) {
        int iG;
        int iG2;
        RecyclerView recyclerView;
        boolean z;
        int i2;
        n nVar = this.y;
        boolean z2 = false;
        nVar.f1431b = 0;
        nVar.f1432c = i;
        if (p() && (i2 = a0Var.a) != -1) {
            if (this.A == (i2 < i)) {
                iG = this.u.g();
            } else {
                iG2 = this.u.g();
                iG = 0;
            }
            recyclerView = this.f364b;
            if (recyclerView == null && recyclerView.mClipToPadding) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.y.f = this.u.f() - iG2;
                this.y.g = this.u.b() + iG;
            } else {
                this.y.g = this.u.a() + iG;
                this.y.f = -iG2;
            }
            n nVar2 = this.y;
            nVar2.h = false;
            nVar2.a = true;
            if (this.u.d() == 0 && this.u.a() == 0) {
                z2 = true;
            }
            nVar2.i = z2;
        }
        iG = 0;
        iG2 = 0;
        recyclerView = this.f364b;
        if (recyclerView == null) {
            z = false;
        } else {
            z = false;
        }
        if (z) {
            this.y.f = this.u.f() - iG2;
            this.y.g = this.u.b() + iG;
        } else {
            this.y.g = this.u.a() + iG;
            this.y.f = -iG2;
        }
        n nVar3 = this.y;
        nVar3.h = false;
        nVar3.a = true;
        if (this.u.d() == 0) {
            z2 = true;
        }
        nVar3.i = z2;
    }

    public final void b(RecyclerView.v vVar, int i) {
        while (d() > 0) {
            View viewC = c(0);
            if (this.u.a(viewC) > i || this.u.e(viewC) > i) {
                return;
            }
            c cVar = (c) viewC.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].g();
                }
            } else if (cVar.f396e.a.size() == 1) {
                return;
            } else {
                cVar.f396e.g();
            }
            b(viewC, vVar);
        }
    }

    public final void b(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iF;
        int iK = k(Integer.MAX_VALUE);
        if (iK != Integer.MAX_VALUE && (iF = iK - this.u.f()) > 0) {
            int iC = iF - c(iF, vVar, a0Var);
            if (!z || iC <= 0) {
                return;
            }
            this.u.a(-iC);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(RecyclerView recyclerView, int i, int i2) {
        c(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean b() {
        return this.w == 1;
    }

    public int c(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (d() == 0 || i == 0) {
            return 0;
        }
        a(i, a0Var);
        int iA = a(vVar, this.y, a0Var);
        if (this.y.f1431b >= iA) {
            i = i < 0 ? -iA : iA;
        }
        this.u.a(-i);
        this.G = this.A;
        n nVar = this.y;
        nVar.f1431b = 0;
        a(vVar, nVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int c(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p c() {
        return this.w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    public final void c(int i, int i2) {
        for (int i3 = 0; i3 < this.s; i3++) {
            if (!this.t[i3].a.isEmpty()) {
                a(this.t[i3], i, i2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void c(int i, int i2, int i3) {
        int i4;
        int i5;
        int iW;
        int iW2 = this.A ? w() : v();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.E.d(i5);
            if (i3 != 1) {
                this.E.a(i, i2);
            } else if (i3 != 2) {
                this.E.b(i, i2);
            } else if (i3 == 8) {
                this.E.b(i, 1);
                this.E.a(i2, 1);
            }
            if (i4 <= iW2) {
                return;
            }
            if (this.A) {
                iW = v();
            } else {
                iW = w();
            }
            if (i5 <= iW) {
                r();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.E.d(i5);
        if (i3 != 1) {
            this.E.a(i, i2);
        } else if (i3 != 2) {
            this.E.b(i, i2);
        } else if (i3 == 8) {
            this.E.b(i, 1);
            this.E.a(i2, 1);
        }
        if (i4 <= iW2) {
            return;
        }
        if (this.A) {
            iW = v();
        } else {
            iW = w();
        }
        if (i5 <= iW) {
            r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        c(vVar, a0Var, true);
    }

    /* JADX WARN: Code duplicated, block: B:261:0x0406  */
    public final void c(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        boolean z2;
        e eVar;
        boolean z3;
        int iJ;
        int i;
        int iB;
        int iB2;
        int iF;
        int iD;
        boolean z4;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && a0Var.a() == 0) {
            b(vVar);
            bVar.b();
            return;
        }
        boolean z5 = (bVar.f395e && this.C == -1 && this.I == null) ? false : true;
        if (z5) {
            bVar.b();
            e eVar2 = this.I;
            if (eVar2 != null) {
                int i2 = eVar2.f404d;
                if (i2 > 0) {
                    if (i2 == this.s) {
                        for (int i3 = 0; i3 < this.s; i3++) {
                            this.t[i3].c();
                            e eVar3 = this.I;
                            int iB3 = eVar3.f405e[i3];
                            if (iB3 != Integer.MIN_VALUE) {
                                iB3 += eVar3.j ? this.u.b() : this.u.f();
                            }
                            f fVar = this.t[i3];
                            fVar.f406b = iB3;
                            fVar.f407c = iB3;
                        }
                    } else {
                        eVar2.f405e = null;
                        eVar2.f404d = 0;
                        eVar2.f = 0;
                        eVar2.g = null;
                        eVar2.h = null;
                        eVar2.f402b = eVar2.f403c;
                    }
                }
                e eVar4 = this.I;
                this.H = eVar4.k;
                boolean z6 = eVar4.i;
                a((String) null);
                e eVar5 = this.I;
                if (eVar5 != null && eVar5.i != z6) {
                    eVar5.i = z6;
                }
                this.z = z6;
                r();
                z();
                e eVar6 = this.I;
                int i4 = eVar6.f402b;
                if (i4 != -1) {
                    this.C = i4;
                    z4 = eVar6.j;
                } else {
                    z4 = this.A;
                }
                bVar.f393c = z4;
                e eVar7 = this.I;
                if (eVar7.f > 1) {
                    d dVar = this.E;
                    dVar.a = eVar7.g;
                    dVar.f397b = eVar7.h;
                }
            } else {
                z();
                bVar.f393c = this.A;
            }
            if (a0Var.g || (i = this.C) == -1) {
                z3 = false;
            } else if (i < 0 || i >= a0Var.a()) {
                this.C = -1;
                this.D = RecyclerView.UNDEFINED_DURATION;
                z3 = false;
            } else {
                e eVar8 = this.I;
                if (eVar8 == null || eVar8.f402b == -1 || eVar8.f404d < 1) {
                    View viewB = b(this.C);
                    if (viewB != null) {
                        bVar.a = this.A ? w() : v();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f393c) {
                                iF = this.u.b() - this.D;
                                iD = this.u.a(viewB);
                            } else {
                                iF = this.u.f() + this.D;
                                iD = this.u.d(viewB);
                            }
                            iB = iF - iD;
                        } else {
                            if (this.u.b(viewB) > this.u.g()) {
                                iB2 = bVar.f393c ? this.u.b() : this.u.f();
                            } else {
                                int iD2 = this.u.d(viewB) - this.u.f();
                                if (iD2 < 0) {
                                    iB2 = -iD2;
                                } else {
                                    iB = this.u.b() - this.u.a(viewB);
                                    if (iB >= 0) {
                                        bVar.f392b = RecyclerView.UNDEFINED_DURATION;
                                    }
                                }
                            }
                            bVar.f392b = iB2;
                        }
                        bVar.f392b = iB;
                    } else {
                        int i5 = this.C;
                        bVar.a = i5;
                        int i6 = this.D;
                        if (i6 == Integer.MIN_VALUE) {
                            bVar.f393c = i(i5) == 1;
                            bVar.a();
                        } else {
                            bVar.f392b = bVar.f393c ? StaggeredGridLayoutManager.this.u.b() - i6 : StaggeredGridLayoutManager.this.u.f() + i6;
                        }
                        bVar.f394d = true;
                    }
                } else {
                    bVar.f392b = RecyclerView.UNDEFINED_DURATION;
                    bVar.a = this.C;
                }
                z3 = true;
            }
            if (!z3) {
                boolean z7 = this.G;
                int iA = a0Var.a();
                if (z7) {
                    int iD3 = d();
                    while (true) {
                        iD3--;
                        if (iD3 < 0) {
                            iJ = 0;
                            break;
                        }
                        iJ = j(c(iD3));
                        if (iJ >= 0 && iJ < iA) {
                            break;
                        }
                    }
                } else {
                    int iD4 = d();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= iD4) {
                            iJ = 0;
                            break;
                        }
                        int iJ2 = j(c(i7));
                        if (iJ2 >= 0 && iJ2 < iA) {
                            iJ = iJ2;
                            break;
                        }
                        i7++;
                    }
                }
                bVar.a = iJ;
                bVar.f392b = RecyclerView.UNDEFINED_DURATION;
            }
            bVar.f395e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f393c != this.G || y() != this.H)) {
            this.E.a();
            bVar.f394d = true;
        }
        if (d() > 0 && ((eVar = this.I) == null || eVar.f404d < 1)) {
            if (bVar.f394d) {
                for (int i8 = 0; i8 < this.s; i8++) {
                    this.t[i8].c();
                    int i9 = bVar.f392b;
                    if (i9 != Integer.MIN_VALUE) {
                        f fVar2 = this.t[i8];
                        fVar2.f406b = i9;
                        fVar2.f407c = i9;
                    }
                }
            } else if (z5 || this.L.f == null) {
                for (int i10 = 0; i10 < this.s; i10++) {
                    f fVar3 = this.t[i10];
                    boolean z8 = this.A;
                    int i11 = bVar.f392b;
                    int iA2 = z8 ? fVar3.a(RecyclerView.UNDEFINED_DURATION) : fVar3.b(RecyclerView.UNDEFINED_DURATION);
                    fVar3.c();
                    if (iA2 != Integer.MIN_VALUE && ((!z8 || iA2 >= StaggeredGridLayoutManager.this.u.b()) && (z8 || iA2 <= StaggeredGridLayoutManager.this.u.f()))) {
                        if (i11 != Integer.MIN_VALUE) {
                            iA2 += i11;
                        }
                        fVar3.f407c = iA2;
                        fVar3.f406b = iA2;
                    }
                }
                b bVar2 = this.L;
                f[] fVarArr = this.t;
                if (bVar2 == null) {
                    throw null;
                }
                int length = fVarArr.length;
                int[] iArr = bVar2.f;
                if (iArr == null || iArr.length < length) {
                    bVar2.f = new int[StaggeredGridLayoutManager.this.t.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    bVar2.f[i12] = fVarArr[i12].b(RecyclerView.UNDEFINED_DURATION);
                }
            } else {
                for (int i13 = 0; i13 < this.s; i13++) {
                    f fVar4 = this.t[i13];
                    fVar4.c();
                    int i14 = this.L.f[i13];
                    fVar4.f406b = i14;
                    fVar4.f407c = i14;
                }
            }
        }
        a(vVar);
        this.y.a = false;
        this.M = false;
        int iG = this.v.g();
        this.x = iG / this.s;
        this.J = View.MeasureSpec.makeMeasureSpec(iG, this.v.d());
        b(bVar.a, a0Var);
        if (bVar.f393c) {
            m(-1);
            a(vVar, this.y, a0Var);
            m(1);
        } else {
            m(1);
            a(vVar, this.y, a0Var);
            m(-1);
        }
        n nVar = this.y;
        nVar.f1432c = bVar.a + nVar.f1433d;
        a(vVar, nVar, a0Var);
        if (this.v.d() != 1073741824) {
            float fMax = 0.0f;
            int iD5 = d();
            for (int i15 = 0; i15 < iD5; i15++) {
                View viewC = c(i15);
                float fB = this.v.b(viewC);
                if (fB >= fMax) {
                    if (((c) viewC.getLayoutParams()) == null) {
                        throw null;
                    }
                    fMax = Math.max(fMax, fB);
                }
            }
            int i16 = this.x;
            int iRound = Math.round(fMax * this.s);
            if (this.v.d() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.v.g());
            }
            this.x = iRound / this.s;
            this.J = View.MeasureSpec.makeMeasureSpec(iRound, this.v.d());
            if (this.x != i16) {
                for (int i17 = 0; i17 < iD5; i17++) {
                    View viewC2 = c(i17);
                    c cVar = (c) viewC2.getLayoutParams();
                    if (!cVar.f) {
                        if (y() && this.w == 1) {
                            int i18 = this.s;
                            int i19 = cVar.f396e.f409e;
                            viewC2.offsetLeftAndRight(((-((i18 - 1) - i19)) * this.x) - ((-((i18 - 1) - i19)) * i16));
                        } else {
                            int i20 = cVar.f396e.f409e;
                            int i21 = this.w;
                            int i22 = (this.x * i20) - (i20 * i16);
                            if (i21 == 1) {
                                viewC2.offsetLeftAndRight(i22);
                            } else {
                                viewC2.offsetTopAndBottom(i22);
                            }
                        }
                    }
                }
            }
        }
        if (d() > 0) {
            if (this.A) {
                a(vVar, a0Var, true);
                b(vVar, a0Var, false);
            } else {
                b(vVar, a0Var, true);
                a(vVar, a0Var, false);
            }
        }
        if (z && !a0Var.g) {
            if (this.F != 0 && d() > 0 && (this.M || x() != null)) {
                Runnable runnable = this.P;
                RecyclerView recyclerView = this.f364b;
                if (recyclerView != null) {
                    recyclerView.removeCallbacks(runnable);
                }
                z2 = u();
            }
        }
        if (a0Var.g) {
            this.L.b();
        }
        this.G = bVar.f393c;
        this.H = y();
        if (z2) {
            this.L.b();
            c(vVar, a0Var, false);
        }
    }

    public final int d(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int d(RecyclerView.a0 a0Var) {
        return h(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d(int i) {
        RecyclerView recyclerView = this.f364b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i);
        }
        for (int i2 = 0; i2 < this.s; i2++) {
            f fVar = this.t[i2];
            int i3 = fVar.f406b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f406b = i3 + i;
            }
            int i4 = fVar.f407c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f407c = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int e(RecyclerView.a0 a0Var) {
        return i(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e(int i) {
        RecyclerView recyclerView = this.f364b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i);
        }
        for (int i2 = 0; i2 < this.s; i2++) {
            f fVar = this.t[i2];
            int i3 = fVar.f406b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f406b = i3 + i;
            }
            int i4 = fVar.f407c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f407c = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int f(RecyclerView.a0 a0Var) {
        return j(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f(int i) {
        if (i == 0) {
            u();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(RecyclerView.a0 a0Var) {
        this.C = -1;
        this.D = RecyclerView.UNDEFINED_DURATION;
        this.I = null;
        this.L.b();
    }

    public final int h(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        return b.a.a.a.a.a(a0Var, this.u, b(!this.N), a(!this.N), this, this.N);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(int i) {
        e eVar = this.I;
        if (eVar != null && eVar.f402b != i) {
            eVar.f405e = null;
            eVar.f404d = 0;
            eVar.f402b = -1;
            eVar.f403c = -1;
        }
        this.C = i;
        this.D = RecyclerView.UNDEFINED_DURATION;
        r();
    }

    public final int i(int i) {
        if (d() == 0) {
            return this.A ? 1 : -1;
        }
        return (i < v()) != this.A ? -1 : 1;
    }

    public final int i(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        return b.a.a.a.a.a(a0Var, this.u, b(!this.N), a(!this.N), this, this.N, this.A);
    }

    public final int j(int i) {
        int iA = this.t[0].a(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iA2 = this.t[i2].a(i);
            if (iA2 > iA) {
                iA = iA2;
            }
        }
        return iA;
    }

    public final int j(RecyclerView.a0 a0Var) {
        if (d() == 0) {
            return 0;
        }
        return b.a.a.a.a.b(a0Var, this.u, b(!this.N), a(!this.N), this, this.N);
    }

    public final int k(int i) {
        int iB = this.t[0].b(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iB2 = this.t[i2].b(i);
            if (iB2 < iB) {
                iB = iB2;
            }
        }
        return iB;
    }

    public final boolean l(int i) {
        if (this.w == 0) {
            return (i == -1) != this.A;
        }
        return ((i == -1) == this.A) == y();
    }

    public final void m(int i) {
        n nVar = this.y;
        nVar.f1434e = i;
        nVar.f1433d = this.A != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean o() {
        return this.F != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable q() {
        int iB;
        int iF;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.i = this.z;
        eVar.j = this.G;
        eVar.k = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.a) == null) {
            eVar.f = 0;
        } else {
            eVar.g = iArr;
            eVar.f = iArr.length;
            eVar.h = dVar.f397b;
        }
        if (d() > 0) {
            eVar.f402b = this.G ? w() : v();
            View viewA = this.A ? a(true) : b(true);
            eVar.f403c = viewA != null ? j(viewA) : -1;
            int i = this.s;
            eVar.f404d = i;
            eVar.f405e = new int[i];
            for (int i2 = 0; i2 < this.s; i2++) {
                if (this.G) {
                    iB = this.t[i2].a(RecyclerView.UNDEFINED_DURATION);
                    if (iB != Integer.MIN_VALUE) {
                        iF = this.u.b();
                        iB -= iF;
                    }
                } else {
                    iB = this.t[i2].b(RecyclerView.UNDEFINED_DURATION);
                    if (iB != Integer.MIN_VALUE) {
                        iF = this.u.f();
                        iB -= iF;
                    }
                }
                eVar.f405e[i2] = iB;
            }
        } else {
            eVar.f402b = -1;
            eVar.f403c = -1;
            eVar.f404d = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean t() {
        return this.I == null;
    }

    public boolean u() {
        int iV;
        int iW;
        if (d() == 0 || this.F == 0 || !this.i) {
            return false;
        }
        if (this.A) {
            iV = w();
            iW = v();
        } else {
            iV = v();
            iW = w();
        }
        if (iV == 0 && x() != null) {
            this.E.a();
        } else {
            if (!this.M) {
                return false;
            }
            int i = this.A ? -1 : 1;
            int i2 = iW + 1;
            d.a aVarA = this.E.a(iV, i2, i, true);
            if (aVarA == null) {
                this.M = false;
                this.E.b(i2);
                return false;
            }
            d.a aVarA2 = this.E.a(iV, aVarA.f398b, i * (-1), true);
            if (aVarA2 == null) {
                this.E.b(aVarA.f398b);
            } else {
                this.E.b(aVarA2.f398b + 1);
            }
        }
        this.h = true;
        r();
        return true;
    }

    public int v() {
        if (d() == 0) {
            return 0;
        }
        return j(c(0));
    }

    public int w() {
        int iD = d();
        if (iD == 0) {
            return 0;
        }
        return j(c(iD - 1));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    public View x() {
        int i;
        int i2;
        boolean z;
        View view;
        boolean z2;
        int iD = d() - 1;
        BitSet bitSet = new BitSet(this.s);
        bitSet.set(0, this.s, true);
        byte b2 = (this.w == 1 && y()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            i = -1;
        } else {
            i = iD + 1;
            iD = 0;
        }
        int i3 = iD < i ? 1 : -1;
        while (iD != i) {
            View viewC = c(iD);
            c cVar = (c) viewC.getLayoutParams();
            if (bitSet.get(cVar.f396e.f409e)) {
                f fVar = cVar.f396e;
                if (this.A) {
                    int i4 = fVar.f407c;
                    if (i4 == Integer.MIN_VALUE) {
                        fVar.a();
                        i4 = fVar.f407c;
                    }
                    if (i4 < this.u.b()) {
                        ArrayList<View> arrayList = fVar.a;
                        view = arrayList.get(arrayList.size() - 1);
                        z2 = !fVar.b(view).f;
                    } else {
                        z2 = false;
                    }
                } else {
                    int i5 = fVar.f406b;
                    if (i5 == Integer.MIN_VALUE) {
                        fVar.b();
                        i5 = fVar.f406b;
                    }
                    if (i5 > this.u.f()) {
                        view = fVar.a.get(0);
                        z2 = !fVar.b(view).f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    return viewC;
                }
                bitSet.clear(cVar.f396e.f409e);
            }
            if (!cVar.f && (i2 = iD + i3) != i) {
                View viewC2 = c(i2);
                if (this.A) {
                    int iA = this.u.a(viewC);
                    int iA2 = this.u.a(viewC2);
                    if (iA < iA2) {
                        return viewC;
                    }
                    if (iA == iA2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    int iD2 = this.u.d(viewC);
                    int iD3 = this.u.d(viewC2);
                    if (iD2 > iD3) {
                        return viewC;
                    }
                    if (iD2 == iD3) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    if ((cVar.f396e.f409e - ((c) viewC2.getLayoutParams()).f396e.f409e < 0) != (b2 < 0)) {
                        return viewC;
                    }
                } else {
                    continue;
                }
            }
            iD += i3;
        }
        return null;
    }

    public boolean y() {
        return g() == 1;
    }

    public final void z() {
        this.A = (this.w == 1 || !y()) ? this.z : !this.z;
    }
}
