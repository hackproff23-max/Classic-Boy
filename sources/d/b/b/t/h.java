package d.b.b.t;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class h<T> implements q<T> {
    public final /* synthetic */ Type a;

    public h(e eVar, Type type) {
        this.a = type;
    }

    @Override // d.b.b.t.q
    public T a() {
        Type type = this.a;
        if (!(type instanceof ParameterizedType)) {
            StringBuilder sbA = d.a.a.a.a.a("Invalid EnumSet type: ");
            sbA.append(this.a.toString());
            throw new d.b.b.j(sbA.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return (T) EnumSet.noneOf((Class) type2);
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Invalid EnumSet type: ");
        sbA2.append(this.a.toString());
        throw new d.b.b.j(sbA2.toString());
    }
}
