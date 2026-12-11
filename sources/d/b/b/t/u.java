package d.b.b.t;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class u extends w {
    public final /* synthetic */ Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2289b;

    public u(Method method, int i) {
        this.a = method;
        this.f2289b = i;
    }

    @Override // d.b.b.t.w
    public <T> T a(Class<T> cls) {
        return (T) this.a.invoke(null, cls, Integer.valueOf(this.f2289b));
    }
}
