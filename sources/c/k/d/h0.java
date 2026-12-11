package c.k.d;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h0 {
    public static final int[] a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m0 f1184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m0 f1185c;

    public interface a {
    }

    public static class b {
        public Fragment a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c.k.d.a f1187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f1188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1189e;
        public c.k.d.a f;
    }

    static {
        m0 m0Var = null;
        f1184b = Build.VERSION.SDK_INT >= 21 ? new i0() : null;
        try {
            m0Var = (m0) Class.forName("c.v.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
        f1185c = m0Var;
    }

    public static View a(c.e.a<String, View> aVar, b bVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        c.k.d.a aVar2 = bVar.f1187c;
        if (obj == null || aVar == null || (arrayList = aVar2.n) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z ? aVar2.n : aVar2.o).get(0));
    }

    public static c.e.a<String, View> a(m0 m0Var, c.e.a<String, String> aVar, Object obj, b bVar) {
        View view = bVar.a.H;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        c.e.a<String, View> aVar2 = new c.e.a<>();
        m0Var.a((Map<String, View>) aVar2, view);
        c.k.d.a aVar3 = bVar.f1187c;
        ArrayList<String> arrayList = bVar.f1186b ? aVar3.n : aVar3.o;
        if (arrayList != null) {
            c.e.i.a((Map) aVar2, (Collection<?>) arrayList);
            c.e.i.a((Map) aVar2, (Collection<?>) aVar.values());
        }
        int i = aVar.f854d;
        while (true) {
            i--;
            if (i < 0) {
                return aVar2;
            }
            if (!aVar2.containsKey(aVar.e(i))) {
                aVar.d(i);
            }
        }
    }

    public static m0 a(Fragment fragment, Fragment fragment2) {
        Object objL;
        Object objK;
        Object objP;
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objL2 = fragment.l();
            if (objL2 != null) {
                arrayList.add(objL2);
            }
            Fragment.b bVar = fragment.K;
            if (bVar == null) {
                objK = null;
            } else {
                objK = bVar.g;
                if (objK == Fragment.V) {
                    objK = fragment.k();
                }
            }
            if (objK != null) {
                arrayList.add(objK);
            }
            Fragment.b bVar2 = fragment.K;
            if (bVar2 == null) {
                objP = null;
            } else {
                objP = bVar2.k;
                if (objP == Fragment.V) {
                    objP = fragment.p();
                }
            }
            if (objP != null) {
                arrayList.add(objP);
            }
        }
        if (fragment2 != null) {
            Object objK2 = fragment2.k();
            if (objK2 != null) {
                arrayList.add(objK2);
            }
            Fragment.b bVar3 = fragment2.K;
            if (bVar3 == null) {
                objL = null;
            } else {
                objL = bVar3.i;
                if (objL == Fragment.V) {
                    objL = fragment2.l();
                }
            }
            if (objL != null) {
                arrayList.add(objL);
            }
            Object objP2 = fragment2.p();
            if (objP2 != null) {
                arrayList.add(objP2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        m0 m0Var = f1184b;
        if (m0Var != null && a(m0Var, arrayList)) {
            return f1184b;
        }
        m0 m0Var2 = f1185c;
        if (m0Var2 != null && a(m0Var2, arrayList)) {
            return f1185c;
        }
        if (f1184b == null && f1185c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static Object a(m0 m0Var, Fragment fragment, Fragment fragment2, boolean z) {
        Object objP = null;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            Fragment.b bVar = fragment2.K;
            if (bVar != null) {
                Object objP2 = bVar.k;
                if (objP2 == Fragment.V) {
                    objP2 = fragment2.p();
                }
                objP = objP2;
            }
        } else {
            objP = fragment.p();
        }
        return m0Var.c(m0Var.b(objP));
    }

    public static Object a(m0 m0Var, Fragment fragment, boolean z) {
        Object objK = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            Fragment.b bVar = fragment.K;
            if (bVar != null && (objK = bVar.i) == Fragment.V) {
                objK = fragment.l();
            }
        } else {
            objK = fragment.k();
        }
        return m0Var.b(objK);
    }

    public static Object a(m0 m0Var, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        Boolean bool;
        Boolean bool2;
        boolean zBooleanValue = true;
        if (obj != null && obj2 != null && fragment != null) {
            if (z) {
                Fragment.b bVar = fragment.K;
                if (bVar != null && (bool2 = bVar.l) != null) {
                    zBooleanValue = bool2.booleanValue();
                }
            } else {
                Fragment.b bVar2 = fragment.K;
                if (bVar2 != null && (bool = bVar2.m) != null) {
                    zBooleanValue = bool.booleanValue();
                }
            }
        }
        return zBooleanValue ? m0Var.b(obj2, obj, obj3) : m0Var.a(obj2, obj, obj3);
    }

    public static ArrayList<View> a(m0 m0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.H;
        if (view2 != null) {
            m0Var.a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        m0Var.a(obj, arrayList2);
        return arrayList2;
    }

    public static void a(Fragment fragment, Fragment fragment2, boolean z, c.e.a<String, View> aVar, boolean z2) {
        if (z) {
            Fragment.b bVar = fragment2.K;
        } else {
            Fragment.b bVar2 = fragment.K;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0074  */
    /* JADX WARN: Code duplicated, block: B:60:0x0076  */
    /* JADX WARN: Code duplicated, block: B:62:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x007d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0080  */
    /* JADX WARN: Code duplicated, block: B:68:0x0088  */
    /* JADX WARN: Code duplicated, block: B:69:0x008a  */
    public static void a(c.k.d.a aVar, a0.a aVar2, SparseArray<b> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        View view;
        boolean z7;
        Fragment fragment = aVar2.f1146b;
        if (fragment == null || (i = fragment.x) == 0) {
            return;
        }
        int i2 = z ? a[aVar2.a] : aVar2.a;
        boolean z8 = false;
        if (i2 == 1) {
            if (z2) {
                z3 = fragment.L;
            } else if (!fragment.l || fragment.z) {
                z3 = false;
            } else {
                z3 = true;
            }
            z4 = true;
            z8 = z3;
            z5 = false;
            z6 = false;
        } else if (i2 == 3) {
            boolean z9 = fragment.l;
            if (z2 ? !z9 || fragment.z : z9 || (view = fragment.H) == null || view.getVisibility() != 0 || fragment.N < 0.0f) {
                z7 = false;
            } else {
                z7 = true;
            }
            z6 = z7;
            z5 = true;
            z4 = false;
        } else if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 6) {
                    if (i2 != 7) {
                        z3 = false;
                        z4 = false;
                    } else {
                        if (z2) {
                            z3 = fragment.L;
                        } else {
                            if (fragment.l) {
                            }
                            z3 = false;
                        }
                        z4 = true;
                    }
                }
                boolean z10 = fragment.l;
                if (z2) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                z6 = z7;
                z5 = true;
                z4 = false;
            } else {
                if (!z2) {
                    z3 = fragment.z;
                } else if (fragment.M && !fragment.z && fragment.l) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = true;
            }
            z8 = z3;
            z5 = false;
            z6 = false;
        } else {
            if (!z2 ? !(!fragment.l || fragment.z) : fragment.M && fragment.l && fragment.z) {
                z7 = false;
            } else {
                z7 = true;
            }
            z6 = z7;
            z5 = true;
            z4 = false;
        }
        b bVar = sparseArray.get(i);
        if (z8) {
            if (bVar == null) {
                b bVar2 = new b();
                sparseArray.put(i, bVar2);
                bVar = bVar2;
            }
            bVar.a = fragment;
            bVar.f1186b = z;
            bVar.f1187c = aVar;
        }
        if (!z2 && z4) {
            if (bVar != null && bVar.f1188d == fragment) {
                bVar.f1188d = null;
            }
            r rVar = aVar.r;
            if (fragment.f187b < 1 && rVar.m >= 1 && !aVar.p) {
                rVar.l(fragment);
                rVar.a(fragment, 1);
            }
        }
        if (z6 && (bVar == null || bVar.f1188d == null)) {
            if (bVar == null) {
                b bVar3 = new b();
                sparseArray.put(i, bVar3);
                bVar = bVar3;
            }
            bVar.f1188d = fragment;
            bVar.f1189e = z;
            bVar.f = aVar;
        }
        if (z2 || !z5 || bVar == null || bVar.a != fragment) {
            return;
        }
        bVar.a = null;
    }

    public static void a(m0 m0Var, Object obj, Object obj2, c.e.a<String, View> aVar, boolean z, c.k.d.a aVar2) {
        ArrayList<String> arrayList = aVar2.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z ? aVar2.o : aVar2.n).get(0));
        m0Var.c(obj, view);
        if (obj2 != null) {
            m0Var.c(obj2, view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0244 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x0271 A[LOOP:6: B:109:0x026f->B:110:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:121:0x02dc A[LOOP:8: B:117:0x02c6->B:121:0x02dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0242  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(r rVar, ArrayList<c.k.d.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, a aVar) {
        SparseArray sparseArray;
        int i3;
        int i4;
        Fragment fragment;
        Fragment fragment2;
        m0 m0VarA;
        ArrayList<View> arrayList3;
        Object obj;
        ArrayList<View> arrayList4;
        Object obj2;
        Object obj3;
        Fragment fragment3;
        ArrayList<View> arrayList5;
        boolean z2;
        Fragment fragment4;
        Rect rect;
        Fragment fragment5;
        Fragment fragment6;
        m0 m0VarA2;
        Fragment fragment7;
        Object obj4;
        ArrayList<View> arrayListA;
        ArrayList<View> arrayListA2;
        Object objA;
        ArrayList arrayList6;
        int size;
        int i5;
        int size2;
        ArrayList arrayList7;
        int i6;
        View view;
        String strR;
        c.e.a aVar2;
        String str;
        int i7;
        View view2;
        Rect rect2;
        r rVar2 = rVar;
        ArrayList<c.k.d.a> arrayList8 = arrayList;
        ArrayList<Boolean> arrayList9 = arrayList2;
        int i8 = i2;
        boolean z3 = z;
        if (rVar2.m < 1) {
            return;
        }
        SparseArray sparseArray2 = new SparseArray();
        for (int i9 = i; i9 < i8; i9++) {
            c.k.d.a aVar3 = arrayList8.get(i9);
            if (!arrayList9.get(i9).booleanValue()) {
                int size3 = aVar3.a.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    a(aVar3, aVar3.a.get(i10), (SparseArray<b>) sparseArray2, false, z3);
                }
            } else if (aVar3.r.o.d()) {
                for (int size4 = aVar3.a.size() - 1; size4 >= 0; size4--) {
                    a(aVar3, aVar3.a.get(size4), (SparseArray<b>) sparseArray2, true, z3);
                }
            }
        }
        if (sparseArray2.size() != 0) {
            View view3 = new View(rVar2.n.f1213c);
            int size5 = sparseArray2.size();
            int i11 = 0;
            while (i11 < size5) {
                int iKeyAt = sparseArray2.keyAt(i11);
                c.e.a aVar4 = new c.e.a();
                int i12 = i8 - 1;
                while (i12 >= i) {
                    c.k.d.a aVar5 = arrayList8.get(i12);
                    if (aVar5.b(iKeyAt)) {
                        boolean zBooleanValue = arrayList9.get(i12).booleanValue();
                        ArrayList<String> arrayList10 = aVar5.n;
                        if (arrayList10 != null) {
                            int size6 = arrayList10.size();
                            ArrayList<String> arrayList11 = aVar5.n;
                            ArrayList<String> arrayList12 = aVar5.o;
                            if (!zBooleanValue) {
                                arrayList12 = arrayList11;
                                arrayList11 = arrayList12;
                            }
                            int i13 = 0;
                            while (i13 < size6) {
                                String str2 = arrayList12.get(i13);
                                String str3 = arrayList11.get(i13);
                                int i14 = size6;
                                String str4 = (String) aVar4.remove(str3);
                                if (str4 != null) {
                                    aVar4.put(str2, str4);
                                } else {
                                    aVar4.put(str2, str3);
                                }
                                i13++;
                                size6 = i14;
                            }
                        }
                    }
                    i12--;
                    arrayList8 = arrayList;
                    arrayList9 = arrayList2;
                }
                b bVar = (b) sparseArray2.valueAt(i11);
                if (z3) {
                    ViewGroup viewGroup = rVar2.o.d() ? (ViewGroup) rVar2.o.a(iKeyAt) : null;
                    if (viewGroup == null || (m0VarA2 = a((fragment6 = bVar.f1188d), (fragment5 = bVar.a))) == null) {
                        sparseArray = sparseArray2;
                        i3 = i11;
                        i4 = size5;
                    } else {
                        boolean z4 = bVar.f1186b;
                        boolean z5 = bVar.f1189e;
                        ArrayList<View> arrayList13 = new ArrayList<>();
                        ArrayList<View> arrayList14 = new ArrayList<>();
                        sparseArray = sparseArray2;
                        Object objA2 = a(m0VarA2, fragment5, z4);
                        Object objB = b(m0VarA2, fragment6, z5);
                        Fragment fragment8 = bVar.a;
                        i3 = i11;
                        Fragment fragment9 = bVar.f1188d;
                        i4 = size5;
                        if (fragment8 != null) {
                            fragment8.D().setVisibility(0);
                        }
                        if (fragment8 == null || fragment9 == null) {
                            fragment7 = fragment5;
                            z4 = z4;
                        } else {
                            boolean z6 = bVar.f1186b;
                            Object objA3 = aVar4.isEmpty() ? null : a(m0VarA2, fragment8, fragment9, z6);
                            c.e.a<String, View> aVarB = b(m0VarA2, aVar4, objA3, bVar);
                            fragment7 = fragment5;
                            c.e.a<String, View> aVarA = a(m0VarA2, (c.e.a<String, String>) aVar4, objA3, bVar);
                            if (aVar4.isEmpty()) {
                                if (aVarB != null) {
                                    aVarB.clear();
                                }
                                if (aVarA != null) {
                                    aVarA.clear();
                                }
                                obj4 = null;
                            } else {
                                a(arrayList14, aVarB, aVar4.keySet());
                                a(arrayList13, aVarA, (Collection<String>) aVar4.values());
                                obj4 = objA3;
                            }
                            if (objA2 != null || objB != null || obj4 != null) {
                                a(fragment8, fragment9, z6, aVarB, true);
                                if (obj4 != null) {
                                    arrayList13.add(view3);
                                    m0VarA2.b(obj4, view3, arrayList14);
                                    a(m0VarA2, obj4, objB, aVarB, bVar.f1189e, bVar.f);
                                    Rect rect3 = new Rect();
                                    View viewA = a(aVarA, bVar, objA2, z6);
                                    if (viewA != null) {
                                        m0VarA2.a(objA2, rect3);
                                    }
                                    view2 = viewA;
                                    rect2 = rect3;
                                } else {
                                    view2 = null;
                                    rect2 = null;
                                }
                                c.h.l.m.a(viewGroup, new f0(fragment8, fragment9, z6, aVarA, view2, m0VarA2, rect2));
                            }
                            if (objA2 == null || obj4 != null || objB != null) {
                                arrayListA = a(m0VarA2, objB, fragment6, arrayList14, view3);
                                Fragment fragment10 = fragment7;
                                arrayListA2 = a(m0VarA2, objA2, fragment10, arrayList13, view3);
                                a(arrayListA2, 4);
                                objA = a(m0VarA2, objA2, objB, obj4, fragment10, z4);
                                if (fragment6 != null && arrayListA != null && (arrayListA.size() > 0 || arrayList14.size() > 0)) {
                                    c.h.h.a aVar6 = new c.h.h.a();
                                    r.b bVar2 = (r.b) aVar;
                                    bVar2.b(fragment6, aVar6);
                                    m0VarA2.a(fragment6, objA, aVar6, new b0(bVar2, fragment6, aVar6));
                                }
                                if (objA != null) {
                                    if (fragment6 != null && objB != null && fragment6.l && fragment6.z && fragment6.M) {
                                        fragment6.a(true);
                                        m0VarA2.a(objB, fragment6.H, arrayListA);
                                        c.h.l.m.a(fragment6.G, new c0(arrayListA));
                                    }
                                    arrayList6 = new ArrayList();
                                    size = arrayList13.size();
                                    for (i5 = 0; i5 < size; i5++) {
                                        View view4 = arrayList13.get(i5);
                                        arrayList6.add(c.h.l.p.r(view4));
                                        c.h.l.p.a(view4, (String) null);
                                    }
                                    m0VarA2.a(objA, objA2, arrayListA2, objB, arrayListA, obj4, arrayList13);
                                    m0VarA2.a(viewGroup, objA);
                                    size2 = arrayList13.size();
                                    arrayList7 = new ArrayList();
                                    i6 = 0;
                                    while (i6 < size2) {
                                        view = arrayList14.get(i6);
                                        strR = c.h.l.p.r(view);
                                        arrayList7.add(strR);
                                        if (strR == null) {
                                            aVar2 = aVar4;
                                        } else {
                                            c.h.l.p.a(view, (String) null);
                                            aVar2 = aVar4;
                                            str = (String) aVar2.get(strR);
                                            for (i7 = 0; i7 < size2; i7++) {
                                                if (str.equals(arrayList6.get(i7))) {
                                                    c.h.l.p.a(arrayList13.get(i7), strR);
                                                    break;
                                                }
                                            }
                                        }
                                        i6++;
                                        aVar4 = aVar2;
                                    }
                                    c.h.l.m.a(viewGroup, new j0(m0VarA2, size2, arrayList13, arrayList6, arrayList14, arrayList7));
                                    a(arrayListA2, 0);
                                    m0VarA2.b(obj4, arrayList14, arrayList13);
                                }
                            }
                        }
                        obj4 = null;
                        if (objA2 == null) {
                            arrayListA = a(m0VarA2, objB, fragment6, arrayList14, view3);
                            Fragment fragment11 = fragment7;
                            arrayListA2 = a(m0VarA2, objA2, fragment11, arrayList13, view3);
                            a(arrayListA2, 4);
                            objA = a(m0VarA2, objA2, objB, obj4, fragment11, z4);
                            if (fragment6 != null) {
                                c.h.h.a aVar7 = new c.h.h.a();
                                r.b bVar3 = (r.b) aVar;
                                bVar3.b(fragment6, aVar7);
                                m0VarA2.a(fragment6, objA, aVar7, new b0(bVar3, fragment6, aVar7));
                            }
                            if (objA != null) {
                                if (fragment6 != null) {
                                    fragment6.a(true);
                                    m0VarA2.a(objB, fragment6.H, arrayListA);
                                    c.h.l.m.a(fragment6.G, new c0(arrayListA));
                                }
                                arrayList6 = new ArrayList();
                                size = arrayList13.size();
                                while (i5 < size) {
                                    View view5 = arrayList13.get(i5);
                                    arrayList6.add(c.h.l.p.r(view5));
                                    c.h.l.p.a(view5, (String) null);
                                }
                                m0VarA2.a(objA, objA2, arrayListA2, objB, arrayListA, obj4, arrayList13);
                                m0VarA2.a(viewGroup, objA);
                                size2 = arrayList13.size();
                                arrayList7 = new ArrayList();
                                i6 = 0;
                                while (i6 < size2) {
                                    view = arrayList14.get(i6);
                                    strR = c.h.l.p.r(view);
                                    arrayList7.add(strR);
                                    if (strR == null) {
                                        aVar2 = aVar4;
                                    } else {
                                        c.h.l.p.a(view, (String) null);
                                        aVar2 = aVar4;
                                        str = (String) aVar2.get(strR);
                                        while (i7 < size2) {
                                            if (str.equals(arrayList6.get(i7))) {
                                                c.h.l.p.a(arrayList13.get(i7), strR);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                    i6++;
                                    aVar4 = aVar2;
                                }
                                c.h.l.m.a(viewGroup, new j0(m0VarA2, size2, arrayList13, arrayList6, arrayList14, arrayList7));
                                a(arrayListA2, 0);
                                m0VarA2.b(obj4, arrayList14, arrayList13);
                            }
                        } else {
                            arrayListA = a(m0VarA2, objB, fragment6, arrayList14, view3);
                            Fragment fragment12 = fragment7;
                            arrayListA2 = a(m0VarA2, objA2, fragment12, arrayList13, view3);
                            a(arrayListA2, 4);
                            objA = a(m0VarA2, objA2, objB, obj4, fragment12, z4);
                            if (fragment6 != null) {
                                c.h.h.a aVar8 = new c.h.h.a();
                                r.b bVar4 = (r.b) aVar;
                                bVar4.b(fragment6, aVar8);
                                m0VarA2.a(fragment6, objA, aVar8, new b0(bVar4, fragment6, aVar8));
                            }
                            if (objA != null) {
                                if (fragment6 != null) {
                                    fragment6.a(true);
                                    m0VarA2.a(objB, fragment6.H, arrayListA);
                                    c.h.l.m.a(fragment6.G, new c0(arrayListA));
                                }
                                arrayList6 = new ArrayList();
                                size = arrayList13.size();
                                while (i5 < size) {
                                    View view6 = arrayList13.get(i5);
                                    arrayList6.add(c.h.l.p.r(view6));
                                    c.h.l.p.a(view6, (String) null);
                                }
                                m0VarA2.a(objA, objA2, arrayListA2, objB, arrayListA, obj4, arrayList13);
                                m0VarA2.a(viewGroup, objA);
                                size2 = arrayList13.size();
                                arrayList7 = new ArrayList();
                                i6 = 0;
                                while (i6 < size2) {
                                    view = arrayList14.get(i6);
                                    strR = c.h.l.p.r(view);
                                    arrayList7.add(strR);
                                    if (strR == null) {
                                        aVar2 = aVar4;
                                    } else {
                                        c.h.l.p.a(view, (String) null);
                                        aVar2 = aVar4;
                                        str = (String) aVar2.get(strR);
                                        while (i7 < size2) {
                                            if (str.equals(arrayList6.get(i7))) {
                                                c.h.l.p.a(arrayList13.get(i7), strR);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                    i6++;
                                    aVar4 = aVar2;
                                }
                                c.h.l.m.a(viewGroup, new j0(m0VarA2, size2, arrayList13, arrayList6, arrayList14, arrayList7));
                                a(arrayListA2, 0);
                                m0VarA2.b(obj4, arrayList14, arrayList13);
                            }
                        }
                    }
                } else {
                    sparseArray = sparseArray2;
                    i3 = i11;
                    i4 = size5;
                    ViewGroup viewGroup2 = rVar.o.d() ? (ViewGroup) rVar.o.a(iKeyAt) : null;
                    if (viewGroup2 != null && (m0VarA = a((fragment2 = bVar.f1188d), (fragment = bVar.a))) != null) {
                        boolean z7 = bVar.f1186b;
                        boolean z8 = bVar.f1189e;
                        Object objA4 = a(m0VarA, fragment, z7);
                        Object objB2 = b(m0VarA, fragment2, z8);
                        ArrayList<View> arrayList15 = new ArrayList<>();
                        ArrayList<View> arrayList16 = new ArrayList<>();
                        Fragment fragment13 = bVar.a;
                        Fragment fragment14 = bVar.f1188d;
                        if (fragment13 == null || fragment14 == null) {
                            arrayList3 = arrayList15;
                            obj = null;
                            arrayList4 = arrayList16;
                            obj2 = null;
                        } else {
                            boolean z9 = bVar.f1186b;
                            Object objA5 = aVar4.isEmpty() ? null : a(m0VarA, fragment13, fragment14, z9);
                            c.e.a<String, View> aVarB2 = b(m0VarA, aVar4, objA5, bVar);
                            if (aVar4.isEmpty()) {
                                obj3 = null;
                            } else {
                                arrayList15.addAll(aVarB2.values());
                                obj3 = objA5;
                            }
                            if (objA4 == null && objB2 == null && obj3 == null) {
                                arrayList3 = arrayList15;
                                obj = null;
                                arrayList4 = arrayList16;
                                obj2 = null;
                            } else {
                                a(fragment13, fragment14, z9, aVarB2, true);
                                if (obj3 != null) {
                                    rect = new Rect();
                                    m0VarA.b(obj3, view3, arrayList15);
                                    fragment3 = fragment13;
                                    arrayList5 = arrayList16;
                                    z2 = z9;
                                    fragment4 = fragment14;
                                    a(m0VarA, obj3, objB2, aVarB2, bVar.f1189e, bVar.f);
                                    if (objA4 != null) {
                                        m0VarA.a(objA4, rect);
                                    }
                                } else {
                                    fragment3 = fragment13;
                                    arrayList5 = arrayList16;
                                    z2 = z9;
                                    fragment4 = fragment14;
                                    rect = null;
                                }
                                ArrayList<View> arrayList17 = arrayList5;
                                arrayList3 = arrayList15;
                                obj = null;
                                arrayList4 = arrayList17;
                                c.h.l.m.a(viewGroup2, new g0(m0VarA, aVar4, obj3, bVar, arrayList17, view3, fragment3, fragment4, z2, arrayList3, objA4, rect));
                                obj2 = obj3;
                            }
                        }
                        if (objA4 != null || obj2 != null || objB2 != null) {
                            ArrayList<View> arrayList18 = arrayList3;
                            ArrayList<View> arrayListA3 = a(m0VarA, objB2, fragment2, arrayList18, view3);
                            if (arrayListA3 != null && !arrayListA3.isEmpty()) {
                                obj = objB2;
                            }
                            m0VarA.a(objA4, view3);
                            Object objA6 = a(m0VarA, objA4, obj, obj2, fragment, bVar.f1186b);
                            if (fragment2 != null && arrayListA3 != null && (arrayListA3.size() > 0 || arrayList18.size() > 0)) {
                                c.h.h.a aVar9 = new c.h.h.a();
                                r.b bVar5 = (r.b) aVar;
                                bVar5.b(fragment2, aVar9);
                                m0VarA.a(fragment2, objA6, aVar9, new d0(bVar5, fragment2, aVar9));
                            }
                            if (objA6 != null) {
                                ArrayList<View> arrayList19 = new ArrayList<>();
                                m0VarA.a(objA6, objA4, arrayList19, obj, arrayListA3, obj2, arrayList4);
                                c.h.l.m.a(viewGroup2, new e0(objA4, m0VarA, view3, fragment, arrayList4, arrayList19, arrayListA3, obj));
                                ArrayList<View> arrayList20 = arrayList4;
                                c.h.l.m.a(viewGroup2, new k0(m0VarA, arrayList20, aVar4));
                                m0VarA.a(viewGroup2, objA6);
                                c.h.l.m.a(viewGroup2, new l0(m0VarA, arrayList20, aVar4));
                            }
                        }
                    }
                    i11 = i3 + 1;
                    rVar2 = rVar;
                    arrayList8 = arrayList;
                    arrayList9 = arrayList2;
                    i8 = i2;
                    z3 = z;
                    size5 = i4;
                    sparseArray2 = sparseArray;
                }
                i3 = i3;
                i4 = i4;
                i11 = i3 + 1;
                rVar2 = rVar;
                arrayList8 = arrayList;
                arrayList9 = arrayList2;
                i8 = i2;
                z3 = z;
                size5 = i4;
                sparseArray2 = sparseArray;
            }
        }
    }

    public static void a(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    public static void a(ArrayList<View> arrayList, c.e.a<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.f854d - 1; i >= 0; i--) {
            View viewE = aVar.e(i);
            if (collection.contains(c.h.l.p.r(viewE))) {
                arrayList.add(viewE);
            }
        }
    }

    public static boolean a(m0 m0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m0Var.a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static c.e.a<String, View> b(m0 m0Var, c.e.a<String, String> aVar, Object obj, b bVar) {
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = bVar.f1188d;
        c.e.a<String, View> aVar2 = new c.e.a<>();
        m0Var.a((Map<String, View>) aVar2, fragment.D());
        c.k.d.a aVar3 = bVar.f;
        ArrayList<String> arrayList = bVar.f1189e ? aVar3.o : aVar3.n;
        if (arrayList != null) {
            c.e.i.a((Map) aVar2, (Collection<?>) arrayList);
        }
        c.e.i.a((Map) aVar, (Collection<?>) aVar2.keySet());
        return aVar2;
    }

    public static Object b(m0 m0Var, Fragment fragment, boolean z) {
        Object objL = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            Fragment.b bVar = fragment.K;
            if (bVar != null && (objL = bVar.g) == Fragment.V) {
                objL = fragment.k();
            }
        } else {
            objL = fragment.l();
        }
        return m0Var.b(objL);
    }
}
