package d.b.a.a.b.l;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a extends j.a {
    public static Account a(j jVar) {
        if (jVar != null) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return jVar.a();
            } catch (RemoteException unused) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
                return null;
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return null;
    }
}
