package d.c.a.v0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.portableandroid.classicboy.EmuFunctionJni;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class l1 {
    public Bitmap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BitmapDrawable f2721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2724e;
    public int f;
    public double g = 1.0d;
    public int h = 0;
    public int i = 0;
    public Rect j;
    public int k;

    public l1(Context context, int i) {
        this.j = null;
        this.a = BitmapFactory.decodeResource(context.getResources(), i);
        this.f2721b = new BitmapDrawable(context.getResources(), this.a);
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            this.f2722c = 0;
            this.f2723d = 0;
        } else {
            this.f2722c = bitmap.getWidth();
            this.f2723d = this.a.getHeight();
        }
        this.f2724e = (int) (this.f2722c / 2.0f);
        this.f = (int) (this.f2723d / 2.0f);
        this.k = i;
        this.j = new Rect();
    }

    public l1(Resources resources, String str) {
        this.j = null;
        this.a = BitmapFactory.decodeFile(str);
        this.f2721b = new BitmapDrawable(resources, this.a);
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            this.f2722c = 0;
            this.f2723d = 0;
        } else {
            this.f2722c = bitmap.getWidth();
            this.f2723d = this.a.getHeight();
        }
        this.f2724e = (int) (this.f2722c / 2.0f);
        this.f = (int) (this.f2723d / 2.0f);
        this.j = new Rect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public l1(Resources resources, String str, boolean z) throws Throwable {
        InputStream inputStreamOpen;
        BitmapDrawable bitmapDrawable;
        ?? r1 = 0;
        Bitmap bitmap = null;
        this.j = null;
        try {
            if (z) {
                try {
                    inputStreamOpen = resources.getAssets().open(str);
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                        bitmapDrawable = new BitmapDrawable(resources, bitmapDecodeStream);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused) {
                            }
                        }
                        bitmap = bitmapDecodeStream;
                        str = inputStreamOpen;
                    } catch (IOException unused2) {
                        Log.e(EmuFunctionJni.LOG_TAG, "Reading emu icon from asset fail!");
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused3) {
                            }
                        }
                        bitmapDrawable = null;
                        str = inputStreamOpen;
                    }
                } catch (IOException unused4) {
                    inputStreamOpen = null;
                } catch (Throwable th) {
                    th = th;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th;
                }
                this.a = bitmap;
                this.f2721b = bitmapDrawable;
            } else {
                this.a = BitmapFactory.decodeFile(str);
                this.f2721b = new BitmapDrawable(resources, this.a);
            }
            Bitmap bitmap2 = this.a;
            if (bitmap2 == null) {
                this.f2722c = 0;
                this.f2723d = 0;
            } else {
                this.f2722c = bitmap2.getWidth();
                this.f2723d = this.a.getHeight();
            }
            double d2 = this.f2722c;
            Double.isNaN(d2);
            this.f2724e = (int) Math.round(d2 / 2.0d);
            double d3 = this.f2723d;
            Double.isNaN(d3);
            this.f = (int) Math.round(d3 / 2.0d);
            this.j = new Rect();
        } catch (Throwable th2) {
            th = th2;
            r1 = str;
        }
    }

    public Point a() {
        Point point = new Point();
        int i = this.h;
        double d2 = this.f2722c;
        double d3 = this.g;
        Double.isNaN(d2);
        point.x = i + ((int) Math.round((d2 * d3) / 2.0d));
        int i2 = this.i;
        double d4 = this.f2723d;
        double d5 = this.g;
        Double.isNaN(d4);
        point.y = i2 + ((int) Math.round((d4 * d5) / 2.0d));
        return point;
    }

    public void a(float f) {
        double d2 = f;
        this.g = d2;
        int i = this.h;
        int i2 = this.i;
        this.h = i;
        this.i = i2;
        Rect rect = this.j;
        if (rect != null) {
            double d3 = this.f2722c;
            Double.isNaN(d3);
            Double.isNaN(d3);
            Double.isNaN(d2);
            int iRound = ((int) Math.round(d3 * d2)) + i;
            double d4 = this.f2723d;
            double d5 = this.g;
            Double.isNaN(d4);
            Double.isNaN(d4);
            rect.set(i, i2, iRound, ((int) Math.round(d4 * d5)) + i2);
        }
        BitmapDrawable bitmapDrawable = this.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(this.j);
        }
    }

    public void a(int i) {
        BitmapDrawable bitmapDrawable = this.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha(i);
        }
    }

    public void a(int i, int i2) {
        double d2 = this.f2722c;
        double d3 = this.g;
        Double.isNaN(d2);
        this.h = i - ((int) Math.round((d2 * d3) / 2.0d));
        double d4 = this.f2723d;
        double d5 = this.g;
        Double.isNaN(d4);
        int iRound = i2 - ((int) Math.round((d4 * d5) / 2.0d));
        this.i = iRound;
        Rect rect = this.j;
        if (rect != null) {
            int i3 = this.h;
            double d6 = this.f2722c;
            double d7 = this.g;
            Double.isNaN(d6);
            int iRound2 = ((int) Math.round(d6 * d7)) + i3;
            int i4 = this.i;
            double d8 = this.f2723d;
            double d9 = this.g;
            Double.isNaN(d8);
            rect.set(i3, iRound, iRound2, i4 + ((int) Math.round(d8 * d9)));
        }
        BitmapDrawable bitmapDrawable = this.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(this.j);
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        double d2 = i;
        double d3 = i2;
        int i5 = this.f2724e;
        double d4 = i5;
        double d5 = this.g;
        Double.isNaN(d4);
        if (d2 < d4 * d5) {
            double d6 = i5;
            Double.isNaN(d6);
            d2 = d6 * d5;
        }
        int i6 = this.f;
        double d7 = i6;
        double d8 = this.g;
        Double.isNaN(d7);
        if (d3 < d7 * d8) {
            double d9 = i6;
            Double.isNaN(d9);
            d3 = d9 * d8;
        }
        int i7 = this.f2724e;
        double d10 = i7;
        double d11 = this.g;
        Double.isNaN(d10);
        double d12 = i3;
        if ((d10 * d11) + d2 > d12) {
            double d13 = i7;
            Double.isNaN(d13);
            Double.isNaN(d12);
            d2 = d12 - (d13 * d11);
        }
        int i8 = this.f;
        double d14 = i8;
        double d15 = this.g;
        Double.isNaN(d14);
        double d16 = i4;
        if ((d14 * d15) + d3 > d16) {
            double d17 = i8;
            Double.isNaN(d17);
            Double.isNaN(d16);
            d3 = d16 - (d17 * d15);
        }
        double d18 = this.f2724e;
        double d19 = this.g;
        Double.isNaN(d18);
        int i9 = (int) (d2 - (d18 * d19));
        this.h = i9;
        double d20 = this.f;
        Double.isNaN(d20);
        int i10 = (int) (d3 - (d20 * d19));
        this.i = i10;
        Rect rect = this.j;
        if (rect != null) {
            double d21 = this.f2722c;
            Double.isNaN(d21);
            int iRound = ((int) Math.round(d21 * d19)) + i9;
            int i11 = this.i;
            double d22 = this.f2723d;
            double d23 = this.g;
            Double.isNaN(d22);
            rect.set(i9, i10, iRound, i11 + ((int) Math.round(d22 * d23)));
            BitmapDrawable bitmapDrawable = this.f2721b;
            if (bitmapDrawable != null) {
                bitmapDrawable.setBounds(this.j);
            }
        }
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6) {
        double d2 = i;
        double d3 = i2;
        double d4 = i3;
        int i7 = this.f2724e;
        double d5 = i7;
        double d6 = this.g;
        Double.isNaN(d5);
        Double.isNaN(d4);
        if (d2 < (d5 * d6) + d4) {
            double d7 = i7;
            Double.isNaN(d7);
            Double.isNaN(d4);
            d2 = (d7 * d6) + d4;
        }
        double d8 = i4;
        int i8 = this.f;
        double d9 = i8;
        double d10 = this.g;
        Double.isNaN(d9);
        Double.isNaN(d8);
        if (d3 < (d9 * d10) + d8) {
            double d11 = i8;
            Double.isNaN(d11);
            Double.isNaN(d8);
            d3 = (d11 * d10) + d8;
        }
        int i9 = this.f2724e;
        double d12 = i9;
        double d13 = this.g;
        Double.isNaN(d12);
        double d14 = i3 + i5;
        if ((d12 * d13) + d2 > d14) {
            double d15 = i9;
            Double.isNaN(d15);
            Double.isNaN(d14);
            d2 = d14 - (d15 * d13);
        }
        int i10 = this.f;
        double d16 = i10;
        double d17 = this.g;
        Double.isNaN(d16);
        double d18 = i4 + i6;
        if ((d16 * d17) + d3 > d18) {
            double d19 = i10;
            Double.isNaN(d19);
            Double.isNaN(d18);
            d3 = d18 - (d19 * d17);
        }
        double d20 = this.f2724e;
        double d21 = this.g;
        Double.isNaN(d20);
        int i11 = (int) (d2 - (d20 * d21));
        this.h = i11;
        double d22 = this.f;
        Double.isNaN(d22);
        int i12 = (int) (d3 - (d22 * d21));
        this.i = i12;
        Rect rect = this.j;
        if (rect != null) {
            double d23 = this.f2722c;
            Double.isNaN(d23);
            int iRound = ((int) Math.round(d23 * d21)) + i11;
            int i13 = this.i;
            double d24 = this.f2723d;
            double d25 = this.g;
            Double.isNaN(d24);
            rect.set(i11, i12, iRound, i13 + ((int) Math.round(d24 * d25)));
            BitmapDrawable bitmapDrawable = this.f2721b;
            if (bitmapDrawable != null) {
                bitmapDrawable.setBounds(this.j);
            }
        }
    }

    public void a(Rect rect) {
        this.j.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f2721b.setBounds(this.j);
    }

    public void b() {
        BitmapDrawable bitmapDrawable = this.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.getBitmap().recycle();
        }
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.a.recycle();
        }
        this.f2721b = null;
        this.a = null;
    }

    public void b(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        int i3 = this.h + i;
        this.h = i3;
        int i4 = this.i + i2;
        this.i = i4;
        Rect rect = this.j;
        if (rect != null) {
            double d2 = this.f2722c;
            double d3 = this.g;
            Double.isNaN(d2);
            int iRound = ((int) Math.round(d2 * d3)) + i3;
            int i5 = this.i;
            double d4 = this.f2723d;
            double d5 = this.g;
            Double.isNaN(d4);
            rect.set(i3, i4, iRound, i5 + ((int) Math.round(d4 * d5)));
        }
        BitmapDrawable bitmapDrawable = this.f2721b;
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(this.j);
        }
    }
}
