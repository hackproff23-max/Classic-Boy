package com.amazonaws.services.s3.model;

import d.a.a.a.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class BucketLoggingConfiguration implements Serializable {
    public String destinationBucketName = null;
    public String logFilePrefix = null;

    public BucketLoggingConfiguration() {
    }

    public BucketLoggingConfiguration(String str, String str2) {
        setLogFilePrefix(str2);
        setDestinationBucketName(str);
    }

    public String getDestinationBucketName() {
        return this.destinationBucketName;
    }

    public String getLogFilePrefix() {
        return this.logFilePrefix;
    }

    public boolean isLoggingEnabled() {
        return (this.destinationBucketName == null || this.logFilePrefix == null) ? false : true;
    }

    public void setDestinationBucketName(String str) {
        this.destinationBucketName = str;
    }

    public void setLogFilePrefix(String str) {
        if (str == null) {
            str = "";
        }
        this.logFilePrefix = str;
    }

    public String toString() {
        StringBuilder sbA = a.a("LoggingConfiguration enabled=");
        sbA.append(isLoggingEnabled());
        String string = sbA.toString();
        if (!isLoggingEnabled()) {
            return string;
        }
        StringBuilder sbA2 = a.a(string, ", destinationBucketName=");
        sbA2.append(getDestinationBucketName());
        sbA2.append(", logFilePrefix=");
        sbA2.append(getLogFilePrefix());
        return sbA2.toString();
    }
}
