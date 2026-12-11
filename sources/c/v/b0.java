package c.v;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class b0 {
    public static final f0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f1465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f1466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Property<View, Float> f1467d;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(b0.b(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            float fFloatValue = f.floatValue();
            b0.a.a(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            return c.h.l.p.f(view);
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            c.h.l.p.a(view, rect);
        }
    }

    static {
        f0 c0Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            c0Var = new e0();
        } else if (i >= 21) {
            c0Var = new d0();
        } else {
            c0Var = i >= 19 ? new c0() : new f0();
        }
        a = c0Var;
        f1467d = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static a0 a(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new z(view) : y.c(view);
    }

    public static void a(View view, int i) {
        if (!f1466c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f1465b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtils", "fetchViewFlagsField: ");
            }
            f1466c = true;
        }
        Field field = f1465b;
        if (field != null) {
            try {
                f1465b.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.a(view, i, i2, i3, i4);
    }

    public static float b(View view) {
        return a.b(view);
    }

    public static k0 c(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new j0(view) : new i0(view.getWindowToken());
    }
}
