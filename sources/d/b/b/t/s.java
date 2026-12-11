package d.b.b.t;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class s extends w {
    public final /* synthetic */ Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2288b;

    public s(Method method, Object obj) {
        this.a = method;
        this.f2288b = obj;
    }

    @Override // d.b.b.t.w
    public <T> T a(Class<T> cls) {
        return (T) this.a.invoke(this.f2288b, cls);
    }
}
