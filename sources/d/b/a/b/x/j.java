package d.b.a.b.x;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public class j extends RecyclerView.t {
    public final /* synthetic */ u a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2214c;

    public j(g gVar, u uVar, MaterialButton materialButton) {
        this.f2214c = gVar;
        this.a = uVar;
        this.f2213b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f2213b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManagerF = this.f2214c.F();
        int iV = i < 0 ? linearLayoutManagerF.v() : linearLayoutManagerF.w();
        this.f2214c.a0 = this.a.c(iV);
        this.f2213b.setText(this.a.f2233c.f2186b.a(iV).f2224c);
    }
}
