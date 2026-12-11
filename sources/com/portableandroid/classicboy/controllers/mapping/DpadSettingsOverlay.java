package com.portableandroid.classicboy.controllers.mapping;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import d.c.a.v0.q1;

/* JADX INFO: loaded from: classes.dex */
public class DpadSettingsOverlay extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f1804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Point f1807e;
    public final Point f;
    public final int g;
    public final float h;
    public final float i;
    public int j;
    public int k;
    public int l;
    public int m;

    public DpadSettingsOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1806d = new Rect();
        this.f1807e = new Point();
        this.f = new Point();
        this.g = ((Integer) q1.a((int) Integer.valueOf(q1.a(context, 2)), 1, 10)).intValue();
        this.i = q1.a(context, 1);
        this.h = q1.a(context, 10);
        this.f1805c = q1.a(context, 30);
    }

    public void a() {
        if (this.f1804b == null || this.f1806d == null) {
            return;
        }
        Point point = this.f;
        a(point.x, point.y);
        postInvalidate();
    }

    public void a(float f, float f2) {
        int iAbs;
        int iAbs2;
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        float f3 = this.h;
        float f4 = this.i;
        float f5 = (f3 - f4) * f;
        float f6 = (f3 - f4) * (-f2);
        int iRound = Math.round(((Float) q1.a(Float.valueOf(Math.abs(f5)), Float.valueOf(1.0f), Float.valueOf(this.h))).floatValue()) * ((int) (Math.abs(f5) / f5));
        int iRound2 = Math.round(((Float) q1.a(Float.valueOf(Math.abs(f6)), Float.valueOf(1.0f), Float.valueOf(this.h))).floatValue()) * ((int) (Math.abs(f6) / f6));
        Point point = this.f;
        if (iRound2 >= 0) {
            int i = point.y;
            if (i + iRound2 + this.k <= this.m) {
                iAbs = i + iRound2;
                point.y = iAbs;
            }
        } else if (point.y - Math.abs(iRound2) >= this.k) {
            point = this.f;
            iAbs = point.y - Math.abs(iRound2);
            point.y = iAbs;
        }
        Point point2 = this.f;
        if (iRound >= 0) {
            int i2 = point2.x;
            if (i2 + iRound + this.j <= this.l) {
                iAbs2 = i2 + iRound;
                point2.x = iAbs2;
            }
        } else if (point2.x - Math.abs(iRound) >= this.j) {
            point2 = this.f;
            iAbs2 = point2.x - Math.abs(iRound);
            point2.x = iAbs2;
        }
        a();
    }

    public final void a(int i, int i2) {
        if (this.f1806d == null) {
            return;
        }
        int i3 = this.j;
        int i4 = i + i3;
        int i5 = this.l;
        if (i4 > i5) {
            i = i5 - i3;
        }
        int i6 = this.j;
        if (i < i6) {
            i = i6;
        }
        int i7 = this.k;
        int i8 = i2 + i7;
        int i9 = this.m;
        if (i8 > i9) {
            i2 = i9 - i7;
        }
        int i10 = this.k;
        if (i2 < i10) {
            i2 = i10;
        }
        Rect rect = this.f1806d;
        int i11 = this.j;
        rect.left = i - i11;
        int i12 = this.k;
        rect.top = i2 - i12;
        rect.right = i + i11;
        rect.bottom = i2 + i12;
        Drawable drawable = this.f1804b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public void a(Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        this.f1804b = drawable;
        drawable.setAlpha(255);
        int i3 = this.f1805c;
        Rect rect = this.f1806d;
        rect.left = 0;
        rect.top = 0;
        rect.right = i3;
        rect.bottom = i3;
        if (rect != null) {
            this.j = (i3 + 0) / 2;
            this.k = (i3 - 0) / 2;
        }
        Point point = this.f;
        Point point2 = this.f1807e;
        point2.x = i;
        point.x = i;
        point2.y = i2;
        point.y = i2;
        a(i, i2);
    }

    public void a(boolean[] zArr) {
        Point point;
        int i;
        Point point2;
        int i2;
        if (zArr == null) {
            return;
        }
        if (zArr[0]) {
            point = this.f;
            int i3 = point.y;
            int i4 = this.g;
            if (i3 - i4 >= this.k) {
                i = i3 - i4;
                point.y = i;
            }
        } else if (zArr[1]) {
            point = this.f;
            int i5 = point.y;
            int i6 = this.g;
            if (i5 + i6 + this.k <= this.m) {
                i = i5 + i6;
                point.y = i;
            }
        }
        if (zArr[2]) {
            point2 = this.f;
            int i7 = point2.x;
            int i8 = this.g;
            if (i7 - i8 >= this.j) {
                i2 = i7 - i8;
                point2.x = i2;
            }
        } else if (zArr[3]) {
            point2 = this.f;
            int i9 = point2.x;
            int i10 = this.g;
            if (i9 + i10 + this.j <= this.l) {
                i2 = i9 + i10;
                point2.x = i2;
            }
        }
        a();
    }

    public void b() {
        Point point = this.f;
        Point point2 = this.f1807e;
        point.x = point2.x;
        point.y = point2.y;
        a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        if (canvas == null || (drawable = this.f1804b) == null) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.l = i;
        this.m = i2;
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setBallVisible(boolean z) {
        Drawable drawable = this.f1804b;
        if (drawable == null) {
            return;
        }
        drawable.setAlpha(z ? 255 : 0);
    }
}
