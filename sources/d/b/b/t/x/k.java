package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class k extends d.b.b.q<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.b.b.r f2312b = new a();
    public final DateFormat a = new SimpleDateFormat("hh:mm:ss a");

    public static class a implements d.b.b.r {
        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            if (aVar.a == Time.class) {
                return new k();
            }
            return null;
        }
    }

    @Override // d.b.b.q
    public synchronized Time a(JsonReader jsonReader) {
        if (jsonReader.q() == JsonToken.NULL) {
            jsonReader.n();
            return null;
        }
        try {
            return new Time(this.a.parse(jsonReader.o()).getTime());
        } catch (ParseException e2) {
            throw new d.b.b.o(e2);
        }
    }

    @Override // d.b.b.q
    public synchronized void a(JsonWriter jsonWriter, Time time) {
        jsonWriter.c(time == null ? null : this.a.format((Date) time));
    }
}
