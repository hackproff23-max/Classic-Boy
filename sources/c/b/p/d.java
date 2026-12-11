package c.b.p;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements c.b.p.i.g.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContextView f534e;
    public a.InterfaceC0013a f;
    public WeakReference<View> g;
    public boolean h;
    public c.b.p.i.g i;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0013a interfaceC0013a, boolean z) {
        this.f533d = context;
        this.f534e = actionBarContextView;
        this.f = interfaceC0013a;
        c.b.p.i.g gVar = new c.b.p.i.g(actionBarContextView.getContext());
        gVar.l = 1;
        this.i = gVar;
        gVar.f592e = this;
    }

    @Override // c.b.p.a
    public void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f534e.sendAccessibilityEvent(32);
        this.f.a(this);
    }

    @Override // c.b.p.a
    public void a(int i) {
        this.f534e.setSubtitle(this.f533d.getString(i));
    }

    @Override // c.b.p.a
    public void a(View view) {
        this.f534e.setCustomView(view);
        this.g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // c.b.p.i.g.a
    public void a(c.b.p.i.g gVar) {
        g();
        c.b.q.c cVar = this.f534e.f625e;
        if (cVar != null) {
            cVar.h();
        }
    }

    @Override // c.b.p.a
    public void a(CharSequence charSequence) {
        this.f534e.setSubtitle(charSequence);
    }

    @Override // c.b.p.a
    public void a(boolean z) {
        this.f528c = z;
        this.f534e.setTitleOptional(z);
    }

    @Override // c.b.p.i.g.a
    public boolean a(c.b.p.i.g gVar, MenuItem menuItem) {
        return this.f.a(this, menuItem);
    }

    @Override // c.b.p.a
    public View b() {
        WeakReference<View> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // c.b.p.a
    public void b(int i) {
        this.f534e.setTitle(this.f533d.getString(i));
    }

    @Override // c.b.p.a
    public void b(CharSequence charSequence) {
        this.f534e.setTitle(charSequence);
    }

    @Override // c.b.p.a
    public Menu c() {
        return this.i;
    }

    @Override // c.b.p.a
    public MenuInflater d() {
        return new f(this.f534e.getContext());
    }

    @Override // c.b.p.a
    public CharSequence e() {
        return this.f534e.getSubtitle();
    }

    @Override // c.b.p.a
    public CharSequence f() {
        return this.f534e.getTitle();
    }

    @Override // c.b.p.a
    public void g() {
        this.f.a(this, this.i);
    }

    @Override // c.b.p.a
    public boolean h() {
        return this.f534e.s;
    }
}
