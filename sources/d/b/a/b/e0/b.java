package d.b.a.b.e0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import c.h.e.c.g;
import d.b.a.a.b.l.o;
import d.b.a.b.l;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f2026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2029e;
    public final ColorStateList f;
    public final float g;
    public final float h;
    public final float i;
    public final int j;
    public boolean k = false;
    public Typeface l;

    public class a extends g {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // c.h.e.c.g
        public void a(int i) {
            b.this.k = true;
            this.a.a(i);
        }

        @Override // c.h.e.c.g
        public void a(Typeface typeface) {
            b bVar = b.this;
            bVar.l = Typeface.create(typeface, bVar.f2027c);
            b bVar2 = b.this;
            bVar2.k = true;
            this.a.a(bVar2.l, false);
        }
    }

    public b(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, l.TextAppearance);
        this.a = typedArrayObtainStyledAttributes.getDimension(l.TextAppearance_android_textSize, 0.0f);
        this.f2026b = o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColor);
        o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorHint);
        o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorLink);
        this.f2027c = typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_textStyle, 0);
        this.f2028d = typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_typeface, 1);
        int i2 = l.TextAppearance_fontFamily;
        i2 = typedArrayObtainStyledAttributes.hasValue(i2) ? i2 : l.TextAppearance_android_fontFamily;
        this.j = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.f2029e = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(l.TextAppearance_textAllCaps, false);
        this.f = o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_shadowColor);
        this.g = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDx, 0.0f);
        this.h = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDy, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        Typeface typeface;
        String str;
        if (this.l == null && (str = this.f2029e) != null) {
            this.l = Typeface.create(str, this.f2027c);
        }
        if (this.l == null) {
            int i = this.f2028d;
            if (i == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i != 2) {
                typeface = i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            this.l = typeface;
            this.l = Typeface.create(this.l, this.f2027c);
        }
    }

    public void a(Context context, TextPaint textPaint, d dVar) {
        a();
        a(textPaint, this.l);
        a(context, new c(this, textPaint, dVar));
        ColorStateList colorStateList = this.f2026b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.i;
        float f2 = this.g;
        float f3 = this.h;
        ColorStateList colorStateList2 = this.f;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void a(Context context, d dVar) {
        a();
        if (this.j == 0) {
            this.k = true;
        }
        if (this.k) {
            dVar.a(this.l, true);
            return;
        }
        try {
            int i = this.j;
            a aVar = new a(dVar);
            if (context.isRestricted()) {
                aVar.a(-4, (Handler) null);
            } else {
                b.a.a.a.a.a(context, i, new TypedValue(), 0, (g) aVar, (Handler) null, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.k = true;
            dVar.a(1);
        } catch (Exception e2) {
            StringBuilder sbA = d.a.a.a.a.a("Error loading font ");
            sbA.append(this.f2029e);
            Log.d("TextAppearance", sbA.toString(), e2);
            this.k = true;
            dVar.a(-3);
        }
    }

    public void a(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.f2027c;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.a);
    }
}
