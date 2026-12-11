package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import c.r.j;
import c.r.m;
import c.r.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public CharSequence Q;
    public CharSequence R;
    public Drawable S;
    public CharSequence T;
    public CharSequence U;
    public int V;

    public interface a {
        <T extends Preference> T a(CharSequence charSequence);
    }

    public DialogPreference(Context context) {
        this(context, null);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a.a.a.a.a(context, m.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.DialogPreference, i, i2);
        String strA = b.a.a.a.a.a(typedArrayObtainStyledAttributes, t.DialogPreference_dialogTitle, t.DialogPreference_android_dialogTitle);
        this.Q = strA;
        if (strA == null) {
            this.Q = this.j;
        }
        int i3 = t.DialogPreference_dialogMessage;
        int i4 = t.DialogPreference_android_dialogMessage;
        String string = typedArrayObtainStyledAttributes.getString(i3);
        this.R = string == null ? typedArrayObtainStyledAttributes.getString(i4) : string;
        int i5 = t.DialogPreference_dialogIcon;
        int i6 = t.DialogPreference_android_dialogIcon;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i5);
        this.S = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(i6) : drawable;
        int i7 = t.DialogPreference_positiveButtonText;
        int i8 = t.DialogPreference_android_positiveButtonText;
        String string2 = typedArrayObtainStyledAttributes.getString(i7);
        this.T = string2 == null ? typedArrayObtainStyledAttributes.getString(i8) : string2;
        int i9 = t.DialogPreference_negativeButtonText;
        int i10 = t.DialogPreference_android_negativeButtonText;
        String string3 = typedArrayObtainStyledAttributes.getString(i9);
        this.U = string3 == null ? typedArrayObtainStyledAttributes.getString(i10) : string3;
        this.V = typedArrayObtainStyledAttributes.getResourceId(t.DialogPreference_dialogLayout, typedArrayObtainStyledAttributes.getResourceId(t.DialogPreference_android_dialogLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void j() {
        j.a aVar = this.f309c.k;
        if (aVar != null) {
            aVar.a(this);
        }
    }
}
