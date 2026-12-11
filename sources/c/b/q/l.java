package c.b.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
public class l extends ImageButton implements c.h.l.o, c.h.m.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f704c;

    public l(Context context) {
        this(context, null);
    }

    public l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.a.imageButtonStyle);
    }

    public l(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        s0.a(this, getContext());
        e eVar = new e(this);
        this.f703b = eVar;
        eVar.a(attributeSet, i);
        m mVar = new m(this);
        this.f704c = mVar;
        mVar.a(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f703b;
        if (eVar != null) {
            eVar.a();
        }
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f703b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f703b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // c.h.m.g
    public ColorStateList getSupportImageTintList() {
        v0 v0Var;
        m mVar = this.f704c;
        if (mVar == null || (v0Var = mVar.f705b) == null) {
            return null;
        }
        return v0Var.a;
    }

    @Override // c.h.m.g
    public PorterDuff.Mode getSupportImageTintMode() {
        v0 v0Var;
        m mVar = this.f704c;
        if (mVar == null || (v0Var = mVar.f705b) == null) {
            return null;
        }
        return v0Var.f747b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f704c.b() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f703b;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f703b;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f704c.a(i);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f703b;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f703b;
        if (eVar != null) {
            eVar.a(mode);
        }
    }

    @Override // c.h.m.g
    public void setSupportImageTintList(ColorStateList colorStateList) {
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a(colorStateList);
        }
    }

    @Override // c.h.m.g
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        m mVar = this.f704c;
        if (mVar != null) {
            mVar.a(mode);
        }
    }
}
