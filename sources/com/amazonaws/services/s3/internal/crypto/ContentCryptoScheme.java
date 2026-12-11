package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import d.a.a.a.a;
import java.nio.ByteBuffer;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ContentCryptoScheme {
    public static final int BYTE_SIZE = 4;
    public static final int CBC_SHIFT_VALUE = 48;
    public static final int DEFAULT_BIT_COUNTER = 16;
    public static final int DEFAULT_RIGHTMOST_BIT_START = 12;
    public static final int GCM_SHIFT_VALUE = 32;
    public static final int LONG_BYTE_SIZE = 8;
    public static final long LONG_VALUE = 1;
    public static final long MAX_CBC_BYTES = 4503599627370496L;
    public static final long MAX_CTR_BYTES = -1;
    public static final long MAX_GCM_BLOCKS = 4294967294L;
    public static final long MAX_GCM_BYTES = 68719476704L;
    public static final ContentCryptoScheme AES_CBC = new AesCbc();
    public static final ContentCryptoScheme AES_GCM = new AesGcm();
    public static final ContentCryptoScheme AES_CTR = new AesCtr();

    public static ContentCryptoScheme fromCEKAlgo(String str) {
        return fromCEKAlgo(str, false);
    }

    public static ContentCryptoScheme fromCEKAlgo(String str, boolean z) {
        if (AES_GCM.getCipherAlgorithm().equals(str)) {
            return z ? AES_CTR : AES_GCM;
        }
        if (str == null || AES_CBC.getCipherAlgorithm().equals(str)) {
            return AES_CBC;
        }
        throw new UnsupportedOperationException(a.b("Unsupported content encryption scheme: ", str));
    }

    public static byte[] incrementBlocks(byte[] bArr, long j) {
        if (j == 0) {
            return bArr;
        }
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (j > MAX_GCM_BLOCKS) {
            throw new IllegalStateException();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        for (int i = 12; i <= 15; i++) {
            byteBufferAllocate.put(i - 8, bArr[i]);
        }
        long j2 = byteBufferAllocate.getLong() + j;
        if (j2 > MAX_GCM_BLOCKS) {
            throw new IllegalStateException();
        }
        byteBufferAllocate.rewind();
        byte[] bArrArray = byteBufferAllocate.putLong(j2).array();
        for (int i2 = 12; i2 <= 15; i2++) {
            bArr[i2] = bArrArray[i2 - 8];
        }
        return bArr;
    }

    public byte[] adjustIV(byte[] bArr, long j) {
        return bArr;
    }

    public CipherLite createAuxillaryCipher(SecretKey secretKey, byte[] bArr, int i, Provider provider, long j) {
        return null;
    }

    public CipherLite createCipherLite(SecretKey secretKey, byte[] bArr, int i) {
        return createCipherLite(secretKey, bArr, i, null);
    }

    public CipherLite createCipherLite(SecretKey secretKey, byte[] bArr, int i, Provider provider) {
        Cipher cipher;
        String specificCipherProvider = getSpecificCipherProvider();
        try {
            if (provider != null) {
                cipher = Cipher.getInstance(getCipherAlgorithm(), provider);
            } else {
                cipher = specificCipherProvider != null ? Cipher.getInstance(getCipherAlgorithm(), specificCipherProvider) : Cipher.getInstance(getCipherAlgorithm());
            }
            cipher.init(i, secretKey, new IvParameterSpec(bArr));
            return newCipherLite(cipher, secretKey, i);
        } catch (Exception e2) {
            if (e2 instanceof RuntimeException) {
                throw ((RuntimeException) e2);
            }
            StringBuilder sbA = a.a("Unable to build cipher: ");
            sbA.append(e2.getMessage());
            sbA.append("\nMake sure you have the JCE unlimited strength policy files installed and configured for your JVM");
            throw new AmazonClientException(sbA.toString(), e2);
        }
    }

    public abstract int getBlockSizeInBytes();

    public abstract String getCipherAlgorithm();

    public abstract int getIVLengthInBytes();

    public abstract String getKeyGeneratorAlgorithm();

    public abstract int getKeyLengthInBits();

    public final String getKeySpec() {
        return getKeyGeneratorAlgorithm() + "_" + getKeyLengthInBits();
    }

    public abstract long getMaxPlaintextSize();

    public String getSpecificCipherProvider() {
        return null;
    }

    public int getTagLengthInBits() {
        return 0;
    }

    public CipherLite newCipherLite(Cipher cipher, SecretKey secretKey, int i) {
        return new CipherLite(cipher, this, secretKey, i);
    }

    public String toString() {
        StringBuilder sbA = a.a("cipherAlgo=");
        sbA.append(getCipherAlgorithm());
        sbA.append(", blockSizeInBytes=");
        sbA.append(getBlockSizeInBytes());
        sbA.append(", ivLengthInBytes=");
        sbA.append(getIVLengthInBytes());
        sbA.append(", keyGenAlgo=");
        sbA.append(getKeyGeneratorAlgorithm());
        sbA.append(", keyLengthInBits=");
        sbA.append(getKeyLengthInBits());
        sbA.append(", specificProvider=");
        sbA.append(getSpecificCipherProvider());
        sbA.append(", tagLengthInBits=");
        sbA.append(getTagLengthInBits());
        return sbA.toString();
    }
}
