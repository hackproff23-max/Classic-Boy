package d.b.a.b.u;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import c.b.q.g;
import d.b.a.a.b.l.o;
import d.b.a.b.b;
import d.b.a.b.c0.j;
import d.b.a.b.k;
import d.b.a.b.l;

/* JADX INFO: loaded from: classes.dex */
public class a extends g {
    public static final int g = k.Widget_MaterialComponents_CompoundButton_CheckBox;
    public static final int[][] h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f2182e;
    public boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet) {
        int i = b.checkboxStyle;
        super(j.b(context, attributeSet, i, g), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayB = j.b(context2, attributeSet, l.MaterialCheckBox, i, g, new int[0]);
        if (typedArrayB.hasValue(l.MaterialCheckBox_buttonTint)) {
            b.a.a.a.a.a((CompoundButton) this, o.a(context2, typedArrayB, l.MaterialCheckBox_buttonTint));
        }
        this.f = typedArrayB.getBoolean(l.MaterialCheckBox_useMaterialThemeColors, false);
        typedArrayB.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2182e == null) {
            int[] iArr = new int[h.length];
            int iA = o.a((View) this, b.colorControlActivated);
            int iA2 = o.a((View) this, b.colorSurface);
            int iA3 = o.a((View) this, b.colorOnSurface);
            iArr[0] = o.a(iA2, iA, 1.0f);
            iArr[1] = o.a(iA2, iA3, 0.54f);
            iArr[2] = o.a(iA2, iA3, 0.38f);
            iArr[3] = o.a(iA2, iA3, 0.38f);
            this.f2182e = new ColorStateList(h, iArr);
        }
        return this.f2182e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && b.a.a.a.a.b((CompoundButton) this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        b.a.a.a.a.a((CompoundButton) this, z ? getMaterialThemeColorsTintList() : null);
    }
}
