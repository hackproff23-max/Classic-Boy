package d.b.b.t;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class f<T> implements q<T> {
    public final /* synthetic */ Constructor a;

    public f(e eVar, Constructor constructor) {
        this.a = constructor;
    }

    @Override // d.b.b.t.q
    public T a() {
        try {
            return (T) this.a.newInstance(null);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (InstantiationException e3) {
            StringBuilder sbA = d.a.a.a.a.a("Failed to invoke ");
            sbA.append(this.a);
            sbA.append(" with no args");
            throw new RuntimeException(sbA.toString(), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sbA2 = d.a.a.a.a.a("Failed to invoke ");
            sbA2.append(this.a);
            sbA2.append(" with no args");
            throw new RuntimeException(sbA2.toString(), e4.getTargetException());
        }
    }
}
