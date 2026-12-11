package d.b.a.b.h0;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements c.h.f.k.a, n {
    public static final Paint w = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f2044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m.f[] f2045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.f[] f2046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2047e;
    public final Matrix f;
    public final Path g;
    public final Path h;
    public final RectF i;
    public final RectF j;
    public final Region k;
    public final Region l;
    public j m;
    public final Paint n;
    public final Paint o;
    public final d.b.a.b.g0.a p;
    public final k.a q;
    public final k r;
    public PorterDuffColorFilter s;
    public PorterDuffColorFilter t;
    public Rect u;
    public final RectF v;

    public class a implements k.a {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {
        public j a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d.b.a.b.z.a f2048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f2049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f2050d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f2051e;
        public ColorStateList f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        public b(b bVar) {
            this.f2050d = null;
            this.f2051e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = bVar.a;
            this.f2048b = bVar.f2048b;
            this.l = bVar.l;
            this.f2049c = bVar.f2049c;
            this.f2050d = bVar.f2050d;
            this.f2051e = bVar.f2051e;
            this.h = bVar.h;
            this.g = bVar.g;
            this.m = bVar.m;
            this.j = bVar.j;
            this.s = bVar.s;
            this.q = bVar.q;
            this.u = bVar.u;
            this.k = bVar.k;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.r = bVar.r;
            this.t = bVar.t;
            this.f = bVar.f;
            this.v = bVar.v;
            if (bVar.i != null) {
                this.i = new Rect(bVar.i);
            }
        }

        public b(j jVar, d.b.a.b.z.a aVar) {
            this.f2050d = null;
            this.f2051e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = jVar;
            this.f2048b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f2047e = true;
            return gVar;
        }
    }

    public g() {
        this(new j());
    }

    public g(b bVar) {
        this.f2045c = new m.f[4];
        this.f2046d = new m.f[4];
        this.f = new Matrix();
        this.g = new Path();
        this.h = new Path();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.l = new Region();
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new d.b.a.b.g0.a();
        this.r = new k();
        this.v = new RectF();
        this.f2044b = bVar;
        this.o.setStyle(Paint.Style.STROKE);
        this.n.setStyle(Paint.Style.FILL);
        w.setColor(-1);
        w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        i();
        a(getState());
        this.q = new a();
    }

    public g(j jVar) {
        this(new b(jVar, null));
    }

    public static g a(Context context, float f) {
        int iA = o.a(context, d.b.a.b.b.colorSurface, g.class.getSimpleName());
        g gVar = new g();
        gVar.f2044b.f2048b = new d.b.a.b.z.a(context);
        gVar.j();
        gVar.a(ColorStateList.valueOf(iA));
        b bVar = gVar.f2044b;
        if (bVar.o != f) {
            bVar.o = f;
            gVar.j();
        }
        return gVar;
    }

    public final int a(int i) {
        b bVar = this.f2044b;
        float f = bVar.o + bVar.p + bVar.n;
        d.b.a.b.z.a aVar = bVar.f2048b;
        if (aVar == null || !aVar.a) {
            return i;
        }
        if (!(c.h.f.a.b(i, 255) == aVar.f2244c)) {
            return i;
        }
        float f2 = aVar.f2245d;
        float fMin = 0.0f;
        if (f2 > 0.0f && f > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return o.a(i, aVar.f2243b, fMin);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int iA;
        if (colorStateList == null || mode == null) {
            return (!z || (iA = a((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iA, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = a(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public void a(float f) {
        b bVar = this.f2044b;
        if (bVar.o != f) {
            bVar.o = f;
            j();
        }
    }

    public void a(float f, int i) {
        this.f2044b.l = f;
        invalidateSelf();
        b(ColorStateList.valueOf(i));
    }

    public void a(float f, ColorStateList colorStateList) {
        this.f2044b.l = f;
        invalidateSelf();
        b(colorStateList);
    }

    public void a(Context context) {
        this.f2044b.f2048b = new d.b.a.b.z.a(context);
        j();
    }

    public void a(ColorStateList colorStateList) {
        b bVar = this.f2044b;
        if (bVar.f2050d != colorStateList) {
            bVar.f2050d = colorStateList;
            onStateChange(getState());
        }
    }

    public final void a(Canvas canvas, Paint paint, Path path, j jVar, RectF rectF) {
        if (!jVar.a(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = jVar.f.a(rectF);
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public final void a(RectF rectF, Path path) {
        b(rectF, path);
        if (this.f2044b.j != 1.0f) {
            this.f.reset();
            Matrix matrix = this.f;
            float f = this.f2044b.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f);
        }
        path.computeBounds(this.v, true);
    }

    public final boolean a(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f2044b.f2050d == null || color2 == (colorForState2 = this.f2044b.f2050d.getColorForState(iArr, (color2 = this.n.getColor())))) {
            z = false;
        } else {
            this.n.setColor(colorForState2);
            z = true;
        }
        if (this.f2044b.f2051e == null || color == (colorForState = this.f2044b.f2051e.getColorForState(iArr, (color = this.o.getColor())))) {
            return z;
        }
        this.o.setColor(colorForState);
        return true;
    }

    public RectF b() {
        Rect bounds = getBounds();
        this.i.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        return this.i;
    }

    public void b(float f) {
        b bVar = this.f2044b;
        if (bVar.k != f) {
            bVar.k = f;
            this.f2047e = true;
            invalidateSelf();
        }
    }

    public void b(ColorStateList colorStateList) {
        b bVar = this.f2044b;
        if (bVar.f2051e != colorStateList) {
            bVar.f2051e = colorStateList;
            onStateChange(getState());
        }
    }

    public final void b(RectF rectF, Path path) {
        k kVar = this.r;
        b bVar = this.f2044b;
        kVar.a(bVar.a, bVar.k, rectF, this.q, path);
    }

    public final RectF c() {
        RectF rectFB = b();
        float f = f();
        this.j.set(rectFB.left + f, rectFB.top + f, rectFB.right - f, rectFB.bottom - f);
        return this.j;
    }

    public int d() {
        b bVar = this.f2044b;
        double d2 = bVar.s;
        double dSin = Math.sin(Math.toRadians(bVar.t));
        Double.isNaN(d2);
        return (int) (dSin * d2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        this.n.setColorFilter(this.s);
        int alpha = this.n.getAlpha();
        Paint paint = this.n;
        int i = this.f2044b.m;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        this.o.setColorFilter(this.t);
        this.o.setStrokeWidth(this.f2044b.l);
        int alpha2 = this.o.getAlpha();
        Paint paint2 = this.o;
        int i2 = this.f2044b.m;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        if (this.f2047e) {
            float f = -f();
            j jVar = this.f2044b.a;
            if (jVar == null) {
                throw null;
            }
            j.b bVar = new j.b(jVar);
            c bVar2 = jVar.f2055e;
            if (!(bVar2 instanceof h)) {
                bVar2 = new d.b.a.b.h0.b(f, bVar2);
            }
            bVar.f2059e = bVar2;
            c bVar3 = jVar.f;
            if (!(bVar3 instanceof h)) {
                bVar3 = new d.b.a.b.h0.b(f, bVar3);
            }
            bVar.f = bVar3;
            c bVar4 = jVar.h;
            if (!(bVar4 instanceof h)) {
                bVar4 = new d.b.a.b.h0.b(f, bVar4);
            }
            bVar.h = bVar4;
            c bVar5 = jVar.g;
            if (!(bVar5 instanceof h)) {
                bVar5 = new d.b.a.b.h0.b(f, bVar5);
            }
            bVar.g = bVar5;
            j jVarA = bVar.a();
            this.m = jVarA;
            this.r.a(jVarA, this.f2044b.k, c(), null, this.h);
            a(b(), this.g);
            this.f2047e = false;
        }
        b bVar6 = this.f2044b;
        int i3 = bVar6.q;
        if (i3 == 1 || bVar6.r <= 0) {
            z = false;
        } else {
            if (i3 != 2) {
                if (!(Build.VERSION.SDK_INT < 21 || !(bVar6.a.a(b()) || this.g.isConvex()))) {
                    z = false;
                }
            }
            z = true;
        }
        if (z) {
            canvas.save();
            int iD = d();
            int iE = e();
            if (Build.VERSION.SDK_INT < 21) {
                Rect clipBounds = canvas.getClipBounds();
                int i4 = -this.f2044b.r;
                clipBounds.inset(i4, i4);
                clipBounds.offset(iD, iE);
                canvas.clipRect(clipBounds, Region.Op.REPLACE);
            }
            canvas.translate(iD, iE);
            int iWidth = (int) (this.v.width() - getBounds().width());
            int iHeight = (int) (this.v.height() - getBounds().height());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f2044b.r * 2) + ((int) this.v.width()) + iWidth, (this.f2044b.r * 2) + ((int) this.v.height()) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f2 = (getBounds().left - this.f2044b.r) - iWidth;
            float f3 = (getBounds().top - this.f2044b.r) - iHeight;
            canvas2.translate(-f2, -f3);
            if (this.f2044b.s != 0) {
                canvas2.drawPath(this.g, this.p.a);
            }
            for (int i5 = 0; i5 < 4; i5++) {
                this.f2045c[i5].a(m.f.a, this.p, this.f2044b.r, canvas2);
                this.f2046d[i5].a(m.f.a, this.p, this.f2044b.r, canvas2);
            }
            int iD2 = d();
            int iE2 = e();
            canvas2.translate(-iD2, -iE2);
            canvas2.drawPath(this.g, w);
            canvas2.translate(iD2, iE2);
            canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
        Paint.Style style = this.f2044b.v;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            a(canvas, this.n, this.g, this.f2044b.a, b());
        }
        if (h()) {
            a(canvas, this.o, this.h, this.m, c());
        }
        this.n.setAlpha(alpha);
        this.o.setAlpha(alpha2);
    }

    public int e() {
        b bVar = this.f2044b;
        double d2 = bVar.s;
        double dCos = Math.cos(Math.toRadians(bVar.t));
        Double.isNaN(d2);
        return (int) (dCos * d2);
    }

    public final float f() {
        if (h()) {
            return this.o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float g() {
        return this.f2044b.a.f2055e.a(b());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2044b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f2044b;
        if (bVar.q == 2) {
            return;
        }
        if (bVar.a.a(b())) {
            outline.setRoundRect(getBounds(), g());
        } else {
            a(b(), this.g);
            if (this.g.isConvex()) {
                outline.setConvexPath(this.g);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.u;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.k.set(getBounds());
        a(b(), this.g);
        this.l.setPath(this.g, this.k);
        this.k.op(this.l, Region.Op.DIFFERENCE);
        return this.k;
    }

    public final boolean h() {
        Paint.Style style = this.f2044b.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.o.getStrokeWidth() > 0.0f;
    }

    public final boolean i() {
        PorterDuffColorFilter porterDuffColorFilter = this.s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        b bVar = this.f2044b;
        this.s = a(bVar.g, bVar.h, this.n, true);
        b bVar2 = this.f2044b;
        this.t = a(bVar2.f, bVar2.h, this.o, false);
        b bVar3 = this.f2044b;
        if (bVar3.u) {
            this.p.a(bVar3.g.getColorForState(getState(), 0));
        }
        return (b.a.a.a.a.c(porterDuffColorFilter, this.s) && b.a.a.a.a.c(porterDuffColorFilter2, this.t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f2047e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f2044b.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f2044b.f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f2044b.f2051e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f2044b.f2050d) != null && colorStateList4.isStateful())));
    }

    public final void j() {
        b bVar = this.f2044b;
        float f = bVar.o + bVar.p;
        bVar.r = (int) Math.ceil(0.75f * f);
        this.f2044b.s = (int) Math.ceil(f * 0.25f);
        i();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2044b = new b(this.f2044b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f2047e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = a(iArr) || i();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        b bVar = this.f2044b;
        if (bVar.m != i) {
            bVar.m = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2044b.f2049c = colorFilter;
        super.invalidateSelf();
    }

    @Override // d.b.a.b.h0.n
    public void setShapeAppearanceModel(j jVar) {
        this.f2044b.a = jVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintList(ColorStateList colorStateList) {
        this.f2044b.g = colorStateList;
        i();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f2044b;
        if (bVar.h != mode) {
            bVar.h = mode;
            i();
            super.invalidateSelf();
        }
    }
}
