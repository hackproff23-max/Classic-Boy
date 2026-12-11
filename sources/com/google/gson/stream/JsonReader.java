package com.google.gson.stream;

import com.amazonaws.services.s3.internal.Constants;
import d.b.b.t.n;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public class JsonReader implements Closeable {
    public static final char[] o = ")]}'\n".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reader f1673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1674c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f1675d = new char[1024];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1676e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public long j;
    public int k;
    public String l;
    public int[] m;
    public int n;

    public static class a extends n {
    }

    static {
        n.a = new a();
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        this.n = 0;
        this.n = 0 + 1;
        iArr[0] = 6;
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f1673b = reader;
    }

    public final int a(boolean z) throws IOException {
        boolean z2;
        int i;
        char c2;
        char[] cArr = this.f1675d;
        while (true) {
            int i2 = this.f1676e;
            while (true) {
                int i3 = this.f;
                while (true) {
                    z2 = true;
                    if (i2 == i3) {
                        this.f1676e = i2;
                        if (!a(1)) {
                            if (!z) {
                                return -1;
                            }
                            throw new EOFException(d.a.a.a.a.a(this.g, 1, d.a.a.a.a.a("End of input at line "), " column ", this));
                        }
                        i2 = this.f1676e;
                        i3 = this.f;
                    }
                    i = i2 + 1;
                    c2 = cArr[i2];
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i;
                    } else if (c2 == ' ' || c2 == '\r' || c2 == '\t') {
                    }
                    i2 = i;
                }
                if (c2 != '/') {
                    this.f1676e = i;
                    if (c2 != '#') {
                        return c2;
                    }
                    c();
                    break;
                }
                this.f1676e = i;
                if (i == i3) {
                    this.f1676e = i - 1;
                    boolean zA = a(2);
                    this.f1676e++;
                    if (!zA) {
                        return c2;
                    }
                }
                c();
                int i4 = this.f1676e;
                char c3 = cArr[i4];
                if (c3 != '*') {
                    if (c3 == '/') {
                        this.f1676e = i4 + 1;
                        break;
                    }
                    return c2;
                }
                this.f1676e = i4 + 1;
                while (true) {
                    int i5 = 0;
                    if (this.f1676e + 2 > this.f && !a(2)) {
                        z2 = false;
                        break;
                    }
                    char[] cArr2 = this.f1675d;
                    int i6 = this.f1676e;
                    if (cArr2[i6] != '\n') {
                        while (true) {
                            if (i5 >= 2) {
                                break;
                            }
                            if (this.f1675d[this.f1676e + i5] != "*/".charAt(i5)) {
                                break;
                            }
                            i5++;
                        }
                    } else {
                        this.g++;
                        this.h = i6 + 1;
                    }
                    this.f1676e++;
                }
                if (!z2) {
                    a("Unterminated comment");
                    throw null;
                }
                i2 = this.f1676e + 2;
            }
            s();
        }
    }

    public final IOException a(String str) throws d.b.b.v.a {
        throw new d.b.b.v.a(d.a.a.a.a.a(this.g, 1, d.a.a.a.a.a(str, " at line "), " column ", this));
    }

    public void a() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 3) {
            b(1);
            this.i = 0;
        } else {
            StringBuilder sbA = d.a.a.a.a.a("Expected BEGIN_ARRAY but was ");
            sbA.append(q());
            sbA.append(" at line ");
            throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
        }
    }

    public final boolean a(char c2) throws d.b.b.v.a {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    public final boolean a(int i) throws IOException {
        int i2;
        char[] cArr = this.f1675d;
        int i3 = this.h;
        int i4 = this.f1676e;
        this.h = i3 - i4;
        int i5 = this.f;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.f = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.f = 0;
        }
        this.f1676e = 0;
        do {
            Reader reader = this.f1673b;
            int i7 = this.f;
            int i8 = reader.read(cArr, i7, cArr.length - i7);
            if (i8 == -1) {
                return false;
            }
            int i9 = this.f + i8;
            this.f = i9;
            if (this.g == 0 && (i2 = this.h) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f1676e++;
                this.h = i2 + 1;
                i++;
            }
        } while (this.f < i);
        return true;
    }

    public final String b(char c2) throws d.b.b.v.a {
        char[] cArr = this.f1675d;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = this.f1676e;
            int i2 = this.f;
            while (true) {
                if (i >= i2) {
                    sb.append(cArr, i, i - i);
                    this.f1676e = i;
                    if (a(1)) {
                        break;
                    }
                    a("Unterminated string");
                    throw null;
                }
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.f1676e = i3;
                    sb.append(cArr, i, (i3 - i) - 1);
                    return sb.toString();
                }
                if (c3 == '\\') {
                    this.f1676e = i3;
                    sb.append(cArr, i, (i3 - i) - 1);
                    sb.append(r());
                    break;
                }
                if (c3 == '\n') {
                    this.g++;
                    this.h = i3;
                }
                i = i3;
            }
        }
    }

    public void b() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 1) {
            b(3);
            this.i = 0;
        } else {
            StringBuilder sbA = d.a.a.a.a.a("Expected BEGIN_OBJECT but was ");
            sbA.append(q());
            sbA.append(" at line ");
            throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
        }
    }

    public final void b(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.m = iArr2;
        }
        int[] iArr3 = this.m;
        int i3 = this.n;
        this.n = i3 + 1;
        iArr3[i3] = i;
    }

    public final void c() throws d.b.b.v.a {
        if (this.f1674c) {
            return;
        }
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final void c(char c2) throws d.b.b.v.a {
        char[] cArr = this.f1675d;
        while (true) {
            int i = this.f1676e;
            int i2 = this.f;
            while (true) {
                if (i >= i2) {
                    this.f1676e = i;
                    if (a(1)) {
                        break;
                    }
                    a("Unterminated string");
                    throw null;
                }
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.f1676e = i3;
                    return;
                }
                if (c3 == '\\') {
                    this.f1676e = i3;
                    r();
                    break;
                } else {
                    if (c3 == '\n') {
                        this.g++;
                        this.h = i3;
                    }
                    i = i3;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.f1673b.close();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x017e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0190  */
    /* JADX WARN: Code duplicated, block: B:118:0x0196  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a4 A[PHI: r2 r3
      0x01a4: PHI (r2v32 int) = (r2v31 int), (r2v37 int) binds: [B:114:0x018e, B:121:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r3v7 int) = (r3v6 int), (r3v9 int) binds: [B:114:0x018e, B:121:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:164:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x022e  */
    /* JADX WARN: Code duplicated, block: B:187:0x024c  */
    /* JADX WARN: Code duplicated, block: B:189:0x024f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0254  */
    /* JADX WARN: Code duplicated, block: B:197:0x0261 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0262  */
    /* JADX WARN: Code duplicated, block: B:200:0x026e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0275  */
    /* JADX WARN: Code duplicated, block: B:208:0x0287  */
    /* JADX WARN: Code duplicated, block: B:257:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0210 A[SYNTHETIC] */
    public final int d() throws IOException {
        int i;
        int iA;
        String str;
        String str2;
        int i2;
        char c2;
        char[] cArr;
        int i3;
        int i4;
        long j;
        char c3;
        int i5;
        char c4;
        int i6;
        int[] iArr = this.m;
        int i7 = this.n;
        int i8 = iArr[i7 - 1];
        if (i8 == 1) {
            iArr[i7 - 1] = 2;
        } else {
            if (i8 != 2) {
                if (i8 == 3 || i8 == 5) {
                    this.m[this.n - 1] = 4;
                    if (i8 == 5 && (iA = a(true)) != 44) {
                        if (iA != 59) {
                            if (iA == 125) {
                                this.i = 2;
                                return 2;
                            }
                            a("Unterminated object");
                            throw null;
                        }
                        c();
                    }
                    int iA2 = a(true);
                    if (iA2 == 34) {
                        i = 13;
                    } else if (iA2 == 39) {
                        c();
                        i = 12;
                    } else {
                        if (iA2 == 125) {
                            if (i8 != 5) {
                                this.i = 2;
                                return 2;
                            }
                            a("Expected name");
                            throw null;
                        }
                        c();
                        this.f1676e--;
                        if (!a((char) iA2)) {
                            a("Expected name");
                            throw null;
                        }
                        i = 14;
                    }
                } else if (i8 == 4) {
                    iArr[i7 - 1] = 5;
                    int iA3 = a(true);
                    if (iA3 != 58) {
                        if (iA3 != 61) {
                            a("Expected ':'");
                            throw null;
                        }
                        c();
                        if (this.f1676e < this.f || a(1)) {
                            char[] cArr2 = this.f1675d;
                            int i9 = this.f1676e;
                            if (cArr2[i9] == '>') {
                                this.f1676e = i9 + 1;
                            }
                        }
                    }
                } else if (i8 == 6) {
                    if (this.f1674c) {
                        a(true);
                        int i10 = this.f1676e - 1;
                        this.f1676e = i10;
                        char[] cArr3 = o;
                        if (i10 + cArr3.length <= this.f || a(cArr3.length)) {
                            int i11 = 0;
                            while (true) {
                                char[] cArr4 = o;
                                if (i11 >= cArr4.length) {
                                    this.f1676e += cArr4.length;
                                    break;
                                }
                                if (this.f1675d[this.f1676e + i11] != cArr4[i11]) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    this.m[this.n - 1] = 7;
                } else if (i8 == 7) {
                    if (a(false) == -1) {
                        i = 17;
                    } else {
                        c();
                        this.f1676e--;
                    }
                } else if (i8 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.i = i;
                return i;
            }
            int iA4 = a(true);
            if (iA4 != 44) {
                if (iA4 != 59) {
                    if (iA4 == 93) {
                        this.i = 4;
                        return 4;
                    }
                    a("Unterminated array");
                    throw null;
                }
                c();
            }
        }
        int iA5 = a(true);
        if (iA5 == 34) {
            if (this.n == 1) {
                c();
            }
            i = 9;
        } else if (iA5 == 39) {
            c();
            i = 8;
        } else if (iA5 == 44 || iA5 == 59) {
            if (i8 == 1 && i8 != 2) {
                a("Unexpected value");
                throw null;
            }
            c();
            this.f1676e--;
            i = 7;
        } else if (iA5 == 91) {
            i = 3;
        } else if (iA5 != 93) {
            if (iA5 == 123) {
                this.i = 1;
                return 1;
            }
            this.f1676e--;
            if (this.n == 1) {
                c();
            }
            char c5 = this.f1675d[this.f1676e];
            if (c5 == 't' || c5 == 'T') {
                str = "true";
                str2 = "TRUE";
                i2 = 5;
            } else if (c5 == 'f' || c5 == 'F') {
                str = "false";
                str2 = "FALSE";
                i2 = 6;
            } else {
                if (c5 != 'n' && c5 != 'N') {
                    i2 = 0;
                    break;
                }
                str = Constants.NULL_VERSION_ID;
                str2 = "NULL";
                i2 = 7;
                if (i2 != 0) {
                    return i2;
                }
                cArr = this.f1675d;
                i3 = this.f1676e;
                i4 = this.f;
                j = 0;
                long j2 = 0;
                c3 = 0;
                i5 = 0;
                boolean z = true;
                boolean z2 = false;
                while (true) {
                    if (i3 + i5 != i4) {
                        c4 = cArr[i3 + i5];
                        if (c4 == '+') {
                            if (c4 != 'E' || c4 == 'e') {
                                if (c3 != 2 || c3 == 4) {
                                    c3 = 5;
                                    i5++;
                                    j = 0;
                                }
                            } else if (c4 == '-') {
                                if (c3 == 0) {
                                    c3 = 1;
                                    z2 = true;
                                } else {
                                    if (c3 != 5) {
                                    }
                                    c3 = 6;
                                }
                                i5++;
                                j = 0;
                            } else if (c4 != '.') {
                                if (c4 >= '0' && c4 <= '9') {
                                    if (c3 == 1 || c3 == 0) {
                                        j2 = -(c4 - '0');
                                        c3 = 2;
                                    } else if (c3 == 2) {
                                        if (j2 != j) {
                                            long j3 = (10 * j2) - ((long) (c4 - '0'));
                                            z = (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2)) & z;
                                            j2 = j3;
                                        }
                                    } else if (c3 == 3) {
                                        c3 = 4;
                                    } else if (c3 == 5 || c3 == 6) {
                                        c3 = 7;
                                    }
                                    i5++;
                                    j = 0;
                                } else if (!a(c4)) {
                                    if (c3 != 2 && z && (j2 != Long.MIN_VALUE || z2)) {
                                        if (!z2) {
                                            j2 = -j2;
                                        }
                                        this.j = j2;
                                        this.f1676e += i5;
                                        i6 = 15;
                                    } else if (c3 != 2 || c3 == 4 || c3 == 7) {
                                        this.k = i5;
                                        i6 = 16;
                                    }
                                    this.i = i6;
                                }
                            } else if (c3 == 2) {
                                c3 = 3;
                                i5++;
                                j = 0;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (!a(this.f1675d[this.f1676e])) {
                                a("Expected value");
                                throw null;
                            }
                            c();
                            i = 10;
                        } else {
                            if (c3 != 5) {
                            }
                            c3 = 6;
                            i5++;
                            j = 0;
                        }
                    } else if (i5 != cArr.length) {
                        if (!a(i5 + 1)) {
                            i3 = this.f1676e;
                            i4 = this.f;
                            c4 = cArr[i3 + i5];
                            if (c4 == '+') {
                                if (c3 != 5) {
                                }
                                c3 = 6;
                                i5++;
                                j = 0;
                            } else if (c4 != 'E') {
                                if (c3 != 2) {
                                }
                                c3 = 5;
                                i5++;
                                j = 0;
                            } else {
                                if (c3 != 2) {
                                }
                                c3 = 5;
                                i5++;
                                j = 0;
                            }
                        }
                        if (c3 != 2) {
                            if (c3 != 2) {
                            }
                            this.k = i5;
                            i6 = 16;
                        } else {
                            if (c3 != 2) {
                            }
                            this.k = i5;
                            i6 = 16;
                        }
                        this.i = i6;
                        if (i6 != 0) {
                            return i6;
                        }
                        if (!a(this.f1675d[this.f1676e])) {
                            a("Expected value");
                            throw null;
                        }
                        c();
                        i = 10;
                    }
                    i6 = 0;
                    if (i6 != 0) {
                        return i6;
                    }
                    if (!a(this.f1675d[this.f1676e])) {
                        a("Expected value");
                        throw null;
                    }
                    c();
                    i = 10;
                }
            }
            int length = str.length();
            int i12 = 1;
            while (true) {
                if (i12 >= length) {
                    if ((this.f1676e + length >= this.f && !a(length + 1)) || !a(this.f1675d[this.f1676e + length])) {
                        this.f1676e += length;
                        this.i = i2;
                        break;
                    }
                    break;
                }
                if ((this.f1676e + i12 < this.f || a(i12 + 1)) && ((c2 = this.f1675d[this.f1676e + i12]) == str.charAt(i12) || c2 == str2.charAt(i12))) {
                    i12++;
                }
                i2 = 0;
                break;
            }
            if (i2 != 0) {
                return i2;
            }
            cArr = this.f1675d;
            i3 = this.f1676e;
            i4 = this.f;
            j = 0;
            long j4 = 0;
            c3 = 0;
            i5 = 0;
            boolean z3 = true;
            boolean z4 = false;
            while (true) {
                if (i3 + i5 != i4) {
                    c4 = cArr[i3 + i5];
                    if (c4 == '+') {
                        if (c3 != 5) {
                        }
                        c3 = 6;
                        i5++;
                        j = 0;
                    } else if (c4 != 'E') {
                        if (c3 != 2) {
                        }
                        c3 = 5;
                        i5++;
                        j = 0;
                    } else {
                        if (c3 != 2) {
                        }
                        c3 = 5;
                        i5++;
                        j = 0;
                    }
                } else if (i5 != cArr.length) {
                    if (!a(i5 + 1)) {
                        i3 = this.f1676e;
                        i4 = this.f;
                        c4 = cArr[i3 + i5];
                        if (c4 == '+') {
                            if (c3 != 5) {
                            }
                            c3 = 6;
                            i5++;
                            j = 0;
                        } else if (c4 != 'E') {
                            if (c3 != 2) {
                            }
                            c3 = 5;
                            i5++;
                            j = 0;
                        } else {
                            if (c3 != 2) {
                            }
                            c3 = 5;
                            i5++;
                            j = 0;
                        }
                    }
                    if (c3 != 2) {
                        if (c3 != 2) {
                        }
                        this.k = i5;
                        i6 = 16;
                    } else {
                        if (c3 != 2) {
                        }
                        this.k = i5;
                        i6 = 16;
                    }
                    this.i = i6;
                    if (i6 != 0) {
                        return i6;
                    }
                    if (!a(this.f1675d[this.f1676e])) {
                        a("Expected value");
                        throw null;
                    }
                    c();
                    i = 10;
                }
                i6 = 0;
                if (i6 != 0) {
                    return i6;
                }
                if (!a(this.f1675d[this.f1676e])) {
                    a("Expected value");
                    throw null;
                }
                c();
                i = 10;
            }
        } else if (i8 == 1) {
            i = 4;
        } else {
            if (i8 == 1) {
            }
            c();
            this.f1676e--;
            i = 7;
        }
        this.i = i;
        return i;
    }

    public void e() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 4) {
            this.n--;
            this.i = 0;
        } else {
            StringBuilder sbA = d.a.a.a.a.a("Expected END_ARRAY but was ");
            sbA.append(q());
            sbA.append(" at line ");
            throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
        }
    }

    public void f() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 2) {
            this.n--;
            this.i = 0;
        } else {
            StringBuilder sbA = d.a.a.a.a.a("Expected END_OBJECT but was ");
            sbA.append(q());
            sbA.append(" at line ");
            throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
        }
    }

    public final int g() {
        return (this.f1676e - this.h) + 1;
    }

    public boolean h() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        return (iD == 2 || iD == 4) ? false : true;
    }

    public boolean i() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 5) {
            this.i = 0;
            return true;
        }
        if (iD == 6) {
            this.i = 0;
            return false;
        }
        StringBuilder sbA = d.a.a.a.a.a("Expected a boolean but was ");
        sbA.append(q());
        sbA.append(" at line ");
        throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
    }

    public double j() throws IOException {
        String strB;
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            this.i = 0;
            return this.j;
        }
        if (iD == 16) {
            this.l = new String(this.f1675d, this.f1676e, this.k);
            this.f1676e += this.k;
        } else {
            if (iD == 8 || iD == 9) {
                strB = b(iD == 8 ? '\'' : '\"');
            } else if (iD == 10) {
                strB = p();
            } else if (iD != 11) {
                StringBuilder sbA = d.a.a.a.a.a("Expected a double but was ");
                sbA.append(q());
                sbA.append(" at line ");
                throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
            }
            this.l = strB;
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        if (this.f1674c || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            this.l = null;
            this.i = 0;
            return d2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("JSON forbids NaN and infinities: ");
        sb.append(d2);
        sb.append(" at line ");
        throw new d.b.b.v.a(d.a.a.a.a.a(this.g, 1, sb, " column ", this));
    }

    public int k() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            long j = this.j;
            int i = (int) j;
            if (j == i) {
                this.i = 0;
                return i;
            }
            StringBuilder sbA = d.a.a.a.a.a("Expected an int but was ");
            sbA.append(this.j);
            sbA.append(" at line ");
            throw new NumberFormatException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
        }
        if (iD == 16) {
            this.l = new String(this.f1675d, this.f1676e, this.k);
            this.f1676e += this.k;
        } else {
            if (iD != 8 && iD != 9) {
                StringBuilder sbA2 = d.a.a.a.a.a("Expected an int but was ");
                sbA2.append(q());
                sbA2.append(" at line ");
                throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA2, " column ", this));
            }
            String strB = b(iD == 8 ? '\'' : '\"');
            this.l = strB;
            try {
                int i2 = Integer.parseInt(strB);
                this.i = 0;
                return i2;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        int i3 = (int) d2;
        if (i3 == d2) {
            this.l = null;
            this.i = 0;
            return i3;
        }
        StringBuilder sbA3 = d.a.a.a.a.a("Expected an int but was ");
        sbA3.append(this.l);
        sbA3.append(" at line ");
        throw new NumberFormatException(d.a.a.a.a.a(this.g, 1, sbA3, " column ", this));
    }

    public long l() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            this.i = 0;
            return this.j;
        }
        if (iD == 16) {
            this.l = new String(this.f1675d, this.f1676e, this.k);
            this.f1676e += this.k;
        } else {
            if (iD != 8 && iD != 9) {
                StringBuilder sbA = d.a.a.a.a.a("Expected a long but was ");
                sbA.append(q());
                sbA.append(" at line ");
                throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
            }
            String strB = b(iD == 8 ? '\'' : '\"');
            this.l = strB;
            try {
                long j = Long.parseLong(strB);
                this.i = 0;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        long j2 = (long) d2;
        if (j2 == d2) {
            this.l = null;
            this.i = 0;
            return j2;
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Expected a long but was ");
        sbA2.append(this.l);
        sbA2.append(" at line ");
        throw new NumberFormatException(d.a.a.a.a.a(this.g, 1, sbA2, " column ", this));
    }

    public String m() throws IOException {
        char c2;
        String strB;
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 14) {
            strB = p();
        } else {
            if (iD == 12) {
                c2 = '\'';
            } else {
                if (iD != 13) {
                    StringBuilder sbA = d.a.a.a.a.a("Expected a name but was ");
                    sbA.append(q());
                    sbA.append(" at line ");
                    throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
                }
                c2 = '\"';
            }
            strB = b(c2);
        }
        this.i = 0;
        return strB;
    }

    public void n() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 7) {
            this.i = 0;
            return;
        }
        StringBuilder sbA = d.a.a.a.a.a("Expected null but was ");
        sbA.append(q());
        sbA.append(" at line ");
        throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
    }

    public String o() throws IOException {
        String str;
        char c2;
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 10) {
            str = p();
        } else {
            if (iD == 8) {
                c2 = '\'';
            } else if (iD == 9) {
                c2 = '\"';
            } else if (iD == 11) {
                str = this.l;
                this.l = null;
            } else if (iD == 15) {
                str = Long.toString(this.j);
            } else {
                if (iD != 16) {
                    StringBuilder sbA = d.a.a.a.a.a("Expected a string but was ");
                    sbA.append(q());
                    sbA.append(" at line ");
                    throw new IllegalStateException(d.a.a.a.a.a(this.g, 1, sbA, " column ", this));
                }
                str = new String(this.f1675d, this.f1676e, this.k);
                this.f1676e += this.k;
            }
            str = b(c2);
        }
        this.i = 0;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String p() throws d.b.b.v.a {
        String string;
        int i = 0;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.f1676e;
                if (i3 + i2 < this.f) {
                    char c2 = this.f1675d[i3 + i2];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c();
                    }
                    i = i2;
                } else if (i2 >= this.f1675d.length) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.f1675d, this.f1676e, i2);
                    this.f1676e += i2;
                    if (!a(1)) {
                    }
                } else if (!a(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.f1675d, this.f1676e, i);
                } else {
                    sb.append(this.f1675d, this.f1676e, i);
                    string = sb.toString();
                }
                this.f1676e += i;
                return string;
            }
        }
    }

    public JsonToken q() throws IOException {
        int iD = this.i;
        if (iD == 0) {
            iD = d();
        }
        switch (iD) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final char r() throws d.b.b.v.a {
        int i;
        int i2;
        if (this.f1676e == this.f && !a(1)) {
            a("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.f1675d;
        int i3 = this.f1676e;
        int i4 = i3 + 1;
        this.f1676e = i4;
        char c2 = cArr[i3];
        if (c2 == '\n') {
            this.g++;
            this.h = i4;
        } else {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 == 'u') {
                if (i4 + 4 > this.f && !a(4)) {
                    a("Unterminated escape sequence");
                    throw null;
                }
                char c3 = 0;
                int i5 = this.f1676e;
                int i6 = i5 + 4;
                while (i5 < i6) {
                    char c4 = this.f1675d[i5];
                    char c5 = (char) (c3 << 4);
                    if (c4 < '0' || c4 > '9') {
                        if (c4 >= 'a' && c4 <= 'f') {
                            i = c4 - 'a';
                        } else {
                            if (c4 < 'A' || c4 > 'F') {
                                StringBuilder sbA = d.a.a.a.a.a("\\u");
                                sbA.append(new String(this.f1675d, this.f1676e, 4));
                                throw new NumberFormatException(sbA.toString());
                            }
                            i = c4 - 'A';
                        }
                        i2 = i + 10;
                    } else {
                        i2 = c4 - '0';
                    }
                    c3 = (char) (i2 + c5);
                    i5++;
                }
                this.f1676e += 4;
                return c3;
            }
        }
        return c2;
    }

    public final void s() {
        char c2;
        do {
            if (this.f1676e >= this.f && !a(1)) {
                return;
            }
            char[] cArr = this.f1675d;
            int i = this.f1676e;
            int i2 = i + 1;
            this.f1676e = i2;
            c2 = cArr[i];
            if (c2 == '\n') {
                this.g++;
                this.h = i2;
                return;
            }
        } while (c2 != '\r');
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x0093. Please report as an issue. */
    public void t() throws IOException {
        char c2;
        int i = 0;
        do {
            int iD = this.i;
            if (iD == 0) {
                iD = d();
            }
            if (iD == 3) {
                b(1);
            } else {
                if (iD == 1) {
                    b(3);
                } else if (iD == 4 || iD == 2) {
                    this.n--;
                    i--;
                } else if (iD == 14 || iD == 10) {
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            int i3 = this.f1676e + i2;
                            if (i3 < this.f) {
                                char c3 = this.f1675d[i3];
                                if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                                    if (c3 != '#') {
                                        if (c3 != ',') {
                                            if (c3 != '/' && c3 != '=') {
                                                if (c3 != '{' && c3 != '}' && c3 != ':') {
                                                    if (c3 != ';') {
                                                        switch (c3) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c();
                                }
                                this.f1676e += i2;
                            } else {
                                this.f1676e = i3;
                                if (!a(1)) {
                                }
                            }
                        }
                    }
                } else {
                    if (iD == 8 || iD == 12) {
                        c2 = '\'';
                    } else if (iD == 9 || iD == 13) {
                        c2 = '\"';
                    } else if (iD == 16) {
                        this.f1676e += this.k;
                    }
                    c(c2);
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
    }

    public String toString() {
        return getClass().getSimpleName() + " at line " + (this.g + 1) + " column " + g();
    }
}
