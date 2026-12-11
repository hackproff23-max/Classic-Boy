package c.v;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public class g<T> extends Property<T, Float> {
    public final Property<T, PointF> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PathMeasure f1490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f1492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f1493e;
    public float f;

    public g(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f1492d = new float[2];
        this.f1493e = new PointF();
        this.a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f1490b = pathMeasure;
        this.f1491c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    public Float get(Object obj) {
        return Float.valueOf(this.f);
    }

    @Override // android.util.Property
    public void set(Object obj, Float f) {
        Float f2 = f;
        this.f = f2.floatValue();
        this.f1490b.getPosTan(f2.floatValue() * this.f1491c, this.f1492d, null);
        PointF pointF = this.f1493e;
        float[] fArr = this.f1492d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.a.set(obj, pointF);
    }
}
