package d.b.a.b.b0;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import android.view.ViewTreeObserver;
import c.h.l.p;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import d.b.a.a.b.l.o;
import d.b.a.b.h0.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final TimeInterpolator A = d.b.a.b.m.a.f2117c;
    public static final int[] B = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] D = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] E = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] F = {R.attr.state_enabled};
    public static final int[] G = new int[0];
    public j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.b.a.b.h0.g f1987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1988c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1990e;
    public float f;
    public float g;
    public final d.b.a.b.c0.g h;
    public d.b.a.b.m.g i;
    public d.b.a.b.m.g j;
    public Animator k;
    public d.b.a.b.m.g l;
    public d.b.a.b.m.g m;
    public float n;
    public ArrayList<Animator.AnimatorListener> q;
    public ArrayList<Animator.AnimatorListener> r;
    public ArrayList<InterfaceC0072e> s;
    public final FloatingActionButton t;
    public final d.b.a.b.g0.b u;
    public ViewTreeObserver.OnPreDrawListener z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1989d = true;
    public float o = 1.0f;
    public int p = 0;
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final RectF x = new RectF();
    public final Matrix y = new Matrix();

    public class a extends d.b.a.b.m.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            e.this.o = f;
            matrix.getValues(this.a);
            matrix2.getValues(this.f2121b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f2121b;
                float f2 = fArr[i];
                float[] fArr2 = this.a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.f2122c.setValues(this.f2121b);
            return this.f2122c;
        }
    }

    public class b extends h {
        public b(e eVar) {
            super(null);
        }

        @Override // d.b.a.b.b0.e.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // d.b.a.b.b0.e.h
        public float a() {
            e eVar = e.this;
            return eVar.f1990e + eVar.f;
        }
    }

    public class d extends h {
        public d() {
            super(null);
        }

        @Override // d.b.a.b.b0.e.h
        public float a() {
            e eVar = e.this;
            return eVar.f1990e + eVar.g;
        }
    }

    /* JADX INFO: renamed from: d.b.a.b.b0.e$e, reason: collision with other inner class name */
    public interface InterfaceC0072e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // d.b.a.b.b0.e.h
        public float a() {
            return e.this.f1990e;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1996c;

        public /* synthetic */ h(d.b.a.b.b0.c cVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (e.this == null) {
                throw null;
            }
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.a) {
                d.b.a.b.h0.g gVar = e.this.f1987b;
                this.f1995b = gVar == null ? 0.0f : gVar.f2044b.o;
                this.f1996c = a();
                this.a = true;
            }
            e eVar = e.this;
            valueAnimator.getAnimatedFraction();
            if (eVar == null) {
                throw null;
            }
        }
    }

    public e(FloatingActionButton floatingActionButton, d.b.a.b.g0.b bVar) {
        this.t = floatingActionButton;
        this.u = bVar;
        d.b.a.b.c0.g gVar = new d.b.a.b.c0.g();
        this.h = gVar;
        gVar.a(B, a(new d()));
        this.h.a(C, a(new c()));
        this.h.a(D, a(new c()));
        this.h.a(E, a(new c()));
        this.h.a(F, a(new g()));
        this.h.a(G, a(new b(this)));
        this.n = this.t.getRotation();
    }

    public float a() {
        return this.f1990e;
    }

    public final AnimatorSet a(d.b.a.b.m.g gVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.t, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        gVar.a("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.t, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        gVar.a("scale").a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.t, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        gVar.a("scale").a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        this.y.reset();
        this.t.getDrawable();
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.t, new d.b.a.b.m.e(), new a(), new Matrix(this.y));
        gVar.a("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        o.a(animatorSet, (List<Animator>) arrayList);
        return animatorSet;
    }

    public final ValueAnimator a(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(A);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f2) {
        this.o = f2;
        Matrix matrix = this.y;
        matrix.reset();
        this.t.getDrawable();
        this.t.setImageMatrix(matrix);
    }

    public void a(float f2, float f3, float f4) {
        m();
    }

    public void a(ColorStateList colorStateList) {
    }

    public void a(Rect rect) {
        int sizeDimension = this.f1988c ? (0 - this.t.getSizeDimension()) / 2 : 0;
        float fA = this.f1989d ? a() + this.g : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fA));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fA * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void a(int[] iArr) {
        d.b.a.b.c0.g.b bVar;
        ValueAnimator valueAnimator;
        d.b.a.b.c0.g gVar = this.h;
        int size = gVar.a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = gVar.a.get(i);
            if (StateSet.stateSetMatches(bVar.a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        d.b.a.b.c0.g.b bVar2 = gVar.f2007b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = gVar.f2008c) != null) {
            valueAnimator.cancel();
            gVar.f2008c = null;
        }
        gVar.f2007b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.f2010b;
            gVar.f2008c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public boolean b() {
        if (this.t.getVisibility() == 0) {
            return this.p == 1;
        }
        return this.p != 2;
    }

    public boolean c() {
        if (this.t.getVisibility() != 0) {
            return this.p == 2;
        }
        return this.p != 1;
    }

    public void d() {
        d.b.a.b.c0.g gVar = this.h;
        ValueAnimator valueAnimator = gVar.f2008c;
        if (valueAnimator != null) {
            valueAnimator.end();
            gVar.f2008c = null;
        }
    }

    public void e() {
    }

    public void f() {
        ArrayList<InterfaceC0072e> arrayList = this.s;
        if (arrayList != null) {
            Iterator<InterfaceC0072e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void g() {
        ArrayList<InterfaceC0072e> arrayList = this.s;
        if (arrayList != null) {
            Iterator<InterfaceC0072e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public boolean h() {
        return true;
    }

    public boolean i() {
        return true;
    }

    public final boolean j() {
        return p.y(this.t) && !this.t.isInEditMode();
    }

    public final boolean k() {
        return !this.f1988c || this.t.getSizeDimension() >= 0;
    }

    public void l() {
        FloatingActionButton floatingActionButton;
        int i;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.n % 90.0f != 0.0f) {
                i = 1;
                if (this.t.getLayerType() == 1) {
                    return;
                } else {
                    floatingActionButton = this.t;
                }
            } else {
                if (this.t.getLayerType() == 0) {
                    return;
                }
                floatingActionButton = this.t;
                i = 0;
            }
            floatingActionButton.setLayerType(i, null);
        }
    }

    public final void m() {
        Rect rect = this.v;
        a(rect);
        b.a.a.a.a.a((Object) null, "Didn't initialize content background");
        if (i()) {
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) null, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.u;
            if (bVar == null) {
                throw null;
            }
            super/*android.widget.ImageButton*/.setBackgroundDrawable(insetDrawable);
        } else if (((FloatingActionButton.b) this.u) == null) {
            throw null;
        }
        d.b.a.b.g0.b bVar2 = this.u;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        FloatingActionButton.b bVar3 = (FloatingActionButton.b) bVar2;
        FloatingActionButton.this.l.set(i, i2, i3, i4);
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        int i5 = floatingActionButton.j;
        floatingActionButton.setPadding(i + i5, i2 + i5, i3 + i5, i4 + i5);
    }
}
