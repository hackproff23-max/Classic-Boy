package d.b.b.t;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class o extends Number {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2273b;

    public o(String str) {
        this.f2273b = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f2273b);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f2273b);
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f2273b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f2273b);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f2273b).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f2273b);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f2273b).longValue();
        }
    }

    public String toString() {
        return this.f2273b;
    }
}
