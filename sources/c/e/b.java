package c.e;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes.dex */
public class b<E> extends i<E, E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f817d;

    public b(c cVar) {
        this.f817d = cVar;
    }

    @Override // c.e.i
    public int a(Object obj) {
        return this.f817d.indexOf(obj);
    }

    @Override // c.e.i
    public Object a(int i, int i2) {
        return this.f817d.f819c[i];
    }

    @Override // c.e.i
    public E a(int i, E e2) {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // c.e.i
    public void a() {
        this.f817d.clear();
    }

    @Override // c.e.i
    public void a(int i) {
        this.f817d.b(i);
    }

    @Override // c.e.i
    public void a(E e2, E e3) {
        this.f817d.add(e2);
    }

    @Override // c.e.i
    public int b(Object obj) {
        return this.f817d.indexOf(obj);
    }

    @Override // c.e.i
    public Map<E, E> b() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // c.e.i
    public int c() {
        return this.f817d.f820d;
    }
}
