package d.b.b.u;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {
    public final Class<? super T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f2330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2331c;

    public a() {
        Type genericSuperclass = a.class.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeB = d.b.b.t.a.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f2330b = typeB;
        this.a = (Class<? super T>) d.b.b.t.a.c(typeB);
        this.f2331c = this.f2330b.hashCode();
    }

    public a(Type type) {
        if (type == null) {
            throw null;
        }
        Type typeB = d.b.b.t.a.b(type);
        this.f2330b = typeB;
        this.a = (Class<? super T>) d.b.b.t.a.c(typeB);
        this.f2331c = this.f2330b.hashCode();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && d.b.b.t.a.a(this.f2330b, ((a) obj).f2330b);
    }

    public final int hashCode() {
        return this.f2331c;
    }

    public final String toString() {
        return d.b.b.t.a.d(this.f2330b);
    }
}
