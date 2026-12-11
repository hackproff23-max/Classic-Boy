package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.RuntimeHttpUtils;
import com.amazonaws.util.XpathUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes.dex */
public class DefaultErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {
    public static final Log log = LogFactory.getLog(DefaultErrorResponseHandler.class);
    public List<Unmarshaller<AmazonServiceException, Node>> unmarshallerList;

    public DefaultErrorResponseHandler(List<Unmarshaller<AmazonServiceException, Node>> list) {
        this.unmarshallerList = list;
    }

    private AmazonServiceException newAmazonServiceException(String str, HttpResponse httpResponse, Exception exc) {
        AmazonServiceException amazonServiceException = new AmazonServiceException(str, exc);
        int statusCode = httpResponse.getStatusCode();
        amazonServiceException.setErrorCode(statusCode + RuntimeHttpUtils.SPACE + httpResponse.getStatusText());
        amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Unknown);
        amazonServiceException.setStatusCode(statusCode);
        return amazonServiceException;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazonaws.http.HttpResponseHandler
    public AmazonServiceException handle(HttpResponse httpResponse) {
        try {
            String string = IOUtils.toString(httpResponse.getContent());
            try {
                Document documentDocumentFrom = XpathUtils.documentFrom(string);
                Iterator<Unmarshaller<AmazonServiceException, Node>> it = this.unmarshallerList.iterator();
                while (it.hasNext()) {
                    AmazonServiceException amazonServiceExceptionUnmarshall = it.next().unmarshall(documentDocumentFrom);
                    if (amazonServiceExceptionUnmarshall != null) {
                        amazonServiceExceptionUnmarshall.setStatusCode(httpResponse.getStatusCode());
                        return amazonServiceExceptionUnmarshall;
                    }
                }
                throw new AmazonClientException("Unable to unmarshall error response from service");
            } catch (Exception e2) {
                return newAmazonServiceException(String.format("Unable to unmarshall error response (%s)", string), httpResponse, e2);
            }
        } catch (IOException e3) {
            if (log.isDebugEnabled()) {
                log.debug("Failed in reading the error response", e3);
            }
            return newAmazonServiceException("Unable to unmarshall error response", httpResponse, e3);
        }
    }

    @Override // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
        return false;
    }
}
