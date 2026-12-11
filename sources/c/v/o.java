package c.v;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {
    public static k a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal<WeakReference<c.e.a<ViewGroup, ArrayList<k>>>> f1512b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList<ViewGroup> f1513c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k f1514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewGroup f1515c;

        /* JADX INFO: renamed from: c.v.o$a$a, reason: collision with other inner class name */
        public class C0049a extends n {
            public final /* synthetic */ c.e.a a;

            public C0049a(c.e.a aVar) {
                this.a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.v.k.d
            public void d(k kVar) {
                ((ArrayList) this.a.get(a.this.f1515c)).remove(kVar);
            }
        }

        public a(k kVar, ViewGroup viewGroup) {
            this.f1514b = kVar;
            this.f1515c = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:102:0x0208  */
        /* JADX WARN: Code duplicated, block: B:107:0x021b  */
        /* JADX WARN: Code duplicated, block: B:109:0x0229  */
        /* JADX WARN: Code duplicated, block: B:113:0x0245  */
        /* JADX WARN: Code duplicated, block: B:142:0x02b7  */
        /* JADX WARN: Code duplicated, block: B:146:0x01f5 A[EDGE_INSN: B:146:0x01f5->B:97:0x01f5 BREAK  A[LOOP:1: B:21:0x0099->B:96:0x01eb], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x005c  */
        /* JADX WARN: Code duplicated, block: B:17:0x0066 A[LOOP:0: B:15:0x0060->B:17:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:186:0x0213 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:189:0x0234 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:20:0x0078  */
        /* JADX WARN: Code duplicated, block: B:23:0x009e  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:49:0x0103  */
        /* JADX WARN: Code duplicated, block: B:52:0x0111  */
        /* JADX WARN: Code duplicated, block: B:54:0x011d  */
        /* JADX WARN: Code duplicated, block: B:67:0x0165  */
        /* JADX WARN: Code duplicated, block: B:69:0x016f  */
        /* JADX WARN: Code duplicated, block: B:82:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:85:0x01ba  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ArrayList arrayList;
            k kVar;
            ViewGroup viewGroup;
            t tVar;
            t tVar2;
            c.e.a aVar;
            c.e.a aVar2;
            int i;
            int[] iArr;
            int i2;
            int i3;
            c.e.a<Animator, k.b> aVarE;
            int i4;
            Animator animatorC;
            k.b orDefault;
            s sVar;
            s sVar2;
            int i5;
            t tVar3;
            int i6;
            View view;
            s sVar3;
            View view2;
            c.e.a<String, View> aVar3;
            int i7;
            int i8;
            View viewE;
            View view3;
            SparseArray<View> sparseArray;
            int size;
            int i9;
            View viewValueAt;
            View view4;
            c.e.g<View> gVar;
            int iC;
            int i10;
            View viewA;
            t tVar4;
            Iterator it;
            this.f1515c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f1515c.removeOnAttachStateChangeListener(this);
            int i11 = 1;
            if (!o.f1513c.remove(this.f1515c)) {
                return true;
            }
            c.e.a<ViewGroup, ArrayList<k>> aVarA = o.a();
            ArrayList<k> arrayList2 = aVarA.get(this.f1515c);
            boolean z = false;
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                arrayList2.add(this.f1514b);
                this.f1514b.a(new C0049a(aVarA));
                this.f1514b.a(this.f1515c, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).e(this.f1515c);
                    }
                }
                kVar = this.f1514b;
                viewGroup = this.f1515c;
                if (kVar != null) {
                    throw null;
                }
                kVar.u = new ArrayList<>();
                kVar.v = new ArrayList<>();
                tVar = kVar.q;
                tVar2 = kVar.r;
                aVar = new c.e.a(tVar.a);
                aVar2 = new c.e.a(tVar2.a);
                i = 0;
                while (true) {
                    iArr = kVar.t;
                    if (i < iArr.length) {
                        break;
                    }
                    i5 = iArr[i];
                    if (i5 != i11) {
                        tVar3 = tVar;
                        i6 = aVar.f854d;
                        while (true) {
                            i6--;
                            if (i6 >= 0) {
                                view = (View) aVar.c(i6);
                                if (view == null && kVar.b(view) && (sVar3 = (s) aVar2.remove(view)) != null && (view2 = sVar3.f1519b) != null && kVar.b(view2)) {
                                    kVar.u.add((s) aVar.d(i6));
                                    kVar.v.add(sVar3);
                                }
                            }
                        }
                    } else if (i5 != 2) {
                        tVar3 = tVar;
                        aVar3 = tVar3.f1523d;
                        c.e.a<String, View> aVar4 = tVar2.f1523d;
                        i7 = aVar3.f854d;
                        for (i8 = 0; i8 < i7; i8++) {
                            viewE = aVar3.e(i8);
                            if (viewE == null && kVar.b(viewE) && (view3 = aVar4.get(aVar3.c(i8))) != null && kVar.b(view3)) {
                                s sVar4 = (s) aVar.getOrDefault(viewE, null);
                                s sVar5 = (s) aVar2.getOrDefault(view3, null);
                                if (sVar4 != null && sVar5 != null) {
                                    kVar.u.add(sVar4);
                                    kVar.v.add(sVar5);
                                    aVar.remove(viewE);
                                    aVar2.remove(view3);
                                }
                            }
                        }
                    } else if (i5 != 3) {
                        if (i5 == 4) {
                            gVar = tVar.f1522c;
                            c.e.g<View> gVar2 = tVar2.f1522c;
                            iC = gVar.c();
                            i10 = 0;
                            while (i10 < iC) {
                                viewA = gVar.a(i10);
                                if (viewA == null && kVar.b(viewA)) {
                                    if (gVar.f830b) {
                                        gVar.b();
                                    }
                                    tVar4 = tVar;
                                    View viewA2 = gVar2.a(gVar.f831c[i10]);
                                    if (viewA2 != null && kVar.b(viewA2)) {
                                        s sVar6 = (s) aVar.getOrDefault(viewA, z);
                                        s sVar7 = (s) aVar2.getOrDefault(viewA2, z);
                                        if (sVar6 != null && sVar7 != null) {
                                            kVar.u.add(sVar6);
                                            kVar.v.add(sVar7);
                                            aVar.remove(viewA);
                                            aVar2.remove(viewA2);
                                        }
                                    }
                                } else {
                                    tVar4 = tVar;
                                }
                                i10++;
                                tVar = tVar4;
                                z = false;
                            }
                        }
                        tVar3 = tVar;
                    } else {
                        tVar3 = tVar;
                        sparseArray = tVar3.f1521b;
                        SparseArray<View> sparseArray2 = tVar2.f1521b;
                        size = sparseArray.size();
                        for (i9 = 0; i9 < size; i9++) {
                            viewValueAt = sparseArray.valueAt(i9);
                            if (viewValueAt == null && kVar.b(viewValueAt) && (view4 = sparseArray2.get(sparseArray.keyAt(i9))) != null && kVar.b(view4)) {
                                s sVar8 = (s) aVar.getOrDefault(viewValueAt, null);
                                s sVar9 = (s) aVar2.getOrDefault(view4, null);
                                if (sVar8 != null && sVar9 != null) {
                                    kVar.u.add(sVar8);
                                    kVar.v.add(sVar9);
                                    aVar.remove(viewValueAt);
                                    aVar2.remove(view4);
                                }
                            }
                        }
                    }
                    i++;
                    tVar = tVar3;
                    i11 = 1;
                    z = false;
                }
                for (i2 = 0; i2 < aVar.f854d; i2++) {
                    sVar2 = (s) aVar.e(i2);
                    if (kVar.b(sVar2.f1519b)) {
                        kVar.u.add(sVar2);
                        kVar.v.add(null);
                    }
                }
                for (i3 = 0; i3 < aVar2.f854d; i3++) {
                    sVar = (s) aVar2.e(i3);
                    if (kVar.b(sVar.f1519b)) {
                        kVar.v.add(sVar);
                        kVar.u.add(null);
                    }
                }
                aVarE = k.e();
                int i12 = aVarE.f854d;
                k0 k0VarC = b0.c(viewGroup);
                for (i4 = i12 - 1; i4 >= 0; i4--) {
                    animatorC = aVarE.c(i4);
                    if (animatorC == null && (orDefault = aVarE.getOrDefault(animatorC, null)) != null && orDefault.a != null && k0VarC.equals(orDefault.f1509d)) {
                        s sVar10 = orDefault.f1508c;
                        View view5 = orDefault.a;
                        s sVarC = kVar.c(view5, true);
                        s sVarB = kVar.b(view5, true);
                        if (sVarC == null && sVarB == null) {
                            sVarB = kVar.r.a.get(view5);
                        }
                        if (!(sVarC == null && sVarB == null) && orDefault.f1510e.a(sVar10, sVarB)) {
                            if (animatorC.isRunning() || animatorC.isStarted()) {
                                animatorC.cancel();
                            } else {
                                aVarE.remove(animatorC);
                            }
                        }
                    }
                }
                kVar.a(viewGroup, kVar.q, kVar.r, kVar.u, kVar.v);
                kVar.c();
                return true;
            }
            arrayList2 = new ArrayList<>();
            aVarA.put(this.f1515c, arrayList2);
            arrayList2.add(this.f1514b);
            this.f1514b.a(new C0049a(aVarA));
            this.f1514b.a(this.f1515c, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).e(this.f1515c);
                }
            }
            kVar = this.f1514b;
            viewGroup = this.f1515c;
            if (kVar != null) {
                throw null;
            }
            kVar.u = new ArrayList<>();
            kVar.v = new ArrayList<>();
            tVar = kVar.q;
            tVar2 = kVar.r;
            aVar = new c.e.a(tVar.a);
            aVar2 = new c.e.a(tVar2.a);
            i = 0;
            while (true) {
                iArr = kVar.t;
                if (i < iArr.length) {
                    break;
                    break;
                }
                i5 = iArr[i];
                if (i5 != i11) {
                    tVar3 = tVar;
                    i6 = aVar.f854d;
                    while (true) {
                        i6--;
                        if (i6 >= 0) {
                            view = (View) aVar.c(i6);
                            if (view == null) {
                            }
                        }
                    }
                } else if (i5 != 2) {
                    tVar3 = tVar;
                    aVar3 = tVar3.f1523d;
                    c.e.a<String, View> aVar5 = tVar2.f1523d;
                    i7 = aVar3.f854d;
                    while (i8 < i7) {
                        viewE = aVar3.e(i8);
                        if (viewE == null) {
                        }
                    }
                } else if (i5 != 3) {
                    if (i5 == 4) {
                        gVar = tVar.f1522c;
                        c.e.g<View> gVar3 = tVar2.f1522c;
                        iC = gVar.c();
                        i10 = 0;
                        while (i10 < iC) {
                            viewA = gVar.a(i10);
                            if (viewA == null) {
                                tVar4 = tVar;
                            } else {
                                tVar4 = tVar;
                            }
                            i10++;
                            tVar = tVar4;
                            z = false;
                        }
                    }
                    tVar3 = tVar;
                } else {
                    tVar3 = tVar;
                    sparseArray = tVar3.f1521b;
                    SparseArray<View> sparseArray3 = tVar2.f1521b;
                    size = sparseArray.size();
                    while (i9 < size) {
                        viewValueAt = sparseArray.valueAt(i9);
                        if (viewValueAt == null) {
                        }
                    }
                }
                i++;
                tVar = tVar3;
                i11 = 1;
                z = false;
            }
            while (i2 < aVar.f854d) {
                sVar2 = (s) aVar.e(i2);
                if (kVar.b(sVar2.f1519b)) {
                    kVar.u.add(sVar2);
                    kVar.v.add(null);
                }
            }
            while (i3 < aVar2.f854d) {
                sVar = (s) aVar2.e(i3);
                if (kVar.b(sVar.f1519b)) {
                    kVar.v.add(sVar);
                    kVar.u.add(null);
                }
            }
            aVarE = k.e();
            int i13 = aVarE.f854d;
            k0 k0VarC2 = b0.c(viewGroup);
            while (i4 >= 0) {
                animatorC = aVarE.c(i4);
                if (animatorC == null) {
                }
            }
            kVar.a(viewGroup, kVar.q, kVar.r, kVar.u, kVar.v);
            kVar.c();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f1515c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f1515c.removeOnAttachStateChangeListener(this);
            o.f1513c.remove(this.f1515c);
            ArrayList<k> arrayList = o.a().get(this.f1515c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<k> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().e(this.f1515c);
                }
            }
            this.f1514b.a(true);
        }
    }

    public static c.e.a<ViewGroup, ArrayList<k>> a() {
        c.e.a<ViewGroup, ArrayList<k>> aVar;
        WeakReference<c.e.a<ViewGroup, ArrayList<k>>> weakReference = f1512b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        c.e.a<ViewGroup, ArrayList<k>> aVar2 = new c.e.a<>();
        f1512b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    public static void a(ViewGroup viewGroup, k kVar) {
        if (f1513c.contains(viewGroup) || !c.h.l.p.y(viewGroup)) {
            return;
        }
        f1513c.add(viewGroup);
        if (kVar == null) {
            kVar = a;
        }
        k kVarMo2clone = kVar.mo2clone();
        ArrayList<k> orDefault = a().getOrDefault(viewGroup, null);
        if (orDefault != null && orDefault.size() > 0) {
            Iterator<k> it = orDefault.iterator();
            while (it.hasNext()) {
                it.next().c(viewGroup);
            }
        }
        if (kVarMo2clone != null) {
            kVarMo2clone.a(viewGroup, true);
        }
        if (((j) viewGroup.getTag(h.transition_current_scene)) != null) {
            throw null;
        }
        viewGroup.setTag(h.transition_current_scene, null);
        if (kVarMo2clone != null) {
            a aVar = new a(kVarMo2clone, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }
}
