package com.amazonaws.services.s3.model.metrics;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class MetricsConfiguration implements Serializable {
    public MetricsFilter filter;
    public String id;

    public MetricsFilter getFilter() {
        return this.filter;
    }

    public String getId() {
        return this.id;
    }

    public void setFilter(MetricsFilter metricsFilter) {
        this.filter = metricsFilter;
    }

    public void setId(String str) {
        this.id = str;
    }

    public MetricsConfiguration withFilter(MetricsFilter metricsFilter) {
        setFilter(metricsFilter);
        return this;
    }

    public MetricsConfiguration withId(String str) {
        setId(str);
        return this;
    }
}
