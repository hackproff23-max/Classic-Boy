package com.portableandroid.classicboy.preference;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.preference.Preference;
import c.r.l;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public class ResumePreference extends Preference {
    public Drawable Q;
    public boolean R;
    public float S;

    public ResumePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S = 1.0f;
    }

    public void a(Drawable drawable, int i, int i2) {
        if ((drawable != null || this.Q == null) && (drawable == null || this.Q == drawable)) {
            return;
        }
        this.Q = drawable;
        if (drawable != null && i > 0 && i2 > 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                this.S = (i / i2) / (intrinsicWidth / intrinsicHeight);
            }
        }
        g();
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        Drawable drawable;
        super.a(lVar);
        ImageView imageView = (ImageView) lVar.c(R.id.gameScreen);
        ImageView imageView2 = (ImageView) lVar.c(R.id.lockScreen);
        if (imageView2 != null && this.R) {
            imageView2.setVisibility(8);
        }
        if (imageView == null || (drawable = this.Q) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        imageView.setScaleX(this.S);
        imageView.setScaleY(1.0f);
    }

    public void b(Drawable drawable) {
        if ((drawable != null || this.Q == null) && (drawable == null || this.Q == drawable)) {
            return;
        }
        this.S = 1.0f;
        this.Q = drawable;
        g();
    }
}
