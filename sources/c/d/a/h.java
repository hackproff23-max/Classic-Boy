package c.d.a;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable {
    public static final double i = Math.cos(Math.toRadians(45.0d));
    public static a j;
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f815e;
    public boolean f;
    public boolean g;
    public boolean h;

    public interface a {
    }

    public static float a(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        double d2 = f;
        double d3 = 1.0d - i;
        double d4 = f2;
        Double.isNaN(d4);
        Double.isNaN(d2);
        return (float) ((d3 * d4) + d2);
    }

    public static float b(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        if (!z) {
            return f3;
        }
        double d2 = f3;
        double d3 = 1.0d - i;
        double d4 = f2;
        Double.isNaN(d4);
        Double.isNaN(d2);
        return (float) ((d3 * d4) + d2);
    }

    public final void a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
        int i2 = (int) (f + 0.5f);
        if (i2 % 2 == 1) {
            i2--;
        }
        float f3 = i2;
        int i3 = (int) (f2 + 0.5f);
        if (i3 % 2 == 1) {
            i3--;
        }
        float f4 = i3;
        if (f3 > f4) {
            if (!this.h) {
                this.h = true;
            }
            f3 = f4;
        }
        if (this.f814d == f3 && this.f812b == f4) {
            return;
        }
        this.f814d = f3;
        this.f812b = f4;
        this.f813c = (int) ((f3 * 1.5f) + 0 + 0.5f);
        this.f = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f) {
            int i2 = getBounds().left;
            throw null;
        }
        canvas.translate(0.0f, this.f814d / 2.0f);
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(b(this.f812b, this.a, this.g));
        int iCeil2 = (int) Math.ceil(a(this.f812b, this.a, this.g));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f815e;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f815e;
        colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }
}
