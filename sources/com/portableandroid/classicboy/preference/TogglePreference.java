package com.portableandroid.classicboy.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.preference.Preference;
import c.r.l;
import com.portableandroid.classicboy.R;
import d.c.a.v0.g;

/* JADX INFO: loaded from: classes.dex */
public class TogglePreference extends Preference implements CompoundButton.OnCheckedChangeListener, View.OnLongClickListener {
    public boolean Q;

    public TogglePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = R.layout.widget_toggle;
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
        lVar.a.setOnLongClickListener(this);
        CompoundButton compoundButton = (CompoundButton) lVar.c(R.id.widgetToggle);
        compoundButton.setOnCheckedChangeListener(this);
        compoundButton.setChecked(this.Q);
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        h(c().contains(this.n) ? b(this.Q) : ((Boolean) obj).booleanValue());
    }

    public boolean d(int i) {
        if (i == 21) {
            if (this.Q) {
                g.b();
                g(false);
                return true;
            }
        } else if (i == 22 && !this.Q) {
            g.b();
            g(true);
            return true;
        }
        return false;
    }

    public void g(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            d(z);
            c(n());
            g();
        }
    }

    public void h(boolean z) {
        this.Q = z;
        if (o()) {
            d(this.Q);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.Q = z;
        if (o()) {
            d(this.Q);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!f()) {
            return false;
        }
        g.b();
        h(!this.Q);
        CompoundButton compoundButton = (CompoundButton) view.findViewById(R.id.widgetToggle);
        compoundButton.setOnCheckedChangeListener(this);
        compoundButton.setChecked(this.Q);
        return true;
    }
}
