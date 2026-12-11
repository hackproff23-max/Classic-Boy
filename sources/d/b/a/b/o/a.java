package d.b.a.b.o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import c.h.l.p;
import d.b.a.a.b.l.o;
import d.b.a.b.c0.h;
import d.b.a.b.d;
import d.b.a.b.h0.g;
import d.b.a.b.i;
import d.b.a.b.j;
import d.b.a.b.k;
import d.b.a.b.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f2145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f2146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f2147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2148e;
    public final float f;
    public final float g;
    public final float h;
    public final C0078a i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public WeakReference<View> p;
    public WeakReference<ViewGroup> q;

    /* JADX INFO: renamed from: d.b.a.b.o.a$a, reason: collision with other inner class name */
    public static final class C0078a implements Parcelable {
        public static final Parcelable.Creator<C0078a> CREATOR = new C0079a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2152e;
        public int f;
        public CharSequence g;
        public int h;
        public int i;

        /* JADX INFO: renamed from: d.b.a.b.o.a$a$a, reason: collision with other inner class name */
        public static class C0079a implements Parcelable.Creator<C0078a> {
            @Override // android.os.Parcelable.Creator
            public C0078a createFromParcel(Parcel parcel) {
                return new C0078a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0078a[] newArray(int i) {
                return new C0078a[i];
            }
        }

        public C0078a(Context context) {
            this.f2151d = 255;
            this.f2152e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(k.TextAppearance_MaterialComponents_Badge, l.TextAppearance);
            typedArrayObtainStyledAttributes.getDimension(l.TextAppearance_android_textSize, 0.0f);
            ColorStateList colorStateListA = o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColor);
            o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorHint);
            o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorLink);
            typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_textStyle, 0);
            typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_typeface, 1);
            int i = l.TextAppearance_fontFamily;
            i = typedArrayObtainStyledAttributes.hasValue(i) ? i : l.TextAppearance_android_fontFamily;
            typedArrayObtainStyledAttributes.getResourceId(i, 0);
            typedArrayObtainStyledAttributes.getString(i);
            typedArrayObtainStyledAttributes.getBoolean(l.TextAppearance_textAllCaps, false);
            o.a(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_shadowColor);
            typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDx, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDy, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowRadius, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.f2150c = colorStateListA.getDefaultColor();
            this.g = context.getString(j.mtrl_badge_numberless_content_description);
            this.h = i.mtrl_badge_content_description;
        }

        public C0078a(Parcel parcel) {
            this.f2151d = 255;
            this.f2152e = -1;
            this.f2149b = parcel.readInt();
            this.f2150c = parcel.readInt();
            this.f2151d = parcel.readInt();
            this.f2152e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readString();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2149b);
            parcel.writeInt(this.f2150c);
            parcel.writeInt(this.f2151d);
            parcel.writeInt(this.f2152e);
            parcel.writeInt(this.f);
            parcel.writeString(this.g.toString());
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
        }
    }

    public a(Context context) {
        d.b.a.b.e0.b bVar;
        Context context2;
        this.f2145b = new WeakReference<>(context);
        d.b.a.b.c0.j.a(context, d.b.a.b.c0.j.f2015b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f2148e = new Rect();
        this.f2146c = new g();
        this.f = resources.getDimensionPixelSize(d.mtrl_badge_radius);
        this.h = resources.getDimensionPixelSize(d.mtrl_badge_long_text_horizontal_padding);
        this.g = resources.getDimensionPixelSize(d.mtrl_badge_with_text_radius);
        h hVar = new h(this);
        this.f2147d = hVar;
        hVar.a.setTextAlign(Paint.Align.CENTER);
        this.i = new C0078a(context);
        int i = k.TextAppearance_MaterialComponents_Badge;
        Context context3 = this.f2145b.get();
        if (context3 == null || this.f2147d.f == (bVar = new d.b.a.b.e0.b(context3, i)) || (context2 = this.f2145b.get()) == null) {
            return;
        }
        this.f2147d.a(bVar, context2);
        e();
    }

    @Override // d.b.a.b.c0.h.b
    public void a() {
        invalidateSelf();
    }

    public final String b() {
        if (c() <= this.l) {
            return Integer.toString(c());
        }
        Context context = this.f2145b.get();
        return context == null ? "" : context.getString(j.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.l), "+");
    }

    public int c() {
        if (d()) {
            return this.i.f2152e;
        }
        return 0;
    }

    public boolean d() {
        return this.i.f2152e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.i.f2151d == 0 || !isVisible()) {
            return;
        }
        this.f2146c.draw(canvas);
        if (d()) {
            Rect rect = new Rect();
            String strB = b();
            this.f2147d.a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.j, this.k + (rect.height() / 2), this.f2147d.a);
        }
    }

    public final void e() {
        float fA;
        Context context = this.f2145b.get();
        WeakReference<View> weakReference = this.p;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f2148e);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<ViewGroup> weakReference2 = this.q;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null || b.a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        int i = this.i.i;
        this.k = (i == 8388691 || i == 8388693) ? rect2.bottom : rect2.top;
        if (c() <= 9) {
            fA = !d() ? this.f : this.g;
            this.m = fA;
            this.o = fA;
        } else {
            float f = this.g;
            this.m = f;
            this.o = f;
            fA = (this.f2147d.a(b()) / 2.0f) + this.h;
        }
        this.n = fA;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(d() ? d.mtrl_badge_text_horizontal_edge_offset : d.mtrl_badge_horizontal_edge_offset);
        int i2 = this.i.i;
        float f2 = (i2 == 8388659 || i2 == 8388691 ? p.l(view) != 0 : p.l(view) == 0) ? (rect2.right + this.n) - dimensionPixelSize : (rect2.left - this.n) + dimensionPixelSize;
        this.j = f2;
        b.a(this.f2148e, f2, this.k, this.n, this.o);
        g gVar = this.f2146c;
        gVar.setShapeAppearanceModel(gVar.f2044b.a.a(this.m));
        if (rect.equals(this.f2148e)) {
            return;
        }
        this.f2146c.setBounds(this.f2148e);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i.f2151d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2148e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2148e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, d.b.a.b.c0.h.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.i.f2151d = i;
        this.f2147d.a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
