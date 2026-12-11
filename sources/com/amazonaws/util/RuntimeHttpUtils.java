package com.amazonaws.util;

import com.amazonaws.AmazonClientException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.Request;
import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import d.a.a.a.a;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RuntimeHttpUtils {
    public static final String COMMA = ", ";
    public static final String SPACE = " ";

    public static URL convertRequestToUrl(Request<?> request, boolean z, boolean z2) {
        String strUrlEncode = z2 ? HttpUtils.urlEncode(request.getResourcePath(), true) : request.getResourcePath();
        if (z && strUrlEncode.startsWith("/")) {
            strUrlEncode = strUrlEncode.substring(1);
        }
        String strReplaceAll = ("/" + strUrlEncode).replaceAll("(?<=/)/", "%2F");
        StringBuilder sb = new StringBuilder(request.getEndpoint().toString());
        sb.append(strReplaceAll);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : request.getParameters().entrySet()) {
            sb2.append(sb2.length() > 0 ? UploadTask.OBJECT_TAGS_DELIMITER : "?");
            sb2.append(HttpUtils.urlEncode(entry.getKey(), false));
            sb2.append(UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR);
            sb2.append(HttpUtils.urlEncode(entry.getValue(), false));
        }
        sb.append(sb2.toString());
        try {
            return new URL(sb.toString());
        } catch (MalformedURLException e2) {
            StringBuilder sbA = a.a("Unable to convert request to well formed URL: ");
            sbA.append(e2.getMessage());
            throw new AmazonClientException(sbA.toString(), e2);
        }
    }

    public static URI toUri(String str, ClientConfiguration clientConfiguration) {
        if (clientConfiguration != null) {
            return toUri(str, clientConfiguration.getProtocol());
        }
        throw new IllegalArgumentException("ClientConfiguration cannot be null");
    }

    public static URI toUri(String str, Protocol protocol) {
        if (str == null) {
            throw new IllegalArgumentException("endpoint cannot be null");
        }
        if (!str.contains("://")) {
            str = protocol.toString() + "://" + str;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
