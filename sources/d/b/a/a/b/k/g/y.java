package d.b.a.a.b.k.g;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class y<T> extends k {
    public final d.b.a.a.f.a<T> a;

    public y(int i, d.b.a.a.f.a<T> aVar) {
        super(i);
        this.a = aVar;
    }

    @Override // d.b.a.a.b.k.g.t
    public void a(Status status) {
        d.b.a.a.f.a<T> aVar = this.a;
        aVar.a.a(new d.b.a.a.b.k.b(status));
    }

    @Override // d.b.a.a.b.k.g.t
    public final void a(d.a<?> aVar) throws DeadObjectException {
        try {
            b(aVar);
        } catch (DeadObjectException e2) {
            Status statusA = t.a(e2);
            d.b.a.a.f.a<T> aVar2 = this.a;
            aVar2.a.a(new d.b.a.a.b.k.b(statusA));
            throw e2;
        } catch (RemoteException e3) {
            Status statusA2 = t.a(e3);
            d.b.a.a.f.a<T> aVar3 = this.a;
            aVar3.a.a(new d.b.a.a.b.k.b(statusA2));
        } catch (RuntimeException e4) {
            this.a.a.a(e4);
        }
    }

    public abstract void b(d.a<?> aVar);
}
