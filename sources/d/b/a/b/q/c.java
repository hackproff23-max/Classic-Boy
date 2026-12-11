package d.b.a.b.q;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import c.b.p.i.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends c.b.p.i.g {
    public c(Context context) {
        super(context);
    }

    @Override // c.b.p.i.g
    public MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 > 5) {
            throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
        }
        j();
        MenuItem menuItemA = super.a(i, i2, i3, charSequence);
        ((i) menuItemA).b(true);
        i();
        return menuItemA;
    }

    @Override // c.b.p.i.g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }
}
