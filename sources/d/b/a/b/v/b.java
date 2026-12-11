package d.b.a.b.v;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import d.b.a.a.b.l.o;
import d.b.a.b.c0.h;
import d.b.a.b.h0.g;
import d.b.a.b.h0.j;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b extends g implements c.h.f.k.a, Drawable.Callback, h.b {
    public static final int[] F0 = {R.attr.state_enabled};
    public static final ShapeDrawable G0 = new ShapeDrawable(new OvalShape());
    public float A;
    public WeakReference<a> A0;
    public ColorStateList B;
    public TextUtils.TruncateAt B0;
    public float C;
    public boolean C0;
    public ColorStateList D;
    public int D0;
    public CharSequence E;
    public boolean E0;
    public boolean F;
    public Drawable G;
    public ColorStateList H;
    public float I;
    public boolean J;
    public Drawable K;
    public Drawable L;
    public ColorStateList M;
    public float N;
    public CharSequence O;
    public boolean P;
    public boolean Q;
    public Drawable R;
    public d.b.a.b.m.g S;
    public d.b.a.b.m.g T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public float a0;
    public float b0;
    public final Context c0;
    public final Paint d0;
    public final Paint e0;
    public final Paint.FontMetrics f0;
    public final RectF g0;
    public final PointF h0;
    public final Path i0;
    public final h j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public boolean q0;
    public int r0;
    public int s0;
    public ColorFilter t0;
    public PorterDuffColorFilter u0;
    public ColorStateList v0;
    public PorterDuff.Mode w0;
    public ColorStateList x;
    public int[] x0;
    public ColorStateList y;
    public boolean y0;
    public float z;
    public ColorStateList z0;

    public interface a {
        void a();
    }

    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        super(j.a(context, attributeSet, i, i2).a());
        this.d0 = new Paint(1);
        this.f0 = new Paint.FontMetrics();
        this.g0 = new RectF();
        this.h0 = new PointF();
        this.i0 = new Path();
        this.s0 = 255;
        this.w0 = PorterDuff.Mode.SRC_IN;
        this.A0 = new WeakReference<>(null);
        this.f2044b.f2048b = new d.b.a.b.z.a(context);
        j();
        this.c0 = context;
        h hVar = new h(this);
        this.j0 = hVar;
        this.E = "";
        hVar.a.density = context.getResources().getDisplayMetrics().density;
        this.e0 = null;
        setState(F0);
        b(F0);
        this.C0 = true;
        if (d.b.a.b.f0.b.a) {
            G0.setTint(-1);
        }
    }

    public static boolean f(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static boolean h(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // d.b.a.b.c0.h.b
    public void a() {
        o();
        invalidateSelf();
    }

    public final void a(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (q() || p()) {
            float f = this.U + this.V;
            if (b.a.a.a.a.b((Drawable) this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + this.I;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - this.I;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.I;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public final void a(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            b.a.a.a.a.a(drawable, b.a.a.a.a.b((Drawable) this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.K) {
                if (drawable.isStateful()) {
                    drawable.setState(this.x0);
                }
                b.a.a.a.a.a(drawable, this.M);
            } else {
                if (drawable.isStateful()) {
                    drawable.setState(getState());
                }
                Drawable drawable2 = this.G;
                if (drawable == drawable2) {
                    b.a.a.a.a.a(drawable2, this.H);
                }
            }
        }
    }

    public void a(d.b.a.b.e0.b bVar) {
        this.j0.a(bVar, this.c0);
    }

    public void a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.E, charSequence)) {
            return;
        }
        this.E = charSequence;
        this.j0.f2013d = true;
        invalidateSelf();
        o();
    }

    public void a(boolean z) {
        if (this.P != z) {
            this.P = z;
            float fK = k();
            if (!z && this.q0) {
                this.q0 = false;
            }
            float fK2 = k();
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public final boolean a(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.x;
        int colorForState = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.k0) : 0;
        boolean state = true;
        if (this.k0 != colorForState) {
            this.k0 = colorForState;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.y;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.l0) : 0;
        if (this.l0 != colorForState2) {
            this.l0 = colorForState2;
            zOnStateChange = true;
        }
        int iA = c.h.f.a.a(colorForState2, colorForState);
        if ((this.m0 != iA) | (this.f2044b.f2050d == null)) {
            this.m0 = iA;
            a(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState3 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.n0) : 0;
        if (this.n0 != colorForState3) {
            this.n0 = colorForState3;
            zOnStateChange = true;
        }
        int colorForState4 = (this.z0 == null || !d.b.a.b.f0.b.a(iArr)) ? 0 : this.z0.getColorForState(iArr, this.o0);
        if (this.o0 != colorForState4) {
            this.o0 = colorForState4;
            if (this.y0) {
                zOnStateChange = true;
            }
        }
        d.b.a.b.e0.b bVar = this.j0.f;
        int colorForState5 = (bVar == null || (colorStateList = bVar.f2026b) == null) ? 0 : colorStateList.getColorForState(iArr, this.p0);
        if (this.p0 != colorForState5) {
            this.p0 = colorForState5;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (state2[i] == 16842912) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z3 = z && this.P;
        if (this.q0 == z3 || this.R == null) {
            z2 = false;
        } else {
            float fK = k();
            this.q0 = z3;
            if (fK != k()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                zOnStateChange = true;
                z2 = false;
            }
        }
        ColorStateList colorStateList5 = this.v0;
        int colorForState6 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.r0) : 0;
        if (this.r0 != colorForState6) {
            this.r0 = colorForState6;
            this.u0 = o.a(this, this.v0, this.w0);
        } else {
            state = zOnStateChange;
        }
        if (f(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (f(this.R)) {
            state |= this.R.setState(iArr);
        }
        if (f(this.K)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.K.setState(iArr3);
        }
        if (d.b.a.b.f0.b.a && f(this.L)) {
            state |= this.L.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            o();
        }
        return state;
    }

    public final void b(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (r()) {
            float f = this.b0 + this.a0;
            if (b.a.a.a.a.b((Drawable) this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.N;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.N;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.N;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public void b(Drawable drawable) {
        if (this.R != drawable) {
            float fK = k();
            this.R = drawable;
            float fK2 = k();
            e(this.R);
            a(this.R);
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public void b(boolean z) {
        if (this.Q != z) {
            boolean zP = p();
            this.Q = z;
            boolean zP2 = p();
            if (zP != zP2) {
                if (zP2) {
                    a(this.R);
                } else {
                    e(this.R);
                }
                invalidateSelf();
                o();
            }
        }
    }

    public boolean b(int[] iArr) {
        if (Arrays.equals(this.x0, iArr)) {
            return false;
        }
        this.x0 = iArr;
        if (r()) {
            return a(getState(), iArr);
        }
        return false;
    }

    @Deprecated
    public void c(float f) {
        if (this.A != f) {
            this.A = f;
            setShapeAppearanceModel(this.f2044b.a.a(f));
        }
    }

    public void c(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            onStateChange(getState());
        }
    }

    public final void c(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (r()) {
            float f = this.b0 + this.a0 + this.N + this.Z + this.Y;
            if (b.a.a.a.a.b((Drawable) this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public void c(Drawable drawable) {
        Drawable drawable2 = this.G;
        Drawable drawableD = drawable2 != null ? b.a.a.a.a.d(drawable2) : null;
        if (drawableD != drawable) {
            float fK = k();
            this.G = drawable != null ? b.a.a.a.a.e(drawable).mutate() : null;
            float fK2 = k();
            e(drawableD);
            if (q()) {
                a(this.G);
            }
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public void c(boolean z) {
        if (this.F != z) {
            boolean zQ = q();
            this.F = z;
            boolean zQ2 = q();
            if (zQ != zQ2) {
                if (zQ2) {
                    a(this.G);
                } else {
                    e(this.G);
                }
                invalidateSelf();
                o();
            }
        }
    }

    public void d(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            invalidateSelf();
            o();
        }
    }

    public void d(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (q()) {
                b.a.a.a.a.a(this.G, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void d(Drawable drawable) {
        Drawable drawableN = n();
        if (drawableN != drawable) {
            float fL = l();
            this.K = drawable != null ? b.a.a.a.a.e(drawable).mutate() : null;
            if (d.b.a.b.f0.b.a) {
                this.L = new RippleDrawable(d.b.a.b.f0.b.a(this.D), this.K, G0);
            }
            float fL2 = l();
            e(drawableN);
            if (r()) {
                a(this.K);
            }
            invalidateSelf();
            if (fL != fL2) {
                o();
            }
        }
    }

    public void d(boolean z) {
        if (this.J != z) {
            boolean zR = r();
            this.J = z;
            boolean zR2 = r();
            if (zR != zR2) {
                if (zR2) {
                    a(this.K);
                } else {
                    e(this.K);
                }
                invalidateSelf();
                o();
            }
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        int iSaveLayerAlpha;
        int i2;
        int i3;
        int i4;
        int i5;
        Drawable drawable;
        int iSave;
        float f;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.s0) == 0) {
            return;
        }
        if (i < 255) {
            float f2 = bounds.left;
            float f3 = bounds.top;
            float f4 = bounds.right;
            float f5 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f2, f3, f4, f5, i) : canvas.saveLayerAlpha(f2, f3, f4, f5, i, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        if (!this.E0) {
            this.d0.setColor(this.k0);
            this.d0.setStyle(Paint.Style.FILL);
            this.g0.set(bounds);
            canvas.drawRoundRect(this.g0, m(), m(), this.d0);
        }
        if (!this.E0) {
            this.d0.setColor(this.l0);
            this.d0.setStyle(Paint.Style.FILL);
            Paint paint = this.d0;
            ColorFilter colorFilter = this.t0;
            if (colorFilter == null) {
                colorFilter = this.u0;
            }
            paint.setColorFilter(colorFilter);
            this.g0.set(bounds);
            canvas.drawRoundRect(this.g0, m(), m(), this.d0);
        }
        if (this.E0) {
            super.draw(canvas);
        }
        if (this.C > 0.0f && !this.E0) {
            this.d0.setColor(this.n0);
            this.d0.setStyle(Paint.Style.STROKE);
            if (!this.E0) {
                Paint paint2 = this.d0;
                ColorFilter colorFilter2 = this.t0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.u0;
                }
                paint2.setColorFilter(colorFilter2);
            }
            RectF rectF = this.g0;
            float f6 = bounds.left;
            float f7 = this.C / 2.0f;
            rectF.set(f6 + f7, bounds.top + f7, bounds.right - f7, bounds.bottom - f7);
            float f8 = this.A - (this.C / 2.0f);
            canvas.drawRoundRect(this.g0, f8, f8, this.d0);
        }
        this.d0.setColor(this.o0);
        this.d0.setStyle(Paint.Style.FILL);
        this.g0.set(bounds);
        if (this.E0) {
            b(new RectF(bounds), this.i0);
            i2 = 0;
            a(canvas, this.d0, this.i0, this.f2044b.a, b());
        } else {
            canvas.drawRoundRect(this.g0, m(), m(), this.d0);
            i2 = 0;
        }
        if (q()) {
            a(bounds, this.g0);
            RectF rectF2 = this.g0;
            float f9 = rectF2.left;
            float f10 = rectF2.top;
            canvas.translate(f9, f10);
            this.G.setBounds(i2, i2, (int) this.g0.width(), (int) this.g0.height());
            this.G.draw(canvas);
            canvas.translate(-f9, -f10);
        }
        if (p()) {
            a(bounds, this.g0);
            RectF rectF3 = this.g0;
            float f11 = rectF3.left;
            float f12 = rectF3.top;
            canvas.translate(f11, f12);
            this.R.setBounds(i2, i2, (int) this.g0.width(), (int) this.g0.height());
            this.R.draw(canvas);
            canvas.translate(-f11, -f12);
        }
        if (!this.C0 || this.E == null) {
            i3 = iSaveLayerAlpha;
            i4 = 0;
        } else {
            PointF pointF = this.h0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.E != null) {
                float fK = k() + this.U + this.X;
                if (b.a.a.a.a.b((Drawable) this) == 0) {
                    pointF.x = bounds.left + fK;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fK;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                this.j0.a.getFontMetrics(this.f0);
                Paint.FontMetrics fontMetrics = this.f0;
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            RectF rectF4 = this.g0;
            rectF4.setEmpty();
            if (this.E != null) {
                float fK2 = k() + this.U + this.X;
                float fL = l() + this.b0 + this.Y;
                if (b.a.a.a.a.b((Drawable) this) == 0) {
                    rectF4.left = bounds.left + fK2;
                    f = bounds.right - fL;
                } else {
                    rectF4.left = bounds.left + fL;
                    f = bounds.right - fK2;
                }
                rectF4.right = f;
                rectF4.top = bounds.top;
                rectF4.bottom = bounds.bottom;
            }
            h hVar = this.j0;
            if (hVar.f != null) {
                hVar.a.drawableState = getState();
                h hVar2 = this.j0;
                hVar2.f.a(this.c0, hVar2.a, hVar2.f2011b);
            }
            this.j0.a.setTextAlign(align);
            boolean z = Math.round(this.j0.a(this.E.toString())) > Math.round(this.g0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.g0);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.E;
            if (z && this.B0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.j0.a, this.g0.width(), this.B0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF2 = this.h0;
            i4 = 0;
            i3 = iSaveLayerAlpha;
            canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.j0.a);
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
        if (r()) {
            b(bounds, this.g0);
            RectF rectF5 = this.g0;
            float f13 = rectF5.left;
            float f14 = rectF5.top;
            canvas.translate(f13, f14);
            this.K.setBounds(i4, i4, (int) this.g0.width(), (int) this.g0.height());
            if (d.b.a.b.f0.b.a) {
                this.L.setBounds(this.K.getBounds());
                this.L.jumpToCurrentState();
                drawable = this.L;
            } else {
                drawable = this.K;
            }
            drawable.draw(canvas);
            canvas.translate(-f13, -f14);
        }
        Paint paint3 = this.e0;
        if (paint3 != null) {
            paint3.setColor(c.h.f.a.b(-16777216, 127));
            canvas.drawRect(bounds, this.e0);
            if (q() || p()) {
                a(bounds, this.g0);
                canvas.drawRect(this.g0, this.e0);
            }
            if (this.E != null) {
                i5 = 255;
                canvas.drawLine(bounds.left, bounds.exactCenterY(), bounds.right, bounds.exactCenterY(), this.e0);
            } else {
                i5 = 255;
            }
            if (r()) {
                b(bounds, this.g0);
                canvas.drawRect(this.g0, this.e0);
            }
            this.e0.setColor(c.h.f.a.b(-65536, 127));
            RectF rectF6 = this.g0;
            rectF6.set(bounds);
            if (r()) {
                float f15 = this.b0 + this.a0 + this.N + this.Z + this.Y;
                if (b.a.a.a.a.b((Drawable) this) == 0) {
                    rectF6.right = bounds.right - f15;
                } else {
                    rectF6.left = bounds.left + f15;
                }
            }
            canvas.drawRect(this.g0, this.e0);
            this.e0.setColor(c.h.f.a.b(-16711936, 127));
            c(bounds, this.g0);
            canvas.drawRect(this.g0, this.e0);
        } else {
            i3 = i3;
            i5 = 255;
        }
        if (this.s0 < i5) {
            canvas.restoreToCount(i3);
        }
    }

    public void e(float f) {
        if (this.I != f) {
            float fK = k();
            this.I = f;
            float fK2 = k();
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public void e(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.E0) {
                b(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void e(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void e(boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            this.z0 = z ? d.b.a.b.f0.b.a(this.D) : null;
            onStateChange(getState());
        }
    }

    public void f(float f) {
        if (this.z != f) {
            this.z = f;
            invalidateSelf();
            o();
        }
    }

    public void f(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            if (r()) {
                b.a.a.a.a.a(this.K, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void g(float f) {
        if (this.U != f) {
            this.U = f;
            invalidateSelf();
            o();
        }
    }

    public void g(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.z0 = this.y0 ? d.b.a.b.f0.b.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.s0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.t0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(l() + this.j0.a(this.E.toString()) + k() + this.U + this.X + this.Y + this.b0), this.D0);
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.E0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.z, this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
        }
        outline.setAlpha(this.s0 / 255.0f);
    }

    public void h(float f) {
        if (this.C != f) {
            this.C = f;
            this.d0.setStrokeWidth(f);
            if (this.E0) {
                this.f2044b.l = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public void i(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidateSelf();
            if (r()) {
                o();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!h(this.x) && !h(this.y) && !h(this.B) && (!this.y0 || !h(this.z0))) {
            d.b.a.b.e0.b bVar = this.j0.f;
            if (!((bVar == null || (colorStateList = bVar.f2026b) == null || !colorStateList.isStateful()) ? false : true)) {
                if (!(this.Q && this.R != null && this.P) && !f(this.G) && !f(this.R) && !h(this.v0)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void j(float f) {
        if (this.N != f) {
            this.N = f;
            invalidateSelf();
            if (r()) {
                o();
            }
        }
    }

    public float k() {
        if (q() || p()) {
            return this.V + this.I + this.W;
        }
        return 0.0f;
    }

    public void k(float f) {
        if (this.Z != f) {
            this.Z = f;
            invalidateSelf();
            if (r()) {
                o();
            }
        }
    }

    public float l() {
        if (r()) {
            return this.Z + this.N + this.a0;
        }
        return 0.0f;
    }

    public void l(float f) {
        if (this.W != f) {
            float fK = k();
            this.W = f;
            float fK2 = k();
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public float m() {
        return this.E0 ? g() : this.A;
    }

    public void m(float f) {
        if (this.V != f) {
            float fK = k();
            this.V = f;
            float fK2 = k();
            invalidateSelf();
            if (fK != fK2) {
                o();
            }
        }
    }

    public Drawable n() {
        Drawable drawable = this.K;
        if (drawable != null) {
            return b.a.a.a.a.d(drawable);
        }
        return null;
    }

    public void n(float f) {
        if (this.Y != f) {
            this.Y = f;
            invalidateSelf();
            o();
        }
    }

    public void o() {
        a aVar = this.A0.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void o(float f) {
        if (this.X != f) {
            this.X = f;
            invalidateSelf();
            o();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (q()) {
            zOnLayoutDirectionChanged |= b.a.a.a.a.a(this.G, i);
        }
        if (p()) {
            zOnLayoutDirectionChanged |= b.a.a.a.a.a(this.R, i);
        }
        if (r()) {
            zOnLayoutDirectionChanged |= b.a.a.a.a.a(this.K, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (q()) {
            zOnLevelChange |= this.G.setLevel(i);
        }
        if (p()) {
            zOnLevelChange |= this.R.setLevel(i);
        }
        if (r()) {
            zOnLevelChange |= this.K.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.E0) {
            super.onStateChange(iArr);
        }
        return a(iArr, this.x0);
    }

    public final boolean p() {
        return this.Q && this.R != null && this.q0;
    }

    public final boolean q() {
        return this.F && this.G != null;
    }

    public final boolean r() {
        return this.J && this.K != null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.s0 != i) {
            this.s0 = i;
            invalidateSelf();
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.t0 != colorFilter) {
            this.t0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintList(ColorStateList colorStateList) {
        if (this.v0 != colorStateList) {
            this.v0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // d.b.a.b.h0.g, android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.w0 != mode) {
            this.w0 = mode;
            this.u0 = o.a(this, this.v0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (q()) {
            visible |= this.G.setVisible(z, z2);
        }
        if (p()) {
            visible |= this.R.setVisible(z, z2);
        }
        if (r()) {
            visible |= this.K.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
