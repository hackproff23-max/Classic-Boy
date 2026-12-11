package d.b.a.b.x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Rect a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f2194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f2195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f2196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2197e;
    public final d.b.a.b.h0.j f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, d.b.a.b.h0.j jVar, Rect rect) {
        b.a.a.a.a.a(rect.left);
        b.a.a.a.a.a(rect.top);
        b.a.a.a.a.a(rect.right);
        b.a.a.a.a.a(rect.bottom);
        this.a = rect;
        this.f2194b = colorStateList2;
        this.f2195c = colorStateList;
        this.f2196d = colorStateList3;
        this.f2197e = i;
        this.f = jVar;
    }

    public static b a(Context context, int i) {
        if (!(i != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, d.b.a.b.l.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.b.a.b.l.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.b.a.b.l.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.b.a.b.l.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.b.a.b.l.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListA = d.b.a.a.b.l.o.a(context, typedArrayObtainStyledAttributes, d.b.a.b.l.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListA2 = d.b.a.a.b.l.o.a(context, typedArrayObtainStyledAttributes, d.b.a.b.l.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListA3 = d.b.a.a.b.l.o.a(context, typedArrayObtainStyledAttributes, d.b.a.b.l.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.b.a.b.l.MaterialCalendarItem_itemStrokeWidth, 0);
        d.b.a.b.h0.j jVarA = d.b.a.b.h0.j.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendarItem_itemShapeAppearanceOverlay, 0), new d.b.a.b.h0.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, jVarA, rect);
    }

    public void a(TextView textView) {
        d.b.a.b.h0.g gVar = new d.b.a.b.h0.g();
        d.b.a.b.h0.g gVar2 = new d.b.a.b.h0.g();
        gVar.setShapeAppearanceModel(this.f);
        gVar2.setShapeAppearanceModel(this.f);
        gVar.a(this.f2195c);
        gVar.a(this.f2197e, this.f2196d);
        textView.setTextColor(this.f2194b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f2194b.withAlpha(30), gVar, gVar2) : gVar;
        Rect rect = this.a;
        c.h.l.p.a(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
