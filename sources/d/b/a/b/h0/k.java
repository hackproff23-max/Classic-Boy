package d.b.a.b.h0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public final m[] a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f2060b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f2061c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f2062d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f2063e = new m();
    public final float[] f = new float[2];
    public final float[] g = new float[2];

    public interface a {
    }

    public k() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new m();
            this.f2060b[i] = new Matrix();
            this.f2061c[i] = new Matrix();
        }
    }

    public void a(j jVar, float f, RectF rectF, a aVar, Path path) {
        float fCenterX;
        float f2;
        f fVar;
        c cVar;
        d dVar;
        float f3;
        float f4;
        path.rewind();
        char c2 = 0;
        int i = 0;
        while (i < 4) {
            if (i == 1) {
                cVar = jVar.g;
            } else if (i != 2) {
                cVar = i != 3 ? jVar.f : jVar.f2055e;
            } else {
                cVar = jVar.h;
            }
            if (i == 1) {
                dVar = jVar.f2053c;
            } else if (i != 2) {
                dVar = i != 3 ? jVar.f2052b : jVar.a;
            } else {
                dVar = jVar.f2054d;
            }
            m mVar = this.a[i];
            if (dVar == null) {
                throw null;
            }
            dVar.a(mVar, 90.0f, f, cVar.a(rectF));
            int i2 = i + 1;
            float f5 = i2 * 90;
            this.f2060b[i].reset();
            PointF pointF = this.f2062d;
            if (i != 1) {
                if (i != 2) {
                    f3 = i != 3 ? rectF.right : rectF.left;
                    f4 = rectF.top;
                } else {
                    f3 = rectF.left;
                }
                pointF.set(f3, f4);
                Matrix matrix = this.f2060b[i];
                PointF pointF2 = this.f2062d;
                matrix.setTranslate(pointF2.x, pointF2.y);
                this.f2060b[i].preRotate(f5);
                float[] fArr = this.f;
                m[] mVarArr = this.a;
                fArr[0] = mVarArr[i].f2067c;
                fArr[1] = mVarArr[i].f2068d;
                this.f2060b[i].mapPoints(fArr);
                this.f2061c[i].reset();
                Matrix matrix2 = this.f2061c[i];
                float[] fArr2 = this.f;
                matrix2.setTranslate(fArr2[0], fArr2[1]);
                this.f2061c[i].preRotate(f5);
                i = i2;
            } else {
                f3 = rectF.right;
            }
            f4 = rectF.bottom;
            pointF.set(f3, f4);
            Matrix matrix3 = this.f2060b[i];
            PointF pointF3 = this.f2062d;
            matrix3.setTranslate(pointF3.x, pointF3.y);
            this.f2060b[i].preRotate(f5);
            float[] fArr3 = this.f;
            m[] mVarArr2 = this.a;
            fArr3[0] = mVarArr2[i].f2067c;
            fArr3[1] = mVarArr2[i].f2068d;
            this.f2060b[i].mapPoints(fArr3);
            this.f2061c[i].reset();
            Matrix matrix4 = this.f2061c[i];
            float[] fArr4 = this.f;
            matrix4.setTranslate(fArr4[0], fArr4[1]);
            this.f2061c[i].preRotate(f5);
            i = i2;
        }
        int i3 = 0;
        while (i3 < 4) {
            float[] fArr5 = this.f;
            m[] mVarArr3 = this.a;
            fArr5[c2] = mVarArr3[i3].a;
            fArr5[1] = mVarArr3[i3].f2066b;
            this.f2060b[i3].mapPoints(fArr5);
            float[] fArr6 = this.f;
            if (i3 == 0) {
                path.moveTo(fArr6[c2], fArr6[1]);
            } else {
                path.lineTo(fArr6[c2], fArr6[1]);
            }
            this.a[i3].a(this.f2060b[i3], path);
            if (aVar != null) {
                m mVar2 = this.a[i3];
                Matrix matrix5 = this.f2060b[i3];
                m.f[] fVarArr = g.this.f2045c;
                mVar2.a(mVar2.f);
                fVarArr[i3] = new l(mVar2, new ArrayList(mVar2.h), matrix5);
            }
            int i4 = i3 + 1;
            int i5 = i4 % 4;
            float[] fArr7 = this.f;
            m[] mVarArr4 = this.a;
            fArr7[c2] = mVarArr4[i3].f2067c;
            fArr7[1] = mVarArr4[i3].f2068d;
            this.f2060b[i3].mapPoints(fArr7);
            float[] fArr8 = this.g;
            m[] mVarArr5 = this.a;
            fArr8[c2] = mVarArr5[i5].a;
            fArr8[1] = mVarArr5[i5].f2066b;
            this.f2060b[i5].mapPoints(fArr8);
            float[] fArr9 = this.f;
            float f6 = fArr9[c2];
            float[] fArr10 = this.g;
            float fMax = Math.max(((float) Math.hypot(f6 - fArr10[c2], fArr9[1] - fArr10[1])) - 0.001f, 0.0f);
            float[] fArr11 = this.f;
            m[] mVarArr6 = this.a;
            fArr11[c2] = mVarArr6[i3].f2067c;
            fArr11[1] = mVarArr6[i3].f2068d;
            this.f2060b[i3].mapPoints(fArr11);
            if (i3 == 1 || i3 == 3) {
                fCenterX = rectF.centerX();
                f2 = this.f[c2];
            } else {
                fCenterX = rectF.centerY();
                f2 = this.f[1];
            }
            float fAbs = Math.abs(fCenterX - f2);
            this.f2063e.a(0.0f, 0.0f, 270.0f, 0.0f);
            if (i3 == 1) {
                fVar = jVar.k;
            } else if (i3 != 2) {
                fVar = i3 != 3 ? jVar.j : jVar.i;
            } else {
                fVar = jVar.l;
            }
            fVar.a(fMax, fAbs, f, this.f2063e);
            this.f2063e.a(this.f2061c[i3], path);
            if (aVar != null) {
                m mVar3 = this.f2063e;
                Matrix matrix6 = this.f2061c[i3];
                m.f[] fVarArr2 = g.this.f2046d;
                mVar3.a(mVar3.f);
                fVarArr2[i3] = new l(mVar3, new ArrayList(mVar3.h), matrix6);
            }
            i3 = i4;
            c2 = 0;
        }
        path.close();
    }
}
