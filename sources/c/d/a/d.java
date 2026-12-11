package c.d.a;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class d implements f {
    public final RectF a = new RectF();

    public class a implements h.a {
        public a() {
        }
    }

    @Override // c.d.a.f
    public float a(e eVar) {
        return i(eVar).f812b;
    }

    @Override // c.d.a.f
    public void a() {
        h.j = new a();
    }

    @Override // c.d.a.f
    public void a(e eVar, float f) {
        h hVarI = i(eVar);
        hVarI.a(f, hVarI.f812b);
    }

    @Override // c.d.a.f
    public void a(e eVar, ColorStateList colorStateList) {
        h hVarI = i(eVar);
        if (hVarI == null) {
            throw null;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVarI.f815e = colorStateList;
        colorStateList.getColorForState(hVarI.getState(), hVarI.f815e.getDefaultColor());
        throw null;
    }

    @Override // c.d.a.f
    public float b(e eVar) {
        return i(eVar).a;
    }

    @Override // c.d.a.f
    public void b(e eVar, float f) {
        h hVarI = i(eVar);
        if (hVarI == null) {
            throw null;
        }
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (hVarI.a != f2) {
            hVarI.a = f2;
            hVarI.f = true;
            hVarI.invalidateSelf();
        }
        j(eVar);
    }

    @Override // c.d.a.f
    public float c(e eVar) {
        h hVarI = i(eVar);
        float f = hVarI.f812b;
        float f2 = 0;
        return (((hVarI.f812b * 1.5f) + f2) * 2.0f) + (Math.max(f, ((f * 1.5f) / 2.0f) + hVarI.a + f2) * 2.0f);
    }

    @Override // c.d.a.f
    public void c(e eVar, float f) {
        h hVarI = i(eVar);
        hVarI.a(hVarI.f814d, f);
        j(eVar);
    }

    @Override // c.d.a.f
    public float d(e eVar) {
        h hVarI = i(eVar);
        float f = hVarI.f812b;
        float f2 = 0;
        return ((hVarI.f812b + f2) * 2.0f) + (Math.max(f, (f / 2.0f) + hVarI.a + f2) * 2.0f);
    }

    @Override // c.d.a.f
    public void e(e eVar) {
    }

    @Override // c.d.a.f
    public ColorStateList f(e eVar) {
        return i(eVar).f815e;
    }

    @Override // c.d.a.f
    public void g(e eVar) {
        h hVarI = i(eVar);
        hVarI.g = eVar.d();
        hVarI.invalidateSelf();
        j(eVar);
    }

    @Override // c.d.a.f
    public float h(e eVar) {
        return i(eVar).f814d;
    }

    public final h i(e eVar) {
        return (h) eVar.c();
    }

    public void j(e eVar) {
        Rect rect = new Rect();
        i(eVar).getPadding(rect);
        eVar.a((int) Math.ceil(d(eVar)), (int) Math.ceil(c(eVar)));
        eVar.a(rect.left, rect.top, rect.right, rect.bottom);
    }
}
