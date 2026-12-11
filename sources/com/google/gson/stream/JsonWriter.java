package com.google.gson.stream;

import com.amazonaws.services.s3.internal.Constants;
import d.a.a.a.a;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class JsonWriter implements Closeable, Flushable {
    public static final String[] k = new String[128];
    public static final String[] l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Writer f1681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f1682c = new int[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1683d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1684e;
    public String f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        a(6);
        this.f = ":";
        this.j = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f1681b = writer;
    }

    public JsonWriter a() throws IOException {
        h();
        a(true);
        a(1);
        this.f1681b.write("[");
        return this;
    }

    public JsonWriter a(double d2) throws IOException {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d2);
        }
        h();
        a(false);
        this.f1681b.append((CharSequence) Double.toString(d2));
        return this;
    }

    public final JsonWriter a(int i, int i2, String str) throws IOException {
        int iG = g();
        if (iG != i2 && iG != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.i != null) {
            StringBuilder sbA = a.a("Dangling name: ");
            sbA.append(this.i);
            throw new IllegalStateException(sbA.toString());
        }
        this.f1683d--;
        if (iG == i2) {
            e();
        }
        this.f1681b.write(str);
        return this;
    }

    public JsonWriter a(long j) throws IOException {
        h();
        a(false);
        this.f1681b.write(Long.toString(j));
        return this;
    }

    public JsonWriter a(Number number) throws IOException {
        if (number == null) {
            return f();
        }
        h();
        String string = number.toString();
        if (this.g || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            a(false);
            this.f1681b.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public JsonWriter a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.i != null) {
            throw new IllegalStateException();
        }
        if (this.f1683d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.i = str;
        return this;
    }

    public final void a(int i) {
        int i2 = this.f1683d;
        int[] iArr = this.f1682c;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f1682c = iArr2;
        }
        int[] iArr3 = this.f1682c;
        int i3 = this.f1683d;
        this.f1683d = i3 + 1;
        iArr3[i3] = i;
    }

    public final void a(boolean z) throws IOException {
        int iG = g();
        if (iG == 1) {
            b(2);
        } else {
            if (iG != 2) {
                if (iG == 4) {
                    this.f1681b.append((CharSequence) this.f);
                    b(5);
                    return;
                }
                if (iG != 6) {
                    if (iG != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.g) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                if (!this.g && !z) {
                    throw new IllegalStateException("JSON must start with an array or an object.");
                }
                b(7);
                return;
            }
            this.f1681b.append(',');
        }
        e();
    }

    public JsonWriter b() throws IOException {
        h();
        a(true);
        a(3);
        this.f1681b.write("{");
        return this;
    }

    public JsonWriter b(boolean z) throws IOException {
        h();
        a(false);
        this.f1681b.write(z ? "true" : "false");
        return this;
    }

    public final void b(int i) {
        this.f1682c[this.f1683d - 1] = i;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void b(String str) throws IOException {
        String str2;
        String[] strArr = this.h ? l : k;
        this.f1681b.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.f1681b.write(str, i, i2 - i);
                    }
                    this.f1681b.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.f1681b.write(str, i, i2 - i);
                }
                this.f1681b.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f1681b.write(str, i, length - i);
        }
        this.f1681b.write("\"");
    }

    public JsonWriter c() throws IOException {
        a(1, 2, "]");
        return this;
    }

    public JsonWriter c(String str) throws IOException {
        if (str == null) {
            return f();
        }
        h();
        a(false);
        b(str);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1681b.close();
        int i = this.f1683d;
        if (i > 1 || (i == 1 && this.f1682c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f1683d = 0;
    }

    public JsonWriter d() throws IOException {
        a(3, 5, "}");
        return this;
    }

    public final void e() throws IOException {
        if (this.f1684e == null) {
            return;
        }
        this.f1681b.write("\n");
        int i = this.f1683d;
        for (int i2 = 1; i2 < i; i2++) {
            this.f1681b.write(this.f1684e);
        }
    }

    public JsonWriter f() throws IOException {
        if (this.i != null) {
            if (!this.j) {
                this.i = null;
                return this;
            }
            h();
        }
        a(false);
        this.f1681b.write(Constants.NULL_VERSION_ID);
        return this;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f1683d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f1681b.flush();
    }

    public final int g() {
        int i = this.f1683d;
        if (i != 0) {
            return this.f1682c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void h() throws IOException {
        if (this.i != null) {
            int iG = g();
            if (iG == 5) {
                this.f1681b.write(44);
            } else if (iG != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            e();
            b(4);
            b(this.i);
            this.i = null;
        }
    }
}
