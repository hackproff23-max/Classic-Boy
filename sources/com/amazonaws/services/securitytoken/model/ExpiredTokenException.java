package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonServiceException;

/* JADX INFO: loaded from: classes.dex */
public class ExpiredTokenException extends AmazonServiceException {
    public static final long serialVersionUID = 1;

    public ExpiredTokenException(String str) {
        super(str);
    }
}
