package c.b.p.i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f586c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f588e;
    public final LayoutInflater f;
    public final int g;

    public f(g gVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f588e = z;
        this.f = layoutInflater;
        this.f585b = gVar;
        this.g = i;
        a();
    }

    public void a() {
        g gVar = this.f585b;
        i iVar = gVar.w;
        if (iVar != null) {
            gVar.a();
            ArrayList<i> arrayList = gVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) == iVar) {
                    this.f586c = i;
                    return;
                }
            }
        }
        this.f586c = -1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayListD;
        if (this.f588e) {
            g gVar = this.f585b;
            gVar.a();
            arrayListD = gVar.j;
        } else {
            arrayListD = this.f585b.d();
        }
        int i = this.f586c;
        int size = arrayListD.size();
        return i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public i getItem(int i) {
        ArrayList<i> arrayListD;
        if (this.f588e) {
            g gVar = this.f585b;
            gVar.a();
            arrayListD = gVar.j;
        } else {
            arrayListD = this.f585b.d();
        }
        int i2 = this.f586c;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListD.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f.inflate(this.g, viewGroup, false);
        }
        int i2 = getItem(i).f596b;
        int i3 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f585b.e() && i2 != (i3 >= 0 ? getItem(i3).f596b : i2));
        n.a aVar = (n.a) view;
        if (this.f587d) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.a(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
