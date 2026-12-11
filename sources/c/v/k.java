package c.v;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.util.RuntimeHttpUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Cloneable {
    public static final int[] G = {2, 1, 3, 4};
    public static final f H = new a();
    public static ThreadLocal<c.e.a<Animator, b>> I = new ThreadLocal<>();
    public p D;
    public c E;
    public ArrayList<s> u;
    public ArrayList<s> v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1503b = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1504c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1505d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f1506e = null;
    public ArrayList<Integer> f = new ArrayList<>();
    public ArrayList<View> g = new ArrayList<>();
    public ArrayList<String> h = null;
    public ArrayList<Class> i = null;
    public ArrayList<Integer> j = null;
    public ArrayList<View> k = null;
    public ArrayList<Class> l = null;
    public ArrayList<String> m = null;
    public ArrayList<Integer> n = null;
    public ArrayList<View> o = null;
    public ArrayList<Class> p = null;
    public t q = new t();
    public t r = new t();
    public q s = null;
    public int[] t = G;
    public boolean w = false;
    public ArrayList<Animator> x = new ArrayList<>();
    public int y = 0;
    public boolean z = false;
    public boolean A = false;
    public ArrayList<d> B = null;
    public ArrayList<Animator> C = new ArrayList<>();
    public f F = H;

    public static class a extends f {
        @Override // c.v.f
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public static class b {
        public View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s f1508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public k0 f1509d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public k f1510e;

        public b(View view, String str, k kVar, k0 k0Var, s sVar) {
            this.a = view;
            this.f1507b = str;
            this.f1508c = sVar;
            this.f1509d = k0Var;
            this.f1510e = kVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a(k kVar);

        void b(k kVar);

        void c(k kVar);

        void d(k kVar);
    }

    public static void a(t tVar, View view, s sVar) {
        tVar.a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f1521b.indexOfKey(id) >= 0) {
                tVar.f1521b.put(id, null);
            } else {
                tVar.f1521b.put(id, view);
            }
        }
        String strR = c.h.l.p.r(view);
        if (strR != null) {
            if (tVar.f1523d.a(strR) >= 0) {
                tVar.f1523d.put(strR, null);
            } else {
                tVar.f1523d.put(strR, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                c.e.g<View> gVar = tVar.f1522c;
                if (gVar.f830b) {
                    gVar.b();
                }
                if (c.e.f.a(gVar.f831c, gVar.f833e, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    tVar.f1522c.c(itemIdAtPosition, view);
                    return;
                }
                View viewA = tVar.f1522c.a(itemIdAtPosition);
                if (viewA != null) {
                    viewA.setHasTransientState(false);
                    tVar.f1522c.c(itemIdAtPosition, null);
                }
            }
        }
    }

    public static boolean a(s sVar, s sVar2, String str) {
        Object obj = sVar.a.get(str);
        Object obj2 = sVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public static c.e.a<Animator, b> e() {
        c.e.a<Animator, b> aVar = I.get();
        if (aVar != null) {
            return aVar;
        }
        c.e.a<Animator, b> aVar2 = new c.e.a<>();
        I.set(aVar2);
        return aVar2;
    }

    public Animator a(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    public k a(long j) {
        this.f1505d = j;
        return this;
    }

    public k a(TimeInterpolator timeInterpolator) {
        this.f1506e = timeInterpolator;
        return this;
    }

    public k a(View view) {
        this.g.add(view);
        return this;
    }

    public k a(d dVar) {
        if (this.B == null) {
            this.B = new ArrayList<>();
        }
        this.B.add(dVar);
        return this;
    }

    public String a(String str) {
        StringBuilder sbA = d.a.a.a.a.a(str);
        sbA.append(getClass().getSimpleName());
        sbA.append("@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(": ");
        String string = sbA.toString();
        if (this.f1505d != -1) {
            StringBuilder sbA2 = d.a.a.a.a.a(string, "dur(");
            sbA2.append(this.f1505d);
            sbA2.append(") ");
            string = sbA2.toString();
        }
        if (this.f1504c != -1) {
            StringBuilder sbA3 = d.a.a.a.a.a(string, "dly(");
            sbA3.append(this.f1504c);
            sbA3.append(") ");
            string = sbA3.toString();
        }
        if (this.f1506e != null) {
            StringBuilder sbA4 = d.a.a.a.a.a(string, "interp(");
            sbA4.append(this.f1506e);
            sbA4.append(") ");
            string = sbA4.toString();
        }
        if (this.f.size() <= 0 && this.g.size() <= 0) {
            return string;
        }
        String strB = d.a.a.a.a.b(string, "tgts(");
        if (this.f.size() > 0) {
            for (int i = 0; i < this.f.size(); i++) {
                if (i > 0) {
                    strB = d.a.a.a.a.b(strB, RuntimeHttpUtils.COMMA);
                }
                StringBuilder sbA5 = d.a.a.a.a.a(strB);
                sbA5.append(this.f.get(i));
                strB = sbA5.toString();
            }
        }
        if (this.g.size() > 0) {
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                if (i2 > 0) {
                    strB = d.a.a.a.a.b(strB, RuntimeHttpUtils.COMMA);
                }
                StringBuilder sbA6 = d.a.a.a.a.a(strB);
                sbA6.append(this.g.get(i2));
                strB = sbA6.toString();
            }
        }
        return d.a.a.a.a.b(strB, ")");
    }

    public void a() {
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            ArrayList<d> arrayList = this.B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.B.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).d(this);
                }
            }
            for (int i3 = 0; i3 < this.q.f1522c.c(); i3++) {
                View viewA = this.q.f1522c.a(i3);
                if (viewA != null) {
                    c.h.l.p.b(viewA, false);
                }
            }
            for (int i4 = 0; i4 < this.r.f1522c.c(); i4++) {
                View viewA2 = this.r.f1522c.a(i4);
                if (viewA2 != null) {
                    c.h.l.p.b(viewA2, false);
                }
            }
            this.A = true;
        }
    }

    public final void a(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.j;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.k;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class> arrayList3 = this.l;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.l.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s();
                    sVar.f1519b = view;
                    if (z) {
                        c(sVar);
                    } else {
                        a(sVar);
                    }
                    sVar.f1520c.add(this);
                    b(sVar);
                    a(z ? this.q : this.r, view, sVar);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.n;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.o;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class> arrayList6 = this.p;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.p.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                a(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    public void a(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        int i;
        View view;
        Animator animator;
        s sVar;
        Animator animator2;
        s sVar2;
        c.e.a<Animator, b> aVarE = e();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            s sVar3 = arrayList.get(i2);
            s sVar4 = arrayList2.get(i2);
            if (sVar3 != null && !sVar3.f1520c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f1520c.contains(this)) {
                sVar4 = null;
            }
            if (sVar3 == null && sVar4 == null) {
                i = size;
            } else {
                if (sVar3 == null || sVar4 == null || a(sVar3, sVar4)) {
                    Animator animatorA = a(viewGroup, sVar3, sVar4);
                    if (animatorA != null) {
                        if (sVar4 != null) {
                            View view2 = sVar4.f1519b;
                            String[] strArrB = b();
                            if (view2 == null || strArrB == null || strArrB.length <= 0) {
                                i = size;
                                animator2 = animatorA;
                                sVar2 = null;
                            } else {
                                sVar2 = new s();
                                sVar2.f1519b = view2;
                                s orDefault = tVar2.a.getOrDefault(view2, null);
                                if (orDefault != null) {
                                    int i3 = 0;
                                    while (i3 < strArrB.length) {
                                        sVar2.a.put(strArrB[i3], orDefault.a.get(strArrB[i3]));
                                        i3++;
                                        animatorA = animatorA;
                                        size = size;
                                        orDefault = orDefault;
                                    }
                                }
                                Animator animator3 = animatorA;
                                i = size;
                                int i4 = aVarE.f854d;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= i4) {
                                        animator2 = animator3;
                                        break;
                                    }
                                    b bVar = aVarE.get(aVarE.c(i5));
                                    if (bVar.f1508c != null && bVar.a == view2 && bVar.f1507b.equals(this.f1503b) && bVar.f1508c.equals(sVar2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i5++;
                                }
                            }
                            view = view2;
                            animator = animator2;
                            sVar = sVar2;
                        } else {
                            i = size;
                            view = sVar3.f1519b;
                            animator = animatorA;
                            sVar = null;
                        }
                        if (animator != null) {
                            aVarE.put(animator, new b(view, this.f1503b, this, b0.c(viewGroup), sVar));
                            this.C.add(animator);
                        }
                    }
                }
                i = size;
            }
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator4 = this.C.get(sparseIntArray.keyAt(i6));
                animator4.setStartDelay(animator4.getStartDelay() + (((long) sparseIntArray.valueAt(i6)) - RecyclerView.FOREVER_NS));
            }
        }
    }

    public void a(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        a(z);
        if ((this.f.size() <= 0 && this.g.size() <= 0) || (((arrayList = this.h) != null && !arrayList.isEmpty()) || ((arrayList2 = this.i) != null && !arrayList2.isEmpty()))) {
            a((View) viewGroup, z);
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(this.f.get(i).intValue());
            if (viewFindViewById != null) {
                s sVar = new s();
                sVar.f1519b = viewFindViewById;
                if (z) {
                    c(sVar);
                } else {
                    a(sVar);
                }
                sVar.f1520c.add(this);
                b(sVar);
                a(z ? this.q : this.r, viewFindViewById, sVar);
            }
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            View view = this.g.get(i2);
            s sVar2 = new s();
            sVar2.f1519b = view;
            if (z) {
                c(sVar2);
            } else {
                a(sVar2);
            }
            sVar2.f1520c.add(this);
            b(sVar2);
            a(z ? this.q : this.r, view, sVar2);
        }
    }

    public void a(f fVar) {
        if (fVar == null) {
            fVar = H;
        }
        this.F = fVar;
    }

    public void a(c cVar) {
        this.E = cVar;
    }

    public void a(p pVar) {
        this.D = pVar;
    }

    public abstract void a(s sVar);

    public void a(boolean z) {
        t tVar;
        if (z) {
            this.q.a.clear();
            this.q.f1521b.clear();
            tVar = this.q;
        } else {
            this.r.a.clear();
            this.r.f1521b.clear();
            tVar = this.r;
        }
        tVar.f1522c.a();
    }

    public boolean a(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] strArrB = b();
        if (strArrB == null) {
            Iterator<String> it = sVar.a.keySet().iterator();
            while (it.hasNext()) {
                if (a(sVar, sVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrB) {
            if (!a(sVar, sVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public k b(long j) {
        this.f1504c = j;
        return this;
    }

    public k b(d dVar) {
        ArrayList<d> arrayList = this.B;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.B.size() == 0) {
            this.B = null;
        }
        return this;
    }

    public s b(View view, boolean z) {
        q qVar = this.s;
        if (qVar != null) {
            return qVar.b(view, z);
        }
        ArrayList<s> arrayList = z ? this.u : this.v;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = arrayList.get(i2);
            if (sVar == null) {
                return null;
            }
            if (sVar.f1519b == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            return (z ? this.v : this.u).get(i);
        }
        return null;
    }

    public void b(s sVar) {
    }

    public boolean b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.j;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.k;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.l;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.l.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.m != null && c.h.l.p.r(view) != null && this.m.contains(c.h.l.p.r(view))) {
            return false;
        }
        if ((this.f.size() == 0 && this.g.size() == 0 && (((arrayList = this.i) == null || arrayList.isEmpty()) && ((arrayList2 = this.h) == null || arrayList2.isEmpty()))) || this.f.contains(Integer.valueOf(id)) || this.g.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.h;
        if (arrayList6 != null && arrayList6.contains(c.h.l.p.r(view))) {
            return true;
        }
        if (this.i != null) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                if (this.i.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String[] b() {
        return null;
    }

    public s c(View view, boolean z) {
        q qVar = this.s;
        if (qVar != null) {
            return qVar.c(view, z);
        }
        return (z ? this.q : this.r).a.getOrDefault(view, null);
    }

    public void c() {
        d();
        c.e.a<Animator, b> aVarE = e();
        for (Animator animator : this.C) {
            if (aVarE.containsKey(animator)) {
                d();
                if (animator != null) {
                    animator.addListener(new l(this, aVarE));
                    long j = this.f1505d;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f1504c;
                    if (j2 >= 0) {
                        animator.setStartDelay(j2);
                    }
                    TimeInterpolator timeInterpolator = this.f1506e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new m(this));
                    animator.start();
                }
            }
        }
        this.C.clear();
        a();
    }

    public void c(View view) {
        int i;
        if (this.A) {
            return;
        }
        c.e.a<Animator, b> aVarE = e();
        int i2 = aVarE.f854d;
        k0 k0VarC = b0.c(view);
        int i3 = i2 - 1;
        while (true) {
            i = 0;
            if (i3 < 0) {
                break;
            }
            b bVarE = aVarE.e(i3);
            if (bVarE.a != null && k0VarC.equals(bVarE.f1509d)) {
                Animator animatorC = aVarE.c(i3);
                if (Build.VERSION.SDK_INT >= 19) {
                    animatorC.pause();
                } else {
                    ArrayList<Animator.AnimatorListener> listeners = animatorC.getListeners();
                    if (listeners != null) {
                        int size = listeners.size();
                        while (i < size) {
                            Animator.AnimatorListener animatorListener = listeners.get(i);
                            if (animatorListener instanceof c.v.a) {
                                ((c.v.a) animatorListener).onAnimationPause(animatorC);
                            }
                            i++;
                        }
                    }
                }
            }
            i3--;
        }
        ArrayList<d> arrayList = this.B;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.B.clone();
            int size2 = arrayList2.size();
            while (i < size2) {
                ((d) arrayList2.get(i)).a(this);
                i++;
            }
        }
        this.z = true;
    }

    public abstract void c(s sVar);

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public k mo2clone() {
        try {
            k kVar = (k) super.clone();
            kVar.C = new ArrayList<>();
            kVar.q = new t();
            kVar.r = new t();
            kVar.u = null;
            kVar.v = null;
            return kVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public k d(View view) {
        this.g.remove(view);
        return this;
    }

    public void d() {
        if (this.y == 0) {
            ArrayList<d> arrayList = this.B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.B.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((d) arrayList2.get(i)).c(this);
                }
            }
            this.A = false;
        }
        this.y++;
    }

    public void e(View view) {
        if (this.z) {
            if (!this.A) {
                c.e.a<Animator, b> aVarE = e();
                int i = aVarE.f854d;
                k0 k0VarC = b0.c(view);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    b bVarE = aVarE.e(i2);
                    if (bVarE.a != null && k0VarC.equals(bVarE.f1509d)) {
                        Animator animatorC = aVarE.c(i2);
                        if (Build.VERSION.SDK_INT >= 19) {
                            animatorC.resume();
                        } else {
                            ArrayList<Animator.AnimatorListener> listeners = animatorC.getListeners();
                            if (listeners != null) {
                                int size = listeners.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    Animator.AnimatorListener animatorListener = listeners.get(i3);
                                    if (animatorListener instanceof c.v.a) {
                                        ((c.v.a) animatorListener).onAnimationResume(animatorC);
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList<d> arrayList = this.B;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.B.clone();
                    int size2 = arrayList2.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ((d) arrayList2.get(i4)).b(this);
                    }
                }
            }
            this.z = false;
        }
    }

    public String toString() {
        return a("");
    }
}
