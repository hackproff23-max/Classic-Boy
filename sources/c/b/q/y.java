package c.b.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class y {
    public final TextView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v0 f770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v0 f771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v0 f772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v0 f773e;
    public v0 f;
    public v0 g;
    public v0 h;
    public final a0 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public class a extends c.h.e.c.g {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f775c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.f774b = i2;
            this.f775c = weakReference;
        }

        @Override // c.h.e.c.g
        public void a(int i) {
        }

        @Override // c.h.e.c.g
        public void a(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f774b & 2) != 0);
            }
            y yVar = y.this;
            WeakReference weakReference = this.f775c;
            if (yVar.m) {
                yVar.l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    textView.setTypeface(typeface, yVar.j);
                }
            }
        }
    }

    public y(TextView textView) {
        this.a = textView;
        this.i = new a0(this.a);
    }

    public static v0 a(Context context, j jVar, int i) {
        ColorStateList colorStateListB = jVar.b(context, i);
        if (colorStateListB == null) {
            return null;
        }
        v0 v0Var = new v0();
        v0Var.f749d = true;
        v0Var.a = colorStateListB;
        return v0Var;
    }

    public void a() {
        if (this.f770b != null || this.f771c != null || this.f772d != null || this.f773e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.f770b);
            a(compoundDrawables[1], this.f771c);
            a(compoundDrawables[2], this.f772d);
            a(compoundDrawables[3], this.f773e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f == null && this.g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    public void a(int i) {
        a0 a0Var = this.i;
        if (a0Var.d()) {
            if (i == 0) {
                a0Var.a = 0;
                a0Var.f630d = -1.0f;
                a0Var.f631e = -1.0f;
                a0Var.f629c = -1.0f;
                a0Var.f = new int[0];
                a0Var.f628b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(d.a.a.a.a.a("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.a(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (a0Var.b()) {
                a0Var.a();
            }
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        a0 a0Var = this.i;
        if (a0Var.d()) {
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.a(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (a0Var.b()) {
                a0Var.a();
            }
        }
    }

    public void a(Context context, int i) {
        String strD;
        ColorStateList colorStateListA;
        x0 x0Var = new x0(context, context.obtainStyledAttributes(i, c.b.j.TextAppearance));
        if (x0Var.f(c.b.j.TextAppearance_textAllCaps)) {
            this.a.setAllCaps(x0Var.a(c.b.j.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && x0Var.f(c.b.j.TextAppearance_android_textColor) && (colorStateListA = x0Var.a(c.b.j.TextAppearance_android_textColor)) != null) {
            this.a.setTextColor(colorStateListA);
        }
        if (x0Var.f(c.b.j.TextAppearance_android_textSize) && x0Var.c(c.b.j.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        a(context, x0Var);
        if (Build.VERSION.SDK_INT >= 26 && x0Var.f(c.b.j.TextAppearance_fontVariationSettings) && (strD = x0Var.d(c.b.j.TextAppearance_fontVariationSettings)) != null) {
            this.a.setFontVariationSettings(strD);
        }
        x0Var.f768b.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public final void a(Context context, x0 x0Var) {
        String strD;
        Typeface typefaceCreate;
        Typeface typeface;
        this.j = x0Var.d(c.b.j.TextAppearance_android_textStyle, this.j);
        if (Build.VERSION.SDK_INT >= 28) {
            int iD = x0Var.d(c.b.j.TextAppearance_android_textFontWeight, -1);
            this.k = iD;
            if (iD != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        if (!x0Var.f(c.b.j.TextAppearance_android_fontFamily) && !x0Var.f(c.b.j.TextAppearance_fontFamily)) {
            if (x0Var.f(c.b.j.TextAppearance_android_typeface)) {
                this.m = false;
                int iD2 = x0Var.d(c.b.j.TextAppearance_android_typeface, 1);
                if (iD2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iD2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iD2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.l = typeface;
                return;
            }
            return;
        }
        this.l = null;
        int i = x0Var.f(c.b.j.TextAppearance_fontFamily) ? c.b.j.TextAppearance_fontFamily : c.b.j.TextAppearance_android_fontFamily;
        int i2 = this.k;
        int i3 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = x0Var.a(i, this.j, new a(i2, i3, new WeakReference(this.a)));
                if (typefaceA != null) {
                    if (Build.VERSION.SDK_INT >= 28 && this.k != -1) {
                        typefaceA = Typeface.create(Typeface.create(typefaceA, 0), this.k, (this.j & 2) != 0);
                    }
                    this.l = typefaceA;
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strD = x0Var.d(i)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            typefaceCreate = Typeface.create(strD, this.j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strD, 0), this.k, (this.j & 2) != 0);
        }
        this.l = typefaceCreate;
    }

    public void a(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new v0();
        }
        v0 v0Var = this.h;
        v0Var.a = colorStateList;
        v0Var.f749d = colorStateList != null;
        v0 v0Var2 = this.h;
        this.f770b = v0Var2;
        this.f771c = v0Var2;
        this.f772d = v0Var2;
        this.f773e = v0Var2;
        this.f = v0Var2;
        this.g = v0Var2;
    }

    public void a(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new v0();
        }
        v0 v0Var = this.h;
        v0Var.f747b = mode;
        v0Var.f748c = mode != null;
        v0 v0Var2 = this.h;
        this.f770b = v0Var2;
        this.f771c = v0Var2;
        this.f772d = v0Var2;
        this.f773e = v0Var2;
        this.f = v0Var2;
        this.g = v0Var2;
    }

    public final void a(Drawable drawable, v0 v0Var) {
        if (drawable == null || v0Var == null) {
            return;
        }
        j.a(drawable, v0Var, this.a.getDrawableState());
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0429  */
    /* JADX WARN: Code duplicated, block: B:234:0x0434  */
    /* JADX WARN: Code duplicated, block: B:237:0x043a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0440  */
    /* JADX WARN: Code duplicated, block: B:243:0x0445  */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public void a(AttributeSet attributeSet, int i) {
        boolean zA;
        String strD;
        boolean z;
        ColorStateList colorStateListA;
        ColorStateList colorStateListA2;
        String strD2;
        ColorStateList colorStateListA3;
        int i2;
        Drawable[] compoundDrawables;
        int resourceId;
        Context context = this.a.getContext();
        j jVarA = j.a();
        x0 x0VarA = x0.a(context, attributeSet, c.b.j.AppCompatTextHelper, i, 0);
        TextView textView = this.a;
        c.h.l.p.a(textView, textView.getContext(), c.b.j.AppCompatTextHelper, attributeSet, x0VarA.f768b, i, 0);
        int iG = x0VarA.g(c.b.j.AppCompatTextHelper_android_textAppearance, -1);
        if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableLeft)) {
            this.f770b = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableTop)) {
            this.f771c = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableRight)) {
            this.f772d = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableBottom)) {
            this.f773e = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableStart)) {
                this.f = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (x0VarA.f(c.b.j.AppCompatTextHelper_android_drawableEnd)) {
                this.g = a(context, jVarA, x0VarA.g(c.b.j.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        x0VarA.f768b.recycle();
        boolean z2 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iG != -1) {
            x0 x0Var = new x0(context, context.obtainStyledAttributes(iG, c.b.j.TextAppearance));
            if (z2 || !x0Var.f(c.b.j.TextAppearance_textAllCaps)) {
                zA = false;
                z = false;
            } else {
                zA = x0Var.a(c.b.j.TextAppearance_textAllCaps, false);
                z = true;
            }
            a(context, x0Var);
            if (Build.VERSION.SDK_INT < 23) {
                colorStateListA = x0Var.f(c.b.j.TextAppearance_android_textColor) ? x0Var.a(c.b.j.TextAppearance_android_textColor) : null;
                colorStateListA3 = x0Var.f(c.b.j.TextAppearance_android_textColorHint) ? x0Var.a(c.b.j.TextAppearance_android_textColorHint) : null;
                colorStateListA2 = x0Var.f(c.b.j.TextAppearance_android_textColorLink) ? x0Var.a(c.b.j.TextAppearance_android_textColorLink) : null;
            } else {
                colorStateListA = null;
                colorStateListA2 = null;
                colorStateListA3 = null;
            }
            strD2 = x0Var.f(c.b.j.TextAppearance_textLocale) ? x0Var.d(c.b.j.TextAppearance_textLocale) : null;
            strD = (Build.VERSION.SDK_INT < 26 || !x0Var.f(c.b.j.TextAppearance_fontVariationSettings)) ? null : x0Var.d(c.b.j.TextAppearance_fontVariationSettings);
            x0Var.f768b.recycle();
        } else {
            zA = false;
            strD = null;
            z = false;
            colorStateListA = null;
            colorStateListA2 = null;
            strD2 = null;
            colorStateListA3 = null;
        }
        x0 x0Var2 = new x0(context, context.obtainStyledAttributes(attributeSet, c.b.j.TextAppearance, i, 0));
        if (!z2 && x0Var2.f(c.b.j.TextAppearance_textAllCaps)) {
            zA = x0Var2.a(c.b.j.TextAppearance_textAllCaps, false);
            z = true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (x0Var2.f(c.b.j.TextAppearance_android_textColor)) {
                colorStateListA = x0Var2.a(c.b.j.TextAppearance_android_textColor);
            }
            if (x0Var2.f(c.b.j.TextAppearance_android_textColorHint)) {
                colorStateListA3 = x0Var2.a(c.b.j.TextAppearance_android_textColorHint);
            }
            if (x0Var2.f(c.b.j.TextAppearance_android_textColorLink)) {
                colorStateListA2 = x0Var2.a(c.b.j.TextAppearance_android_textColorLink);
            }
        }
        if (x0Var2.f(c.b.j.TextAppearance_textLocale)) {
            strD2 = x0Var2.d(c.b.j.TextAppearance_textLocale);
        }
        if (Build.VERSION.SDK_INT >= 26 && x0Var2.f(c.b.j.TextAppearance_fontVariationSettings)) {
            strD = x0Var2.d(c.b.j.TextAppearance_fontVariationSettings);
        }
        if (Build.VERSION.SDK_INT >= 28 && x0Var2.f(c.b.j.TextAppearance_android_textSize) && x0Var2.c(c.b.j.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        a(context, x0Var2);
        x0Var2.f768b.recycle();
        if (colorStateListA != null) {
            this.a.setTextColor(colorStateListA);
        }
        if (colorStateListA3 != null) {
            this.a.setHintTextColor(colorStateListA3);
        }
        if (colorStateListA2 != null) {
            this.a.setLinkTextColor(colorStateListA2);
        }
        if (!z2 && z) {
            this.a.setAllCaps(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.a.setTypeface(typeface, this.j);
            } else {
                this.a.setTypeface(typeface);
            }
        }
        if (strD != null) {
            this.a.setFontVariationSettings(strD);
        }
        if (strD2 == null) {
            i2 = 0;
        } else {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 24) {
                this.a.setTextLocales(LocaleList.forLanguageTags(strD2));
            } else if (i3 >= 21) {
                i2 = 0;
                this.a.setTextLocale(Locale.forLanguageTag(strD2.substring(0, strD2.indexOf(44))));
            }
            i2 = 0;
        }
        a0 a0Var = this.i;
        TypedArray typedArrayObtainStyledAttributes = a0Var.j.obtainStyledAttributes(attributeSet, c.b.j.AppCompatTextView, i, i2);
        TextView textView2 = a0Var.i;
        c.h.l.p.a(textView2, textView2.getContext(), c.b.j.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTextView_autoSizeTextType)) {
            a0Var.a = typedArrayObtainStyledAttributes.getInt(c.b.j.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(c.b.j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(c.b.j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(c.b.j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(c.b.j.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            if (length > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[i4] = typedArrayObtainTypedArray.getDimensionPixelSize(i4, -1);
                }
                a0Var.f = a0Var.a(iArr);
                a0Var.c();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!a0Var.d()) {
            a0Var.a = 0;
        } else if (a0Var.a == 1) {
            if (!a0Var.g) {
                DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                a0Var.a(dimension2, dimension3, dimension);
            }
            a0Var.b();
        }
        if (c.h.m.b.a) {
            a0 a0Var2 = this.i;
            if (a0Var2.a != 0) {
                int[] iArr2 = a0Var2.f;
                if (iArr2.length > 0) {
                    if (this.a.getAutoSizeStepGranularity() != -1.0f) {
                        this.a.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.i.f630d), Math.round(this.i.f631e), Math.round(this.i.f629c), 0);
                    } else {
                        this.a.setAutoSizeTextTypeUniformWithPresetSizes(iArr2, 0);
                    }
                }
            }
        }
        x0 x0Var3 = new x0(context, context.obtainStyledAttributes(attributeSet, c.b.j.AppCompatTextView));
        int iG2 = x0Var3.g(c.b.j.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableA = iG2 != -1 ? jVarA.a(context, iG2) : null;
        int iG3 = x0Var3.g(c.b.j.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableA2 = iG3 != -1 ? jVarA.a(context, iG3) : null;
        int iG4 = x0Var3.g(c.b.j.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableA3 = iG4 != -1 ? jVarA.a(context, iG4) : null;
        int iG5 = x0Var3.g(c.b.j.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableA4 = iG5 != -1 ? jVarA.a(context, iG5) : null;
        int iG6 = x0Var3.g(c.b.j.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableA5 = iG6 != -1 ? jVarA.a(context, iG6) : null;
        int iG7 = x0Var3.g(c.b.j.AppCompatTextView_drawableEndCompat, -1);
        Drawable drawableA6 = iG7 != -1 ? jVarA.a(context, iG7) : null;
        if (Build.VERSION.SDK_INT >= 17 && !(drawableA5 == null && drawableA6 == null)) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            TextView textView3 = this.a;
            if (drawableA5 == null) {
                drawableA5 = compoundDrawablesRelative[0];
            }
            if (drawableA2 == null) {
                drawableA2 = compoundDrawablesRelative[1];
            }
            if (drawableA6 == null) {
                drawableA6 = compoundDrawablesRelative[2];
            }
            if (drawableA4 == null) {
                drawableA4 = compoundDrawablesRelative[3];
            }
            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableA5, drawableA2, drawableA6, drawableA4);
        } else if (drawableA != null || drawableA2 != null || drawableA3 != null || drawableA4 != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
                if (compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null) {
                    compoundDrawables = this.a.getCompoundDrawables();
                    TextView textView4 = this.a;
                    if (drawableA == null) {
                        drawableA = compoundDrawables[0];
                    }
                    if (drawableA2 == null) {
                        drawableA2 = compoundDrawables[1];
                    }
                    if (drawableA3 == null) {
                        drawableA3 = compoundDrawables[2];
                    }
                    if (drawableA4 == null) {
                        drawableA4 = compoundDrawables[3];
                    }
                    textView4.setCompoundDrawablesWithIntrinsicBounds(drawableA, drawableA2, drawableA3, drawableA4);
                } else {
                    TextView textView5 = this.a;
                    Drawable drawable = compoundDrawablesRelative2[0];
                    if (drawableA2 == null) {
                        drawableA2 = compoundDrawablesRelative2[1];
                    }
                    Drawable drawable2 = compoundDrawablesRelative2[2];
                    if (drawableA4 == null) {
                        drawableA4 = compoundDrawablesRelative2[3];
                    }
                    textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableA2, drawable2, drawableA4);
                }
            } else {
                compoundDrawables = this.a.getCompoundDrawables();
                TextView textView6 = this.a;
                if (drawableA == null) {
                    drawableA = compoundDrawables[0];
                }
                if (drawableA2 == null) {
                    drawableA2 = compoundDrawables[1];
                }
                if (drawableA3 == null) {
                    drawableA3 = compoundDrawables[2];
                }
                if (drawableA4 == null) {
                    drawableA4 = compoundDrawables[3];
                }
                textView6.setCompoundDrawablesWithIntrinsicBounds(drawableA, drawableA2, drawableA3, drawableA4);
            }
        }
        if (x0Var3.f(c.b.j.AppCompatTextView_drawableTint)) {
            ColorStateList colorStateListA4 = x0Var3.a(c.b.j.AppCompatTextView_drawableTint);
            TextView textView7 = this.a;
            if (textView7 == 0) {
                throw null;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                textView7.setCompoundDrawableTintList(colorStateListA4);
            } else if (textView7 instanceof c.h.m.f) {
                ((c.h.m.f) textView7).setSupportCompoundDrawablesTintList(colorStateListA4);
            }
        }
        if (x0Var3.f(c.b.j.AppCompatTextView_drawableTintMode)) {
            PorterDuff.Mode modeA = e0.a(x0Var3.d(c.b.j.AppCompatTextView_drawableTintMode, -1), null);
            TextView textView8 = this.a;
            if (textView8 == 0) {
                throw null;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                textView8.setCompoundDrawableTintMode(modeA);
            } else if (textView8 instanceof c.h.m.f) {
                ((c.h.m.f) textView8).setSupportCompoundDrawablesTintMode(modeA);
            }
        }
        int iC = x0Var3.c(c.b.j.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iC2 = x0Var3.c(c.b.j.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int iC3 = x0Var3.c(c.b.j.AppCompatTextView_lineHeight, -1);
        x0Var3.f768b.recycle();
        if (iC != -1) {
            b.a.a.a.a.a(this.a, iC);
        }
        if (iC2 != -1) {
            b.a.a.a.a.b(this.a, iC2);
        }
        if (iC3 != -1) {
            b.a.a.a.a.c(this.a, iC3);
        }
    }

    public void a(int[] iArr, int i) {
        a0 a0Var = this.i;
        if (a0Var.d()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                a0Var.f = a0Var.a(iArrCopyOf);
                if (!a0Var.c()) {
                    StringBuilder sbA = d.a.a.a.a.a("None of the preset sizes is valid: ");
                    sbA.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(sbA.toString());
                }
            } else {
                a0Var.g = false;
            }
            if (a0Var.b()) {
                a0Var.a();
            }
        }
    }

    public boolean b() {
        a0 a0Var = this.i;
        return a0Var.d() && a0Var.a != 0;
    }
}
