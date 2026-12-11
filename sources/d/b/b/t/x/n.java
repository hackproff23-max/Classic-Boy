package d.b.b.t.x;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d.b.b.r {
    @Override // d.b.b.r
    public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
        Class<? super T> superclass = aVar.a;
        if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
            return null;
        }
        if (!superclass.isEnum()) {
            superclass = superclass.getSuperclass();
        }
        return new m.z(superclass);
    }
}
