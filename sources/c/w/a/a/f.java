package c.w.a.a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class f implements Interpolator {
    public float[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f1540b;

    public f(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayA = b.a.a.a.a.a(context.getResources(), context.getTheme(), attributeSet, a.l);
        if (b.a.a.a.a.a(xmlPullParser, "pathData")) {
            String strA = b.a.a.a.a.a(typedArrayA, xmlPullParser, "pathData", 4);
            Path pathB = b.a.a.a.a.b(strA);
            if (pathB == null) {
                throw new InflateException(d.a.a.a.a.b("The path is null, which is created from ", strA));
            }
            a(pathB);
        } else {
            if (!b.a.a.a.a.a(xmlPullParser, "controlX1")) {
                throw new InflateException("pathInterpolator requires the controlX1 attribute");
            }
            if (!b.a.a.a.a.a(xmlPullParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }
            float fA = b.a.a.a.a.a(typedArrayA, xmlPullParser, "controlX1", 0, 0.0f);
            float fA2 = b.a.a.a.a.a(typedArrayA, xmlPullParser, "controlY1", 1, 0.0f);
            boolean zA = b.a.a.a.a.a(xmlPullParser, "controlX2");
            if (zA != b.a.a.a.a.a(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }
            if (zA) {
                float fA3 = b.a.a.a.a.a(typedArrayA, xmlPullParser, "controlX2", 2, 0.0f);
                float fA4 = b.a.a.a.a.a(typedArrayA, xmlPullParser, "controlY2", 3, 0.0f);
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.cubicTo(fA, fA2, fA3, fA4, 1.0f, 1.0f);
                a(path);
            } else {
                Path path2 = new Path();
                path2.moveTo(0.0f, 0.0f);
                path2.quadTo(fA, fA2, 1.0f, 1.0f);
                a(path2);
            }
        }
        typedArrayA.recycle();
    }

    public final void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.a = new float[iMin];
        this.f1540b = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.a[i2] = fArr[0];
            this.f1540b[i2] = fArr[1];
        }
        if (Math.abs(this.a[0]) <= 1.0E-5d && Math.abs(this.f1540b[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f1540b[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < iMin) {
                    float[] fArr2 = this.a;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sbA = d.a.a.a.a.a("The Path must start at (0,0) and end at (1,1) start: ");
        sbA.append(this.a[0]);
        sbA.append(",");
        sbA.append(this.f1540b[0]);
        sbA.append(" end:");
        int i6 = iMin - 1;
        sbA.append(this.a[i6]);
        sbA.append(",");
        sbA.append(this.f1540b[i6]);
        throw new IllegalArgumentException(sbA.toString());
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f1540b[i];
        }
        float f3 = (f - fArr[i]) / f2;
        float[] fArr2 = this.f1540b;
        float f4 = fArr2[i];
        return ((fArr2[length] - f4) * f3) + f4;
    }
}
