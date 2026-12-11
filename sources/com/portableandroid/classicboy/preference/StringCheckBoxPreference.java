package com.portableandroid.classicboy.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.CheckBoxPreference;
import d.c.a.b0;

/* JADX INFO: loaded from: classes.dex */
public class StringCheckBoxPreference extends CheckBoxPreference {
    public final String W;
    public final String X;

    public StringCheckBoxPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b0.StringCheckBoxPreference);
        String string = typedArrayObtainStyledAttributes.getString(1);
        String string2 = typedArrayObtainStyledAttributes.getString(0);
        this.W = string == null ? "True" : string;
        this.X = string2 == null ? "False" : string2;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public boolean b(boolean z) {
        if (c().contains(this.n)) {
            return this.W.equals(a(z ? this.W : this.X));
        }
        return z;
    }

    @Override // androidx.preference.Preference
    public boolean d(boolean z) {
        return b(z ? this.W : this.X);
    }
}
