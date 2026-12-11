package d.b.a.a.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ c createFromParcel(Parcel parcel) {
        int iB = d.b.a.a.b.l.o.b(parcel);
        String strB = null;
        int iF = 0;
        long j = -1;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            int i2 = 65535 & i;
            if (i2 == 1) {
                strB = d.b.a.a.b.l.o.b(parcel, i);
            } else if (i2 == 2) {
                iF = d.b.a.a.b.l.o.f(parcel, i);
            } else if (i2 != 3) {
                d.b.a.a.b.l.o.h(parcel, i);
            } else {
                d.b.a.a.b.l.o.b(parcel, i, 8);
                j = parcel.readLong();
            }
        }
        d.b.a.a.b.l.o.c(parcel, iB);
        return new c(strB, iF, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ c[] newArray(int i) {
        return new c[i];
    }
}
