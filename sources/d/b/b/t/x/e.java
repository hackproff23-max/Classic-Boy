package d.b.b.t.x;

import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends JsonWriter {
    public static final Writer p = new a();
    public static final d.b.b.n q = new d.b.b.n("closed");
    public final List<JsonElement> m;
    public String n;
    public JsonElement o;

    public static class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public e() {
        super(p);
        this.m = new ArrayList();
        this.o = d.b.b.k.a;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter a() {
        d.b.b.i iVar = new d.b.b.i();
        a(iVar);
        this.m.add(iVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter a(double d2) {
        if (this.g || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            a(new d.b.b.n(Double.valueOf(d2)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter a(long j) {
        a(new d.b.b.n(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter a(Number number) {
        if (number == null) {
            a(d.b.b.k.a);
            return this;
        }
        if (!this.g) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a(new d.b.b.n(number));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter a(String str) {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(g() instanceof d.b.b.l)) {
            throw new IllegalStateException();
        }
        this.n = str;
        return this;
    }

    public final void a(JsonElement jsonElement) {
        if (this.n != null) {
            if (jsonElement == null) {
                throw null;
            }
            if (!(jsonElement instanceof d.b.b.k) || this.j) {
                d.b.b.l lVar = (d.b.b.l) g();
                String str = this.n;
                if (lVar == null) {
                    throw null;
                }
                lVar.a.put(str, jsonElement);
            }
            this.n = null;
            return;
        }
        if (this.m.isEmpty()) {
            this.o = jsonElement;
            return;
        }
        JsonElement jsonElementG = g();
        if (!(jsonElementG instanceof d.b.b.i)) {
            throw new IllegalStateException();
        }
        d.b.b.i iVar = (d.b.b.i) jsonElementG;
        if (iVar == null) {
            throw null;
        }
        if (jsonElement == null) {
            jsonElement = d.b.b.k.a;
        }
        iVar.f2250b.add(jsonElement);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter b() {
        d.b.b.l lVar = new d.b.b.l();
        a(lVar);
        this.m.add(lVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter b(boolean z) {
        a(new d.b.b.n(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter c() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(g() instanceof d.b.b.i)) {
            throw new IllegalStateException();
        }
        List<JsonElement> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter c(String str) {
        if (str == null) {
            a(d.b.b.k.a);
            return this;
        }
        a(new d.b.b.n(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.m.add(q);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter d() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(g() instanceof d.b.b.l)) {
            throw new IllegalStateException();
        }
        List<JsonElement> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter f() {
        a(d.b.b.k.a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() {
    }

    public final JsonElement g() {
        List<JsonElement> list = this.m;
        return list.get(list.size() - 1);
    }
}
