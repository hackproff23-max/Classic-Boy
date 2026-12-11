package c.n;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f1317c = new a();
    public final Map<Class<?>, C0038a> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Boolean> f1318b = new HashMap();

    /* JADX INFO: renamed from: c.n.a$a, reason: collision with other inner class name */
    public static class C0038a {
        public final Map<f.a, List<b>> a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<b, f.a> f1319b;

        public C0038a(Map<b, f.a> map) {
            this.f1319b = map;
            for (Map.Entry<b, f.a> entry : map.entrySet()) {
                f.a value = entry.getValue();
                List<b> arrayList = this.a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void a(List<b> list, j jVar, f.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = list.get(size);
                    if (bVar == null) {
                        throw null;
                    }
                    try {
                        int i = bVar.a;
                        if (i == 0) {
                            bVar.f1320b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            bVar.f1320b.invoke(obj, jVar);
                        } else if (i == 2) {
                            bVar.f1320b.invoke(obj, jVar, aVar);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new RuntimeException(e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to call observer method", e3.getCause());
                    }
                }
            }
        }
    }

    public static class b {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f1320b;

        public b(int i, Method method) {
            this.a = i;
            this.f1320b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.f1320b.getName().equals(bVar.f1320b.getName());
        }

        public int hashCode() {
            return this.f1320b.getName().hashCode() + (this.a * 31);
        }
    }

    public C0038a a(Class<?> cls) {
        C0038a c0038a = this.a.get(cls);
        return c0038a != null ? c0038a : a(cls, null);
    }

    public final C0038a a(Class<?> cls, Method[] methodArr) {
        int i;
        C0038a c0038aA;
        Class<?> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0038aA = a(superclass)) != null) {
            map.putAll(c0038aA.f1319b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, f.a> entry : a(cls2).f1319b.entrySet()) {
                a(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            q qVar = (q) method.getAnnotation(q.class);
            if (qVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(j.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                f.a aVarValue = qVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(f.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != f.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                a(map, new b(i, method), aVarValue, cls);
                z = true;
            }
        }
        C0038a c0038a = new C0038a(map);
        this.a.put(cls, c0038a);
        this.f1318b.put(cls, Boolean.valueOf(z));
        return c0038a;
    }

    public final void a(Map<b, f.a> map, b bVar, f.a aVar, Class<?> cls) {
        f.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        Method method = bVar.f1320b;
        StringBuilder sbA = d.a.a.a.a.a("Method ");
        sbA.append(method.getName());
        sbA.append(" in ");
        sbA.append(cls.getName());
        sbA.append(" already declared with different @OnLifecycleEvent value: previous value ");
        sbA.append(aVar2);
        sbA.append(", new value ");
        sbA.append(aVar);
        throw new IllegalArgumentException(sbA.toString());
    }
}
