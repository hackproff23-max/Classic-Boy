package d.c.a.v0;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f2716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2717c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2718d = 0;

    public l(int i) {
        this.a = i;
        this.f2716b = new float[i];
    }

    public float a(float f) {
        int i = this.a;
        if (i <= 1) {
            return f;
        }
        float f2 = 0.0f;
        float[] fArr = this.f2716b;
        int i2 = this.f2717c;
        fArr[i2] = f;
        int i3 = i2 + 1;
        this.f2717c = i3;
        this.f2718d++;
        int i4 = 0;
        if (i3 >= i) {
            this.f2717c = 0;
        }
        if (this.f2718d >= this.a) {
            float[] fArr2 = this.f2716b;
            int length = fArr2.length;
            while (i4 < length) {
                f2 += fArr2[i4];
                i4++;
            }
            return f2 / this.a;
        }
        while (true) {
            long j = i4;
            long j2 = this.f2718d;
            if (j >= j2) {
                return f2;
            }
            f2 = (f2 + this.f2716b[i4]) / j2;
            i4++;
        }
    }

    public void a() {
        this.f2717c = 0;
        this.f2718d = 0L;
    }
}
