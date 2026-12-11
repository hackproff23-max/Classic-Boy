package c.b.p;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import c.b.p.i.o;
import c.e.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends ActionMode {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.p.a f535b;

    public static class a implements c.b.p.a.InterfaceC0013a {
        public final ActionMode.Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f537c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final j<Menu, Menu> f538d = new j<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f536b = context;
            this.a = callback;
        }

        public final Menu a(Menu menu) {
            Menu orDefault = this.f538d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            o oVar = new o(this.f536b, (c.h.g.a.a) menu);
            this.f538d.put(menu, oVar);
            return oVar;
        }

        @Override // c.b.p.a.InterfaceC0013a
        public void a(c.b.p.a aVar) {
            this.a.onDestroyActionMode(b(aVar));
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean a(c.b.p.a aVar, Menu menu) {
            return this.a.onPrepareActionMode(b(aVar), a(menu));
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean a(c.b.p.a aVar, MenuItem menuItem) {
            return this.a.onActionItemClicked(b(aVar), new c.b.p.i.j(this.f536b, (c.h.g.a.b) menuItem));
        }

        public ActionMode b(c.b.p.a aVar) {
            int size = this.f537c.size();
            for (int i = 0; i < size; i++) {
                e eVar = this.f537c.get(i);
                if (eVar != null && eVar.f535b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f536b, aVar);
            this.f537c.add(eVar2);
            return eVar2;
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean b(c.b.p.a aVar, Menu menu) {
            return this.a.onCreateActionMode(b(aVar), a(menu));
        }
    }

    public e(Context context, c.b.p.a aVar) {
        this.a = context;
        this.f535b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f535b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f535b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.a, (c.h.g.a.a) this.f535b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f535b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f535b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f535b.f527b;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f535b.f();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f535b.f528c;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f535b.g();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f535b.h();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f535b.a(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f535b.a(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f535b.a(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f535b.f527b = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f535b.b(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f535b.b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f535b.a(z);
    }
}
