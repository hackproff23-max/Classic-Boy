package c.v;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class i0 implements k0 {
    public final IBinder a;

    public i0(IBinder iBinder) {
        this.a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof i0) && ((i0) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
