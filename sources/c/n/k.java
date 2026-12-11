package c.n;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<j> f1326c;
    public c.c.a.b.a<i, a> a = new c.c.a.b.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1327d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1328e = false;
    public boolean f = false;
    public ArrayList<f.b> g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f.b f1325b = f.b.INITIALIZED;

    public static class a {
        public f.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f1329b;

        public a(i iVar, f.b bVar) {
            this.f1329b = m.a(iVar);
            this.a = bVar;
        }

        public void a(j jVar, f.a aVar) {
            f.b bVarB = k.b(aVar);
            this.a = k.a(this.a, bVarB);
            this.f1329b.a(jVar, aVar);
            this.a = bVarB;
        }
    }

    public k(j jVar) {
        this.f1326c = new WeakReference<>(jVar);
    }

    public static f.b a(f.b bVar, f.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    public static f.a b(f.b bVar) {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return f.a.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return f.a.ON_START;
        }
        if (iOrdinal == 3) {
            return f.a.ON_RESUME;
        }
        if (iOrdinal == 4) {
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Unexpected state value " + bVar);
    }

    public static f.b b(f.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return f.b.RESUMED;
                }
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            return f.b.DESTROYED;
                        }
                        throw new IllegalArgumentException("Unexpected event value " + aVar);
                    }
                }
            }
            return f.b.STARTED;
        }
        return f.b.CREATED;
    }

    public final void a() {
        ArrayList<f.b> arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    public void a(f.a aVar) {
        a(b(aVar));
    }

    public final void a(f.b bVar) {
        if (this.f1325b == bVar) {
            return;
        }
        this.f1325b = bVar;
        if (this.f1328e || this.f1327d != 0) {
            this.f = true;
            return;
        }
        this.f1328e = true;
        b();
        this.f1328e = false;
    }

    @Override // c.n.f
    public void a(i iVar) {
        j jVar;
        f.b bVar = this.f1325b;
        f.b bVar2 = f.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = f.b.INITIALIZED;
        }
        a aVar = new a(iVar, bVar2);
        if (this.a.b(iVar, aVar) == null && (jVar = this.f1326c.get()) != null) {
            boolean z = this.f1327d != 0 || this.f1328e;
            f.b bVarB = b(iVar);
            this.f1327d++;
            while (aVar.a.compareTo(bVarB) < 0 && this.a.f.containsKey(iVar)) {
                this.g.add(aVar.a);
                aVar.a(jVar, b(aVar.a));
                a();
                bVarB = b(iVar);
            }
            if (!z) {
                b();
            }
            this.f1327d--;
        }
    }

    public final f.b b(i iVar) {
        c.c.a.b.a<i, a> aVar = this.a;
        f.b bVar = null;
        c.c.a.b.b.c<i, a> cVar = aVar.f.containsKey(iVar) ? aVar.f.get(iVar).f799e : null;
        f.b bVar2 = cVar != null ? cVar.getValue().a : null;
        if (!this.g.isEmpty()) {
            ArrayList<f.b> arrayList = this.g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return a(a(this.f1325b, bVar2), bVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        boolean z;
        f.a aVar;
        j jVar = this.f1326c.get();
        if (jVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            c.c.a.b.a<i, a> aVar2 = this.a;
            if (aVar2.f795e == 0) {
                z = true;
            } else {
                f.b bVar = aVar2.f792b.getValue().a;
                f.b bVar2 = this.a.f793c.getValue().a;
                if (bVar == bVar2 && this.f1325b == bVar2) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.f = false;
            if (z) {
                return;
            }
            if (this.f1325b.compareTo(this.a.f792b.getValue().a) < 0) {
                c.c.a.b.a<i, a> aVar3 = this.a;
                c.c.a.b.b.C0017b c0017b = new c.c.a.b.b.C0017b(aVar3.f793c, aVar3.f792b);
                aVar3.f794d.put(c0017b, false);
                while (c0017b.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) c0017b.next();
                    a aVar4 = (a) entry.getValue();
                    while (aVar4.a.compareTo(this.f1325b) > 0 && !this.f && this.a.contains((i) entry.getKey())) {
                        f.b bVar3 = aVar4.a;
                        int iOrdinal = bVar3.ordinal();
                        if (iOrdinal == 0) {
                            throw new IllegalArgumentException();
                        }
                        if (iOrdinal == 1) {
                            throw new IllegalArgumentException();
                        }
                        if (iOrdinal == 2) {
                            aVar = f.a.ON_DESTROY;
                        } else if (iOrdinal == 3) {
                            aVar = f.a.ON_STOP;
                        } else {
                            if (iOrdinal != 4) {
                                throw new IllegalArgumentException("Unexpected state value " + bVar3);
                            }
                            aVar = f.a.ON_PAUSE;
                        }
                        this.g.add(b(aVar));
                        aVar4.a(jVar, aVar);
                        a();
                    }
                }
            }
            c.c.a.b.b.c<i, a> cVar = this.a.f793c;
            if (!this.f && cVar != null && this.f1325b.compareTo(cVar.getValue().a) > 0) {
                c.c.a.b.b<i, a>.d dVarA = this.a.a();
                while (dVarA.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) dVarA.next();
                    a aVar5 = (a) entry2.getValue();
                    while (aVar5.a.compareTo(this.f1325b) < 0 && !this.f && this.a.contains((i) entry2.getKey())) {
                        this.g.add(aVar5.a);
                        aVar5.a(jVar, b(aVar5.a));
                        a();
                    }
                }
            }
        }
    }
}
