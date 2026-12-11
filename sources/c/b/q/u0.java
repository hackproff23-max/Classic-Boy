package c.b.q;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class u0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f744c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList<WeakReference<u0>> f745d;
    public final Resources a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f746b;

    public u0(Context context) {
        super(context);
        c1.a();
        this.a = new w0(this, context.getResources());
        this.f746b = null;
    }

    public static Context a(Context context) {
        boolean z = false;
        if (!(context instanceof u0) && !(context.getResources() instanceof w0) && !(context.getResources() instanceof c1)) {
            if (Build.VERSION.SDK_INT >= 21) {
                c1.a();
            } else {
                z = true;
            }
        }
        if (!z) {
            return context;
        }
        synchronized (f744c) {
            if (f745d == null) {
                f745d = new ArrayList<>();
            } else {
                for (int size = f745d.size() - 1; size >= 0; size--) {
                    WeakReference<u0> weakReference = f745d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f745d.remove(size);
                    }
                }
                for (int size2 = f745d.size() - 1; size2 >= 0; size2--) {
                    WeakReference<u0> weakReference2 = f745d.get(size2);
                    u0 u0Var = weakReference2 != null ? weakReference2.get() : null;
                    if (u0Var != null && u0Var.getBaseContext() == context) {
                        return u0Var;
                    }
                }
            }
            u0 u0Var2 = new u0(context);
            f745d.add(new WeakReference<>(u0Var2));
            return u0Var2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f746b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f746b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
