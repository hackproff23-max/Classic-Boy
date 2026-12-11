package d.b.b.t.x;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class d extends JsonReader {
    public static final Object p;

    public static class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    static {
        new a();
        p = new Object();
    }

    @Override // com.google.gson.stream.JsonReader
    public void a() {
        JsonToken jsonToken = JsonToken.BEGIN_ARRAY;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public void b() {
        JsonToken jsonToken = JsonToken.BEGIN_OBJECT;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public void e() {
        JsonToken jsonToken = JsonToken.END_ARRAY;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public void f() {
        JsonToken jsonToken = JsonToken.END_OBJECT;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean h() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean i() {
        JsonToken jsonToken = JsonToken.BOOLEAN;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public double j() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public int k() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public long l() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public String m() {
        JsonToken jsonToken = JsonToken.NAME;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public void n() {
        JsonToken jsonToken = JsonToken.NULL;
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public String o() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken q() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public void t() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return d.class.getSimpleName();
    }
}
