package c.c.a.b;

import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import com.amazonaws.util.RuntimeHttpUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c<K, V> f793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakHashMap<f<K, V>, Boolean> f794d = new WeakHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f795e = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // c.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f799e;
        }

        @Override // c.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f798d;
        }
    }

    /* JADX INFO: renamed from: c.c.a.b.b$b, reason: collision with other inner class name */
    public static class C0017b<K, V> extends e<K, V> {
        public C0017b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // c.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f798d;
        }

        @Override // c.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f799e;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c<K, V> f799e;

        public c(K k, V v) {
            this.f796b = k;
            this.f797c = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f796b.equals(cVar.f796b) && this.f797c.equals(cVar.f797c);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f796b;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f797c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f796b.hashCode() ^ this.f797c.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f796b + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + this.f797c;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f801c = true;

        public d() {
        }

        @Override // c.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f800b;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f799e;
                this.f800b = cVar3;
                this.f801c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f801c) {
                return b.this.f792b != null;
            }
            c<K, V> cVar = this.f800b;
            return (cVar == null || cVar.f798d == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar;
            if (this.f801c) {
                this.f801c = false;
                cVar = b.this.f792b;
            } else {
                c<K, V> cVar2 = this.f800b;
                cVar = cVar2 != null ? cVar2.f798d : null;
            }
            this.f800b = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f804c;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f803b = cVar2;
            this.f804c = cVar;
        }

        @Override // c.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f803b == cVar && cVar == this.f804c) {
                this.f804c = null;
                this.f803b = null;
            }
            c<K, V> cVar2 = this.f803b;
            if (cVar2 == cVar) {
                this.f803b = b(cVar2);
            }
            c<K, V> cVar3 = this.f804c;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f803b;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.f804c = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f804c != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.f804c;
            c<K, V> cVar2 = this.f803b;
            this.f804c = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k) {
        c<K, V> cVar = this.f792b;
        while (cVar != null && !cVar.f796b.equals(k)) {
            cVar = cVar.f798d;
        }
        return cVar;
    }

    public c<K, V> a(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.f795e++;
        c<K, V> cVar2 = this.f793c;
        if (cVar2 == null) {
            this.f792b = cVar;
        } else {
            cVar2.f798d = cVar;
            cVar.f799e = cVar2;
        }
        this.f793c = cVar;
        return cVar;
    }

    public b<K, V>.d a() {
        b<K, V>.d dVar = new d();
        this.f794d.put(dVar, false);
        return dVar;
    }

    public V b(K k, V v) {
        c<K, V> cVarA = a(k);
        if (cVarA != null) {
            return cVarA.f797c;
        }
        a(k, v);
        return null;
    }

    public boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f795e != bVar.f795e) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f792b, this.f793c);
        this.f794d.put(aVar, false);
        return aVar;
    }

    public V remove(K k) {
        c<K, V> cVarA = a(k);
        if (cVarA == null) {
            return null;
        }
        this.f795e--;
        if (!this.f794d.isEmpty()) {
            Iterator<f<K, V>> it = this.f794d.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f799e;
        if (cVar != null) {
            cVar.f798d = cVarA.f798d;
        } else {
            this.f792b = cVarA.f798d;
        }
        c<K, V> cVar2 = cVarA.f798d;
        if (cVar2 != null) {
            cVar2.f799e = cVarA.f799e;
        } else {
            this.f793c = cVarA.f799e;
        }
        cVarA.f798d = null;
        cVarA.f799e = null;
        return cVarA.f797c;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sbA.append("]");
                return sbA.toString();
            }
            sbA.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sbA.append(RuntimeHttpUtils.COMMA);
            }
        }
    }
}
