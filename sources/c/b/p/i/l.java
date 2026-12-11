package c.b.p.i;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f613e;
    public View f;
    public boolean h;
    public m.a i;
    public k j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final PopupWindow.OnDismissListener l = new a();

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.c();
        }
    }

    public l(Context context, g gVar, View view, boolean z, int i, int i2) {
        this.a = context;
        this.f610b = gVar;
        this.f = view;
        this.f611c = z;
        this.f612d = i;
        this.f613e = i2;
    }

    public k a() {
        if (this.j == null) {
            Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
            k dVar = Math.min(point.x, point.y) >= this.a.getResources().getDimensionPixelSize(c.b.d.abc_cascading_menus_min_smallest_width) ? new d(this.a, this.f, this.f612d, this.f613e, this.f611c) : new q(this.a, this.f610b, this.f, this.f612d, this.f613e, this.f611c);
            dVar.a(this.f610b);
            dVar.a(this.l);
            dVar.a(this.f);
            dVar.a(this.i);
            dVar.b(this.h);
            dVar.a(this.g);
            this.j = dVar;
        }
        return this.j;
    }

    public final void a(int i, int i2, boolean z, boolean z2) {
        k kVarA = a();
        kVarA.c(z2);
        if (z) {
            if ((b.a.a.a.a.a(this.g, c.h.l.p.l(this.f)) & 7) == 5) {
                i -= this.f.getWidth();
            }
            kVarA.b(i);
            kVarA.c(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarA.f609b = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        kVarA.c();
    }

    public void a(m.a aVar) {
        this.i = aVar;
        k kVar = this.j;
        if (kVar != null) {
            kVar.a(aVar);
        }
    }

    public boolean b() {
        k kVar = this.j;
        return kVar != null && kVar.a();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public boolean d() {
        if (b()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        a(0, 0, false, false);
        return true;
    }
}
