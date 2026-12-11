package c.b.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;

/* JADX INFO: loaded from: classes.dex */
public class g extends CheckBox implements c.h.m.e, c.h.l.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f668d;

    public g(Context context) {
        this(context, null);
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.a.checkboxStyle);
    }

    public g(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        s0.a(this, getContext());
        i iVar = new i(this);
        this.f666b = iVar;
        iVar.a(attributeSet, i);
        e eVar = new e(this);
        this.f667c = eVar;
        eVar.a(attributeSet, i);
        y yVar = new y(this);
        this.f668d = yVar;
        yVar.a(attributeSet, i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f667c;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f668d;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        i iVar = this.f666b;
        return iVar != null ? iVar.a(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f667c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f667c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // c.h.m.e
    public ColorStateList getSupportButtonTintList() {
        i iVar = this.f666b;
        if (iVar != null) {
            return iVar.f677b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        i iVar = this.f666b;
        if (iVar != null) {
            return iVar.f678c;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f667c;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f667c;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(c.b.l.a.a.c(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        i iVar = this.f666b;
        if (iVar != null) {
            if (iVar.f) {
                iVar.f = false;
            } else {
                iVar.f = true;
                iVar.a();
            }
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f667c;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f667c;
        if (eVar != null) {
            eVar.a(mode);
        }
    }

    @Override // c.h.m.e
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        i iVar = this.f666b;
        if (iVar != null) {
            iVar.f677b = colorStateList;
            iVar.f679d = true;
            iVar.a();
        }
    }

    @Override // c.h.m.e
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        i iVar = this.f666b;
        if (iVar != null) {
            iVar.f678c = mode;
            iVar.f680e = true;
            iVar.a();
        }
    }
}
