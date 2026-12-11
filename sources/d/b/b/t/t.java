package d.b.b.t;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class t extends w {
    public final /* synthetic */ Method a;

    public t(Method method) {
        this.a = method;
    }

    @Override // d.b.b.t.w
    public <T> T a(Class<T> cls) {
        return (T) this.a.invoke(null, cls, Object.class);
    }
}
