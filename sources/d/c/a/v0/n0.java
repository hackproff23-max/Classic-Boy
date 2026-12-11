package d.c.a.v0;

import android.app.AlertDialog;
import android.content.Context;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements d.c.a.l0.l.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.c.a.l0.n.b f2738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f2739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f2740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f2741e;
    public final /* synthetic */ f1 f;

    public n0(d.c.a.l0.n.b bVar, Context context, CharSequence charSequence, AlertDialog alertDialog, f1 f1Var) {
        this.f2738b = bVar;
        this.f2739c = context;
        this.f2740d = charSequence;
        this.f2741e = alertDialog;
        this.f = f1Var;
    }

    @Override // d.c.a.l0.l.a
    public void a(float f, float f2) {
    }

    @Override // d.c.a.l0.l.a
    public void a(int i, int i2) {
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ void a(int i, int i2, int i3) {
        d.c.a.l0.k.b(this, i, i2, i3);
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ void a(int i, boolean z) {
        d.c.a.l0.k.a(this, i, z);
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean z, int i) {
    }

    @Override // d.c.a.l0.l.a
    public void a(boolean[] zArr) {
        int i = this.f2738b.G;
        if (i > 8) {
            this.f2741e.setMessage(((Object) this.f2740d) + this.f2739c.getResources().getStringArray(R.array.gestureNames)[(i - 8) - 1]);
            ((d.c.a.l0.n.c) this.f).f2443b.H = i;
        }
    }

    @Override // d.c.a.l0.l.a
    public /* synthetic */ boolean b(int i, int i2, int i3) {
        return d.c.a.l0.k.a(this, i, i2, i3);
    }
}
