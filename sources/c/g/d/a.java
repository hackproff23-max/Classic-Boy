package c.g.d;

import c.e.j;
import c.h.k.c;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> {
    public final c<ArrayList<T>> a = new c<>(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j<T, ArrayList<T>> f940b = new j<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<T> f941c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet<T> f942d = new HashSet<>();

    public void a(T t) {
        if (this.f940b.a(t) >= 0) {
            return;
        }
        this.f940b.put(t, null);
    }

    public final void a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> orDefault = this.f940b.getOrDefault(t, null);
        if (orDefault != null) {
            int size = orDefault.size();
            for (int i = 0; i < size; i++) {
                a(orDefault.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }
}
