package d.b.a.b.x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i extends c.h.l.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2212d;

    public i(g gVar) {
        this.f2212d = gVar;
    }

    @Override // c.h.l.a
    public void a(View view, c.h.l.z.b bVar) {
        g gVar;
        int i;
        this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        if (this.f2212d.g0.getVisibility() == 0) {
            gVar = this.f2212d;
            i = d.b.a.b.j.mtrl_picker_toggle_to_year_selection;
        } else {
            gVar = this.f2212d;
            i = d.b.a.b.j.mtrl_picker_toggle_to_day_selection;
        }
        bVar.a((CharSequence) gVar.a(i));
    }
}
