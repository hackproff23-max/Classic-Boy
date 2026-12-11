package d.b.a.b.h0;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m {

    @Deprecated
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f2066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f2067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f2068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f2069e;

    @Deprecated
    public float f;
    public final List<e> g = new ArrayList();
    public final List<f> h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f2070b;

        public a(c cVar) {
            this.f2070b = cVar;
        }

        @Override // d.b.a.b.h0.m.f
        public void a(Matrix matrix, d.b.a.b.g0.a aVar, int i, Canvas canvas) {
            c cVar = this.f2070b;
            float f = cVar.f;
            float f2 = cVar.g;
            c cVar2 = this.f2070b;
            RectF rectF = new RectF(cVar2.f2074b, cVar2.f2075c, cVar2.f2076d, cVar2.f2077e);
            boolean z = f2 < 0.0f;
            Path path = aVar.g;
            if (z) {
                int[] iArr = d.b.a.b.g0.a.j;
                iArr[0] = 0;
                iArr[1] = aVar.f;
                iArr[2] = aVar.f2042e;
                iArr[3] = aVar.f2041d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f2);
                path.close();
                float f3 = -i;
                rectF.inset(f3, f3);
                int[] iArr2 = d.b.a.b.g0.a.j;
                iArr2[0] = 0;
                iArr2[1] = aVar.f2041d;
                iArr2[2] = aVar.f2042e;
                iArr2[3] = aVar.f;
            }
            float fWidth = 1.0f - (i / (rectF.width() / 2.0f));
            float[] fArr = d.b.a.b.g0.a.k;
            fArr[1] = fWidth;
            fArr[2] = ((1.0f - fWidth) / 2.0f) + fWidth;
            aVar.f2039b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, d.b.a.b.g0.a.j, d.b.a.b.g0.a.k, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            canvas.drawArc(rectF, f, f2, true, aVar.f2039b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f2071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f2072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f2073d;

        public b(d dVar, float f, float f2) {
            this.f2071b = dVar;
            this.f2072c = f;
            this.f2073d = f2;
        }

        public float a() {
            d dVar = this.f2071b;
            return (float) Math.toDegrees(Math.atan((dVar.f2079c - this.f2073d) / (dVar.f2078b - this.f2072c)));
        }

        @Override // d.b.a.b.h0.m.f
        public void a(Matrix matrix, d.b.a.b.g0.a aVar, int i, Canvas canvas) {
            d dVar = this.f2071b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f2079c - this.f2073d, dVar.f2078b - this.f2072c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f2072c, this.f2073d);
            matrix2.preRotate(a());
            if (aVar == null) {
                throw null;
            }
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = d.b.a.b.g0.a.h;
            iArr[0] = aVar.f;
            iArr[1] = aVar.f2042e;
            iArr[2] = aVar.f2041d;
            Paint paint = aVar.f2040c;
            float f = rectF.left;
            paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, d.b.a.b.g0.a.h, d.b.a.b.g0.a.i, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f2040c);
            canvas.restore();
        }
    }

    public static class c extends e {
        public static final RectF h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f2074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f2075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f2076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f2077e;

        @Deprecated
        public float f;

        @Deprecated
        public float g;

        public c(float f, float f2, float f3, float f4) {
            this.f2074b = f;
            this.f2075c = f2;
            this.f2076d = f3;
            this.f2077e = f4;
        }

        @Override // d.b.a.b.h0.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            h.set(this.f2074b, this.f2075c, this.f2076d, this.f2077e);
            path.arcTo(h, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2079c;

        @Override // d.b.a.b.h0.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f2078b, this.f2079c);
            path.transform(matrix);
        }
    }

    public static abstract class e {
        public final Matrix a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {
        public static final Matrix a = new Matrix();

        public abstract void a(Matrix matrix, d.b.a.b.g0.a aVar, int i, Canvas canvas);
    }

    public m() {
        a(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f2) {
        float f3 = this.f2069e;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.f2067c;
        float f6 = this.f2068d;
        c cVar = new c(f5, f6, f5, f6);
        cVar.f = this.f2069e;
        cVar.g = f4;
        this.h.add(new a(cVar));
        this.f2069e = f2;
    }

    public void a(float f2, float f3) {
        d dVar = new d();
        dVar.f2078b = f2;
        dVar.f2079c = f3;
        this.g.add(dVar);
        b bVar = new b(dVar, this.f2067c, this.f2068d);
        float fA = bVar.a() + 270.0f;
        float fA2 = bVar.a() + 270.0f;
        a(fA);
        this.h.add(bVar);
        this.f2069e = fA2;
        this.f2067c = f2;
        this.f2068d = f3;
    }

    public void a(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.f2066b = f3;
        this.f2067c = f2;
        this.f2068d = f3;
        this.f2069e = f4;
        this.f = (f4 + f5) % 360.0f;
        this.g.clear();
        this.h.clear();
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        c cVar = new c(f2, f3, f4, f5);
        cVar.f = f6;
        cVar.g = f7;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        a(f6);
        this.h.add(aVar);
        this.f2069e = f9;
        double d2 = f8;
        this.f2067c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.f2068d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    public void a(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }
}
