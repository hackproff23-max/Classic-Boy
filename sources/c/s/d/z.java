package c.s.d;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class z {
    public final c.e.j<RecyclerView.d0, a> a = new c.e.j<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.e.g<RecyclerView.d0> f1451b = new c.e.g<>();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static c.h.k.c<a> f1452d = new c.h.k.c<>(20);
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.l.c f1453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.l.c f1454c;

        public static a a() {
            a aVarA = f1452d.a();
            return aVarA == null ? new a() : aVarA;
        }

        public static void a(a aVar) {
            aVar.a = 0;
            aVar.f1453b = null;
            aVar.f1454c = null;
            f1452d.a(aVar);
        }
    }

    public interface b {
    }

    public final RecyclerView.l.c a(RecyclerView.d0 d0Var, int i) {
        a aVarE;
        RecyclerView.l.c cVar;
        int iA = this.a.a(d0Var);
        if (iA >= 0 && (aVarE = this.a.e(iA)) != null) {
            int i2 = aVarE.a;
            if ((i2 & i) != 0) {
                aVarE.a = (i ^ (-1)) & i2;
                if (i == 4) {
                    cVar = aVarE.f1453b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarE.f1454c;
                }
                if ((aVarE.a & 12) == 0) {
                    this.a.d(iA);
                    a.a(aVarE);
                }
                return cVar;
            }
        }
        return null;
    }

    public void a(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.a |= 1;
    }

    public void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.f1454c = cVar;
        orDefault.a |= 8;
    }

    public void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.f1453b = cVar;
        orDefault.a |= 4;
    }

    public boolean b(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        return (orDefault == null || (orDefault.a & 1) == 0) ? false : true;
    }

    public void c(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.a &= -2;
    }

    public void d(RecyclerView.d0 d0Var) {
        for (int iC = this.f1451b.c() - 1; iC >= 0; iC--) {
            if (d0Var == this.f1451b.a(iC)) {
                c.e.g<RecyclerView.d0> gVar = this.f1451b;
                Object[] objArr = gVar.f832d;
                Object obj = objArr[iC];
                Object obj2 = c.e.g.f;
                if (obj == obj2) {
                    break;
                }
                objArr[iC] = obj2;
                gVar.f830b = true;
                break;
            }
        }
        a aVarRemove = this.a.remove(d0Var);
        if (aVarRemove != null) {
            a.a(aVarRemove);
        }
    }
}
