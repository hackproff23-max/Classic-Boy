package c.v;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import c.k.d.m0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends m0 {

    public class a extends k.c {
        public a(e eVar, Rect rect) {
        }
    }

    public class b implements k.d {
        public final /* synthetic */ View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f1485b;

        public b(e eVar, View view, ArrayList arrayList) {
            this.a = view;
            this.f1485b = arrayList;
        }

        @Override // c.v.k.d
        public void a(k kVar) {
        }

        @Override // c.v.k.d
        public void b(k kVar) {
        }

        @Override // c.v.k.d
        public void c(k kVar) {
        }

        @Override // c.v.k.d
        public void d(k kVar) {
            kVar.b(this);
            this.a.setVisibility(8);
            int size = this.f1485b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f1485b.get(i)).setVisibility(0);
            }
        }
    }

    public class c implements k.d {
        public final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f1486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f1488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f1489e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.f1486b = arrayList;
            this.f1487c = obj2;
            this.f1488d = arrayList2;
            this.f1489e = obj3;
            this.f = arrayList3;
        }

        @Override // c.v.k.d
        public void a(k kVar) {
        }

        @Override // c.v.k.d
        public void b(k kVar) {
        }

        @Override // c.v.k.d
        public void c(k kVar) {
            Object obj = this.a;
            if (obj != null) {
                e.this.a(obj, this.f1486b, (ArrayList<View>) null);
            }
            Object obj2 = this.f1487c;
            if (obj2 != null) {
                e.this.a(obj2, this.f1488d, (ArrayList<View>) null);
            }
            Object obj3 = this.f1489e;
            if (obj3 != null) {
                e.this.a(obj3, this.f, (ArrayList<View>) null);
            }
        }

        @Override // c.v.k.d
        public void d(k kVar) {
        }
    }

    public class d extends k.c {
        public d(e eVar, Rect rect) {
        }
    }

    public static boolean a(k kVar) {
        return (m0.a((List) kVar.f) && m0.a((List) kVar.h) && m0.a((List) kVar.i)) ? false : true;
    }

    @Override // c.k.d.m0
    public Object a(Object obj, Object obj2, Object obj3) {
        k kVar = (k) obj;
        k kVar2 = (k) obj2;
        k kVar3 = (k) obj3;
        if (kVar != null && kVar2 != null) {
            q qVar = new q();
            qVar.a(kVar);
            qVar.a(kVar2);
            qVar.b(1);
            kVar = qVar;
        } else if (kVar == null) {
            kVar = kVar2 != null ? kVar2 : null;
        }
        if (kVar3 == null) {
            return kVar;
        }
        q qVar2 = new q();
        if (kVar != null) {
            qVar2.a(kVar);
        }
        qVar2.a(kVar3);
        return qVar2;
    }

    @Override // c.k.d.m0
    public void a(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (k) obj);
    }

    @Override // c.k.d.m0
    public void a(Object obj, Rect rect) {
        if (obj != null) {
            ((k) obj).a(new d(this, rect));
        }
    }

    @Override // c.k.d.m0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((k) obj).a(view);
        }
    }

    @Override // c.k.d.m0
    public void a(Object obj, View view, ArrayList<View> arrayList) {
        ((k) obj).a(new b(this, view, arrayList));
    }

    @Override // c.k.d.m0
    public void a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((k) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // c.k.d.m0
    public void a(Object obj, ArrayList<View> arrayList) {
        k kVar = (k) obj;
        if (kVar == null) {
            return;
        }
        int i = 0;
        if (kVar instanceof q) {
            q qVar = (q) kVar;
            int size = qVar.J.size();
            while (i < size) {
                a(qVar.a(i), arrayList);
                i++;
            }
            return;
        }
        if (a(kVar) || !m0.a((List) kVar.g)) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            kVar.a(arrayList.get(i));
            i++;
        }
    }

    @Override // c.k.d.m0
    public void a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        k kVar = (k) obj;
        int i = 0;
        if (kVar instanceof q) {
            q qVar = (q) kVar;
            int size = qVar.J.size();
            while (i < size) {
                a((Object) qVar.a(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (a(kVar)) {
            return;
        }
        ArrayList<View> arrayList3 = kVar.g;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size2) {
            kVar.a(arrayList2.get(i));
            i++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                kVar.d(arrayList.get(size3));
            }
        }
    }

    @Override // c.k.d.m0
    public boolean a(Object obj) {
        return obj instanceof k;
    }

    @Override // c.k.d.m0
    public Object b(Object obj) {
        if (obj != null) {
            return ((k) obj).mo2clone();
        }
        return null;
    }

    @Override // c.k.d.m0
    public Object b(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.a((k) obj);
        }
        if (obj2 != null) {
            qVar.a((k) obj2);
        }
        if (obj3 != null) {
            qVar.a((k) obj3);
        }
        return qVar;
    }

    @Override // c.k.d.m0
    public void b(Object obj, View view) {
        if (obj != null) {
            ((k) obj).d(view);
        }
    }

    @Override // c.k.d.m0
    public void b(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        ArrayList<View> arrayList2 = qVar.g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m0.a((List<View>) arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        a(qVar, arrayList);
    }

    @Override // c.k.d.m0
    public void b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.g.clear();
            qVar.g.addAll(arrayList2);
            a((Object) qVar, arrayList, arrayList2);
        }
    }

    @Override // c.k.d.m0
    public Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.a((k) obj);
        return qVar;
    }

    @Override // c.k.d.m0
    public void c(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            a(view, rect);
            ((k) obj).a(new a(this, rect));
        }
    }
}
