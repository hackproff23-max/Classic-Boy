package d.b.a.a.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator<a> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a createFromParcel(Parcel parcel) {
        int iB = d.b.a.a.b.l.o.b(parcel);
        int iF = 0;
        PendingIntent pendingIntent = null;
        String strB = null;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            int i2 = 65535 & i;
            if (i2 == 1) {
                iF = d.b.a.a.b.l.o.f(parcel, i);
            } else if (i2 == 2) {
                iF2 = d.b.a.a.b.l.o.f(parcel, i);
            } else if (i2 == 3) {
                pendingIntent = (PendingIntent) d.b.a.a.b.l.o.a(parcel, i, PendingIntent.CREATOR);
            } else if (i2 != 4) {
                d.b.a.a.b.l.o.h(parcel, i);
            } else {
                strB = d.b.a.a.b.l.o.b(parcel, i);
            }
        }
        d.b.a.a.b.l.o.c(parcel, iB);
        return new a(iF, iF2, pendingIntent, strB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a[] newArray(int i) {
        return new a[i];
    }
}
