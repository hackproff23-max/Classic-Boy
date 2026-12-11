package d.b.a.a.b.l;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<T extends IInterface> extends b<T> implements d.b.a.a.b.k.a.e {
    public final Set<Scope> v;
    public final Account w;

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public g(Context context, Looper looper, int i, c cVar, d.b.a.a.b.k.d dVar, d.b.a.a.b.k.e eVar) {
        h hVarA = h.a(context);
        d.b.a.a.b.d dVar2 = d.b.a.a.b.d.f1881c;
        o.a(dVar);
        o.a(eVar);
        super(context, looper, hVarA, dVar2, i, new r(dVar), new s(eVar), cVar.f1933d);
        this.w = cVar.a;
        Set<Scope> set = cVar.f1931b;
        Iterator<Scope> it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.v = set;
    }

    @Override // d.b.a.a.b.k.a.e
    public Set<Scope> e() {
        return h() ? this.v : Collections.emptySet();
    }

    @Override // d.b.a.a.b.k.a.e
    public int j() {
        return d.b.a.a.b.e.a;
    }
}
