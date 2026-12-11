package d.b.b.t.x;

import com.amazonaws.util.DateUtils;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d.b.b.q<Date> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d.b.b.r f2294d = new a();
    public final DateFormat a = DateFormat.getDateTimeInstance(2, 2, Locale.US);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateFormat f2295b = DateFormat.getDateTimeInstance(2, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DateFormat f2296c;

    public static class a implements d.b.b.r {
        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            if (aVar.a == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.ALTERNATE_ISO8601_DATE_PATTERN, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.f2296c = simpleDateFormat;
    }

    @Override // d.b.b.q
    public Date a(JsonReader jsonReader) throws IOException {
        if (jsonReader.q() != JsonToken.NULL) {
            return a(jsonReader.o());
        }
        jsonReader.n();
        return null;
    }

    public final synchronized Date a(String str) {
        try {
            try {
                try {
                } catch (ParseException unused) {
                    return this.f2296c.parse(str);
                }
            } catch (ParseException e2) {
                throw new d.b.b.o(str, e2);
            }
        } catch (ParseException unused2) {
            return this.a.parse(str);
        }
        return this.f2295b.parse(str);
    }

    @Override // d.b.b.q
    public synchronized void a(JsonWriter jsonWriter, Date date) {
        try {
            if (date == null) {
                jsonWriter.f();
            } else {
                jsonWriter.c(this.a.format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
