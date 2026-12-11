package c.b.q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public interface d0 {
    c.h.l.u a(int i, long j);

    void a(int i);

    void a(Drawable drawable);

    void a(Menu menu, c.b.p.i.m.a aVar);

    void a(c.b.p.i.m.a aVar, c.b.p.i.g.a aVar2);

    void a(q0 q0Var);

    void a(boolean z);

    boolean a();

    void b(int i);

    void b(boolean z);

    boolean b();

    void c(int i);

    boolean c();

    void collapseActionView();

    boolean d();

    void e();

    boolean f();

    void g();

    CharSequence getTitle();

    int h();

    Menu i();

    ViewGroup j();

    Context k();

    int l();

    void m();

    boolean n();

    void o();

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
