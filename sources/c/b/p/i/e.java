package c.b.p.i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.portableandroid.classicboy.EmuFunction;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExpandedMenuView f582e;
    public int f;
    public int g = 0;
    public int h;
    public m.a i;
    public a j;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f583b = -1;

        public a() {
            a();
        }

        public void a() {
            g gVar = e.this.f581d;
            i iVar = gVar.w;
            if (iVar != null) {
                gVar.a();
                ArrayList<i> arrayList = gVar.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i) == iVar) {
                        this.f583b = i;
                        return;
                    }
                }
            }
            this.f583b = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            g gVar = e.this.f581d;
            gVar.a();
            int size = gVar.j.size() - e.this.f;
            return this.f583b < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public i getItem(int i) {
            g gVar = e.this.f581d;
            gVar.a();
            ArrayList<i> arrayList = gVar.j;
            int i2 = i + e.this.f;
            int i3 = this.f583b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayList.get(i2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f580c.inflate(eVar.h, viewGroup, false);
            }
            ((n.a) view).a(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i) {
        this.h = i;
        this.f579b = context;
        this.f580c = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.j == null) {
            this.j = new a();
        }
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // c.b.p.i.m
    public void a(Context context, g gVar) {
        LayoutInflater layoutInflaterFrom;
        a aVar;
        if (this.g == 0) {
            if (this.f579b != null) {
                this.f579b = context;
                if (this.f580c == null) {
                    layoutInflaterFrom = LayoutInflater.from(context);
                }
            }
            this.f581d = gVar;
            aVar = this.j;
            if (aVar != null) {
                aVar.notifyDataSetChanged();
            }
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.g);
        this.f579b = contextThemeWrapper;
        layoutInflaterFrom = LayoutInflater.from(contextThemeWrapper);
        this.f580c = layoutInflaterFrom;
        this.f581d = gVar;
        aVar = this.j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // c.b.p.i.m
    public void a(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f582e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // c.b.p.i.m
    public void a(g gVar, boolean z) {
        m.a aVar = this.i;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    @Override // c.b.p.i.m
    public void a(m.a aVar) {
        this.i = aVar;
    }

    @Override // c.b.p.i.m
    public void a(boolean z) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // c.b.p.i.m
    public boolean a(g gVar, i iVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public boolean a(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        h hVar = new h(rVar);
        g gVar = hVar.f593b;
        c.b.k.i.a aVar = new c.b.k.i.a(gVar.a);
        e eVar = new e(aVar.a.a, c.b.g.abc_list_menu_item_layout);
        hVar.f595d = eVar;
        eVar.i = hVar;
        g gVar2 = hVar.f593b;
        gVar2.a(eVar, gVar2.a);
        aVar.a(hVar.f595d.a(), hVar);
        View view = gVar.o;
        if (view != null) {
            aVar.a.g = view;
        } else {
            Drawable drawable = gVar.n;
            AlertController.b bVar = aVar.a;
            bVar.f80d = drawable;
            bVar.f = gVar.m;
        }
        aVar.a.r = hVar;
        c.b.k.i iVarA = aVar.a();
        hVar.f594c = iVarA;
        iVarA.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.f594c.getWindow().getAttributes();
        attributes.type = EmuFunction.CB_SIGNAL_GROUP_SETTING;
        attributes.flags |= AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE;
        hVar.f594c.show();
        m.a aVar2 = this.i;
        if (aVar2 == null) {
            return true;
        }
        aVar2.a(rVar);
        return true;
    }

    @Override // c.b.p.i.m
    public int b() {
        return 0;
    }

    @Override // c.b.p.i.m
    public boolean b(g gVar, i iVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public boolean d() {
        return false;
    }

    @Override // c.b.p.i.m
    public Parcelable e() {
        if (this.f582e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f582e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f581d.a(this.j.getItem(i), this, 0);
    }
}
