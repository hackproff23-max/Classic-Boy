package d.b.a.b.b0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {
    public g(FloatingActionButton floatingActionButton, d.b.a.b.g0.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // d.b.a.b.b0.e
    public float a() {
        return this.t.getElevation();
    }

    public final Animator a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.t, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.t, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(e.A);
        return animatorSet;
    }

    @Override // d.b.a.b.b0.e
    public void a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.t.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(e.B, a(f, f3));
            stateListAnimator.addState(e.C, a(f, f2));
            stateListAnimator.addState(e.D, a(f, f2));
            stateListAnimator.addState(e.E, a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.t, "elevation", f).setDuration(0L));
            int i = Build.VERSION.SDK_INT;
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.t;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.t, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(e.A);
            stateListAnimator.addState(e.F, animatorSet);
            stateListAnimator.addState(e.G, a(0.0f, 0.0f));
            this.t.setStateListAnimator(stateListAnimator);
        }
        if (i()) {
            m();
        }
    }

    @Override // d.b.a.b.b0.e
    public void a(ColorStateList colorStateList) {
    }

    @Override // d.b.a.b.b0.e
    public void a(Rect rect) {
        if (FloatingActionButton.this.k) {
            super.a(rect);
        } else {
            int sizeDimension = k() ? 0 : (0 - this.t.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // d.b.a.b.b0.e
    public void a(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.t.isEnabled()) {
                this.t.setElevation(this.f1990e);
                if (this.t.isPressed()) {
                    floatingActionButton = this.t;
                    f = this.g;
                } else if (this.t.isFocused() || this.t.isHovered()) {
                    floatingActionButton = this.t;
                    f = this.f;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.t.setElevation(0.0f);
            floatingActionButton = this.t;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // d.b.a.b.b0.e
    public void d() {
    }

    @Override // d.b.a.b.b0.e
    public void e() {
        m();
    }

    @Override // d.b.a.b.b0.e
    public boolean h() {
        return false;
    }

    @Override // d.b.a.b.b0.e
    public boolean i() {
        return FloatingActionButton.this.k || !k();
    }

    @Override // d.b.a.b.b0.e
    public void l() {
    }
}
