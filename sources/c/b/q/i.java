package c.b.q;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public final CompoundButton a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f677b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f678c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f679d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f680e = false;
    public boolean f;

    public i(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public int a(int i) {
        Drawable drawableA;
        return (Build.VERSION.SDK_INT >= 17 || (drawableA = b.a.a.a.a.a(this.a)) == null) ? i : i + drawableA.getIntrinsicWidth();
    }

    public void a() {
        Drawable drawableA = b.a.a.a.a.a(this.a);
        if (drawableA != null) {
            if (this.f679d || this.f680e) {
                Drawable drawableMutate = b.a.a.a.a.e(drawableA).mutate();
                if (this.f679d) {
                    b.a.a.a.a.a(drawableMutate, this.f677b);
                }
                if (this.f680e) {
                    b.a.a.a.a.a(drawableMutate, this.f678c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(AttributeSet attributeSet, int i) {
        boolean z;
        int iG;
        int iG2;
        x0 x0VarA = x0.a(this.a.getContext(), attributeSet, c.b.j.CompoundButton, i, 0);
        CompoundButton compoundButton = this.a;
        c.h.l.p.a(compoundButton, compoundButton.getContext(), c.b.j.CompoundButton, attributeSet, x0VarA.f768b, i, 0);
        try {
            if (!x0VarA.f(c.b.j.CompoundButton_buttonCompat) || (iG2 = x0VarA.g(c.b.j.CompoundButton_buttonCompat, 0)) == 0) {
                z = false;
            } else {
                try {
                    this.a.setButtonDrawable(c.b.l.a.a.c(this.a.getContext(), iG2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
            if (!z && x0VarA.f(c.b.j.CompoundButton_android_button) && (iG = x0VarA.g(c.b.j.CompoundButton_android_button, 0)) != 0) {
                this.a.setButtonDrawable(c.b.l.a.a.c(this.a.getContext(), iG));
            }
            if (x0VarA.f(c.b.j.CompoundButton_buttonTint)) {
                b.a.a.a.a.a(this.a, x0VarA.a(c.b.j.CompoundButton_buttonTint));
            }
            if (x0VarA.f(c.b.j.CompoundButton_buttonTintMode)) {
                CompoundButton compoundButton2 = this.a;
                PorterDuff.Mode modeA = e0.a(x0VarA.d(c.b.j.CompoundButton_buttonTintMode, -1), null);
                if (Build.VERSION.SDK_INT >= 21) {
                    compoundButton2.setButtonTintMode(modeA);
                } else if (compoundButton2 instanceof c.h.m.e) {
                    ((c.h.m.e) compoundButton2).setSupportButtonTintMode(modeA);
                }
            }
        } finally {
            x0VarA.f768b.recycle();
        }
    }
}
