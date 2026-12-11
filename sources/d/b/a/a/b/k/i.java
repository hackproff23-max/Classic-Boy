package d.b.a.a.b.k;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status createFromParcel(Parcel parcel) {
        int iB = o.b(parcel);
        int iF = 0;
        String strB = null;
        PendingIntent pendingIntent = null;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            int i2 = 65535 & i;
            if (i2 == 1) {
                iF2 = o.f(parcel, i);
            } else if (i2 == 2) {
                strB = o.b(parcel, i);
            } else if (i2 == 3) {
                pendingIntent = (PendingIntent) o.a(parcel, i, PendingIntent.CREATOR);
            } else if (i2 != 1000) {
                o.h(parcel, i);
            } else {
                iF = o.f(parcel, i);
            }
        }
        o.c(parcel, iB);
        return new Status(iF, iF2, strB, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }
}
