package c.e;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f827d;

    public e() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f827d = iHighestOneBit - 1;
        this.a = new int[iHighestOneBit];
    }

    public int a() {
        return (this.f826c - this.f825b) & this.f827d;
    }

    public void a(int i) {
        int[] iArr = this.a;
        int i2 = this.f826c;
        iArr[i2] = i;
        int i3 = this.f827d & (i2 + 1);
        this.f826c = i3;
        int i4 = this.f825b;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy(this.a, 0, iArr2, i5, this.f825b);
            this.a = iArr2;
            this.f825b = 0;
            this.f826c = length;
            this.f827d = i6 - 1;
        }
    }

    public int b(int i) {
        if (i < 0 || i >= a()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.a[this.f827d & (this.f825b + i)];
    }
}
