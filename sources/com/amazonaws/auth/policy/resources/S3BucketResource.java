package com.amazonaws.auth.policy.resources;

import com.amazonaws.auth.policy.Resource;
import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class S3BucketResource extends Resource {
    public S3BucketResource(String str) {
        super(a.b("arn:aws:s3:::", str));
    }
}
