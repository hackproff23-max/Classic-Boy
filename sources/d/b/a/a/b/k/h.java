package d.b.a.a.b.k;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator<Scope> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope createFromParcel(Parcel parcel) {
        int iB = o.b(parcel);
        int iF = 0;
        String strB = null;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            int i2 = 65535 & i;
            if (i2 == 1) {
                iF = o.f(parcel, i);
            } else if (i2 != 2) {
                o.h(parcel, i);
            } else {
                strB = o.b(parcel, i);
            }
        }
        o.c(parcel, iB);
        return new Scope(iF, strB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope[] newArray(int i) {
        return new Scope[i];
    }
}
