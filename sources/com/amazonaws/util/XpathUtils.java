package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Date;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class XpathUtils {
    public static Log log = LogFactory.getLog(XpathUtils.class);
    public static DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

    public static Boolean asBoolean(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Boolean.valueOf(strEvaluateAsString);
    }

    public static Byte asByte(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Byte.valueOf(strEvaluateAsString);
    }

    public static ByteBuffer asByteBuffer(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString) || isEmpty(node)) {
            return null;
        }
        return ByteBuffer.wrap(Base64.decode(strEvaluateAsString));
    }

    public static Date asDate(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return DateUtils.parseISO8601Date(strEvaluateAsString);
    }

    public static Double asDouble(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Double.valueOf(strEvaluateAsString);
    }

    public static Float asFloat(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Float.valueOf(strEvaluateAsString);
    }

    public static Integer asInteger(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Integer.valueOf(strEvaluateAsString);
    }

    public static Long asLong(String str, Node node) {
        String strEvaluateAsString = evaluateAsString(str, node);
        if (isEmptyString(strEvaluateAsString)) {
            return null;
        }
        return Long.valueOf(strEvaluateAsString);
    }

    public static Node asNode(String str, Node node) {
        if (node == null) {
            return null;
        }
        return (Node) xpath().evaluate(str, node, XPathConstants.NODE);
    }

    public static String asString(String str, Node node) {
        return evaluateAsString(str, node);
    }

    public static Document documentFrom(InputStream inputStream) throws SAXException, IOException {
        NamespaceRemovingInputStream namespaceRemovingInputStream = new NamespaceRemovingInputStream(inputStream);
        Document document = factory.newDocumentBuilder().parse(namespaceRemovingInputStream);
        namespaceRemovingInputStream.close();
        return document;
    }

    public static Document documentFrom(String str) {
        return documentFrom(new ByteArrayInputStream(str.getBytes(StringUtils.UTF8)));
    }

    public static Document documentFrom(URL url) {
        return documentFrom(url.openStream());
    }

    public static String evaluateAsString(String str, Node node) {
        if (isEmpty(node)) {
            return null;
        }
        if (InstructionFileId.DOT.equals(str) || asNode(str, node) != null) {
            return xpath().evaluate(str, node).trim();
        }
        return null;
    }

    public static boolean isEmpty(Node node) {
        return node == null;
    }

    public static boolean isEmptyString(String str) {
        return str == null || "".equals(str.trim());
    }

    public static int nodeLength(NodeList nodeList) {
        if (nodeList == null) {
            return 0;
        }
        return nodeList.getLength();
    }

    public static XPath xpath() {
        return XPathFactory.newInstance().newXPath();
    }
}
