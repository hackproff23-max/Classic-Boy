package d.b.a.b.g0;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int[] h = new int[3];
    public static final float[] i = {0.0f, 0.5f, 1.0f};
    public static final int[] j = new int[4];
    public static final float[] k = {0.0f, 0.0f, 0.5f, 1.0f};
    public final Paint a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f2039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f2040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2042e;
    public int f;
    public final Path g = new Path();

    public a() {
        a(-16777216);
        Paint paint = new Paint(4);
        this.f2039b = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.a = paint2;
        paint2.setColor(this.f2041d);
        this.f2040c = new Paint(this.f2039b);
    }

    public void a(int i2) {
        this.f2041d = c.h.f.a.b(i2, 68);
        this.f2042e = c.h.f.a.b(i2, 20);
        this.f = c.h.f.a.b(i2, 0);
    }
}
