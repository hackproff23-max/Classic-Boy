package c.v;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class q extends k {
    public int L;
    public ArrayList<k> J = new ArrayList<>();
    public boolean K = true;
    public boolean M = false;
    public int N = 0;

    public class a extends n {
        public final /* synthetic */ k a;

        public a(q qVar, k kVar) {
            this.a = kVar;
        }

        @Override // c.v.k.d
        public void d(k kVar) {
            this.a.c();
            kVar.b(this);
        }
    }

    public static class b extends n {
        public q a;

        public b(q qVar) {
            this.a = qVar;
        }

        @Override // c.v.n, c.v.k.d
        public void c(k kVar) {
            q qVar = this.a;
            if (qVar.M) {
                return;
            }
            qVar.d();
            this.a.M = true;
        }

        @Override // c.v.k.d
        public void d(k kVar) {
            q qVar = this.a;
            int i = qVar.L - 1;
            qVar.L = i;
            if (i == 0) {
                qVar.M = false;
                qVar.a();
            }
            kVar.b(this);
        }
    }

    public k a(int i) {
        if (i < 0 || i >= this.J.size()) {
            return null;
        }
        return this.J.get(i);
    }

    @Override // c.v.k
    public /* bridge */ /* synthetic */ k a(long j) {
        a(j);
        return this;
    }

    @Override // c.v.k
    public /* bridge */ /* synthetic */ k a(TimeInterpolator timeInterpolator) {
        a(timeInterpolator);
        return this;
    }

    @Override // c.v.k
    public k a(View view) {
        for (int i = 0; i < this.J.size(); i++) {
            this.J.get(i).a(view);
        }
        this.g.add(view);
        return this;
    }

    @Override // c.v.k
    public k a(k.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // c.v.k
    public q a(long j) {
        this.f1505d = j;
        if (j >= 0) {
            int size = this.J.size();
            for (int i = 0; i < size; i++) {
                this.J.get(i).a(j);
            }
        }
        return this;
    }

    @Override // c.v.k
    public q a(TimeInterpolator timeInterpolator) {
        this.N |= 1;
        ArrayList<k> arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.J.get(i).a(timeInterpolator);
            }
        }
        this.f1506e = timeInterpolator;
        return this;
    }

    public q a(k kVar) {
        this.J.add(kVar);
        kVar.s = this;
        long j = this.f1505d;
        if (j >= 0) {
            kVar.a(j);
        }
        if ((this.N & 1) != 0) {
            kVar.a(this.f1506e);
        }
        if ((this.N & 2) != 0) {
            kVar.a((p) null);
        }
        if ((this.N & 4) != 0) {
            kVar.a(this.F);
        }
        if ((this.N & 8) != 0) {
            kVar.a(this.E);
        }
        return this;
    }

    @Override // c.v.k
    public String a(String str) {
        String strA = super.a(str);
        for (int i = 0; i < this.J.size(); i++) {
            StringBuilder sbA = d.a.a.a.a.a(strA, "\n");
            sbA.append(this.J.get(i).a(str + "  "));
            strA = sbA.toString();
        }
        return strA;
    }

    @Override // c.v.k
    public void a(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long j = this.f1504c;
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            k kVar = this.J.get(i);
            if (j > 0 && (this.K || i == 0)) {
                long j2 = kVar.f1504c;
                if (j2 > 0) {
                    kVar.b(j2 + j);
                } else {
                    kVar.b(j);
                }
            }
            kVar.a(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    @Override // c.v.k
    public void a(f fVar) {
        this.F = fVar == null ? k.H : fVar;
        this.N |= 4;
        for (int i = 0; i < this.J.size(); i++) {
            this.J.get(i).a(fVar);
        }
    }

    @Override // c.v.k
    public void a(k.c cVar) {
        this.E = cVar;
        this.N |= 8;
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            this.J.get(i).a(cVar);
        }
    }

    @Override // c.v.k
    public void a(p pVar) {
        this.D = pVar;
        this.N |= 2;
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            this.J.get(i).a(pVar);
        }
    }

    @Override // c.v.k
    public void a(s sVar) {
        if (b(sVar.f1519b)) {
            for (k kVar : this.J) {
                if (kVar.b(sVar.f1519b)) {
                    kVar.a(sVar);
                    sVar.f1520c.add(kVar);
                }
            }
        }
    }

    @Override // c.v.k
    public k b(long j) {
        this.f1504c = j;
        return this;
    }

    @Override // c.v.k
    public k b(k.d dVar) {
        super.b(dVar);
        return this;
    }

    public q b(int i) {
        if (i == 0) {
            this.K = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(d.a.a.a.a.a("Invalid parameter for TransitionSet ordering: ", i));
            }
            this.K = false;
        }
        return this;
    }

    @Override // c.v.k
    public void b(s sVar) {
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            this.J.get(i).b(sVar);
        }
    }

    @Override // c.v.k
    public void c() {
        if (this.J.isEmpty()) {
            d();
            a();
            return;
        }
        b bVar = new b(this);
        Iterator<k> it = this.J.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.L = this.J.size();
        if (this.K) {
            Iterator<k> it2 = this.J.iterator();
            while (it2.hasNext()) {
                it2.next().c();
            }
            return;
        }
        for (int i = 1; i < this.J.size(); i++) {
            this.J.get(i - 1).a(new a(this, this.J.get(i)));
        }
        k kVar = this.J.get(0);
        if (kVar != null) {
            kVar.c();
        }
    }

    @Override // c.v.k
    public void c(View view) {
        super.c(view);
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            this.J.get(i).c(view);
        }
    }

    @Override // c.v.k
    public void c(s sVar) {
        if (b(sVar.f1519b)) {
            for (k kVar : this.J) {
                if (kVar.b(sVar.f1519b)) {
                    kVar.c(sVar);
                    sVar.f1520c.add(kVar);
                }
            }
        }
    }

    @Override // c.v.k
    /* JADX INFO: renamed from: clone */
    public k mo2clone() {
        q qVar = (q) super.mo2clone();
        qVar.J = new ArrayList<>();
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            qVar.a(this.J.get(i).mo2clone());
        }
        return qVar;
    }

    @Override // c.v.k
    public k d(View view) {
        for (int i = 0; i < this.J.size(); i++) {
            this.J.get(i).d(view);
        }
        this.g.remove(view);
        return this;
    }

    @Override // c.v.k
    public void e(View view) {
        super.e(view);
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            this.J.get(i).e(view);
        }
    }
}
