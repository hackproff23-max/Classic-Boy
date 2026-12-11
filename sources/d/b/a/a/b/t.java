package d.b.a.a.b;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class t extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakReference<byte[]> f1965c = new WeakReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<byte[]> f1966b;

    public t(byte[] bArr) {
        super(bArr);
        this.f1966b = f1965c;
    }

    @Override // d.b.a.a.b.r
    public final byte[] d() {
        byte[] bArrE;
        synchronized (this) {
            bArrE = this.f1966b.get();
            if (bArrE == null) {
                bArrE = e();
                this.f1966b = new WeakReference<>(bArrE);
            }
        }
        return bArrE;
    }

    public abstract byte[] e();
}
