package c.s.d;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public final InterfaceC0044b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1381b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<View> f1382c = new ArrayList();

    public static class a {
        public long a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f1383b;

        public final void a() {
            if (this.f1383b == null) {
                this.f1383b = new a();
            }
        }

        public void a(int i) {
            if (i < 64) {
                this.a &= (1 << i) ^ (-1);
                return;
            }
            a aVar = this.f1383b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        public void a(int i, boolean z) {
            if (i >= 64) {
                a();
                this.f1383b.a(i - 64, z);
                return;
            }
            boolean z2 = (this.a & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.a;
            this.a = ((j2 & (j ^ (-1))) << 1) | (j2 & j);
            if (z) {
                e(i);
            } else {
                a(i);
            }
            if (z2 || this.f1383b != null) {
                a();
                this.f1383b.a(0, z2);
            }
        }

        public int b(int i) {
            long j;
            a aVar = this.f1383b;
            if (aVar == null) {
                if (i >= 64) {
                    j = this.a;
                }
                return Long.bitCount(j);
            }
            if (i >= 64) {
                return Long.bitCount(this.a) + aVar.b(i - 64);
            }
            j = this.a & ((1 << i) - 1);
            return Long.bitCount(j);
        }

        public void b() {
            this.a = 0L;
            a aVar = this.f1383b;
            if (aVar != null) {
                aVar.b();
            }
        }

        public boolean c(int i) {
            if (i < 64) {
                return (this.a & (1 << i)) != 0;
            }
            a();
            return this.f1383b.c(i - 64);
        }

        public boolean d(int i) {
            if (i >= 64) {
                a();
                return this.f1383b.d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.a & j) != 0;
            long j2 = this.a & (j ^ (-1));
            this.a = j2;
            long j3 = j - 1;
            this.a = (j2 & j3) | Long.rotateRight((j3 ^ (-1)) & j2, 1);
            a aVar = this.f1383b;
            if (aVar != null) {
                if (aVar.c(0)) {
                    e(63);
                }
                this.f1383b.d(0);
            }
            return z;
        }

        public void e(int i) {
            if (i < 64) {
                this.a |= 1 << i;
            } else {
                a();
                this.f1383b.e(i - 64);
            }
        }

        public String toString() {
            if (this.f1383b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.f1383b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    /* JADX INFO: renamed from: c.s.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0044b {
    }

    public b(InterfaceC0044b interfaceC0044b) {
        this.a = interfaceC0044b;
    }

    public int a() {
        return ((RecyclerView.e) this.a).a() - this.f1382c.size();
    }

    public void a(int i) {
        RecyclerView.d0 childViewHolderInt;
        int iC = c(i);
        this.f1381b.d(iC);
        RecyclerView.e eVar = (RecyclerView.e) this.a;
        View childAt = RecyclerView.this.getChildAt(iC);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.l() && !childViewHolderInt.p()) {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, sb));
            }
            childViewHolderInt.a(256);
        }
        RecyclerView.this.detachViewFromParent(iC);
    }

    public final void a(View view) {
        this.f1382c.add(view);
        RecyclerView.e eVar = (RecyclerView.e) this.a;
        if (eVar == null) {
            throw null;
        }
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            RecyclerView recyclerView = RecyclerView.this;
            int iJ = childViewHolderInt.q;
            if (iJ == -1) {
                iJ = c.h.l.p.j(childViewHolderInt.a);
            }
            childViewHolderInt.p = iJ;
            recyclerView.setChildImportantForAccessibilityInternal(childViewHolderInt, 4);
        }
    }

    public void a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iA = i < 0 ? ((RecyclerView.e) this.a).a() : c(i);
        this.f1381b.a(iA, z);
        if (z) {
            a(view);
        }
        RecyclerView.e eVar = (RecyclerView.e) this.a;
        if (eVar == null) {
            throw null;
        }
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.l() && !childViewHolderInt.p()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(d.a.a.a.a.a(RecyclerView.this, sb));
            }
            childViewHolderInt.j &= -257;
        }
        RecyclerView.this.attachViewToParent(view, iA, layoutParams);
    }

    public void a(View view, int i, boolean z) {
        int iA = i < 0 ? ((RecyclerView.e) this.a).a() : c(i);
        this.f1381b.a(iA, z);
        if (z) {
            a(view);
        }
        RecyclerView.e eVar = (RecyclerView.e) this.a;
        RecyclerView.this.addView(view, iA);
        RecyclerView.this.dispatchChildAttached(view);
    }

    public int b() {
        return ((RecyclerView.e) this.a).a();
    }

    public int b(View view) {
        int iIndexOfChild = RecyclerView.this.indexOfChild(view);
        if (iIndexOfChild == -1 || this.f1381b.c(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.f1381b.b(iIndexOfChild);
    }

    public View b(int i) {
        return ((RecyclerView.e) this.a).a(c(i));
    }

    public final int c(int i) {
        if (i < 0) {
            return -1;
        }
        int iA = ((RecyclerView.e) this.a).a();
        int i2 = i;
        while (i2 < iA) {
            int iB = i - (i2 - this.f1381b.b(i2));
            if (iB == 0) {
                while (this.f1381b.c(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public boolean c(View view) {
        return this.f1382c.contains(view);
    }

    public View d(int i) {
        return RecyclerView.this.getChildAt(i);
    }

    public final boolean d(View view) {
        if (!this.f1382c.remove(view)) {
            return false;
        }
        RecyclerView.e eVar = (RecyclerView.e) this.a;
        if (eVar == null) {
            throw null;
        }
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null) {
            return true;
        }
        RecyclerView.this.setChildImportantForAccessibilityInternal(childViewHolderInt, childViewHolderInt.p);
        childViewHolderInt.p = 0;
        return true;
    }

    public String toString() {
        return this.f1381b.toString() + ", hidden list:" + this.f1382c.size();
    }
}
