package c.d.a;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f805d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f807c;

    static {
        f bVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            bVar = new c();
        } else {
            bVar = i >= 17 ? new b() : new d();
        }
        f805d = bVar;
        bVar.a();
    }

    public ColorStateList getCardBackgroundColor() {
        return f805d.f(null);
    }

    public float getCardElevation() {
        return f805d.h(null);
    }

    public int getContentPaddingBottom() {
        throw null;
    }

    public int getContentPaddingLeft() {
        throw null;
    }

    public int getContentPaddingRight() {
        throw null;
    }

    public int getContentPaddingTop() {
        throw null;
    }

    public float getMaxCardElevation() {
        return f805d.a(null);
    }

    public boolean getPreventCornerOverlap() {
        return this.f807c;
    }

    public float getRadius() {
        return f805d.b(null);
    }

    public boolean getUseCompatPadding() {
        return this.f806b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!(f805d instanceof c)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f805d.d(null)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f805d.c(null)), View.MeasureSpec.getSize(i2)), mode2);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f805d.a((e) null, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f805d.a((e) null, colorStateList);
    }

    public void setCardElevation(float f) {
        f805d.a((e) null, f);
    }

    public void setMaxCardElevation(float f) {
        f805d.c(null, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f807c) {
            this.f807c = z;
            f805d.g(null);
        }
    }

    public void setRadius(float f) {
        f805d.b(null, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f806b != z) {
            this.f806b = z;
            f805d.e(null);
        }
    }
}
