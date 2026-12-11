package c.i.a;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import c.b.q.r0;

/* JADX INFO: loaded from: classes.dex */
public class b extends Filter {
    public a a;

    public interface a {
    }

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return ((r0) this.a).b((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorA;
        r0 r0Var = (r0) this.a;
        if (r0Var == null) {
            throw null;
        }
        String string = charSequence == null ? "" : charSequence.toString();
        if (r0Var.m.getVisibility() == 0 && r0Var.m.getWindowVisibility() == 0) {
            try {
                cursorA = r0Var.a(r0Var.n, string, 50);
                if (cursorA != null) {
                    cursorA.getCount();
                } else {
                    cursorA = null;
                }
            } catch (RuntimeException e2) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e2);
            }
        } else {
            cursorA = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorA != null) {
            filterResults.count = cursorA.getCount();
            filterResults.values = cursorA;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.a;
        Cursor cursor = ((c.i.a.a) aVar).f1126d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((r0) aVar).a((Cursor) obj);
    }
}
