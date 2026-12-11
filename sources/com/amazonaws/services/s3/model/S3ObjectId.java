package com.amazonaws.services.s3.model;

import d.a.a.a.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class S3ObjectId implements Serializable {
    public final String bucket;
    public final String key;
    public final String versionId;

    public S3ObjectId(S3ObjectIdBuilder s3ObjectIdBuilder) {
        this.bucket = s3ObjectIdBuilder.getBucket();
        this.key = s3ObjectIdBuilder.getKey();
        this.versionId = s3ObjectIdBuilder.getVersionId();
    }

    public S3ObjectId(String str, String str2) {
        this(str, str2, null);
    }

    public S3ObjectId(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("bucket and key must be specified");
        }
        this.bucket = str;
        this.key = str2;
        this.versionId = str3;
    }

    public String getBucket() {
        return this.bucket;
    }

    public String getKey() {
        return this.key;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public InstructionFileId instructionFileId() {
        return instructionFileId(null);
    }

    public InstructionFileId instructionFileId(String str) {
        StringBuilder sbA = a.a(a.a(new StringBuilder(), this.key, InstructionFileId.DOT));
        if (str == null || str.trim().length() == 0) {
            str = "instruction";
        }
        sbA.append(str);
        return new InstructionFileId(this.bucket, sbA.toString(), this.versionId);
    }

    public String toString() {
        StringBuilder sbA = a.a("bucket: ");
        sbA.append(this.bucket);
        sbA.append(", key: ");
        sbA.append(this.key);
        sbA.append(", versionId: ");
        sbA.append(this.versionId);
        return sbA.toString();
    }
}
