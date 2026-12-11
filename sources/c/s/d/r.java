package c.s.d;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {
    public r(RecyclerView.o oVar) {
        super(oVar, null);
    }

    @Override // c.s.d.t
    public int a() {
        return this.a.q;
    }

    @Override // c.s.d.t
    public int a(View view) {
        return this.a.h(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
    }

    @Override // c.s.d.t
    public void a(int i) {
        this.a.d(i);
    }

    @Override // c.s.d.t
    public int b() {
        RecyclerView.o oVar = this.a;
        return oVar.q - oVar.l();
    }

    @Override // c.s.d.t
    public int b(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.g(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // c.s.d.t
    public int c() {
        return this.a.l();
    }

    @Override // c.s.d.t
    public int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.f(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // c.s.d.t
    public int d() {
        return this.a.o;
    }

    @Override // c.s.d.t
    public int d(View view) {
        return this.a.e(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
    }

    @Override // c.s.d.t
    public int e() {
        return this.a.p;
    }

    @Override // c.s.d.t
    public int e(View view) {
        this.a.a(view, true, this.f1438c);
        return this.f1438c.right;
    }

    @Override // c.s.d.t
    public int f() {
        return this.a.k();
    }

    @Override // c.s.d.t
    public int f(View view) {
        this.a.a(view, true, this.f1438c);
        return this.f1438c.left;
    }

    @Override // c.s.d.t
    public int g() {
        RecyclerView.o oVar = this.a;
        return (oVar.q - oVar.k()) - this.a.l();
    }
}
