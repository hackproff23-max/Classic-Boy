package c.b.k;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static v f496d;
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f498c;

    public void a(long j, double d2, double d3) {
        float f = (j - 946728000000L) / 8.64E7f;
        float f2 = (0.01720197f * f) + 6.24006f;
        double d4 = f2;
        double dSin = Math.sin(d4) * 0.03341960161924362d;
        Double.isNaN(d4);
        double dSin2 = (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + dSin + d4 + 1.796593063d + 3.141592653589793d;
        double d5 = (-d3) / 360.0d;
        double d6 = f - 9.0E-4f;
        Double.isNaN(d6);
        double dRound = Math.round(d6 - d5) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = (Math.sin(2.0d * dSin2) * (-0.0069d)) + (Math.sin(d4) * 0.0053d) + dRound + d5;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin2));
        double d7 = 0.01745329238474369d * d2;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d7))) / (Math.cos(dAsin) * Math.cos(d7));
        if (dSin4 >= 1.0d) {
            this.f498c = 1;
        } else {
            if (dSin4 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
                Double.isNaN(dAcos);
                this.a = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
                Double.isNaN(dAcos);
                long jRound = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
                this.f497b = jRound;
                if (jRound >= j || this.a <= j) {
                    this.f498c = 1;
                    return;
                } else {
                    this.f498c = 0;
                    return;
                }
            }
            this.f498c = 0;
        }
        this.a = -1L;
        this.f497b = -1L;
    }
}
