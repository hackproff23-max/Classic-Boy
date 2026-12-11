package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.b.t.e f2292b;

    public static final class a<E> extends d.b.b.q<Collection<E>> {
        public final d.b.b.q<E> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.b.b.t.q<? extends Collection<E>> f2293b;

        public a(Gson gson, Type type, d.b.b.q<E> qVar, d.b.b.t.q<? extends Collection<E>> qVar2) {
            this.a = new l(gson, qVar, type);
            this.f2293b = qVar2;
        }

        @Override // d.b.b.q
        public Object a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            Collection<E> collectionA = this.f2293b.a();
            jsonReader.a();
            while (jsonReader.h()) {
                collectionA.add(this.a.a(jsonReader));
            }
            jsonReader.e();
            return collectionA;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                jsonWriter.f();
                return;
            }
            jsonWriter.a();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.a(jsonWriter, it.next());
            }
            jsonWriter.c();
        }
    }

    public b(d.b.b.t.e eVar) {
        this.f2292b = eVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Type type = aVar.f2330b;
        Class<? super T> cls = aVar.a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        d.b.a.a.b.l.o.b(Collection.class.isAssignableFrom(cls));
        Type typeA = d.b.b.t.a.a(type, cls, d.b.b.t.a.a(type, (Class<?>) cls, (Class<?>) Collection.class));
        if (typeA instanceof WildcardType) {
            typeA = ((WildcardType) typeA).getUpperBounds()[0];
        }
        Type type2 = typeA instanceof ParameterizedType ? ((ParameterizedType) typeA).getActualTypeArguments()[0] : Object.class;
        return new a(gson, type2, gson.a((d.b.b.u.a) new d.b.b.u.a<>(type2)), this.f2292b.a(aVar));
    }
}
