package c.f.a.h;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public HashSet<l> a = new HashSet<>(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f917b = 0;

    public void a() {
        this.f917b = 1;
        Iterator<l> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public void b() {
        this.f917b = 0;
        Iterator<l> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public boolean c() {
        return this.f917b == 1;
    }

    public void d() {
    }
}
