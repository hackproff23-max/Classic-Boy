package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import d.a.a.a.a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    public final String credentialsFilePath;

    public PropertiesFileCredentialsProvider(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Credentials file path cannot be null");
        }
        this.credentialsFilePath = str;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        try {
            return new PropertiesCredentials(new File(this.credentialsFilePath));
        } catch (IOException e2) {
            throw new AmazonClientException(a.a(a.a("Unable to load AWS credentials from the "), this.credentialsFilePath, " file"), e2);
        }
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(PropertiesFileCredentialsProvider.class.getSimpleName());
        sb.append("(");
        return a.a(sb, this.credentialsFilePath, ")");
    }
}
