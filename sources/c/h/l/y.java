package c.h.l;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f1092b;
    public final h a;

    public static class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static Field f1093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f1094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Constructor<WindowInsets> f1095e;
        public static boolean f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WindowInsets f1096b;

        public a() {
            this.f1096b = b();
        }

        public a(y yVar) {
            this.f1096b = yVar.g();
        }

        public static WindowInsets b() {
            if (!f1094d) {
                try {
                    f1093c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f1094d = true;
            }
            Field field = f1093c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!f) {
                try {
                    f1095e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                f = true;
            }
            Constructor<WindowInsets> constructor = f1095e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // c.h.l.y.c
        public y a() {
            return y.a(this.f1096b);
        }

        @Override // c.h.l.y.c
        public void b(c.h.f.b bVar) {
            WindowInsets windowInsets = this.f1096b;
            if (windowInsets != null) {
                this.f1096b = windowInsets.replaceSystemWindowInsets(bVar.a, bVar.f990b, bVar.f991c, bVar.f992d);
            }
        }
    }

    public static class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f1097b;

        public b() {
            this.f1097b = new WindowInsets.Builder();
        }

        public b(y yVar) {
            WindowInsets windowInsetsG = yVar.g();
            this.f1097b = windowInsetsG != null ? new WindowInsets.Builder(windowInsetsG) : new WindowInsets.Builder();
        }

        @Override // c.h.l.y.c
        public y a() {
            return y.a(this.f1097b.build());
        }

        @Override // c.h.l.y.c
        public void a(c.h.f.b bVar) {
            this.f1097b.setStableInsets(Insets.of(bVar.a, bVar.f990b, bVar.f991c, bVar.f992d));
        }

        @Override // c.h.l.y.c
        public void b(c.h.f.b bVar) {
            this.f1097b.setSystemWindowInsets(Insets.of(bVar.a, bVar.f990b, bVar.f991c, bVar.f992d));
        }
    }

    public static class c {
        public final y a;

        public c() {
            this.a = new y((y) null);
        }

        public c(y yVar) {
            this.a = yVar;
        }

        public y a() {
            return this.a;
        }

        public void a(c.h.f.b bVar) {
        }

        public void b(c.h.f.b bVar) {
        }
    }

    public static class d extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets f1098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c.h.f.b f1099c;

        public d(y yVar, WindowInsets windowInsets) {
            super(yVar);
            this.f1099c = null;
            this.f1098b = windowInsets;
        }

        public d(y yVar, d dVar) {
            WindowInsets windowInsets = new WindowInsets(dVar.f1098b);
            super(yVar);
            this.f1099c = null;
            this.f1098b = windowInsets;
        }

        @Override // c.h.l.y.h
        public y a(int i, int i2, int i3, int i4) {
            c aVar;
            y yVarA = y.a(this.f1098b);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                aVar = new b(yVarA);
            } else {
                aVar = i5 >= 20 ? new a(yVarA) : new c(yVarA);
            }
            aVar.b(y.a(e(), i, i2, i3, i4));
            aVar.a(y.a(d(), i, i2, i3, i4));
            return aVar.a();
        }

        @Override // c.h.l.y.h
        public final c.h.f.b e() {
            if (this.f1099c == null) {
                this.f1099c = c.h.f.b.a(this.f1098b.getSystemWindowInsetLeft(), this.f1098b.getSystemWindowInsetTop(), this.f1098b.getSystemWindowInsetRight(), this.f1098b.getSystemWindowInsetBottom());
            }
            return this.f1099c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && super.equals(obj)) {
                return this.f1098b.equals(((d) obj).f1098b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f1098b});
        }
    }

    public static class e extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c.h.f.b f1100d;

        public e(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
            this.f1100d = null;
        }

        public e(y yVar, e eVar) {
            super(yVar, eVar);
            this.f1100d = null;
        }

        @Override // c.h.l.y.h
        public y b() {
            return y.a(this.f1098b.consumeStableInsets());
        }

        @Override // c.h.l.y.h
        public y c() {
            return y.a(this.f1098b.consumeSystemWindowInsets());
        }

        @Override // c.h.l.y.h
        public final c.h.f.b d() {
            if (this.f1100d == null) {
                this.f1100d = c.h.f.b.a(this.f1098b.getStableInsetLeft(), this.f1098b.getStableInsetTop(), this.f1098b.getStableInsetRight(), this.f1098b.getStableInsetBottom());
            }
            return this.f1100d;
        }

        @Override // c.h.l.y.h
        public boolean f() {
            return this.f1098b.isConsumed();
        }
    }

    public static class f extends e {
        public f(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
        }

        public f(y yVar, f fVar) {
            super(yVar, fVar);
        }

        @Override // c.h.l.y.h
        public y a() {
            return y.a(this.f1098b.consumeDisplayCutout());
        }
    }

    public static class g extends f {
        public g(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
        }

        public g(y yVar, g gVar) {
            super(yVar, gVar);
        }

        @Override // c.h.l.y.d, c.h.l.y.h
        public y a(int i, int i2, int i3, int i4) {
            return y.a(this.f1098b.inset(i, i2, i3, i4));
        }
    }

    public static class h {
        public final y a;

        public h(y yVar) {
            this.a = yVar;
        }

        public y a() {
            return this.a;
        }

        public y a(int i, int i2, int i3, int i4) {
            return y.f1092b;
        }

        public y b() {
            return this.a;
        }

        public y c() {
            return this.a;
        }

        public c.h.f.b d() {
            return c.h.f.b.f989e;
        }

        public c.h.f.b e() {
            return c.h.f.b.f989e;
        }

        public boolean f() {
            return false;
        }
    }

    static {
        c aVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            aVar = new b();
        } else {
            aVar = i >= 20 ? new a() : new c();
        }
        f1092b = aVar.a().a.a().a.b().a.c();
    }

    public y(WindowInsets windowInsets) {
        h dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            dVar = new g(this, windowInsets);
        } else if (i >= 28) {
            dVar = new f(this, windowInsets);
        } else if (i >= 21) {
            dVar = new e(this, windowInsets);
        } else {
            if (i < 20) {
                this.a = new h(this);
                return;
            }
            dVar = new d(this, windowInsets);
        }
        this.a = dVar;
    }

    public y(y yVar) {
        h hVar;
        h dVar;
        if (yVar != null) {
            h hVar2 = yVar.a;
            if (Build.VERSION.SDK_INT >= 29 && (hVar2 instanceof g)) {
                dVar = new g(this, (g) hVar2);
            } else if (Build.VERSION.SDK_INT >= 28 && (hVar2 instanceof f)) {
                dVar = new f(this, (f) hVar2);
            } else if (Build.VERSION.SDK_INT >= 21 && (hVar2 instanceof e)) {
                dVar = new e(this, (e) hVar2);
            } else if (Build.VERSION.SDK_INT < 20 || !(hVar2 instanceof d)) {
                hVar = new h(this);
            } else {
                dVar = new d(this, (d) hVar2);
            }
            this.a = dVar;
            return;
        }
        hVar = new h(this);
        this.a = hVar;
    }

    public static c.h.f.b a(c.h.f.b bVar, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, bVar.a - i);
        int iMax2 = Math.max(0, bVar.f990b - i2);
        int iMax3 = Math.max(0, bVar.f991c - i3);
        int iMax4 = Math.max(0, bVar.f992d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? bVar : c.h.f.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static y a(WindowInsets windowInsets) {
        if (windowInsets != null) {
            return new y(windowInsets);
        }
        throw null;
    }

    public int a() {
        return e().f992d;
    }

    @Deprecated
    public y a(int i, int i2, int i3, int i4) {
        c aVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            aVar = new b(this);
        } else {
            aVar = i5 >= 20 ? new a(this) : new c(this);
        }
        aVar.b(c.h.f.b.a(i, i2, i3, i4));
        return aVar.a();
    }

    public int b() {
        return e().a;
    }

    public int c() {
        return e().f991c;
    }

    public int d() {
        return e().f990b;
    }

    public c.h.f.b e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return b.a.a.a.a.c(this.a, ((y) obj).a);
        }
        return false;
    }

    public boolean f() {
        return this.a.f();
    }

    public WindowInsets g() {
        h hVar = this.a;
        if (hVar instanceof d) {
            return ((d) hVar).f1098b;
        }
        return null;
    }

    public int hashCode() {
        h hVar = this.a;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }
}
