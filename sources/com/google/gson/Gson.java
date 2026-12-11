package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import d.b.b.c;
import d.b.b.f;
import d.b.b.p;
import d.b.b.q;
import d.b.b.r;
import d.b.b.t.e;
import d.b.b.t.m;
import d.b.b.t.x.b;
import d.b.b.t.x.g;
import d.b.b.t.x.i;
import d.b.b.t.x.j;
import d.b.b.t.x.k;
import d.b.b.t.x.o;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Gson {
    public final ThreadLocal<Map<d.b.b.u.a<?>, a<?>>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<d.b.b.u.a<?>, q<?>> f1669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<r> f1670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f1671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1672e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public static class a<T> extends q<T> {
        public q<T> a;

        @Override // d.b.b.q
        public T a(JsonReader jsonReader) {
            q<T> qVar = this.a;
            if (qVar != null) {
                return qVar.a(jsonReader);
            }
            throw new IllegalStateException();
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, T t) {
            q<T> qVar = this.a;
            if (qVar == null) {
                throw new IllegalStateException();
            }
            qVar.a(jsonWriter, t);
        }
    }

    public Gson() {
        m mVar = m.g;
        c cVar = c.f2246b;
        Map mapEmptyMap = Collections.emptyMap();
        p pVar = p.f2252b;
        List listEmptyList = Collections.emptyList();
        this.a = new ThreadLocal<>();
        this.f1669b = Collections.synchronizedMap(new HashMap());
        this.f1671d = new e(mapEmptyMap);
        this.f1672e = false;
        this.g = false;
        this.f = true;
        this.h = false;
        ArrayList arrayList = new ArrayList();
        arrayList.add(d.b.b.t.x.m.Q);
        arrayList.add(g.f2302b);
        arrayList.add(mVar);
        arrayList.addAll(listEmptyList);
        arrayList.add(d.b.b.t.x.m.x);
        arrayList.add(d.b.b.t.x.m.m);
        arrayList.add(d.b.b.t.x.m.g);
        arrayList.add(d.b.b.t.x.m.i);
        arrayList.add(d.b.b.t.x.m.k);
        arrayList.add(new d.b.b.t.x.p(Long.TYPE, Long.class, pVar == p.f2252b ? d.b.b.t.x.m.n : new d.b.b.g(this)));
        arrayList.add(new d.b.b.t.x.p(Double.TYPE, Double.class, new d.b.b.e(this)));
        arrayList.add(new d.b.b.t.x.p(Float.TYPE, Float.class, new f(this)));
        arrayList.add(d.b.b.t.x.m.r);
        arrayList.add(d.b.b.t.x.m.t);
        arrayList.add(d.b.b.t.x.m.z);
        arrayList.add(d.b.b.t.x.m.B);
        arrayList.add(new o(BigDecimal.class, d.b.b.t.x.m.v));
        arrayList.add(new o(BigInteger.class, d.b.b.t.x.m.w));
        arrayList.add(d.b.b.t.x.m.D);
        arrayList.add(d.b.b.t.x.m.F);
        arrayList.add(d.b.b.t.x.m.J);
        arrayList.add(d.b.b.t.x.m.O);
        arrayList.add(d.b.b.t.x.m.H);
        arrayList.add(d.b.b.t.x.m.f2317d);
        arrayList.add(d.b.b.t.x.c.f2294d);
        arrayList.add(d.b.b.t.x.m.M);
        arrayList.add(k.f2312b);
        arrayList.add(j.f2311b);
        arrayList.add(d.b.b.t.x.m.K);
        arrayList.add(d.b.b.t.x.a.f2290c);
        arrayList.add(d.b.b.t.x.m.R);
        arrayList.add(d.b.b.t.x.m.f2315b);
        arrayList.add(new b(this.f1671d));
        arrayList.add(new d.b.b.t.x.f(this.f1671d, false));
        arrayList.add(new i(this.f1671d, cVar, mVar));
        this.f1670c = Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ void a(Gson gson, double d2) {
        if (gson == null) {
            throw null;
        }
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final JsonWriter a(Writer writer) throws IOException {
        if (this.g) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.h) {
            jsonWriter.f1684e = "  ";
            jsonWriter.f = ": ";
        }
        jsonWriter.j = this.f1672e;
        return jsonWriter;
    }

    public <T> q<T> a(d.b.b.u.a<T> aVar) {
        q<T> qVar = (q) this.f1669b.get(aVar);
        if (qVar != null) {
            return qVar;
        }
        Map<d.b.b.u.a<?>, a<?>> map = this.a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.a.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<r> it = this.f1670c.iterator();
            while (it.hasNext()) {
                q<T> qVarA = it.next().a(this, aVar);
                if (qVarA != null) {
                    if (aVar3.a != null) {
                        throw new AssertionError();
                    }
                    aVar3.a = qVarA;
                    this.f1669b.put(aVar, qVarA);
                    map.remove(aVar);
                    if (z) {
                        this.a.remove();
                    }
                    return qVarA;
                }
            }
            throw new IllegalArgumentException("GSON cannot handle " + aVar);
        } catch (Throwable th) {
            map.remove(aVar);
            if (z) {
                this.a.remove();
            }
            throw th;
        }
    }

    public String a(Object obj) {
        if (obj == null) {
            JsonElement jsonElement = d.b.b.k.a;
            StringWriter stringWriter = new StringWriter();
            try {
                a(jsonElement, a((Writer) stringWriter));
                return stringWriter.toString();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        Type type = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            a(obj, type, a((Writer) stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e3) {
            throw new d.b.b.j(e3);
        }
    }

    public void a(JsonElement jsonElement, JsonWriter jsonWriter) {
        boolean z = jsonWriter.g;
        jsonWriter.g = true;
        boolean z2 = jsonWriter.h;
        jsonWriter.h = this.f;
        boolean z3 = jsonWriter.j;
        jsonWriter.j = this.f1672e;
        try {
            try {
                d.b.b.t.x.m.P.a(jsonWriter, jsonElement);
                jsonWriter.g = z;
                jsonWriter.h = z2;
                jsonWriter.j = z3;
            } catch (IOException e2) {
                throw new d.b.b.j(e2);
            }
        } catch (Throwable th) {
            jsonWriter.g = z;
            jsonWriter.h = z2;
            jsonWriter.j = z3;
            throw th;
        }
    }

    public void a(Object obj, Type type, JsonWriter jsonWriter) {
        q qVarA = a(new d.b.b.u.a(type));
        boolean z = jsonWriter.g;
        jsonWriter.g = true;
        boolean z2 = jsonWriter.h;
        jsonWriter.h = this.f;
        boolean z3 = jsonWriter.j;
        jsonWriter.j = this.f1672e;
        try {
            try {
                qVarA.a(jsonWriter, obj);
                jsonWriter.g = z;
                jsonWriter.h = z2;
                jsonWriter.j = z3;
            } catch (IOException e2) {
                throw new d.b.b.j(e2);
            }
        } catch (Throwable th) {
            jsonWriter.g = z;
            jsonWriter.h = z2;
            jsonWriter.j = z3;
            throw th;
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f1672e + "factories:" + this.f1670c + ",instanceCreators:" + this.f1671d + "}";
    }
}
