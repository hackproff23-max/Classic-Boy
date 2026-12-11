package c.b.p.i;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import c.b.q.c.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutInflater f564e;
    public m.a f;
    public int g;
    public int h;
    public n i;
    public int j;

    public b(Context context, int i, int i2) {
        this.f561b = context;
        this.f564e = LayoutInflater.from(context);
        this.g = i;
        this.h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a(i iVar, View view, ViewGroup viewGroup) {
        n.a aVar = view instanceof n.a ? (n.a) view : (n.a) this.f564e.inflate(this.h, viewGroup, false);
        c.b.q.c cVar = (c.b.q.c) this;
        aVar.a(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) cVar.i);
        if (cVar.y == null) {
            cVar.y = cVar.new b();
        }
        actionMenuItemView.setPopupCallback(cVar.y);
        return (View) aVar;
    }

    @Override // c.b.p.i.m
    public void a(m.a aVar) {
        this.f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.p.i.m
    public void a(boolean z) {
        int i;
        boolean z2;
        ViewGroup viewGroup = (ViewGroup) this.i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f563d;
        if (gVar != null) {
            gVar.a();
            ArrayList<i> arrayListD = this.f563d.d();
            int size = arrayListD.size();
            i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i iVar = arrayListD.get(i2);
                if (iVar.d()) {
                    View childAt = viewGroup.getChildAt(i);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View viewA = a(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        viewA.setPressed(false);
                        viewA.jumpDrawablesToCurrentState();
                    }
                    if (viewA != childAt) {
                        ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewA);
                        }
                        ((ViewGroup) this.i).addView(viewA, i);
                    }
                    i++;
                }
            }
        } else {
            i = 0;
        }
        while (i < viewGroup.getChildCount()) {
            if (viewGroup.getChildAt(i) == ((c.b.q.c) this).k) {
                z2 = false;
            } else {
                viewGroup.removeViewAt(i);
                z2 = true;
            }
            if (!z2) {
                i++;
            }
        }
    }

    @Override // c.b.p.i.m
    public boolean a(g gVar, i iVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public boolean a(r rVar) {
        m.a aVar = this.f;
        if (aVar != null) {
            return aVar.a(rVar);
        }
        return false;
    }

    @Override // c.b.p.i.m
    public int b() {
        return this.j;
    }

    @Override // c.b.p.i.m
    public boolean b(g gVar, i iVar) {
        return false;
    }
}
