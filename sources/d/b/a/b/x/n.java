package d.b.a.b.x;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n<S> extends c.k.d.c {
    public static final Object A0 = "CONFIRM_BUTTON_TAG";
    public static final Object B0 = "CANCEL_BUTTON_TAG";
    public static final Object C0 = "TOGGLE_BUTTON_TAG";
    public final LinkedHashSet<p<? super S>> k0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> l0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> m0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> n0 = new LinkedHashSet<>();
    public int o0;
    public d<S> p0;
    public w<S> q0;
    public d.b.a.b.x.a r0;
    public g<S> s0;
    public int t0;
    public CharSequence u0;
    public boolean v0;
    public TextView w0;
    public CheckableImageButton x0;
    public d.b.a.b.h0.g y0;
    public Button z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<p<? super S>> it = n.this.k0.iterator();
            while (it.hasNext()) {
                it.next().a(n.this.p0.a());
            }
            n.this.a(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<View.OnClickListener> it = n.this.l0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            n.this.a(false, false);
        }
    }

    public class c implements v<S> {
        public c() {
        }

        @Override // d.b.a.b.x.v
        public void a(S s) {
            Button button;
            boolean z;
            n.this.H();
            if (n.this.p0.c()) {
                button = n.this.z0;
                z = true;
            } else {
                button = n.this.z0;
                z = false;
            }
            button.setEnabled(z);
        }
    }

    public static long I() {
        return r.f().h;
    }

    public static int b(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_content_padding);
        int i = r.f().f;
        return ((i - 1) * resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_month_horizontal_padding)) + (resources.getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_day_width) * i) + (dimensionPixelOffset * 2);
    }

    public static boolean c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.b.a.a.b.l.o.a(context, d.b.a.b.b.materialCalendarStyle, g.class.getCanonicalName()), new int[]{R.attr.windowFullscreen});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void A() {
        this.q0.W.clear();
        this.F = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final void G() {
        d<S> dVar = this.p0;
        Context contextC = C();
        int iB = this.o0;
        if (iB == 0) {
            iB = this.p0.b(contextC);
        }
        d.b.a.b.x.a aVar = this.r0;
        q gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iB);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f2188d);
        gVar.f(bundle);
        this.s0 = gVar;
        if (this.x0.f1636d) {
            d<S> dVar2 = this.p0;
            d.b.a.b.x.a aVar2 = this.r0;
            gVar = new q();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            gVar.f(bundle2);
        }
        this.q0 = gVar;
        H();
        c.k.d.r rVarI = i();
        if (rVarI == null) {
            throw null;
        }
        c.k.d.a aVar3 = new c.k.d.a(rVarI);
        aVar3.a(d.b.a.b.f.mtrl_calendar_frame, this.q0, (String) null);
        if (aVar3.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar3.h = false;
        aVar3.r.b((c.k.d.r.e) aVar3, false);
        w<S> wVar = this.q0;
        wVar.W.add(new c());
    }

    public final void H() {
        String strA = this.p0.a(j());
        this.w0.setContentDescription(String.format(a(d.b.a.b.j.mtrl_picker_announce_current_selection), strA));
        this.w0.setText(strA);
    }

    @Override // androidx.fragment.app.Fragment
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.v0 ? d.b.a.b.h.mtrl_picker_fullscreen : d.b.a.b.h.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.v0) {
            viewInflate.findViewById(d.b.a.b.f.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(b(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(d.b.a.b.f.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(d.b.a.b.f.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(b(context), -1));
            Resources resources = C().getResources();
            viewFindViewById2.setMinimumHeight(resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_navigation_height) + resources.getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_days_of_week_height) + (resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_month_vertical_padding) * (s.f - 1)) + (resources.getDimensionPixelSize(d.b.a.b.d.mtrl_calendar_day_height) * s.f) + resources.getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) viewInflate.findViewById(d.b.a.b.f.mtrl_picker_header_selection_text);
        this.w0 = textView;
        c.h.l.p.g(textView, 1);
        this.x0 = (CheckableImageButton) viewInflate.findViewById(d.b.a.b.f.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(d.b.a.b.f.mtrl_picker_title_text);
        CharSequence charSequence = this.u0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.t0);
        }
        this.x0.setTag(C0);
        CheckableImageButton checkableImageButton = this.x0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, c.b.l.a.a.c(context, d.b.a.b.e.ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], c.b.l.a.a.c(context, d.b.a.b.e.ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        c.h.l.p.a(this.x0, (c.h.l.a) null);
        a(this.x0);
        this.x0.setOnClickListener(new o(this));
        this.z0 = (Button) viewInflate.findViewById(d.b.a.b.f.confirm_button);
        if (this.p0.c()) {
            this.z0.setEnabled(true);
        } else {
            this.z0.setEnabled(false);
        }
        this.z0.setTag(A0);
        this.z0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(d.b.a.b.f.cancel_button);
        button.setTag(B0);
        button.setOnClickListener(new b());
        return viewInflate;
    }

    public final void a(CheckableImageButton checkableImageButton) {
        this.x0.setContentDescription(checkableImageButton.getContext().getString(this.x0.f1636d ? d.b.a.b.j.mtrl_picker_toggle_to_calendar_input_mode : d.b.a.b.j.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public final void b(Bundle bundle) {
        super.b(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.o0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.p0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.r0 = (d.b.a.b.x.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.t0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.u0 = bundle.getCharSequence("TITLE_TEXT_KEY");
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public final void d(Bundle bundle) {
        super.d(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.o0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.p0);
        d.b.a.b.x.a.b bVar = new d.b.a.b.x.a.b(this.r0);
        r rVar = this.s0.a0;
        if (rVar != null) {
            bVar.f2192c = Long.valueOf(rVar.h);
        }
        if (bVar.f2192c == null) {
            long jI = I();
            if (bVar.a > jI || jI > bVar.f2191b) {
                jI = bVar.a;
            }
            bVar.f2192c = Long.valueOf(jI);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f2193d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new d.b.a.b.x.a(r.c(bVar.a), r.c(bVar.f2191b), r.c(bVar.f2192c.longValue()), (d.b.a.b.x.a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY"), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.t0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.u0);
    }

    @Override // c.k.d.c
    public final Dialog g(Bundle bundle) {
        Context contextC = C();
        Context contextC2 = C();
        int iB = this.o0;
        if (iB == 0) {
            iB = this.p0.b(contextC2);
        }
        Dialog dialog = new Dialog(contextC, iB);
        Context context = dialog.getContext();
        this.v0 = c(context);
        int iA = d.b.a.a.b.l.o.a(j(), d.b.a.b.b.colorSurface, n.class.getCanonicalName());
        d.b.a.b.h0.g gVar = new d.b.a.b.h0.g(d.b.a.b.h0.j.a(context, (AttributeSet) null, d.b.a.b.b.materialCalendarStyle, d.b.a.b.k.Widget_MaterialComponents_MaterialCalendar).a());
        this.y0 = gVar;
        gVar.f2044b.f2048b = new d.b.a.b.z.a(context);
        gVar.j();
        this.y0.a(ColorStateList.valueOf(iA));
        this.y0.a(c.h.l.p.h(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.n0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.H;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void z() {
        super.z();
        Window window = F().getWindow();
        if (this.v0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.y0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = o().getDimensionPixelOffset(d.b.a.b.d.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.y0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new d.b.a.b.y.a(F(), rect));
        }
        G();
    }
}
