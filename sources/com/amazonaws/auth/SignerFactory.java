package com.amazonaws.auth;

import com.amazonaws.internal.config.InternalConfig;
import d.a.a.a.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class SignerFactory {
    public static final String NO_OP_SIGNER = "NoOpSignerType";
    public static final String QUERY_STRING_SIGNER = "QueryStringSignerType";
    public static final Map<String, Class<? extends Signer>> SIGNERS;
    public static final String VERSION_FOUR_SIGNER = "AWS4SignerType";
    public static final String VERSION_THREE_SIGNER = "AWS3SignerType";

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        SIGNERS = concurrentHashMap;
        concurrentHashMap.put(QUERY_STRING_SIGNER, QueryStringSigner.class);
        SIGNERS.put(VERSION_THREE_SIGNER, AWS3Signer.class);
        SIGNERS.put(VERSION_FOUR_SIGNER, AWS4Signer.class);
        SIGNERS.put(NO_OP_SIGNER, NoOpSigner.class);
    }

    public static Signer createSigner(String str, String str2) {
        Class<? extends Signer> cls = SIGNERS.get(str);
        if (cls == null) {
            throw new IllegalArgumentException();
        }
        try {
            Signer signerNewInstance = cls.newInstance();
            if (signerNewInstance instanceof ServiceAwareSigner) {
                ((ServiceAwareSigner) signerNewInstance).setServiceName(str2);
            }
            return signerNewInstance;
        } catch (IllegalAccessException e2) {
            StringBuilder sbA = a.a("Cannot create an instance of ");
            sbA.append(cls.getName());
            throw new IllegalStateException(sbA.toString(), e2);
        } catch (InstantiationException e3) {
            StringBuilder sbA2 = a.a("Cannot create an instance of ");
            sbA2.append(cls.getName());
            throw new IllegalStateException(sbA2.toString(), e3);
        }
    }

    public static Signer getSigner(String str, String str2) {
        return lookupAndCreateSigner(str, str2);
    }

    public static Signer getSignerByTypeAndService(String str, String str2) {
        return createSigner(str, str2);
    }

    public static Signer lookupAndCreateSigner(String str, String str2) {
        return createSigner(InternalConfig.Factory.getInternalConfig().getSignerConfig(str, str2).getSignerType(), str);
    }

    public static void registerSigner(String str, Class<? extends Signer> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        }
        if (cls == null) {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
        SIGNERS.put(str, cls);
    }
}
