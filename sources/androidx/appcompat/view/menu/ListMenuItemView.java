package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import c.b.a;
import c.b.f;
import c.b.g;
import c.b.h;
import c.b.j;
import c.b.p.i.i;
import c.b.p.i.n;
import c.b.q.x0;
import c.h.l.p;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f84b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f85c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RadioButton f86d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f87e;
    public CheckBox f;
    public TextView g;
    public ImageView h;
    public ImageView i;
    public LinearLayout j;
    public Drawable k;
    public int l;
    public Context m;
    public boolean n;
    public Drawable o;
    public boolean p;
    public LayoutInflater q;
    public boolean r;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        x0 x0VarA = x0.a(getContext(), attributeSet, j.MenuView, i, 0);
        this.k = x0VarA.b(j.MenuView_android_itemBackground);
        this.l = x0VarA.g(j.MenuView_android_itemTextAppearance, -1);
        this.n = x0VarA.a(j.MenuView_preserveIconSpacing, false);
        this.m = context;
        this.o = x0VarA.b(j.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, a.dropDownListViewStyle, 0);
        this.p = typedArrayObtainStyledAttributes.hasValue(0);
        x0VarA.f768b.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.q == null) {
            this.q = LayoutInflater.from(getContext());
        }
        return this.q;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f = checkBox;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    @Override // c.b.p.i.n.a
    public void a(i iVar, int i) {
        int i2;
        String string;
        this.f84b = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(c() ? iVar.getTitleCondensed() : iVar.f599e);
        setCheckable(iVar.isCheckable());
        boolean zF = iVar.f();
        iVar.b();
        int i3 = (zF && this.f84b.f()) ? 0 : 8;
        if (i3 == 0) {
            TextView textView = this.g;
            i iVar2 = this.f84b;
            char cB = iVar2.b();
            if (cB == 0) {
                string = "";
            } else {
                Resources resources = iVar2.n.a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(iVar2.n.a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(h.abc_prepend_shortcut_label));
                }
                int i4 = iVar2.n.f() ? iVar2.k : iVar2.i;
                i.a(sb, i4, 65536, resources.getString(h.abc_menu_meta_shortcut_label));
                i.a(sb, i4, 4096, resources.getString(h.abc_menu_ctrl_shortcut_label));
                i.a(sb, i4, 2, resources.getString(h.abc_menu_alt_shortcut_label));
                i.a(sb, i4, 1, resources.getString(h.abc_menu_shift_shortcut_label));
                i.a(sb, i4, 4, resources.getString(h.abc_menu_sym_shortcut_label));
                i.a(sb, i4, 8, resources.getString(h.abc_menu_function_shortcut_label));
                if (cB == '\b') {
                    i2 = h.abc_menu_delete_shortcut_label;
                } else if (cB != '\n') {
                    if (cB != ' ') {
                        sb.append(cB);
                    } else {
                        i2 = h.abc_menu_space_shortcut_label;
                    }
                    string = sb.toString();
                } else {
                    i2 = h.abc_menu_enter_shortcut_label;
                }
                sb.append(resources.getString(i2));
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.g.getVisibility() != i3) {
            this.g.setVisibility(i3);
        }
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.i;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.i.getLayoutParams();
        rect.top = this.i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    public final void b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(g.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f86d = radioButton;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    @Override // c.b.p.i.n.a
    public boolean c() {
        return false;
    }

    @Override // c.b.p.i.n.a
    public i getItemData() {
        return this.f84b;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        p.a(this, this.k);
        TextView textView = (TextView) findViewById(f.title);
        this.f87e = textView;
        int i = this.l;
        if (i != -1) {
            textView.setTextAppearance(this.m, i);
        }
        this.g = (TextView) findViewById(f.shortcut);
        ImageView imageView = (ImageView) findViewById(f.submenuarrow);
        this.h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.o);
        }
        this.i = (ImageView) findViewById(f.group_divider);
        this.j = (LinearLayout) findViewById(f.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f85c != null && this.n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f85c.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z && this.f86d == null && this.f == null) {
            return;
        }
        if (this.f84b.e()) {
            if (this.f86d == null) {
                b();
            }
            compoundButton = this.f86d;
            compoundButton2 = this.f;
        } else {
            if (this.f == null) {
                a();
            }
            compoundButton = this.f;
            compoundButton2 = this.f86d;
        }
        if (z) {
            compoundButton.setChecked(this.f84b.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f86d;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f84b.e()) {
            if (this.f86d == null) {
                b();
            }
            compoundButton = this.f86d;
        } else {
            if (this.f == null) {
                a();
            }
            compoundButton = this.f;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.r = z;
        this.n = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setVisibility((this.p || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f84b.n.s || this.r;
        if (z || this.n) {
            if (this.f85c == null && drawable == null && !this.n) {
                return;
            }
            if (this.f85c == null) {
                ImageView imageView = (ImageView) getInflater().inflate(g.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f85c = imageView;
                LinearLayout linearLayout = this.j;
                if (linearLayout != null) {
                    linearLayout.addView(imageView, 0);
                } else {
                    addView(imageView, 0);
                }
            }
            if (drawable == null && !this.n) {
                this.f85c.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f85c;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f85c.getVisibility() != 0) {
                this.f85c.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i;
        TextView textView;
        if (charSequence != null) {
            this.f87e.setText(charSequence);
            if (this.f87e.getVisibility() == 0) {
                return;
            }
            textView = this.f87e;
            i = 0;
        } else {
            i = 8;
            if (this.f87e.getVisibility() == 8) {
                return;
            } else {
                textView = this.f87e;
            }
        }
        textView.setVisibility(i);
    }
}
