package d.b.a.a.b.l;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Parcelable.Creator<t> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ t createFromParcel(Parcel parcel) {
        int iB = o.b(parcel);
        Bundle bundleA = null;
        d.b.a.a.b.c[] cVarArr = null;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            int i2 = 65535 & i;
            if (i2 == 1) {
                bundleA = o.a(parcel, i);
            } else if (i2 != 2) {
                o.h(parcel, i);
            } else {
                cVarArr = (d.b.a.a.b.c[]) o.b(parcel, i, d.b.a.a.b.c.CREATOR);
            }
        }
        o.c(parcel, iB);
        return new t(bundleA, cVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ t[] newArray(int i) {
        return new t[i];
    }
}
