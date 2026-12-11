package d.b.a.b.s;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import d.b.a.a.b.l.o;
import d.b.a.b.b;
import d.b.a.b.h0.g;
import d.b.a.b.h0.j;
import d.b.a.b.h0.n;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final boolean s;
    public final MaterialButton a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f2177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2180e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public LayerDrawable r;

    static {
        s = Build.VERSION.SDK_INT >= 21;
    }

    public a(MaterialButton materialButton, j jVar) {
        this.a = materialButton;
        this.f2177b = jVar;
    }

    public final g a(boolean z) {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) (s ? (LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable() : this.r).getDrawable(!z ? 1 : 0);
    }

    public n a() {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (n) (this.r.getNumberOfLayers() > 2 ? this.r.getDrawable(2) : this.r.getDrawable(1));
    }

    public void a(j jVar) {
        this.f2177b = jVar;
        if (b() != null) {
            g gVarB = b();
            gVarB.f2044b.a = jVar;
            gVarB.invalidateSelf();
        }
        if (c() != null) {
            g gVarC = c();
            gVarC.f2044b.a = jVar;
            gVarC.invalidateSelf();
        }
        if (a() != null) {
            a().setShapeAppearanceModel(jVar);
        }
    }

    public g b() {
        return a(false);
    }

    public final g c() {
        return a(true);
    }

    public final void d() {
        g gVarB = b();
        g gVarC = c();
        if (gVarB != null) {
            gVarB.a(this.h, this.k);
            if (gVarC != null) {
                gVarC.a(this.h, this.n ? o.a((View) this.a, b.colorSurface) : 0);
            }
        }
    }
}
