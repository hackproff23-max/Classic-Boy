package d.b.a.b.x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f2199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2201e;
    public final b f;
    public final b g;
    public final Paint h;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.b.a.a.b.l.o.a(context, d.b.a.b.b.materialCalendarStyle, g.class.getCanonicalName()), d.b.a.b.l.MaterialCalendar);
        this.a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_dayStyle, 0));
        this.g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_dayInvalidStyle, 0));
        this.f2198b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_daySelectedStyle, 0));
        this.f2199c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListA = d.b.a.a.b.l.o.a(context, typedArrayObtainStyledAttributes, d.b.a.b.l.MaterialCalendar_rangeFillColor);
        this.f2200d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_yearStyle, 0));
        this.f2201e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_yearSelectedStyle, 0));
        this.f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
