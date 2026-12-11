package c.b.q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public final ImageView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v0 f705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v0 f706c;

    public m(ImageView imageView) {
        this.a = imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        ColorStateList supportImageTintList;
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 && i == 21) {
                if (this.f706c == null) {
                    this.f706c = new v0();
                }
                v0 v0Var = this.f706c;
                PorterDuff.Mode supportImageTintMode = null;
                v0Var.a = null;
                v0Var.f749d = false;
                v0Var.f747b = null;
                v0Var.f748c = false;
                ImageView imageView = this.a;
                if (Build.VERSION.SDK_INT >= 21) {
                    supportImageTintList = imageView.getImageTintList();
                } else {
                    supportImageTintList = imageView instanceof c.h.m.g ? ((c.h.m.g) imageView).getSupportImageTintList() : null;
                }
                if (supportImageTintList != null) {
                    v0Var.f749d = true;
                    v0Var.a = supportImageTintList;
                }
                ImageView imageView2 = this.a;
                if (Build.VERSION.SDK_INT >= 21) {
                    supportImageTintMode = imageView2.getImageTintMode();
                } else if (imageView2 instanceof c.h.m.g) {
                    supportImageTintMode = ((c.h.m.g) imageView2).getSupportImageTintMode();
                }
                if (supportImageTintMode != null) {
                    v0Var.f748c = true;
                    v0Var.f747b = supportImageTintMode;
                }
                if (v0Var.f749d || v0Var.f748c) {
                    j.a(drawable, v0Var, this.a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.f705b;
            if (v0Var2 != null) {
                j.a(drawable, v0Var2, this.a.getDrawableState());
            }
        }
    }

    public void a(int i) {
        if (i != 0) {
            Drawable drawableC = c.b.l.a.a.c(this.a.getContext(), i);
            if (drawableC != null) {
                e0.b(drawableC);
            }
            this.a.setImageDrawable(drawableC);
        } else {
            this.a.setImageDrawable(null);
        }
        a();
    }

    public void a(ColorStateList colorStateList) {
        if (this.f705b == null) {
            this.f705b = new v0();
        }
        v0 v0Var = this.f705b;
        v0Var.a = colorStateList;
        v0Var.f749d = true;
        a();
    }

    public void a(PorterDuff.Mode mode) {
        if (this.f705b == null) {
            this.f705b = new v0();
        }
        v0 v0Var = this.f705b;
        v0Var.f747b = mode;
        v0Var.f748c = true;
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        int iG;
        x0 x0VarA = x0.a(this.a.getContext(), attributeSet, c.b.j.AppCompatImageView, i, 0);
        ImageView imageView = this.a;
        c.h.l.p.a(imageView, imageView.getContext(), c.b.j.AppCompatImageView, attributeSet, x0VarA.f768b, i, 0);
        try {
            Drawable drawable3 = this.a.getDrawable();
            if (drawable3 == null && (iG = x0VarA.g(c.b.j.AppCompatImageView_srcCompat, -1)) != -1 && (drawable3 = c.b.l.a.a.c(this.a.getContext(), iG)) != null) {
                this.a.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                e0.b(drawable3);
            }
            if (x0VarA.f(c.b.j.AppCompatImageView_tint)) {
                ImageView imageView2 = this.a;
                ColorStateList colorStateListA = x0VarA.a(c.b.j.AppCompatImageView_tint);
                if (Build.VERSION.SDK_INT >= 21) {
                    imageView2.setImageTintList(colorStateListA);
                    if (Build.VERSION.SDK_INT == 21 && (drawable2 = imageView2.getDrawable()) != null && imageView2.getImageTintList() != null) {
                        if (drawable2.isStateful()) {
                            drawable2.setState(imageView2.getDrawableState());
                        }
                        imageView2.setImageDrawable(drawable2);
                    }
                } else if (imageView2 instanceof c.h.m.g) {
                    ((c.h.m.g) imageView2).setSupportImageTintList(colorStateListA);
                }
            }
            if (x0VarA.f(c.b.j.AppCompatImageView_tintMode)) {
                ImageView imageView3 = this.a;
                PorterDuff.Mode modeA = e0.a(x0VarA.d(c.b.j.AppCompatImageView_tintMode, -1), null);
                if (Build.VERSION.SDK_INT >= 21) {
                    imageView3.setImageTintMode(modeA);
                    if (Build.VERSION.SDK_INT == 21 && (drawable = imageView3.getDrawable()) != null && imageView3.getImageTintList() != null) {
                        if (drawable.isStateful()) {
                            drawable.setState(imageView3.getDrawableState());
                        }
                        imageView3.setImageDrawable(drawable);
                    }
                } else if (imageView3 instanceof c.h.m.g) {
                    ((c.h.m.g) imageView3).setSupportImageTintMode(modeA);
                }
            }
        } finally {
            x0VarA.f768b.recycle();
        }
    }

    public boolean b() {
        return Build.VERSION.SDK_INT < 21 || !(this.a.getBackground() instanceof RippleDrawable);
    }
}
