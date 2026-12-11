package c.r;

import android.os.Bundle;
import android.view.View;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import c.s.d.u;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class k extends u {
    public final RecyclerView f;
    public final c.h.l.a g;
    public final c.h.l.a h;

    public class a extends c.h.l.a {
        public a() {
        }

        @Override // c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            Preference preferenceC;
            k.this.g.a(view, bVar);
            int childAdapterPosition = k.this.f.getChildAdapterPosition(view);
            RecyclerView.g adapter = k.this.f.getAdapter();
            if ((adapter instanceof g) && (preferenceC = ((g) adapter).c(childAdapterPosition)) != null) {
                preferenceC.a(bVar);
            }
        }

        @Override // c.h.l.a
        public boolean a(View view, int i, Bundle bundle) {
            return k.this.g.a(view, i, bundle);
        }
    }

    public k(RecyclerView recyclerView) {
        super(recyclerView);
        this.g = this.f1440e;
        this.h = new a();
        this.f = recyclerView;
    }

    @Override // c.s.d.u
    public c.h.l.a a() {
        return this.h;
    }
}
