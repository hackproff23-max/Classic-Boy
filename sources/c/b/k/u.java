package c.b.k;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import c.b.q.d0;
import c.b.q.z0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class u extends c.b.k.a {
    public d0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Window.Callback f488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f490e;
    public ArrayList<c.b.k.a.b> f = new ArrayList<>();
    public final Runnable g = new a();
    public final Toolbar.f h = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVar = u.this;
            Menu menuI = uVar.i();
            c.b.p.i.g gVar = menuI instanceof c.b.p.i.g ? (c.b.p.i.g) menuI : null;
            if (gVar != null) {
                gVar.j();
            }
            try {
                menuI.clear();
                if (!uVar.f488c.onCreatePanelMenu(0, menuI) || !uVar.f488c.onPreparePanel(0, null, menuI)) {
                    menuI.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.i();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements c.b.p.i.m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f492b;

        public c() {
        }

        @Override // c.b.p.i.m.a
        public void a(c.b.p.i.g gVar, boolean z) {
            if (this.f492b) {
                return;
            }
            this.f492b = true;
            u.this.a.g();
            Window.Callback callback = u.this.f488c;
            if (callback != null) {
                callback.onPanelClosed(108, gVar);
            }
            this.f492b = false;
        }

        @Override // c.b.p.i.m.a
        public boolean a(c.b.p.i.g gVar) {
            Window.Callback callback = u.this.f488c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, gVar);
            return true;
        }
    }

    public final class d implements c.b.p.i.g.a {
        public d() {
        }

        @Override // c.b.p.i.g.a
        public void a(c.b.p.i.g gVar) {
            u uVar = u.this;
            if (uVar.f488c != null) {
                if (uVar.a.b()) {
                    u.this.f488c.onPanelClosed(108, gVar);
                } else if (u.this.f488c.onPreparePanel(0, null, gVar)) {
                    u.this.f488c.onMenuOpened(108, gVar);
                }
            }
        }

        @Override // c.b.p.i.g.a
        public boolean a(c.b.p.i.g gVar, MenuItem menuItem) {
            return false;
        }
    }

    public class e extends c.b.p.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(u.this.a.k()) : this.f556b.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean zOnPreparePanel = this.f556b.onPreparePanel(i, view, menu);
            if (zOnPreparePanel) {
                u uVar = u.this;
                if (!uVar.f487b) {
                    uVar.a.e();
                    u.this.f487b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    public u(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.a = new z0(toolbar, false);
        e eVar = new e(callback);
        this.f488c = eVar;
        this.a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(this.h);
        this.a.setWindowTitle(charSequence);
    }

    @Override // c.b.k.a
    public void a(int i) {
        this.a.setIcon(i);
    }

    @Override // c.b.k.a
    public void a(Configuration configuration) {
    }

    @Override // c.b.k.a
    public void a(Drawable drawable) {
        this.a.a(drawable);
    }

    @Override // c.b.k.a
    public void a(CharSequence charSequence) {
        this.a.setWindowTitle(charSequence);
    }

    @Override // c.b.k.a
    public void a(boolean z) {
        if (z == this.f490e) {
            return;
        }
        this.f490e = z;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).a(z);
        }
    }

    @Override // c.b.k.a
    public boolean a() {
        return this.a.c();
    }

    @Override // c.b.k.a
    public boolean a(int i, KeyEvent keyEvent) {
        Menu menuI = i();
        if (menuI == null) {
            return false;
        }
        menuI.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuI.performShortcut(i, keyEvent, 0);
    }

    @Override // c.b.k.a
    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.a.d();
        }
        return true;
    }

    @Override // c.b.k.a
    public void b(boolean z) {
    }

    @Override // c.b.k.a
    public boolean b() {
        if (!this.a.n()) {
            return false;
        }
        this.a.collapseActionView();
        return true;
    }

    @Override // c.b.k.a
    public int c() {
        return this.a.h();
    }

    @Override // c.b.k.a
    public void c(boolean z) {
        this.a.c(((z ? 4 : 0) & 4) | (this.a.h() & (-5)));
    }

    @Override // c.b.k.a
    public Context d() {
        return this.a.k();
    }

    @Override // c.b.k.a
    public void d(boolean z) {
        this.a.c(((z ? 2 : 0) & 2) | (this.a.h() & (-3)));
    }

    @Override // c.b.k.a
    public void e() {
        this.a.a(8);
    }

    @Override // c.b.k.a
    public void e(boolean z) {
    }

    @Override // c.b.k.a
    public boolean f() {
        this.a.j().removeCallbacks(this.g);
        c.h.l.p.a(this.a.j(), this.g);
        return true;
    }

    @Override // c.b.k.a
    public void g() {
        this.a.j().removeCallbacks(this.g);
    }

    @Override // c.b.k.a
    public boolean h() {
        return this.a.d();
    }

    public final Menu i() {
        if (!this.f489d) {
            this.a.a(new c(), new d());
            this.f489d = true;
        }
        return this.a.i();
    }
}
