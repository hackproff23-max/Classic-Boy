package d.b.a.b.x;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class g<S> extends w<S> {
    public static final Object h0 = "MONTHS_VIEW_GROUP_TAG";
    public static final Object i0 = "NAVIGATION_PREV_TAG";
    public static final Object j0 = "NAVIGATION_NEXT_TAG";
    public static final Object k0 = "SELECTOR_TOGGLE_TAG";
    public int X;
    public d.b.a.b.x.d<S> Y;
    public d.b.a.b.x.a Z;
    public r a0;
    public d b0;
    public d.b.a.b.x.c c0;
    public RecyclerView d0;
    public RecyclerView e0;
    public View f0;
    public View g0;

    public class a extends c.h.l.a {
        public a(g gVar) {
        }

        @Override // c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
            bVar.a((Object) null);
        }
    }

    public class b extends LinearLayoutManager {
        public final /* synthetic */ int H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i, boolean z, int i2) {
            super(i, z);
            this.H = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void a(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.H == 0) {
                iArr[0] = g.this.e0.getWidth();
                iArr[1] = g.this.e0.getWidth();
            } else {
                iArr[0] = g.this.e0.getHeight();
                iArr[1] = g.this.e0.getHeight();
            }
        }
    }

    public class c implements e {
        public c() {
        }
    }

    public enum d {
        DAY,
        YEAR
    }

    public interface e {
    }

    public static int b(Context context) {
        return context.getResources().getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_day_height);
    }

    public LinearLayoutManager F() {
        return (LinearLayoutManager) this.e0.getLayoutManager();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0135, code lost:
    
        r13 = new c.s.d.p();
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View a(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.b.a.b.x.g.a(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void a(d dVar) {
        this.b0 = dVar;
        if (dVar == d.YEAR) {
            this.d0.getLayoutManager().h(((y) this.d0.getAdapter()).c(this.a0.f2226e));
            this.f0.setVisibility(0);
            this.g0.setVisibility(8);
        } else if (dVar == d.DAY) {
            this.f0.setVisibility(8);
            this.g0.setVisibility(0);
            a(this.a0);
        }
    }

    public void a(r rVar) {
        RecyclerView recyclerView;
        int i;
        u uVar = (u) this.e0.getAdapter();
        int iB = uVar.f2233c.f2186b.b(rVar);
        int iA = iB - uVar.a(this.a0);
        boolean z = Math.abs(iA) > 3;
        boolean z2 = iA > 0;
        this.a0 = rVar;
        if (!z || !z2) {
            recyclerView = this.e0;
            if (z) {
                i = iB + 3;
            }
            recyclerView.smoothScrollToPosition(iB);
        }
        recyclerView = this.e0;
        i = iB - 3;
        recyclerView.scrollToPosition(i);
        recyclerView = this.e0;
        recyclerView.smoothScrollToPosition(iB);
    }

    @Override // androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.X = bundle.getInt("THEME_RES_ID_KEY");
        this.Y = (d.b.a.b.x.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.Z = (d.b.a.b.x.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.a0 = (r) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.X);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.Y);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Z);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.a0);
    }
}
