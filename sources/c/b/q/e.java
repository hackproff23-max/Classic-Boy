package c.b.q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public final View a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v0 f653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v0 f654e;
    public v0 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f652c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f651b = j.a();

    public e(View view) {
        this.a = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 ? i == 21 : this.f653d != null) {
                if (this.f == null) {
                    this.f = new v0();
                }
                v0 v0Var = this.f;
                PorterDuff.Mode supportBackgroundTintMode = null;
                v0Var.a = null;
                v0Var.f749d = false;
                v0Var.f747b = null;
                v0Var.f748c = false;
                ColorStateList colorStateListE = c.h.l.p.e(this.a);
                if (colorStateListE != null) {
                    v0Var.f749d = true;
                    v0Var.a = colorStateListE;
                }
                View view = this.a;
                if (Build.VERSION.SDK_INT >= 21) {
                    supportBackgroundTintMode = view.getBackgroundTintMode();
                } else if (view instanceof c.h.l.o) {
                    supportBackgroundTintMode = ((c.h.l.o) view).getSupportBackgroundTintMode();
                }
                if (supportBackgroundTintMode != null) {
                    v0Var.f748c = true;
                    v0Var.f747b = supportBackgroundTintMode;
                }
                if (v0Var.f749d || v0Var.f748c) {
                    j.a(background, v0Var, this.a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.f654e;
            if (v0Var2 != null) {
                j.a(background, v0Var2, this.a.getDrawableState());
                return;
            }
            v0 v0Var3 = this.f653d;
            if (v0Var3 != null) {
                j.a(background, v0Var3, this.a.getDrawableState());
            }
        }
    }

    public void a(int i) {
        this.f652c = i;
        j jVar = this.f651b;
        a(jVar != null ? jVar.b(this.a.getContext(), i) : null);
        a();
    }

    public void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f653d == null) {
                this.f653d = new v0();
            }
            v0 v0Var = this.f653d;
            v0Var.a = colorStateList;
            v0Var.f749d = true;
        } else {
            this.f653d = null;
        }
        a();
    }

    public void a(PorterDuff.Mode mode) {
        if (this.f654e == null) {
            this.f654e = new v0();
        }
        v0 v0Var = this.f654e;
        v0Var.f747b = mode;
        v0Var.f748c = true;
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(AttributeSet attributeSet, int i) {
        x0 x0VarA = x0.a(this.a.getContext(), attributeSet, c.b.j.ViewBackgroundHelper, i, 0);
        View view = this.a;
        c.h.l.p.a(view, view.getContext(), c.b.j.ViewBackgroundHelper, attributeSet, x0VarA.f768b, i, 0);
        try {
            if (x0VarA.f(c.b.j.ViewBackgroundHelper_android_background)) {
                this.f652c = x0VarA.g(c.b.j.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListB = this.f651b.b(this.a.getContext(), this.f652c);
                if (colorStateListB != null) {
                    a(colorStateListB);
                }
            }
            if (x0VarA.f(c.b.j.ViewBackgroundHelper_backgroundTint)) {
                View view2 = this.a;
                ColorStateList colorStateListA = x0VarA.a(c.b.j.ViewBackgroundHelper_backgroundTint);
                if (Build.VERSION.SDK_INT >= 21) {
                    view2.setBackgroundTintList(colorStateListA);
                    if (Build.VERSION.SDK_INT == 21) {
                        Drawable background = view2.getBackground();
                        boolean z = (view2.getBackgroundTintList() == null && view2.getBackgroundTintMode() == null) ? false : true;
                        if (background != null && z) {
                            if (background.isStateful()) {
                                background.setState(view2.getDrawableState());
                            }
                            view2.setBackground(background);
                        }
                    }
                } else if (view2 instanceof c.h.l.o) {
                    ((c.h.l.o) view2).setSupportBackgroundTintList(colorStateListA);
                }
            }
            if (x0VarA.f(c.b.j.ViewBackgroundHelper_backgroundTintMode)) {
                View view3 = this.a;
                PorterDuff.Mode modeA = e0.a(x0VarA.d(c.b.j.ViewBackgroundHelper_backgroundTintMode, -1), null);
                if (Build.VERSION.SDK_INT >= 21) {
                    view3.setBackgroundTintMode(modeA);
                    if (Build.VERSION.SDK_INT == 21) {
                        Drawable background2 = view3.getBackground();
                        boolean z2 = (view3.getBackgroundTintList() == null && view3.getBackgroundTintMode() == null) ? false : true;
                        if (background2 != null && z2) {
                            if (background2.isStateful()) {
                                background2.setState(view3.getDrawableState());
                            }
                            view3.setBackground(background2);
                        }
                    }
                } else if (view3 instanceof c.h.l.o) {
                    ((c.h.l.o) view3).setSupportBackgroundTintMode(modeA);
                }
            }
        } finally {
            x0VarA.f768b.recycle();
        }
    }

    public ColorStateList b() {
        v0 v0Var = this.f654e;
        if (v0Var != null) {
            return v0Var.a;
        }
        return null;
    }

    public void b(ColorStateList colorStateList) {
        if (this.f654e == null) {
            this.f654e = new v0();
        }
        v0 v0Var = this.f654e;
        v0Var.a = colorStateList;
        v0Var.f749d = true;
        a();
    }

    public PorterDuff.Mode c() {
        v0 v0Var = this.f654e;
        if (v0Var != null) {
            return v0Var.f747b;
        }
        return null;
    }

    public void d() {
        this.f652c = -1;
        a((ColorStateList) null);
        a();
    }
}
