package d.b.b.t;

import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.util.RuntimeHttpUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Type[] a = new Type[0];

    /* JADX INFO: renamed from: d.b.b.t.a$a, reason: collision with other inner class name */
    public static final class C0085a implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f2255b;

        public C0085a(Type type) {
            this.f2255b = a.b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && a.a(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f2255b;
        }

        public int hashCode() {
            return this.f2255b.hashCode();
        }

        public String toString() {
            return a.d(this.f2255b) + "[]";
        }
    }

    public static final class b implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f2256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Type f2257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Type[] f2258d;

        public b(Type type, Type type2, Type... typeArr) {
            int i = 0;
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                d.b.a.a.b.l.o.b(type != null || cls.getEnclosingClass() == null);
                if (type != null && cls.getEnclosingClass() == null) {
                    z = false;
                }
                d.b.a.a.b.l.o.b(z);
            }
            this.f2256b = type == null ? null : a.b(type);
            this.f2257c = a.b(type2);
            this.f2258d = (Type[]) typeArr.clone();
            while (true) {
                Type[] typeArr2 = this.f2258d;
                if (i >= typeArr2.length) {
                    return;
                }
                d.b.a.a.b.l.o.b(typeArr2[i]);
                a.a(this.f2258d[i]);
                Type[] typeArr3 = this.f2258d;
                typeArr3[i] = a.b(typeArr3[i]);
                i++;
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && a.a(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f2258d.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f2256b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f2257c;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f2258d) ^ this.f2257c.hashCode();
            Type type = this.f2256b;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((this.f2258d.length + 1) * 30);
            sb.append(a.d(this.f2257c));
            if (this.f2258d.length == 0) {
                return sb.toString();
            }
            sb.append("<");
            sb.append(a.d(this.f2258d[0]));
            for (int i = 1; i < this.f2258d.length; i++) {
                sb.append(RuntimeHttpUtils.COMMA);
                sb.append(a.d(this.f2258d[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    public static final class c implements WildcardType, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f2259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Type f2260c;

        public c(Type[] typeArr, Type[] typeArr2) {
            d.b.a.a.b.l.o.b(typeArr2.length <= 1);
            d.b.a.a.b.l.o.b(typeArr.length == 1);
            if (typeArr2.length != 1) {
                d.b.a.a.b.l.o.b(typeArr[0]);
                a.a(typeArr[0]);
                this.f2260c = null;
                this.f2259b = a.b(typeArr[0]);
                return;
            }
            d.b.a.a.b.l.o.b(typeArr2[0]);
            a.a(typeArr2[0]);
            d.b.a.a.b.l.o.b(typeArr[0] == Object.class);
            this.f2260c = a.b(typeArr2[0]);
            this.f2259b = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && a.a(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f2260c;
            return type != null ? new Type[]{type} : a.a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f2259b};
        }

        public int hashCode() {
            Type type = this.f2260c;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f2259b.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sbA;
            Type type;
            if (this.f2260c != null) {
                sbA = d.a.a.a.a.a("? super ");
                type = this.f2260c;
            } else {
                if (this.f2259b == Object.class) {
                    return "?";
                }
                sbA = d.a.a.a.a.a("? extends ");
                type = this.f2259b;
            }
            sbA.append(a.d(type));
            return sbA.toString();
        }
    }

    public static Type a(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                if (interfaces[i] == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(interfaces[i])) {
                    return a(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return a(cls.getGenericSuperclass(), (Class<?>) superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    public static Type a(Type type, Class<?> cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (true) {
            int i = 0;
            if (!(type4 instanceof TypeVariable)) {
                if (type4 instanceof Class) {
                    Class cls2 = (Class) type4;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeA = a(type, cls, (Type) componentType);
                        return componentType == typeA ? cls2 : new C0085a(typeA);
                    }
                }
                if (type4 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type4;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeA2 = a(type, cls, genericComponentType);
                    return genericComponentType == typeA2 ? genericArrayType : new C0085a(typeA2);
                }
                if (type4 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type4;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeA3 = a(type, cls, ownerType);
                    boolean z = typeA3 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i < length) {
                        Type typeA4 = a(type, cls, actualTypeArguments[i]);
                        if (typeA4 != actualTypeArguments[i]) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i] = typeA4;
                        }
                        i++;
                    }
                    return z ? new b(typeA3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z2 = type4 instanceof WildcardType;
                Type type5 = type4;
                if (z2) {
                    WildcardType wildcardType = (WildcardType) type4;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeA5 = a(type, cls, lowerBounds[0]);
                        type5 = wildcardType;
                        if (typeA5 != lowerBounds[0]) {
                            return new c(new Type[]{Object.class}, new Type[]{typeA5});
                        }
                    } else {
                        type5 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type typeA6 = a(type, cls, upperBounds[0]);
                            type5 = wildcardType;
                            if (typeA6 != upperBounds[0]) {
                                return new c(new Type[]{typeA6}, a);
                            }
                        }
                    }
                }
                return type5;
            }
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type3 = typeVariable;
            } else {
                Type typeA7 = a(type, cls, (Class<?>) cls3);
                if (typeA7 instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i >= typeParameters.length) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type3 = ((ParameterizedType) typeA7).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type3 = typeVariable;
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
    }

    public static /* synthetic */ void a(Type type) {
        d.b.a.a.b.l.o.b(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static boolean a(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return a(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C0085a(b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C0085a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static Class<?> c(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            d.b.a.a.b.l.o.b(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(c(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return c(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? Constants.NULL_VERSION_ID : type.getClass().getName()));
    }

    public static String d(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
