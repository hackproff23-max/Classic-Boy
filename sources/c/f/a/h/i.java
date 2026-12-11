package c.f.a.h;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static boolean[] a = new boolean[3];

    public static void a(d dVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        c[] cVarArr = dVar.A;
        cVarArr[i3].a.f = dVar.D.s.a;
        cVarArr[i3].a.g = i2;
        cVarArr[i3].a.f917b = 1;
        cVarArr[i4].a.f = cVarArr[i3].a;
        cVarArr[i4].a.g = dVar.c(i);
        dVar.A[i4].a.f917b = 1;
    }

    public static boolean a(d dVar, int i) {
        d.a[] aVarArr = dVar.C;
        if (aVarArr[i] != d.a.MATCH_CONSTRAINT) {
            return false;
        }
        if (dVar.G != 0.0f) {
            d.a aVar = aVarArr[i != 0 ? (char) 0 : (char) 1];
            d.a aVar2 = d.a.MATCH_CONSTRAINT;
            return false;
        }
        if (i == 0) {
            if (dVar.f904e != 0 || dVar.h != 0 || dVar.i != 0) {
                return false;
            }
        } else if (dVar.f != 0 || dVar.k != 0 || dVar.l != 0) {
            return false;
        }
        return true;
    }
}
