package d.b.b.t;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements d.b.b.r, Cloneable {
    public static final m g = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f2265b = -1.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2266c = 136;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2267d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<d.b.b.a> f2268e = Collections.emptyList();
    public List<d.b.b.a> f = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends d.b.b.q<T> {
        public d.b.b.q<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f2269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f2270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Gson f2271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d.b.b.u.a f2272e;

        public a(boolean z, boolean z2, Gson gson, d.b.b.u.a aVar) {
            this.f2269b = z;
            this.f2270c = z2;
            this.f2271d = gson;
            this.f2272e = aVar;
        }

        public final d.b.b.q<T> a() {
            d.b.b.q<T> qVar = this.a;
            if (qVar != null) {
                return qVar;
            }
            Gson gson = this.f2271d;
            m mVar = m.this;
            d.b.b.u.a<T> aVar = this.f2272e;
            boolean z = false;
            for (d.b.b.r rVar : gson.f1670c) {
                if (z) {
                    d.b.b.q<T> qVarA = rVar.a(gson, aVar);
                    if (qVarA != null) {
                        this.a = qVarA;
                        return qVarA;
                    }
                } else if (rVar == mVar) {
                    z = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + aVar);
        }

        @Override // d.b.b.q
        public T a(JsonReader jsonReader) throws IOException {
            if (!this.f2269b) {
                return a().a(jsonReader);
            }
            jsonReader.t();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, T t) throws IOException {
            if (this.f2270c) {
                jsonWriter.f();
            } else {
                a().a(jsonWriter, t);
            }
        }
    }

    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Class<? super T> cls = aVar.a;
        boolean zA = a((Class<?>) cls, true);
        boolean zA2 = a((Class<?>) cls, false);
        if (zA || zA2) {
            return new a(zA2, zA, gson, aVar);
        }
        return null;
    }

    public final boolean a(d.b.b.s.b bVar, d.b.b.s.c cVar) {
        if (bVar == null || bVar.value() <= this.f2265b) {
            return cVar == null || (cVar.value() > this.f2265b ? 1 : (cVar.value() == this.f2265b ? 0 : -1)) > 0;
        }
        return false;
    }

    public final boolean a(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public boolean a(Class<?> cls, boolean z) {
        if (this.f2265b != -1.0d && !a((d.b.b.s.b) cls.getAnnotation(d.b.b.s.b.class), (d.b.b.s.c) cls.getAnnotation(d.b.b.s.c.class))) {
            return true;
        }
        if ((!this.f2267d && b(cls)) || a(cls)) {
            return true;
        }
        Iterator<d.b.b.a> it = (z ? this.f2268e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(Class<?> cls) {
        if (cls.isMemberClass()) {
            if (!((cls.getModifiers() & 8) != 0)) {
                return true;
            }
        }
        return false;
    }

    public Object clone() {
        try {
            return (m) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
