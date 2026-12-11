package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class DecodedStreamBuffer {
    public static final Log log = LogFactory.getLog(DecodedStreamBuffer.class);
    public byte[] bufferArray;
    public boolean bufferSizeOverflow;
    public int byteBuffered;
    public int maxBufferSize;
    public int pos = -1;

    public DecodedStreamBuffer(int i) {
        this.bufferArray = new byte[i];
        this.maxBufferSize = i;
    }

    public void buffer(byte b2) {
        this.pos = -1;
        int i = this.byteBuffered;
        if (i < this.maxBufferSize) {
            byte[] bArr = this.bufferArray;
            this.byteBuffered = i + 1;
            bArr[i] = b2;
            return;
        }
        if (log.isDebugEnabled()) {
            Log log2 = log;
            StringBuilder sbA = a.a("Buffer size ");
            sbA.append(this.maxBufferSize);
            sbA.append(" has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            log2.debug(sbA.toString());
        }
        this.bufferSizeOverflow = true;
    }

    public void buffer(byte[] bArr, int i, int i2) {
        this.pos = -1;
        int i3 = this.byteBuffered;
        if (i3 + i2 <= this.maxBufferSize) {
            System.arraycopy(bArr, i, this.bufferArray, i3, i2);
            this.byteBuffered += i2;
            return;
        }
        if (log.isDebugEnabled()) {
            Log log2 = log;
            StringBuilder sbA = a.a("Buffer size ");
            sbA.append(this.maxBufferSize);
            sbA.append(" has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            log2.debug(sbA.toString());
        }
        this.bufferSizeOverflow = true;
    }

    public boolean hasNext() {
        int i = this.pos;
        return i != -1 && i < this.byteBuffered;
    }

    public byte next() {
        byte[] bArr = this.bufferArray;
        int i = this.pos;
        this.pos = i + 1;
        return bArr[i];
    }

    public void startReadBuffer() {
        if (!this.bufferSizeOverflow) {
            this.pos = 0;
            return;
        }
        StringBuilder sbA = a.a("The input stream is not repeatable since the buffer size ");
        sbA.append(this.maxBufferSize);
        sbA.append(" has been exceeded.");
        throw new AmazonClientException(sbA.toString());
    }
}
