package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import c.n.f;
import c.n.h;
import c.n.j;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class ImmLeaksCleaner implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f62b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f63c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f64d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f65e;
    public Activity a;

    public ImmLeaksCleaner(Activity activity) {
        this.a = activity;
    }

    @Override // c.n.h
    public void a(j jVar, f.a aVar) {
        if (aVar != f.a.ON_DESTROY) {
            return;
        }
        if (f62b == 0) {
            try {
                f62b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f64d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f65e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f63c = declaredField3;
                declaredField3.setAccessible(true);
                f62b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f62b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
            try {
                Object obj = f63c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f64d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f65e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
