package c.b.p.i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.e.j<c.h.g.a.b, MenuItem> f565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.e.j<c.h.g.a.c, SubMenu> f566c;

    public c(Context context) {
        this.a = context;
    }

    public final MenuItem a(MenuItem menuItem) {
        if (!(menuItem instanceof c.h.g.a.b)) {
            return menuItem;
        }
        c.h.g.a.b bVar = (c.h.g.a.b) menuItem;
        if (this.f565b == null) {
            this.f565b = new c.e.j<>();
        }
        MenuItem orDefault = this.f565b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        j jVar = new j(this.a, bVar);
        this.f565b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu a(SubMenu subMenu) {
        if (!(subMenu instanceof c.h.g.a.c)) {
            return subMenu;
        }
        c.h.g.a.c cVar = (c.h.g.a.c) subMenu;
        if (this.f566c == null) {
            this.f566c = new c.e.j<>();
        }
        SubMenu subMenu2 = this.f566c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.a, cVar);
        this.f566c.put(cVar, sVar);
        return sVar;
    }
}
