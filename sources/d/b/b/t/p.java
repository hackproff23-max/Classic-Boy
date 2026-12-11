package d.b.b.t;

import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> i = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Comparator<? super K> f2274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e<K, V> f2275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2277e;
    public final e<K, V> f;
    public p<K, V>.b g;
    public p<K, V>.c h;

    public static class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public class b extends AbstractSet<Map.Entry<K, V>> {

        public class a extends p<K, V>.d<Map.Entry<K, V>> {
            public a(b bVar) {
                super(null);
            }

            @Override // java.util.Iterator
            public Object next() {
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            p.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && p.this.a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarA;
            if (!(obj instanceof Map.Entry) || (eVarA = p.this.a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            p.this.b(eVarA, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p.this.f2276d;
        }
    }

    public class c extends AbstractSet<K> {

        public class a extends p<K, V>.d<K> {
            public a(c cVar) {
                super(null);
            }

            @Override // java.util.Iterator
            public K next() {
                return a().g;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            p.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return p.this.a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            p pVar = p.this;
            e<K, V> eVarA = pVar.a(obj);
            if (eVarA != null) {
                pVar.b(eVarA, true);
            }
            return eVarA != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p.this.f2276d;
        }
    }

    public abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e<K, V> f2280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f2281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2282d;

        public /* synthetic */ d(a aVar) {
            p pVar = p.this;
            this.f2280b = pVar.f.f2287e;
            this.f2281c = null;
            this.f2282d = pVar.f2277e;
        }

        public final e<K, V> a() {
            e<K, V> eVar = this.f2280b;
            p pVar = p.this;
            if (eVar == pVar.f) {
                throw new NoSuchElementException();
            }
            if (pVar.f2277e != this.f2282d) {
                throw new ConcurrentModificationException();
            }
            this.f2280b = eVar.f2287e;
            this.f2281c = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2280b != p.this.f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f2281c;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            p.this.b(eVar, true);
            this.f2281c = null;
            this.f2282d = p.this.f2277e;
        }
    }

    public static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e<K, V> f2284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f2285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e<K, V> f2286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e<K, V> f2287e;
        public e<K, V> f;
        public final K g;
        public V h;
        public int i;

        public e() {
            this.g = null;
            this.f = this;
            this.f2287e = this;
        }

        public e(e<K, V> eVar, K k, e<K, V> eVar2, e<K, V> eVar3) {
            this.f2284b = eVar;
            this.g = k;
            this.i = 1;
            this.f2287e = eVar2;
            this.f = eVar3;
            eVar3.f2287e = this;
            eVar2.f = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.g;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.h;
            Object value = entry.getValue();
            if (v == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.g;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.h;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.h;
            this.h = v;
            return v2;
        }

        public String toString() {
            return this.g + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + this.h;
        }
    }

    public p() {
        Comparator<Comparable> comparator = i;
        this.f2276d = 0;
        this.f2277e = 0;
        this.f = new e<>();
        this.f2274b = comparator == null ? i : comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e<K, V> a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public e<K, V> a(K k, boolean z) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f2274b;
        e<K, V> eVar2 = this.f2275c;
        if (eVar2 != null) {
            Comparable comparable = comparator == i ? (Comparable) k : null;
            while (true) {
                K k2 = eVar2.g;
                iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator.compare(k, k2);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f2285c : eVar2.f2286d;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.f;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.f);
            if (iCompareTo < 0) {
                eVar2.f2285c = eVar;
            } else {
                eVar2.f2286d = eVar;
            }
            a((e) eVar2, true);
        } else {
            if (comparator == i && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k, eVar4, eVar4.f);
            this.f2275c = eVar;
        }
        this.f2276d++;
        this.f2277e++;
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public e<K, V> a(Map.Entry<?, ?> entry) {
        boolean z;
        e<K, V> eVarA = a(entry.getKey());
        if (eVarA != null) {
            V v = eVarA.h;
            Object value = entry.getValue();
            z = v == value || (v != null && v.equals(value));
        }
        if (z) {
            return eVarA;
        }
        return null;
    }

    public final void a(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2285c;
        e<K, V> eVar3 = eVar.f2286d;
        e<K, V> eVar4 = eVar3.f2285c;
        e<K, V> eVar5 = eVar3.f2286d;
        eVar.f2286d = eVar4;
        if (eVar4 != null) {
            eVar4.f2284b = eVar;
        }
        a(eVar, eVar3);
        eVar3.f2285c = eVar;
        eVar.f2284b = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.i : 0, eVar4 != null ? eVar4.i : 0) + 1;
        eVar.i = iMax;
        eVar3.i = Math.max(iMax, eVar5 != null ? eVar5.i : 0) + 1;
    }

    public final void a(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f2284b;
        eVar.f2284b = null;
        if (eVar2 != null) {
            eVar2.f2284b = eVar3;
        }
        if (eVar3 == null) {
            this.f2275c = eVar2;
        } else if (eVar3.f2285c == eVar) {
            eVar3.f2285c = eVar2;
        } else {
            eVar3.f2286d = eVar2;
        }
    }

    public final void a(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f2285c;
            e<K, V> eVar3 = eVar.f2286d;
            int i2 = eVar2 != null ? eVar2.i : 0;
            int i3 = eVar3 != null ? eVar3.i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                e<K, V> eVar4 = eVar3.f2285c;
                e<K, V> eVar5 = eVar3.f2286d;
                int i5 = (eVar4 != null ? eVar4.i : 0) - (eVar5 != null ? eVar5.i : 0);
                if (i5 != -1 && (i5 != 0 || z)) {
                    b(eVar3);
                }
                a((e) eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                e<K, V> eVar6 = eVar2.f2285c;
                e<K, V> eVar7 = eVar2.f2286d;
                int i6 = (eVar6 != null ? eVar6.i : 0) - (eVar7 != null ? eVar7.i : 0);
                if (i6 != 1 && (i6 != 0 || z)) {
                    a((e) eVar2);
                }
                b(eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f2284b;
        }
    }

    public final void b(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2285c;
        e<K, V> eVar3 = eVar.f2286d;
        e<K, V> eVar4 = eVar2.f2285c;
        e<K, V> eVar5 = eVar2.f2286d;
        eVar.f2285c = eVar5;
        if (eVar5 != null) {
            eVar5.f2284b = eVar;
        }
        a(eVar, eVar2);
        eVar2.f2286d = eVar;
        eVar.f2284b = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.i : 0, eVar5 != null ? eVar5.i : 0) + 1;
        eVar.i = iMax;
        eVar2.i = Math.max(iMax, eVar4 != null ? eVar4.i : 0) + 1;
    }

    public void b(e<K, V> eVar, boolean z) {
        e<K, V> eVar2;
        e<K, V> eVar3;
        int i2;
        if (z) {
            e<K, V> eVar4 = eVar.f;
            eVar4.f2287e = eVar.f2287e;
            eVar.f2287e.f = eVar4;
        }
        e<K, V> eVar5 = eVar.f2285c;
        e<K, V> eVar6 = eVar.f2286d;
        e<K, V> eVar7 = eVar.f2284b;
        int i3 = 0;
        if (eVar5 == null || eVar6 == null) {
            if (eVar5 != null) {
                a(eVar, eVar5);
                eVar.f2285c = null;
            } else if (eVar6 != null) {
                a(eVar, eVar6);
                eVar.f2286d = null;
            } else {
                a(eVar, (e) null);
            }
            a((e) eVar7, false);
            this.f2276d--;
            this.f2277e++;
            return;
        }
        if (eVar5.i > eVar6.i) {
            do {
                eVar3 = eVar5;
                eVar5 = eVar5.f2286d;
            } while (eVar5 != null);
        } else {
            do {
                eVar2 = eVar6;
                eVar6 = eVar6.f2285c;
            } while (eVar6 != null);
            eVar3 = eVar2;
        }
        b(eVar3, false);
        e<K, V> eVar8 = eVar.f2285c;
        if (eVar8 != null) {
            i2 = eVar8.i;
            eVar3.f2285c = eVar8;
            eVar8.f2284b = eVar3;
            eVar.f2285c = null;
        } else {
            i2 = 0;
        }
        e<K, V> eVar9 = eVar.f2286d;
        if (eVar9 != null) {
            i3 = eVar9.i;
            eVar3.f2286d = eVar9;
            eVar9.f2284b = eVar3;
            eVar.f2286d = null;
        }
        eVar3.i = Math.max(i2, i3) + 1;
        a(eVar, eVar3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f2275c = null;
        this.f2276d = 0;
        this.f2277e++;
        e<K, V> eVar = this.f;
        eVar.f = eVar;
        eVar.f2287e = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        p<K, V>.b bVar = this.g;
        if (bVar != null) {
            return bVar;
        }
        p<K, V>.b bVar2 = new b();
        this.g = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarA = a(obj);
        if (eVarA != null) {
            return eVarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        p<K, V>.c cVar = this.h;
        if (cVar != null) {
            return cVar;
        }
        p<K, V>.c cVar2 = new c();
        this.h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarA = a((Object) k, true);
        V v2 = eVarA.h;
        eVarA.h = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarA = a(obj);
        if (eVarA != null) {
            b(eVarA, true);
        }
        if (eVarA != null) {
            return eVarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f2276d;
    }
}
