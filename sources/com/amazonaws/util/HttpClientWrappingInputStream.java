package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.InputStream;
import org.apache.http.client.HttpClient;

/* JADX INFO: loaded from: classes.dex */
public class HttpClientWrappingInputStream extends SdkFilterInputStream {
    public final HttpClient client;

    public HttpClientWrappingInputStream(HttpClient httpClient, InputStream inputStream) {
        super(inputStream);
        this.client = httpClient;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } finally {
            this.client.getConnectionManager().shutdown();
        }
    }
}
