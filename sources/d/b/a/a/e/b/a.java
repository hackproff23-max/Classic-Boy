package d.b.a.a.e.b;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import d.b.a.a.b.l.g;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public class a extends g<d> implements d.b.a.a.e.e {
    public Integer A;
    public final boolean x;
    public final d.b.a.a.b.l.c y;
    public final Bundle z;

    public a(Context context, Looper looper, d.b.a.a.b.l.c cVar, d.b.a.a.b.k.d dVar, d.b.a.a.b.k.e eVar) {
        d.b.a.a.e.a aVar = cVar.f1934e;
        Integer num = cVar.f;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", cVar.a);
        if (num != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        if (aVar != null) {
            bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", aVar.a);
            bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", aVar.f1968b);
            bundle.putString("com.google.android.gms.signin.internal.serverClientId", aVar.f1969c);
            bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
            bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", aVar.f1970d);
            bundle.putString("com.google.android.gms.signin.internal.hostedDomain", aVar.f1971e);
            bundle.putString("com.google.android.gms.signin.internal.logSessionId", aVar.f);
            bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", aVar.g);
            Long l = aVar.h;
            if (l != null) {
                bundle.putLong("com.google.android.gms.signin.internal.authApiSignInModuleVersion", l.longValue());
            }
            Long l2 = aVar.i;
            if (l2 != null) {
                bundle.putLong("com.google.android.gms.signin.internal.realClientLibraryVersion", l2.longValue());
            }
        }
        super(context, looper, 44, cVar, dVar, eVar);
        this.x = true;
        this.y = cVar;
        this.z = bundle;
        this.A = cVar.f;
    }

    @Override // d.b.a.a.b.l.b
    public /* synthetic */ IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new f(iBinder);
    }

    @Override // d.b.a.a.e.e
    public final void g() {
        d.b.a.a.b.l.b.d dVar = new d.b.a.a.b.l.b.d();
        o.a(dVar, "Connection progress callbacks cannot be null.");
        this.h = dVar;
        b(2, null);
    }

    @Override // d.b.a.a.b.l.b, d.b.a.a.b.k.a.e
    public boolean h() {
        return this.x;
    }

    @Override // d.b.a.a.b.l.g, d.b.a.a.b.k.a.e
    public int j() {
        return 12451000;
    }

    @Override // d.b.a.a.b.l.b
    public Bundle k() {
        if (!this.f1919b.getPackageName().equals(this.y.f1932c)) {
            this.z.putString("com.google.android.gms.signin.internal.realClientPackageName", this.y.f1932c);
        }
        return this.z;
    }

    @Override // d.b.a.a.b.l.b
    public String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // d.b.a.a.b.l.b
    public String m() {
        return "com.google.android.gms.signin.service.START";
    }
}
