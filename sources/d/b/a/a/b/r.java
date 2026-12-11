package d.b.a.a.b;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import d.b.a.a.b.l.a0;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends d.b.a.a.d.b.b implements a0 {
    public int a;

    public r(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        d.b.a.a.b.l.o.a(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // d.b.a.a.d.b.b
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            d.b.a.a.c.a aVarB = b();
            parcel2.writeNoException();
            d.b.a.a.d.b.c.a(parcel2, aVarB);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int iC = c();
        parcel2.writeNoException();
        parcel2.writeInt(iC);
        return true;
    }

    @Override // d.b.a.a.b.l.a0
    public final d.b.a.a.c.a b() {
        return new d.b.a.a.c.b(d());
    }

    @Override // d.b.a.a.b.l.a0
    public final int c() {
        return this.a;
    }

    public abstract byte[] d();

    public boolean equals(Object obj) {
        d.b.a.a.c.a aVarB;
        if (obj != null && (obj instanceof a0)) {
            try {
                a0 a0Var = (a0) obj;
                if (a0Var.c() == this.a && (aVarB = a0Var.b()) != null) {
                    return Arrays.equals(d(), (byte[]) d.b.a.a.c.b.a(aVarB));
                }
                return false;
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a;
    }
}
