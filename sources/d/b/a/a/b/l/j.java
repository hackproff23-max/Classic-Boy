package d.b.a.a.b.l;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface j extends IInterface {

    public static abstract class a extends d.b.a.a.d.b.b implements j {

        /* JADX INFO: renamed from: d.b.a.a.b.l.j$a$a, reason: collision with other inner class name */
        public static class C0070a extends d.b.a.a.d.b.a implements j {
            public C0070a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // d.b.a.a.b.l.j
            public final Account a() {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(this.f1967b);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        this.a.transact(2, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain.recycle();
                        Account account = (Account) d.b.a.a.d.b.c.a(parcelObtain2, Account.CREATOR);
                        parcelObtain2.recycle();
                        return account;
                    } catch (RuntimeException e2) {
                        parcelObtain2.recycle();
                        throw e2;
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public static j a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new C0070a(iBinder);
        }
    }

    Account a();
}
