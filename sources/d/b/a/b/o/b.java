package d.b.a.b.o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import d.b.a.b.c0.f;
import d.b.a.b.h0.g;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final boolean a;

    static {
        a = Build.VERSION.SDK_INT < 18;
    }

    public static SparseArray<a> a(Context context, f fVar) {
        SparseArray<a> sparseArray = new SparseArray<>(fVar.size());
        for (int i = 0; i < fVar.size(); i++) {
            int iKeyAt = fVar.keyAt(i);
            a.C0078a c0078a = (a.C0078a) fVar.valueAt(i);
            if (c0078a == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            a aVar = new a(context);
            int i2 = c0078a.f;
            a.C0078a c0078a2 = aVar.i;
            if (c0078a2.f != i2) {
                c0078a2.f = i2;
                double d2 = i2;
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                aVar.l = ((int) Math.pow(10.0d, d2 - 1.0d)) - 1;
                aVar.f2147d.f2013d = true;
                aVar.e();
                aVar.invalidateSelf();
            }
            int i3 = c0078a.f2152e;
            if (i3 != -1) {
                int iMax = Math.max(0, i3);
                a.C0078a c0078a3 = aVar.i;
                if (c0078a3.f2152e != iMax) {
                    c0078a3.f2152e = iMax;
                    aVar.f2147d.f2013d = true;
                    aVar.e();
                    aVar.invalidateSelf();
                }
            }
            int i4 = c0078a.f2149b;
            aVar.i.f2149b = i4;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i4);
            g gVar = aVar.f2146c;
            if (gVar.f2044b.f2050d != colorStateListValueOf) {
                gVar.a(colorStateListValueOf);
                aVar.invalidateSelf();
            }
            int i5 = c0078a.f2150c;
            aVar.i.f2150c = i5;
            if (aVar.f2147d.a.getColor() != i5) {
                aVar.f2147d.a.setColor(i5);
                aVar.invalidateSelf();
            }
            int i6 = c0078a.i;
            a.C0078a c0078a4 = aVar.i;
            if (c0078a4.i != i6) {
                c0078a4.i = i6;
                WeakReference<View> weakReference = aVar.p;
                if (weakReference != null && weakReference.get() != null) {
                    View view = aVar.p.get();
                    WeakReference<ViewGroup> weakReference2 = aVar.q;
                    ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
                    aVar.p = new WeakReference<>(view);
                    aVar.q = new WeakReference<>(viewGroup);
                    aVar.e();
                    aVar.invalidateSelf();
                }
            }
            sparseArray.put(iKeyAt, aVar);
        }
        return sparseArray;
    }

    public static f a(SparseArray<a> sparseArray) {
        f fVar = new f();
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            a aVarValueAt = sparseArray.valueAt(i);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            fVar.put(iKeyAt, aVarValueAt.i);
        }
        return fVar;
    }

    public static void a(Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }

    public static void a(a aVar, View view, FrameLayout frameLayout) {
        if (aVar == null) {
            return;
        }
        if (a) {
            frameLayout.setForeground(null);
        } else {
            view.getOverlay().remove(aVar);
        }
    }

    public static void b(a aVar, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        (a ? frameLayout : view).getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.p = new WeakReference<>(view);
        aVar.q = new WeakReference<>(frameLayout);
        aVar.e();
        aVar.invalidateSelf();
    }
}
