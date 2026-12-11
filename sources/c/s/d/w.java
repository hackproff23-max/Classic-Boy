package c.s.d;

import android.view.View;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends RecyclerView.r {
    public RecyclerView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Scroller f1443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView.t f1444c = new a();

    public class a extends RecyclerView.t {
        public boolean a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0 && this.a) {
                this.a = false;
                w.this.a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.a = true;
        }
    }

    public abstract View a(RecyclerView.o oVar);

    public void a() {
        RecyclerView.o layoutManager;
        View viewA;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewA = a(layoutManager)) == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewA);
        if (iArrA[0] == 0 && iArrA[1] == 0) {
            return;
        }
        this.a.smoothScrollBy(iArrA[0], iArrA[1]);
    }

    public abstract int[] a(RecyclerView.o oVar, View view);
}
