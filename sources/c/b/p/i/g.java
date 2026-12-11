package c.b.p.i;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import c.h.l.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g implements c.h.g.a.a {
    public static final int[] z = {1, 4, 5, 3, 2, 0};
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f592e;
    public CharSequence m;
    public Drawable n;
    public View o;
    public i w;
    public boolean y;
    public int l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public boolean t = false;
    public ArrayList<i> u = new ArrayList<>();
    public CopyOnWriteArrayList<WeakReference<m>> v = new CopyOnWriteArrayList<>();
    public boolean x = false;
    public ArrayList<i> f = new ArrayList<>();
    public ArrayList<i> g = new ArrayList<>();
    public boolean h = true;
    public ArrayList<i> i = new ArrayList<>();
    public ArrayList<i> j = new ArrayList<>();
    public boolean k = true;

    public interface a {
        void a(g gVar);

        boolean a(g gVar, MenuItem menuItem);
    }

    public interface b {
        boolean a(i iVar);
    }

    public g(Context context) {
        boolean z2 = false;
        this.a = context;
        this.f589b = context.getResources();
        if (this.f589b.getConfiguration().keyboard != 1 && t.c(ViewConfiguration.get(this.a), this.a)) {
            z2 = true;
        }
        this.f591d = z2;
    }

    public MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = z;
            if (i5 < iArr.length) {
                int i6 = (iArr[i5] << 16) | (65535 & i3);
                i iVar = new i(this, i, i2, i3, i6, charSequence, this.l);
                ArrayList<i> arrayList = this.f;
                int size = arrayList.size();
                do {
                    size--;
                    if (size < 0) {
                        i4 = 0;
                    }
                    arrayList.add(i4, iVar);
                    b(true);
                    return iVar;
                } while (arrayList.get(size).f598d > i6);
                i4 = size + 1;
                arrayList.add(i4, iVar);
                b(true);
                return iVar;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public i a(int i, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.u;
        arrayList.clear();
        a(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zF = f();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = arrayList.get(i2);
            char c2 = zF ? iVar.j : iVar.h;
            if ((c2 == keyData.meta[0] && (metaState & 2) == 0) || ((c2 == keyData.meta[2] && (metaState & 2) != 0) || (zF && c2 == '\b' && i == 67))) {
                return iVar;
            }
        }
        return null;
    }

    public void a() {
        ArrayList<i> arrayListD = d();
        if (this.k) {
            boolean zD = false;
            for (WeakReference<m> weakReference : this.v) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    this.v.remove(weakReference);
                } else {
                    zD |= mVar.d();
                }
            }
            if (zD) {
                this.i.clear();
                this.j.clear();
                int size = arrayListD.size();
                for (int i = 0; i < size; i++) {
                    i iVar = arrayListD.get(i);
                    (iVar.d() ? this.i : this.j).add(iVar);
                }
            } else {
                this.i.clear();
                this.j.clear();
                this.j.addAll(d());
            }
            this.k = false;
        }
    }

    public final void a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = this.f589b;
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = resources.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = c.h.e.a.c(this.a, i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        b(false);
    }

    public final void a(int i, boolean z2) {
        if (i < 0 || i >= this.f.size()) {
            return;
        }
        this.f.remove(i);
        if (z2) {
            b(true);
        }
    }

    public void a(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(b());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).a(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void a(a aVar) {
        this.f592e = aVar;
    }

    public void a(m mVar) {
        for (WeakReference<m> weakReference : this.v) {
            m mVar2 = weakReference.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.v.remove(weakReference);
            }
        }
    }

    public void a(m mVar, Context context) {
        this.v.add(new WeakReference<>(mVar));
        mVar.a(context, this);
        this.k = true;
    }

    public void a(List<i> list, int i, KeyEvent keyEvent) {
        boolean zF = f();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f.size();
            for (int i2 = 0; i2 < size; i2++) {
                i iVar = this.f.get(i2);
                if (iVar.hasSubMenu()) {
                    iVar.o.a(list, i, keyEvent);
                }
                char c2 = zF ? iVar.j : iVar.h;
                if (((modifiers & 69647) == ((zF ? iVar.k : iVar.i) & 69647)) && c2 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c2 == cArr[0] || c2 == cArr[2] || (zF && c2 == '\b' && i == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    public final void a(boolean z2) {
        if (this.t) {
            return;
        }
        this.t = true;
        for (WeakReference<m> weakReference : this.v) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.v.remove(weakReference);
            } else {
                mVar.a(this, z2);
            }
        }
        this.t = false;
    }

    public boolean a(MenuItem menuItem, int i) {
        return a(menuItem, (m) null, i);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db A[PHI: r1
      0x00db: PHI (r1v13 boolean) = (r1v12 boolean), (r1v11 boolean), (r1v15 boolean) binds: [B:68:0x00d9, B:43:0x0073, B:36:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b7 A[SYNTHETIC] */
    public boolean a(MenuItem menuItem, m mVar, int i) {
        c.h.l.b bVar;
        boolean zExpandActionView;
        c.h.l.b bVar2;
        boolean z2;
        r rVar;
        m mVar2;
        i iVar = (i) menuItem;
        boolean zA = false;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = iVar.p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(iVar)) {
            g gVar = iVar.n;
            if (gVar.a(gVar, iVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = iVar.g;
                if (intent != null) {
                    try {
                        iVar.n.a.startActivity(intent);
                    } catch (ActivityNotFoundException e2) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e2);
                        bVar = iVar.A;
                        if (bVar == null) {
                        }
                        zExpandActionView = false;
                        bVar2 = iVar.A;
                        if (bVar2 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (iVar.c()) {
                            zExpandActionView |= iVar.expandActionView();
                            if (zExpandActionView) {
                                a(true);
                            }
                        } else if (iVar.hasSubMenu()) {
                            if ((i & 4) == 0) {
                                a(false);
                            }
                            if (!iVar.hasSubMenu()) {
                                r rVar2 = new r(this.a, this, iVar);
                                iVar.o = rVar2;
                                rVar2.setHeaderTitle(iVar.f599e);
                            }
                            rVar = iVar.o;
                            if (z2) {
                                j.a aVar = (j.a) bVar2;
                                aVar.f602b.onPrepareSubMenu(j.this.a(rVar));
                            }
                            if (!this.v.isEmpty()) {
                                if (mVar != null) {
                                }
                                for (WeakReference<m> weakReference : this.v) {
                                    mVar2 = weakReference.get();
                                    if (mVar2 == null) {
                                        this.v.remove(weakReference);
                                    } else if (!zA) {
                                        zA = mVar2.a(rVar);
                                    }
                                }
                            }
                            zExpandActionView |= zA;
                            if (!zExpandActionView) {
                                a(true);
                            }
                        } else {
                            if ((i & 4) == 0) {
                                a(false);
                            }
                            if (!iVar.hasSubMenu()) {
                                r rVar3 = new r(this.a, this, iVar);
                                iVar.o = rVar3;
                                rVar3.setHeaderTitle(iVar.f599e);
                            }
                            rVar = iVar.o;
                            if (z2) {
                                j.a aVar2 = (j.a) bVar2;
                                aVar2.f602b.onPrepareSubMenu(j.this.a(rVar));
                            }
                            if (!this.v.isEmpty()) {
                                zA = mVar != null ? mVar.a(rVar) : false;
                                while (r8.hasNext()) {
                                    mVar2 = weakReference.get();
                                    if (mVar2 == null) {
                                        this.v.remove(weakReference);
                                    } else if (!zA) {
                                        zA = mVar2.a(rVar);
                                    }
                                }
                            }
                            zExpandActionView |= zA;
                            if (!zExpandActionView) {
                                a(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    bVar = iVar.A;
                    if (bVar == null && ((j.a) bVar).f602b.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        bVar2 = iVar.A;
        if (bVar2 == null && ((j.a) bVar2).f602b.hasSubMenu()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (iVar.c()) {
            zExpandActionView |= iVar.expandActionView();
            if (zExpandActionView) {
                a(true);
            }
        } else if (iVar.hasSubMenu() || z2) {
            if ((i & 4) == 0) {
                a(false);
            }
            if (!iVar.hasSubMenu()) {
                r rVar4 = new r(this.a, this, iVar);
                iVar.o = rVar4;
                rVar4.setHeaderTitle(iVar.f599e);
            }
            rVar = iVar.o;
            if (z2) {
                j.a aVar3 = (j.a) bVar2;
                aVar3.f602b.onPrepareSubMenu(j.this.a(rVar));
            }
            if (!this.v.isEmpty()) {
                if (mVar != null) {
                }
                while (r8.hasNext()) {
                    mVar2 = weakReference.get();
                    if (mVar2 == null) {
                        this.v.remove(weakReference);
                    } else if (!zA) {
                        zA = mVar2.a(rVar);
                    }
                }
            }
            zExpandActionView |= zA;
            if (!zExpandActionView) {
                a(true);
            }
        } else if ((i & 1) == 0) {
            a(true);
        }
        return zExpandActionView;
    }

    public boolean a(g gVar, MenuItem menuItem) {
        a aVar = this.f592e;
        return aVar != null && aVar.a(gVar, menuItem);
    }

    public boolean a(i iVar) {
        boolean zA = false;
        if (!this.v.isEmpty() && this.w == iVar) {
            j();
            for (WeakReference<m> weakReference : this.v) {
                m mVar = weakReference.get();
                if (mVar != null) {
                    zA = mVar.a(this, iVar);
                    if (zA) {
                        break;
                    }
                } else {
                    this.v.remove(weakReference);
                }
            }
            i();
            if (zA) {
                this.w = null;
            }
        }
        return zA;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.f589b.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.f589b.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = a(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f589b.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f589b.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        i iVar = (i) a(i, i2, i3, charSequence);
        r rVar = new r(this.a, this, iVar);
        iVar.o = rVar;
        rVar.setHeaderTitle(iVar.f599e);
        return rVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public String b() {
        return "android:menu:actionviewstates";
    }

    public void b(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).b(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(b(), sparseArray);
        }
    }

    public void b(boolean z2) {
        if (this.p) {
            this.q = true;
            if (z2) {
                this.r = true;
                return;
            }
            return;
        }
        if (z2) {
            this.h = true;
            this.k = true;
        }
        if (this.v.isEmpty()) {
            return;
        }
        j();
        for (WeakReference<m> weakReference : this.v) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.v.remove(weakReference);
            } else {
                mVar.a(z2);
            }
        }
        i();
    }

    public boolean b(i iVar) {
        boolean zB = false;
        if (this.v.isEmpty()) {
            return false;
        }
        j();
        for (WeakReference<m> weakReference : this.v) {
            m mVar = weakReference.get();
            if (mVar != null) {
                zB = mVar.b(this, iVar);
                if (zB) {
                    break;
                }
            } else {
                this.v.remove(weakReference);
            }
        }
        i();
        if (zB) {
            this.w = iVar;
        }
        return zB;
    }

    public g c() {
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.w;
        if (iVar != null) {
            a(iVar);
        }
        this.f.clear();
        b(true);
    }

    public void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        b(false);
    }

    @Override // android.view.Menu
    public void close() {
        a(true);
    }

    public ArrayList<i> d() {
        if (!this.h) {
            return this.g;
        }
        this.g.clear();
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            i iVar = this.f.get(i);
            if (iVar.isVisible()) {
                this.g.add(iVar);
            }
        }
        this.h = false;
        this.k = true;
        return this.g;
    }

    public boolean e() {
        return this.x;
    }

    public boolean f() {
        return this.f590c;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.f.get(i2);
            if (iVar.a == i) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (menuItemFindItem = iVar.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g() {
        return this.f591d;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f.get(i);
    }

    public void h() {
        this.k = true;
        b(true);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.y) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        this.p = false;
        if (this.q) {
            this.q = false;
            b(this.r);
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return a(i, keyEvent) != null;
    }

    public void j() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return a(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        i iVarA = a(i, keyEvent);
        boolean zA = iVarA != null ? a(iVarA, (m) null, i2) : false;
        if ((i2 & 2) != 0) {
            a(true);
        }
        return zA;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.f.get(i2).f596b == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int size2 = this.f.size() - i2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= size2 || this.f.get(i2).f596b != i) {
                    break;
                }
                a(i2, false);
                i3 = i4;
            }
            b(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            if (this.f.get(i2).a == i) {
                a(i2, true);
            }
            i2++;
        }
        i2 = -1;
        a(i2, true);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z2, boolean z3) {
        int size = this.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.f.get(i2);
            if (iVar.f596b == i) {
                iVar.b(z3);
                iVar.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.x = z2;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z2) {
        int size = this.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.f.get(i2);
            if (iVar.f596b == i) {
                iVar.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z2) {
        int size = this.f.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.f.get(i2);
            if (iVar.f596b == i && iVar.d(z2)) {
                z3 = true;
            }
        }
        if (z3) {
            b(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f590c = z2;
        b(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f.size();
    }
}
