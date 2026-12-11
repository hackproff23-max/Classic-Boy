package d.b.b;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class g extends q<Number> {
    public g(Gson gson) {
    }

    @Override // d.b.b.q
    public Number a(JsonReader jsonReader) throws IOException {
        if (jsonReader.q() != JsonToken.NULL) {
            return Long.valueOf(jsonReader.l());
        }
        jsonReader.n();
        return null;
    }

    @Override // d.b.b.q
    public void a(JsonWriter jsonWriter, Number number) throws IOException {
        Number number2 = number;
        if (number2 == null) {
            jsonWriter.f();
        } else {
            jsonWriter.c(number2.toString());
        }
    }
}
