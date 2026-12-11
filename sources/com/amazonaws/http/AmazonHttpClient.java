package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.Signer;
import com.amazonaws.handlers.CredentialsRequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.RuntimeHttpUtils;
import com.amazonaws.util.TimingInfo;
import d.a.a.a.a;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class AmazonHttpClient {
    public static final String HEADER_SDK_RETRY_INFO = "aws-sdk-retry";
    public static final String HEADER_SDK_TRANSACTION_ID = "aws-sdk-invocation-id";
    public static final String HEADER_USER_AGENT = "User-Agent";
    public static final int HTTP_STATUS_MULTIPLE_CHOICES = 300;
    public static final int HTTP_STATUS_OK = 200;
    public static final int HTTP_STATUS_REQ_TOO_LONG = 413;
    public static final int HTTP_STATUS_SERVICE_UNAVAILABLE = 503;
    public static final int HTTP_STATUS_TEMP_REDIRECT = 307;
    public static final int TIME_MILLISEC = 1000;
    public final ClientConfiguration config;
    public final HttpClient httpClient;
    public final HttpRequestFactory requestFactory;
    public final RequestMetricCollector requestMetricCollector;
    public static final Log REQUEST_LOG = LogFactory.getLog("com.amazonaws.request");
    public static final Log log = LogFactory.getLog(AmazonHttpClient.class);

    public AmazonHttpClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient;
        this.requestMetricCollector = null;
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient, RequestMetricCollector requestMetricCollector) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient;
        this.requestMetricCollector = requestMetricCollector;
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), requestMetricCollector);
    }

    public static String createUserAgentString(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str.trim() + RuntimeHttpUtils.SPACE + str2.trim();
    }

    private String getServerDateFromException(String str) {
        return str.substring(str.indexOf("(") + 1, str.indexOf(str.contains(" + 15") ? " + 15" : " - 15"));
    }

    private <T extends Throwable> T handleUnexpectedFailure(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    private boolean isRequestSuccessful(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }

    public static boolean isTemporaryRedirect(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        String str = httpResponse.getHeaders().get(HttpHeader.LOCATION);
        return (statusCode != 307 || str == null || str.isEmpty()) ? false : true;
    }

    private long pauseBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = (i - 1) - 1;
        long jDelayBeforeNextRetry = retryPolicy.getBackoffStrategy().delayBeforeNextRetry(amazonWebServiceRequest, amazonClientException, i2);
        if (log.isDebugEnabled()) {
            log.debug("Retriable error detected, will retry in " + jDelayBeforeNextRetry + "ms, attempt number: " + i2);
        }
        try {
            Thread.sleep(jDelayBeforeNextRetry);
            return jDelayBeforeNextRetry;
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw new AmazonClientException(e2.getMessage(), e2);
        }
    }

    private boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest, InputStream inputStream, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = i - 1;
        int maxErrorRetry = this.config.getMaxErrorRetry();
        if (maxErrorRetry < 0 || !retryPolicy.isMaxErrorRetryInClientConfigHonored()) {
            maxErrorRetry = retryPolicy.getMaxErrorRetry();
        }
        if (i2 >= maxErrorRetry) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported()) {
            return retryPolicy.getRetryCondition().shouldRetry(amazonWebServiceRequest, amazonClientException, i2);
        }
        if (log.isDebugEnabled()) {
            log.debug("Content not repeatable");
        }
        return false;
    }

    public void afterError(Request<?> request, Response<?> response, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        Iterator<RequestHandler2> it = list.iterator();
        while (it.hasNext()) {
            it.next().afterError(request, response, amazonClientException);
        }
    }

    public <T> void afterResponse(Request<?> request, List<RequestHandler2> list, Response<T> response, TimingInfo timingInfo) {
        Iterator<RequestHandler2> it = list.iterator();
        while (it.hasNext()) {
            it.next().afterResponse(request, response);
        }
    }

    public <T> Response<T> execute(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) throws Throwable {
        if (executionContext == null) {
            throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
        }
        List<RequestHandler2> listRequestHandler2s = requestHandler2s(request, executionContext);
        AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
        Response<T> responseExecuteHelper = null;
        try {
            responseExecuteHelper = executeHelper(request, httpResponseHandler, httpResponseHandler2, executionContext);
            afterResponse(request, listRequestHandler2s, responseExecuteHelper, awsRequestMetrics.getTimingInfo().endTiming());
            return responseExecuteHelper;
        } catch (AmazonClientException e2) {
            afterError(request, responseExecuteHelper, listRequestHandler2s, e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0260  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b0 A[Catch: all -> 0x02e4, Error -> 0x02e6, RuntimeException -> 0x02e8, IOException -> 0x02ea, TryCatch #34 {IOException -> 0x02ea, Error -> 0x02e6, RuntimeException -> 0x02e8, all -> 0x02e4, blocks: (B:112:0x02aa, B:114:0x02b0, B:116:0x02b6, B:117:0x02bd, B:127:0x02e3), top: B:275:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02b6 A[Catch: all -> 0x02e4, Error -> 0x02e6, RuntimeException -> 0x02e8, IOException -> 0x02ea, TryCatch #34 {IOException -> 0x02ea, Error -> 0x02e6, RuntimeException -> 0x02e8, all -> 0x02e4, blocks: (B:112:0x02aa, B:114:0x02b0, B:116:0x02b6, B:117:0x02bd, B:127:0x02e3), top: B:275:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb A[Catch: IOException -> 0x02d3, TRY_LEAVE, TryCatch #37 {IOException -> 0x02d3, blocks: (B:120:0x02c5, B:122:0x02cb), top: B:261:0x02c5 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02e3 A[Catch: all -> 0x02e4, Error -> 0x02e6, RuntimeException -> 0x02e8, IOException -> 0x02ea, TRY_ENTER, TRY_LEAVE, TryCatch #34 {IOException -> 0x02ea, Error -> 0x02e6, RuntimeException -> 0x02e8, all -> 0x02e4, blocks: (B:112:0x02aa, B:114:0x02b0, B:116:0x02b6, B:117:0x02bd, B:127:0x02e3), top: B:275:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:210:0x03b5 A[Catch: all -> 0x043f, TRY_ENTER, TryCatch #11 {all -> 0x043f, blocks: (B:207:0x03ab, B:210:0x03b5, B:211:0x03cd, B:213:0x0412, B:224:0x043e, B:173:0x035c, B:174:0x0361), top: B:244:0x03ab }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0412 A[Catch: all -> 0x043f, TRY_LEAVE, TryCatch #11 {all -> 0x043f, blocks: (B:207:0x03ab, B:210:0x03b5, B:211:0x03cd, B:213:0x0412, B:224:0x043e, B:173:0x035c, B:174:0x0361), top: B:244:0x03ab }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0417 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x041f A[Catch: IOException -> 0x0427, TRY_LEAVE, TryCatch #18 {IOException -> 0x0427, blocks: (B:216:0x0419, B:218:0x041f), top: B:249:0x0419 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x043e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0141 A[Catch: all -> 0x00e7, IOException -> 0x0375, Error -> 0x0384, RuntimeException -> 0x0391, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0375, blocks: (B:46:0x0123, B:48:0x012b, B:50:0x0132, B:51:0x0138, B:52:0x0139, B:54:0x0141, B:55:0x015b), top: B:238:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x019f A[Catch: IOException -> 0x01a7, TRY_LEAVE, TryCatch #16 {IOException -> 0x01a7, blocks: (B:66:0x0199, B:68:0x019f), top: B:245:0x0199 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Instruction removed from duplicated block: B:210:0x03b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0141, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v123, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.amazonaws.util.AWSRequestMetrics] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v6, types: [long] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.amazonaws.logging.Log] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.amazonaws.http.AmazonHttpClient] */
    /* JADX WARN: Type inference failed for: r30v1, types: [com.amazonaws.http.ExecutionContext] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.amazonaws.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T> Response<T> executeHelper(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) throws Throwable {
        Throwable th;
        ExecutionContext executionContext2;
        ?? r6;
        ?? r1;
        String str;
        Signer signerByURI;
        long jPauseBeforeNextRetry;
        String str2;
        HttpResponse httpResponse;
        String str3;
        Throwable th2;
        int i;
        LinkedHashMap linkedHashMap;
        AmazonClientException amazonClientException;
        String str4;
        HttpRequest httpRequestCreateHttpRequest;
        String str5;
        HttpResponse httpResponseExecute;
        String str6;
        boolean zNeedsConnectionLeftOpen;
        String str7;
        AmazonServiceException amazonServiceException;
        HttpResponse httpResponse2;
        boolean zNeedsConnectionLeftOpen2;
        AmazonServiceException amazonServiceExceptionHandleErrorResponse;
        ?? awsRequestMetrics = executionContext.getAwsRequestMetrics();
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.ServiceName, request.getServiceName());
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.ServiceEndpoint, request.getEndpoint());
        setUserAgent(request);
        request.addHeader(HEADER_SDK_TRANSACTION_ID, UUID.randomUUID().toString());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(request.getParameters());
        HashMap map = new HashMap(request.getHeaders());
        InputStream content = request.getContent();
        if (content != null && content.markSupported()) {
            content.mark(-1);
        }
        AWSCredentials credentials = executionContext.getCredentials();
        int i2 = 0;
        long j = 0;
        boolean z = false;
        AmazonClientException amazonClientException2 = null;
        Signer signer = null;
        HttpResponse httpResponse3 = null;
        URI uriCreate = null;
        HttpRequest httpRequest = null;
        while (true) {
            HttpResponse httpResponse4 = httpResponse3;
            int i3 = i2 + 1;
            boolean z2 = z;
            long j2 = j;
            ?? authority = i3;
            awsRequestMetrics.setCounter(AWSRequestMetrics.Field.RequestCount, authority);
            if (i3 > 1) {
                request.setParameters(linkedHashMap2);
                request.setHeaders(map);
                request.setContent(content);
            }
            if (uriCreate != null && request.getEndpoint() == null && request.getResourcePath() == null) {
                ?? sb = new StringBuilder();
                sb.append(uriCreate.getScheme());
                sb.append("://");
                authority = uriCreate.getAuthority();
                sb.append(authority);
                request.setEndpoint(URI.create(sb.toString()));
                request.setResourcePath(uriCreate.getPath());
            }
            String str8 = "Cannot close the response content.";
            try {
                if (i3 > 1) {
                    try {
                        try {
                            try {
                                awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                try {
                                    jPauseBeforeNextRetry = pauseBeforeNextRetry(request.getOriginalRequest(), amazonClientException2, i3, this.config.getRetryPolicy());
                                    try {
                                        awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                        InputStream content2 = request.getContent();
                                        if (content2 != null && content2.markSupported()) {
                                            content2.reset();
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        j2 = jPauseBeforeNextRetry;
                                        signerByURI = signer;
                                        str4 = str8;
                                        linkedHashMap = linkedHashMap2;
                                        str3 = str4;
                                        i = i3;
                                        try {
                                            if (log.isDebugEnabled()) {
                                                log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                            }
                                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                throw amazonClientException;
                                            }
                                            resetRequestAfterError(request, e);
                                            if (!z2) {
                                                try {
                                                    if (httpResponse4.getRawContent() != null) {
                                                        httpResponse4.getRawContent().close();
                                                    }
                                                } catch (IOException e3) {
                                                    log.warn(str3, e3);
                                                }
                                            }
                                            signer = signerByURI;
                                            httpResponse3 = httpResponse4;
                                            z = z2 ? 1 : 0;
                                            j = j2;
                                            amazonClientException2 = amazonClientException;
                                            linkedHashMap2 = linkedHashMap;
                                            i2 = i;
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            th = th2;
                                            str = str3;
                                            httpResponse = httpResponse4;
                                            str2 = str;
                                            r1 = z2;
                                            r6 = httpResponse;
                                            executionContext2 = str2;
                                            if (r1 == 0) {
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                    throw th4;
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str = "Cannot close the response content.";
                            httpResponse = httpResponse4;
                            str2 = str;
                            r1 = z2;
                            r6 = httpResponse;
                            executionContext2 = str2;
                            if (r1 == 0) {
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Error e5) {
                        e = e5;
                        throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                    } catch (RuntimeException e6) {
                        e = e6;
                        throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                    }
                } else {
                    jPauseBeforeNextRetry = j2;
                }
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i3 - 1);
                        sb2.append("/");
                        sb2.append(jPauseBeforeNextRetry);
                        request.addHeader(HEADER_SDK_RETRY_INFO, sb2.toString());
                        signerByURI = signer == null ? executionContext.getSignerByURI(request.getEndpoint()) : signer;
                        if (signerByURI != null && credentials != null) {
                            try {
                                awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                try {
                                    signerByURI.sign(request, credentials);
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                    if (REQUEST_LOG.isDebugEnabled()) {
                                        REQUEST_LOG.debug("Sending Request: " + request.toString());
                                    }
                                    httpRequestCreateHttpRequest = this.requestFactory.createHttpRequest(request, this.config, executionContext);
                                    awsRequestMetrics.startEvent(AWSRequestMetrics.Field.HttpRequestTime);
                                    httpResponseExecute = this.httpClient.execute(httpRequestCreateHttpRequest);
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                                    if (isRequestSuccessful(httpResponseExecute)) {
                                        j2 = jPauseBeforeNextRetry;
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponseExecute.getStatusCode()));
                                        zNeedsConnectionLeftOpen = httpResponseHandler.needsConnectionLeftOpen();
                                        Response<T> response = new Response<>(handleResponse(request, httpResponseHandler, httpResponseExecute, executionContext), httpResponseExecute);
                                        if (!zNeedsConnectionLeftOpen) {
                                            if (httpResponseExecute.getRawContent() != null) {
                                                httpResponseExecute.getRawContent().close();
                                            }
                                        }
                                        return response;
                                    }
                                    j2 = jPauseBeforeNextRetry;
                                    if (isTemporaryRedirect(httpResponseExecute)) {
                                        String str9 = httpResponseExecute.getHeaders().get(HttpHeader.LOCATION);
                                        Log log2 = log;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("Redirecting to: ");
                                        sb3.append(str9);
                                        log2.debug(sb3.toString());
                                        uriCreate = URI.create(str9);
                                        request.setEndpoint(null);
                                        request.setResourcePath(null);
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponseExecute.getStatusCode()));
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.RedirectLocation, str9);
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                        httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                        i = i3;
                                        z = z2 ? 1 : 0;
                                        str7 = "Cannot close the response content.";
                                        amazonServiceException = null;
                                        linkedHashMap = linkedHashMap2;
                                        httpResponse2 = httpResponseExecute;
                                        if (!z) {
                                            if (httpResponse2.getRawContent() != null) {
                                                httpResponse2.getRawContent().close();
                                            }
                                        }
                                        amazonClientException2 = amazonServiceException;
                                        httpResponse3 = httpResponse2;
                                        signer = signerByURI;
                                        j = j2;
                                        httpRequest = httpRequestCreateHttpRequest;
                                    } else {
                                        zNeedsConnectionLeftOpen2 = httpResponseHandler2.needsConnectionLeftOpen();
                                        amazonServiceExceptionHandleErrorResponse = handleErrorResponse(request, httpResponseHandler2, httpResponseExecute);
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, amazonServiceExceptionHandleErrorResponse.getRequestId());
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSErrorCode, amazonServiceExceptionHandleErrorResponse.getErrorCode());
                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(amazonServiceExceptionHandleErrorResponse.getStatusCode()));
                                        str5 = "Cannot close the response content.";
                                        linkedHashMap = linkedHashMap2;
                                        httpResponse2 = httpResponseExecute;
                                        httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                        i3 = i3;
                                        if (shouldRetry(request.getOriginalRequest(), httpRequestCreateHttpRequest.getContent(), amazonServiceExceptionHandleErrorResponse, i3, this.config.getRetryPolicy())) {
                                            throw amazonServiceExceptionHandleErrorResponse;
                                        }
                                        if (RetryUtils.isClockSkewError(amazonServiceExceptionHandleErrorResponse)) {
                                            SDKGlobalConfiguration.setGlobalTimeOffset(parseClockSkewOffset(httpResponse2, amazonServiceExceptionHandleErrorResponse));
                                        }
                                        resetRequestAfterError(request, amazonServiceExceptionHandleErrorResponse);
                                        amazonServiceException = amazonServiceExceptionHandleErrorResponse;
                                        z = zNeedsConnectionLeftOpen2;
                                        str7 = str5;
                                        i = i3;
                                        if (!z) {
                                            if (httpResponse2.getRawContent() != null) {
                                                httpResponse2.getRawContent().close();
                                            }
                                        }
                                        amazonClientException2 = amazonServiceException;
                                        httpResponse3 = httpResponse2;
                                        signer = signerByURI;
                                        j = j2;
                                        httpRequest = httpRequestCreateHttpRequest;
                                    }
                                    linkedHashMap2 = linkedHashMap;
                                    i2 = i;
                                } catch (Throwable th6) {
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                    throw th6;
                                }
                            } catch (IOException e7) {
                                e = e7;
                                j2 = jPauseBeforeNextRetry;
                                str4 = str8;
                                linkedHashMap = linkedHashMap2;
                                str3 = str4;
                                i = i3;
                                if (log.isDebugEnabled()) {
                                    log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                    throw amazonClientException;
                                }
                                resetRequestAfterError(request, e);
                                if (!z2 && httpResponse4 != null) {
                                    if (httpResponse4.getRawContent() != null) {
                                        httpResponse4.getRawContent().close();
                                    }
                                }
                                signer = signerByURI;
                                httpResponse3 = httpResponse4;
                                z = z2 ? 1 : 0;
                                j = j2;
                                amazonClientException2 = amazonClientException;
                                linkedHashMap2 = linkedHashMap;
                                i2 = i;
                            }
                            throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                        }
                        if (REQUEST_LOG.isDebugEnabled()) {
                            REQUEST_LOG.debug("Sending Request: " + request.toString());
                        }
                        httpRequestCreateHttpRequest = this.requestFactory.createHttpRequest(request, this.config, executionContext);
                        try {
                            awsRequestMetrics.startEvent(AWSRequestMetrics.Field.HttpRequestTime);
                            try {
                                httpResponseExecute = this.httpClient.execute(httpRequestCreateHttpRequest);
                                try {
                                    try {
                                        awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                                        if (isRequestSuccessful(httpResponseExecute)) {
                                            try {
                                                try {
                                                    j2 = jPauseBeforeNextRetry;
                                                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponseExecute.getStatusCode()));
                                                    zNeedsConnectionLeftOpen = httpResponseHandler.needsConnectionLeftOpen();
                                                    try {
                                                        Response<T> response2 = new Response<>(handleResponse(request, httpResponseHandler, httpResponseExecute, executionContext), httpResponseExecute);
                                                        if (!zNeedsConnectionLeftOpen) {
                                                            try {
                                                                if (httpResponseExecute.getRawContent() != null) {
                                                                    httpResponseExecute.getRawContent().close();
                                                                }
                                                            } catch (IOException e8) {
                                                                log.warn("Cannot close the response content.", e8);
                                                            }
                                                        }
                                                        return response2;
                                                    } catch (IOException e9) {
                                                        e = e9;
                                                        z2 = zNeedsConnectionLeftOpen ? 1 : 0;
                                                        httpResponse4 = httpResponseExecute;
                                                        httpRequest = httpRequestCreateHttpRequest;
                                                        str4 = str8;
                                                        linkedHashMap = linkedHashMap2;
                                                        str3 = str4;
                                                        i = i3;
                                                        if (log.isDebugEnabled()) {
                                                            log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        }
                                                        awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                            throw amazonClientException;
                                                        }
                                                        resetRequestAfterError(request, e);
                                                        if (!z2) {
                                                            if (httpResponse4.getRawContent() != null) {
                                                                httpResponse4.getRawContent().close();
                                                            }
                                                        }
                                                        signer = signerByURI;
                                                        httpResponse3 = httpResponse4;
                                                        z = z2 ? 1 : 0;
                                                        j = j2;
                                                        amazonClientException2 = amazonClientException;
                                                        linkedHashMap2 = linkedHashMap;
                                                        i2 = i;
                                                    } catch (Error e10) {
                                                        e = e10;
                                                    } catch (RuntimeException e11) {
                                                        e = e11;
                                                        throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        executionContext2 = "Cannot close the response content.";
                                                        r6 = httpResponseExecute;
                                                        r1 = zNeedsConnectionLeftOpen;
                                                    }
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    j2 = jPauseBeforeNextRetry;
                                                }
                                            } catch (Error e13) {
                                                e = e13;
                                            } catch (RuntimeException e14) {
                                                e = e14;
                                                throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                            } catch (Throwable th8) {
                                                th = th8;
                                                str2 = "Cannot close the response content.";
                                                httpResponse = httpResponseExecute;
                                                r1 = z2;
                                                r6 = httpResponse;
                                                executionContext2 = str2;
                                            }
                                        } else {
                                            j2 = jPauseBeforeNextRetry;
                                            try {
                                                if (isTemporaryRedirect(httpResponseExecute)) {
                                                    try {
                                                        String str10 = httpResponseExecute.getHeaders().get(HttpHeader.LOCATION);
                                                        Log log3 = log;
                                                        StringBuilder sb4 = new StringBuilder();
                                                        try {
                                                            sb4.append("Redirecting to: ");
                                                            sb4.append(str10);
                                                            log3.debug(sb4.toString());
                                                            uriCreate = URI.create(str10);
                                                            request.setEndpoint(null);
                                                            request.setResourcePath(null);
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponseExecute.getStatusCode()));
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.RedirectLocation, str10);
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                            httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                                            i = i3;
                                                            z = z2 ? 1 : 0;
                                                            str7 = "Cannot close the response content.";
                                                            amazonServiceException = null;
                                                            linkedHashMap = linkedHashMap2;
                                                            httpResponse2 = httpResponseExecute;
                                                            if (!z) {
                                                                try {
                                                                    if (httpResponse2.getRawContent() != null) {
                                                                        httpResponse2.getRawContent().close();
                                                                    }
                                                                } catch (IOException e15) {
                                                                    log.warn(str7, e15);
                                                                }
                                                            }
                                                            amazonClientException2 = amazonServiceException;
                                                            httpResponse3 = httpResponse2;
                                                            signer = signerByURI;
                                                            j = j2;
                                                            httpRequest = httpRequestCreateHttpRequest;
                                                        } catch (IOException e16) {
                                                            e = e16;
                                                            httpResponse4 = httpResponseExecute;
                                                            httpRequest = httpRequestCreateHttpRequest;
                                                            str4 = "Cannot close the response content.";
                                                            linkedHashMap = linkedHashMap2;
                                                            str3 = str4;
                                                            i = i3;
                                                            if (log.isDebugEnabled()) {
                                                                log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                            }
                                                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                                throw amazonClientException;
                                                            }
                                                            resetRequestAfterError(request, e);
                                                            if (!z2) {
                                                                if (httpResponse4.getRawContent() != null) {
                                                                    httpResponse4.getRawContent().close();
                                                                }
                                                            }
                                                            signer = signerByURI;
                                                            httpResponse3 = httpResponse4;
                                                            z = z2 ? 1 : 0;
                                                            j = j2;
                                                            amazonClientException2 = amazonClientException;
                                                        } catch (Error e17) {
                                                            e = e17;
                                                        } catch (RuntimeException e18) {
                                                            e = e18;
                                                            throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            r6 = httpResponseExecute;
                                                            r1 = z2 ? 1 : 0;
                                                            executionContext2 = "Cannot close the response content.";
                                                        }
                                                    } catch (IOException e19) {
                                                        e = e19;
                                                        httpResponse4 = httpResponseExecute;
                                                        httpRequest = httpRequestCreateHttpRequest;
                                                        str4 = str8;
                                                        linkedHashMap = linkedHashMap2;
                                                        str3 = str4;
                                                        i = i3;
                                                        if (log.isDebugEnabled()) {
                                                            log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        }
                                                        awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                            throw amazonClientException;
                                                        }
                                                        resetRequestAfterError(request, e);
                                                        if (!z2) {
                                                            if (httpResponse4.getRawContent() != null) {
                                                                httpResponse4.getRawContent().close();
                                                            }
                                                        }
                                                        signer = signerByURI;
                                                        httpResponse3 = httpResponse4;
                                                        z = z2 ? 1 : 0;
                                                        j = j2;
                                                        amazonClientException2 = amazonClientException;
                                                        linkedHashMap2 = linkedHashMap;
                                                        i2 = i;
                                                    }
                                                } else {
                                                    try {
                                                        zNeedsConnectionLeftOpen2 = httpResponseHandler2.needsConnectionLeftOpen();
                                                        try {
                                                            amazonServiceExceptionHandleErrorResponse = handleErrorResponse(request, httpResponseHandler2, httpResponseExecute);
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, amazonServiceExceptionHandleErrorResponse.getRequestId());
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSErrorCode, amazonServiceExceptionHandleErrorResponse.getErrorCode());
                                                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(amazonServiceExceptionHandleErrorResponse.getStatusCode()));
                                                            str5 = "Cannot close the response content.";
                                                            linkedHashMap = linkedHashMap2;
                                                            httpResponse2 = httpResponseExecute;
                                                            httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                                            i3 = i3;
                                                            try {
                                                                if (shouldRetry(request.getOriginalRequest(), httpRequestCreateHttpRequest.getContent(), amazonServiceExceptionHandleErrorResponse, i3, this.config.getRetryPolicy())) {
                                                                    throw amazonServiceExceptionHandleErrorResponse;
                                                                }
                                                                if (RetryUtils.isClockSkewError(amazonServiceExceptionHandleErrorResponse)) {
                                                                    SDKGlobalConfiguration.setGlobalTimeOffset(parseClockSkewOffset(httpResponse2, amazonServiceExceptionHandleErrorResponse));
                                                                }
                                                                resetRequestAfterError(request, amazonServiceExceptionHandleErrorResponse);
                                                                amazonServiceException = amazonServiceExceptionHandleErrorResponse;
                                                                z = zNeedsConnectionLeftOpen2;
                                                                str7 = str5;
                                                                i = i3;
                                                                if (!z) {
                                                                    if (httpResponse2.getRawContent() != null) {
                                                                        httpResponse2.getRawContent().close();
                                                                    }
                                                                }
                                                                amazonClientException2 = amazonServiceException;
                                                                httpResponse3 = httpResponse2;
                                                                signer = signerByURI;
                                                                j = j2;
                                                                httpRequest = httpRequestCreateHttpRequest;
                                                            } catch (IOException e20) {
                                                                e = e20;
                                                                httpResponse4 = httpResponse2;
                                                                z2 = zNeedsConnectionLeftOpen2;
                                                                httpRequest = httpRequestCreateHttpRequest;
                                                                str3 = str5;
                                                                i = i3;
                                                                if (log.isDebugEnabled()) {
                                                                    log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                                }
                                                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                                    throw amazonClientException;
                                                                }
                                                                resetRequestAfterError(request, e);
                                                                if (!z2) {
                                                                    if (httpResponse4.getRawContent() != null) {
                                                                        httpResponse4.getRawContent().close();
                                                                    }
                                                                }
                                                                signer = signerByURI;
                                                                httpResponse3 = httpResponse4;
                                                                z = z2 ? 1 : 0;
                                                                j = j2;
                                                                amazonClientException2 = amazonClientException;
                                                            } catch (Error e21) {
                                                                e = e21;
                                                                throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                                                            } catch (RuntimeException e22) {
                                                                e = e22;
                                                                throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                th = th;
                                                                r6 = httpResponse2;
                                                                r1 = zNeedsConnectionLeftOpen2;
                                                                executionContext2 = str5;
                                                                if (r1 == 0) {
                                                                    throw th;
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (IOException e23) {
                                                            e = e23;
                                                            httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                                            i3 = i3;
                                                            str5 = "Cannot close the response content.";
                                                            linkedHashMap = linkedHashMap2;
                                                            httpResponse2 = httpResponseExecute;
                                                        } catch (Error e24) {
                                                            e = e24;
                                                            httpResponse2 = httpResponseExecute;
                                                        } catch (RuntimeException e25) {
                                                            e = e25;
                                                            httpResponse2 = httpResponseExecute;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            httpResponse2 = httpResponseExecute;
                                                            str5 = "Cannot close the response content.";
                                                        }
                                                    } catch (IOException e26) {
                                                        e = e26;
                                                        str5 = "Cannot close the response content.";
                                                        linkedHashMap = linkedHashMap2;
                                                        httpResponse4 = httpResponseExecute;
                                                        httpRequest = httpRequestCreateHttpRequest;
                                                        str3 = str5;
                                                        i = i3;
                                                        if (log.isDebugEnabled()) {
                                                            log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        }
                                                        awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                        if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                            throw amazonClientException;
                                                        }
                                                        resetRequestAfterError(request, e);
                                                        if (!z2) {
                                                            if (httpResponse4.getRawContent() != null) {
                                                                httpResponse4.getRawContent().close();
                                                            }
                                                        }
                                                        signer = signerByURI;
                                                        httpResponse3 = httpResponse4;
                                                        z = z2 ? 1 : 0;
                                                        j = j2;
                                                        amazonClientException2 = amazonClientException;
                                                        linkedHashMap2 = linkedHashMap;
                                                        i2 = i;
                                                    } catch (Error e27) {
                                                        e = e27;
                                                    } catch (RuntimeException e28) {
                                                        e = e28;
                                                        throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        str6 = "Cannot close the response content.";
                                                        th = th;
                                                        httpResponse = httpResponseExecute;
                                                        str2 = str6;
                                                        r1 = z2;
                                                        r6 = httpResponse;
                                                        executionContext2 = str2;
                                                    }
                                                }
                                            } catch (IOException e29) {
                                                e = e29;
                                                str5 = "Cannot close the response content.";
                                                linkedHashMap = linkedHashMap2;
                                                httpResponse4 = httpResponseExecute;
                                                httpRequest = httpRequestCreateHttpRequest;
                                                str3 = str5;
                                                i = i3;
                                                if (log.isDebugEnabled()) {
                                                    log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                                }
                                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                                    throw amazonClientException;
                                                }
                                                resetRequestAfterError(request, e);
                                                if (!z2) {
                                                    if (httpResponse4.getRawContent() != null) {
                                                        httpResponse4.getRawContent().close();
                                                    }
                                                }
                                                signer = signerByURI;
                                                httpResponse3 = httpResponse4;
                                                z = z2 ? 1 : 0;
                                                j = j2;
                                                amazonClientException2 = amazonClientException;
                                                linkedHashMap2 = linkedHashMap;
                                                i2 = i;
                                            }
                                            linkedHashMap2 = linkedHashMap;
                                            i2 = i;
                                        }
                                    } catch (IOException e30) {
                                        e = e30;
                                        j2 = jPauseBeforeNextRetry;
                                    }
                                } catch (Error e31) {
                                    e = e31;
                                } catch (RuntimeException e32) {
                                    e = e32;
                                } catch (Throwable th13) {
                                    th = th13;
                                    str6 = "Cannot close the response content.";
                                }
                            } catch (Throwable th14) {
                                j2 = jPauseBeforeNextRetry;
                                str5 = "Cannot close the response content.";
                                httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                                i3 = i3;
                                linkedHashMap = linkedHashMap2;
                                try {
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                                    throw th14;
                                } catch (IOException e33) {
                                    e = e33;
                                    httpRequest = httpRequestCreateHttpRequest;
                                    str3 = str5;
                                    i = i3;
                                    if (log.isDebugEnabled()) {
                                        log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                                    }
                                    awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, null);
                                    amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                    if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i == true ? 1 : 0, this.config.getRetryPolicy())) {
                                        throw amazonClientException;
                                    }
                                    resetRequestAfterError(request, e);
                                    if (!z2) {
                                        if (httpResponse4.getRawContent() != null) {
                                            httpResponse4.getRawContent().close();
                                        }
                                    }
                                    signer = signerByURI;
                                    httpResponse3 = httpResponse4;
                                    z = z2 ? 1 : 0;
                                    j = j2;
                                    amazonClientException2 = amazonClientException;
                                    linkedHashMap2 = linkedHashMap;
                                    i2 = i;
                                } catch (Error e34) {
                                    e = e34;
                                    throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                                } catch (RuntimeException e35) {
                                    e = e35;
                                    throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                                }
                            }
                        } catch (IOException e36) {
                            e = e36;
                            j2 = jPauseBeforeNextRetry;
                            str5 = "Cannot close the response content.";
                            httpRequestCreateHttpRequest = httpRequestCreateHttpRequest;
                            i3 = i3;
                            linkedHashMap = linkedHashMap2;
                        }
                        throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                    } catch (IOException e37) {
                        e = e37;
                        j2 = jPauseBeforeNextRetry;
                        str3 = "Cannot close the response content.";
                        i = i3;
                        linkedHashMap = linkedHashMap2;
                        signerByURI = signer;
                    }
                } catch (Throwable th15) {
                    th2 = th15;
                    str3 = "Cannot close the response content.";
                    th = th2;
                    str = str3;
                    httpResponse = httpResponse4;
                    str2 = str;
                    r1 = z2;
                    r6 = httpResponse;
                    executionContext2 = str2;
                    if (r1 == 0) {
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th16) {
                th = th16;
                r1 = authority;
                r6 = i3;
                executionContext2 = executionContext;
            }
            if (r1 == 0 || r6 == 0) {
                throw th;
            }
            try {
                if (r6.getRawContent() == null) {
                    throw th;
                }
                r6.getRawContent().close();
                throw th;
            } catch (IOException e38) {
                log.warn(executionContext2, e38);
                throw th;
            }
        }
    }

    public void finalize() throws Throwable {
        shutdown();
        super.finalize();
    }

    public RequestMetricCollector getRequestMetricCollector() {
        return this.requestMetricCollector;
    }

    @Deprecated
    public ResponseMetadata getResponseMetadataForRequest(AmazonWebServiceRequest amazonWebServiceRequest) {
        return null;
    }

    public AmazonServiceException handleErrorResponse(Request<?> request, HttpResponseHandler<AmazonServiceException> httpResponseHandler, HttpResponse httpResponse) throws IOException {
        AmazonServiceException amazonServiceException;
        String str;
        AmazonServiceException.ErrorType errorType;
        int statusCode = httpResponse.getStatusCode();
        try {
            amazonServiceException = httpResponseHandler.handle(httpResponse);
            REQUEST_LOG.debug("Received error response: " + amazonServiceException.toString());
        } catch (Exception e2) {
            if (statusCode == 413) {
                str = "Request entity too large";
                amazonServiceException = new AmazonServiceException("Request entity too large");
                amazonServiceException.setServiceName(request.getServiceName());
                amazonServiceException.setStatusCode(HTTP_STATUS_REQ_TOO_LONG);
                errorType = AmazonServiceException.ErrorType.Client;
            } else {
                if (statusCode != 503 || !"Service Unavailable".equalsIgnoreCase(httpResponse.getStatusText())) {
                    if (e2 instanceof IOException) {
                        throw ((IOException) e2);
                    }
                    StringBuilder sbA = a.a("Unable to unmarshall error response (");
                    sbA.append(e2.getMessage());
                    sbA.append("). Response Code: ");
                    sbA.append(statusCode);
                    sbA.append(", Response Text: ");
                    sbA.append(httpResponse.getStatusText());
                    sbA.append(", Response Headers: ");
                    sbA.append(httpResponse.getHeaders());
                    throw new AmazonClientException(sbA.toString(), e2);
                }
                str = "Service unavailable";
                amazonServiceException = new AmazonServiceException("Service unavailable");
                amazonServiceException.setServiceName(request.getServiceName());
                amazonServiceException.setStatusCode(HTTP_STATUS_SERVICE_UNAVAILABLE);
                errorType = AmazonServiceException.ErrorType.Service;
            }
            amazonServiceException.setErrorType(errorType);
            amazonServiceException.setErrorCode(str);
        }
        amazonServiceException.setStatusCode(statusCode);
        amazonServiceException.setServiceName(request.getServiceName());
        amazonServiceException.fillInStackTrace();
        return amazonServiceException;
    }

    public <T> T handleResponse(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponse httpResponse, ExecutionContext executionContext) throws IOException {
        try {
            AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
            awsRequestMetrics.startEvent(AWSRequestMetrics.Field.ResponseProcessingTime);
            try {
                AmazonWebServiceResponse<T> amazonWebServiceResponseHandle = httpResponseHandler.handle(httpResponse);
                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.ResponseProcessingTime);
                if (amazonWebServiceResponseHandle == null) {
                    throw new RuntimeException("Unable to unmarshall response metadata. Response Code: " + httpResponse.getStatusCode() + ", Response Text: " + httpResponse.getStatusText());
                }
                if (REQUEST_LOG.isDebugEnabled()) {
                    REQUEST_LOG.debug("Received successful response: " + httpResponse.getStatusCode() + ", AWS Request ID: " + amazonWebServiceResponseHandle.getRequestId());
                }
                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, amazonWebServiceResponseHandle.getRequestId());
                return amazonWebServiceResponseHandle.getResult();
            } catch (Throwable th) {
                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.ResponseProcessingTime);
                throw th;
            }
        } catch (CRC32MismatchException e2) {
            throw e2;
        } catch (IOException e3) {
            throw e3;
        } catch (Exception e4) {
            StringBuilder sbA = a.a("Unable to unmarshall response (");
            sbA.append(e4.getMessage());
            sbA.append("). Response Code: ");
            sbA.append(httpResponse.getStatusCode());
            sbA.append(", Response Text: ");
            sbA.append(httpResponse.getStatusText());
            throw new AmazonClientException(sbA.toString(), e4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020 A[Catch: RuntimeException -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x003c, blocks: (B:4:0x0014, B:9:0x0020), top: B:21:0x0014 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    public int parseClockSkewOffset(HttpResponse httpResponse, AmazonServiceException amazonServiceException) {
        Date compressedISO8601Date;
        Date date = new Date();
        String time = httpResponse.getHeaders().get("Date");
        try {
            if (time != 0) {
                try {
                    compressedISO8601Date = time.isEmpty() ? DateUtils.parseCompressedISO8601Date(getServerDateFromException(amazonServiceException.getMessage())) : DateUtils.parseRFC822Date(time);
                } catch (RuntimeException e2) {
                    e = e2;
                    time = 0;
                    log.warn("Unable to parse clock skew offset from response: " + time, e);
                    return 0;
                }
            }
            time = (int) ((date.getTime() - compressedISO8601Date.getTime()) / 1000);
            return time;
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    public List<RequestHandler2> requestHandler2s(Request<?> request, ExecutionContext executionContext) {
        List<RequestHandler2> requestHandler2s = executionContext.getRequestHandler2s();
        if (requestHandler2s == null) {
            return Collections.emptyList();
        }
        for (RequestHandler2 requestHandler2 : requestHandler2s) {
            if (requestHandler2 instanceof CredentialsRequestHandler) {
                ((CredentialsRequestHandler) requestHandler2).setCredentials(executionContext.getCredentials());
            }
            requestHandler2.beforeRequest(request);
        }
        return requestHandler2s;
    }

    public void resetRequestAfterError(Request<?> request, Exception exc) {
        if (request.getContent() == null) {
            return;
        }
        if (!request.getContent().markSupported()) {
            throw new AmazonClientException("Encountered an exception and stream is not resettable", exc);
        }
        try {
            request.getContent().reset();
        } catch (IOException unused) {
            throw new AmazonClientException("Encountered an exception and couldn't reset the stream to retry", exc);
        }
    }

    public void setUserAgent(Request<?> request) {
        RequestClientOptions requestClientOptions;
        String clientMarker;
        String strCreateUserAgentString = ClientConfiguration.DEFAULT_USER_AGENT;
        AmazonWebServiceRequest originalRequest = request.getOriginalRequest();
        if (originalRequest != null && (requestClientOptions = originalRequest.getRequestClientOptions()) != null && (clientMarker = requestClientOptions.getClientMarker(RequestClientOptions.Marker.USER_AGENT)) != null) {
            strCreateUserAgentString = createUserAgentString(strCreateUserAgentString, clientMarker);
        }
        if (!ClientConfiguration.DEFAULT_USER_AGENT.equals(this.config.getUserAgent())) {
            strCreateUserAgentString = createUserAgentString(strCreateUserAgentString, this.config.getUserAgent());
        }
        request.addHeader("User-Agent", strCreateUserAgentString);
    }

    public void shutdown() {
        this.httpClient.shutdown();
    }
}
