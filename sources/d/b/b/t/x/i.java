package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d.b.b.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.b.t.e f2305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.b.b.d f2306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.b.b.t.m f2307d;

    public static final class a<T> extends d.b.b.q<T> {
        public final d.b.b.t.q<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, b> f2308b;

        public /* synthetic */ a(d.b.b.t.q qVar, Map map, h hVar) {
            this.a = qVar;
            this.f2308b = map;
        }

        @Override // d.b.b.q
        public T a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            T tA = this.a.a();
            try {
                jsonReader.b();
                while (jsonReader.h()) {
                    b bVar = this.f2308b.get(jsonReader.m());
                    if (bVar == null || !bVar.f2310c) {
                        jsonReader.t();
                    } else {
                        h hVar = (h) bVar;
                        Object objA = hVar.f2303d.a(jsonReader);
                        if (objA != null || !hVar.h) {
                            hVar.g.set(tA, objA);
                        }
                    }
                }
                jsonReader.f();
                return tA;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (IllegalStateException e3) {
                throw new d.b.b.o(e3);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, T t) throws IOException {
            if (t == null) {
                jsonWriter.f();
                return;
            }
            jsonWriter.b();
            try {
                for (b bVar : this.f2308b.values()) {
                    if (bVar.f2309b) {
                        jsonWriter.a(bVar.a);
                        bVar.a(jsonWriter, t);
                    }
                }
                jsonWriter.d();
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }
    }

    public static abstract class b {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2310c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.f2309b = z;
            this.f2310c = z2;
        }

        public abstract void a(JsonWriter jsonWriter, Object obj);
    }

    public i(d.b.b.t.e eVar, d.b.b.d dVar, d.b.b.t.m mVar) {
        this.f2305b = eVar;
        this.f2306c = dVar;
        this.f2307d = mVar;
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        i iVar = this;
        Class<? super T> cls = aVar.a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        d.b.b.t.q<T> qVarA = iVar.f2305b.a(aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type type = aVar.f2330b;
            d.b.b.u.a<T> aVar2 = aVar;
            Class<? super T> cls2 = cls;
            while (cls2 != Object.class) {
                Field[] declaredFields = cls2.getDeclaredFields();
                int length = declaredFields.length;
                boolean z = false;
                int i = 0;
                while (i < length) {
                    Field field = declaredFields[i];
                    boolean zA = iVar.a(field, true);
                    boolean zA2 = iVar.a(field, z);
                    if (zA || zA2) {
                        field.setAccessible(true);
                        Type typeA = d.b.b.t.a.a(aVar2.f2330b, cls2, field.getGenericType());
                        d.b.b.s.a aVar3 = (d.b.b.s.a) field.getAnnotation(d.b.b.s.a.class);
                        String strA = aVar3 == null ? iVar.f2306c.a(field) : aVar3.value();
                        d.b.b.u.a aVar4 = new d.b.b.u.a(typeA);
                        h hVar = new h(this, strA, zA, zA2, gson, aVar4, field, d.b.b.t.r.a.containsKey(aVar4.a));
                        b bVar = (b) linkedHashMap.put(hVar.a, hVar);
                        if (bVar != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar.a);
                        }
                    }
                    i++;
                    z = false;
                    cls2 = cls2;
                    aVar2 = aVar2;
                    length = length;
                    declaredFields = declaredFields;
                    iVar = this;
                }
                Class<? super T> cls3 = cls2;
                aVar2 = new d.b.b.u.a<>(d.b.b.t.a.a(aVar2.f2330b, cls3, cls3.getGenericSuperclass()));
                cls2 = aVar2.a;
                iVar = this;
            }
        }
        return new a(qVarA, linkedHashMap, null);
    }

    public boolean a(Field field, boolean z) {
        boolean z2;
        if (!this.f2307d.a(field.getType(), z)) {
            d.b.b.t.m mVar = this.f2307d;
            if ((mVar.f2266c & field.getModifiers()) == 0 && ((mVar.f2265b == -1.0d || mVar.a((d.b.b.s.b) field.getAnnotation(d.b.b.s.b.class), (d.b.b.s.c) field.getAnnotation(d.b.b.s.c.class))) && !field.isSynthetic() && ((mVar.f2267d || !mVar.b(field.getType())) && !mVar.a(field.getType())))) {
                List<d.b.b.a> list = z ? mVar.f2268e : mVar.f;
                if (!list.isEmpty()) {
                    d.b.b.b bVar = new d.b.b.b(field);
                    Iterator<d.b.b.a> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().a(bVar)) {
                                z2 = true;
                            }
                        }
                    }
                }
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }
}
