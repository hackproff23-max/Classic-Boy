package com.amazonaws.internal.config;

import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class HttpClientConfig {
    public final String serviceName;

    public HttpClientConfig(String str) {
        this.serviceName = str;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public String toString() {
        StringBuilder sbA = a.a("serviceName: ");
        sbA.append(this.serviceName);
        return sbA.toString();
    }
}
