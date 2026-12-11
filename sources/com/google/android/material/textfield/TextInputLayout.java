package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.b.q.e0;
import c.b.q.x0;
import c.b.q.z;
import c.h.l.p;
import com.google.android.material.internal.CheckableImageButton;
import d.b.a.b.h0.j;
import d.b.a.b.k;
import d.b.a.b.k0.n;
import d.b.a.b.k0.o;
import d.b.a.b.k0.q;
import d.b.a.b.l;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public static final int s0 = k.Widget_Design_TextInputLayout;
    public int A;
    public int B;
    public final Rect C;
    public final Rect D;
    public final RectF E;
    public Typeface F;
    public final CheckableImageButton G;
    public ColorStateList H;
    public boolean I;
    public PorterDuff.Mode J;
    public boolean K;
    public Drawable L;
    public View.OnLongClickListener M;
    public final LinkedHashSet<f> N;
    public int O;
    public final SparseArray<n> P;
    public final CheckableImageButton Q;
    public final LinkedHashSet<g> R;
    public ColorStateList S;
    public boolean T;
    public PorterDuff.Mode U;
    public boolean V;
    public Drawable W;
    public Drawable a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1645b;
    public final CheckableImageButton b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f1646c;
    public View.OnLongClickListener c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f1647d;
    public ColorStateList d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1648e;
    public ColorStateList e0;
    public final o f;
    public final int f0;
    public boolean g;
    public final int g0;
    public int h;
    public int h0;
    public boolean i;
    public int i0;
    public TextView j;
    public final int j0;
    public int k;
    public final int k0;
    public int l;
    public final int l0;
    public ColorStateList m;
    public boolean m0;
    public ColorStateList n;
    public final d.b.a.b.c0.b n0;
    public boolean o;
    public boolean o0;
    public CharSequence p;
    public ValueAnimator p0;
    public boolean q;
    public boolean q0;
    public d.b.a.b.h0.g r;
    public boolean r0;
    public d.b.a.b.h0.g s;
    public j t;
    public final int u;
    public int v;
    public final int w;
    public int x;
    public final int y;
    public final int z;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.a(!textInputLayout.r0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.g) {
                textInputLayout2.a(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.Q.performClick();
            TextInputLayout.this.Q.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f1647d.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.n0.c(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends c.h.l.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f1652d;

        public e(TextInputLayout textInputLayout) {
            this.f1652d = textInputLayout;
        }

        @Override // c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
            EditText editText = this.f1652d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f1652d.getHint();
            CharSequence error = this.f1652d.getError();
            CharSequence counterOverflowDescription = this.f1652d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(error);
            boolean z4 = false;
            boolean z5 = z3 || !TextUtils.isEmpty(counterOverflowDescription);
            if (z) {
                bVar.a.setText(text);
            } else if (z2) {
                bVar.a.setText(hint);
            }
            if (z2) {
                bVar.a(hint);
                if (!z && z2) {
                    z4 = true;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    bVar.a.setShowingHintText(z4);
                } else {
                    bVar.a(4, z4);
                }
            }
            if (z5) {
                if (!z3) {
                    error = counterOverflowDescription;
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    bVar.a.setError(error);
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    bVar.a.setContentInvalid(true);
                }
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    public static class h extends c.j.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f1653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1654e;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new h[i];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1653d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f1654e = parcel.readInt() == 1;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a("TextInputLayout.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" error=");
            sbA.append((Object) this.f1653d);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // c.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1129b, i);
            TextUtils.writeToParcel(this.f1653d, parcel, i);
            parcel.writeInt(this.f1654e ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.b.a.b.b.textInputStyle);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int colorForState;
        super(d.b.a.b.c0.j.b(context, attributeSet, i, s0), attributeSet, i);
        this.f = new o(this);
        this.C = new Rect();
        this.D = new Rect();
        this.E = new RectF();
        this.N = new LinkedHashSet<>();
        this.O = 0;
        this.P = new SparseArray<>();
        this.R = new LinkedHashSet<>();
        this.n0 = new d.b.a.b.c0.b(this);
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f1645b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(this.f1645b);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f1646c = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 8388629));
        this.f1645b.addView(this.f1646c);
        d.b.a.b.c0.b bVar = this.n0;
        bVar.L = d.b.a.b.m.a.a;
        bVar.e();
        d.b.a.b.c0.b bVar2 = this.n0;
        bVar2.K = d.b.a.b.m.a.a;
        bVar2.e();
        d.b.a.b.c0.b bVar3 = this.n0;
        if (bVar3.h != 8388659) {
            bVar3.h = 8388659;
            bVar3.e();
        }
        int[] iArr = l.TextInputLayout;
        int i2 = s0;
        int[] iArr2 = {l.TextInputLayout_counterTextAppearance, l.TextInputLayout_counterOverflowTextAppearance, l.TextInputLayout_errorTextAppearance, l.TextInputLayout_helperTextTextAppearance, l.TextInputLayout_hintTextAppearance};
        d.b.a.b.c0.j.a(context2, attributeSet, i, i2);
        d.b.a.b.c0.j.a(context2, attributeSet, iArr, i, i2, iArr2);
        x0 x0Var = new x0(context2, context2.obtainStyledAttributes(attributeSet, iArr, i, i2));
        this.o = x0Var.a(l.TextInputLayout_hintEnabled, true);
        setHint(x0Var.e(l.TextInputLayout_android_hint));
        this.o0 = x0Var.a(l.TextInputLayout_hintAnimationEnabled, true);
        this.t = j.a(context2, attributeSet, i, s0).a();
        this.u = context2.getResources().getDimensionPixelOffset(d.b.a.b.d.mtrl_textinput_box_label_cutout_padding);
        this.w = x0Var.b(l.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.y = x0Var.c(l.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(d.b.a.b.d.mtrl_textinput_box_stroke_width_default));
        this.z = x0Var.c(l.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(d.b.a.b.d.mtrl_textinput_box_stroke_width_focused));
        this.x = this.y;
        float fA = x0Var.a(l.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fA2 = x0Var.a(l.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fA3 = x0Var.a(l.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fA4 = x0Var.a(l.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        j jVar = this.t;
        if (jVar == null) {
            throw null;
        }
        j.b bVar4 = new j.b(jVar);
        if (fA >= 0.0f) {
            bVar4.c(fA);
        }
        if (fA2 >= 0.0f) {
            bVar4.d(fA2);
        }
        if (fA3 >= 0.0f) {
            bVar4.b(fA3);
        }
        if (fA4 >= 0.0f) {
            bVar4.a(fA4);
        }
        this.t = bVar4.a();
        ColorStateList colorStateListA = d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_boxBackgroundColor);
        if (colorStateListA != null) {
            int defaultColor = colorStateListA.getDefaultColor();
            this.i0 = defaultColor;
            this.B = defaultColor;
            if (colorStateListA.isStateful()) {
                this.j0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            } else {
                ColorStateList colorStateListB = c.b.l.a.a.b(context2, d.b.a.b.c.mtrl_filled_background_color);
                this.j0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            this.k0 = colorForState;
        } else {
            this.B = 0;
            this.i0 = 0;
            this.j0 = 0;
            this.k0 = 0;
        }
        if (x0Var.f(l.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListA2 = x0Var.a(l.TextInputLayout_android_textColorHint);
            this.e0 = colorStateListA2;
            this.d0 = colorStateListA2;
        }
        ColorStateList colorStateListA3 = d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_boxStrokeColor);
        if (colorStateListA3 == null || !colorStateListA3.isStateful()) {
            this.h0 = x0Var.a(l.TextInputLayout_boxStrokeColor, 0);
            this.f0 = c.h.e.a.a(context2, d.b.a.b.c.mtrl_textinput_default_box_stroke_color);
            this.l0 = c.h.e.a.a(context2, d.b.a.b.c.mtrl_textinput_disabled_color);
            this.g0 = c.h.e.a.a(context2, d.b.a.b.c.mtrl_textinput_hovered_box_stroke_color);
        } else {
            this.f0 = colorStateListA3.getDefaultColor();
            this.l0 = colorStateListA3.getColorForState(new int[]{-16842910}, -1);
            this.g0 = colorStateListA3.getColorForState(new int[]{R.attr.state_hovered}, -1);
            this.h0 = colorStateListA3.getColorForState(new int[]{R.attr.state_focused}, -1);
        }
        if (x0Var.g(l.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(x0Var.g(l.TextInputLayout_hintTextAppearance, 0));
        }
        int iG = x0Var.g(l.TextInputLayout_errorTextAppearance, 0);
        boolean zA = x0Var.a(l.TextInputLayout_errorEnabled, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(d.b.a.b.h.design_text_input_end_icon, (ViewGroup) this.f1645b, false);
        this.b0 = checkableImageButton;
        this.f1645b.addView(checkableImageButton);
        this.b0.setVisibility(8);
        if (x0Var.f(l.TextInputLayout_errorIconDrawable)) {
            setErrorIconDrawable(x0Var.b(l.TextInputLayout_errorIconDrawable));
        }
        if (x0Var.f(l.TextInputLayout_errorIconTint)) {
            setErrorIconTintList(d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_errorIconTint));
        }
        if (x0Var.f(l.TextInputLayout_errorIconTintMode)) {
            setErrorIconTintMode(d.b.a.a.b.l.o.a(x0Var.d(l.TextInputLayout_errorIconTintMode, -1), (PorterDuff.Mode) null));
        }
        this.b0.setContentDescription(getResources().getText(d.b.a.b.j.error_icon_content_description));
        p.h(this.b0, 2);
        this.b0.setClickable(false);
        this.b0.setFocusable(false);
        int iG2 = x0Var.g(l.TextInputLayout_helperTextTextAppearance, 0);
        boolean zA2 = x0Var.a(l.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceE = x0Var.e(l.TextInputLayout_helperText);
        boolean zA3 = x0Var.a(l.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(x0Var.d(l.TextInputLayout_counterMaxLength, -1));
        this.l = x0Var.g(l.TextInputLayout_counterTextAppearance, 0);
        this.k = x0Var.g(l.TextInputLayout_counterOverflowTextAppearance, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(d.b.a.b.h.design_text_input_start_icon, (ViewGroup) this.f1645b, false);
        this.G = checkableImageButton2;
        this.f1645b.addView(checkableImageButton2);
        this.G.setVisibility(8);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (x0Var.f(l.TextInputLayout_startIconDrawable)) {
            setStartIconDrawable(x0Var.b(l.TextInputLayout_startIconDrawable));
            if (x0Var.f(l.TextInputLayout_startIconContentDescription)) {
                setStartIconContentDescription(x0Var.e(l.TextInputLayout_startIconContentDescription));
            }
            setStartIconCheckable(x0Var.a(l.TextInputLayout_startIconCheckable, true));
        }
        if (x0Var.f(l.TextInputLayout_startIconTint)) {
            setStartIconTintList(d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_startIconTint));
        }
        if (x0Var.f(l.TextInputLayout_startIconTintMode)) {
            setStartIconTintMode(d.b.a.a.b.l.o.a(x0Var.d(l.TextInputLayout_startIconTintMode, -1), (PorterDuff.Mode) null));
        }
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceE);
        setHelperTextTextAppearance(iG2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iG);
        setCounterTextAppearance(this.l);
        setCounterOverflowTextAppearance(this.k);
        if (x0Var.f(l.TextInputLayout_errorTextColor)) {
            setErrorTextColor(x0Var.a(l.TextInputLayout_errorTextColor));
        }
        if (x0Var.f(l.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(x0Var.a(l.TextInputLayout_helperTextTextColor));
        }
        if (x0Var.f(l.TextInputLayout_hintTextColor)) {
            setHintTextColor(x0Var.a(l.TextInputLayout_hintTextColor));
        }
        if (x0Var.f(l.TextInputLayout_counterTextColor)) {
            setCounterTextColor(x0Var.a(l.TextInputLayout_counterTextColor));
        }
        if (x0Var.f(l.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(x0Var.a(l.TextInputLayout_counterOverflowTextColor));
        }
        setCounterEnabled(zA3);
        setBoxBackgroundMode(x0Var.d(l.TextInputLayout_boxBackgroundMode, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(d.b.a.b.h.design_text_input_end_icon, (ViewGroup) this.f1646c, false);
        this.Q = checkableImageButton3;
        this.f1646c.addView(checkableImageButton3);
        this.Q.setVisibility(8);
        this.P.append(-1, new d.b.a.b.k0.f(this));
        this.P.append(0, new d.b.a.b.k0.p(this));
        this.P.append(1, new q(this));
        this.P.append(2, new d.b.a.b.k0.a(this));
        this.P.append(3, new d.b.a.b.k0.h(this));
        if (x0Var.f(l.TextInputLayout_endIconMode)) {
            setEndIconMode(x0Var.d(l.TextInputLayout_endIconMode, 0));
            if (x0Var.f(l.TextInputLayout_endIconDrawable)) {
                setEndIconDrawable(x0Var.b(l.TextInputLayout_endIconDrawable));
            }
            if (x0Var.f(l.TextInputLayout_endIconContentDescription)) {
                setEndIconContentDescription(x0Var.e(l.TextInputLayout_endIconContentDescription));
            }
            setEndIconCheckable(x0Var.a(l.TextInputLayout_endIconCheckable, true));
        } else if (x0Var.f(l.TextInputLayout_passwordToggleEnabled)) {
            setEndIconMode(x0Var.a(l.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            setEndIconDrawable(x0Var.b(l.TextInputLayout_passwordToggleDrawable));
            setEndIconContentDescription(x0Var.e(l.TextInputLayout_passwordToggleContentDescription));
            if (x0Var.f(l.TextInputLayout_passwordToggleTint)) {
                setEndIconTintList(d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_passwordToggleTint));
            }
            if (x0Var.f(l.TextInputLayout_passwordToggleTintMode)) {
                setEndIconTintMode(d.b.a.a.b.l.o.a(x0Var.d(l.TextInputLayout_passwordToggleTintMode, -1), (PorterDuff.Mode) null));
            }
        }
        if (!x0Var.f(l.TextInputLayout_passwordToggleEnabled)) {
            if (x0Var.f(l.TextInputLayout_endIconTint)) {
                setEndIconTintList(d.b.a.a.b.l.o.a(context2, x0Var, l.TextInputLayout_endIconTint));
            }
            if (x0Var.f(l.TextInputLayout_endIconTintMode)) {
                setEndIconTintMode(d.b.a.a.b.l.o.a(x0Var.d(l.TextInputLayout_endIconTintMode, -1), (PorterDuff.Mode) null));
            }
        }
        x0Var.f768b.recycle();
        p.h(this, 2);
    }

    public static void a(View view, View.OnLongClickListener onLongClickListener) {
        boolean zU = p.u(view);
        boolean z = onLongClickListener != null;
        boolean z2 = zU || z;
        view.setFocusable(z2);
        view.setClickable(zU);
        view.setLongClickable(z);
        p.h(view, z2 ? 1 : 2);
    }

    public static void a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, z);
            }
        }
    }

    private n getEndIconDelegate() {
        n nVar = this.P.get(this.O);
        return nVar != null ? nVar : this.P.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.b0.getVisibility() == 0) {
            return this.b0;
        }
        if (f() && g()) {
            return this.Q;
        }
        return null;
    }

    private void setEditText(EditText editText) {
        if (this.f1647d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.O != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f1647d = editText;
        h();
        setTextInputAccessibilityDelegate(new e(this));
        this.n0.a(this.f1647d.getTypeface());
        d.b.a.b.c0.b bVar = this.n0;
        float textSize = this.f1647d.getTextSize();
        if (bVar.i != textSize) {
            bVar.i = textSize;
            bVar.e();
        }
        int gravity = this.f1647d.getGravity();
        d.b.a.b.c0.b bVar2 = this.n0;
        int i = (gravity & (-113)) | 48;
        if (bVar2.h != i) {
            bVar2.h = i;
            bVar2.e();
        }
        d.b.a.b.c0.b bVar3 = this.n0;
        if (bVar3.g != gravity) {
            bVar3.g = gravity;
            bVar3.e();
        }
        this.f1647d.addTextChangedListener(new a());
        if (this.d0 == null) {
            this.d0 = this.f1647d.getHintTextColors();
        }
        if (this.o) {
            if (TextUtils.isEmpty(this.p)) {
                CharSequence hint = this.f1647d.getHint();
                this.f1648e = hint;
                setHint(hint);
                this.f1647d.setHint((CharSequence) null);
            }
            this.q = true;
        }
        if (this.j != null) {
            a(this.f1647d.getText().length());
        }
        l();
        this.f.a();
        this.G.bringToFront();
        this.f1646c.bringToFront();
        this.b0.bringToFront();
        Iterator<f> it = this.N.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        a(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.b0.setVisibility(z ? 0 : 8);
        this.f1646c.setVisibility(z ? 8 : 0);
        if (f()) {
            return;
        }
        m();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.p)) {
            return;
        }
        this.p = charSequence;
        d.b.a.b.c0.b bVar = this.n0;
        if (charSequence == null || !TextUtils.equals(bVar.w, charSequence)) {
            bVar.w = charSequence;
            bVar.x = null;
            Bitmap bitmap = bVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.A = null;
            }
            bVar.e();
        }
        if (this.m0) {
            return;
        }
        i();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final void a() {
        boolean z;
        d.b.a.b.h0.g gVar = this.r;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.t);
        boolean z2 = false;
        if (this.v != 2) {
            z = false;
        } else {
            if (this.x > -1 && this.A != 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.r.a(this.x, this.A);
        }
        int iA = this.B;
        if (this.v == 1) {
            iA = c.h.f.a.a(this.B, d.b.a.a.b.l.o.a(getContext(), d.b.a.b.b.colorSurface, 0));
        }
        this.B = iA;
        this.r.a(ColorStateList.valueOf(iA));
        if (this.O == 3) {
            this.f1647d.getBackground().invalidateSelf();
        }
        if (this.s != null) {
            if (this.x > -1 && this.A != 0) {
                z2 = true;
            }
            if (z2) {
                this.s.a(ColorStateList.valueOf(this.A));
            }
            invalidate();
        }
        invalidate();
    }

    public void a(float f2) {
        if (this.n0.f2000c == f2) {
            return;
        }
        if (this.p0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.p0 = valueAnimator;
            valueAnimator.setInterpolator(d.b.a.b.m.a.f2116b);
            this.p0.setDuration(167L);
            this.p0.addUpdateListener(new d());
        }
        this.p0.setFloatValues(this.n0.f2000c, f2);
        this.p0.start();
    }

    public void a(int i) {
        boolean z = this.i;
        if (this.h == -1) {
            this.j.setText(String.valueOf(i));
            this.j.setContentDescription(null);
            this.i = false;
        } else {
            if (p.d(this.j) == 1) {
                p.g(this.j, 0);
            }
            this.i = i > this.h;
            Context context = getContext();
            this.j.setContentDescription(context.getString(this.i ? d.b.a.b.j.character_counter_overflowed_content_description : d.b.a.b.j.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.h)));
            if (z != this.i) {
                k();
                if (this.i) {
                    p.g(this.j, 1);
                }
            }
            this.j.setText(getContext().getString(d.b.a.b.j.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.h)));
        }
        if (this.f1647d == null || z == this.i) {
            return;
        }
        a(false, false);
        o();
        l();
    }

    public void a(TextView textView, int i) {
        boolean z = true;
        try {
            b.a.a.a.a.d(textView, i);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                z = false;
            }
        } catch (Exception unused) {
        }
        if (z) {
            b.a.a.a.a.d(textView, k.TextAppearance_AppCompat_Caption);
            textView.setTextColor(c.h.e.a.a(getContext(), d.b.a.b.c.design_error));
        }
    }

    public final void a(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = b.a.a.a.a.e(drawable).mutate();
            if (z) {
                b.a.a.a.a.a(drawable, colorStateList);
            }
            if (z2) {
                b.a.a.a.a.a(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void a(f fVar) {
        this.N.add(fVar);
        if (this.f1647d != null) {
            fVar.a(this);
        }
    }

    public final void a(boolean z, boolean z2) {
        ColorStateList textColors;
        d.b.a.b.c0.b bVar;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f1647d;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f1647d;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zC = this.f.c();
        ColorStateList colorStateList = this.d0;
        if (colorStateList != null) {
            d.b.a.b.c0.b bVar2 = this.n0;
            if (bVar2.l != colorStateList) {
                bVar2.l = colorStateList;
                bVar2.e();
            }
            d.b.a.b.c0.b bVar3 = this.n0;
            ColorStateList colorStateList2 = this.d0;
            if (bVar3.k != colorStateList2) {
                bVar3.k = colorStateList2;
                bVar3.e();
            }
        }
        if (!zIsEnabled) {
            this.n0.b(ColorStateList.valueOf(this.l0));
            d.b.a.b.c0.b bVar4 = this.n0;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.l0);
            if (bVar4.k != colorStateListValueOf) {
                bVar4.k = colorStateListValueOf;
                bVar4.e();
            }
        } else if (zC) {
            d.b.a.b.c0.b bVar5 = this.n0;
            TextView textView2 = this.f.m;
            bVar5.b(textView2 != null ? textView2.getTextColors() : null);
        } else {
            if (this.i && (textView = this.j) != null) {
                bVar = this.n0;
                textColors = textView.getTextColors();
            } else if (z4 && (textColors = this.e0) != null) {
                bVar = this.n0;
            }
            bVar.b(textColors);
        }
        if (z3 || (isEnabled() && (z4 || zC))) {
            if (z2 || this.m0) {
                ValueAnimator valueAnimator = this.p0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.p0.cancel();
                }
                if (z && this.o0) {
                    a(1.0f);
                } else {
                    this.n0.c(1.0f);
                }
                this.m0 = false;
                if (e()) {
                    i();
                    return;
                }
                return;
            }
            return;
        }
        if (z2 || !this.m0) {
            ValueAnimator valueAnimator2 = this.p0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.p0.cancel();
            }
            if (z && this.o0) {
                a(0.0f);
            } else {
                this.n0.c(0.0f);
            }
            if (e() && (!((d.b.a.b.k0.g) this.r).y.isEmpty()) && e()) {
                ((d.b.a.b.k0.g) this.r).a(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.m0 = true;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f1645b.addView(view, layoutParams2);
        this.f1645b.setLayoutParams(layoutParams);
        n();
        setEditText((EditText) view);
    }

    public final void b() {
        a(this.Q, this.T, this.S, this.V, this.U);
    }

    public final void c() {
        a(this.G, this.I, this.H, this.K, this.J);
    }

    public final int d() {
        float fB;
        if (!this.o) {
            return 0;
        }
        int i = this.v;
        if (i == 0 || i == 1) {
            fB = this.n0.b();
        } else {
            if (i != 2) {
                return 0;
            }
            fB = this.n0.b() / 2.0f;
        }
        return (int) fB;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.f1648e == null || (editText = this.f1647d) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.q;
        this.q = false;
        CharSequence hint = editText.getHint();
        this.f1647d.setHint(this.f1648e);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f1647d.setHint(hint);
            this.q = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.r0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.r0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float fAscent;
        super.draw(canvas);
        if (this.o) {
            d.b.a.b.c0.b bVar = this.n0;
            if (bVar == null) {
                throw null;
            }
            int iSave = canvas.save();
            if (bVar.x != null && bVar.f1999b) {
                float f2 = bVar.q;
                float f3 = bVar.r;
                boolean z = bVar.z && bVar.A != null;
                if (z) {
                    fAscent = bVar.C * bVar.E;
                } else {
                    fAscent = bVar.I.ascent() * bVar.E;
                    bVar.I.descent();
                }
                if (z) {
                    f3 += fAscent;
                }
                float f4 = f3;
                float f5 = bVar.E;
                if (f5 != 1.0f) {
                    canvas.scale(f5, f5, f2, f4);
                }
                if (z) {
                    canvas.drawBitmap(bVar.A, f2, f4, bVar.B);
                } else {
                    CharSequence charSequence = bVar.x;
                    canvas.drawText(charSequence, 0, charSequence.length(), f2, f4, bVar.I);
                }
            }
            canvas.restoreToCount(iSave);
        }
        d.b.a.b.h0.g gVar = this.s;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.x;
            this.s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        boolean z2;
        if (this.q0) {
            return;
        }
        this.q0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        d.b.a.b.c0.b bVar = this.n0;
        if (bVar != null) {
            bVar.G = drawableState;
            ColorStateList colorStateList2 = bVar.l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = bVar.k) != null && colorStateList.isStateful())) {
                bVar.e();
                z2 = true;
            } else {
                z2 = false;
            }
            z = z2 | false;
        } else {
            z = false;
        }
        a(p.y(this) && isEnabled(), false);
        l();
        o();
        if (z) {
            invalidate();
        }
        this.q0 = false;
    }

    public final boolean e() {
        return this.o && !TextUtils.isEmpty(this.p) && (this.r instanceof d.b.a.b.k0.g);
    }

    public final boolean f() {
        return this.O != 0;
    }

    public boolean g() {
        return this.f1646c.getVisibility() == 0 && this.Q.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f1647d;
        if (editText == null) {
            return super.getBaseline();
        }
        return d() + getPaddingTop() + editText.getBaseline();
    }

    public d.b.a.b.h0.g getBoxBackground() {
        int i = this.v;
        if (i == 1 || i == 2) {
            return this.r;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.B;
    }

    public int getBoxBackgroundMode() {
        return this.v;
    }

    public float getBoxCornerRadiusBottomEnd() {
        d.b.a.b.h0.g gVar = this.r;
        return gVar.f2044b.a.h.a(gVar.b());
    }

    public float getBoxCornerRadiusBottomStart() {
        d.b.a.b.h0.g gVar = this.r;
        return gVar.f2044b.a.g.a(gVar.b());
    }

    public float getBoxCornerRadiusTopEnd() {
        d.b.a.b.h0.g gVar = this.r;
        return gVar.f2044b.a.f.a(gVar.b());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.r.g();
    }

    public int getBoxStrokeColor() {
        return this.h0;
    }

    public int getCounterMaxLength() {
        return this.h;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.g && this.i && (textView = this.j) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.m;
    }

    public ColorStateList getCounterTextColor() {
        return this.m;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.d0;
    }

    public EditText getEditText() {
        return this.f1647d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.Q.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.Q.getDrawable();
    }

    public int getEndIconMode() {
        return this.O;
    }

    public CheckableImageButton getEndIconView() {
        return this.Q;
    }

    public CharSequence getError() {
        o oVar = this.f;
        if (oVar.l) {
            return oVar.k;
        }
        return null;
    }

    public int getErrorCurrentTextColors() {
        return this.f.d();
    }

    public Drawable getErrorIconDrawable() {
        return this.b0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f.d();
    }

    public CharSequence getHelperText() {
        o oVar = this.f;
        if (oVar.q) {
            return oVar.p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.f.r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.o) {
            return this.p;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.n0.b();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.n0.c();
    }

    public ColorStateList getHintTextColor() {
        return this.e0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.Q.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.Q.getDrawable();
    }

    public CharSequence getStartIconContentDescription() {
        return this.G.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.G.getDrawable();
    }

    public Typeface getTypeface() {
        return this.F;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public final void h() {
        EditText editText;
        int i = this.v;
        if (i != 0) {
            if (i == 1) {
                this.r = new d.b.a.b.h0.g(this.t);
                this.s = new d.b.a.b.h0.g();
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException(this.v + " is illegal; only @BoxBackgroundMode constants are supported.");
                }
                this.r = (!this.o || (this.r instanceof d.b.a.b.k0.g)) ? new d.b.a.b.h0.g(this.t) : new d.b.a.b.k0.g(this.t);
            }
            editText = this.f1647d;
            if (editText == null && this.r != null && editText.getBackground() == null && this.v != 0) {
                p.a(this.f1647d, this.r);
            }
            o();
            if (this.v != 0) {
                n();
            }
        }
        this.r = null;
        this.s = null;
        editText = this.f1647d;
        if (editText == null && this.r != null && editText.getBackground() == null && this.v != 0) {
            p.a(this.f1647d, this.r);
        }
        o();
        if (this.v != 0) {
            n();
        }
    }

    public final void i() {
        if (e()) {
            RectF rectF = this.E;
            d.b.a.b.c0.b bVar = this.n0;
            boolean zA = bVar.a(bVar.w);
            Rect rect = bVar.f2002e;
            float fA = !zA ? rect.left : rect.right - bVar.a();
            rectF.left = fA;
            Rect rect2 = bVar.f2002e;
            rectF.top = rect2.top;
            rectF.right = !zA ? bVar.a() + fA : rect2.right;
            float fB = bVar.b() + bVar.f2002e.top;
            rectF.bottom = fB;
            float f2 = rectF.left;
            float f3 = this.u;
            rectF.left = f2 - f3;
            rectF.top -= f3;
            rectF.right += f3;
            rectF.bottom = fB + f3;
            rectF.offset(-getPaddingLeft(), 0.0f);
            d.b.a.b.k0.g gVar = (d.b.a.b.k0.g) this.r;
            if (gVar == null) {
                throw null;
            }
            gVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void j() {
        if (this.j != null) {
            EditText editText = this.f1647d;
            a(editText == null ? 0 : editText.getText().length());
        }
    }

    public final void k() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.j;
        if (textView != null) {
            a(textView, this.i ? this.k : this.l);
            if (!this.i && (colorStateList2 = this.m) != null) {
                this.j.setTextColor(colorStateList2);
            }
            if (!this.i || (colorStateList = this.n) == null) {
                return;
            }
            this.j.setTextColor(colorStateList);
        }
    }

    public void l() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f1647d;
        if (editText == null || this.v != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (e0.a(background)) {
            background = background.mutate();
        }
        if (this.f.c()) {
            currentTextColor = this.f.d();
        } else {
            if (!this.i || (textView = this.j) == null) {
                b.a.a.a.a.a(background);
                this.f1647d.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(c.b.q.j.a(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    public final boolean m() {
        boolean z;
        if (this.f1647d == null) {
            return false;
        }
        boolean z2 = true;
        if (getStartIconDrawable() != null) {
            if ((this.G.getVisibility() == 0) && this.G.getMeasuredWidth() > 0) {
                if (this.L == null) {
                    this.L = new ColorDrawable();
                    this.L.setBounds(0, 0, b.a.a.a.a.a((ViewGroup.MarginLayoutParams) this.G.getLayoutParams()) + (this.G.getMeasuredWidth() - this.f1647d.getPaddingLeft()), 1);
                }
                Drawable[] drawableArrA = b.a.a.a.a.a((TextView) this.f1647d);
                Drawable drawable = drawableArrA[0];
                Drawable drawable2 = this.L;
                if (drawable != drawable2) {
                    b.a.a.a.a.a(this.f1647d, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.L != null) {
                Drawable[] drawableArrA2 = b.a.a.a.a.a((TextView) this.f1647d);
                b.a.a.a.a.a(this.f1647d, (Drawable) null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.L = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.L != null) {
            Drawable[] drawableArrA3 = b.a.a.a.a.a((TextView) this.f1647d);
            b.a.a.a.a.a(this.f1647d, (Drawable) null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.L = null;
            z = true;
        } else {
            z = false;
        }
        CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
        if (endIconToUpdateDummyDrawable != null && endIconToUpdateDummyDrawable.getMeasuredWidth() > 0) {
            if (this.W == null) {
                this.W = new ColorDrawable();
                this.W.setBounds(0, 0, b.a.a.a.a.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()) + (endIconToUpdateDummyDrawable.getMeasuredWidth() - this.f1647d.getPaddingRight()), 1);
            }
            Drawable[] drawableArrA4 = b.a.a.a.a.a((TextView) this.f1647d);
            Drawable drawable3 = drawableArrA4[2];
            Drawable drawable4 = this.W;
            if (drawable3 != drawable4) {
                this.a0 = drawableArrA4[2];
                b.a.a.a.a.a(this.f1647d, drawableArrA4[0], drawableArrA4[1], drawable4, drawableArrA4[3]);
            } else {
                z2 = z;
            }
        } else {
            if (this.W == null) {
                return z;
            }
            Drawable[] drawableArrA5 = b.a.a.a.a.a((TextView) this.f1647d);
            if (drawableArrA5[2] == this.W) {
                b.a.a.a.a.a(this.f1647d, drawableArrA5[0], drawableArrA5[1], this.a0, drawableArrA5[3]);
            } else {
                z2 = z;
            }
            this.W = null;
        }
        return z2;
    }

    public final void n() {
        if (this.v != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1645b.getLayoutParams();
            int iD = d();
            if (iD != layoutParams.topMargin) {
                layoutParams.topMargin = iD;
                this.f1645b.requestLayout();
            }
        }
    }

    public void o() {
        int currentTextColor;
        TextView textView;
        int i;
        EditText editText;
        EditText editText2;
        if (this.r == null || this.v == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f1647d) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f1647d) != null && editText.isHovered());
        if (!isEnabled()) {
            currentTextColor = this.l0;
        } else if (this.f.c()) {
            currentTextColor = this.f.d();
        } else if (this.i && (textView = this.j) != null) {
            currentTextColor = textView.getCurrentTextColor();
        } else if (z2) {
            currentTextColor = this.h0;
        } else {
            currentTextColor = z3 ? this.g0 : this.f0;
        }
        this.A = currentTextColor;
        if (!(this.f.c() && getEndIconDelegate().b()) || getEndIconDrawable() == null) {
            b();
        } else {
            Drawable drawableMutate = b.a.a.a.a.e(getEndIconDrawable()).mutate();
            b.a.a.a.a.b(drawableMutate, this.f.d());
            this.Q.setImageDrawable(drawableMutate);
        }
        if (getErrorIconDrawable() != null && this.f.c()) {
            z = true;
        }
        setErrorIconVisible(z);
        this.x = ((z3 || z2) && isEnabled()) ? this.z : this.y;
        if (this.v == 1) {
            if (isEnabled()) {
                i = z3 ? this.k0 : this.i0;
            } else {
                i = this.j0;
            }
            this.B = i;
        }
        a();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop;
        int compoundPaddingRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        d.b.a.b.c0.b bVar;
        Rect rect;
        float f2;
        boolean z2;
        int compoundPaddingTop;
        int compoundPaddingBottom;
        int i10;
        int i11;
        int i12;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f1647d;
        if (editText != null) {
            Rect rect2 = this.C;
            d.b.a.b.c0.c.a(this, editText, rect2);
            d.b.a.b.h0.g gVar = this.s;
            if (gVar != null) {
                int i13 = rect2.bottom;
                gVar.setBounds(rect2.left, i13 - this.z, rect2.right, i13);
            }
            if (this.o) {
                d.b.a.b.c0.b bVar2 = this.n0;
                EditText editText2 = this.f1647d;
                if (editText2 == null) {
                    throw new IllegalStateException();
                }
                Rect rect3 = this.D;
                rect3.bottom = rect2.bottom;
                int i14 = this.v;
                if (i14 != 1) {
                    if (i14 != 2) {
                        rect3.left = editText2.getCompoundPaddingLeft() + rect2.left;
                        paddingTop = getPaddingTop();
                    } else {
                        rect3.left = editText2.getPaddingLeft() + rect2.left;
                        rect3.top = rect2.top - d();
                        i5 = rect2.right;
                        compoundPaddingRight = this.f1647d.getPaddingRight();
                    }
                    i6 = i5 - compoundPaddingRight;
                    rect3.right = i6;
                    if (bVar2 != null) {
                        throw null;
                    }
                    i7 = rect3.left;
                    i8 = rect3.top;
                    i9 = rect3.bottom;
                    if (!d.b.a.b.c0.b.a(bVar2.f2002e, i7, i8, i6, i9)) {
                        bVar2.f2002e.set(i7, i8, i6, i9);
                        bVar2.H = true;
                        bVar2.d();
                    }
                    bVar = this.n0;
                    if (this.f1647d != null) {
                        throw new IllegalStateException();
                    }
                    rect = this.D;
                    TextPaint textPaint = bVar.J;
                    textPaint.setTextSize(bVar.i);
                    textPaint.setTypeface(bVar.t);
                    f2 = -bVar.J.ascent();
                    rect.left = this.f1647d.getCompoundPaddingLeft() + rect2.left;
                    if (this.v == 1 || this.f1647d.getMinLines() > 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        compoundPaddingTop = (int) (rect2.centerY() - (f2 / 2.0f));
                    } else {
                        compoundPaddingTop = rect2.top + this.f1647d.getCompoundPaddingTop();
                    }
                    rect.top = compoundPaddingTop;
                    rect.right = rect2.right - this.f1647d.getCompoundPaddingRight();
                    if (this.v == 1) {
                        compoundPaddingBottom = (int) (rect.top + f2);
                    } else {
                        compoundPaddingBottom = rect2.bottom - this.f1647d.getCompoundPaddingBottom();
                    }
                    rect.bottom = compoundPaddingBottom;
                    if (bVar != null) {
                        throw null;
                    }
                    i10 = rect.left;
                    i11 = rect.top;
                    i12 = rect.right;
                    if (!d.b.a.b.c0.b.a(bVar.f2001d, i10, i11, i12, compoundPaddingBottom)) {
                        bVar.f2001d.set(i10, i11, i12, compoundPaddingBottom);
                        bVar.H = true;
                        bVar.d();
                    }
                    this.n0.e();
                    if (e() || this.m0) {
                    }
                    i();
                    return;
                }
                rect3.left = editText2.getCompoundPaddingLeft() + rect2.left;
                paddingTop = rect2.top + this.w;
                rect3.top = paddingTop;
                i5 = rect2.right;
                compoundPaddingRight = this.f1647d.getCompoundPaddingRight();
                i6 = i5 - compoundPaddingRight;
                rect3.right = i6;
                if (bVar2 != null) {
                    throw null;
                }
                i7 = rect3.left;
                i8 = rect3.top;
                i9 = rect3.bottom;
                if (!d.b.a.b.c0.b.a(bVar2.f2002e, i7, i8, i6, i9)) {
                    bVar2.f2002e.set(i7, i8, i6, i9);
                    bVar2.H = true;
                    bVar2.d();
                }
                bVar = this.n0;
                if (this.f1647d != null) {
                    throw new IllegalStateException();
                }
                rect = this.D;
                TextPaint textPaint2 = bVar.J;
                textPaint2.setTextSize(bVar.i);
                textPaint2.setTypeface(bVar.t);
                f2 = -bVar.J.ascent();
                rect.left = this.f1647d.getCompoundPaddingLeft() + rect2.left;
                if (this.v == 1) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    compoundPaddingTop = (int) (rect2.centerY() - (f2 / 2.0f));
                } else {
                    compoundPaddingTop = rect2.top + this.f1647d.getCompoundPaddingTop();
                }
                rect.top = compoundPaddingTop;
                rect.right = rect2.right - this.f1647d.getCompoundPaddingRight();
                if (this.v == 1) {
                    compoundPaddingBottom = (int) (rect.top + f2);
                } else {
                    compoundPaddingBottom = rect2.bottom - this.f1647d.getCompoundPaddingBottom();
                }
                rect.bottom = compoundPaddingBottom;
                if (bVar != null) {
                    throw null;
                }
                i10 = rect.left;
                i11 = rect.top;
                i12 = rect.right;
                if (!d.b.a.b.c0.b.a(bVar.f2001d, i10, i11, i12, compoundPaddingBottom)) {
                    bVar.f2001d.set(i10, i11, i12, compoundPaddingBottom);
                    bVar.H = true;
                    bVar.d();
                }
                this.n0.e();
                if (e()) {
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.f1647d != null && this.f1647d.getMeasuredHeight() < (iMax = Math.max(this.Q.getMeasuredHeight(), this.G.getMeasuredHeight()))) {
            this.f1647d.setMinimumHeight(iMax);
            z = true;
        }
        boolean zM = m();
        if (z || zM) {
            this.f1647d.post(new c());
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f1129b);
        setError(hVar.f1653d);
        if (hVar.f1654e) {
            this.Q.post(new b());
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f.c()) {
            hVar.f1653d = getError();
        }
        hVar.f1654e = f() && this.Q.f1636d;
        return hVar;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.B != i) {
            this.B = i;
            this.i0 = i;
            a();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(c.h.e.a.a(getContext(), i));
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.v) {
            return;
        }
        this.v = i;
        if (this.f1647d != null) {
            h();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            o();
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.g != z) {
            if (z) {
                z zVar = new z(getContext());
                this.j = zVar;
                zVar.setId(d.b.a.b.f.textinput_counter);
                Typeface typeface = this.F;
                if (typeface != null) {
                    this.j.setTypeface(typeface);
                }
                this.j.setMaxLines(1);
                this.f.a(this.j, 2);
                k();
                j();
            } else {
                this.f.b(this.j, 2);
                this.j = null;
            }
            this.g = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.h != i) {
            if (i <= 0) {
                i = -1;
            }
            this.h = i;
            if (this.g) {
                j();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.k != i) {
            this.k = i;
            k();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            k();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.l != i) {
            this.l = i;
            k();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            k();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.d0 = colorStateList;
        this.e0 = colorStateList;
        if (this.f1647d != null) {
            a(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        a(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.Q.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.Q.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.Q.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.Q.setImageDrawable(drawable);
    }

    public void setEndIconMode(int i) {
        int i2 = this.O;
        this.O = i;
        setEndIconVisible(i != 0);
        if (!getEndIconDelegate().a(this.v)) {
            StringBuilder sbA = d.a.a.a.a.a("The current box background mode ");
            sbA.append(this.v);
            sbA.append(" is not supported by the end icon mode ");
            sbA.append(i);
            throw new IllegalStateException(sbA.toString());
        }
        getEndIconDelegate().a();
        b();
        Iterator<g> it = this.R.iterator();
        while (it.hasNext()) {
            it.next().a(this, i2);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.Q;
        View.OnLongClickListener onLongClickListener = this.c0;
        checkableImageButton.setOnClickListener(onClickListener);
        a(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.c0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.Q;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        a(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            this.T = true;
            b();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.U != mode) {
            this.U = mode;
            this.V = true;
            b();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (g() != z) {
            this.Q.setVisibility(z ? 0 : 4);
            m();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f.l) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f.e();
            return;
        }
        o oVar = this.f;
        oVar.b();
        oVar.k = charSequence;
        oVar.m.setText(charSequence);
        if (oVar.i != 1) {
            oVar.j = 1;
        }
        oVar.a(oVar.i, oVar.j, oVar.a(oVar.m, charSequence));
    }

    public void setErrorEnabled(boolean z) {
        o oVar = this.f;
        if (oVar.l == z) {
            return;
        }
        oVar.b();
        if (z) {
            z zVar = new z(oVar.a);
            oVar.m = zVar;
            zVar.setId(d.b.a.b.f.textinput_error);
            Typeface typeface = oVar.u;
            if (typeface != null) {
                oVar.m.setTypeface(typeface);
            }
            int i = oVar.n;
            oVar.n = i;
            TextView textView = oVar.m;
            if (textView != null) {
                oVar.f2103b.a(textView, i);
            }
            ColorStateList colorStateList = oVar.o;
            oVar.o = colorStateList;
            TextView textView2 = oVar.m;
            if (textView2 != null && colorStateList != null) {
                textView2.setTextColor(colorStateList);
            }
            oVar.m.setVisibility(4);
            p.g(oVar.m, 1);
            oVar.a(oVar.m, 0);
        } else {
            oVar.e();
            oVar.b(oVar.m, 0);
            oVar.m = null;
            oVar.f2103b.l();
            oVar.f2103b.o();
        }
        oVar.l = z;
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.b0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        Drawable drawable = this.b0.getDrawable();
        if (drawable != null) {
            drawable = b.a.a.a.a.e(drawable).mutate();
            b.a.a.a.a.a(drawable, colorStateList);
        }
        if (this.b0.getDrawable() != drawable) {
            this.b0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.b0.getDrawable();
        if (drawable != null) {
            drawable = b.a.a.a.a.e(drawable).mutate();
            b.a.a.a.a.a(drawable, mode);
        }
        if (this.b0.getDrawable() != drawable) {
            this.b0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        o oVar = this.f;
        oVar.n = i;
        TextView textView = oVar.m;
        if (textView != null) {
            oVar.f2103b.a(textView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        o oVar = this.f;
        oVar.o = colorStateList;
        TextView textView = oVar.m;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (this.f.q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!this.f.q) {
            setHelperTextEnabled(true);
        }
        o oVar = this.f;
        oVar.b();
        oVar.p = charSequence;
        oVar.r.setText(charSequence);
        if (oVar.i != 2) {
            oVar.j = 2;
        }
        oVar.a(oVar.i, oVar.j, oVar.a(oVar.r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        o oVar = this.f;
        oVar.t = colorStateList;
        TextView textView = oVar.r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        o oVar = this.f;
        if (oVar.q == z) {
            return;
        }
        oVar.b();
        if (z) {
            z zVar = new z(oVar.a);
            oVar.r = zVar;
            zVar.setId(d.b.a.b.f.textinput_helper_text);
            Typeface typeface = oVar.u;
            if (typeface != null) {
                oVar.r.setTypeface(typeface);
            }
            oVar.r.setVisibility(4);
            p.g(oVar.r, 1);
            int i = oVar.s;
            oVar.s = i;
            TextView textView = oVar.r;
            if (textView != null) {
                b.a.a.a.a.d(textView, i);
            }
            ColorStateList colorStateList = oVar.t;
            oVar.t = colorStateList;
            TextView textView2 = oVar.r;
            if (textView2 != null && colorStateList != null) {
                textView2.setTextColor(colorStateList);
            }
            oVar.a(oVar.r, 1);
        } else {
            oVar.b();
            if (oVar.i == 2) {
                oVar.j = 0;
            }
            oVar.a(oVar.i, oVar.j, oVar.a(oVar.r, (CharSequence) null));
            oVar.b(oVar.r, 1);
            oVar.r = null;
            oVar.f2103b.l();
            oVar.f2103b.o();
        }
        oVar.q = z;
    }

    public void setHelperTextTextAppearance(int i) {
        o oVar = this.f;
        oVar.s = i;
        TextView textView = oVar.r;
        if (textView != null) {
            b.a.a.a.a.d(textView, i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.o) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.o0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.o) {
            this.o = z;
            if (z) {
                CharSequence hint = this.f1647d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.p)) {
                        setHint(hint);
                    }
                    this.f1647d.setHint((CharSequence) null);
                }
                this.q = true;
            } else {
                this.q = false;
                if (!TextUtils.isEmpty(this.p) && TextUtils.isEmpty(this.f1647d.getHint())) {
                    this.f1647d.setHint(this.p);
                }
                setHintInternal(null);
            }
            if (this.f1647d != null) {
                n();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        d.b.a.b.c0.b bVar = this.n0;
        d.b.a.b.e0.b bVar2 = new d.b.a.b.e0.b(bVar.a.getContext(), i);
        ColorStateList colorStateList = bVar2.f2026b;
        if (colorStateList != null) {
            bVar.l = colorStateList;
        }
        float f2 = bVar2.a;
        if (f2 != 0.0f) {
            bVar.j = f2;
        }
        ColorStateList colorStateList2 = bVar2.f;
        if (colorStateList2 != null) {
            bVar.P = colorStateList2;
        }
        bVar.N = bVar2.g;
        bVar.O = bVar2.h;
        bVar.M = bVar2.i;
        d.b.a.b.e0.a aVar = bVar.v;
        if (aVar != null) {
            aVar.f2025c = true;
        }
        d.b.a.b.c0.a aVar2 = new d.b.a.b.c0.a(bVar);
        bVar2.a();
        bVar.v = new d.b.a.b.e0.a(aVar2, bVar2.l);
        bVar2.a(bVar.a.getContext(), bVar.v);
        bVar.e();
        this.e0 = this.n0.l;
        if (this.f1647d != null) {
            a(false, false);
            n();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.e0 != colorStateList) {
            if (this.d0 == null) {
                d.b.a.b.c0.b bVar = this.n0;
                if (bVar.l != colorStateList) {
                    bVar.l = colorStateList;
                    bVar.e();
                }
            }
            this.e0 = colorStateList;
            if (this.f1647d != null) {
                a(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.Q.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.Q.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.O != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.S = colorStateList;
        this.T = true;
        b();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.U = mode;
        this.V = true;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.G.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.G.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? c.b.l.a.a.c(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.G.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            c();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.G;
        View.OnLongClickListener onLongClickListener = this.M;
        checkableImageButton.setOnClickListener(onClickListener);
        a(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.M = onLongClickListener;
        CheckableImageButton checkableImageButton = this.G;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        a(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            this.I = true;
            c();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.J != mode) {
            this.J = mode;
            this.K = true;
            c();
        }
    }

    public void setStartIconVisible(boolean z) {
        if ((this.G.getVisibility() == 0) != z) {
            this.G.setVisibility(z ? 0 : 8);
            m();
        }
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f1647d;
        if (editText != null) {
            p.a(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.F) {
            this.F = typeface;
            this.n0.a(typeface);
            o oVar = this.f;
            if (typeface != oVar.u) {
                oVar.u = typeface;
                TextView textView = oVar.m;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = oVar.r;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }
}
