package c.b.q;

import android.R;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class y0 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.p.i.a f777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f778c;

    public y0(z0 z0Var) {
        this.f778c = z0Var;
        this.f777b = new c.b.p.i.a(this.f778c.a.getContext(), 0, R.id.home, 0, this.f778c.i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        z0 z0Var = this.f778c;
        Window.Callback callback = z0Var.l;
        if (callback == null || !z0Var.m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f777b);
    }
}
