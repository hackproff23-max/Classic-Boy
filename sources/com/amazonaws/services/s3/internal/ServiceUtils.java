package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.SSEAlgorithm;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.Md5Utils;
import com.amazonaws.util.RuntimeHttpUtils;
import com.amazonaws.util.StringUtils;
import d.a.a.a.a;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.URL;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.net.ssl.SSLProtocolException;

/* JADX INFO: loaded from: classes.dex */
public class ServiceUtils {
    public static final boolean APPEND_MODE = true;
    public static final int DEAFAULT_BYTE_SIZE = 10240;
    public static final boolean OVERWRITE_MODE = false;
    public static final Log log = LogFactory.getLog(ServiceUtils.class);

    @Deprecated
    public static final DateUtils DATE_UTILS = new DateUtils();

    public interface RetryableS3DownloadTask {
        S3Object getS3ObjectStream();

        boolean needIntegrityCheck();
    }

    public static URL convertRequestToUrl(Request<?> request) {
        return convertRequestToUrl(request, false);
    }

    public static URL convertRequestToUrl(Request<?> request, boolean z) {
        String strB;
        boolean z2 = true;
        String strUrlEncode = S3HttpUtils.urlEncode(request.getResourcePath(), true);
        if (z && strUrlEncode.startsWith("/")) {
            strUrlEncode = strUrlEncode.substring(1);
        }
        String str = request.getEndpoint() + ("/" + strUrlEncode).replaceAll("(?<=/)/", "%2F");
        for (String str2 : request.getParameters().keySet()) {
            if (z2) {
                strB = a.b(str, "?");
                z2 = false;
            } else {
                strB = a.b(str, UploadTask.OBJECT_TAGS_DELIMITER);
            }
            str = strB + str2 + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + S3HttpUtils.urlEncode(request.getParameters().get(str2), false);
        }
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            StringBuilder sbA = a.a("Unable to convert request to well formed URL: ");
            sbA.append(e2.getMessage());
            throw new AmazonClientException(sbA.toString(), e2);
        }
    }

    public static void downloadObjectToFile(S3Object s3Object, File file, boolean z, boolean z2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        byte[] bArrComputeMD5Hash;
        byte[] bArrFromHex;
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        byte[] bArr = null;
        bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z2));
                try {
                    byte[] bArr2 = new byte[10240];
                    while (true) {
                        int i = s3Object.getObjectContent().read(bArr2);
                        if (i > -1) {
                            bufferedOutputStream.write(bArr2, 0, i);
                        } else {
                            try {
                                break;
                            } catch (Exception unused) {
                                log.debug("Caught exception. Ignoring.");
                            }
                        }
                    }
                    bufferedOutputStream.close();
                    try {
                        s3Object.getObjectContent().close();
                    } catch (Exception unused2) {
                        log.debug("Caught exception. Ignoring.");
                    }
                    try {
                        if (isMultipartUploadETag(s3Object.getObjectMetadata().getETag())) {
                            bArrFromHex = null;
                        } else {
                            bArrComputeMD5Hash = Md5Utils.computeMD5Hash(new FileInputStream(file));
                            try {
                                bArrFromHex = BinaryUtils.fromHex(s3Object.getObjectMetadata().getETag());
                            } catch (Exception e2) {
                                e = e2;
                                Log log2 = log;
                                StringBuilder sbA = a.a("Unable to calculate MD5 hash to validate download: ");
                                sbA.append(e.getMessage());
                                log2.warn(sbA.toString(), e);
                                bArrFromHex = null;
                            }
                            bArr = bArrComputeMD5Hash;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bArrComputeMD5Hash = null;
                    }
                    if (!z || bArr == null || bArrFromHex == null || Arrays.equals(bArr, bArrFromHex)) {
                        return;
                    }
                    StringBuilder sbA2 = a.a("Unable to verify integrity of data download.  Client calculated content hash didn't match hash calculated by Amazon S3.  The data stored in '");
                    sbA2.append(file.getAbsolutePath());
                    sbA2.append("' may be corrupt.");
                    throw new AmazonClientException(sbA2.toString());
                } catch (IOException e4) {
                    e = e4;
                    bufferedOutputStream2 = bufferedOutputStream;
                    s3Object.getObjectContent().abort();
                    throw new AmazonClientException("Unable to store object contents to disk: " + e.getMessage(), e);
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th) {
            th = th;
            bufferedOutputStream = bufferedOutputStream2;
        }
        try {
            bufferedOutputStream.close();
        } catch (Exception unused3) {
            log.debug("Caught exception. Ignoring.");
        }
        try {
            s3Object.getObjectContent().close();
            throw th;
        } catch (Exception unused4) {
            log.debug("Caught exception. Ignoring.");
            throw th;
        }
        s3Object.getObjectContent().close();
        throw th;
    }

    public static String formatIso8601Date(Date date) {
        return DateUtils.formatISO8601Date(date);
    }

    public static String formatRfc822Date(Date date) {
        return DateUtils.formatRFC822Date(date);
    }

    public static boolean isMultipartUploadETag(String str) {
        return str.contains("-");
    }

    public static String join(List<String> list) {
        String strB = "";
        boolean z = true;
        for (String str : list) {
            if (!z) {
                strB = a.b(strB, RuntimeHttpUtils.COMMA);
            }
            strB = a.b(strB, str);
            z = false;
        }
        return strB;
    }

    public static Date parseIso8601Date(String str) {
        return DateUtils.parseISO8601Date(str);
    }

    public static Date parseRfc822Date(String str) {
        return DateUtils.parseRFC822Date(str);
    }

    public static String removeQuotes(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("\"")) {
            strTrim = strTrim.substring(1);
        }
        return strTrim.endsWith("\"") ? strTrim.substring(0, strTrim.length() - 1) : strTrim;
    }

    public static S3Object retryableDownloadS3ObjectToFile(File file, RetryableS3DownloadTask retryableS3DownloadTask, boolean z) {
        S3Object s3ObjectStream;
        boolean z2;
        boolean z3 = false;
        do {
            s3ObjectStream = retryableS3DownloadTask.getS3ObjectStream();
            if (s3ObjectStream == null) {
                return null;
            }
            z2 = true;
            try {
                try {
                    downloadObjectToFile(s3ObjectStream, file, retryableS3DownloadTask.needIntegrityCheck(), z);
                    s3ObjectStream.getObjectContent().abort();
                    z2 = false;
                } catch (AmazonClientException e2) {
                    if (!e2.isRetryable()) {
                        throw e2;
                    }
                    if ((e2.getCause() instanceof SocketException) || (e2.getCause() instanceof SSLProtocolException)) {
                        throw e2;
                    }
                    if (z3) {
                        throw e2;
                    }
                    log.info("Retry the download of object " + s3ObjectStream.getKey() + " (bucket " + s3ObjectStream.getBucketName() + ")", e2);
                    s3ObjectStream.getObjectContent().abort();
                    z3 = true;
                }
            } catch (Throwable th) {
                s3ObjectStream.getObjectContent().abort();
                throw th;
            }
        } while (z2);
        return s3ObjectStream;
    }

    public static boolean skipMd5CheckPerRequest(AmazonWebServiceRequest amazonWebServiceRequest) {
        return skipMd5CheckPerRequest(amazonWebServiceRequest, null);
    }

    public static boolean skipMd5CheckPerRequest(AmazonWebServiceRequest amazonWebServiceRequest, S3ClientOptions s3ClientOptions) {
        if ((s3ClientOptions != null && s3ClientOptions.isContentMd5CheckSkipped()) || System.getProperty("com.amazonaws.services.s3.disableGetObjectMD5Validation") != null) {
            return true;
        }
        if (amazonWebServiceRequest instanceof GetObjectRequest) {
            GetObjectRequest getObjectRequest = (GetObjectRequest) amazonWebServiceRequest;
            if (getObjectRequest.getRange() != null || getObjectRequest.getSSECustomerKey() != null) {
                return true;
            }
        } else {
            if (!(amazonWebServiceRequest instanceof PutObjectRequest)) {
                return (amazonWebServiceRequest instanceof UploadPartRequest) && ((UploadPartRequest) amazonWebServiceRequest).getSSECustomerKey() != null;
            }
            PutObjectRequest putObjectRequest = (PutObjectRequest) amazonWebServiceRequest;
            ObjectMetadata metadata = putObjectRequest.getMetadata();
            if ((metadata != null && metadata.getSSEAlgorithm() != null) || putObjectRequest.getSSECustomerKey() != null) {
                return true;
            }
            if (putObjectRequest.getSSEAwsKeyManagementParams() != null && (putObjectRequest.getSSEAwsKeyManagementParams().getEncryption() != null || putObjectRequest.getSSEAwsKeyManagementParams().getAwsKmsKeyId() != null)) {
                return true;
            }
        }
        return false;
    }

    public static boolean skipMd5CheckPerResponse(ObjectMetadata objectMetadata) {
        return skipMd5CheckPerResponse(objectMetadata, null);
    }

    public static boolean skipMd5CheckPerResponse(ObjectMetadata objectMetadata, S3ClientOptions s3ClientOptions) {
        if (s3ClientOptions != null && s3ClientOptions.isContentMd5CheckSkipped()) {
            return true;
        }
        if (objectMetadata == null) {
            return false;
        }
        return objectMetadata.getSSECustomerAlgorithm() != null || SSEAlgorithm.KMS.toString().equals(objectMetadata.getSSEAlgorithm());
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(StringUtils.UTF8);
    }
}
