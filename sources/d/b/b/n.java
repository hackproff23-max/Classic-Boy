package d.b.b;

import com.google.gson.JsonElement;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class n extends JsonElement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f2251b = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    public Object a;

    public n(Boolean bool) {
        a(bool);
    }

    public n(Number number) {
        a(number);
    }

    public n(String str) {
        a(str);
    }

    public static boolean a(n nVar) {
        Object obj = nVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.JsonElement
    public String a() {
        Object obj = this.a;
        if (obj instanceof Number) {
            return c().toString();
        }
        return obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    public void a(Object obj) {
        boolean z;
        boolean z2;
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            if (!(obj instanceof Number)) {
                if (!(obj instanceof String)) {
                    Class<?> cls = obj.getClass();
                    Class<?>[] clsArr = f2251b;
                    int length = clsArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z2 = false;
                            break;
                        } else {
                            if (clsArr[i].isAssignableFrom(cls)) {
                                z2 = true;
                                break;
                            }
                            i++;
                        }
                    }
                } else {
                    z2 = true;
                    break;
                }
                z = z2;
            }
            d.b.a.a.b.l.o.b(z);
        }
        this.a = obj;
    }

    public boolean b() {
        Object obj = this.a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(a());
    }

    public Number c() {
        Object obj = this.a;
        return obj instanceof String ? new d.b.b.t.o((String) this.a) : (Number) obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.a == null) {
            return nVar.a == null;
        }
        if (a(this) && a(nVar)) {
            return c().longValue() == nVar.c().longValue();
        }
        if (!(this.a instanceof Number) || !(nVar.a instanceof Number)) {
            return this.a.equals(nVar.a);
        }
        double dDoubleValue = c().doubleValue();
        double dDoubleValue2 = nVar.c().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (a(this)) {
            jDoubleToLongBits = c().longValue();
        } else {
            Object obj = this.a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(c().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }
}
