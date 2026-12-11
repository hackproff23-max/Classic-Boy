package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends d.b.b.q<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d.b.b.r f2290c = new C0086a();
    public final Class<E> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.b.q<E> f2291b;

    /* JADX INFO: renamed from: d.b.b.t.x.a$a, reason: collision with other inner class name */
    public static class C0086a implements d.b.b.r {
        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            Type type = aVar.f2330b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new a(gson, gson.a((d.b.b.u.a) new d.b.b.u.a<>(genericComponentType)), d.b.b.t.a.c(genericComponentType));
        }
    }

    public a(Gson gson, d.b.b.q<E> qVar, Class<E> cls) {
        this.f2291b = new l(gson, qVar, cls);
        this.a = cls;
    }

    @Override // d.b.b.q
    public Object a(JsonReader jsonReader) throws IOException {
        if (jsonReader.q() == JsonToken.NULL) {
            jsonReader.n();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.a();
        while (jsonReader.h()) {
            arrayList.add(this.f2291b.a(jsonReader));
        }
        jsonReader.e();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // d.b.b.q
    public void a(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.f();
            return;
        }
        jsonWriter.a();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f2291b.a(jsonWriter, (E) Array.get(obj, i));
        }
        jsonWriter.c();
    }
}
