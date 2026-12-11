package c.b.q;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public class u extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f743e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public boolean h;
    public boolean i;

    public u(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.f742d = seekBar;
    }

    public final void a() {
        if (this.f743e != null) {
            if (this.h || this.i) {
                Drawable drawableE = b.a.a.a.a.e(this.f743e.mutate());
                this.f743e = drawableE;
                if (this.h) {
                    b.a.a.a.a.a(drawableE, this.f);
                }
                if (this.i) {
                    b.a.a.a.a.a(this.f743e, this.g);
                }
                if (this.f743e.isStateful()) {
                    this.f743e.setState(this.f742d.getDrawableState());
                }
            }
        }
    }

    public void a(Canvas canvas) {
        if (this.f743e != null) {
            int max = this.f742d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f743e.getIntrinsicWidth();
                int intrinsicHeight = this.f743e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f743e.setBounds(-i, -i2, i, i2);
                float width = ((this.f742d.getWidth() - this.f742d.getPaddingLeft()) - this.f742d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f742d.getPaddingLeft(), this.f742d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f743e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // c.b.q.q
    public void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        x0 x0VarA = x0.a(this.f742d.getContext(), attributeSet, c.b.j.AppCompatSeekBar, i, 0);
        SeekBar seekBar = this.f742d;
        c.h.l.p.a(seekBar, seekBar.getContext(), c.b.j.AppCompatSeekBar, attributeSet, x0VarA.f768b, i, 0);
        Drawable drawableC = x0VarA.c(c.b.j.AppCompatSeekBar_android_thumb);
        if (drawableC != null) {
            this.f742d.setThumb(drawableC);
        }
        Drawable drawableB = x0VarA.b(c.b.j.AppCompatSeekBar_tickMark);
        Drawable drawable = this.f743e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f743e = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this.f742d);
            b.a.a.a.a.a(drawableB, c.h.l.p.l(this.f742d));
            if (drawableB.isStateful()) {
                drawableB.setState(this.f742d.getDrawableState());
            }
            a();
        }
        this.f742d.invalidate();
        if (x0VarA.f(c.b.j.AppCompatSeekBar_tickMarkTintMode)) {
            this.g = e0.a(x0VarA.d(c.b.j.AppCompatSeekBar_tickMarkTintMode, -1), this.g);
            this.i = true;
        }
        if (x0VarA.f(c.b.j.AppCompatSeekBar_tickMarkTint)) {
            this.f = x0VarA.a(c.b.j.AppCompatSeekBar_tickMarkTint);
            this.h = true;
        }
        x0VarA.f768b.recycle();
        a();
    }
}
