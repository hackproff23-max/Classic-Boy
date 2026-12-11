package com.amazonaws.internal.config;

import com.amazonaws.auth.SignerFactory;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.ServiceAbbreviations;
import com.amazonaws.services.s3.AmazonS3Client;
import d.a.a.a.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class InternalConfig {
    public static final String SERVICE_REGION_DELIMITOR = "/";
    public static final Log log = LogFactory.getLog(InternalConfig.class);
    public final SignerConfig defaultSignerConfig = getDefaultSigner();
    public final Map<String, SignerConfig> regionSigners = getDefaultRegionSigners();
    public final Map<String, SignerConfig> serviceSigners = getDefaultServiceSigners();
    public final Map<String, SignerConfig> serviceRegionSigners = getDefaultServiceRegionSigners();
    public final Map<String, HttpClientConfig> httpClients = getDefaultHttpClients();
    public final List<HostRegexToRegionMapping> hostRegexToRegionMappings = getDefaultHostRegexToRegionMappings();

    public static class Factory {
        public static final InternalConfig SINGELTON;

        static {
            try {
                SINGELTON = new InternalConfig();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new IllegalStateException("Fatal: Failed to load the internal config for AWS Android SDK", e3);
            }
        }

        public static InternalConfig getInternalConfig() {
            return SINGELTON;
        }
    }

    public static List<HostRegexToRegionMapping> getDefaultHostRegexToRegionMappings() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-external-1\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-fips-us-gov-west-1\\.amazonaws\\.com", "us-gov-west-1"));
        return arrayList;
    }

    public static Map<String, HttpClientConfig> getDefaultHttpClients() {
        HashMap map = new HashMap();
        map.put("AmazonCloudWatchClient", new HttpClientConfig(ServiceAbbreviations.CloudWatch));
        map.put("AmazonCloudWatchLogsClient", new HttpClientConfig("logs"));
        map.put("AmazonCognitoIdentityClient", new HttpClientConfig("cognito-identity"));
        map.put("AmazonCognitoIdentityProviderClient", new HttpClientConfig("cognito-idp"));
        map.put("AmazonCognitoSyncClient", new HttpClientConfig("cognito-sync"));
        map.put("AmazonComprehendClient", new HttpClientConfig("comprehend"));
        map.put("AmazonConnectClient", new HttpClientConfig("connect"));
        map.put("AmazonKinesisFirehoseClient", new HttpClientConfig("firehose"));
        map.put("AWSKinesisVideoArchivedMediaClient", new HttpClientConfig("kinesisvideo"));
        map.put("AWSKinesisVideoSignalingClient", new HttpClientConfig("kinesisvideo"));
        map.put("AWSIotClient", new HttpClientConfig("execute-api"));
        map.put("AmazonLexRuntimeClient", new HttpClientConfig("runtime.lex"));
        map.put("AmazonPinpointClient", new HttpClientConfig("mobiletargeting"));
        map.put("AmazonPinpointAnalyticsClient", new HttpClientConfig("mobileanalytics"));
        map.put("AmazonSageMakerRuntimeClient", new HttpClientConfig("sagemaker"));
        map.put("AmazonSimpleDBClient", new HttpClientConfig(ServiceAbbreviations.SimpleDB));
        map.put("AmazonSimpleEmailServiceClient", new HttpClientConfig(ServiceAbbreviations.Email));
        map.put("AWSSecurityTokenServiceClient", new HttpClientConfig(ServiceAbbreviations.STS));
        map.put("AmazonTextractClient", new HttpClientConfig("textract"));
        map.put("AmazonTranscribeClient", new HttpClientConfig("transcribe"));
        map.put("AmazonTranslateClient", new HttpClientConfig("translate"));
        return map;
    }

    public static Map<String, SignerConfig> getDefaultRegionSigners() {
        HashMap map = new HashMap();
        map.put("eu-central-1", new SignerConfig(SignerFactory.VERSION_FOUR_SIGNER));
        map.put("cn-north-1", new SignerConfig(SignerFactory.VERSION_FOUR_SIGNER));
        return map;
    }

    public static Map<String, SignerConfig> getDefaultServiceRegionSigners() {
        HashMap map = new HashMap();
        map.put("s3/eu-central-1", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/cn-north-1", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/us-east-2", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/ca-central-1", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/ap-south-1", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/ap-northeast-2", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        map.put("s3/eu-west-2", new SignerConfig(AmazonS3Client.S3_V4_SIGNER));
        return map;
    }

    public static Map<String, SignerConfig> getDefaultServiceSigners() {
        HashMap map = new HashMap();
        map.put(ServiceAbbreviations.EC2, new SignerConfig(SignerFactory.QUERY_STRING_SIGNER));
        map.put(ServiceAbbreviations.Email, new SignerConfig(SignerFactory.VERSION_THREE_SIGNER));
        map.put("s3", new SignerConfig(AmazonS3Client.S3_SIGNER));
        map.put(ServiceAbbreviations.SimpleDB, new SignerConfig(SignerFactory.QUERY_STRING_SIGNER));
        map.put("runtime.lex", new SignerConfig("AmazonLexV4Signer"));
        map.put("polly", new SignerConfig("AmazonPollyCustomPresigner"));
        return map;
    }

    public static SignerConfig getDefaultSigner() {
        return new SignerConfig(SignerFactory.VERSION_FOUR_SIGNER);
    }

    public void dump() {
        StringBuilder sbA = a.a("defaultSignerConfig: ");
        sbA.append(this.defaultSignerConfig);
        sbA.append("\n");
        sbA.append("serviceRegionSigners: ");
        sbA.append(this.serviceRegionSigners);
        sbA.append("\n");
        sbA.append("regionSigners: ");
        sbA.append(this.regionSigners);
        sbA.append("\n");
        sbA.append("serviceSigners: ");
        sbA.append(this.serviceSigners);
        sbA.append("\n");
        sbA.append("hostRegexToRegionMappings: ");
        sbA.append(this.hostRegexToRegionMappings);
        log.debug(sbA.toString());
    }

    public List<HostRegexToRegionMapping> getHostRegexToRegionMappings() {
        return Collections.unmodifiableList(this.hostRegexToRegionMappings);
    }

    public HttpClientConfig getHttpClientConfig(String str) {
        return this.httpClients.get(str);
    }

    public SignerConfig getSignerConfig(String str) {
        return getSignerConfig(str, null);
    }

    public SignerConfig getSignerConfig(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (str2 != null) {
            SignerConfig signerConfig = this.serviceRegionSigners.get(a.a(str, "/", str2));
            if (signerConfig != null) {
                return signerConfig;
            }
            SignerConfig signerConfig2 = this.regionSigners.get(str2);
            if (signerConfig2 != null) {
                return signerConfig2;
            }
        }
        SignerConfig signerConfig3 = this.serviceSigners.get(str);
        return signerConfig3 == null ? this.defaultSignerConfig : signerConfig3;
    }
}
