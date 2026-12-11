package c.s.d;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    public static final ThreadLocal<m> f = new ThreadLocal<>();
    public static Comparator<c> g = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1422d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<RecyclerView> f1420b = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<c> f1423e = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Code duplicated, block: B:18:0x0024  */
        @Override // java.util.Comparator
        public int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            int i = 1;
            if ((cVar3.f1429d == null) == (cVar4.f1429d == null)) {
                boolean z = cVar3.a;
                if (z == cVar4.a) {
                    int i2 = cVar4.f1427b - cVar3.f1427b;
                    if (i2 != 0) {
                        return i2;
                    }
                    int i3 = cVar3.f1428c - cVar4.f1428c;
                    if (i3 != 0) {
                        return i3;
                    }
                    return 0;
                }
                if (z) {
                    i = -1;
                }
            } else if (cVar3.f1429d != null) {
                i = -1;
            }
            return i;
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.o.c {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f1425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1426d;

        public void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f1426d * 2;
            int[] iArr = this.f1425c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f1425c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.f1425c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f1425c;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.f1426d++;
        }

        public void a(RecyclerView recyclerView, boolean z) {
            this.f1426d = 0;
            int[] iArr = this.f1425c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.l) {
                return;
            }
            if (z) {
                if (!recyclerView.mAdapterHelper.c()) {
                    oVar.a(recyclerView.mAdapter.a(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.a(this.a, this.f1424b, recyclerView.mState, this);
            }
            int i = this.f1426d;
            if (i > oVar.m) {
                oVar.m = i;
                oVar.n = z;
                recyclerView.mRecycler.d();
            }
        }

        public boolean a(int i) {
            if (this.f1425c != null) {
                int i2 = this.f1426d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f1425c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static class c {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f1429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1430e;
    }

    public final RecyclerView.d0 a(RecyclerView recyclerView, int i, long j) {
        boolean z;
        int iB = recyclerView.mChildHelper.b();
        int i2 = 0;
        while (true) {
            if (i2 >= iB) {
                z = false;
                break;
            }
            RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.d(i2));
            if (childViewHolderInt.f355c == i && !childViewHolderInt.h()) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.d0 d0VarA = vVar.a(i, false, j);
            if (d0VarA != null) {
                if (!d0VarA.g() || d0VarA.h()) {
                    vVar.a(d0VarA, false);
                } else {
                    vVar.a(d0VarA.a);
                }
            }
            return d0VarA;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public void a(long j) {
        RecyclerView recyclerView;
        c cVar;
        int size = this.f1420b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView2 = this.f1420b.get(i2);
            if (recyclerView2.getWindowVisibility() == 0) {
                recyclerView2.mPrefetchRegistry.a(recyclerView2, false);
                i += recyclerView2.mPrefetchRegistry.f1426d;
            }
        }
        this.f1423e.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView3 = this.f1420b.get(i4);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f1424b) + Math.abs(bVar.a);
                for (int i5 = 0; i5 < bVar.f1426d * 2; i5 += 2) {
                    if (i3 >= this.f1423e.size()) {
                        cVar = new c();
                        this.f1423e.add(cVar);
                    } else {
                        cVar = this.f1423e.get(i3);
                    }
                    int i6 = bVar.f1425c[i5 + 1];
                    cVar.a = i6 <= iAbs;
                    cVar.f1427b = iAbs;
                    cVar.f1428c = i6;
                    cVar.f1429d = recyclerView3;
                    cVar.f1430e = bVar.f1425c[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f1423e, g);
        for (int i7 = 0; i7 < this.f1423e.size(); i7++) {
            c cVar2 = this.f1423e.get(i7);
            if (cVar2.f1429d == null) {
                return;
            }
            RecyclerView.d0 d0VarA = a(cVar2.f1429d, cVar2.f1430e, cVar2.a ? RecyclerView.FOREVER_NS : j);
            if (d0VarA != null && d0VarA.f354b != null && d0VarA.g() && !d0VarA.h() && (recyclerView = d0VarA.f354b.get()) != null) {
                if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.b() != 0) {
                    recyclerView.removeAndRecycleViews();
                }
                b bVar2 = recyclerView.mPrefetchRegistry;
                bVar2.a(recyclerView, true);
                if (bVar2.f1426d != 0) {
                    try {
                        c.h.h.b.a(RecyclerView.TRACE_NESTED_PREFETCH_TAG);
                        RecyclerView.a0 a0Var = recyclerView.mState;
                        RecyclerView.g gVar = recyclerView.mAdapter;
                        a0Var.f347d = 1;
                        a0Var.f348e = gVar.a();
                        a0Var.g = false;
                        a0Var.h = false;
                        a0Var.i = false;
                        for (int i8 = 0; i8 < bVar2.f1426d * 2; i8 += 2) {
                            a(recyclerView, bVar2.f1425c[i8], j);
                        }
                        c.h.h.b.a();
                    } catch (Throwable th) {
                        c.h.h.b.a();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            cVar2.a = false;
            cVar2.f1427b = 0;
            cVar2.f1428c = 0;
            cVar2.f1429d = null;
            cVar2.f1430e = 0;
        }
    }

    public void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f1421c == 0) {
            this.f1421c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.a = i;
        bVar.f1424b = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            c.h.h.b.a(RecyclerView.TRACE_PREFETCH_TAG);
            if (!this.f1420b.isEmpty()) {
                int size = this.f1420b.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f1420b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    a(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1422d);
                }
            }
        } finally {
            this.f1421c = 0L;
            c.h.h.b.a();
        }
    }
}
