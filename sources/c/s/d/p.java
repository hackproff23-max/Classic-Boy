package c.s.d;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class p extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f1435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f1436e;

    public final int a(View view, t tVar) {
        return ((tVar.b(view) / 2) + tVar.d(view)) - ((tVar.g() / 2) + tVar.f());
    }

    public final int a(RecyclerView.o oVar, t tVar, int i, int i2) {
        int iMax;
        this.f1443b.fling(0, 0, i, i2, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
        int[] iArr = {this.f1443b.getFinalX(), this.f1443b.getFinalY()};
        int iD = oVar.d();
        float f = 1.0f;
        if (iD != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = RecyclerView.UNDEFINED_DURATION;
            for (int i5 = 0; i5 < iD; i5++) {
                View viewC = oVar.c(i5);
                int iJ = oVar.j(viewC);
                if (iJ != -1) {
                    if (iJ < i3) {
                        view = viewC;
                        i3 = iJ;
                    }
                    if (iJ > i4) {
                        view2 = viewC;
                        i4 = iJ;
                    }
                }
            }
            if (view != null && view2 != null && (iMax = Math.max(tVar.a(view), tVar.a(view2)) - Math.min(tVar.d(view), tVar.d(view2))) != 0) {
                f = (iMax * 1.0f) / ((i4 - i3) + 1);
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1]) / f);
    }

    @Override // c.s.d.w
    public View a(RecyclerView.o oVar) {
        t tVarB;
        if (oVar.b()) {
            tVarB = c(oVar);
        } else {
            if (!oVar.a()) {
                return null;
            }
            tVarB = b(oVar);
        }
        return a(oVar, tVarB);
    }

    public final View a(RecyclerView.o oVar, t tVar) {
        int iD = oVar.d();
        View view = null;
        if (iD == 0) {
            return null;
        }
        int iG = (tVar.g() / 2) + tVar.f();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iD; i2++) {
            View viewC = oVar.c(i2);
            int iAbs = Math.abs(((tVar.b(viewC) / 2) + tVar.d(viewC)) - iG);
            if (iAbs < i) {
                view = viewC;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // c.s.d.w
    public int[] a(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.a()) {
            iArr[0] = a(view, b(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.b()) {
            iArr[1] = a(view, c(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final t b(RecyclerView.o oVar) {
        t tVar = this.f1436e;
        if (tVar == null || tVar.a != oVar) {
            this.f1436e = new r(oVar);
        }
        return this.f1436e;
    }

    public final t c(RecyclerView.o oVar) {
        t tVar = this.f1435d;
        if (tVar == null || tVar.a != oVar) {
            this.f1435d = new s(oVar);
        }
        return this.f1435d;
    }
}
