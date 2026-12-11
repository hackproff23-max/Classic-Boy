package c.b.l.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import c.b.q.n0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class a {
    public static final ThreadLocal<TypedValue> a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0010a>> f509b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f510c = new Object();

    /* JADX INFO: renamed from: c.b.l.a.a$a, reason: collision with other inner class name */
    public static class C0010a {
        public final ColorStateList a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f511b;

        public C0010a(ColorStateList colorStateList, Configuration configuration) {
            this.a = colorStateList;
            this.f511b = configuration;
        }
    }

    public static ColorStateList a(Context context, int i) {
        C0010a c0010a;
        synchronized (f510c) {
            SparseArray<C0010a> sparseArray = f509b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0010a = sparseArray.get(i)) != null) {
                if (c0010a.f511b.equals(context.getResources().getConfiguration())) {
                    return c0010a.a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static void a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f510c) {
            SparseArray<C0010a> sparseArray = f509b.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f509b.put(context, sparseArray);
            }
            sparseArray.append(i, new C0010a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    public static ColorStateList b(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateListA = a(context, i);
        if (colorStateListA != null) {
            return colorStateListA;
        }
        Resources resources = context.getResources();
        TypedValue typedValue = a.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            a.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        boolean z = i2 >= 28 && i2 <= 31;
        ColorStateList colorStateListA2 = null;
        if (!z) {
            Resources resources2 = context.getResources();
            try {
                colorStateListA2 = b.a.a.a.a.a(resources2, resources2.getXml(i), context.getTheme());
            } catch (Exception e2) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA2 == null) {
            return c.h.e.a.b(context, i);
        }
        a(context, i, colorStateListA2);
        return colorStateListA2;
    }

    public static Drawable c(Context context, int i) {
        return n0.a().b(context, i);
    }
}
