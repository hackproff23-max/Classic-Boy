package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d.b.b.q<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.b.b.r f2302b = new a();
    public final Gson a;

    public static class a implements d.b.b.r {
        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            a aVar2 = null;
            if (aVar.a == Object.class) {
                return new g(gson, aVar2);
            }
            return null;
        }
    }

    public /* synthetic */ g(Gson gson, a aVar) {
        this.a = gson;
    }

    @Override // d.b.b.q
    public Object a(JsonReader jsonReader) throws IOException {
        int iOrdinal = jsonReader.q().ordinal();
        if (iOrdinal == 0) {
            ArrayList arrayList = new ArrayList();
            jsonReader.a();
            while (jsonReader.h()) {
                arrayList.add(a(jsonReader));
            }
            jsonReader.e();
            return arrayList;
        }
        if (iOrdinal == 2) {
            d.b.b.t.p pVar = new d.b.b.t.p();
            jsonReader.b();
            while (jsonReader.h()) {
                pVar.put(jsonReader.m(), a(jsonReader));
            }
            jsonReader.f();
            return pVar;
        }
        if (iOrdinal == 5) {
            return jsonReader.o();
        }
        if (iOrdinal == 6) {
            return Double.valueOf(jsonReader.j());
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(jsonReader.i());
        }
        if (iOrdinal != 8) {
            throw new IllegalStateException();
        }
        jsonReader.n();
        return null;
    }

    @Override // d.b.b.q
    public void a(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.f();
            return;
        }
        Gson gson = this.a;
        Class<?> cls = obj.getClass();
        if (gson == null) {
            throw null;
        }
        d.b.b.q qVarA = gson.a(new d.b.b.u.a(cls));
        if (!(qVarA instanceof g)) {
            qVarA.a(jsonWriter, obj);
        } else {
            jsonWriter.b();
            jsonWriter.d();
        }
    }
}
