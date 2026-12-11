package c.m.n;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Random;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class x extends EditText {
    public static final Pattern g = Pattern.compile("\\S+");
    public static final Property<x, Integer> h = new a(Integer.class, "streamPosition");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f1308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f1309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bitmap f1310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1311e;
    public ObjectAnimator f;

    public static class a extends Property<x, Integer> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Integer get(x xVar) {
            return Integer.valueOf(xVar.getStreamPosition());
        }

        @Override // android.util.Property
        public void set(x xVar, Integer num) {
            xVar.setStreamPosition(num.intValue());
        }
    }

    public class b extends ReplacementSpan {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1313c;

        public b(int i, int i2) {
            this.f1312b = i;
            this.f1313c = i2;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            int iMeasureText = (int) paint.measureText(charSequence, i, i2);
            int width = x.this.f1309c.getWidth();
            int i6 = width * 2;
            int i7 = iMeasureText / i6;
            int i8 = (iMeasureText % i6) / 2;
            boolean z = Build.VERSION.SDK_INT >= 17 && 1 == x.this.getLayoutDirection();
            x.this.f1308b.setSeed(this.f1312b);
            int alpha = paint.getAlpha();
            for (int i9 = 0; i9 < i7 && this.f1313c + i9 < x.this.f1311e; i9++) {
                float f2 = (width / 2) + (i9 * i6) + i8;
                float f3 = z ? ((f + iMeasureText) - f2) - width : f + f2;
                paint.setAlpha((x.this.f1308b.nextInt(4) + 1) * 63);
                Bitmap bitmap = x.this.f1308b.nextBoolean() ? x.this.f1310d : x.this.f1309c;
                canvas.drawBitmap(bitmap, f3, i4 - bitmap.getHeight(), paint);
            }
            paint.setAlpha(alpha);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            return (int) paint.measureText(charSequence, i, i2);
        }
    }

    public x(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1308b = new Random();
    }

    public x(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1308b = new Random();
    }

    public final Bitmap a(int i, float f) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i);
        return Bitmap.createScaledBitmap(bitmapDecodeResource, (int) (bitmapDecodeResource.getWidth() * f), (int) (bitmapDecodeResource.getHeight() * f), false);
    }

    public int getStreamPosition() {
        return this.f1311e;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1309c = a(c.m.d.lb_text_dot_one, 1.3f);
        this.f1310d = a(c.m.d.lb_text_dot_two, 1.3f);
        this.f1311e = -1;
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setText("");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(x.class.getCanonicalName());
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.a.a.a.a.a((TextView) this, callback));
    }

    public void setFinalRecognizedText(CharSequence charSequence) {
        setText(charSequence);
        bringPointIntoView(length());
    }

    public void setStreamPosition(int i) {
        this.f1311e = i;
        invalidate();
    }
}
