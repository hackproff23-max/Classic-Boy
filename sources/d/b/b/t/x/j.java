package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class j extends d.b.b.q<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.b.b.r f2311b = new a();
    public final DateFormat a = new SimpleDateFormat("MMM d, yyyy");

    public static class a implements d.b.b.r {
        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            if (aVar.a == Date.class) {
                return new j();
            }
            return null;
        }
    }

    @Override // d.b.b.q
    public synchronized Date a(JsonReader jsonReader) {
        if (jsonReader.q() == JsonToken.NULL) {
            jsonReader.n();
            return null;
        }
        try {
            return new Date(this.a.parse(jsonReader.o()).getTime());
        } catch (ParseException e2) {
            throw new d.b.b.o(e2);
        }
    }

    @Override // d.b.b.q
    public synchronized void a(JsonWriter jsonWriter, Date date) {
        jsonWriter.c(date == null ? null : this.a.format((java.util.Date) date));
    }
}
