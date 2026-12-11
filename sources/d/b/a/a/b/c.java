package d.b.a.a.b;

import android.os.Parcel;
import android.os.Parcelable;
import d.b.a.a.b.l.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c extends d.b.a.a.b.l.p.a {
    public static final Parcelable.Creator<c> CREATOR = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final int f1878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1879d;

    public c(String str, int i, long j) {
        this.f1877b = str;
        this.f1878c = i;
        this.f1879d = j;
    }

    public long e() {
        long j = this.f1879d;
        return j == -1 ? this.f1878c : j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f1877b;
            if (((str != null && str.equals(cVar.f1877b)) || (this.f1877b == null && cVar.f1877b == null)) && e() == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1877b, Long.valueOf(e())});
    }

    public String toString() {
        n nVarC = b.a.a.a.a.c(this);
        nVarC.a("name", this.f1877b);
        nVarC.a("version", Long.valueOf(e()));
        return nVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = d.b.a.a.b.l.o.a(parcel);
        d.b.a.a.b.l.o.a(parcel, 1, this.f1877b, false);
        d.b.a.a.b.l.o.a(parcel, 2, this.f1878c);
        long jE = e();
        d.b.a.a.b.l.o.c(parcel, 3, 8);
        parcel.writeLong(jE);
        d.b.a.a.b.l.o.j(parcel, iA);
    }
}
