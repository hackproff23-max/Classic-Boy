package c.d.a;

import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes.dex */
public class c implements f {
    @Override // c.d.a.f
    public float a(e eVar) {
        return i(eVar).f808b;
    }

    @Override // c.d.a.f
    public void a() {
    }

    @Override // c.d.a.f
    public void a(e eVar, float f) {
        eVar.a().setElevation(f);
    }

    @Override // c.d.a.f
    public void a(e eVar, ColorStateList colorStateList) {
        g gVarI = i(eVar);
        if (gVarI == null) {
            throw null;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVarI.f811e = colorStateList;
        colorStateList.getColorForState(gVarI.getState(), gVarI.f811e.getDefaultColor());
        throw null;
    }

    @Override // c.d.a.f
    public float b(e eVar) {
        return i(eVar).a;
    }

    @Override // c.d.a.f
    public void b(e eVar, float f) {
        g gVarI = i(eVar);
        if (f == gVarI.a) {
            return;
        }
        gVarI.a = f;
        gVarI.a(null);
        throw null;
    }

    @Override // c.d.a.f
    public float c(e eVar) {
        return i(eVar).a * 2.0f;
    }

    @Override // c.d.a.f
    public void c(e eVar, float f) {
        g gVarI = i(eVar);
        boolean zB = eVar.b();
        boolean zD = eVar.d();
        if (f != gVarI.f808b || gVarI.f809c != zB || gVarI.f810d != zD) {
            gVarI.f808b = f;
            gVarI.f809c = zB;
            gVarI.f810d = zD;
            gVarI.a(null);
            throw null;
        }
        if (!eVar.b()) {
            eVar.a(0, 0, 0, 0);
            return;
        }
        float f2 = i(eVar).f808b;
        float f3 = i(eVar).a;
        int iCeil = (int) Math.ceil(h.a(f2, f3, eVar.d()));
        int iCeil2 = (int) Math.ceil(h.b(f2, f3, eVar.d()));
        eVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // c.d.a.f
    public float d(e eVar) {
        return i(eVar).a * 2.0f;
    }

    @Override // c.d.a.f
    public void e(e eVar) {
        c(eVar, i(eVar).f808b);
    }

    @Override // c.d.a.f
    public ColorStateList f(e eVar) {
        return i(eVar).f811e;
    }

    @Override // c.d.a.f
    public void g(e eVar) {
        c(eVar, i(eVar).f808b);
    }

    @Override // c.d.a.f
    public float h(e eVar) {
        return eVar.a().getElevation();
    }

    public final g i(e eVar) {
        return (g) eVar.c();
    }
}
