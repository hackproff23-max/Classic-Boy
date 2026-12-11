package com.portableandroid.classicboy.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.preference.Preference;
import c.r.l;
import d.c.a.v0.q1;

/* JADX INFO: loaded from: classes.dex */
public class CorePreference extends Preference {
    public Context Q;

    public CorePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Q = context;
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
        ImageView imageView = (ImageView) lVar.c(R.id.icon);
        if (imageView != null) {
            imageView.setLayoutParams(new LinearLayout.LayoutParams(q1.a(this.Q, 60), q1.a(this.Q, 60)));
        }
    }
}
