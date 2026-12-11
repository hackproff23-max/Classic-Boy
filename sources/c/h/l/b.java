package c.h.l;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public a a;

    public interface a {
    }

    public b(Context context) {
    }

    public View a(MenuItem menuItem) {
        return ((c.b.p.i.j.a) this).f602b.onCreateActionView();
    }

    public void a(a aVar) {
        if (this.a != null && aVar != null) {
            StringBuilder sbA = d.a.a.a.a.a("setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this ");
            sbA.append(getClass().getSimpleName());
            sbA.append(" instance while it is still in use somewhere else?");
            Log.w("ActionProvider(support)", sbA.toString());
        }
        this.a = aVar;
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        return false;
    }
}
