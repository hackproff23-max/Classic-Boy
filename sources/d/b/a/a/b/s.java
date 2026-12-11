package d.b.a.a.b;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f1964b;

    public s(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f1964b = bArr;
    }

    @Override // d.b.a.a.b.r
    public final byte[] d() {
        return this.f1964b;
    }
}
