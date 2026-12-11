package c.p;

import androidx.media.AudioAttributesCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {
    public int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1341b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1342c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1343d = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f1341b != cVar.f1341b) {
            return false;
        }
        int i = this.f1342c;
        int i2 = cVar.f1342c;
        int iA = cVar.f1343d;
        if (iA == -1) {
            iA = AudioAttributesCompat.a(false, i2, cVar.a);
        }
        if (iA == 6) {
            i2 |= 4;
        } else if (iA == 7) {
            i2 |= 1;
        }
        return i == (i2 & 273) && this.a == cVar.a && this.f1343d == cVar.f1343d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1341b), Integer.valueOf(this.f1342c), Integer.valueOf(this.a), Integer.valueOf(this.f1343d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1343d != -1) {
            sb.append(" stream=");
            sb.append(this.f1343d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.a(this.a));
        sb.append(" content=");
        sb.append(this.f1341b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1342c).toUpperCase());
        return sb.toString();
    }
}
