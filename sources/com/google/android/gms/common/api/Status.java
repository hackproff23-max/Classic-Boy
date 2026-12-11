package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d.b.a.a.b.k.i;
import d.b.a.a.b.l.n;
import d.b.a.a.b.l.o;
import d.b.a.a.b.l.p.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;
    public static final Status f = new Status(0, null);
    public static final Status g;
    public static final Status h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f1578e;

    static {
        new Status(14, null);
        new Status(8, null);
        g = new Status(15, null);
        h = new Status(16, null);
        new Status(17, null);
        new Status(18, null);
        CREATOR = new i();
    }

    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f1575b = i;
        this.f1576c = i2;
        this.f1577d = str;
        this.f1578e = pendingIntent;
    }

    public Status(int i, String str) {
        this.f1575b = 1;
        this.f1576c = i;
        this.f1577d = str;
        this.f1578e = null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f1575b == status.f1575b && this.f1576c == status.f1576c && b.a.a.a.a.b(this.f1577d, status.f1577d) && b.a.a.a.a.b(this.f1578e, status.f1578e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1575b), Integer.valueOf(this.f1576c), this.f1577d, this.f1578e});
    }

    public final String toString() {
        n nVarC = b.a.a.a.a.c(this);
        String string = this.f1577d;
        if (string == null) {
            int i = this.f1576c;
            switch (i) {
                case -1:
                    string = "SUCCESS_CACHE";
                    break;
                case 0:
                    string = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb = new StringBuilder(32);
                    sb.append("unknown status code: ");
                    sb.append(i);
                    string = sb.toString();
                    break;
                case 2:
                    string = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    string = "SERVICE_DISABLED";
                    break;
                case 4:
                    string = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    string = "INVALID_ACCOUNT";
                    break;
                case 6:
                    string = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    string = "NETWORK_ERROR";
                    break;
                case 8:
                    string = "INTERNAL_ERROR";
                    break;
                case 10:
                    string = "DEVELOPER_ERROR";
                    break;
                case 13:
                    string = "ERROR";
                    break;
                case 14:
                    string = "INTERRUPTED";
                    break;
                case 15:
                    string = "TIMEOUT";
                    break;
                case 16:
                    string = "CANCELED";
                    break;
                case 17:
                    string = "API_NOT_CONNECTED";
                    break;
                case 18:
                    string = "DEAD_CLIENT";
                    break;
            }
        }
        nVarC.a("statusCode", string);
        nVarC.a("resolution", this.f1578e);
        return nVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = o.a(parcel);
        o.a(parcel, 1, this.f1576c);
        o.a(parcel, 2, this.f1577d, false);
        o.a(parcel, 3, (Parcelable) this.f1578e, i, false);
        o.a(parcel, 1000, this.f1575b);
        o.j(parcel, iA);
    }
}
