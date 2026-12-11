package c.b.k;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.e.c<WeakReference<l>> f461b = new c.e.c<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f462c = new Object();

    public static l a(Activity activity, k kVar) {
        return new m(activity, null, kVar, activity);
    }

    public static l a(Dialog dialog, k kVar) {
        return new m(dialog.getContext(), dialog.getWindow(), kVar, dialog);
    }

    public static void a(l lVar) {
        synchronized (f462c) {
            c(lVar);
            f461b.add(new WeakReference<>(lVar));
        }
    }

    public static void b(l lVar) {
        synchronized (f462c) {
            c(lVar);
        }
    }

    public static void c(l lVar) {
        synchronized (f462c) {
            Iterator<WeakReference<l>> it = f461b.iterator();
            while (it.hasNext()) {
                l lVar2 = it.next().get();
                if (lVar2 == lVar || lVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract void a(Bundle bundle);

    public abstract void a(View view);

    public abstract void a(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void a(CharSequence charSequence);

    public abstract boolean a(int i);

    public abstract void b();

    public abstract void b(int i);

    public abstract void b(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void c();
}
