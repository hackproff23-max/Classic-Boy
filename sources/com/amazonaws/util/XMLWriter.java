package com.amazonaws.util;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import d.a.a.a.a;
import java.io.IOException;
import java.io.Writer;
import java.util.Date;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class XMLWriter {
    public static final String PROLOG = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
    public Stack<String> elementStack;
    public boolean rootElement;
    public final Writer writer;
    public final String xmlns;

    public XMLWriter(Writer writer) {
        this(writer, null);
    }

    public XMLWriter(Writer writer, String str) {
        this.elementStack = new Stack<>();
        this.rootElement = true;
        this.writer = writer;
        this.xmlns = str;
        append(PROLOG);
    }

    private void append(String str) {
        try {
            this.writer.append((CharSequence) str);
        } catch (IOException e2) {
            throw new AmazonClientException("Unable to write XML document", e2);
        }
    }

    private String escapeXMLEntities(String str) {
        if (str.contains(UploadTask.OBJECT_TAGS_DELIMITER)) {
            str = str.replace("&quot;", "\"").replace("&apos;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", UploadTask.OBJECT_TAGS_DELIMITER);
        }
        return str.replace(UploadTask.OBJECT_TAGS_DELIMITER, "&amp;").replace("\"", "&quot;").replace("'", "&apos;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public XMLWriter endElement() {
        append(a.a("</", this.elementStack.pop(), ">"));
        return this;
    }

    public XMLWriter startElement(String str) {
        append(a.b("<", str));
        if (this.rootElement && this.xmlns != null) {
            append(a.a(a.a(" xmlns=\""), this.xmlns, "\""));
            this.rootElement = false;
        }
        append(">");
        this.elementStack.push(str);
        return this;
    }

    public XMLWriter value(Object obj) {
        append(escapeXMLEntities(obj.toString()));
        return this;
    }

    public XMLWriter value(String str) {
        append(escapeXMLEntities(str));
        return this;
    }

    public XMLWriter value(Date date) {
        append(escapeXMLEntities(StringUtils.fromDate(date)));
        return this;
    }
}
