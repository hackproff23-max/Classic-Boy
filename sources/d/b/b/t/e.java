package d.b.b.t;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final Map<Type, d.b.b.h<?>> a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements q<T> {
        public final /* synthetic */ d.b.b.h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Type f2263b;

        public a(e eVar, d.b.b.h hVar, Type type) {
            this.a = hVar;
            this.f2263b = type;
        }

        @Override // d.b.b.t.q
        public T a() {
            return (T) this.a.a(this.f2263b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements q<T> {
        public final /* synthetic */ d.b.b.h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Type f2264b;

        public b(e eVar, d.b.b.h hVar, Type type) {
            this.a = hVar;
            this.f2264b = type;
        }

        @Override // d.b.b.t.q
        public T a() {
            return (T) this.a.a(this.f2264b);
        }
    }

    public e(Map<Type, d.b.b.h<?>> map) {
        this.a = map;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    public <T> q<T> a(d.b.b.u.a<T> aVar) {
        f fVar;
        Type type = aVar.f2330b;
        Class<? super T> cls = aVar.a;
        d.b.b.h<?> hVar = this.a.get(type);
        if (hVar != null) {
            return new a(this, hVar, type);
        }
        d.b.b.h<?> hVar2 = this.a.get(cls);
        if (hVar2 != null) {
            return new b(this, hVar2, type);
        }
        q<T> cVar = null;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            fVar = new f(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            fVar = null;
        }
        if (fVar != null) {
            return fVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                cVar = new g<>(this);
            } else if (EnumSet.class.isAssignableFrom(cls)) {
                cVar = new h<>(this, type);
            } else if (Set.class.isAssignableFrom(cls)) {
                cVar = new i<>(this);
            } else {
                cVar = Queue.class.isAssignableFrom(cls) ? new j<>(this) : new k<>(this);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (SortedMap.class.isAssignableFrom(cls)) {
                cVar = new l<>(this);
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 == null) {
                    throw null;
                }
                Type typeB = d.b.b.t.a.b(type2);
                Class<?> clsC = d.b.b.t.a.c(typeB);
                typeB.hashCode();
                if (String.class.isAssignableFrom(clsC)) {
                    cVar = new c<>(this);
                } else {
                    cVar = new d.b.b.t.b<>(this);
                }
            } else {
                cVar = new c<>(this);
            }
        }
        return cVar != null ? cVar : new d(this, cls, type);
    }

    public String toString() {
        return this.a.toString();
    }
}
