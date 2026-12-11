package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
public final class l<T> extends d.b.b.q<T> {
    public final Gson a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.b.q<T> f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f2314c;

    public l(Gson gson, d.b.b.q<T> qVar, Type type) {
        this.a = gson;
        this.f2313b = qVar;
        this.f2314c = type;
    }

    @Override // d.b.b.q
    public T a(JsonReader jsonReader) {
        return this.f2313b.a(jsonReader);
    }

    @Override // d.b.b.q
    public void a(JsonWriter jsonWriter, T t) {
        d.b.b.q<T> qVarA = this.f2313b;
        Type type = this.f2314c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f2314c) {
            qVarA = this.a.a((d.b.b.u.a) new d.b.b.u.a<>(type));
            if (qVarA instanceof i.a) {
                d.b.b.q<T> qVar = this.f2313b;
                if (!(qVar instanceof i.a)) {
                    qVarA = qVar;
                }
            }
        }
        qVarA.a(jsonWriter, t);
    }
}
