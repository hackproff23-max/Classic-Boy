package c.f.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f860c;
    public int a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f861d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f862e = null;
    public int[] f = new int[8];
    public int[] g = new int[8];
    public float[] h = new float[8];
    public int i = -1;
    public int j = -1;
    public boolean k = false;

    public a(b bVar, c cVar) {
        this.f859b = bVar;
        this.f860c = cVar;
    }

    public final float a(g gVar) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == gVar.f874b) {
                return this.h[i];
            }
            i = this.g[i];
        }
        return 0.0f;
    }

    public final float a(g gVar, boolean z) {
        if (this.f862e == gVar) {
            this.f862e = null;
        }
        int i = this.i;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.a) {
            if (this.f[i] == gVar.f874b) {
                if (i == this.i) {
                    this.i = this.g[i];
                } else {
                    int[] iArr = this.g;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    gVar.b(this.f859b);
                }
                gVar.j--;
                this.a--;
                this.f[i] = -1;
                if (this.k) {
                    this.j = i;
                }
                return this.h[i];
            }
            i2++;
            i3 = i;
            i = this.g[i];
        }
        return 0.0f;
    }

    public final g a(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.f860c.f868c[this.f[i2]];
            }
            i2 = this.g[i2];
        }
        return null;
    }

    public g a(boolean[] zArr, g gVar) {
        g.a aVar;
        int i = this.i;
        g gVar2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.h[i] < 0.0f) {
                g gVar3 = this.f860c.f868c[this.f[i]];
                if ((zArr == null || !zArr[gVar3.f874b]) && gVar3 != gVar && ((aVar = gVar3.g) == g.a.SLACK || aVar == g.a.ERROR)) {
                    float f2 = this.h[i];
                    if (f2 < f) {
                        gVar2 = gVar3;
                        f = f2;
                    }
                }
            }
            i = this.g[i];
        }
        return gVar2;
    }

    public final void a() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            g gVar = this.f860c.f868c[this.f[i]];
            if (gVar != null) {
                gVar.b(this.f859b);
            }
            i = this.g[i];
        }
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.a = 0;
    }

    public final void a(g gVar, float f) {
        if (f == 0.0f) {
            a(gVar, true);
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            this.h[0] = f;
            this.f[0] = gVar.f874b;
            this.g[0] = -1;
            gVar.j++;
            gVar.a(this.f859b);
            this.a++;
            if (this.k) {
                return;
            }
            int i2 = this.j + 1;
            this.j = i2;
            int[] iArr = this.f;
            if (i2 >= iArr.length) {
                this.k = true;
                this.j = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
            int[] iArr2 = this.f;
            int i5 = iArr2[i];
            int i6 = gVar.f874b;
            if (i5 == i6) {
                this.h[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.g[i];
        }
        int length = this.j;
        int i7 = length + 1;
        if (this.k) {
            int[] iArr3 = this.f;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.f;
        if (length >= iArr4.length && this.a < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f;
                if (i8 >= iArr5.length) {
                    break;
                }
                if (iArr5[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr6 = this.f;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i9 = this.f861d * 2;
            this.f861d = i9;
            this.k = false;
            this.j = length - 1;
            this.h = Arrays.copyOf(this.h, i9);
            this.f = Arrays.copyOf(this.f, this.f861d);
            this.g = Arrays.copyOf(this.g, this.f861d);
        }
        this.f[length] = gVar.f874b;
        this.h[length] = f;
        int[] iArr7 = this.g;
        if (i3 != -1) {
            iArr7[length] = iArr7[i3];
            iArr7[i3] = length;
        } else {
            iArr7[length] = this.i;
            this.i = length;
        }
        gVar.j++;
        gVar.a(this.f859b);
        this.a++;
        if (!this.k) {
            this.j++;
        }
        if (this.a >= this.f.length) {
            this.k = true;
        }
        int i10 = this.j;
        int[] iArr8 = this.f;
        if (i10 >= iArr8.length) {
            this.k = true;
            this.j = iArr8.length - 1;
        }
    }

    public final void a(g gVar, float f, boolean z) {
        if (f == 0.0f) {
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            this.h[0] = f;
            this.f[0] = gVar.f874b;
            this.g[0] = -1;
            gVar.j++;
            gVar.a(this.f859b);
            this.a++;
            if (this.k) {
                return;
            }
            int i2 = this.j + 1;
            this.j = i2;
            int[] iArr = this.f;
            if (i2 >= iArr.length) {
                this.k = true;
                this.j = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
            int[] iArr2 = this.f;
            int i5 = iArr2[i];
            int i6 = gVar.f874b;
            if (i5 == i6) {
                float[] fArr = this.h;
                fArr[i] = fArr[i] + f;
                if (fArr[i] == 0.0f) {
                    if (i == this.i) {
                        this.i = this.g[i];
                    } else {
                        int[] iArr3 = this.g;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        gVar.b(this.f859b);
                    }
                    if (this.k) {
                        this.j = i;
                    }
                    gVar.j--;
                    this.a--;
                    return;
                }
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.g[i];
        }
        int length = this.j;
        int i7 = length + 1;
        if (this.k) {
            int[] iArr4 = this.f;
            if (iArr4[length] != -1) {
                length = iArr4.length;
            }
        } else {
            length = i7;
        }
        int[] iArr5 = this.f;
        if (length >= iArr5.length && this.a < iArr5.length) {
            int i8 = 0;
            while (true) {
                int[] iArr6 = this.f;
                if (i8 >= iArr6.length) {
                    break;
                }
                if (iArr6[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr7 = this.f;
        if (length >= iArr7.length) {
            length = iArr7.length;
            int i9 = this.f861d * 2;
            this.f861d = i9;
            this.k = false;
            this.j = length - 1;
            this.h = Arrays.copyOf(this.h, i9);
            this.f = Arrays.copyOf(this.f, this.f861d);
            this.g = Arrays.copyOf(this.g, this.f861d);
        }
        this.f[length] = gVar.f874b;
        this.h[length] = f;
        int[] iArr8 = this.g;
        if (i3 != -1) {
            iArr8[length] = iArr8[i3];
            iArr8[i3] = length;
        } else {
            iArr8[length] = this.i;
            this.i = length;
        }
        gVar.j++;
        gVar.a(this.f859b);
        this.a++;
        if (!this.k) {
            this.j++;
        }
        int i10 = this.j;
        int[] iArr9 = this.f;
        if (i10 >= iArr9.length) {
            this.k = true;
            this.j = iArr9.length - 1;
        }
    }

    public final float b(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.h[i2];
            }
            i2 = this.g[i2];
        }
        return 0.0f;
    }

    public final boolean b(g gVar) {
        return gVar.j <= 1;
    }

    public String toString() {
        int i = this.i;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            StringBuilder sbA = d.a.a.a.a.a(d.a.a.a.a.b(string, " -> "));
            sbA.append(this.h[i]);
            sbA.append(" : ");
            StringBuilder sbA2 = d.a.a.a.a.a(sbA.toString());
            sbA2.append(this.f860c.f868c[this.f[i]]);
            string = sbA2.toString();
            i = this.g[i];
        }
        return string;
    }
}
