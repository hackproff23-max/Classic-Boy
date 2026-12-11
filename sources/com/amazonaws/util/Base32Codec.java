package com.amazonaws.util;

import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class Base32Codec extends AbstractBase32Codec {
    public static final int OFFSET = 26;
    public static final int OFFSET_OF_2 = 24;

    public static class LazyHolder {
        public static final byte[] DECODED = decodeTable();

        public static byte[] decodeTable() {
            byte[] bArr = new byte[123];
            for (int i = 0; i <= 122; i++) {
                if (i >= 65 && i <= 90) {
                    bArr[i] = (byte) (i - 65);
                } else if (i >= 50 && i <= 55) {
                    bArr[i] = (byte) (i - 24);
                } else if (i < 97 || i > 122) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 97);
                }
            }
            return bArr;
        }
    }

    public Base32Codec() {
        super(alphabets());
    }

    public static byte[] alphabets() {
        return CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
    }

    @Override // com.amazonaws.util.AbstractBase32Codec
    public int pos(byte b2) {
        byte b3 = LazyHolder.DECODED[b2];
        if (b3 > -1) {
            return b3;
        }
        StringBuilder sbA = a.a("Invalid base 32 character: '");
        sbA.append((char) b2);
        sbA.append("'");
        throw new IllegalArgumentException(sbA.toString());
    }
}
