package com.amazonaws.util;

import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class Base64Codec implements Codec {
    public static final int BITS_3 = 3;
    public static final int BITS_4 = 4;
    public static final int BITS_6 = 6;
    public static final int MASK_2BITS = 3;
    public static final int MASK_4BITS = 15;
    public static final int MASK_6BITS = 63;
    public static final int OFFSET_0_VALUE = 52;
    public static final int OFFSET_OF_0 = -4;
    public static final int OFFSET_OF_PLUS = -19;
    public static final int OFFSET_OF_SLASH = -16;
    public static final int OFFSET_OF_a = 71;
    public static final int OFFSET_PLUS_VALUE = 62;
    public static final int OFFSET_SLASH_VALUE = 63;
    public static final int OFFSET_a_VALUE = 26;
    public static final byte PAD = 61;
    public final byte[] alpahbets;

    public static class LazyHolder {
        public static final byte[] DECODED = decodeTable();

        public static byte[] decodeTable() {
            byte[] bArr = new byte[123];
            for (int i = 0; i <= 122; i++) {
                if (i >= 65 && i <= 90) {
                    bArr[i] = (byte) (i - 65);
                } else if (i >= 48 && i <= 57) {
                    bArr[i] = (byte) (i + 4);
                } else if (i == 43) {
                    bArr[i] = (byte) (i + 19);
                } else if (i == 47) {
                    bArr[i] = (byte) (i + 16);
                } else if (i < 97 || i > 122) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 71);
                }
            }
            return bArr;
        }
    }

    public Base64Codec() {
        this.alpahbets = CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    }

    public Base64Codec(byte[] bArr) {
        this.alpahbets = bArr;
    }

    @Override // com.amazonaws.util.Codec
    public byte[] decode(byte[] bArr, int i) {
        int i2;
        if (i % 4 != 0) {
            throw new IllegalArgumentException(a.a("Input is expected to be encoded in multiple of 4 bytes but found: ", i));
        }
        int i3 = i - 1;
        int i4 = 0;
        while (i4 < 2 && i3 > -1 && bArr[i3] == 61) {
            i3--;
            i4++;
        }
        if (i4 == 0) {
            i2 = 3;
        } else if (i4 == 1) {
            i2 = 2;
        } else {
            if (i4 != 2) {
                throw new Error("Impossible");
            }
            i2 = 1;
        }
        int i5 = ((i / 4) * 3) - (3 - i2);
        byte[] bArr2 = new byte[i5];
        int i6 = 0;
        int i7 = 0;
        while (i7 < i5 - (i2 % 3)) {
            decode4bytes(bArr, i6, bArr2, i7);
            i6 += 4;
            i7 += 3;
        }
        if (i2 < 3) {
            decode1to3bytes(i2, bArr, i6, bArr2, i7);
        }
        return bArr2;
    }

    public void decode1to3bytes(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = i3 + 1;
        int i5 = i2 + 1;
        int iPos = pos(bArr[i2]) << 2;
        int i6 = i5 + 1;
        int iPos2 = pos(bArr[i5]);
        bArr2[i3] = (byte) (iPos | ((iPos2 >>> 4) & 3));
        if (i == 1) {
            CodecUtils.sanityCheckLastPos(iPos2, 15);
            return;
        }
        int i7 = i4 + 1;
        int i8 = i6 + 1;
        int iPos3 = pos(bArr[i6]);
        bArr2[i4] = (byte) ((15 & (iPos3 >>> 2)) | ((iPos2 & 15) << 4));
        if (i == 2) {
            CodecUtils.sanityCheckLastPos(iPos3, 3);
        } else {
            bArr2[i7] = (byte) (((iPos3 & 3) << 6) | pos(bArr[i8]));
        }
    }

    public void decode4bytes(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        int i4 = i + 1;
        int iPos = pos(bArr[i]) << 2;
        int i5 = i4 + 1;
        int iPos2 = pos(bArr[i4]);
        bArr2[i2] = (byte) (iPos | ((iPos2 >>> 4) & 3));
        int i6 = (iPos2 & 15) << 4;
        int i7 = i5 + 1;
        int iPos3 = pos(bArr[i5]);
        bArr2[i3] = (byte) (i6 | ((iPos3 >>> 2) & 15));
        bArr2[i3 + 1] = (byte) (pos(bArr[i7]) | ((iPos3 & 3) << 6));
    }

    @Override // com.amazonaws.util.Codec
    public byte[] encode(byte[] bArr) {
        int length = bArr.length / 3;
        int length2 = bArr.length % 3;
        int i = 0;
        if (length2 == 0) {
            byte[] bArr2 = new byte[length * 4];
            int i2 = 0;
            while (i < bArr.length) {
                encode3bytes(bArr, i, bArr2, i2);
                i += 3;
                i2 += 4;
            }
            return bArr2;
        }
        byte[] bArr3 = new byte[(length + 1) * 4];
        int i3 = 0;
        while (i < bArr.length - length2) {
            encode3bytes(bArr, i, bArr3, i3);
            i += 3;
            i3 += 4;
        }
        if (length2 == 1) {
            encode1byte(bArr, i, bArr3, i3);
        } else if (length2 == 2) {
            encode2bytes(bArr, i, bArr3, i3);
        }
        return bArr3;
    }

    public void encode1byte(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.alpahbets;
        byte b2 = bArr[i];
        bArr2[i2] = bArr3[(b2 >>> 2) & 63];
        int i4 = i3 + 1;
        bArr2[i3] = bArr3[(b2 & 3) << 4];
        bArr2[i4] = 61;
        bArr2[i4 + 1] = 61;
    }

    public void encode2bytes(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.alpahbets;
        int i4 = i + 1;
        byte b2 = bArr[i];
        bArr2[i2] = bArr3[(b2 >>> 2) & 63];
        int i5 = i3 + 1;
        byte b3 = bArr[i4];
        bArr2[i3] = bArr3[((b2 & 3) << 4) | ((b3 >>> 4) & 15)];
        bArr2[i5] = bArr3[(b3 & 15) << 2];
        bArr2[i5 + 1] = 61;
    }

    public void encode3bytes(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.alpahbets;
        int i4 = i + 1;
        byte b2 = bArr[i];
        bArr2[i2] = bArr3[(b2 >>> 2) & 63];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        bArr2[i3] = bArr3[((b2 & 3) << 4) | ((b3 >>> 4) & 15)];
        byte b4 = bArr[i6];
        bArr2[i5] = bArr3[((b3 & 15) << 2) | ((b4 >>> 6) & 3)];
        bArr2[i5 + 1] = bArr3[b4 & 63];
    }

    public int pos(byte b2) {
        byte b3 = LazyHolder.DECODED[b2];
        if (b3 > -1) {
            return b3;
        }
        StringBuilder sbA = a.a("Invalid base 64 character: '");
        sbA.append((char) b2);
        sbA.append("'");
        throw new IllegalArgumentException(sbA.toString());
    }
}
