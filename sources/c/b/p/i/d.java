package c.b.p.i;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import c.b.q.f0;
import c.b.q.l0;
import c.b.q.m0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int C = c.b.g.abc_cascading_menu_item_layout;
    public PopupWindow.OnDismissListener A;
    public boolean B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f569e;
    public final int f;
    public final boolean g;
    public final Handler h;
    public View p;
    public View q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean x;
    public m.a y;
    public ViewTreeObserver z;
    public final List<g> i = new ArrayList();
    public final List<C0014d> j = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public final l0 m = new c();
    public int n = 0;
    public int o = 0;
    public boolean w = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.j.size() <= 0 || d.this.j.get(0).a.B) {
                return;
            }
            View view = d.this.q;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0014d> it = d.this.j.iterator();
            while (it.hasNext()) {
                it.next().a.c();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.z = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.z.removeGlobalOnLayoutListener(dVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements l0 {

        public class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0014d f573b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MenuItem f574c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ g f575d;

            public a(C0014d c0014d, MenuItem menuItem, g gVar) {
                this.f573b = c0014d;
                this.f574c = menuItem;
                this.f575d = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0014d c0014d = this.f573b;
                if (c0014d != null) {
                    d.this.B = true;
                    c0014d.f577b.a(false);
                    d.this.B = false;
                }
                if (this.f574c.isEnabled() && this.f574c.hasSubMenu()) {
                    this.f575d.a(this.f574c, 4);
                }
            }
        }

        public c() {
        }

        @Override // c.b.q.l0
        public void a(g gVar, MenuItem menuItem) {
            d.this.h.removeCallbacksAndMessages(null);
            int size = d.this.j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.j.get(i).f577b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            d.this.h.postAtTime(new a(i2 < d.this.j.size() ? d.this.j.get(i2) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // c.b.q.l0
        public void b(g gVar, MenuItem menuItem) {
            d.this.h.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: c.b.p.i.d$d, reason: collision with other inner class name */
    public static class C0014d {
        public final m0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f578c;

        public C0014d(m0 m0Var, g gVar, int i) {
            this.a = m0Var;
            this.f577b = gVar;
            this.f578c = i;
        }
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        this.f567c = context;
        this.p = view;
        this.f569e = i;
        this.f = i2;
        this.g = z;
        this.r = c.h.l.p.l(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f568d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(c.b.d.abc_config_prefDialogWidth));
        this.h = new Handler();
    }

    @Override // c.b.p.i.k
    public void a(int i) {
        if (this.n != i) {
            this.n = i;
            this.o = b.a.a.a.a.a(i, c.h.l.p.l(this.p));
        }
    }

    @Override // c.b.p.i.m
    public void a(Parcelable parcelable) {
    }

    @Override // c.b.p.i.k
    public void a(View view) {
        if (this.p != view) {
            this.p = view;
            this.o = b.a.a.a.a.a(this.n, c.h.l.p.l(view));
        }
    }

    @Override // c.b.p.i.k
    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // c.b.p.i.k
    public void a(g gVar) {
        gVar.a(this, this.f567c);
        if (a()) {
            c(gVar);
        } else {
            this.i.add(gVar);
        }
    }

    @Override // c.b.p.i.m
    public void a(g gVar, boolean z) {
        int i;
        int size = this.j.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (gVar == this.j.get(i2).f577b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < this.j.size()) {
            this.j.get(i3).f577b.a(false);
        }
        C0014d c0014dRemove = this.j.remove(i2);
        c0014dRemove.f577b.a(this);
        if (this.B) {
            m0 m0Var = c0014dRemove.a;
            if (m0Var == null) {
                throw null;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                m0Var.C.setExitTransition(null);
            }
            c0014dRemove.a.C.setAnimationStyle(0);
        }
        c0014dRemove.a.dismiss();
        int size2 = this.j.size();
        if (size2 > 0) {
            i = this.j.get(size2 - 1).f578c;
        } else {
            i = c.h.l.p.l(this.p) == 1 ? 0 : 1;
        }
        this.r = i;
        if (size2 != 0) {
            if (z) {
                this.j.get(0).f577b.a(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.y;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.z.removeGlobalOnLayoutListener(this.k);
            }
            this.z = null;
        }
        this.q.removeOnAttachStateChangeListener(this.l);
        this.A.onDismiss();
    }

    @Override // c.b.p.i.m
    public void a(m.a aVar) {
        this.y = aVar;
    }

    @Override // c.b.p.i.m
    public void a(boolean z) {
        Iterator<C0014d> it = this.j.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = it.next().a.f698d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((f) adapter).notifyDataSetChanged();
        }
    }

    @Override // c.b.p.i.p
    public boolean a() {
        return this.j.size() > 0 && this.j.get(0).a.a();
    }

    @Override // c.b.p.i.m
    public boolean a(r rVar) {
        for (C0014d c0014d : this.j) {
            if (rVar == c0014d.f577b) {
                c0014d.a.f698d.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        rVar.a(this, this.f567c);
        if (a()) {
            c(rVar);
        } else {
            this.i.add(rVar);
        }
        m.a aVar = this.y;
        if (aVar != null) {
            aVar.a(rVar);
        }
        return true;
    }

    @Override // c.b.p.i.k
    public void b(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // c.b.p.i.k
    public void b(boolean z) {
        this.w = z;
    }

    @Override // c.b.p.i.p
    public void c() {
        if (a()) {
            return;
        }
        Iterator<g> it = this.i.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
        this.i.clear();
        View view = this.p;
        this.q = view;
        if (view != null) {
            boolean z = this.z == null;
            ViewTreeObserver viewTreeObserver = this.q.getViewTreeObserver();
            this.z = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.k);
            }
            this.q.addOnAttachStateChangeListener(this.l);
        }
    }

    @Override // c.b.p.i.k
    public void c(int i) {
        this.t = true;
        this.v = i;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:72:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ab A[PHI: r4
      0x01ab: PHI (r4v14 int) = (r4v13 int), (r4v5 int) binds: [B:82:0x01a7, B:78:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad A[PHI: r4
      0x01ad: PHI (r4v15 int) = (r4v5 int), (r4v16 int) binds: [B:81:0x01a5, B:80:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3  */
    public final void c(g gVar) {
        C0014d c0014d;
        Rect rect;
        Rect rect2;
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        Method method;
        MenuItem item;
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f567c);
        f fVar2 = new f(gVar, layoutInflaterFrom, this.g, C);
        if (!a() && this.w) {
            fVar2.f587d = true;
        } else if (a()) {
            fVar2.f587d = k.b(gVar);
        }
        View childAt = null;
        int iA = k.a(fVar2, null, this.f567c, this.f568d);
        m0 m0Var = new m0(this.f567c, null, this.f569e, this.f);
        m0Var.G = this.m;
        m0Var.t = this;
        m0Var.C.setOnDismissListener(this);
        m0Var.s = this.p;
        m0Var.m = this.o;
        m0Var.a(true);
        m0Var.C.setInputMethodMode(2);
        m0Var.a(fVar2);
        m0Var.d(iA);
        m0Var.m = this.o;
        if (this.j.size() > 0) {
            List<C0014d> list = this.j;
            c0014d = list.get(list.size() - 1);
            g gVar2 = c0014d.f577b;
            int size = gVar2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    item = null;
                    break;
                }
                item = gVar2.getItem(i5);
                if (item.hasSubMenu() && gVar == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item != null) {
                f0 f0Var = c0014d.a.f698d;
                ListAdapter adapter = f0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    fVar = (f) headerViewListAdapter.getWrappedAdapter();
                } else {
                    fVar = (f) adapter;
                    headersCount = 0;
                }
                int count = fVar.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == fVar.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - f0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < f0Var.getChildCount()) {
                    childAt = f0Var.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                if (Build.VERSION.SDK_INT <= 28) {
                    method = m0.H;
                    if (method != null) {
                        try {
                            method.invoke(m0Var.C, false);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    m0Var.C.setTouchModal(false);
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    m0Var.C.setEnterTransition(null);
                }
                List<C0014d> list2 = this.j;
                f0 f0Var2 = list2.get(list2.size() - 1).a.f698d;
                int[] iArr3 = new int[2];
                f0Var2.getLocationOnScreen(iArr3);
                Rect rect3 = new Rect();
                this.q.getWindowVisibleDisplayFrame(rect3);
                i = (this.r == 1 ? iArr3[0] - iA >= 0 : (f0Var2.getWidth() + iArr3[0]) + iA > rect3.right) ? 0 : 1;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.r = i;
                if (Build.VERSION.SDK_INT >= 26) {
                    m0Var.s = childAt;
                    i3 = 0;
                    i2 = 0;
                } else {
                    iArr = new int[2];
                    this.p.getLocationOnScreen(iArr);
                    iArr2 = new int[2];
                    childAt.getLocationOnScreen(iArr2);
                    if ((this.o & 7) == 5) {
                        iArr[0] = this.p.getWidth() + iArr[0];
                        iArr2[0] = childAt.getWidth() + iArr2[0];
                    }
                    i2 = iArr2[0] - iArr[0];
                    i3 = iArr2[1] - iArr[1];
                }
                if ((this.o & 5) == 5) {
                    if (z) {
                        i4 = i2 + iA;
                    } else {
                        iA = childAt.getWidth();
                        i4 = i2 - iA;
                    }
                } else if (z) {
                    iA = childAt.getWidth();
                    i4 = i2 + iA;
                } else {
                    i4 = i2 - iA;
                }
                m0Var.g = i4;
                m0Var.l = true;
                m0Var.k = true;
                m0Var.b(i3);
            } else {
                if (this.s) {
                    m0Var.g = this.u;
                }
                if (this.t) {
                    m0Var.b(this.v);
                }
                rect = this.f609b;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                m0Var.A = rect2;
            }
            this.j.add(new C0014d(m0Var, gVar, this.r));
            m0Var.c();
            f0 f0Var3 = m0Var.f698d;
            f0Var3.setOnKeyListener(this);
            if (c0014d == null || !this.x || gVar.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(c.b.g.abc_popup_menu_header_item_layout, (ViewGroup) f0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.m);
            f0Var3.addHeaderView(frameLayout, null, false);
            m0Var.c();
            return;
        }
        c0014d = null;
        childAt = null;
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                method = m0.H;
                if (method != null) {
                    method.invoke(m0Var.C, false);
                }
            } else {
                m0Var.C.setTouchModal(false);
            }
            if (Build.VERSION.SDK_INT >= 23) {
                m0Var.C.setEnterTransition(null);
            }
            List<C0014d> list3 = this.j;
            f0 f0Var4 = list3.get(list3.size() - 1).a.f698d;
            int[] iArr4 = new int[2];
            f0Var4.getLocationOnScreen(iArr4);
            Rect rect4 = new Rect();
            this.q.getWindowVisibleDisplayFrame(rect4);
            if (this.r == 1) {
            }
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            this.r = i;
            if (Build.VERSION.SDK_INT >= 26) {
                m0Var.s = childAt;
                i3 = 0;
                i2 = 0;
            } else {
                iArr = new int[2];
                this.p.getLocationOnScreen(iArr);
                iArr2 = new int[2];
                childAt.getLocationOnScreen(iArr2);
                if ((this.o & 7) == 5) {
                    iArr[0] = this.p.getWidth() + iArr[0];
                    iArr2[0] = childAt.getWidth() + iArr2[0];
                }
                i2 = iArr2[0] - iArr[0];
                i3 = iArr2[1] - iArr[1];
            }
            if ((this.o & 5) == 5) {
                if (z) {
                    i4 = i2 + iA;
                } else {
                    iA = childAt.getWidth();
                    i4 = i2 - iA;
                }
            } else if (z) {
                iA = childAt.getWidth();
                i4 = i2 + iA;
            } else {
                i4 = i2 - iA;
            }
            m0Var.g = i4;
            m0Var.l = true;
            m0Var.k = true;
            m0Var.b(i3);
        } else {
            if (this.s) {
                m0Var.g = this.u;
            }
            if (this.t) {
                m0Var.b(this.v);
            }
            rect = this.f609b;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            m0Var.A = rect2;
        }
        this.j.add(new C0014d(m0Var, gVar, this.r));
        m0Var.c();
        f0 f0Var5 = m0Var.f698d;
        f0Var5.setOnKeyListener(this);
        if (c0014d == null) {
        }
    }

    @Override // c.b.p.i.k
    public void c(boolean z) {
        this.x = z;
    }

    @Override // c.b.p.i.m
    public boolean d() {
        return false;
    }

    @Override // c.b.p.i.p
    public void dismiss() {
        int size = this.j.size();
        if (size > 0) {
            C0014d[] c0014dArr = (C0014d[]) this.j.toArray(new C0014d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0014d c0014d = c0014dArr[i];
                if (c0014d.a.a()) {
                    c0014d.a.dismiss();
                }
            }
        }
    }

    @Override // c.b.p.i.m
    public Parcelable e() {
        return null;
    }

    @Override // c.b.p.i.k
    public boolean f() {
        return false;
    }

    @Override // c.b.p.i.p
    public ListView g() {
        if (this.j.isEmpty()) {
            return null;
        }
        List<C0014d> list = this.j;
        return list.get(list.size() - 1).a.f698d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0014d c0014d;
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0014d = null;
                break;
            }
            c0014d = this.j.get(i);
            if (!c0014d.a.a()) {
                break;
            } else {
                i++;
            }
        }
        if (c0014d != null) {
            c0014d.f577b.a(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }
}
