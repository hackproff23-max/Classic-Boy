package d.b.a.b.f0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import d.b.a.b.h0.g;
import d.b.a.b.h0.j;
import d.b.a.b.h0.n;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements n, c.h.f.k.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f2033b;

    public static final class b extends Drawable.ConstantState {
        public g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2034b;

        public b(b bVar) {
            this.a = (g) bVar.a.f2044b.newDrawable();
            this.f2034b = bVar.f2034b;
        }

        public b(g gVar) {
            this.a = gVar;
            this.f2034b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(new b(this), null);
        }
    }

    public /* synthetic */ a(b bVar, C0074a c0074a) {
        this.f2033b = bVar;
    }

    public a(j jVar) {
        this.f2033b = new b(new g(jVar));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f2033b;
        if (bVar.f2034b) {
            bVar.a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2033b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2033b.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2033b = new b(this.f2033b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2033b.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f2033b.a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zA = d.b.a.b.f0.b.a(iArr);
        b bVar = this.f2033b;
        if (bVar.f2034b == zA) {
            return zOnStateChange;
        }
        bVar.f2034b = zA;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2033b.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2033b.a.setColorFilter(colorFilter);
    }

    @Override // d.b.a.b.h0.n
    public void setShapeAppearanceModel(j jVar) {
        g gVar = this.f2033b.a;
        gVar.f2044b.a = jVar;
        gVar.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTint(int i) {
        this.f2033b.a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintList(ColorStateList colorStateList) {
        this.f2033b.a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2033b.a.setTintMode(mode);
    }
}
