package d.b.a.b.x;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class y extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g<?> f2238c;

    public static class a extends RecyclerView.d0 {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public y(g<?> gVar) {
        this.f2238c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2238c.Z.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.d0 a(ViewGroup viewGroup, int i) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(d.b.a.b.h.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void a(RecyclerView.d0 d0Var, int i) {
        a aVar = (a) d0Var;
        int i2 = this.f2238c.Z.f2186b.f2226e + i;
        String string = aVar.t.getContext().getString(d.b.a.b.j.mtrl_picker_navigate_to_year_description);
        aVar.t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        aVar.t.setContentDescription(String.format(string, Integer.valueOf(i2)));
        c cVar = this.f2238c.c0;
        Calendar calendarF = d.b.a.a.b.l.o.f();
        b bVar = calendarF.get(1) == i2 ? cVar.f : cVar.f2200d;
        Iterator<Long> it = this.f2238c.Y.d().iterator();
        while (it.hasNext()) {
            calendarF.setTimeInMillis(it.next().longValue());
            if (calendarF.get(1) == i2) {
                bVar = cVar.f2201e;
            }
        }
        bVar.a(aVar.t);
        aVar.t.setOnClickListener(new x(this, i2));
    }

    public int c(int i) {
        return i - this.f2238c.Z.f2186b.f2226e;
    }
}
