package c.b.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f686b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f687c;
    public n0 a;

    public class a implements n0.e {
        public final int[] a = {c.b.e.abc_textfield_search_default_mtrl_alpha, c.b.e.abc_textfield_default_mtrl_alpha, c.b.e.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f688b = {c.b.e.abc_ic_commit_search_api_mtrl_alpha, c.b.e.abc_seekbar_tick_mark_material, c.b.e.abc_ic_menu_share_mtrl_alpha, c.b.e.abc_ic_menu_copy_mtrl_am_alpha, c.b.e.abc_ic_menu_cut_mtrl_alpha, c.b.e.abc_ic_menu_selectall_mtrl_alpha, c.b.e.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f689c = {c.b.e.abc_textfield_activated_mtrl_alpha, c.b.e.abc_textfield_search_activated_mtrl_alpha, c.b.e.abc_cab_background_top_mtrl_alpha, c.b.e.abc_text_cursor_material, c.b.e.abc_text_select_handle_left_mtrl_dark, c.b.e.abc_text_select_handle_middle_mtrl_dark, c.b.e.abc_text_select_handle_right_mtrl_dark, c.b.e.abc_text_select_handle_left_mtrl_light, c.b.e.abc_text_select_handle_middle_mtrl_light, c.b.e.abc_text_select_handle_right_mtrl_light};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f690d = {c.b.e.abc_popup_background_mtrl_mult, c.b.e.abc_cab_background_internal_bg, c.b.e.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f691e = {c.b.e.abc_tab_indicator_material, c.b.e.abc_textfield_search_material};
        public final int[] f = {c.b.e.abc_btn_check_material, c.b.e.abc_btn_radio_material, c.b.e.abc_btn_check_material_anim, c.b.e.abc_btn_radio_material_anim};

        public final ColorStateList a(Context context, int i) {
            int iB = s0.b(context, c.b.a.colorControlHighlight);
            return new ColorStateList(new int[][]{s0.f737b, s0.f739d, s0.f738c, s0.f}, new int[]{s0.a(context, c.b.a.colorButtonNormal), c.h.f.a.a(iB, i), c.h.f.a.a(iB, i), i});
        }

        public final void a(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f686b;
            }
            drawable.setColorFilter(j.a(i, mode));
        }

        public final boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public ColorStateList b(Context context, int i) {
            if (i == c.b.e.abc_edit_text_material) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_edittext);
            }
            if (i == c.b.e.abc_switch_track_mtrl_alpha) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_switch_track);
            }
            if (i == c.b.e.abc_switch_thumb_material) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList colorStateListC = s0.c(context, c.b.a.colorSwitchThumbNormal);
                if (colorStateListC == null || !colorStateListC.isStateful()) {
                    iArr[0] = s0.f737b;
                    iArr2[0] = s0.a(context, c.b.a.colorSwitchThumbNormal);
                    iArr[1] = s0.f740e;
                    iArr2[1] = s0.b(context, c.b.a.colorControlActivated);
                    iArr[2] = s0.f;
                    iArr2[2] = s0.b(context, c.b.a.colorSwitchThumbNormal);
                } else {
                    iArr[0] = s0.f737b;
                    iArr2[0] = colorStateListC.getColorForState(iArr[0], 0);
                    iArr[1] = s0.f740e;
                    iArr2[1] = s0.b(context, c.b.a.colorControlActivated);
                    iArr[2] = s0.f;
                    iArr2[2] = colorStateListC.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i == c.b.e.abc_btn_default_mtrl_shape) {
                return a(context, s0.b(context, c.b.a.colorButtonNormal));
            }
            if (i == c.b.e.abc_btn_borderless_material) {
                return a(context, 0);
            }
            if (i == c.b.e.abc_btn_colored_material) {
                return a(context, s0.b(context, c.b.a.colorAccent));
            }
            if (i == c.b.e.abc_spinner_mtrl_am_alpha || i == c.b.e.abc_spinner_textfield_background_material) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_spinner);
            }
            if (a(this.f688b, i)) {
                return s0.c(context, c.b.a.colorControlNormal);
            }
            if (a(this.f691e, i)) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_default);
            }
            if (a(this.f, i)) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_btn_checkable);
            }
            if (i == c.b.e.abc_seekbar_thumb_material) {
                return c.b.l.a.a.b(context, c.b.c.abc_tint_seek_thumb);
            }
            return null;
        }
    }

    public static synchronized PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
        return n0.a(i, mode);
    }

    public static synchronized j a() {
        if (f687c == null) {
            b();
        }
        return f687c;
    }

    public static void a(Drawable drawable, v0 v0Var, int[] iArr) {
        n0.a(drawable, v0Var, iArr);
    }

    public static synchronized void b() {
        if (f687c == null) {
            j jVar = new j();
            f687c = jVar;
            jVar.a = n0.a();
            f687c.a.a(new a());
        }
    }

    public synchronized Drawable a(Context context, int i) {
        return this.a.b(context, i);
    }

    public synchronized Drawable a(Context context, int i, boolean z) {
        return this.a.a(context, i, z);
    }

    public synchronized void a(Context context) {
        this.a.a(context);
    }

    public synchronized ColorStateList b(Context context, int i) {
        return this.a.c(context, i);
    }
}
