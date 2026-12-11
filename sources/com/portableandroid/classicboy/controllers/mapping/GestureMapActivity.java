package com.portableandroid.classicboy.controllers.mapping;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.k0.b;
import d.c.a.l0.l;
import d.c.a.l0.m.d;
import d.c.a.l0.n.e;
import d.c.a.l0.n.h;
import d.c.a.l0.n.j;
import d.c.a.o0.c;
import d.c.a.v0.g;
import d.c.a.v0.m0;
import d.c.a.v0.n0;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class GestureMapActivity extends b implements Preference.e, SharedPreferences.OnSharedPreferenceChangeListener {
    public static final SparseArray<String> J;
    public int C;
    public j E;
    public h[] F;
    public Preference G;
    public SparseArray<String> v;
    public SparseArray<Drawable> w;
    public HashMap<String, Integer> x;
    public d.c.a.s0.a y;
    public c z;
    public AppData A = null;
    public UserPrefs B = null;
    public final e D = new e();
    public int H = -1;
    public Controller I = null;

    public class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1809c;

        public a(SwitchCompat switchCompat, String str) {
            this.f1808b = switchCompat;
            this.f1809c = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1808b.isChecked();
            g.b();
            GestureMapActivity.this.B.b(this.f1809c, this.f1808b.isChecked());
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        J = sparseArray;
        sparseArray.put(4, "inputFunStart");
        J.put(5, "inputFunSelect");
        J.put(6, "inputButtonCtrl1");
        J.put(7, "inputButtonCtrl2");
        J.put(8, "inputButtonCtrl3");
        J.put(9, "inputButtonCtrl4");
        J.put(10, "inputButtonCtrl5");
        J.put(11, "inputButtonCtrl6");
        J.put(12, "inputShoulderL1");
        J.put(13, "inputShoulderR1");
        J.put(14, "inputShoulderL2");
        J.put(15, "inputShoulderR2");
    }

    public static /* synthetic */ void a(GestureMapActivity gestureMapActivity) {
        for (String str : gestureMapActivity.x.keySet()) {
            Preference preferenceA = gestureMapActivity.a(str);
            if (preferenceA != null) {
                String strA = gestureMapActivity.D.a(gestureMapActivity, gestureMapActivity.x.get(str).intValue());
                if (TextUtils.isEmpty(strA)) {
                    strA = gestureMapActivity.getString(R.string.input_unmapping);
                }
                preferenceA.a((CharSequence) strA);
            }
        }
    }

    public final String a(String str, String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return null;
        }
        for (int i = 0; i < strArr2.length; i++) {
            if (strArr2[i].equals(str)) {
                return strArr[i];
            }
        }
        return null;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // d.c.a.k0.b
    public void b(String str) {
        g.b();
        if (this.u.a("screenGestureMap") == null) {
            return;
        }
        this.x = new HashMap<>();
        Preference preferenceA = this.u.a("categoryGestureMapping");
        if ((preferenceA instanceof PreferenceGroup) && preferenceA != null) {
            PreferenceGroup preferenceGroup = (PreferenceGroup) preferenceA;
            preferenceGroup.s();
            preferenceGroup.T = true;
            for (int i = 0; i < this.w.size(); i++) {
                int iKeyAt = this.w.keyAt(i);
                String str2 = this.v.get(iKeyAt);
                String str3 = this.B.R0 + "_gesture_" + J.get(iKeyAt);
                Drawable bitmapDrawable = this.w.get(iKeyAt);
                if (bitmapDrawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) bitmapDrawable).getBitmap();
                    int iA = q1.a(this, 30);
                    bitmapDrawable = new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(bitmap, iA, iA, true));
                }
                this.x.put(str3, Integer.valueOf(iKeyAt));
                String strA = this.D.a(this, iKeyAt);
                if (TextUtils.isEmpty(strA)) {
                    strA = getString(R.string.input_unmapping);
                }
                Preference preference = new Preference(this);
                preference.c(str3);
                if (AppData.D) {
                    preference.a(bitmapDrawable);
                }
                preference.b((CharSequence) str2);
                preference.a((CharSequence) strA);
                preference.f(true);
                preferenceGroup.a(preference);
                Preference preferenceA2 = this.u.a(str3);
                if (preferenceA2 != null) {
                    preferenceA2.g = this;
                }
            }
        }
        Preference preferenceA3 = this.u.a("categoryGestureSettings");
        if (!(preferenceA3 instanceof PreferenceGroup) || preferenceA3 == null) {
            return;
        }
        this.G = ((PreferenceGroup) preferenceA3).c((CharSequence) "gestureLayout");
        String strA2 = a(this.B.g1, getResources().getStringArray(R.array.gestureLayout_entries), getResources().getStringArray(R.array.gestureLayout_values));
        if (strA2 != null) {
            this.G.a((CharSequence) strA2);
        } else {
            this.G.a((CharSequence) this.B.g1);
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        int i;
        String str = preference.n;
        CharSequence charSequence = preference.j;
        if (charSequence != null) {
            int iIntValue = this.x.get(str).intValue();
            String string = getString(R.string.promptGestureInput);
            String string2 = getString(R.string.inputMapActivity_popupUnmap);
            this.H = -1;
            d.c.a.l0.n.c cVar = new d.c.a.l0.n.c(this, iIntValue);
            FrameLayout frameLayout = new FrameLayout(this);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.ic_prompt_gestures);
            imageView.setMinimumHeight(q1.a(this, 80));
            Point pointB = AppData.b((Context) this, false);
            pointB.toString();
            g.b();
            if (pointB.y < 600) {
                i = 4;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, q1.a(this, 80));
                layoutParams.setMargins(0, 0, 0, 0);
                imageView.setLayoutParams(layoutParams);
            } else {
                i = 16;
            }
            imageView.setPadding(q1.a(this, i), q1.a(this, i), q1.a(this, i), q1.a(this, 0));
            frameLayout.addView(imageView);
            frameLayout.setFocusable(true);
            frameLayout.setFocusableInTouchMode(true);
            frameLayout.requestFocus();
            m0 m0Var = new m0(cVar);
            AlertDialog alertDialogCreate = o.a(this, charSequence, string, m0Var).setNeutralButton(string2, m0Var).setView(frameLayout).create();
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (AppData.F) {
                defaultDisplay.getSize(point);
            } else {
                point.x = defaultDisplay.getWidth();
                point.y = defaultDisplay.getHeight();
            }
            d.c.a.l0.n.b bVar = new d.c.a.l0.n.b(this, null, new Rect(0, 0, point.x, point.y), null, false, false, true);
            new l(null, bVar, frameLayout, new n0(bVar, this, string, alertDialogCreate, cVar), false, null, 0, false, null, true, "8ways");
            alertDialogCreate.show();
        }
        return true;
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.y = d.c.a.s0.a.a();
        this.z = c.s();
        if (this.y.h) {
            Controller controller = Controller.getInstance(this);
            this.I = controller;
            o.a(controller, (Context) this);
            new d(null, this.I);
        }
        AppData appData = new AppData(this);
        this.A = appData;
        UserPrefs userPrefs = new UserPrefs(this, appData);
        this.B = userPrefs;
        this.C = 0;
        this.D.a(userPrefs.f(this.z.k));
        String[] stringArray = getResources().getStringArray(R.array.inputMenuActivity_entries);
        String[] stringArray2 = getResources().getStringArray(R.array.inputMenuActivity_values);
        this.v = new SparseArray<>();
        for (int i = 0; i < stringArray2.length; i++) {
            this.v.put(Integer.parseInt(stringArray2[i]), stringArray[i]);
        }
        Resources resources = getResources();
        UserPrefs userPrefs2 = this.B;
        this.E = new j(resources, userPrefs2.o, userPrefs2.j, 1, true);
        this.E.a(this.B.q(), this.A.w, (String) null, this.B.A());
        this.F = this.E.b(1.0f);
        this.w = new SparseArray<>();
        int i2 = 0;
        while (true) {
            h[] hVarArr = this.F;
            if (i2 >= hVarArr.length) {
                setTitle(this.B.b(this.z.h()) + RuntimeHttpUtils.SPACE + ((Object) getResources().getString(R.string.inputMapActivity_title, Integer.valueOf(this.C))));
                UserPrefs userPrefs3 = this.B;
                d.a.a.a.a.a(userPrefs3.x0, "gestureDpadEnabled", userPrefs3.c1);
                UserPrefs userPrefs4 = this.B;
                d.a.a.a.a.a(userPrefs4.x0, "gestureHideButtonEnabled", userPrefs4.d1);
                UserPrefs userPrefs5 = this.B;
                d.a.a.a.a.a(userPrefs5.x0, "gestureHideBorderEnabled", userPrefs5.e1);
                UserPrefs userPrefs6 = this.B;
                d.a.a.a.a.a(userPrefs6.x0, "gestureAreaSwapEnabled", userPrefs6.f1);
                UserPrefs userPrefs7 = this.B;
                userPrefs7.x0.edit().putString("gestureLayout", userPrefs7.g1).apply();
                c.r.j.a(this);
                a((String) null, R.xml.preferences_emu_gestures_map);
                return;
            }
            if (hVarArr[i2] != null && i2 != 20) {
                this.w.put(i2, hVarArr[i2].f2448b.f2721b);
            }
            i2++;
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.gesture_map_activity, menu);
        if (this.y.f2598c) {
            String str = this.B.R0 + "_GesturesCustomEnabled";
            g.b();
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            switchCompat.setChecked(this.B.a(str, true));
            switchCompat.setOnCheckedChangeListener(new a(switchCompat, str));
        } else {
            g.b();
            menu.removeItem(R.id.toggleSwitch);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.I;
        if (controller != null) {
            controller.exit();
        }
        j jVar = this.E;
        if (jVar != null) {
            jVar.a();
        }
        super.onDestroy();
    }

    @Override // d.c.a.k0.b, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.menuItem_gestureCalibration /* 2131362329 */:
                Intent intent = new Intent(this, (Class<?>) GestureSettingsActivity.class);
                intent.putExtra("launcher", "core");
                startActivity(intent);
                return true;
            case R.id.menuItem_gestureDefault /* 2131362330 */:
                String strD = this.B.d(this.z.k);
                o.a(this, getString(R.string.confirm_title), TextUtils.isEmpty(strD) ? getString(R.string.confirmUnmapAll_message, new Object[]{getTitle()}) : getString(R.string.confirmLoadProfile_message, new Object[]{menuItem.getTitle(), getTitle()}), new d.c.a.l0.n.d(this, strD));
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.I;
        if (controller != null) {
            controller.onPause();
        }
        c.r.j.a(this).unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.I;
        if (controller != null) {
            controller.onResume();
        }
        c.r.j.a(this).registerOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        boolean zA = this.B.a("gestureDpadEnabled", true);
        boolean zA2 = this.B.a("gestureHideButtonEnabled", true);
        boolean zA3 = this.B.a("gestureHideBorderEnabled", false);
        boolean zA4 = this.B.a("gestureAreaSwapEnabled", false);
        String strB = this.B.b("gestureLayout", "half_bottom");
        this.B.b(this.B.R0 + "_GestureDpadEnabled", zA);
        this.B.b(this.B.R0 + "_GestureHideButtonEnabled", zA2);
        this.B.b(this.B.R0 + "_GestureHideBorderEnabled", zA3);
        this.B.b(this.B.R0 + "_GestureAreaSwapEnabled", zA4);
        this.B.c(this.B.R0 + "_GestureLayout", strB);
        this.B = new UserPrefs(this, this.A);
        if (this.G != null) {
            String strA = a(this.B.g1, getResources().getStringArray(R.array.gestureLayout_entries), getResources().getStringArray(R.array.gestureLayout_values));
            if (strA != null) {
                this.G.a((CharSequence) strA);
            } else {
                this.G.a((CharSequence) this.B.g1);
            }
        }
    }
}
