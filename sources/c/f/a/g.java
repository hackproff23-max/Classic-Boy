package c.f.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static int k = 1;
    public String a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f877e;
    public a g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f874b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f875c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f876d = 0;
    public float[] f = new float[7];
    public b[] h = new b[8];
    public int i = 0;
    public int j = 0;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public g(a aVar) {
        this.g = aVar;
    }

    public void a() {
        this.a = null;
        this.g = a.UNKNOWN;
        this.f876d = 0;
        this.f874b = -1;
        this.f875c = -1;
        this.f877e = 0.0f;
        this.i = 0;
        this.j = 0;
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.i;
            if (i >= i2) {
                b[] bVarArr = this.h;
                if (i2 >= bVarArr.length) {
                    this.h = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.h;
                int i3 = this.i;
                bVarArr2[i3] = bVar;
                this.i = i3 + 1;
                return;
            }
            if (this.h[i] == bVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(b bVar) {
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.h[i2] == bVar) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    b[] bVarArr = this.h;
                    int i4 = i2 + i3;
                    bVarArr[i4] = bVarArr[i4 + 1];
                }
                this.i--;
                return;
            }
        }
    }

    public final void c(b bVar) {
        g gVar;
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            b[] bVarArr = this.h;
            c.f.a.a aVar = bVarArr[i2].f865d;
            b bVar2 = bVarArr[i2];
            while (true) {
                int i3 = aVar.i;
                int i4 = 0;
                while (true) {
                    if (i3 == -1 || i4 >= aVar.a) {
                        break;
                    }
                    int i5 = aVar.f[i3];
                    gVar = bVar.a;
                    if (i5 == gVar.f874b) {
                        break;
                    }
                    i3 = aVar.g[i3];
                    i4++;
                }
                float f = aVar.h[i3];
                aVar.a(gVar, false);
                c.f.a.a aVar2 = bVar.f865d;
                int i6 = aVar2.i;
                for (int i7 = 0; i6 != -1 && i7 < aVar2.a; i7++) {
                    aVar.a(aVar.f860c.f868c[aVar2.f[i6]], aVar2.h[i6] * f, false);
                    i6 = aVar2.g[i6];
                }
                bVar2.f863b = (bVar.f863b * f) + bVar2.f863b;
            }
        }
        this.i = 0;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("");
        sbA.append(this.a);
        return sbA.toString();
    }
}
