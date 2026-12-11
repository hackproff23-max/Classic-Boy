package d.b.b.t.x;

import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.util.RuntimeHttpUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.b.t.e f2297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2298c;

    public final class a<K, V> extends d.b.b.q<Map<K, V>> {
        public final d.b.b.q<K> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.b.b.q<V> f2299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d.b.b.t.q<? extends Map<K, V>> f2300c;

        public a(Gson gson, Type type, d.b.b.q<K> qVar, Type type2, d.b.b.q<V> qVar2, d.b.b.t.q<? extends Map<K, V>> qVar3) {
            this.a = new l(gson, qVar, type);
            this.f2299b = new l(gson, qVar2, type2);
            this.f2300c = qVar3;
        }

        @Override // d.b.b.q
        public Object a(JsonReader jsonReader) throws IOException {
            int i;
            JsonToken jsonTokenQ = jsonReader.q();
            if (jsonTokenQ == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            Map<K, V> mapA = this.f2300c.a();
            if (jsonTokenQ == JsonToken.BEGIN_ARRAY) {
                jsonReader.a();
                while (jsonReader.h()) {
                    jsonReader.a();
                    K kA = this.a.a(jsonReader);
                    if (mapA.put(kA, this.f2299b.a(jsonReader)) != null) {
                        throw new d.b.b.o("duplicate key: " + kA);
                    }
                    jsonReader.e();
                }
                jsonReader.e();
            } else {
                jsonReader.b();
                while (jsonReader.h()) {
                    if (((JsonReader.a) d.b.b.t.n.a) == null) {
                        throw null;
                    }
                    if (jsonReader instanceof d) {
                        JsonToken jsonToken = JsonToken.NAME;
                        throw null;
                    }
                    int iD = jsonReader.i;
                    if (iD == 0) {
                        iD = jsonReader.d();
                    }
                    if (iD == 13) {
                        i = 9;
                    } else if (iD == 12) {
                        i = 8;
                    } else {
                        if (iD != 14) {
                            StringBuilder sbA = d.a.a.a.a.a("Expected a name but was ");
                            sbA.append(jsonReader.q());
                            sbA.append(RuntimeHttpUtils.SPACE);
                            sbA.append(" at line ");
                            throw new IllegalStateException(d.a.a.a.a.a(jsonReader.g, 1, sbA, " column ", jsonReader));
                        }
                        i = 10;
                    }
                    jsonReader.i = i;
                    K kA2 = this.a.a(jsonReader);
                    if (mapA.put(kA2, this.f2299b.a(jsonReader)) != null) {
                        throw new d.b.b.o("duplicate key: " + kA2);
                    }
                }
                jsonReader.f();
            }
            return mapA;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Object obj) throws IOException {
            String strA;
            Map map = (Map) obj;
            if (map == null) {
                jsonWriter.f();
                return;
            }
            if (f.this.f2298c) {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    d.b.b.q<K> qVar = this.a;
                    K key = entry.getKey();
                    if (qVar == null) {
                        throw null;
                    }
                    try {
                        e eVar = new e();
                        qVar.a(eVar, key);
                        if (!eVar.m.isEmpty()) {
                            throw new IllegalStateException("Expected one JSON element but was " + eVar.m);
                        }
                        JsonElement jsonElement = eVar.o;
                        arrayList.add(jsonElement);
                        arrayList2.add(entry.getValue());
                        if (jsonElement == null) {
                            throw null;
                        }
                        z |= (jsonElement instanceof d.b.b.i) || (jsonElement instanceof d.b.b.l);
                    } catch (IOException e2) {
                        throw new d.b.b.j(e2);
                    }
                }
                if (z) {
                    jsonWriter.a();
                    while (i < arrayList.size()) {
                        jsonWriter.a();
                        d.b.a.a.b.l.o.a((JsonElement) arrayList.get(i), jsonWriter);
                        this.f2299b.a(jsonWriter, (V) arrayList2.get(i));
                        jsonWriter.c();
                        i++;
                    }
                    jsonWriter.c();
                    return;
                }
                jsonWriter.b();
                while (i < arrayList.size()) {
                    JsonElement jsonElement2 = (JsonElement) arrayList.get(i);
                    if (jsonElement2 == null) {
                        throw null;
                    }
                    boolean z2 = jsonElement2 instanceof d.b.b.n;
                    if (z2) {
                        if (!z2) {
                            throw new IllegalStateException("This is not a JSON Primitive.");
                        }
                        d.b.b.n nVar = (d.b.b.n) jsonElement2;
                        Object obj2 = nVar.a;
                        if (obj2 instanceof Number) {
                            strA = String.valueOf(nVar.c());
                        } else if (obj2 instanceof Boolean) {
                            strA = Boolean.toString(nVar.b());
                        } else {
                            if (!(obj2 instanceof String)) {
                                throw new AssertionError();
                            }
                            strA = nVar.a();
                        }
                    } else {
                        if (!(jsonElement2 instanceof d.b.b.k)) {
                            throw new AssertionError();
                        }
                        strA = Constants.NULL_VERSION_ID;
                    }
                    jsonWriter.a(strA);
                    this.f2299b.a(jsonWriter, (V) arrayList2.get(i));
                    i++;
                }
            } else {
                jsonWriter.b();
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    jsonWriter.a(String.valueOf(entry2.getKey()));
                    this.f2299b.a(jsonWriter, entry2.getValue());
                }
            }
            jsonWriter.d();
        }
    }

    public f(d.b.b.t.e eVar, boolean z) {
        this.f2297b = eVar;
        this.f2298c = z;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Type[] actualTypeArguments;
        Type type = aVar.f2330b;
        if (!Map.class.isAssignableFrom(aVar.a)) {
            return null;
        }
        Class<?> clsC = d.b.b.t.a.c(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            d.b.a.a.b.l.o.b(Map.class.isAssignableFrom(clsC));
            Type typeA = d.b.b.t.a.a(type, clsC, d.b.b.t.a.a(type, clsC, (Class<?>) Map.class));
            actualTypeArguments = typeA instanceof ParameterizedType ? ((ParameterizedType) typeA).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new a(gson, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? m.f : gson.a((d.b.b.u.a) new d.b.b.u.a<>(type2)), actualTypeArguments[1], gson.a((d.b.b.u.a) new d.b.b.u.a<>(actualTypeArguments[1])), this.f2297b.a(aVar));
    }
}
