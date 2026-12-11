package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import d.a.a.a.a;
import java.io.IOException;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes.dex */
public class ApacheHttpClient implements HttpClient {
    public final org.apache.http.client.HttpClient httpClient;
    public HttpParams params = null;

    public ApacheHttpClient(ClientConfiguration clientConfiguration) {
        org.apache.http.client.HttpClient httpClientCreateHttpClient = new HttpClientFactory().createHttpClient(clientConfiguration);
        this.httpClient = httpClientCreateHttpClient;
        ((AbstractHttpClient) httpClientCreateHttpClient).setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(0, false));
        ((SSLSocketFactory) this.httpClient.getConnectionManager().getSchemeRegistry().getScheme("https").getSocketFactory()).setHostnameVerifier(SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    private HttpUriRequest createHttpRequest(HttpRequest httpRequest) {
        HttpUriRequest httpHead;
        String method = httpRequest.getMethod();
        if ("POST".equals(method)) {
            HttpPost httpPost = new HttpPost(httpRequest.getUri());
            httpHead = httpPost;
            if (httpRequest.getContent() != null) {
                httpPost.setEntity(new InputStreamEntity(httpRequest.getContent(), httpRequest.getContentLength()));
                httpHead = httpPost;
            }
        } else if ("GET".equals(method)) {
            httpHead = new HttpGet(httpRequest.getUri());
        } else if ("PUT".equals(method)) {
            HttpPut httpPut = new HttpPut(httpRequest.getUri());
            httpHead = httpPut;
            if (httpRequest.getContent() != null) {
                httpPut.setEntity(new InputStreamEntity(httpRequest.getContent(), httpRequest.getContentLength()));
                httpHead = httpPut;
            }
        } else if ("DELETE".equals(method)) {
            httpHead = new HttpDelete(httpRequest.getUri());
        } else {
            if (!"HEAD".equals(method)) {
                throw new UnsupportedOperationException(a.b("Unsupported method: ", method));
            }
            httpHead = new HttpHead(httpRequest.getUri());
        }
        if (httpRequest.getHeaders() != null && !httpRequest.getHeaders().isEmpty()) {
            for (Map.Entry<String, String> entry : httpRequest.getHeaders().entrySet()) {
                String key = entry.getKey();
                if (!key.equals("Content-Length") && !key.equals(HttpHeader.HOST)) {
                    httpHead.addHeader(entry.getKey(), entry.getValue());
                }
            }
        }
        if (this.params == null) {
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            this.params = basicHttpParams;
            basicHttpParams.setParameter("http.protocol.handle-redirects", false);
        }
        httpHead.setParams(this.params);
        return httpHead;
    }

    @Override // com.amazonaws.http.HttpClient
    public HttpResponse execute(HttpRequest httpRequest) throws IOException {
        org.apache.http.HttpResponse httpResponseExecute = this.httpClient.execute(createHttpRequest(httpRequest));
        HttpResponse.Builder builderContent = HttpResponse.builder().statusCode(httpResponseExecute.getStatusLine().getStatusCode()).statusText(httpResponseExecute.getStatusLine().getReasonPhrase()).content(httpResponseExecute.getEntity() != null ? httpResponseExecute.getEntity().getContent() : null);
        for (Header header : httpResponseExecute.getAllHeaders()) {
            builderContent.header(header.getName(), header.getValue());
        }
        return builderContent.build();
    }

    @Override // com.amazonaws.http.HttpClient
    public void shutdown() {
        this.httpClient.getConnectionManager().shutdown();
    }
}
