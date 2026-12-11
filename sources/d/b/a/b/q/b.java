package d.b.a.b.q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c.b.p.i.i;
import c.b.p.i.n;
import c.h.l.p;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.EmuFunction;
import d.b.a.b.h;

/* JADX INFO: loaded from: classes.dex */
public class b extends FrameLayout implements n.a {
    public static final int[] q = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2165e;
    public int f;
    public boolean g;
    public ImageView h;
    public final TextView i;
    public final TextView j;
    public int k;
    public i l;
    public ColorStateList m;
    public Drawable n;
    public Drawable o;
    public d.b.a.b.o.a p;

    public b(Context context) {
        super(context, null, 0);
        this.k = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(h.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(d.b.a.b.e.design_bottom_navigation_item_background);
        this.f2162b = resources.getDimensionPixelSize(d.b.a.b.d.design_bottom_navigation_margin);
        this.h = (ImageView) findViewById(d.b.a.b.f.icon);
        this.i = (TextView) findViewById(d.b.a.b.f.smallLabel);
        this.j = (TextView) findViewById(d.b.a.b.f.largeLabel);
        p.h(this.i, 2);
        p.h(this.j, 2);
        setFocusable(true);
        a(this.i.getTextSize(), this.j.getTextSize());
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a(this));
        }
        p.a(this, (c.h.l.a) null);
    }

    public final FrameLayout a(View view) {
        ImageView imageView = this.h;
        if (view == imageView && d.b.a.b.o.b.a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    public final void a(float f, float f2) {
        this.f2163c = f - f2;
        this.f2164d = (f2 * 1.0f) / f;
        this.f2165e = (f * 1.0f) / f2;
    }

    public final void a(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    public final void a(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    @Override // c.b.p.i.n.a
    public void a(i iVar, int i) {
        this.l = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.f599e);
        setId(iVar.a);
        if (!TextUtils.isEmpty(iVar.q)) {
            setContentDescription(iVar.q);
        }
        b.a.a.a.a.a((View) this, !TextUtils.isEmpty(iVar.r) ? iVar.r : iVar.f599e);
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public final boolean a() {
        return this.p != null;
    }

    @Override // c.b.p.i.n.a
    public boolean c() {
        return false;
    }

    public d.b.a.b.o.a getBadge() {
        return this.p;
    }

    @Override // c.b.p.i.n.a
    public i getItemData() {
        return this.l;
    }

    public int getItemPosition() {
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        i iVar = this.l;
        if (iVar != null && iVar.isCheckable() && this.l.isChecked()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        d.b.a.b.o.a aVar = this.p;
        if (aVar == null || !aVar.isVisible()) {
            return;
        }
        i iVar = this.l;
        CharSequence charSequence = iVar.f599e;
        if (!TextUtils.isEmpty(iVar.q)) {
            charSequence = this.l.q;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) charSequence);
        sb.append(RuntimeHttpUtils.COMMA);
        d.b.a.b.o.a aVar2 = this.p;
        Object quantityString = null;
        if (aVar2.isVisible()) {
            if (!aVar2.d()) {
                quantityString = aVar2.i.g;
            } else if (aVar2.i.h > 0 && (context = aVar2.f2145b.get()) != null) {
                quantityString = context.getResources().getQuantityString(aVar2.i.h, aVar2.c(), Integer.valueOf(aVar2.c()));
            }
        }
        sb.append(quantityString);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    public void setBadge(d.b.a.b.o.a aVar) {
        this.p = aVar;
        ImageView imageView = this.h;
        if (imageView == null || !a() || imageView == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        d.b.a.b.o.a aVar2 = this.p;
        FrameLayout frameLayoutA = a(imageView);
        d.b.a.b.o.b.b(aVar2, imageView, frameLayoutA);
        if (d.b.a.b.o.b.a) {
            frameLayoutA.setForeground(aVar2);
        } else {
            imageView.getOverlay().add(aVar2);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    /* JADX WARN: Code duplicated, block: B:12:0x0072  */
    /* JADX WARN: Code duplicated, block: B:15:0x008c A[PHI: r0 r1
      0x008c: PHI (r0v10 android.widget.ImageView) = (r0v6 android.widget.ImageView), (r0v18 android.widget.ImageView) binds: [B:21:0x00ab, B:14:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r1v13 int) = (r1v11 int), (r1v21 int) binds: [B:21:0x00ab, B:14:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0095 A[PHI: r0 r1
      0x0095: PHI (r0v7 android.widget.ImageView) = (r0v6 android.widget.ImageView), (r0v18 android.widget.ImageView) binds: [B:21:0x00ab, B:14:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r1v12 int) = (r1v11 int), (r1v21 int) binds: [B:21:0x00ab, B:14:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    public void setChecked(boolean z) {
        ImageView imageView;
        int i;
        TextView textView = this.j;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.j;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.i;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.i;
        textView4.setPivotY(textView4.getBaseline());
        int i2 = this.f;
        if (i2 != -1) {
            if (i2 == 0) {
                imageView = this.h;
                i = this.f2162b;
                if (z) {
                    a(imageView, i, 49);
                    a(this.j, 1.0f, 1.0f, 0);
                } else {
                    a(imageView, i, 17);
                    a(this.j, 0.5f, 0.5f, 4);
                }
                this.i.setVisibility(4);
            } else if (i2 != 1) {
                if (i2 == 2) {
                    a(this.h, this.f2162b, 17);
                    this.j.setVisibility(8);
                    this.i.setVisibility(8);
                }
            } else if (z) {
                a(this.h, (int) (this.f2162b + this.f2163c), 49);
                a(this.j, 1.0f, 1.0f, 0);
                TextView textView5 = this.i;
                float f = this.f2164d;
                a(textView5, f, f, 4);
            } else {
                a(this.h, this.f2162b, 49);
                TextView textView6 = this.j;
                float f2 = this.f2165e;
                a(textView6, f2, f2, 4);
                a(this.i, 1.0f, 1.0f, 0);
            }
        } else if (this.g) {
            imageView = this.h;
            i = this.f2162b;
            if (z) {
                a(imageView, i, 49);
                a(this.j, 1.0f, 1.0f, 0);
            } else {
                a(imageView, i, 17);
                a(this.j, 0.5f, 0.5f, 4);
            }
            this.i.setVisibility(4);
        } else if (z) {
            a(this.h, (int) (this.f2162b + this.f2163c), 49);
            a(this.j, 1.0f, 1.0f, 0);
            TextView textView7 = this.i;
            float f3 = this.f2164d;
            a(textView7, f3, f3, 4);
        } else {
            a(this.h, this.f2162b, 49);
            TextView textView8 = this.j;
            float f4 = this.f2165e;
            a(textView8, f4, f4, 4);
            a(this.i, 1.0f, 1.0f, 0);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.i.setEnabled(z);
        this.j.setEnabled(z);
        this.h.setEnabled(z);
        c.h.l.n nVar = null;
        if (z) {
            nVar = Build.VERSION.SDK_INT >= 24 ? new c.h.l.n(PointerIcon.getSystemIcon(getContext(), EmuFunction.CB_SIGNAL_GROUP_COMMAND)) : new c.h.l.n(null);
        }
        p.a(this, nVar);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.n) {
            return;
        }
        this.n = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = b.a.a.a.a.e(drawable).mutate();
            this.o = drawable;
            ColorStateList colorStateList = this.m;
            if (colorStateList != null) {
                b.a.a.a.a.a(drawable, colorStateList);
            }
        }
        this.h.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.m = colorStateList;
        if (this.l == null || (drawable = this.o) == null) {
            return;
        }
        b.a.a.a.a.a(drawable, colorStateList);
        this.o.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : c.h.e.a.c(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        p.a(this, drawable);
    }

    public void setItemPosition(int i) {
        this.k = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f != i) {
            this.f = i;
            if (this.l != null) {
                setChecked(this.l.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.g != z) {
            this.g = z;
            if (this.l != null) {
                setChecked(this.l.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        b.a.a.a.a.d(this.j, i);
        a(this.i.getTextSize(), this.j.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        b.a.a.a.a.d(this.i, i);
        a(this.i.getTextSize(), this.j.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.i.setTextColor(colorStateList);
            this.j.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.i.setText(charSequence);
        this.j.setText(charSequence);
        i iVar = this.l;
        if (iVar == null || TextUtils.isEmpty(iVar.q)) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.l;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.r)) {
            charSequence = this.l.r;
        }
        b.a.a.a.a.a((View) this, charSequence);
    }
}
