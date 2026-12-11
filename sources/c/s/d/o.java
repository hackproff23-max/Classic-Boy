package c.s.d;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class o extends RecyclerView.z {
    public PointF k;
    public final DisplayMetrics l;
    public float n;
    public final LinearInterpolator i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator();
    public boolean m = false;
    public int o = 0;
    public int p = 0;

    public o(Context context) {
        this.l = context.getResources().getDisplayMetrics();
    }

    public float a(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    public void a() {
        this.p = 0;
        this.o = 0;
        this.k = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    @Override // androidx.recyclerview.widget.RecyclerView.z
    public void a(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        int i;
        int iA;
        int i2;
        PointF pointF = this.k;
        int iA2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i = 0;
            } else {
                i = f > 0.0f ? 1 : -1;
            }
        } else {
            i = 0;
        }
        RecyclerView.o oVar = this.f384c;
        if (oVar == null || !oVar.a()) {
            iA = 0;
        } else {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            iA = a(oVar.e(view) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, oVar.h(view) + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, oVar.k(), oVar.q - oVar.l(), i);
        }
        PointF pointF2 = this.k;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 == 0.0f) {
                i2 = 0;
            } else {
                i2 = f2 > 0.0f ? 1 : -1;
            }
        } else {
            i2 = 0;
        }
        RecyclerView.o oVar2 = this.f384c;
        if (oVar2 != null && oVar2.b()) {
            RecyclerView.p pVar2 = (RecyclerView.p) view.getLayoutParams();
            iA2 = a(oVar2.i(view) - ((ViewGroup.MarginLayoutParams) pVar2).topMargin, oVar2.d(view) + ((ViewGroup.MarginLayoutParams) pVar2).bottomMargin, oVar2.m(), oVar2.r - oVar2.j(), i2);
        }
        int iC = c((int) Math.sqrt((iA2 * iA2) + (iA * iA)));
        if (iC > 0) {
            aVar.a(-iA, -iA2, iC, this.j);
        }
    }

    public void a(RecyclerView.z.a aVar) {
        PointF pointFA = a(this.a);
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.f389d = this.a;
            b();
            return;
        }
        float f = pointFA.x;
        float f2 = pointFA.y;
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = pointFA.x / fSqrt;
        pointFA.x = f3;
        float f4 = pointFA.y / fSqrt;
        pointFA.y = f4;
        this.k = pointFA;
        this.o = (int) (f3 * 10000.0f);
        this.p = (int) (f4 * 10000.0f);
        aVar.a((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (d(10000) * 1.2f), this.i);
    }

    public int c(int i) {
        double d2 = d(i);
        Double.isNaN(d2);
        return (int) Math.ceil(d2 / 0.3356d);
    }

    public int d(int i) {
        float fAbs = Math.abs(i);
        if (!this.m) {
            this.n = a(this.l);
            this.m = true;
        }
        return (int) Math.ceil(fAbs * this.n);
    }
}
