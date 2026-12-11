package c.e;

import c.e.i.b;
import c.e.i.c;
import c.e.i.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends j<K, V> implements Map<K, V> {
    public i<K, V> i;

    /* JADX INFO: renamed from: c.e.a$a, reason: collision with other inner class name */
    public class C0018a extends i<K, V> {
        public C0018a() {
        }

        @Override // c.e.i
        public int a(Object obj) {
            return a.this.a(obj);
        }

        @Override // c.e.i
        public Object a(int i, int i2) {
            return a.this.f853c[(i << 1) + i2];
        }

        @Override // c.e.i
        public V a(int i, V v) {
            int i2 = (i << 1) + 1;
            Object[] objArr = a.this.f853c;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }

        @Override // c.e.i
        public void a() {
            a.this.clear();
        }

        @Override // c.e.i
        public void a(int i) {
            a.this.d(i);
        }

        @Override // c.e.i
        public void a(K k, V v) {
            a.this.put(k, v);
        }

        @Override // c.e.i
        public int b(Object obj) {
            return a.this.b(obj);
        }

        @Override // c.e.i
        public Map<K, V> b() {
            return a.this;
        }

        @Override // c.e.i
        public int c() {
            return a.this.f854d;
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(j jVar) {
        if (jVar != null) {
            int i = jVar.f854d;
            b(this.f854d + i);
            if (this.f854d != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    put(jVar.c(i2), jVar.e(i2));
                }
            } else if (i > 0) {
                System.arraycopy(jVar.f852b, 0, this.f852b, 0, i);
                System.arraycopy(jVar.f853c, 0, this.f853c, 0, i << 1);
                this.f854d = i;
            }
        }
    }

    public final i<K, V> b() {
        if (this.i == null) {
            this.i = new C0018a();
        }
        return this.i;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        i<K, V> iVarB = b();
        if (iVarB.a == null) {
            iVarB.a = iVarB.new b();
        }
        return iVarB.a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        i<K, V> iVarB = b();
        if (iVarB.f838b == null) {
            iVarB.f838b = iVarB.new c();
        }
        return iVarB.f838b;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f854d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        i<K, V> iVarB = b();
        if (iVarB.f839c == null) {
            iVarB.f839c = iVarB.new e();
        }
        return iVarB.f839c;
    }
}
