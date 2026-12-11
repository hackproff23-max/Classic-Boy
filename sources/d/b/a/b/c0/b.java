package d.b.a.b.c0;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import c.h.l.p;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final boolean T;
    public static final Paint U;
    public Bitmap A;
    public Paint B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int[] G;
    public boolean H;
    public TimeInterpolator K;
    public TimeInterpolator L;
    public float M;
    public float N;
    public float O;
    public ColorStateList P;
    public float Q;
    public float R;
    public float S;
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2000c;
    public ColorStateList k;
    public ColorStateList l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public Typeface s;
    public Typeface t;
    public Typeface u;
    public d.b.a.b.e0.a v;
    public CharSequence w;
    public CharSequence x;
    public boolean y;
    public boolean z;
    public int g = 16;
    public int h = 16;
    public float i = 15.0f;
    public float j = 15.0f;
    public final TextPaint I = new TextPaint(129);
    public final TextPaint J = new TextPaint(this.I);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2002e = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2001d = new Rect();
    public final RectF f = new RectF();

    static {
        T = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        U = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            U.setColor(-65281);
        }
    }

    public b(View view) {
        this.a = view;
    }

    public static float a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return d.b.a.b.m.a.a(f, f2, f3);
    }

    public static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static boolean a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    public float a() {
        if (this.w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.J;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        TextPaint textPaint2 = this.J;
        CharSequence charSequence = this.w;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    public final int a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.G;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void a(float f) {
        TextPaint textPaint;
        int iC;
        this.f.left = a(this.f2001d.left, this.f2002e.left, f, this.K);
        this.f.top = a(this.m, this.n, f, this.K);
        this.f.right = a(this.f2001d.right, this.f2002e.right, f, this.K);
        this.f.bottom = a(this.f2001d.bottom, this.f2002e.bottom, f, this.K);
        this.q = a(this.o, this.p, f, this.K);
        this.r = a(this.m, this.n, f, this.K);
        d(a(this.i, this.j, f, this.L));
        ColorStateList colorStateList = this.l;
        ColorStateList colorStateList2 = this.k;
        if (colorStateList != colorStateList2) {
            textPaint = this.I;
            iC = a(a(colorStateList2), c(), f);
        } else {
            textPaint = this.I;
            iC = c();
        }
        textPaint.setColor(iC);
        this.I.setShadowLayer(a(this.Q, this.M, f, null), a(this.R, this.N, f, null), a(this.S, this.O, f, null), a(a((ColorStateList) null), a(this.P), f));
        p.C(this.a);
    }

    public void a(Typeface typeface) {
        boolean z;
        d.b.a.b.e0.a aVar = this.v;
        boolean z2 = true;
        if (aVar != null) {
            aVar.f2025c = true;
        }
        if (this.s != typeface) {
            this.s = typeface;
            z = true;
        } else {
            z = false;
        }
        if (this.t != typeface) {
            this.t = typeface;
        } else {
            z2 = false;
        }
        if (z || z2) {
            e();
        }
    }

    public final boolean a(CharSequence charSequence) {
        return ((c.h.j.e.d) (p.l(this.a) == 1 ? c.h.j.e.f1057d : c.h.j.e.f1056c)).a(charSequence, 0, charSequence.length());
    }

    public float b() {
        TextPaint textPaint = this.J;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        return -this.J.ascent();
    }

    public final void b(float f) {
        boolean z;
        float f2;
        if (this.w == null) {
            return;
        }
        float fWidth = this.f2002e.width();
        float fWidth2 = this.f2001d.width();
        if (Math.abs(f - this.j) < 0.001f) {
            f2 = this.j;
            this.E = 1.0f;
            Typeface typeface = this.u;
            Typeface typeface2 = this.s;
            if (typeface != typeface2) {
                this.u = typeface2;
                z = true;
            } else {
                z = false;
            }
        } else {
            float f3 = this.i;
            Typeface typeface3 = this.u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.u = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (Math.abs(f - this.i) < 0.001f) {
                this.E = 1.0f;
            } else {
                this.E = f / this.i;
            }
            float f4 = this.j / this.i;
            fWidth = fWidth2 * f4 > fWidth ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
        }
        if (fWidth > 0.0f) {
            z = this.F != f2 || this.H || z;
            this.F = f2;
            this.H = false;
        }
        if (this.x == null || z) {
            this.I.setTextSize(this.F);
            this.I.setTypeface(this.u);
            this.I.setLinearText(this.E != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.w, this.I, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.x)) {
                return;
            }
            this.x = charSequenceEllipsize;
            this.y = a(charSequenceEllipsize);
        }
    }

    public void b(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            e();
        }
    }

    public int c() {
        return a(this.l);
    }

    public void c(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.f2000c) {
            this.f2000c = f;
            a(f);
        }
    }

    public void d() {
        this.f1999b = this.f2002e.width() > 0 && this.f2002e.height() > 0 && this.f2001d.width() > 0 && this.f2001d.height() > 0;
    }

    public final void d(float f) {
        b(f);
        boolean z = T && this.E != 1.0f;
        this.z = z;
        if (z && this.A == null && !this.f2001d.isEmpty() && !TextUtils.isEmpty(this.x)) {
            a(0.0f);
            this.C = this.I.ascent();
            this.D = this.I.descent();
            TextPaint textPaint = this.I;
            CharSequence charSequence = this.x;
            int iRound = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int iRound2 = Math.round(this.D - this.C);
            if (iRound > 0 && iRound2 > 0) {
                this.A = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.A);
                CharSequence charSequence2 = this.x;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, iRound2 - this.I.descent(), this.I);
                if (this.B == null) {
                    this.B = new Paint(3);
                }
            }
        }
        p.C(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    public void e() {
        float fAscent;
        int i;
        float fCenterX;
        float fMeasureText;
        int i2;
        float fAscent2;
        int i3;
        float fCenterX2;
        float f;
        Bitmap bitmap;
        if (this.a.getHeight() <= 0 || this.a.getWidth() <= 0) {
            return;
        }
        float f2 = this.F;
        b(this.j);
        CharSequence charSequence = this.x;
        float fMeasureText2 = charSequence != null ? this.I.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int iA = b.a.a.a.a.a(this.h, this.y ? 1 : 0);
        int i4 = iA & 112;
        if (i4 != 48) {
            if (i4 != 80) {
                this.n = this.f2002e.centerY() + (((this.I.descent() - this.I.ascent()) / 2.0f) - this.I.descent());
            } else {
                fAscent = this.f2002e.bottom;
            }
            i = iA & 8388615;
            if (i != 1) {
                if (i != 5) {
                    this.p = this.f2002e.left;
                } else {
                    fCenterX = this.f2002e.right;
                }
                b(this.i);
                CharSequence charSequence2 = this.x;
                fMeasureText = charSequence2 != null ? this.I.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
                int iA2 = b.a.a.a.a.a(this.g, this.y ? 1 : 0);
                i2 = iA2 & 112;
                if (i2 != 48) {
                    if (i2 != 80) {
                        this.m = this.f2001d.centerY() + (((this.I.descent() - this.I.ascent()) / 2.0f) - this.I.descent());
                    } else {
                        fAscent2 = this.f2001d.bottom;
                    }
                    i3 = iA2 & 8388615;
                    if (i3 != 1) {
                        if (i3 != 5) {
                            f = this.f2001d.left;
                        } else {
                            fCenterX2 = this.f2001d.right;
                        }
                        this.o = f;
                        bitmap = this.A;
                        if (bitmap != null) {
                            bitmap.recycle();
                            this.A = null;
                        }
                        d(f2);
                        a(this.f2000c);
                    }
                    fCenterX2 = this.f2001d.centerX();
                    fMeasureText /= 2.0f;
                    f = fCenterX2 - fMeasureText;
                    this.o = f;
                    bitmap = this.A;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.A = null;
                    }
                    d(f2);
                    a(this.f2000c);
                }
                fAscent2 = this.f2001d.top - this.I.ascent();
                this.m = fAscent2;
                i3 = iA2 & 8388615;
                if (i3 != 1) {
                    if (i3 != 5) {
                        f = this.f2001d.left;
                    } else {
                        fCenterX2 = this.f2001d.right;
                    }
                    this.o = f;
                    bitmap = this.A;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.A = null;
                    }
                    d(f2);
                    a(this.f2000c);
                }
                fCenterX2 = this.f2001d.centerX();
                fMeasureText /= 2.0f;
                f = fCenterX2 - fMeasureText;
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fCenterX = this.f2002e.centerX();
            fMeasureText2 /= 2.0f;
            this.p = fCenterX - fMeasureText2;
            b(this.i);
            CharSequence charSequence3 = this.x;
            if (charSequence3 != null) {
            }
            int iA3 = b.a.a.a.a.a(this.g, this.y ? 1 : 0);
            i2 = iA3 & 112;
            if (i2 != 48) {
                if (i2 != 80) {
                    this.m = this.f2001d.centerY() + (((this.I.descent() - this.I.ascent()) / 2.0f) - this.I.descent());
                } else {
                    fAscent2 = this.f2001d.bottom;
                }
                i3 = iA3 & 8388615;
                if (i3 != 1) {
                    if (i3 != 5) {
                        f = this.f2001d.left;
                    } else {
                        fCenterX2 = this.f2001d.right;
                    }
                    this.o = f;
                    bitmap = this.A;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.A = null;
                    }
                    d(f2);
                    a(this.f2000c);
                }
                fCenterX2 = this.f2001d.centerX();
                fMeasureText /= 2.0f;
                f = fCenterX2 - fMeasureText;
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fAscent2 = this.f2001d.top - this.I.ascent();
            this.m = fAscent2;
            i3 = iA3 & 8388615;
            if (i3 != 1) {
                if (i3 != 5) {
                    f = this.f2001d.left;
                } else {
                    fCenterX2 = this.f2001d.right;
                }
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fCenterX2 = this.f2001d.centerX();
            fMeasureText /= 2.0f;
            f = fCenterX2 - fMeasureText;
            this.o = f;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            d(f2);
            a(this.f2000c);
        }
        fAscent = this.f2002e.top - this.I.ascent();
        this.n = fAscent;
        i = iA & 8388615;
        if (i != 1) {
            if (i != 5) {
                this.p = this.f2002e.left;
            } else {
                fCenterX = this.f2002e.right;
            }
            b(this.i);
            CharSequence charSequence4 = this.x;
            if (charSequence4 != null) {
            }
            int iA4 = b.a.a.a.a.a(this.g, this.y ? 1 : 0);
            i2 = iA4 & 112;
            if (i2 != 48) {
                if (i2 != 80) {
                    this.m = this.f2001d.centerY() + (((this.I.descent() - this.I.ascent()) / 2.0f) - this.I.descent());
                } else {
                    fAscent2 = this.f2001d.bottom;
                }
                i3 = iA4 & 8388615;
                if (i3 != 1) {
                    if (i3 != 5) {
                        f = this.f2001d.left;
                    } else {
                        fCenterX2 = this.f2001d.right;
                    }
                    this.o = f;
                    bitmap = this.A;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.A = null;
                    }
                    d(f2);
                    a(this.f2000c);
                }
                fCenterX2 = this.f2001d.centerX();
                fMeasureText /= 2.0f;
                f = fCenterX2 - fMeasureText;
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fAscent2 = this.f2001d.top - this.I.ascent();
            this.m = fAscent2;
            i3 = iA4 & 8388615;
            if (i3 != 1) {
                if (i3 != 5) {
                    f = this.f2001d.left;
                } else {
                    fCenterX2 = this.f2001d.right;
                }
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fCenterX2 = this.f2001d.centerX();
            fMeasureText /= 2.0f;
            f = fCenterX2 - fMeasureText;
            this.o = f;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            d(f2);
            a(this.f2000c);
        }
        fCenterX = this.f2002e.centerX();
        fMeasureText2 /= 2.0f;
        this.p = fCenterX - fMeasureText2;
        b(this.i);
        CharSequence charSequence5 = this.x;
        if (charSequence5 != null) {
        }
        int iA5 = b.a.a.a.a.a(this.g, this.y ? 1 : 0);
        i2 = iA5 & 112;
        if (i2 != 48) {
            if (i2 != 80) {
                this.m = this.f2001d.centerY() + (((this.I.descent() - this.I.ascent()) / 2.0f) - this.I.descent());
            } else {
                fAscent2 = this.f2001d.bottom;
            }
            i3 = iA5 & 8388615;
            if (i3 != 1) {
                if (i3 != 5) {
                    f = this.f2001d.left;
                } else {
                    fCenterX2 = this.f2001d.right;
                }
                this.o = f;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                d(f2);
                a(this.f2000c);
            }
            fCenterX2 = this.f2001d.centerX();
            fMeasureText /= 2.0f;
            f = fCenterX2 - fMeasureText;
            this.o = f;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            d(f2);
            a(this.f2000c);
        }
        fAscent2 = this.f2001d.top - this.I.ascent();
        this.m = fAscent2;
        i3 = iA5 & 8388615;
        if (i3 != 1) {
            if (i3 != 5) {
                f = this.f2001d.left;
            } else {
                fCenterX2 = this.f2001d.right;
            }
            this.o = f;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            d(f2);
            a(this.f2000c);
        }
        fCenterX2 = this.f2001d.centerX();
        fMeasureText /= 2.0f;
        f = fCenterX2 - fMeasureText;
        this.o = f;
        bitmap = this.A;
        if (bitmap != null) {
            bitmap.recycle();
            this.A = null;
        }
        d(f2);
        a(this.f2000c);
    }
}
