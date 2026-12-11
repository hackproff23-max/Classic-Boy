package c.w.a.a;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public class d implements TypeEvaluator<c.h.f.c[]> {
    public c.h.f.c[] a;

    @Override // android.animation.TypeEvaluator
    public c.h.f.c[] evaluate(float f, c.h.f.c[] cVarArr, c.h.f.c[] cVarArr2) {
        c.h.f.c[] cVarArr3 = cVarArr;
        c.h.f.c[] cVarArr4 = cVarArr2;
        if (!b.a.a.a.a.a(cVarArr3, cVarArr4)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
        if (!b.a.a.a.a.a(this.a, cVarArr3)) {
            this.a = b.a.a.a.a.a(cVarArr3);
        }
        for (int i = 0; i < cVarArr3.length; i++) {
            c.h.f.c cVar = this.a[i];
            c.h.f.c cVar2 = cVarArr3[i];
            c.h.f.c cVar3 = cVarArr4[i];
            if (cVar == null) {
                throw null;
            }
            cVar.a = cVar2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = cVar2.f993b;
                if (i2 < fArr.length) {
                    cVar.f993b[i2] = (cVar3.f993b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
        }
        return this.a;
    }
}
