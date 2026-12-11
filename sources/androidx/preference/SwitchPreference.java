package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import c.r.l;
import c.r.m;
import c.r.t;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public final a V;
    public CharSequence W;
    public CharSequence X;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreference.this.a(Boolean.valueOf(z))) {
                SwitchPreference.this.g(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iA = b.a.a.a.a.a(context, m.switchPreferenceStyle, R.attr.switchPreferenceStyle);
        super(context, attributeSet, iA, 0);
        this.V = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.SwitchPreference, iA, 0);
        d(b.a.a.a.a.a(typedArrayObtainStyledAttributes, t.SwitchPreference_summaryOn, t.SwitchPreference_android_summaryOn));
        int i = t.SwitchPreference_summaryOff;
        int i2 = t.SwitchPreference_android_summaryOff;
        String string = typedArrayObtainStyledAttributes.getString(i);
        c((CharSequence) (string == null ? typedArrayObtainStyledAttributes.getString(i2) : string));
        int i3 = t.SwitchPreference_switchTextOn;
        int i4 = t.SwitchPreference_android_switchTextOn;
        String string2 = typedArrayObtainStyledAttributes.getString(i3);
        this.W = string2 == null ? typedArrayObtainStyledAttributes.getString(i4) : string2;
        g();
        int i5 = t.SwitchPreference_switchTextOff;
        int i6 = t.SwitchPreference_android_switchTextOff;
        String string3 = typedArrayObtainStyledAttributes.getString(i5);
        this.X = string3 == null ? typedArrayObtainStyledAttributes.getString(i6) : string3;
        g();
        this.U = typedArrayObtainStyledAttributes.getBoolean(t.SwitchPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(t.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void a(View view) {
        super.a(view);
        if (((AccessibilityManager) this.f308b.getSystemService("accessibility")).isEnabled()) {
            c(view.findViewById(R.id.switch_widget));
            b(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
        c(lVar.c(R.id.switch_widget));
        b(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.Q);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.W);
            r4.setTextOff(this.X);
            r4.setOnCheckedChangeListener(this.V);
        }
    }
}
