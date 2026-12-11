package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import c.m.c;

/* JADX INFO: loaded from: classes.dex */
public final class SeekBar extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f280e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public a p;

    public static abstract class a {
    }

    public SeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f277b = new RectF();
        this.f278c = new RectF();
        this.f279d = new RectF();
        this.f280e = new Paint(1);
        this.f = new Paint(1);
        this.g = new Paint(1);
        this.h = new Paint(1);
        setWillNotDraw(false);
        this.g.setColor(-7829368);
        this.f280e.setColor(-3355444);
        this.f.setColor(-65536);
        this.h.setColor(-1);
        this.n = context.getResources().getDimensionPixelSize(c.lb_playback_transport_progressbar_bar_height);
        this.o = context.getResources().getDimensionPixelSize(c.lb_playback_transport_progressbar_active_bar_height);
        this.m = context.getResources().getDimensionPixelSize(c.lb_playback_transport_progressbar_active_radius);
    }

    public final void a() {
        int i = isFocused() ? this.o : this.n;
        int width = getWidth();
        int height = getHeight();
        int i2 = (height - i) / 2;
        RectF rectF = this.f279d;
        int i3 = this.n;
        float f = i2;
        float f2 = height - i2;
        rectF.set(i3 / 2, f, width - (i3 / 2), f2);
        int i4 = isFocused() ? this.m : this.n / 2;
        float f3 = width - (i4 * 2);
        float f4 = (this.i / this.k) * f3;
        RectF rectF2 = this.f277b;
        int i5 = this.n;
        rectF2.set(i5 / 2, f, (i5 / 2) + f4, f2);
        this.f278c.set(this.f277b.right, f, (this.n / 2) + ((this.j / this.k) * f3), f2);
        this.l = i4 + ((int) f4);
        invalidate();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return android.widget.SeekBar.class.getName();
    }

    public int getMax() {
        return this.k;
    }

    public int getProgress() {
        return this.i;
    }

    public int getSecondProgress() {
        return this.j;
    }

    public int getSecondaryProgressColor() {
        return this.f280e.getColor();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = isFocused() ? this.m : this.n / 2;
        canvas.drawRoundRect(this.f279d, f, f, this.g);
        RectF rectF = this.f278c;
        if (rectF.right > rectF.left) {
            canvas.drawRoundRect(rectF, f, f, this.f280e);
        }
        canvas.drawRoundRect(this.f277b, f, f, this.f);
        canvas.drawCircle(this.l, getHeight() / 2, f, this.h);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        a();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle);
    }

    public void setAccessibilitySeekListener(a aVar) {
        this.p = aVar;
    }

    public void setActiveBarHeight(int i) {
        this.o = i;
        a();
    }

    public void setActiveRadius(int i) {
        this.m = i;
        a();
    }

    public void setBarHeight(int i) {
        this.n = i;
        a();
    }

    public void setMax(int i) {
        this.k = i;
        a();
    }

    public void setProgress(int i) {
        int i2 = this.k;
        if (i > i2) {
            i = i2;
        } else if (i < 0) {
            i = 0;
        }
        this.i = i;
        a();
    }

    public void setProgressColor(int i) {
        this.f.setColor(i);
    }

    public void setSecondaryProgress(int i) {
        int i2 = this.k;
        if (i > i2) {
            i = i2;
        } else if (i < 0) {
            i = 0;
        }
        this.j = i;
        a();
    }

    public void setSecondaryProgressColor(int i) {
        this.f280e.setColor(i);
    }
}
