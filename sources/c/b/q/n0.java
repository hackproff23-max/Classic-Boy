package c.b.q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {
    public static n0 i;
    public WeakHashMap<Context, c.e.k<ColorStateList>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.e.j<String, d> f709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.e.k<String> f710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, c.e.g<WeakReference<Drawable.ConstantState>>> f711d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f712e;
    public boolean f;
    public e g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final c j = new c(6);

    public static class a implements d {
        @Override // c.b.q.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return c.b.m.a.a.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e2);
                return null;
            }
        }
    }

    public static class b implements d {
        @Override // c.b.q.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                c.w.a.a.c cVar = new c.w.a.a.c(context, null, null);
                cVar.inflate(resources, xmlPullParser, attributeSet, theme);
                return cVar;
            } catch (Exception e2) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e2);
                return null;
            }
        }
    }

    public static class c extends c.e.h<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }
    }

    public interface d {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface e {
    }

    public static class f implements d {
        @Override // c.b.q.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return c.w.a.a.h.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e2);
                return null;
            }
        }
    }

    public static synchronized PorterDuffColorFilter a(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = j;
        if (cVar == null) {
            throw null;
        }
        int i3 = (i2 + 31) * 31;
        porterDuffColorFilterA = cVar.a(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i2, mode);
            c cVar2 = j;
            if (cVar2 == null) {
                throw null;
            }
            cVar2.a(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public static synchronized n0 a() {
        if (i == null) {
            n0 n0Var = new n0();
            i = n0Var;
            if (Build.VERSION.SDK_INT < 24) {
                n0Var.a("vector", new f());
                n0Var.a("animated-vector", new b());
                n0Var.a("animated-selector", new a());
            }
        }
        return i;
    }

    public static void a(Drawable drawable, v0 v0Var, int[] iArr) {
        if (e0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if (v0Var.f749d || v0Var.f748c) {
            PorterDuffColorFilter porterDuffColorFilterA = null;
            ColorStateList colorStateList = v0Var.f749d ? v0Var.a : null;
            PorterDuff.Mode mode = v0Var.f748c ? v0Var.f747b : h;
            if (colorStateList != null && mode != null) {
                porterDuffColorFilterA = a(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilterA);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public final Drawable a(Context context, int i2) {
        if (this.f712e == null) {
            this.f712e = new TypedValue();
        }
        TypedValue typedValue = this.f712e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableA = a(context, j2);
        if (drawableA != null) {
            return drawableA;
        }
        e eVar = this.g;
        LayerDrawable layerDrawable = null;
        if (eVar != null) {
            if (i2 == c.b.e.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{b(context, c.b.e.abc_cab_background_internal_bg), b(context, c.b.e.abc_cab_background_top_mtrl_alpha)});
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r0 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized android.graphics.drawable.Drawable a(android.content.Context r5, int r6, boolean r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L6
            goto L2a
        L6:
            r0 = 1
            r4.f = r0     // Catch: java.lang.Throwable -> L47
            int r1 = c.b.n.a.abc_vector_test     // Catch: java.lang.Throwable -> L47
            android.graphics.drawable.Drawable r1 = r4.b(r5, r1)     // Catch: java.lang.Throwable -> L47
            r2 = 0
            if (r1 == 0) goto L49
            boolean r3 = r1 instanceof c.w.a.a.h     // Catch: java.lang.Throwable -> L47
            if (r3 != 0) goto L28
            java.lang.String r3 = "android.graphics.drawable.VectorDrawable"
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L47
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            if (r0 == 0) goto L49
        L2a:
            android.graphics.drawable.Drawable r0 = r4.d(r5, r6)     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L34
            android.graphics.drawable.Drawable r0 = r4.a(r5, r6)     // Catch: java.lang.Throwable -> L47
        L34:
            if (r0 != 0) goto L3a
            android.graphics.drawable.Drawable r0 = c.h.e.a.c(r5, r6)     // Catch: java.lang.Throwable -> L47
        L3a:
            if (r0 == 0) goto L40
            android.graphics.drawable.Drawable r0 = r4.a(r5, r6, r7, r0)     // Catch: java.lang.Throwable -> L47
        L40:
            if (r0 == 0) goto L45
            c.b.q.e0.b(r0)     // Catch: java.lang.Throwable -> L47
        L45:
            monitor-exit(r4)
            return r0
        L47:
            r5 = move-exception
            goto L53
        L49:
            r4.f = r2     // Catch: java.lang.Throwable -> L47
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L47
            java.lang.String r6 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat."
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L47
            throw r5     // Catch: java.lang.Throwable -> L47
        L53:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.q.n0.a(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public final Drawable a(Context context, int i2, boolean z, Drawable drawable) {
        LayerDrawable layerDrawable;
        Drawable drawableFindDrawableByLayerId;
        int i3;
        ColorStateList colorStateListC = c(context, i2);
        PorterDuff.Mode mode = null;
        if (colorStateListC != null) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableE = b.a.a.a.a.e(drawable);
            b.a.a.a.a.a(drawableE, colorStateListC);
            e eVar = this.g;
            if (eVar != null) {
                if (i2 == c.b.e.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            }
            if (mode == null) {
                return drawableE;
            }
            b.a.a.a.a.a(drawableE, mode);
            return drawableE;
        }
        e eVar2 = this.g;
        if (eVar2 != null) {
            j.a aVar = (j.a) eVar2;
            if (aVar == null) {
                throw null;
            }
            boolean z2 = true;
            if (i2 == c.b.e.abc_seekbar_track_material) {
                layerDrawable = (LayerDrawable) drawable;
                aVar.a(layerDrawable.findDrawableByLayerId(R.id.background), s0.b(context, c.b.a.colorControlNormal), j.f686b);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.secondaryProgress);
                i3 = c.b.a.colorControlNormal;
            } else {
                if (i2 == c.b.e.abc_ratingbar_material || i2 == c.b.e.abc_ratingbar_indicator_material || i2 == c.b.e.abc_ratingbar_small_material) {
                    layerDrawable = (LayerDrawable) drawable;
                    aVar.a(layerDrawable.findDrawableByLayerId(R.id.background), s0.a(context, c.b.a.colorControlNormal), j.f686b);
                    drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.secondaryProgress);
                    i3 = c.b.a.colorControlActivated;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return drawable;
                }
            }
            aVar.a(drawableFindDrawableByLayerId, s0.b(context, i3), j.f686b);
            aVar.a(layerDrawable.findDrawableByLayerId(R.id.progress), s0.b(context, c.b.a.colorControlActivated), j.f686b);
            if (z2) {
                return drawable;
            }
        }
        if (a(context, i2, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    public final synchronized Drawable a(Context context, long j2) {
        c.e.g<WeakReference<Drawable.ConstantState>> gVar = this.f711d.get(context);
        if (gVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceB = gVar.b(j2, null);
        if (weakReferenceB != null) {
            Drawable.ConstantState constantState = weakReferenceB.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iA = c.e.f.a(gVar.f831c, gVar.f833e, j2);
            if (iA >= 0) {
                Object[] objArr = gVar.f832d;
                Object obj = objArr[iA];
                Object obj2 = c.e.g.f;
                if (obj != obj2) {
                    objArr[iA] = obj2;
                    gVar.f830b = true;
                }
            }
        }
        return null;
    }

    public synchronized void a(Context context) {
        c.e.g<WeakReference<Drawable.ConstantState>> gVar = this.f711d.get(context);
        if (gVar != null) {
            gVar.a();
        }
    }

    public synchronized void a(e eVar) {
        this.g = eVar;
    }

    public final void a(String str, d dVar) {
        if (this.f709b == null) {
            this.f709b = new c.e.j<>();
        }
        this.f709b.put(str, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public boolean a(Context context, int i2, Drawable drawable) {
        int i3;
        int iRound;
        boolean z;
        boolean z2;
        e eVar = this.g;
        if (eVar != null) {
            j.a aVar = (j.a) eVar;
            if (aVar == null) {
                throw null;
            }
            PorterDuff.Mode mode = j.f686b;
            boolean zA = aVar.a(aVar.a, i2);
            int i4 = R.attr.colorBackground;
            if (zA) {
                i4 = c.b.a.colorControlNormal;
            } else if (aVar.a(aVar.f689c, i2)) {
                i4 = c.b.a.colorControlActivated;
            } else if (aVar.a(aVar.f690d, i2)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i2 == c.b.e.abc_list_divider_mtrl_alpha) {
                    i3 = R.attr.colorForeground;
                    iRound = Math.round(40.8f);
                    z = true;
                } else if (i2 != c.b.e.abc_dialog_material_background) {
                    i3 = 0;
                    iRound = -1;
                    z = false;
                }
                if (z) {
                    if (e0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.a(s0.b(context, i3), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
            }
            i3 = i4;
            iRound = -1;
            z = true;
            if (z) {
                if (e0.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(j.a(s0.b(context, i3), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean a(Context context, long j2, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            c.e.g<WeakReference<Drawable.ConstantState>> gVar = this.f711d.get(context);
            if (gVar == null) {
                gVar = new c.e.g<>();
                this.f711d.put(context, gVar);
            }
            gVar.c(j2, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public synchronized Drawable b(Context context, int i2) {
        return a(context, i2, false);
    }

    public synchronized ColorStateList c(Context context, int i2) {
        ColorStateList colorStateListB;
        c.e.k<ColorStateList> kVar;
        WeakHashMap<Context, c.e.k<ColorStateList>> weakHashMap = this.a;
        ColorStateList colorStateListB2 = null;
        colorStateListB = (weakHashMap == null || (kVar = weakHashMap.get(context)) == null) ? null : kVar.b(i2, null);
        if (colorStateListB == null) {
            if (this.g != null) {
                colorStateListB2 = ((j.a) this.g).b(context, i2);
            }
            if (colorStateListB2 != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap<>();
                }
                c.e.k<ColorStateList> kVar2 = this.a.get(context);
                if (kVar2 == null) {
                    kVar2 = new c.e.k<>(10);
                    this.a.put(context, kVar2);
                }
                kVar2.a(i2, colorStateListB2);
            }
            colorStateListB = colorStateListB2;
        }
        return colorStateListB;
    }

    public final Drawable d(Context context, int i2) {
        int next;
        c.e.j<String, d> jVar = this.f709b;
        if (jVar == null || jVar.isEmpty()) {
            return null;
        }
        c.e.k<String> kVar = this.f710c;
        if (kVar != null) {
            String strB = kVar.b(i2, null);
            if ("appcompat_skip_skip".equals(strB) || (strB != null && this.f709b.getOrDefault(strB, null) == null)) {
                return null;
            }
        } else {
            this.f710c = new c.e.k<>(10);
        }
        if (this.f712e == null) {
            this.f712e = new TypedValue();
        }
        TypedValue typedValue = this.f712e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableA = a(context, j2);
        if (drawableA != null) {
            return drawableA;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f710c.a(i2, name);
                d dVar = this.f709b.get(name);
                if (dVar != null) {
                    drawableA = dVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableA != null) {
                    drawableA.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, j2, drawableA);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableA == null) {
            this.f710c.a(i2, "appcompat_skip_skip");
        }
        return drawableA;
    }
}
