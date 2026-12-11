package d.b.a.b.x;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;

/* JADX INFO: loaded from: classes.dex */
public class u extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.b.a.b.x.a f2233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<?> f2234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g.e f2235e;
    public final int f;

    public static class a extends RecyclerView.d0 {
        public final TextView t;
        public final MaterialCalendarGridView u;

        public a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(d.b.a.b.f.month_title);
            this.t = textView;
            c.h.l.p.a((View) textView, true);
            this.u = (MaterialCalendarGridView) linearLayout.findViewById(d.b.a.b.f.month_grid);
            if (z) {
                return;
            }
            this.t.setVisibility(8);
        }
    }

    public u(Context context, d<?> dVar, d.b.a.b.x.a aVar, g.e eVar) {
        r rVar = aVar.f2186b;
        r rVar2 = aVar.f2187c;
        r rVar3 = aVar.f2188d;
        if (rVar.compareTo(rVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (rVar3.compareTo(rVar2) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f = (g.b(context) * s.f) + (n.c(context) ? context.getResources().getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_day_height) : 0);
        this.f2233c = aVar;
        this.f2234d = dVar;
        this.f2235e = eVar;
        a(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2233c.g;
    }

    public int a(r rVar) {
        return this.f2233c.f2186b.b(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long a(int i) {
        return this.f2233c.f2186b.a(i).f2223b.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.d0 a(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(d.b.a.b.h.mtrl_calendar_month_labeled, viewGroup, false);
        if (!n.c(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f));
        return new a(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void a(RecyclerView.d0 d0Var, int i) {
        a aVar = (a) d0Var;
        r rVarA = this.f2233c.f2186b.a(i);
        aVar.t.setText(rVarA.f2224c);
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.u.findViewById(d.b.a.b.f.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !rVarA.equals(materialCalendarGridView.getAdapter().f2227b)) {
            s sVar = new s(rVarA, this.f2234d, this.f2233c);
            materialCalendarGridView.setNumColumns(rVarA.f);
            materialCalendarGridView.setAdapter((ListAdapter) sVar);
        } else {
            materialCalendarGridView.getAdapter().notifyDataSetChanged();
        }
        materialCalendarGridView.setOnItemClickListener(new t(this, materialCalendarGridView));
    }

    public r c(int i) {
        return this.f2233c.f2186b.a(i);
    }
}
