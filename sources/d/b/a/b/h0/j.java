package d.b.a.b.h0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f2052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f2053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f2054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2055e;
    public c f;
    public c g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    public static final class b {
        public d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f2056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f2057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f2058d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f2059e;
        public c f;
        public c g;
        public c h;
        public f i;
        public f j;
        public f k;
        public f l;

        public b() {
            this.a = new i();
            this.f2056b = new i();
            this.f2057c = new i();
            this.f2058d = new i();
            this.f2059e = new d.b.a.b.h0.a(0.0f);
            this.f = new d.b.a.b.h0.a(0.0f);
            this.g = new d.b.a.b.h0.a(0.0f);
            this.h = new d.b.a.b.h0.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
        }

        public b(j jVar) {
            this.a = new i();
            this.f2056b = new i();
            this.f2057c = new i();
            this.f2058d = new i();
            this.f2059e = new d.b.a.b.h0.a(0.0f);
            this.f = new d.b.a.b.h0.a(0.0f);
            this.g = new d.b.a.b.h0.a(0.0f);
            this.h = new d.b.a.b.h0.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
            this.a = jVar.a;
            this.f2056b = jVar.f2052b;
            this.f2057c = jVar.f2053c;
            this.f2058d = jVar.f2054d;
            this.f2059e = jVar.f2055e;
            this.f = jVar.f;
            this.g = jVar.g;
            this.h = jVar.h;
            this.i = jVar.i;
            this.j = jVar.j;
            this.k = jVar.k;
            this.l = jVar.l;
        }

        public static float a(d dVar) {
            if (dVar instanceof i) {
                return ((i) dVar).a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).a;
            }
            return -1.0f;
        }

        public b a(float f) {
            this.h = new d.b.a.b.h0.a(f);
            return this;
        }

        public j a() {
            return new j(this, null);
        }

        public b b(float f) {
            this.g = new d.b.a.b.h0.a(f);
            return this;
        }

        public b c(float f) {
            this.f2059e = new d.b.a.b.h0.a(f);
            return this;
        }

        public b d(float f) {
            this.f = new d.b.a.b.h0.a(f);
            return this;
        }
    }

    public j() {
        this.a = new i();
        this.f2052b = new i();
        this.f2053c = new i();
        this.f2054d = new i();
        this.f2055e = new d.b.a.b.h0.a(0.0f);
        this.f = new d.b.a.b.h0.a(0.0f);
        this.g = new d.b.a.b.h0.a(0.0f);
        this.h = new d.b.a.b.h0.a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public /* synthetic */ j(b bVar, a aVar) {
        this.a = bVar.a;
        this.f2052b = bVar.f2056b;
        this.f2053c = bVar.f2057c;
        this.f2054d = bVar.f2058d;
        this.f2055e = bVar.f2059e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    public static c a(TypedArray typedArray, int i, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new d.b.a.b.h0.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new h(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public static b a(Context context, int i, int i2, c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, d.b.a.b.l.ShapeAppearance);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(d.b.a.b.l.ShapeAppearance_cornerFamily, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(d.b.a.b.l.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(d.b.a.b.l.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(d.b.a.b.l.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(d.b.a.b.l.ShapeAppearance_cornerFamilyBottomLeft, i3);
            c cVarA = a(typedArrayObtainStyledAttributes, d.b.a.b.l.ShapeAppearance_cornerSize, cVar);
            c cVarA2 = a(typedArrayObtainStyledAttributes, d.b.a.b.l.ShapeAppearance_cornerSizeTopLeft, cVarA);
            c cVarA3 = a(typedArrayObtainStyledAttributes, d.b.a.b.l.ShapeAppearance_cornerSizeTopRight, cVarA);
            c cVarA4 = a(typedArrayObtainStyledAttributes, d.b.a.b.l.ShapeAppearance_cornerSizeBottomRight, cVarA);
            c cVarA5 = a(typedArrayObtainStyledAttributes, d.b.a.b.l.ShapeAppearance_cornerSizeBottomLeft, cVarA);
            b bVar = new b();
            d dVarA = o.a(i4);
            bVar.a = dVarA;
            float fA = b.a(dVarA);
            if (fA != -1.0f) {
                bVar.c(fA);
            }
            bVar.f2059e = cVarA2;
            d dVarA2 = o.a(i5);
            bVar.f2056b = dVarA2;
            float fA2 = b.a(dVarA2);
            if (fA2 != -1.0f) {
                bVar.d(fA2);
            }
            bVar.f = cVarA3;
            d dVarA3 = o.a(i6);
            bVar.f2057c = dVarA3;
            float fA3 = b.a(dVarA3);
            if (fA3 != -1.0f) {
                bVar.b(fA3);
            }
            bVar.g = cVarA4;
            d dVarA4 = o.a(i7);
            bVar.f2058d = dVarA4;
            float fA4 = b.a(dVarA4);
            if (fA4 != -1.0f) {
                bVar.a(fA4);
            }
            bVar.h = cVarA5;
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b a(Context context, AttributeSet attributeSet, int i, int i2) {
        d.b.a.b.h0.a aVar = new d.b.a.b.h0.a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.a.b.l.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(d.b.a.b.l.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public j a(float f) {
        b bVar = new b(this);
        bVar.c(f);
        bVar.d(f);
        bVar.b(f);
        bVar.a(f);
        return bVar.a();
    }

    public boolean a(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.f2055e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f2052b instanceof i) && (this.a instanceof i) && (this.f2053c instanceof i) && (this.f2054d instanceof i));
    }
}
