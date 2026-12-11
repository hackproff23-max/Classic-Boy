package d.b.a.a.b.l;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f createFromParcel(Parcel parcel) {
        int iB = o.b(parcel);
        String strB = null;
        IBinder iBinderE = null;
        Scope[] scopeArr = null;
        Bundle bundleA = null;
        Account account = null;
        d.b.a.a.b.c[] cVarArr = null;
        d.b.a.a.b.c[] cVarArr2 = null;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        boolean zD = false;
        while (parcel.dataPosition() < iB) {
            int i = parcel.readInt();
            switch (65535 & i) {
                case 1:
                    iF = o.f(parcel, i);
                    break;
                case 2:
                    iF2 = o.f(parcel, i);
                    break;
                case 3:
                    iF3 = o.f(parcel, i);
                    break;
                case 4:
                    strB = o.b(parcel, i);
                    break;
                case 5:
                    iBinderE = o.e(parcel, i);
                    break;
                case 6:
                    scopeArr = (Scope[]) o.b(parcel, i, Scope.CREATOR);
                    break;
                case 7:
                    bundleA = o.a(parcel, i);
                    break;
                case 8:
                    account = (Account) o.a(parcel, i, Account.CREATOR);
                    break;
                case 9:
                default:
                    o.h(parcel, i);
                    break;
                case 10:
                    cVarArr = (d.b.a.a.b.c[]) o.b(parcel, i, d.b.a.a.b.c.CREATOR);
                    break;
                case 11:
                    cVarArr2 = (d.b.a.a.b.c[]) o.b(parcel, i, d.b.a.a.b.c.CREATOR);
                    break;
                case 12:
                    zD = o.d(parcel, i);
                    break;
            }
        }
        o.c(parcel, iB);
        return new f(iF, iF2, iF3, strB, iBinderE, scopeArr, bundleA, account, cVarArr, cVarArr2, zD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
