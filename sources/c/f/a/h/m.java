package c.f.a.h;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<a> f921e = new ArrayList<>();

    public static class a {
        public c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c.b f924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f925e;

        public a(c cVar) {
            this.a = cVar;
            this.f922b = cVar.f888d;
            this.f923c = cVar.a();
            this.f924d = cVar.g;
            this.f925e = cVar.h;
        }
    }

    public m(d dVar) {
        this.a = dVar.I;
        this.f918b = dVar.J;
        this.f919c = dVar.j();
        this.f920d = dVar.d();
        ArrayList<c> arrayListB = dVar.b();
        int size = arrayListB.size();
        for (int i = 0; i < size; i++) {
            this.f921e.add(new a(arrayListB.get(i)));
        }
    }
}
