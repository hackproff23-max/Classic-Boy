package c.c.a.b;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {
    public HashMap<K, b.c<K, V>> f = new HashMap<>();

    @Override // c.c.a.b.b
    public b.c<K, V> a(K k) {
        return this.f.get(k);
    }

    @Override // c.c.a.b.b
    public V b(K k, V v) {
        b.c<K, V> cVar = this.f.get(k);
        if (cVar != null) {
            return cVar.f797c;
        }
        this.f.put(k, a(k, v));
        return null;
    }

    public boolean contains(K k) {
        return this.f.containsKey(k);
    }

    @Override // c.c.a.b.b
    public V remove(K k) {
        V v = (V) super.remove(k);
        this.f.remove(k);
        return v;
    }
}
