package c.x;

import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final c.e.a<String, Method> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.e.a<String, Method> f1561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.e.a<String, Class> f1562c;

    public a(c.e.a<String, Method> aVar, c.e.a<String, Method> aVar2, c.e.a<String, Class> aVar3) {
        this.a = aVar;
        this.f1561b = aVar2;
        this.f1562c = aVar3;
    }

    public int a(int i, int i2) {
        return !a(i2) ? i : ((b) this).f1564e.readInt();
    }

    public <T extends Parcelable> T a(T t, int i) {
        return !a(i) ? t : (T) ((b) this).f1564e.readParcelable(b.class.getClassLoader());
    }

    public CharSequence a(CharSequence charSequence, int i) {
        return !a(i) ? charSequence : (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) this).f1564e);
    }

    public final Class a(Class<? extends c> cls) throws ClassNotFoundException {
        Class orDefault = this.f1562c.getOrDefault(cls.getName(), null);
        if (orDefault != null) {
            return orDefault;
        }
        Class<?> cls2 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f1562c.put(cls.getName(), cls2);
        return cls2;
    }

    public final Method a(String str) throws NoSuchMethodException {
        Method orDefault = this.a.getOrDefault(str, null);
        if (orDefault != null) {
            return orDefault;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
        this.a.put(str, declaredMethod);
        return declaredMethod;
    }

    public abstract void a();

    /* JADX WARN: Multi-variable type inference failed */
    public void a(c cVar) {
        if (cVar == null) {
            ((b) this).f1564e.writeString(null);
            return;
        }
        try {
            ((b) this).f1564e.writeString(a((Class<? extends c>) cVar.getClass()).getName());
            a aVarB = b();
            try {
                b(cVar.getClass()).invoke(null, cVar, aVarB);
                aVarB.a();
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
            } catch (InvocationTargetException e5) {
                if (!(e5.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
                }
                throw ((RuntimeException) e5.getCause());
            }
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(cVar.getClass().getSimpleName() + " does not have a Parcelizer", e6);
        }
    }

    public abstract boolean a(int i);

    public boolean a(boolean z, int i) {
        if (a(i)) {
            return ((b) this).f1564e.readInt() != 0;
        }
        return z;
    }

    public abstract a b();

    /* JADX WARN: Multi-variable type inference failed */
    public final Method b(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method orDefault = this.f1561b.getOrDefault(cls.getName(), null);
        if (orDefault != null) {
            return orDefault;
        }
        Class clsA = a((Class<? extends c>) cls);
        System.currentTimeMillis();
        Method declaredMethod = clsA.getDeclaredMethod("write", cls, a.class);
        this.f1561b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract void b(int i);

    public void b(int i, int i2) {
        b(i2);
        ((b) this).f1564e.writeInt(i);
    }

    public void b(Parcelable parcelable, int i) {
        b(i);
        ((b) this).f1564e.writeParcelable(parcelable, 0);
    }

    public <T extends c> T c() {
        String string = ((b) this).f1564e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (T) a(string).invoke(null, b());
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
        } catch (InvocationTargetException e5) {
            if (e5.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e5.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
        }
    }
}
