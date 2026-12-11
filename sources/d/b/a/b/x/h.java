package d.b.a.b.x;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class h extends RecyclerView.n {
    public final Calendar a = d.b.a.a.b.l.o.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f2210b = d.b.a.a.b.l.o.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2211c;

    public h(g gVar) {
        this.f2211c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void a(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if ((recyclerView.getAdapter() instanceof y) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            y yVar = (y) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (c.h.k.b<Long, Long> bVar : this.f2211c.Y.b()) {
                Long l = bVar.a;
                if (l != null && bVar.f1062b != null) {
                    this.a.setTimeInMillis(l.longValue());
                    this.f2210b.setTimeInMillis(bVar.f1062b.longValue());
                    int iC = yVar.c(this.a.get(1));
                    int iC2 = yVar.c(this.f2210b.get(1));
                    View viewB = gridLayoutManager.b(iC);
                    View viewB2 = gridLayoutManager.b(iC2);
                    int i = gridLayoutManager.I;
                    int i2 = iC / i;
                    int i3 = iC2 / i;
                    for (int i4 = i2; i4 <= i3; i4++) {
                        View viewB3 = gridLayoutManager.b(gridLayoutManager.I * i4);
                        if (viewB3 != null) {
                            int top = viewB3.getTop() + this.f2211c.c0.f2200d.a.top;
                            int bottom = viewB3.getBottom() - this.f2211c.c0.f2200d.a.bottom;
                            canvas.drawRect(i4 == i2 ? (viewB.getWidth() / 2) + viewB.getLeft() : 0, top, i4 == i3 ? (viewB2.getWidth() / 2) + viewB2.getLeft() : recyclerView.getWidth(), bottom, this.f2211c.c0.h);
                        }
                    }
                }
            }
        }
    }
}
