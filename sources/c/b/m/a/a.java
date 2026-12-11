package c.b.m.a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import c.b.q.n0;
import c.e.k;
import c.w.a.a.h;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class a extends c.b.m.a.d implements c.h.f.k.a {
    public c p;
    public g q;
    public int r;
    public int s;
    public boolean t;

    public static class b extends g {
        public final Animatable a;

        public b(Animatable animatable) {
            super(null);
            this.a = animatable;
        }

        @Override // c.b.m.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // c.b.m.a.a.g
        public void d() {
            this.a.stop();
        }
    }

    public static class c extends c.b.m.a.d.a {
        public c.e.g<Long> K;
        public k<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            k<Integer> kVar;
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                kVar = cVar.L;
            } else {
                this.K = new c.e.g<>();
                kVar = new k<>(10);
            }
            this.L = kVar;
        }

        public static long a(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        public int a(int i, int i2, Drawable drawable, boolean z) {
            int iA = super.a(drawable);
            long jA = a(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iA;
            this.K.a(jA, Long.valueOf(j2 | j));
            if (z) {
                this.K.a(a(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iA;
        }

        public int b(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.b(i, 0).intValue();
        }

        public int b(int[] iArr) {
            int iA = super.a(iArr);
            return iA >= 0 ? iA : super.a(StateSet.WILD_CARD);
        }

        @Override // c.b.m.a.d.a, c.b.m.a.b.c
        public void d() {
            this.K = this.K.m0clone();
            this.L = this.L.m1clone();
        }

        @Override // c.b.m.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // c.b.m.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class d extends g {
        public final c.w.a.a.c a;

        public d(c.w.a.a.c cVar) {
            super(null);
            this.a = cVar;
        }

        @Override // c.b.m.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // c.b.m.a.a.g
        public void d() {
            this.a.stop();
        }
    }

    public static class e extends g {
        public final ObjectAnimator a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f512b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                objectAnimatorOfInt.setAutoCancel(true);
            }
            objectAnimatorOfInt.setDuration(fVar.f514c);
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f512b = z2;
            this.a = objectAnimatorOfInt;
        }

        @Override // c.b.m.a.a.g
        public boolean a() {
            return this.f512b;
        }

        @Override // c.b.m.a.a.g
        public void b() {
            this.a.reverse();
        }

        @Override // c.b.m.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // c.b.m.a.a.g
        public void d() {
            this.a.cancel();
        }
    }

    public static class f implements TimeInterpolator {
        public int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f514c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f513b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f514c = i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f514c) + 0.5f);
            int i2 = this.f513b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f514c : 0.0f);
        }
    }

    public static abstract class g {
        public /* synthetic */ g(C0011a c0011a) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.r = -1;
        this.s = -1;
        c cVar2 = new c(cVar, this, resources);
        super.a(cVar2);
        this.p = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    public static a a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        Drawable drawable;
        Drawable drawableCreateFromXmlInner;
        Drawable drawable2;
        int next;
        int next2;
        String name = xmlPullParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        Drawable drawableCreateFromXmlInner2 = null;
        a aVar = new a(null, null);
        TypedArray typedArrayA = b.a.a.a.a.a(resources, theme, attributeSet, c.b.n.b.AnimatedStateListDrawableCompat);
        int i = 1;
        aVar.setVisible(typedArrayA.getBoolean(c.b.n.b.AnimatedStateListDrawableCompat_android_visible, true), true);
        c cVar = aVar.p;
        if (Build.VERSION.SDK_INT >= 21) {
            cVar.f523d |= typedArrayA.getChangingConfigurations();
        }
        cVar.i = typedArrayA.getBoolean(c.b.n.b.AnimatedStateListDrawableCompat_android_variablePadding, cVar.i);
        cVar.l = typedArrayA.getBoolean(c.b.n.b.AnimatedStateListDrawableCompat_android_constantSize, cVar.l);
        cVar.A = typedArrayA.getInt(c.b.n.b.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A);
        cVar.B = typedArrayA.getInt(c.b.n.b.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B);
        aVar.setDither(typedArrayA.getBoolean(c.b.n.b.AnimatedStateListDrawableCompat_android_dither, cVar.x));
        aVar.f515b.a(resources);
        typedArrayA.recycle();
        int depth2 = xmlPullParser.getDepth() + 1;
        while (true) {
            int next3 = xmlPullParser.next();
            if (next3 == i || ((depth = xmlPullParser.getDepth()) < depth2 && next3 == 3)) {
                break;
            }
            if (next3 == 2 && depth <= depth2) {
                if (xmlPullParser.getName().equals("item")) {
                    TypedArray typedArrayA2 = b.a.a.a.a.a(resources, theme, attributeSet, c.b.n.b.AnimatedStateListDrawableItem);
                    int resourceId = typedArrayA2.getResourceId(c.b.n.b.AnimatedStateListDrawableItem_android_id, 0);
                    int resourceId2 = typedArrayA2.getResourceId(c.b.n.b.AnimatedStateListDrawableItem_android_drawable, -1);
                    if (resourceId2 > 0) {
                        drawableCreateFromXmlInner2 = n0.a().b(context, resourceId2);
                    }
                    typedArrayA2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i2 = 0;
                    for (int i3 = 0; i3 < attributeCount; i3++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i3);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i4 = i2 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i2] = attributeNameResource;
                            i2 = i4;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i2);
                    if (drawableCreateFromXmlInner2 == null) {
                        do {
                            next2 = xmlPullParser.next();
                        } while (next2 == 4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        drawableCreateFromXmlInner2 = xmlPullParser.getName().equals("vector") ? h.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
                    }
                    if (drawableCreateFromXmlInner2 == null) {
                        throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                    }
                    c cVar2 = aVar.p;
                    int iA = cVar2.a(drawableCreateFromXmlInner2);
                    cVar2.J[iA] = iArrTrimStateSet;
                    cVar2.L.c(iA, Integer.valueOf(resourceId));
                } else {
                    if (xmlPullParser.getName().equals("transition")) {
                        TypedArray typedArrayA3 = b.a.a.a.a.a(resources, theme, attributeSet, c.b.n.b.AnimatedStateListDrawableTransition);
                        int resourceId3 = typedArrayA3.getResourceId(c.b.n.b.AnimatedStateListDrawableTransition_android_fromId, -1);
                        int resourceId4 = typedArrayA3.getResourceId(c.b.n.b.AnimatedStateListDrawableTransition_android_toId, -1);
                        int resourceId5 = typedArrayA3.getResourceId(c.b.n.b.AnimatedStateListDrawableTransition_android_drawable, -1);
                        Drawable drawableB = resourceId5 > 0 ? n0.a().b(context, resourceId5) : null;
                        boolean z = typedArrayA3.getBoolean(c.b.n.b.AnimatedStateListDrawableTransition_android_reversible, false);
                        typedArrayA3.recycle();
                        if (drawableB == null) {
                            do {
                                next = xmlPullParser.next();
                            } while (next == 4);
                            if (next != 2) {
                                throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                            }
                            if (xmlPullParser.getName().equals("animated-vector")) {
                                drawable = null;
                                drawableB = new c.w.a.a.c(context, null, null);
                                drawableB.inflate(resources, xmlPullParser, attributeSet, theme);
                            } else {
                                drawable2 = null;
                                drawableCreateFromXmlInner = Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
                            }
                            if (drawableCreateFromXmlInner != null) {
                                throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                            }
                            if (resourceId3 != -1 || resourceId4 == -1) {
                                throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
                            }
                            aVar.p.a(resourceId3, resourceId4, drawableCreateFromXmlInner, z);
                            drawableCreateFromXmlInner2 = drawable2;
                        } else {
                            drawable = null;
                        }
                        Drawable drawable3 = drawable;
                        drawableCreateFromXmlInner = drawableB;
                        drawable2 = drawable3;
                        if (drawableCreateFromXmlInner != null) {
                            throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        if (resourceId3 != -1) {
                        }
                        throw new XmlPullParserException(d.a.a.a.a.a(xmlPullParser, new StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
                    }
                    i = 1;
                }
                drawableCreateFromXmlInner2 = null;
                i = 1;
            }
        }
        aVar.onStateChange(aVar.getState());
        return aVar;
    }

    @Override // c.b.m.a.d, c.b.m.a.b
    public c.b.m.a.b.c a() {
        return new c(this.p, this, null);
    }

    @Override // c.b.m.a.d, c.b.m.a.b
    public c.b.m.a.d.a a() {
        return new c(this.p, this, null);
    }

    @Override // c.b.m.a.d, c.b.m.a.b
    public void a(c.b.m.a.b.c cVar) {
        super.a(cVar);
        if (cVar instanceof c) {
            this.p = (c) cVar;
        }
    }

    @Override // c.b.m.a.d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // c.b.m.a.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.q;
        if (gVar != null) {
            gVar.d();
            this.q = null;
            a(this.r);
            this.r = -1;
            this.s = -1;
        }
    }

    @Override // c.b.m.a.d, c.b.m.a.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.t) {
            super.mutate();
            if (this == this) {
                this.p.d();
                this.t = true;
            }
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    @Override // c.b.m.a.d, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        c cVar;
        int iB;
        int iB2;
        boolean z;
        int iLongValue;
        boolean z2;
        Object obj;
        g bVar;
        boolean z3;
        int iB3 = this.p.b(iArr);
        int i = this.h;
        boolean z4 = false;
        if (iB3 != i) {
            g gVar = this.q;
            if (gVar == null) {
                this.q = null;
                this.s = -1;
                this.r = -1;
                cVar = this.p;
                iB = cVar.b(i);
                iB2 = cVar.b(iB3);
                if (iB2 != 0 && iB != 0) {
                    iLongValue = (int) cVar.K.b(c.a(iB, iB2), -1L).longValue();
                    if (iLongValue >= 0) {
                        if ((cVar.K.b(c.a(iB, iB2), -1L).longValue() & 8589934592L) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        a(iLongValue);
                        obj = this.f517d;
                        if (obj instanceof AnimationDrawable) {
                            if ((cVar.K.b(c.a(iB, iB2), -1L).longValue() & 4294967296L) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bVar = new e((AnimationDrawable) obj, z3, z2);
                        } else if (obj instanceof c.w.a.a.c) {
                            bVar = new d((c.w.a.a.c) obj);
                        } else if (obj instanceof Animatable) {
                            bVar = new b((Animatable) obj);
                        }
                        bVar.c();
                        this.q = bVar;
                        this.s = i;
                        this.r = iB3;
                        z = true;
                    }
                }
                z = false;
            } else {
                if (iB3 != this.r) {
                    if (iB3 == this.s && gVar.a()) {
                        gVar.b();
                        this.r = this.s;
                        this.s = iB3;
                    } else {
                        i = this.r;
                        gVar.d();
                        this.q = null;
                        this.s = -1;
                        this.r = -1;
                        cVar = this.p;
                        iB = cVar.b(i);
                        iB2 = cVar.b(iB3);
                        if (iB2 != 0) {
                            iLongValue = (int) cVar.K.b(c.a(iB, iB2), -1L).longValue();
                            if (iLongValue >= 0) {
                                if ((cVar.K.b(c.a(iB, iB2), -1L).longValue() & 8589934592L) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                a(iLongValue);
                                obj = this.f517d;
                                if (obj instanceof AnimationDrawable) {
                                    if ((cVar.K.b(c.a(iB, iB2), -1L).longValue() & 4294967296L) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    bVar = new e((AnimationDrawable) obj, z3, z2);
                                } else if (obj instanceof c.w.a.a.c) {
                                    bVar = new d((c.w.a.a.c) obj);
                                } else if (obj instanceof Animatable) {
                                    bVar = new b((Animatable) obj);
                                }
                                bVar.c();
                                this.q = bVar;
                                this.s = i;
                                this.r = iB3;
                            }
                        }
                        z = false;
                    }
                }
                z = true;
            }
            if (z || a(iB3)) {
                z4 = true;
            }
        }
        Drawable drawable = this.f517d;
        return drawable != null ? z4 | drawable.setState(iArr) : z4;
    }

    @Override // c.b.m.a.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (this.q != null && (visible || z2)) {
            if (z) {
                this.q.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
