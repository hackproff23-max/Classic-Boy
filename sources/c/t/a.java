package c.t;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: c.t.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0045a extends Binder implements a {

        /* JADX INFO: renamed from: c.t.a$a$a, reason: collision with other inner class name */
        public static class C0046a implements a {
            public IBinder a;

            public C0046a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // c.t.a
            public void a(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    parcelObtain.writeStringArray(strArr);
                    this.a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0046a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }

    void a(String[] strArr);
}
