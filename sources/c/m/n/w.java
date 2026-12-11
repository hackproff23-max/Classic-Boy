package c.m.n;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class w extends v {
    public final int a(boolean z) {
        boolean z2 = false;
        if (z) {
            for (int i = this.g; i >= this.f; i--) {
                int i2 = c(i).a;
                if (i2 == 0) {
                    z2 = true;
                } else if (z2 && i2 == this.f1286e - 1) {
                    return i;
                }
            }
            return -1;
        }
        for (int i3 = this.f; i3 <= this.g; i3++) {
            int i4 = c(i3).a;
            if (i4 == this.f1286e - 1) {
                z2 = true;
            } else if (z2 && i4 == 0) {
                return i3;
            }
        }
        return -1;
    }

    @Override // c.m.n.d
    public int a(boolean z, int i, int[] iArr) {
        int i2;
        int iA = ((e.b) this.f1283b).a(i);
        v.a aVarC = c(i);
        int i3 = aVarC.a;
        if (this.f1284c) {
            i2 = i3;
            int i4 = i2;
            int i5 = 1;
            int i6 = iA;
            for (int i7 = i + 1; i5 < this.f1286e && i7 <= this.g; i7++) {
                v.a aVarC2 = c(i7);
                i6 += aVarC2.f1306b;
                int i8 = aVarC2.a;
                if (i8 != i4) {
                    i5++;
                    if (!z ? i6 >= iA : i6 <= iA) {
                        i4 = i8;
                    } else {
                        iA = i6;
                        i = i7;
                        i2 = i8;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i9 = 1;
            int i10 = i3;
            v.a aVarC3 = aVarC;
            int i11 = iA;
            iA = ((e.b) this.f1283b).b(i) + iA;
            i2 = i10;
            for (int i12 = i - 1; i9 < this.f1286e && i12 >= this.f; i12--) {
                i11 -= aVarC3.f1306b;
                aVarC3 = c(i12);
                int i13 = aVarC3.a;
                if (i13 != i10) {
                    i9++;
                    int iB = ((e.b) this.f1283b).b(i12) + i11;
                    if (!z ? iB >= iA : iB <= iA) {
                        i10 = i13;
                    } else {
                        iA = iB;
                        i = i12;
                        i2 = i13;
                        i10 = i2;
                    }
                }
            }
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iA;
    }

    @Override // c.m.n.d
    public int b(boolean z, int i, int[] iArr) {
        int iB;
        int iA = ((e.b) this.f1283b).a(i);
        v.a aVarC = c(i);
        int i2 = aVarC.a;
        if (this.f1284c) {
            int i3 = 1;
            iB = iA - ((e.b) this.f1283b).b(i);
            int i4 = i2;
            for (int i5 = i - 1; i3 < this.f1286e && i5 >= this.f; i5--) {
                iA -= aVarC.f1306b;
                aVarC = c(i5);
                int i6 = aVarC.a;
                if (i6 != i4) {
                    i3++;
                    int iB2 = iA - ((e.b) this.f1283b).b(i5);
                    if (!z ? iB2 >= iB : iB2 <= iB) {
                        i4 = i6;
                    } else {
                        iB = iB2;
                        i = i5;
                        i2 = i6;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i7 = i2;
            int i8 = i7;
            int i9 = 1;
            int i10 = iA;
            for (int i11 = i + 1; i9 < this.f1286e && i11 <= this.g; i11++) {
                v.a aVarC2 = c(i11);
                i10 += aVarC2.f1306b;
                int i12 = aVarC2.a;
                if (i12 != i8) {
                    i9++;
                    if (!z ? i10 >= iA : i10 <= iA) {
                        i8 = i12;
                    } else {
                        iA = i10;
                        i = i11;
                        i7 = i12;
                        i8 = i7;
                    }
                }
            }
            iB = iA;
            i2 = i7;
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iB;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[PHI: r9
      0x00c4: PHI (r9v24 int) = (r9v13 int), (r9v4 int) binds: [B:77:0x00e7, B:65:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8 A[PHI: r9
      0x00c8: PHI (r9v17 int) = (r9v13 int), (r9v4 int) binds: [B:77:0x00e7, B:65:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c.m.n.v
    public boolean d(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iH;
        int i4;
        int iA = ((e.b) this.f1283b).a();
        int i5 = this.g;
        if (i5 < 0) {
            int i6 = this.i;
            i2 = i6 != -1 ? i6 : 0;
            i3 = (this.j.b() > 0 ? c(c()).a + 1 : i2) % this.f1286e;
            z2 = false;
            iH = 0;
        } else {
            if (i5 < c()) {
                return false;
            }
            int i7 = this.g;
            i2 = i7 + 1;
            i3 = c(i7).a;
            int iA2 = a(true);
            if (iA2 < 0) {
                iH = RecyclerView.UNDEFINED_DURATION;
                for (int i8 = 0; i8 < this.f1286e; i8++) {
                    iH = this.f1284c ? h(i8) : g(i8);
                    if (iH != Integer.MIN_VALUE) {
                        break;
                    }
                }
            } else {
                iH = this.f1284c ? b(false, iA2, (int[]) null) : a(true, iA2, (int[]) null);
            }
            if (!this.f1284c ? g(i3) >= iH : h(i3) <= iH) {
                i3++;
                if (i3 == this.f1286e) {
                    iH = this.f1284c ? b(false, (int[]) null) : a(true, (int[]) null);
                    i3 = 0;
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 < this.f1286e) {
                if (i2 == iA || (!z && a(i))) {
                    break;
                }
                int iH2 = this.f1284c ? h(i3) : g(i3);
                if (iH2 == Integer.MAX_VALUE || iH2 == Integer.MIN_VALUE) {
                    boolean z4 = this.f1284c;
                    if (i3 == 0) {
                        iH2 = z4 ? h(this.f1286e - 1) : g(this.f1286e - 1);
                        if (iH2 != Integer.MAX_VALUE && iH2 != Integer.MIN_VALUE) {
                            if (this.f1284c) {
                                i4 = -this.f1285d;
                            } else {
                                i4 = this.f1285d;
                            }
                            iH2 += i4;
                        }
                    } else {
                        iH2 = z4 ? g(i3 - 1) : h(i3 - 1);
                    }
                } else {
                    if (this.f1284c) {
                        i4 = -this.f1285d;
                    } else {
                        i4 = this.f1285d;
                    }
                    iH2 += i4;
                }
                int i9 = i2 + 1;
                int iA3 = a(i2, i3, iH2);
                if (z2) {
                    while (true) {
                        if (!this.f1284c) {
                            if (iH2 + iA3 >= iH) {
                                break;
                            }
                            if (i9 != iA) {
                            }
                            return true;
                        }
                        if (iH2 - iA3 <= iH) {
                            break;
                        }
                        if (i9 != iA || (!z && a(i))) {
                            return true;
                        }
                        iH2 += this.f1284c ? (-iA3) - this.f1285d : iA3 + this.f1285d;
                        int i10 = i9 + 1;
                        int iA4 = a(i9, i3, iH2);
                        i9 = i10;
                        iA3 = iA4;
                    }
                    i2 = i9;
                } else {
                    iH = this.f1284c ? h(i3) : g(i3);
                    i2 = i9;
                    z2 = true;
                }
                i3++;
                z3 = true;
            } else {
                if (z) {
                    return z3;
                }
                iH = this.f1284c ? b(false, (int[]) null) : a(true, (int[]) null);
                i3 = 0;
            }
        }
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ba A[PHI: r8
      0x00ba: PHI (r8v23 int) = (r8v14 int), (r8v4 int) binds: [B:76:0x00da, B:63:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd A[PHI: r8
      0x00bd: PHI (r8v16 int) = (r8v14 int), (r8v4 int) binds: [B:76:0x00da, B:63:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c.m.n.v
    public boolean f(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iG;
        int i4;
        int i5 = this.f;
        if (i5 < 0) {
            int i6 = this.i;
            i2 = i6 != -1 ? i6 : 0;
            i3 = (this.j.b() > 0 ? (c(this.k).a + this.f1286e) - 1 : i2) % this.f1286e;
            z2 = false;
            iG = 0;
        } else {
            if (i5 > this.k) {
                return false;
            }
            i2 = i5 - 1;
            i3 = c(i5).a;
            int iA = a(false);
            if (iA < 0) {
                i3--;
                iG = Integer.MAX_VALUE;
                for (int i7 = this.f1286e - 1; i7 >= 0; i7--) {
                    iG = this.f1284c ? g(i7) : h(i7);
                    if (iG != Integer.MAX_VALUE) {
                        break;
                    }
                }
            } else {
                iG = this.f1284c ? a(true, iA, (int[]) null) : b(false, iA, (int[]) null);
            }
            if (!this.f1284c ? h(i3) <= iG : g(i3) >= iG) {
                i3--;
                if (i3 < 0) {
                    i3 = this.f1286e - 1;
                    iG = this.f1284c ? a(true, (int[]) null) : b(false, (int[]) null);
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 >= 0) {
                if (i2 < 0 || (!z && b(i))) {
                    break;
                }
                int iG2 = this.f1284c ? g(i3) : h(i3);
                if (iG2 != Integer.MAX_VALUE && iG2 != Integer.MIN_VALUE) {
                    if (this.f1284c) {
                        i4 = this.f1285d;
                    } else {
                        i4 = -this.f1285d;
                    }
                    iG2 += i4;
                } else if (i3 == this.f1286e - 1) {
                    iG2 = this.f1284c ? g(0) : h(0);
                    if (iG2 != Integer.MAX_VALUE && iG2 != Integer.MIN_VALUE) {
                        if (this.f1284c) {
                            i4 = this.f1285d;
                        } else {
                            i4 = -this.f1285d;
                        }
                        iG2 += i4;
                    }
                } else {
                    iG2 = this.f1284c ? h(i3 + 1) : g(i3 + 1);
                }
                int i8 = i2 - 1;
                int iB = b(i2, i3, iG2);
                if (z2) {
                    while (true) {
                        if (!this.f1284c) {
                            if (iG2 - iB <= iG) {
                                break;
                            }
                            if (i8 >= 0) {
                            }
                            return true;
                        }
                        if (iG2 + iB >= iG) {
                            break;
                        }
                        if (i8 >= 0 || (!z && b(i))) {
                            return true;
                        }
                        iG2 += this.f1284c ? iB + this.f1285d : (-iB) - this.f1285d;
                        int i9 = i8 - 1;
                        int iB2 = b(i8, i3, iG2);
                        i8 = i9;
                        iB = iB2;
                    }
                    i2 = i8;
                } else {
                    iG = this.f1284c ? g(i3) : h(i3);
                    i2 = i8;
                    z2 = true;
                }
                i3--;
                z3 = true;
            } else {
                if (z) {
                    return z3;
                }
                iG = this.f1284c ? a(true, (int[]) null) : b(false, (int[]) null);
                i3 = this.f1286e - 1;
            }
        }
        return z3;
    }

    public int g(int i) {
        v.a aVarC;
        int i2 = this.f;
        if (i2 < 0) {
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (this.f1284c) {
            int iA = ((e.b) this.f1283b).a(i2);
            if (c(this.f).a == i) {
                return iA;
            }
            int i3 = this.f;
            do {
                i3++;
                if (i3 <= c()) {
                    aVarC = c(i3);
                    iA += aVarC.f1306b;
                }
            } while (aVarC.a != i);
            return iA;
        }
        int iA2 = ((e.b) this.f1283b).a(this.g);
        v.a aVarC2 = c(this.g);
        if (aVarC2.a != i) {
            int i4 = this.g;
            do {
                i4--;
                if (i4 >= this.k) {
                    iA2 -= aVarC2.f1306b;
                    aVarC2 = c(i4);
                }
            } while (aVarC2.a != i);
        }
        return iA2 + aVarC2.f1307c;
        return RecyclerView.UNDEFINED_DURATION;
    }

    public int h(int i) {
        v.a aVarC;
        int i2 = this.f;
        if (i2 < 0) {
            return Integer.MAX_VALUE;
        }
        if (!this.f1284c) {
            int iA = ((e.b) this.f1283b).a(i2);
            if (c(this.f).a == i) {
                return iA;
            }
            int i3 = this.f;
            do {
                i3++;
                if (i3 <= c()) {
                    aVarC = c(i3);
                    iA += aVarC.f1306b;
                }
            } while (aVarC.a != i);
            return iA;
        }
        int iA2 = ((e.b) this.f1283b).a(this.g);
        v.a aVarC2 = c(this.g);
        if (aVarC2.a != i) {
            int i4 = this.g;
            do {
                i4--;
                if (i4 >= this.k) {
                    iA2 -= aVarC2.f1306b;
                    aVarC2 = c(i4);
                }
            } while (aVarC2.a != i);
        }
        return iA2 - aVarC2.f1307c;
        return Integer.MAX_VALUE;
    }
}
