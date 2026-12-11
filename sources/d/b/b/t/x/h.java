package d.b.b.t.x;

import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
public class h extends i.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.b.b.q<?> f2303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Gson f2304e;
    public final /* synthetic */ d.b.b.u.a f;
    public final /* synthetic */ Field g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, String str, boolean z, boolean z2, Gson gson, d.b.b.u.a aVar, Field field, boolean z3) {
        super(str, z, z2);
        this.f2304e = gson;
        this.f = aVar;
        this.g = field;
        this.h = z3;
        this.f2303d = this.f2304e.a(this.f);
    }

    @Override // d.b.b.t.x.i.b
    public void a(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
        Object obj2 = this.g.get(obj);
        Gson gson = this.f2304e;
        d.b.b.q<?> qVar = this.f2303d;
        Type type = this.f.f2330b;
        Type type2 = (obj2 == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : obj2.getClass();
        if (type2 != type) {
            d.b.b.q<?> qVarA = gson.a(new d.b.b.u.a(type2));
            if (!(qVarA instanceof i.a) || (qVar instanceof i.a)) {
                qVar = qVarA;
            }
        }
        qVar.a(jsonWriter, obj2);
    }
}
