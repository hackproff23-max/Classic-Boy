package d.b.a.a.b.l;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public interface k extends IInterface {

    public static abstract class a extends d.b.a.a.d.b.b implements k {
        public a() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override // d.b.a.a.d.b.b
        public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                ((b.i) this).a(parcel.readInt(), parcel.readStrongBinder(), (Bundle) d.b.a.a.d.b.c.a(parcel, Bundle.CREATOR));
            } else if (i == 2) {
                parcel.readInt();
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            } else {
                if (i != 3) {
                    return false;
                }
                int i3 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                t tVar = (t) d.b.a.a.d.b.c.a(parcel, t.CREATOR);
                b.i iVar = (b.i) this;
                o.a(iVar.a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                o.a(tVar);
                iVar.a.s = tVar;
                iVar.a(i3, strongBinder, tVar.f1951b);
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
