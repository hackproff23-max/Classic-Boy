package d.b.a.b.k0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f2103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f2104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f2106e;
    public int f;
    public Animator g;
    public final float h;
    public int i;
    public int j;
    public CharSequence k;
    public boolean l;
    public TextView m;
    public int n;
    public ColorStateList o;
    public CharSequence p;
    public boolean q;
    public TextView r;
    public int s;
    public ColorStateList t;
    public Typeface u;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f2107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f2109d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.a = i;
            this.f2107b = textView;
            this.f2108c = i2;
            this.f2109d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            o oVar = o.this;
            oVar.i = this.a;
            oVar.g = null;
            TextView textView2 = this.f2107b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f2108c == 1 && (textView = o.this.m) != null) {
                    textView.setText((CharSequence) null);
                }
                TextView textView3 = this.f2109d;
                if (textView3 != null) {
                    textView3.setTranslationY(0.0f);
                    this.f2109d.setAlpha(1.0f);
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f2109d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public o(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.a = context;
        this.f2103b = textInputLayout;
        this.h = context.getResources().getDimensionPixelSize(d.b.a.b.d.design_textinput_caption_translate_y);
    }

    public final TextView a(int i) {
        if (i == 1) {
            return this.m;
        }
        if (i != 2) {
            return null;
        }
        return this.r;
    }

    public void a() {
        if ((this.f2104c == null || this.f2103b.getEditText() == null) ? false : true) {
            c.h.l.p.a(this.f2104c, c.h.l.p.p(this.f2103b.getEditText()), 0, c.h.l.p.o(this.f2103b.getEditText()), 0);
        }
    }

    public final void a(int i, int i2, boolean z) {
        TextView textViewA;
        TextView textViewA2;
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.g = animatorSet;
            ArrayList arrayList = new ArrayList();
            a(arrayList, this.q, this.r, 2, i, i2);
            a(arrayList, this.l, this.m, 1, i, i2);
            d.b.a.a.b.l.o.a(animatorSet, (List<Animator>) arrayList);
            animatorSet.addListener(new a(i2, a(i), i, a(i2)));
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (textViewA2 = a(i2)) != null) {
                textViewA2.setVisibility(0);
                textViewA2.setAlpha(1.0f);
            }
            if (i != 0 && (textViewA = a(i)) != null) {
                textViewA.setVisibility(4);
                if (i == 1) {
                    textViewA.setText((CharSequence) null);
                }
            }
            this.i = i2;
        }
        this.f2103b.l();
        this.f2103b.a(z, false);
        this.f2103b.o();
    }

    public void a(TextView textView, int i) {
        if (this.f2104c == null && this.f2106e == null) {
            LinearLayout linearLayout = new LinearLayout(this.a);
            this.f2104c = linearLayout;
            linearLayout.setOrientation(0);
            this.f2103b.addView(this.f2104c, -1, -2);
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.f2106e = frameLayout;
            this.f2104c.addView(frameLayout, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f2104c.addView(new Space(this.a), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f2103b.getEditText() != null) {
                a();
            }
        }
        if (i == 0 || i == 1) {
            this.f2106e.setVisibility(0);
            this.f2106e.addView(textView);
            this.f++;
        } else {
            this.f2104c.addView(textView, i);
        }
        this.f2104c.setVisibility(0);
        this.f2105d++;
    }

    public final void a(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i3 == i ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(d.b.a.b.m.a.a);
            list.add(objectAnimatorOfFloat);
            if (i3 == i) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.h, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(d.b.a.b.m.a.f2118d);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean a(TextView textView, CharSequence charSequence) {
        return c.h.l.p.y(this.f2103b) && this.f2103b.isEnabled() && !(this.j == this.i && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public void b() {
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f2104c == null) {
            return;
        }
        if (!(i == 0 || i == 1) || (frameLayout = this.f2106e) == null) {
            this.f2104c.removeView(textView);
        } else {
            int i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
                frameLayout.setVisibility(8);
            }
            this.f2106e.removeView(textView);
        }
        int i3 = this.f2105d - 1;
        this.f2105d = i3;
        LinearLayout linearLayout = this.f2104c;
        if (i3 == 0) {
            linearLayout.setVisibility(8);
        }
    }

    public boolean c() {
        return (this.j != 1 || this.m == null || TextUtils.isEmpty(this.k)) ? false : true;
    }

    public int d() {
        TextView textView = this.m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public void e() {
        this.k = null;
        b();
        if (this.i == 1) {
            this.j = (!this.q || TextUtils.isEmpty(this.p)) ? 0 : 2;
        }
        a(this.i, this.j, a(this.m, (CharSequence) null));
    }
}
