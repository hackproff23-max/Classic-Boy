package com.portableandroid.classicboy.preference;

import android.content.Context;
import android.util.AttributeSet;
import c.h.e.b.a;

/* JADX INFO: loaded from: classes.dex */
public class StringSeekBarPreference extends SeekBarPreference {
    public StringSeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.preference.Preference
    public int a(int i) {
        return c().contains(this.n) ? a.b(a(String.valueOf(i)), i) : i;
    }

    @Override // androidx.preference.Preference
    public boolean b(int i) {
        return b(String.valueOf(i));
    }
}
