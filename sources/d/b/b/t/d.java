package d.b.b.t;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class d<T> implements q<T> {
    public final w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Type f2262c;

    public d(e eVar, Class cls, Type type) {
        w vVar;
        this.f2261b = cls;
        this.f2262c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            vVar = new s(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    vVar = new t(declaredMethod);
                } catch (Exception unused2) {
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod2.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                    Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod3.setAccessible(true);
                    vVar = new u(declaredMethod3, iIntValue);
                }
            } catch (Exception unused3) {
                vVar = new v();
            }
        }
        this.a = vVar;
    }

    @Override // d.b.b.t.q
    public T a() {
        try {
            return (T) this.a.a(this.f2261b);
        } catch (Exception e2) {
            StringBuilder sbA = d.a.a.a.a.a("Unable to invoke no-args constructor for ");
            sbA.append(this.f2262c);
            sbA.append(". ");
            sbA.append("Register an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(sbA.toString(), e2);
        }
    }
}
