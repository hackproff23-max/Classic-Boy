package c.e;

import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class i<K, V> {
    public i<K, V>.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i<K, V>.c f838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i<K, V>.e f839c;

    public final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f843e = false;

        public a(int i) {
            this.f840b = i;
            this.f841c = i.this.c();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f842d < this.f841c;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) i.this.a(this.f842d, this.f840b);
            this.f842d++;
            this.f843e = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f843e) {
                throw new IllegalStateException();
            }
            int i = this.f842d - 1;
            this.f842d = i;
            this.f841c--;
            this.f843e = false;
            i.this.a(i);
        }
    }

    public final class b implements Set<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int iC = i.this.c();
            for (Map.Entry<K, V> entry : collection) {
                i.this.a(entry.getKey(), entry.getValue());
            }
            return iC != i.this.c();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            i.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iA = i.this.a(entry.getKey());
            if (iA < 0) {
                return false;
            }
            return f.a(i.this.a(iA, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return i.a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iC = i.this.c() - 1; iC >= 0; iC--) {
                Object objA = i.this.a(iC, 0);
                Object objA2 = i.this.a(iC, 1);
                iHashCode += (objA == null ? 0 : objA.hashCode()) ^ (objA2 == null ? 0 : objA2.hashCode());
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return i.this.c() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return i.this.c();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            i.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return i.this.a(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Map<K, V> mapB = i.this.b();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!mapB.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return i.a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iC = i.this.c() - 1; iC >= 0; iC--) {
                Object objA = i.this.a(iC, 0);
                iHashCode += objA == null ? 0 : objA.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return i.this.c() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iA = i.this.a(obj);
            if (iA < 0) {
                return false;
            }
            i.this.a(iA);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Map<K, V> mapB = i.this.b();
            int size = mapB.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                mapB.remove(it.next());
            }
            return size != mapB.size();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return i.a((Map) i.this.b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return i.this.c();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return i.this.b(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i.this.a(tArr, 0);
        }
    }

    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f846b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f848d = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f847c = -1;

        public d() {
            this.f846b = i.this.c() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f848d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return f.a(entry.getKey(), i.this.a(this.f847c, 0)) && f.a(entry.getValue(), i.this.a(this.f847c, 1));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f848d) {
                return (K) i.this.a(this.f847c, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f848d) {
                return (V) i.this.a(this.f847c, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f847c < this.f846b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f848d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objA = i.this.a(this.f847c, 0);
            Object objA2 = i.this.a(this.f847c, 1);
            return (objA == null ? 0 : objA.hashCode()) ^ (objA2 != null ? objA2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f847c++;
            this.f848d = true;
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f848d) {
                throw new IllegalStateException();
            }
            i.this.a(this.f847c);
            this.f847c--;
            this.f846b--;
            this.f848d = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f848d) {
                return (V) i.this.a(this.f847c, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + getValue();
        }
    }

    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            i.this.a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return i.this.b(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return i.this.c() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iB = i.this.b(obj);
            if (iB < 0) {
                return false;
            }
            i.this.a(iB);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int iC = i.this.c();
            int i = 0;
            boolean z = false;
            while (i < iC) {
                if (collection.contains(i.this.a(i, 1))) {
                    i.this.a(i);
                    i--;
                    iC--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int iC = i.this.c();
            int i = 0;
            boolean z = false;
            while (i < iC) {
                if (!collection.contains(i.this.a(i, 1))) {
                    i.this.a(i);
                    i--;
                    iC--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return i.this.c();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return i.this.b(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i.this.a(tArr, 1);
        }
    }

    public static <K, V> boolean a(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public static <T> boolean a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract int a(Object obj);

    public abstract Object a(int i, int i2);

    public abstract V a(int i, V v);

    public abstract void a();

    public abstract void a(int i);

    public abstract void a(K k, V v);

    public <T> T[] a(T[] tArr, int i) {
        int iC = c();
        if (tArr.length < iC) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iC));
        }
        for (int i2 = 0; i2 < iC; i2++) {
            tArr[i2] = a(i2, i);
        }
        if (tArr.length > iC) {
            tArr[iC] = null;
        }
        return tArr;
    }

    public abstract int b(Object obj);

    public abstract Map<K, V> b();

    public Object[] b(int i) {
        int iC = c();
        Object[] objArr = new Object[iC];
        for (int i2 = 0; i2 < iC; i2++) {
            objArr[i2] = a(i2, i);
        }
        return objArr;
    }

    public abstract int c();
}
