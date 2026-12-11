package com.portableandroid.classicboy.preference;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.preference.DialogPreference;
import c.b.k.i;
import c.k.d.e;
import c.r.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.c;
import d.c.a.l0.m.d;
import d.c.a.l0.n.f;
import d.c.a.v0.g;
import d.c.a.v0.g1;
import d.c.a.v0.h0;
import d.c.a.v0.i0;
import d.c.a.v0.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PlayerMapPreference extends DialogPreference implements d.c.a.k0.b.a, View.OnClickListener, View.OnLongClickListener, CompoundButton.OnCheckedChangeListener {
    public final f W;
    public List<Integer> X;
    public Button Y;
    public Button Z;
    public Button a0;
    public Button b0;
    public CheckBox c0;
    public Context d0;
    public e e0;
    public UserPrefs f0;
    public int g0;
    public String h0;
    public Controller i0;

    public class a implements g1 {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // d.c.a.v0.g1
        public void a(int i, int i2, int i3) {
            if (i3 != -2) {
                if (i3 == -1) {
                    PlayerMapPreference.this.W.a(i2, this.a);
                } else {
                    PlayerMapPreference.this.W.b(this.a);
                }
                PlayerMapPreference.this.r();
                String strA = PlayerMapPreference.this.W.a();
                if (PlayerMapPreference.this.a((Object) strA)) {
                    PlayerMapPreference playerMapPreference = PlayerMapPreference.this;
                    playerMapPreference.h0 = strA;
                    if (playerMapPreference.o()) {
                        playerMapPreference.b(playerMapPreference.h0);
                    }
                }
            }
        }
    }

    public interface b {
        void b(boolean z, int i);
    }

    public PlayerMapPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = new f();
        this.h0 = "";
        this.V = R.layout.player_map_preference;
        this.R = d();
        this.f = null;
    }

    public final Button a(View view, int i, boolean z) {
        Button button = (Button) view.findViewById(i);
        button.setVisibility(z ? 0 : 8);
        button.setOnClickListener(this);
        return button;
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // d.c.a.k0.b.a
    public void a(Dialog dialog, e eVar) {
        g.a();
        this.e0 = eVar;
    }

    @Override // d.c.a.k0.b.a
    public void a(Context context, i.a aVar) {
        aVar.a((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    public void a(Context context, UserPrefs userPrefs) {
        g.a();
        this.d0 = context;
        this.f0 = userPrefs;
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(d.c.a.r0.b.class)) {
            super.a(parcelable);
            return;
        }
        d.c.a.r0.b bVar = (d.c.a.r0.b) parcelable;
        super.a(bVar.getSuperState());
        this.W.a(bVar.f2595b);
        r();
    }

    @Override // d.c.a.k0.b.a
    public void a(View view, e eVar) {
        if (this.f0 == null) {
            g.b();
            Context context = this.e0;
            if (context == null) {
                context = view.getContext();
            }
            this.f0 = new UserPrefs(context, null);
        }
        this.X = this.f0.O;
        this.W.a(this.h0);
        UserPrefs userPrefs = this.f0;
        this.Y = a(view, R.id.btnPlayer1, userPrefs.s || userPrefs.W0);
        UserPrefs userPrefs2 = this.f0;
        this.Z = a(view, R.id.btnPlayer2, userPrefs2.t || userPrefs2.X0);
        UserPrefs userPrefs3 = this.f0;
        this.a0 = a(view, R.id.btnPlayer3, userPrefs3.u || userPrefs3.Y0);
        UserPrefs userPrefs4 = this.f0;
        this.b0 = a(view, R.id.btnPlayer4, userPrefs4.v || userPrefs4.Z0);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.checkBox);
        this.c0 = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        this.c0.setChecked(this.f0.r());
        r();
        this.Y.setOnLongClickListener(this);
        this.Z.setOnLongClickListener(this);
        this.a0.setOnLongClickListener(this);
        this.b0.setOnLongClickListener(this);
    }

    public final void a(Button button, int i) {
        if (button != null) {
            Context context = this.d0;
            if (context == null) {
                context = this.e0;
            }
            button.setText(context.getString(R.string.playerMapPreference_button, Integer.valueOf(i), this.W.a(context, i)));
        }
    }

    @Override // d.c.a.k0.b.a
    public void a(boolean z) {
        Object obj = this.d0;
        if (obj instanceof b) {
            ((b) obj).b(z, this.g0);
        }
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        this.h0 = c().contains(this.n) ? a(this.h0) : (String) obj;
        if (o()) {
            b(this.h0);
        }
    }

    public final void d(int i) {
        Context context = this.d0;
        if (context == null) {
            context = this.e0;
        }
        String string = context.getString(R.string.playerMapPreference_popupTitle, Integer.valueOf(i));
        String string2 = context.getString(R.string.playerMapPreference_popupMessage, Integer.valueOf(i), this.W.a(context, i));
        String string3 = context.getString(R.string.playerMapPreference_popupUnmap);
        Controller controller = this.i0;
        List<Integer> list = this.X;
        a aVar = new a(i);
        ArrayList arrayList = new ArrayList();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.ic_gamepad);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(q1.a(context, 40), q1.a(context, 40));
        layoutParams.setMargins(q1.a(context, 8), q1.a(context, 16), q1.a(context, 8), 0);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        EditText editText = new EditText(context);
        editText.setVisibility(4);
        editText.setHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, 0);
        layoutParams2.gravity = 17;
        editText.setLayoutParams(layoutParams2);
        linearLayout.addView(imageView);
        linearLayout.addView(editText);
        linearLayout.setFocusable(true);
        linearLayout.setFocusableInTouchMode(true);
        linearLayout.requestFocus();
        arrayList.add(new c(linearLayout, c.a.DEFAULT, list));
        arrayList.add(new d(linearLayout, controller));
        if (AppData.E) {
            arrayList.add(new d.c.a.l0.m.b(linearLayout));
        }
        h0 h0Var = new h0(arrayList, aVar);
        AlertDialog alertDialogCreate = o.a(context, string, string2, h0Var).setNeutralButton(string3, h0Var).setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null).setView(linearLayout).create();
        i0 i0Var = new i0(arrayList, aVar, alertDialogCreate);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d.c.a.l0.m.a) it.next()).a(i0Var);
        }
        alertDialogCreate.show();
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        d.c.a.r0.b bVar = new d.c.a.r0.b(super.l());
        bVar.f2595b = this.W.a();
        return bVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.f0 == null) {
            Context context = this.e0;
            if (context == null) {
                context = compoundButton.getContext();
            }
            this.f0 = new UserPrefs(context, null);
        }
        d.a.a.a.a.a(this.f0.x0, "playerMapReminder", z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        switch (view.getId()) {
            case R.id.btnPlayer1 /* 2131361909 */:
                i = 1;
                break;
            case R.id.btnPlayer2 /* 2131361910 */:
                i = 2;
                break;
            case R.id.btnPlayer3 /* 2131361911 */:
                i = 3;
                break;
            case R.id.btnPlayer4 /* 2131361912 */:
                i = 4;
                break;
            default:
                return;
        }
        d(i);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        f fVar;
        int i;
        switch (view.getId()) {
            case R.id.btnPlayer1 /* 2131361909 */:
                this.W.b(1);
                r();
                return true;
            case R.id.btnPlayer2 /* 2131361910 */:
                fVar = this.W;
                i = 2;
                break;
            case R.id.btnPlayer3 /* 2131361911 */:
                fVar = this.W;
                i = 3;
                break;
            case R.id.btnPlayer4 /* 2131361912 */:
                fVar = this.W;
                i = 4;
                break;
            default:
                return false;
        }
        fVar.b(i);
        r();
        return true;
    }

    public void q() {
        j.a aVar = this.f309c.k;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public final void r() {
        a(this.Y, 1);
        a(this.Z, 2);
        a(this.a0, 3);
        a(this.b0, 4);
    }
}
