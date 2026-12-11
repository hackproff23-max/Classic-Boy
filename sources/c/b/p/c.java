package c.b.p;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import c.b.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends ContextWrapper {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f532e;

    public c() {
        super(null);
    }

    public c(Context context, int i) {
        super(context);
        this.a = i;
    }

    public final void a() {
        if (this.f529b == null) {
            this.f529b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f529b.setTo(theme);
            }
        }
        this.f529b.applyStyle(this.a, true);
    }

    public void a(Configuration configuration) {
        if (this.f532e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f531d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f531d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        if (this.f532e == null) {
            Configuration configuration = this.f531d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f531d);
                this.f532e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f532e = resources;
        }
        return this.f532e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f530c == null) {
            this.f530c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f530c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f529b;
        if (theme != null) {
            return theme;
        }
        if (this.a == 0) {
            this.a = i.Theme_AppCompat_Light;
        }
        a();
        return this.f529b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.a != i) {
            this.a = i;
            a();
        }
    }
}
