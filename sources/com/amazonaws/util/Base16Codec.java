package com.amazonaws.util;

import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class Base16Codec implements Codec {
    public static final int BITS_4 = 4;
    public static final int MASK_4BITS = 15;
    public static final int OFFSET_OF_A = 55;
    public static final int OFFSET_OF_a = 87;
    public static final int OFFSET_VALUE = 10;
    public final byte[] alpahbets = CodecUtils.toBytesDirect("0123456789ABCDEF");

    public static class LazyHolder {
        public static final byte[] DECODED = decodeTable();

        public static byte[] decodeTable() {
            byte[] bArr = new byte[103];
            for (int i = 0; i <= 102; i++) {
                if (i >= 48 && i <= 57) {
                    bArr[i] = (byte) (i - 48);
                } else if (i >= 65 && i <= 70) {
                    bArr[i] = (byte) (i - 55);
                } else if (i < 97 || i > 102) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 87);
                }
            }
            return bArr;
        }
    }

    @Override // com.amazonaws.util.Codec
    public byte[] decode(byte[] bArr, int i) {
        if (i % 2 != 0) {
            throw new IllegalArgumentException(a.a("Input is expected to be encoded in multiple of 2 bytes but found: ", i));
        }
        int i2 = i / 2;
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i4 + 1;
            bArr2[i3] = (byte) ((pos(bArr[i4]) << 4) | pos(bArr[i5]));
            i3++;
            i4 = i5 + 1;
        }
        return bArr2;
    }

    @Override // com.amazonaws.util.Codec
    public byte[] encode(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            byte[] bArr3 = this.alpahbets;
            bArr2[i] = bArr3[(b2 >>> 4) & 15];
            i = i2 + 1;
            bArr2[i2] = bArr3[b2 & 15];
        }
        return bArr2;
    }

    public int pos(byte b2) {
        byte b3 = LazyHolder.DECODED[b2];
        if (b3 > -1) {
            return b3;
        }
        StringBuilder sbA = a.a("Invalid base 16 character: '");
        sbA.append((char) b2);
        sbA.append("'");
        throw new IllegalArgumentException(sbA.toString());
    }
}
