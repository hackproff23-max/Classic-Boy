package d.b.a.b.k0;

import android.R;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public class h extends n {
    public static final boolean o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f2091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInputLayout.e f2092e;
    public final TextInputLayout.f f;
    public boolean g;
    public boolean h;
    public long i;
    public StateListDrawable j;
    public d.b.a.b.h0.g k;
    public AccessibilityManager l;
    public ValueAnimator m;
    public ValueAnimator n;

    public class a implements TextWatcher {

        /* JADX INFO: renamed from: d.b.a.b.k0.h$a$a, reason: collision with other inner class name */
        public class RunnableC0077a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2094b;

            public RunnableC0077a(AutoCompleteTextView autoCompleteTextView) {
                this.f2094b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f2094b.isPopupShowing();
                h.a(h.this, zIsPopupShowing);
                h.this.g = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            h hVar = h.this;
            AutoCompleteTextView autoCompleteTextViewA = h.a(hVar, hVar.a.getEditText());
            autoCompleteTextViewA.post(new RunnableC0077a(autoCompleteTextViewA));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b extends TextInputLayout.e {
        public b(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            boolean zIsShowingHintText;
            super.a(view, bVar);
            bVar.a.setClassName(Spinner.class.getName());
            if (Build.VERSION.SDK_INT >= 26) {
                zIsShowingHintText = bVar.a.isShowingHintText();
            } else {
                Bundle bundleB = bVar.b();
                zIsShowingHintText = bundleB != null && (bundleB.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (zIsShowingHintText) {
                bVar.a((CharSequence) null);
            }
        }

        @Override // c.h.l.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            this.a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            h hVar = h.this;
            AutoCompleteTextView autoCompleteTextViewA = h.a(hVar, hVar.a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && h.this.l.isTouchExplorationEnabled()) {
                h.a(h.this, autoCompleteTextViewA);
            }
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            LayerDrawable layerDrawable;
            Drawable drawable;
            AutoCompleteTextView autoCompleteTextViewA = h.a(h.this, textInputLayout.getEditText());
            h hVar = h.this;
            if (hVar == null) {
                throw null;
            }
            if (h.o) {
                int boxBackgroundMode = hVar.a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    drawable = hVar.k;
                } else if (boxBackgroundMode == 1) {
                    drawable = hVar.j;
                }
                autoCompleteTextViewA.setDropDownBackgroundDrawable(drawable);
            }
            h hVar2 = h.this;
            if (hVar2 == null) {
                throw null;
            }
            if (autoCompleteTextViewA.getKeyListener() == null) {
                int boxBackgroundMode2 = hVar2.a.getBoxBackgroundMode();
                d.b.a.b.h0.g boxBackground = hVar2.a.getBoxBackground();
                int iA = d.b.a.a.b.l.o.a((View) autoCompleteTextViewA, d.b.a.b.b.colorControlHighlight);
                int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int iA2 = d.b.a.a.b.l.o.a((View) autoCompleteTextViewA, d.b.a.b.b.colorSurface);
                    d.b.a.b.h0.g gVar = new d.b.a.b.h0.g(boxBackground.f2044b.a);
                    int iA3 = d.b.a.a.b.l.o.a(iA, iA2, 0.1f);
                    gVar.a(new ColorStateList(iArr, new int[]{iA3, 0}));
                    if (h.o) {
                        gVar.setTint(iA2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iA3, iA2});
                        d.b.a.b.h0.g gVar2 = new d.b.a.b.h0.g(boxBackground.f2044b.a);
                        gVar2.setTint(-1);
                        layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                    } else {
                        layerDrawable = new LayerDrawable(new Drawable[]{gVar, boxBackground});
                    }
                    c.h.l.p.a(autoCompleteTextViewA, layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = hVar2.a.getBoxBackgroundColor();
                    int[] iArr2 = {d.b.a.a.b.l.o.a(iA, boxBackgroundColor, 0.1f), boxBackgroundColor};
                    if (h.o) {
                        c.h.l.p.a(autoCompleteTextViewA, new RippleDrawable(new ColorStateList(iArr, iArr2), boxBackground, boxBackground));
                    } else {
                        d.b.a.b.h0.g gVar3 = new d.b.a.b.h0.g(boxBackground.f2044b.a);
                        gVar3.a(new ColorStateList(iArr, iArr2));
                        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{boxBackground, gVar3});
                        int iP = c.h.l.p.p(autoCompleteTextViewA);
                        int paddingTop = autoCompleteTextViewA.getPaddingTop();
                        int iO = c.h.l.p.o(autoCompleteTextViewA);
                        int paddingBottom = autoCompleteTextViewA.getPaddingBottom();
                        autoCompleteTextViewA.setBackground(layerDrawable2);
                        if (Build.VERSION.SDK_INT >= 17) {
                            autoCompleteTextViewA.setPaddingRelative(iP, paddingTop, iO, paddingBottom);
                        } else {
                            autoCompleteTextViewA.setPadding(iP, paddingTop, iO, paddingBottom);
                        }
                    }
                }
            }
            h hVar3 = h.this;
            if (hVar3 == null) {
                throw null;
            }
            autoCompleteTextViewA.setOnTouchListener(new i(hVar3, autoCompleteTextViewA));
            autoCompleteTextViewA.setOnFocusChangeListener(new j(hVar3));
            if (h.o) {
                autoCompleteTextViewA.setOnDismissListener(new k(hVar3));
            }
            autoCompleteTextViewA.setThreshold(0);
            autoCompleteTextViewA.removeTextChangedListener(h.this.f2091d);
            autoCompleteTextViewA.addTextChangedListener(h.this.f2091d);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setTextInputAccessibilityDelegate(h.this.f2092e);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.a(h.this, (AutoCompleteTextView) h.this.a.getEditText());
        }
    }

    static {
        o = Build.VERSION.SDK_INT >= 21;
    }

    public h(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2091d = new a();
        this.f2092e = new b(this.a);
        this.f = new c();
        this.g = false;
        this.h = false;
        this.i = RecyclerView.FOREVER_NS;
    }

    public static /* synthetic */ AutoCompleteTextView a(h hVar, EditText editText) {
        if (hVar == null) {
            throw null;
        }
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static /* synthetic */ void a(h hVar, AutoCompleteTextView autoCompleteTextView) {
        if (hVar == null) {
            throw null;
        }
        if (autoCompleteTextView == null) {
            return;
        }
        if (hVar.c()) {
            hVar.g = false;
        }
        if (hVar.g) {
            hVar.g = false;
            return;
        }
        if (o) {
            boolean z = hVar.h;
            boolean z2 = !z;
            if (z != z2) {
                hVar.h = z2;
                hVar.n.cancel();
                hVar.m.start();
            }
        } else {
            hVar.h = !hVar.h;
            hVar.f2102c.toggle();
        }
        if (!hVar.h) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static /* synthetic */ void a(h hVar, boolean z) {
        if (hVar.h != z) {
            hVar.h = z;
            hVar.n.cancel();
            hVar.m.start();
        }
    }

    public final d.b.a.b.h0.g a(float f, float f2, float f3, int i) {
        d.b.a.b.h0.j.b bVar = new d.b.a.b.h0.j.b();
        bVar.c(f);
        bVar.d(f);
        bVar.a(f2);
        bVar.b(f2);
        d.b.a.b.h0.j jVarA = bVar.a();
        d.b.a.b.h0.g gVarA = d.b.a.b.h0.g.a(this.f2101b, f3);
        gVarA.f2044b.a = jVarA;
        gVarA.invalidateSelf();
        d.b.a.b.h0.g.b bVar2 = gVarA.f2044b;
        if (bVar2.i == null) {
            bVar2.i = new Rect();
        }
        gVarA.f2044b.i.set(0, i, 0, i);
        gVarA.u = gVarA.f2044b.i;
        gVarA.invalidateSelf();
        return gVarA;
    }

    @Override // d.b.a.b.k0.n
    public void a() {
        float dimensionPixelOffset = this.f2101b.getResources().getDimensionPixelOffset(d.b.a.b.d.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f2101b.getResources().getDimensionPixelOffset(d.b.a.b.d.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f2101b.getResources().getDimensionPixelOffset(d.b.a.b.d.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        d.b.a.b.h0.g gVarA = a(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        d.b.a.b.h0.g gVarA2 = a(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.k = gVarA;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.j = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, gVarA);
        this.j.addState(new int[0], gVarA2);
        this.a.setEndIconDrawable(c.b.l.a.a.c(this.f2101b, o ? d.b.a.b.e.mtrl_dropdown_arrow : d.b.a.b.e.mtrl_ic_arrow_drop_down));
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(d.b.a.b.j.exposed_dropdown_menu_content_description));
        this.a.setEndIconOnClickListener(new d());
        this.a.a(this.f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(d.b.a.b.m.a.a);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new m(this));
        this.n = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(d.b.a.b.m.a.a);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new m(this));
        this.m = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new l(this));
        c.h.l.p.h(this.f2102c, 2);
        this.l = (AccessibilityManager) this.f2101b.getSystemService("accessibility");
    }

    @Override // d.b.a.b.k0.n
    public boolean a(int i) {
        return i != 0;
    }

    @Override // d.b.a.b.k0.n
    public boolean b() {
        return true;
    }

    public final boolean c() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }
}
