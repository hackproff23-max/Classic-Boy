package d.b.a.a.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import d.b.a.a.b.l.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d.b.a.a.b.l.p.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f1873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1874e;
    public static final a f = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new o();

    public a(int i) {
        this.f1871b = 1;
        this.f1872c = i;
        this.f1873d = null;
        this.f1874e = null;
    }

    public a(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f1871b = i;
        this.f1872c = i2;
        this.f1873d = pendingIntent;
        this.f1874e = str;
    }

    public a(int i, PendingIntent pendingIntent) {
        this.f1871b = 1;
        this.f1872c = i;
        this.f1873d = pendingIntent;
        this.f1874e = null;
    }

    public static String a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean e() {
        return this.f1872c == 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1872c == aVar.f1872c && b.a.a.a.a.b(this.f1873d, aVar.f1873d) && b.a.a.a.a.b(this.f1874e, aVar.f1874e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1872c), this.f1873d, this.f1874e});
    }

    public final String toString() {
        n nVarC = b.a.a.a.a.c(this);
        nVarC.a("statusCode", a(this.f1872c));
        nVarC.a("resolution", this.f1873d);
        nVarC.a("message", this.f1874e);
        return nVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = d.b.a.a.b.l.o.a(parcel);
        d.b.a.a.b.l.o.a(parcel, 1, this.f1871b);
        d.b.a.a.b.l.o.a(parcel, 2, this.f1872c);
        d.b.a.a.b.l.o.a(parcel, 3, (Parcelable) this.f1873d, i, false);
        d.b.a.a.b.l.o.a(parcel, 4, this.f1874e, false);
        d.b.a.a.b.l.o.j(parcel, iA);
    }
}
