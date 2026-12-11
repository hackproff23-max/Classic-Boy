package c.s.d;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends RecyclerView.l {
    public boolean g = true;

    public abstract boolean a(RecyclerView.d0 d0Var, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.f363b;
        if (d0Var2.p()) {
            int i5 = cVar.a;
            i2 = cVar.f363b;
            i = i5;
        } else {
            i = cVar2.a;
            i2 = cVar2.f363b;
        }
        k kVar = (k) this;
        if (d0Var == d0Var2) {
            return kVar.a(d0Var, i3, i4, i, i2);
        }
        float translationX = d0Var.a.getTranslationX();
        float translationY = d0Var.a.getTranslationY();
        float alpha = d0Var.a.getAlpha();
        kVar.e(d0Var);
        d0Var.a.setTranslationX(translationX);
        d0Var.a.setTranslationY(translationY);
        d0Var.a.setAlpha(alpha);
        kVar.e(d0Var2);
        d0Var2.a.setTranslationX(-((int) ((i - i3) - translationX)));
        d0Var2.a.setTranslationY(-((int) ((i2 - i4) - translationY)));
        d0Var2.a.setAlpha(0.0f);
        kVar.k.add(new k.a(d0Var, d0Var2, i3, i4, i, i2));
        return true;
    }
}
