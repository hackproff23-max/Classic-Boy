package com.amazonaws.util;

import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkFilterInputStream;
import d.a.a.a.a;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class LengthCheckInputStream extends SdkFilterInputStream {
    public static final boolean EXCLUDE_SKIPPED_BYTES = false;
    public static final boolean INCLUDE_SKIPPED_BYTES = true;
    public long dataLength;
    public final long expectedLength;
    public final boolean includeSkipped;
    public long marked;

    public LengthCheckInputStream(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        this.expectedLength = j;
        this.includeSkipped = z;
    }

    private void checkLength(boolean z) {
        long j = this.dataLength;
        long j2 = this.expectedLength;
        if (z) {
            if (j == j2) {
                return;
            }
            StringBuilder sbA = a.a("Data read (");
            sbA.append(this.dataLength);
            sbA.append(") has a different length than the expected (");
            sbA.append(this.expectedLength);
            sbA.append(")");
            throw new AmazonClientException(sbA.toString());
        }
        if (j <= j2) {
            return;
        }
        StringBuilder sbA2 = a.a("More data read (");
        sbA2.append(this.dataLength);
        sbA2.append(") than expected (");
        sbA2.append(this.expectedLength);
        sbA2.append(")");
        throw new AmazonClientException(sbA2.toString());
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        super.mark(i);
        this.marked = this.dataLength;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i = super.read();
        if (i >= 0) {
            this.dataLength++;
        }
        checkLength(i == -1);
        return i;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3 = super.read(bArr, i, i2);
        this.dataLength += i3 >= 0 ? i3 : 0L;
        checkLength(i3 == -1);
        return i3;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        super.reset();
        if (super.markSupported()) {
            this.dataLength = this.marked;
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long jSkip = super.skip(j);
        if (this.includeSkipped && jSkip > 0) {
            this.dataLength += jSkip;
            checkLength(false);
        }
        return jSkip;
    }
}
