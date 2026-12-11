package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import c.r.l;
import c.r.m;
import c.r.p;
import c.r.t;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final a V;
    public CharSequence W;
    public CharSequence X;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreferenceCompat.this.a(Boolean.valueOf(z))) {
                SwitchPreferenceCompat.this.g(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        int i = m.switchPreferenceCompatStyle;
        super(context, attributeSet, i, 0);
        this.V = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.SwitchPreferenceCompat, i, 0);
        d(b.a.a.a.a.a(typedArrayObtainStyledAttributes, t.SwitchPreferenceCompat_summaryOn, t.SwitchPreferenceCompat_android_summaryOn));
        int i2 = t.SwitchPreferenceCompat_summaryOff;
        int i3 = t.SwitchPreferenceCompat_android_summaryOff;
        String string = typedArrayObtainStyledAttributes.getString(i2);
        c((CharSequence) (string == null ? typedArrayObtainStyledAttributes.getString(i3) : string));
        int i4 = t.SwitchPreferenceCompat_switchTextOn;
        int i5 = t.SwitchPreferenceCompat_android_switchTextOn;
        String string2 = typedArrayObtainStyledAttributes.getString(i4);
        this.W = string2 == null ? typedArrayObtainStyledAttributes.getString(i5) : string2;
        g();
        int i6 = t.SwitchPreferenceCompat_switchTextOff;
        int i7 = t.SwitchPreferenceCompat_android_switchTextOff;
        String string3 = typedArrayObtainStyledAttributes.getString(i6);
        this.X = string3 == null ? typedArrayObtainStyledAttributes.getString(i7) : string3;
        g();
        this.U = typedArrayObtainStyledAttributes.getBoolean(t.SwitchPreferenceCompat_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(t.SwitchPreferenceCompat_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void a(View view) {
        super.a(view);
        if (((AccessibilityManager) this.f308b.getSystemService("accessibility")).isEnabled()) {
            c(view.findViewById(p.switchWidget));
            b(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
        c(lVar.c(p.switchWidget));
        b(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(View view) {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.Q);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.W);
            switchCompat.setTextOff(this.X);
            switchCompat.setOnCheckedChangeListener(this.V);
        }
    }
}
