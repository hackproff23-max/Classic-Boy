package d.c.a.i0;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final byte[] a = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    public static int a(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3) {
        int i3 = i + 2;
        if (bArr[i3] == 61) {
            bArr2[i2] = (byte) ((((bArr3[bArr[i + 1]] << 24) >>> 12) | ((bArr3[bArr[i]] << 24) >>> 6)) >>> 16);
            return 1;
        }
        int i4 = i + 3;
        if (bArr[i4] == 61) {
            int i5 = ((bArr3[bArr[i3]] << 24) >>> 18) | ((bArr3[bArr[i + 1]] << 24) >>> 12) | ((bArr3[bArr[i]] << 24) >>> 6);
            bArr2[i2] = (byte) (i5 >>> 16);
            bArr2[i2 + 1] = (byte) (i5 >>> 8);
            return 2;
        }
        int i6 = ((bArr3[bArr[i4]] << 24) >>> 24) | ((bArr3[bArr[i + 1]] << 24) >>> 12) | ((bArr3[bArr[i]] << 24) >>> 6) | ((bArr3[bArr[i3]] << 24) >>> 18);
        bArr2[i2] = (byte) (i6 >> 16);
        bArr2[i2 + 1] = (byte) (i6 >> 8);
        bArr2[i2 + 2] = (byte) i6;
        return 3;
    }

    public static byte[] a(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = a;
        byte[] bArr2 = new byte[((length * 3) / 4) + 2];
        byte[] bArr3 = new byte[4];
        int i = 0;
        int iA = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 + 0;
            byte b2 = (byte) (bytes[i3] & 127);
            byte b3 = bArr[b2];
            if (b3 < -5) {
                throw new b("Bad Base64 input character at " + i2 + ": " + ((int) bytes[i3]) + "(decimal)");
            }
            if (b3 >= -1) {
                if (b2 == 61) {
                    int i4 = length - i2;
                    byte b4 = (byte) (bytes[(length - 1) + 0] & 127);
                    if (i == 0 || i == 1) {
                        throw new b(d.a.a.a.a.a("invalid padding byte '=' at byte offset ", i2));
                    }
                    if ((i == 3 && i4 > 2) || (i == 4 && i4 > 1)) {
                        throw new b(d.a.a.a.a.a("padding byte '=' falsely signals end of encoded value at offset ", i2));
                    }
                    if (b4 != 61 && b4 != 10) {
                        throw new b("encoded value has invalid trailing byte");
                    }
                    break;
                    break;
                }
                int i5 = i + 1;
                bArr3[i] = b2;
                if (i5 == 4) {
                    iA = a(bArr3, 0, bArr2, iA, bArr) + iA;
                    i = 0;
                } else {
                    i = i5;
                }
            }
        }
        if (i != 0) {
            if (i == 1) {
                StringBuilder sbA = d.a.a.a.a.a("single trailing character at offset ");
                sbA.append(length - 1);
                throw new b(sbA.toString());
            }
            bArr3[i] = 61;
            iA += a(bArr3, 0, bArr2, iA, bArr);
        }
        byte[] bArr4 = new byte[iA];
        System.arraycopy(bArr2, 0, bArr4, 0, iA);
        return bArr4;
    }
}
