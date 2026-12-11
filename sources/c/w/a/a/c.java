package c.w.a.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c extends g implements c.w.a.a.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f1532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f1533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArgbEvaluator f1534e;
    public final Drawable.Callback f;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            c.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    public static class b extends Drawable.ConstantState {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f1536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AnimatorSet f1537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<Animator> f1538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c.e.a<Animator, String> f1539e;

        public b(b bVar, Drawable.Callback callback, Resources resources) {
            if (bVar != null) {
                this.a = bVar.a;
                h hVar = bVar.f1536b;
                if (hVar != null) {
                    Drawable.ConstantState constantState = hVar.getConstantState();
                    h hVar2 = (h) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    this.f1536b = hVar2;
                    hVar2.mutate();
                    this.f1536b = hVar2;
                    hVar2.setCallback(callback);
                    this.f1536b.setBounds(bVar.f1536b.getBounds());
                    this.f1536b.g = false;
                }
                ArrayList<Animator> arrayList = bVar.f1538d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f1538d = new ArrayList<>(size);
                    this.f1539e = new c.e.a<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = bVar.f1538d.get(i);
                        Animator animatorClone = animator.clone();
                        String orDefault = bVar.f1539e.getOrDefault(animator, null);
                        animatorClone.setTarget(this.f1536b.f1542c.f1557b.p.getOrDefault(orDefault, null));
                        this.f1538d.add(animatorClone);
                        this.f1539e.put(animatorClone, orDefault);
                    }
                    if (this.f1537c == null) {
                        this.f1537c = new AnimatorSet();
                    }
                    this.f1537c.playTogether(this.f1538d);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: renamed from: c.w.a.a.c$c, reason: collision with other inner class name */
    public static class C0050c extends Drawable.ConstantState {
        public final Drawable.ConstantState a;

        public C0050c(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c(null, null, null);
            Drawable drawableNewDrawable = this.a.newDrawable();
            cVar.f1541b = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c(null, null, null);
            Drawable drawableNewDrawable = this.a.newDrawable(resources);
            cVar.f1541b = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c(null, null, null);
            Drawable drawableNewDrawable = this.a.newDrawable(resources, theme);
            cVar.f1541b = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f);
            return cVar;
        }
    }

    public c() {
        this(null, null, null);
    }

    public c(Context context, b bVar, Resources resources) {
        this.f1534e = null;
        this.f = new a();
        this.f1533d = context;
        if (bVar != null) {
            this.f1532c = bVar;
        } else {
            this.f1532c = new b(bVar, this.f, resources);
        }
    }

    public final void a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f1534e == null) {
                    this.f1534e = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f1534e);
            }
        }
    }

    @Override // c.w.a.a.g, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f1541b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        drawable.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1541b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        return drawable.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f1532c.f1536b.draw(canvas);
        if (this.f1532c.f1537c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1541b;
        if (drawable == null) {
            return this.f1532c.f1536b.getAlpha();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1532c.a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1541b;
        if (drawable == null) {
            return this.f1532c.f1536b.getColorFilter();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1541b == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C0050c(this.f1541b.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f1532c.f1536b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f1532c.f1536b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getOpacity() : this.f1532c.f1536b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray typedArrayObtainAttributes;
        String str;
        XmlResourceParser animation;
        Animator animatorA;
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                drawable.inflate(resources, xmlPullParser, attributeSet, theme);
                return;
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
                return;
            }
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        for (int i = 1; eventType != i && (xmlPullParser.getDepth() >= depth || eventType != 3); i = 1) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    typedArrayObtainAttributes = b.a.a.a.a.a(resources, theme, attributeSet, c.w.a.a.a.f1531e);
                    int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        h hVarA = h.a(resources, resourceId, theme);
                        hVarA.g = false;
                        hVarA.setCallback(this.f);
                        h hVar = this.f1532c.f1536b;
                        if (hVar != null) {
                            hVar.setCallback(null);
                        }
                        this.f1532c.f1536b = hVarA;
                    }
                } else if ("target".equals(name)) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, c.w.a.a.a.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(i, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f1533d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    animation = resources2.getAnimation(resourceId2);
                                    try {
                                        try {
                                            str = "Can't load animation resource ID #0x";
                                            try {
                                                animatorA = b.a.a.a.a.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0, 1.0f);
                                                animation.close();
                                            } catch (IOException e2) {
                                                e = e2;
                                                Resources.NotFoundException notFoundException = new Resources.NotFoundException(str + Integer.toHexString(resourceId2));
                                                notFoundException.initCause(e);
                                                throw notFoundException;
                                            } catch (XmlPullParserException e3) {
                                                e = e3;
                                                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException(str + Integer.toHexString(resourceId2));
                                                notFoundException2.initCause(e);
                                                throw notFoundException2;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            if (animation != null) {
                                                animation.close();
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        str = "Can't load animation resource ID #0x";
                                    } catch (XmlPullParserException e5) {
                                        e = e5;
                                        str = "Can't load animation resource ID #0x";
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    animation = null;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                str = "Can't load animation resource ID #0x";
                            } catch (XmlPullParserException e7) {
                                e = e7;
                                str = "Can't load animation resource ID #0x";
                            }
                        }
                        animatorA.setTarget(this.f1532c.f1536b.f1542c.f1557b.p.getOrDefault(string, null));
                        if (Build.VERSION.SDK_INT < 21) {
                            a(animatorA);
                        }
                        b bVar = this.f1532c;
                        if (bVar.f1538d == null) {
                            bVar.f1538d = new ArrayList<>();
                            this.f1532c.f1539e = new c.e.a<>();
                        }
                        this.f1532c.f1538d.add(animatorA);
                        this.f1532c.f1539e.put(animatorA, string);
                    }
                } else {
                    continue;
                }
                typedArrayObtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        b bVar2 = this.f1532c;
        if (bVar2.f1537c == null) {
            bVar2.f1537c = new AnimatorSet();
        }
        bVar2.f1537c.playTogether(bVar2.f1538d);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1541b;
        return drawable != null ? b.a.a.a.a.c(drawable) : this.f1532c.f1536b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f1541b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f1532c.f1537c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.isStateful() : this.f1532c.f1536b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f1532c.f1536b.setBounds(rect);
        }
    }

    @Override // c.w.a.a.g, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.setLevel(i) : this.f1532c.f1536b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.setState(iArr) : this.f1532c.f1536b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f1532c.f1536b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, z);
            return;
        }
        h hVar = this.f1532c.f1536b;
        Drawable drawable2 = hVar.f1541b;
        if (drawable2 != null) {
            b.a.a.a.a.a(drawable2, z);
        } else {
            hVar.f1542c.f1560e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        h hVar = this.f1532c.f1536b;
        Drawable drawable2 = hVar.f1541b;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        } else {
            hVar.f1544e = colorFilter;
            hVar.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTint(int i) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.b(drawable, i);
        } else {
            this.f1532c.f1536b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, colorStateList);
        } else {
            this.f1532c.f1536b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, mode);
        } else {
            this.f1532c.f1536b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f1532c.f1536b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f1532c.f1537c.isStarted()) {
                return;
            }
            this.f1532c.f1537c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f1532c.f1537c.end();
        }
    }
}
