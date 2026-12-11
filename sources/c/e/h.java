package c.e;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h<K, V> {
    public final LinkedHashMap<K, V> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f837e;
    public int f;
    public int g;

    public h(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f835c = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final synchronized int a() {
        return this.f835c;
    }

    public final V a(K k) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.a.get(k);
            if (v != null) {
                this.f++;
                return v;
            }
            this.g++;
            return null;
        }
    }

    public final V a(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f836d++;
            this.f834b++;
            vPut = this.a.put(k, v);
            if (vPut != null) {
                this.f834b--;
            }
        }
        a(this.f835c);
        return vPut;
    }

    public void a(int i) {
        while (true) {
            synchronized (this) {
                if (this.f834b < 0 || (this.a.isEmpty() && this.f834b != 0)) {
                    break;
                }
                if (this.f834b > i && !this.a.isEmpty()) {
                    Map.Entry<K, V> next = this.a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.a.remove(key);
                    this.f834b--;
                    this.f837e++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized int b() {
        return this.f834b;
    }

    public final V b(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.a.remove(k);
            if (vRemove != null) {
                this.f834b--;
            }
        }
        return vRemove;
    }

    public final synchronized Map<K, V> c() {
        return new LinkedHashMap(this.a);
    }

    public final synchronized String toString() {
        int i;
        i = this.f + this.g;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f835c), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(i != 0 ? (this.f * 100) / i : 0));
    }
}
