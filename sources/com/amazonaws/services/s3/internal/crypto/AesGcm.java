package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AesGcm extends ContentCryptoScheme {
    public static final int DEFAULT_BLOCK_SIZE_IN_BYTES = 16;
    public static final int DEFAULT_IV_LENGTH_IN_BYTES = 12;
    public static final int DEFAULT_KEY_LENGTH_IN_BITS = 256;
    public static final int DEFAULT_TAG_LENGTH_IN_BITS = 128;

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public CipherLite createAuxillaryCipher(SecretKey secretKey, byte[] bArr, int i, Provider provider, long j) {
        return ContentCryptoScheme.AES_CTR.createCipherLite(secretKey, ContentCryptoScheme.AES_CTR.adjustIV(bArr, j), i, provider);
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public int getBlockSizeInBytes() {
        return 16;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public String getCipherAlgorithm() {
        return AWSKeyValueStore.CIPHER_AES_GCM_NOPADDING;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public int getIVLengthInBytes() {
        return 12;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public String getKeyGeneratorAlgorithm() {
        return "AES";
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public int getKeyLengthInBits() {
        return 256;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public long getMaxPlaintextSize() {
        return ContentCryptoScheme.MAX_GCM_BYTES;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public String getSpecificCipherProvider() {
        return CryptoRuntime.BOUNCY_CASTLE_PROVIDER;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public int getTagLengthInBits() {
        return 128;
    }

    @Override // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    public CipherLite newCipherLite(Cipher cipher, SecretKey secretKey, int i) {
        return new GCMCipherLite(cipher, secretKey, i);
    }
}
