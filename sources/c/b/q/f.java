package c.b.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class f extends Button implements c.h.l.o, c.h.m.b, c.h.m.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f659c;

    public f(Context context) {
        this(context, null);
    }

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.a.buttonStyle);
    }

    public f(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        s0.a(this, getContext());
        e eVar = new e(this);
        this.f658b = eVar;
        eVar.a(attributeSet, i);
        y yVar = new y(this);
        this.f659c = yVar;
        yVar.a(attributeSet, i);
        this.f659c.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f658b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (c.h.m.b.a) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f659c;
        if (yVar != null) {
            return Math.round(yVar.i.f631e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (c.h.m.b.a) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f659c;
        if (yVar != null) {
            return Math.round(yVar.i.f630d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (c.h.m.b.a) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f659c;
        if (yVar != null) {
            return Math.round(yVar.i.f629c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (c.h.m.b.a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f659c;
        return yVar != null ? yVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (c.h.m.b.a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f659c;
        if (yVar != null) {
            return yVar.i.a;
        }
        return 0;
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f658b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f658b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        v0 v0Var = this.f659c.h;
        if (v0Var != null) {
            return v0Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        v0 v0Var = this.f659c.h;
        if (v0Var != null) {
            return v0Var.f747b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y yVar = this.f659c;
        if (yVar == null || c.h.m.b.a) {
            return;
        }
        yVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        y yVar = this.f659c;
        if (yVar == null || c.h.m.b.a || !yVar.b()) {
            return;
        }
        this.f659c.i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (c.h.m.b.a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (c.h.m.b.a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (c.h.m.b.a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f658b;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f658b;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.a.a.a.a.a((TextView) this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a.setAllCaps(z);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f658b;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f658b;
        if (eVar != null) {
            eVar.a(mode);
        }
    }

    @Override // c.h.m.f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f659c.a(colorStateList);
        this.f659c.a();
    }

    @Override // c.h.m.f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f659c.a(mode);
        this.f659c.a();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f659c;
        if (yVar != null) {
            yVar.a(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = c.h.m.b.a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        y yVar = this.f659c;
        if (yVar == null || z || yVar.b()) {
            return;
        }
        yVar.i.a(i, f);
    }
}
