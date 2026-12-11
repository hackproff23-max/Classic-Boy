package c.l.a.a;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Interpolator {
    public final float[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1254b;

    public d(float[] fArr) {
        this.a = fArr;
        this.f1254b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.a;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f1254b;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.a;
        return ((fArr2[iMin + 1] - fArr2[iMin]) * f3) + fArr2[iMin];
    }
}
