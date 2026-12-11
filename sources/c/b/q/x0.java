package c.b.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class x0 {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f769c;

    public x0(Context context, TypedArray typedArray) {
        this.a = context;
        this.f768b = typedArray;
    }

    public static x0 a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static x0 a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public float a(int i, float f) {
        return this.f768b.getDimension(i, f);
    }

    public int a(int i, int i2) {
        return this.f768b.getColor(i, i2);
    }

    public ColorStateList a(int i) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!this.f768b.hasValue(i) || (resourceId = this.f768b.getResourceId(i, 0)) == 0 || (colorStateListB = c.b.l.a.a.b(this.a, resourceId)) == null) ? this.f768b.getColorStateList(i) : colorStateListB;
    }

    public Typeface a(int i, int i2, c.h.e.c.g gVar) {
        int resourceId = this.f768b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f769c == null) {
            this.f769c = new TypedValue();
        }
        Context context = this.a;
        TypedValue typedValue = this.f769c;
        if (context.isRestricted()) {
            return null;
        }
        return b.a.a.a.a.a(context, resourceId, typedValue, i2, gVar, (Handler) null, true);
    }

    public boolean a(int i, boolean z) {
        return this.f768b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f768b.getDimensionPixelOffset(i, i2);
    }

    public Drawable b(int i) {
        int resourceId;
        return (!this.f768b.hasValue(i) || (resourceId = this.f768b.getResourceId(i, 0)) == 0) ? this.f768b.getDrawable(i) : c.b.l.a.a.c(this.a, resourceId);
    }

    public int c(int i, int i2) {
        return this.f768b.getDimensionPixelSize(i, i2);
    }

    public Drawable c(int i) {
        int resourceId;
        if (!this.f768b.hasValue(i) || (resourceId = this.f768b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return j.a().a(this.a, resourceId, true);
    }

    public int d(int i, int i2) {
        return this.f768b.getInt(i, i2);
    }

    public String d(int i) {
        return this.f768b.getString(i);
    }

    public int e(int i, int i2) {
        return this.f768b.getInteger(i, i2);
    }

    public CharSequence e(int i) {
        return this.f768b.getText(i);
    }

    public int f(int i, int i2) {
        return this.f768b.getLayoutDimension(i, i2);
    }

    public boolean f(int i) {
        return this.f768b.hasValue(i);
    }

    public int g(int i, int i2) {
        return this.f768b.getResourceId(i, i2);
    }
}
