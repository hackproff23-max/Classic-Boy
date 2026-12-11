package com.portableandroid.classicboy;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.controllers.InputMapActivity;
import com.portableandroid.classicboy.controllers.mapping.GestureMapActivity;
import com.portableandroid.classicboy.controllers.mapping.SensorSettingsActivity;
import com.portableandroid.classicboy.controllers.mapping.TouchMapActivity;
import com.portableandroid.classicboy.preference.CompatibleListPreference;
import com.portableandroid.classicboy.preference.PlayerMapPreference;
import com.portableandroid.classicboy.preference.TogglePreference;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.k0.b;
import d.c.a.k0.c;
import d.c.a.l;
import d.c.a.l0.m.d;
import d.c.a.l0.n.h;
import d.c.a.l0.n.j;
import d.c.a.v0.a0;
import d.c.a.v0.g;
import d.c.a.v0.m1;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmuMenuControllerActivity extends b implements Preference.e, SharedPreferences.OnSharedPreferenceChangeListener, PlayerMapPreference.b, d.c.a.n0.b.c, c.e {
    public PreferenceGroup A;
    public PreferenceGroup B;
    public PreferenceGroup C;
    public PlayerMapPreference D;
    public CompatibleListPreference F;
    public CompatibleListPreference G;
    public Preference H;
    public boolean I;
    public boolean J;
    public d.c.a.s0.a v;
    public d.c.a.o0.c w;
    public PreferenceGroup z;
    public AppData x = null;
    public UserPrefs y = null;
    public Controller E = null;

    public class a extends AsyncTask<Void, String, List<CharSequence>> {
        public ProgressDialog a = null;

        public a() {
        }

        @Override // android.os.AsyncTask
        public List<CharSequence> doInBackground(Void[] voidArr) {
            return EmuMenuControllerActivity.a(EmuMenuControllerActivity.this);
        }

        @Override // android.os.AsyncTask
        public void onCancelled(List<CharSequence> list) {
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<CharSequence> list) {
            List<CharSequence> list2 = list;
            q1.c(EmuMenuControllerActivity.this);
            ProgressDialog progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            String string = EmuMenuControllerActivity.this.getString(R.string.touchButtonsSelection_title);
            CharSequence[] charSequenceArr = (CharSequence[]) list2.toArray(new CharSequence[0]);
            String strM = EmuMenuControllerActivity.this.y.m();
            boolean zIsEmpty = TextUtils.isEmpty(strM);
            int size = list2.size();
            d.c.a.n0.b.a(2, string, charSequenceArr, !zIsEmpty ? m1.a(strM, "~", size) : new boolean[size]).a(EmuMenuControllerActivity.this.f(), "TAG_MULTI_SELECT_LIST_FRAGMENT");
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            q1.b(EmuMenuControllerActivity.this);
            if (AppData.f()) {
                ProgressDialog progressDialogShow = ProgressDialog.show(EmuMenuControllerActivity.this, "", "... ...", true, false);
                this.a = progressDialogShow;
                progressDialogShow.setCanceledOnTouchOutside(false);
            }
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
        }
    }

    public static /* synthetic */ List a(EmuMenuControllerActivity emuMenuControllerActivity) {
        boolean z;
        String[] stringArray = emuMenuControllerActivity.getResources().getStringArray(R.array.inputMenuActivity_entries);
        String[] stringArray2 = emuMenuControllerActivity.getResources().getStringArray(R.array.inputMenuActivity_values);
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < stringArray2.length; i++) {
            sparseArray.put(Integer.parseInt(stringArray2[i]), stringArray[i]);
        }
        UserPrefs userPrefs = emuMenuControllerActivity.y;
        j jVar = new j(emuMenuControllerActivity.getResources(), userPrefs.f1849c ? userPrefs.o : userPrefs.J, emuMenuControllerActivity.y.j, 1, true);
        jVar.a(emuMenuControllerActivity.y.q(), emuMenuControllerActivity.x.w, (String) null, emuMenuControllerActivity.y.A());
        h[] hVarArrB = jVar.b(1.0f);
        ArrayList arrayList = new ArrayList();
        int dimensionPixelSize = emuMenuControllerActivity.getResources().getDimensionPixelSize(R.dimen.dialog_item_icon_size);
        int length = hVarArrB.length;
        int[] iArr = new int[length];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i2 >= hVarArrB.length) {
                break;
            }
            if (hVarArrB[i2] != null) {
                Drawable colorDrawable = hVarArrB[i2].f2448b.f2721b;
                if (colorDrawable == null) {
                    colorDrawable = new ColorDrawable(0);
                }
                colorDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                ImageSpan imageSpan = new ImageSpan(colorDrawable);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d.a.a.a.a.b("       ", i2 != 20 ? (String) sparseArray.get(i2) : emuMenuControllerActivity.getString(R.string.onScreenMenu_title)));
                spannableStringBuilder.setSpan(imageSpan, 1, 2, 0);
                arrayList.add(spannableStringBuilder);
                iArr[i3] = i2;
                i3++;
            }
            i2++;
        }
        UserPrefs userPrefs2 = emuMenuControllerActivity.y;
        String strA = d.a.a.a.a.a(new StringBuilder(), userPrefs2.R0, "_TouchscreenButtonsIndexes");
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (z) {
                sb.append(i5);
                z = false;
            } else {
                sb.append("~");
                sb.append(i5);
            }
        }
        d.a.a.a.a.a(userPrefs2.x0, strA, sb.toString());
        return arrayList;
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

    @Override // d.c.a.k0.c.e
    public void a(int i, int i2, KeyEvent keyEvent) {
        int i3;
        PreferenceGroup preferenceGroup;
        g.b();
        if ((i2 == 21 || i2 == 22) && i > 0 && this.z != null) {
            int iQ = this.A.q();
            int iQ2 = this.B.q();
            if (i <= iQ) {
                i3 = i - 1;
                preferenceGroup = this.A;
            } else if (i <= iQ + iQ2 + 1) {
                i3 = (i - iQ) - 2;
                preferenceGroup = this.B;
            } else {
                i3 = ((i - iQ) - iQ2) - 3;
                preferenceGroup = this.C;
            }
            if (i3 < preferenceGroup.q()) {
                if (i3 < 0) {
                    i3 = 0;
                }
                Preference preferenceD = preferenceGroup.d(i3);
                if (preferenceD instanceof TogglePreference) {
                    ((TogglePreference) preferenceD).d(i2);
                }
            }
        }
    }

    @Override // d.c.a.n0.b.c
    public void a(int i, boolean[] zArr, int i2) {
        if (i == 2 && i2 == -1) {
            g.b();
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            for (int i3 = 0; i3 < zArr.length; i3++) {
                if (zArr[i3]) {
                    if (z) {
                        sb.append(i3);
                        z = false;
                    } else {
                        sb.append("~");
                        sb.append(i3);
                    }
                }
            }
            String string = sb.toString();
            UserPrefs userPrefs = this.y;
            userPrefs.x0.edit().putString(d.a.a.a.a.a(new StringBuilder(), userPrefs.R0, "_TouchscreenCustomButtonsSel"), string).apply();
            k();
        }
    }

    public final boolean a(PreferenceGroup preferenceGroup, int i, String str, boolean z, boolean z2) {
        TogglePreference togglePreference = (TogglePreference) preferenceGroup.S.get(i);
        if (togglePreference == null) {
            return false;
        }
        String strA = d.a.a.a.a.a(new StringBuilder(), this.y.R0, str);
        boolean zA = this.y.a(strA, z);
        g.b();
        togglePreference.c(strA);
        togglePreference.h(zA);
        if (z2) {
            return true;
        }
        togglePreference.e(false);
        return true;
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
        this.z = (PreferenceGroup) this.u.a("screenControllers");
        this.A = (PreferenceGroup) this.u.a("categoryTouchController");
        this.B = (PreferenceGroup) this.u.a("categoryAssistController");
        this.C = (PreferenceGroup) this.u.a("categoryGamepadController");
        if (this.z != null) {
            PreferenceGroup preferenceGroup = this.A;
            this.F = (CompatibleListPreference) preferenceGroup.d(1);
            this.F.c(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_TouchscreenCustomDirModeNew"));
            this.F.e(this.y.T0);
            String strA = a(this.y.T0, getResources().getStringArray(R.array.touchscreenDpad_entries), getResources().getStringArray(R.array.touchscreenDpad_values));
            if (strA != null) {
                this.F.a((CharSequence) strA);
            } else {
                this.F.a((CharSequence) this.y.T0);
            }
            if (!this.y.f1849c) {
                this.F.e(false);
            }
            this.G = (CompatibleListPreference) preferenceGroup.d(2);
            this.G.c(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_TouchscreenCustomDirWays"));
            this.G.e(this.y.V0);
            String strA2 = a(this.y.V0, getResources().getStringArray(R.array.touchscreenDpadWays_entries), getResources().getStringArray(R.array.touchscreenDpadWays_values));
            if (strA2 != null) {
                this.G.a((CharSequence) strA2);
            } else {
                this.G.a((CharSequence) this.y.V0);
            }
            if (!this.y.f1849c) {
                this.G.e(false);
            }
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preferenceGroup.d(3);
            checkBoxPreference.c(this.y.R0 + "_AnalogDpadOctagonConstraints");
            checkBoxPreference.g(this.y.v());
            a(this.A, 0, "_TouchscreenCustomEnabled", false, this.y.f1849c);
            PreferenceGroup preferenceGroup2 = this.B;
            UserPrefs userPrefs = this.y;
            a(preferenceGroup2, 0, "_GesturesCustomEnabled", true, userPrefs.f1849c && userPrefs.a1 && !this.w.q());
            a(this.B, 1, "_SensorInputEnabled", true, this.y.f1849c && !this.w.q());
            Preference preferenceA = this.u.a("touchscreenButtonsSel");
            this.H = preferenceA;
            if (preferenceA != null) {
                k();
            }
            a(this.C, 0, "_InputMapCustomEnabled1", true, true);
            a(this.C, 1, "_InputMapCustomEnabled2", false, true);
            a(this.C, 2, "_InputMapCustomEnabled3", false, true);
            a(this.C, 3, "_InputMapCustomEnabled4", false, true);
            if (!this.y.f1849c) {
                o.a(this, "screenControllers", this.y.R0 + "_TouchscreenCustomEnabled");
                o.a(this, "screenControllers", this.y.R0 + "_GesturesCustomEnabled");
                o.a(this, "screenControllers", this.y.R0 + "_SensorInputEnabled");
                o.a(this, "screenControllers", this.y.R0 + "_TouchscreenCustomDirModeNew");
                o.a(this, "screenControllers", this.y.R0 + "_TouchscreenCustomDirWays");
            }
            PlayerMapPreference playerMapPreference = (PlayerMapPreference) this.u.a("playerControllerMap");
            this.D = playerMapPreference;
            if (playerMapPreference != null) {
                playerMapPreference.a(this, this.y);
                this.D.e(!this.y.I.f2447b);
                PlayerMapPreference playerMapPreference2 = this.D;
                playerMapPreference2.i0 = this.E;
                String strA3 = playerMapPreference2.a("");
                playerMapPreference2.h0 = strA3;
                playerMapPreference2.W.a(strA3);
                playerMapPreference2.r();
            }
            Preference preferenceA2 = this.u.a("touchscreenButtonsSel");
            if (preferenceA2 != null) {
                preferenceA2.g = this;
            }
            Preference preferenceA3 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_SensorInputEnabled"));
            if (preferenceA3 != null) {
                preferenceA3.g = this;
            }
            Preference preferenceA4 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_TouchscreenCustomEnabled"));
            if (preferenceA4 != null) {
                preferenceA4.g = this;
            }
            Preference preferenceA5 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_GesturesCustomEnabled"));
            if (preferenceA5 != null) {
                preferenceA5.g = this;
            }
            Preference preferenceA6 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_InputMapCustomEnabled1"));
            if (preferenceA6 != null) {
                preferenceA6.g = this;
            }
            Preference preferenceA7 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_InputMapCustomEnabled2"));
            if (preferenceA7 != null) {
                preferenceA7.g = this;
            }
            Preference preferenceA8 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_InputMapCustomEnabled3"));
            if (preferenceA8 != null) {
                preferenceA8.g = this;
            }
            Preference preferenceA9 = this.u.a(d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_InputMapCustomEnabled4"));
            if (preferenceA9 != null) {
                preferenceA9.g = this;
            }
        }
    }

    @Override // com.portableandroid.classicboy.preference.PlayerMapPreference.b
    public void b(boolean z, int i) {
        g.b();
        if (z && i == 1) {
            super.onBackPressed();
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        String str = preference.n;
        g.b();
        if (str.equals("touchscreenButtonsSel")) {
            new a().execute(new Void[0]);
            return true;
        }
        if (str.endsWith("_SensorInputEnabled")) {
            Intent intent = new Intent(this, (Class<?>) SensorSettingsActivity.class);
            intent.putExtra("EXTRA_PLAYER", this.y.P0);
            startActivity(intent);
            return true;
        }
        if (str.endsWith("_TouchscreenCustomEnabled")) {
            Intent intent2 = new Intent(this, (Class<?>) TouchMapActivity.class);
            intent2.putExtra("EXTRA_PLAYER", this.y.P0);
            startActivityForResult(intent2, 1);
            return true;
        }
        if (str.endsWith("_GesturesCustomEnabled")) {
            startActivity(new Intent(this, (Class<?>) GestureMapActivity.class));
            return true;
        }
        if (str.endsWith("_InputMapCustomEnabled1")) {
            Intent intent3 = new Intent(this, (Class<?>) InputMapActivity.class);
            intent3.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", 1);
            startActivity(intent3);
            return true;
        }
        if (str.endsWith("_InputMapCustomEnabled2")) {
            Intent intent4 = new Intent(this, (Class<?>) InputMapActivity.class);
            intent4.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", 2);
            startActivity(intent4);
            return true;
        }
        if (str.endsWith("_InputMapCustomEnabled3")) {
            Intent intent5 = new Intent(this, (Class<?>) InputMapActivity.class);
            intent5.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", 3);
            startActivity(intent5);
            return true;
        }
        if (!str.endsWith("_InputMapCustomEnabled4")) {
            return false;
        }
        Intent intent6 = new Intent(this, (Class<?>) InputMapActivity.class);
        intent6.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", 4);
        startActivity(intent6);
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final void k() {
        int i;
        ArrayList arrayList = new ArrayList();
        String strM = this.y.m();
        int[] iArrE = this.y.e();
        if (!TextUtils.isEmpty(strM) && iArrE != null) {
            boolean[] zArrA = m1.a(strM, "~", iArrE.length);
            String[] stringArray = getResources().getStringArray(R.array.inputMenuActivity_entries);
            for (int i2 = 0; i2 < zArrA.length; i2++) {
                if (zArrA[i2] && (i = iArrE[i2]) < stringArray.length) {
                    arrayList.add(i != 20 ? stringArray[i] : getString(R.string.onScreenMenu_title));
                }
            }
        }
        if (arrayList.isEmpty()) {
            this.H.a((CharSequence) getString(R.string.touchButtonsSelection_summary));
        } else {
            this.H.a((CharSequence) TextUtils.join(RuntimeHttpUtils.COMMA, arrayList));
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        g.b();
        if (i == 1 && i2 == -1) {
            a0.a(this, getString(R.string.toast_savingFile, new Object[]{getString(R.string.touchscreenCustomFile)}));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        g.a();
        if (this.I) {
            UserPrefs userPrefs = this.y;
            if ((!userPrefs.I.f2447b) && userPrefs.r() && this.y.z() && this.J) {
                PlayerMapPreference playerMapPreference = (PlayerMapPreference) this.u.a("playerControllerMap");
                playerMapPreference.a(this, this.y);
                playerMapPreference.g0 = 1;
                playerMapPreference.q();
                return;
            }
        }
        this.f.a();
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.v = d.c.a.s0.a.a();
        this.w = d.c.a.o0.c.s();
        this.I = getIntent().getBooleanExtra("isSettingHack", false);
        if (this.v.h) {
            Controller controller = Controller.getInstance(this);
            this.E = controller;
            o.a(controller, (Context) this);
            new d(null, this.E);
        }
        AppData appData = new AppData(this);
        this.x = appData;
        this.y = new UserPrefs(this, appData);
        if (bundle != null) {
            this.J = bundle.getBoolean("BUNDLE_KEY_PLAYER_CHANGED");
        }
        setTitle(this.y.b(this.w.h()) + RuntimeHttpUtils.SPACE + getString(R.string.screenInput_title));
        a((String) null, R.xml.preferences_emu_controllers);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater;
        int i;
        if (this.w.n) {
            menuInflater = getMenuInflater();
            i = R.menu.menu_main;
        } else {
            menuInflater = getMenuInflater();
            i = R.menu.menu_settings;
        }
        menuInflater.inflate(i, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        g.a();
        Controller controller = this.E;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // d.c.a.k0.b, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        try {
            switch (menuItem.getItemId()) {
                case R.id.menuItem_browser /* 2131362316 */:
                    startActivity(new Intent(this, (Class<?>) BrowserActivity.class));
                    return true;
                case R.id.menuItem_help /* 2131362331 */:
                    o.a(this, this.x, this.y);
                    return true;
                case R.id.menuItem_reset /* 2131362357 */:
                    o.a(this, getString(R.string.confirm_title), getString(R.string.actionResetModulePrefs_popupMessage, new Object[]{getString(R.string.screenInput_title)}), new l(this));
                    return true;
                case R.id.menuItem_settings /* 2131362362 */:
                    startActivityForResult(new Intent(this, (Class<?>) SettingsActivity.class), 1);
                    return true;
                default:
                    return super.onOptionsItemSelected(menuItem);
            }
        } catch (NumberFormatException unused) {
            Log.d(EmuFunctionJni.LOG_TAG, "Buy this APP ...");
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
        c.r.j.a(this).unregisterOnSharedPreferenceChangeListener(this);
        Controller controller = this.E;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        c.r.j.a(this).registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.E;
        if (controller != null) {
            controller.onResume();
        }
        g.a();
        String strA = d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_GesturesCustomEnabled");
        TogglePreference togglePreference = (TogglePreference) a(strA);
        if (togglePreference != null) {
            togglePreference.g(this.y.a(strA, true));
        }
        String strA2 = d.a.a.a.a.a(new StringBuilder(), this.y.R0, "_SensorInputEnabled");
        TogglePreference togglePreference2 = (TogglePreference) a(strA2);
        if (togglePreference2 != null) {
            togglePreference2.g(this.y.a(strA2, true));
        }
        for (int i = 0; i < 4; i++) {
            String str = this.y.R0 + "_InputMapCustomEnabled" + i;
            TogglePreference togglePreference3 = (TogglePreference) a(str);
            if (togglePreference3 != null) {
                togglePreference3.g(this.y.a(str, true));
            }
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("BUNDLE_KEY_PLAYER_CHANGED", this.J);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        String strA;
        CompatibleListPreference compatibleListPreference;
        String str2;
        CompatibleListPreference compatibleListPreference2;
        g.b();
        if (str.startsWith(this.w.f())) {
            if (str.endsWith("_TouchscreenCustomDirModeNew")) {
                this.y = new UserPrefs(this, this.x);
                if (this.z == null || this.F == null) {
                    return;
                }
                strA = a(this.y.T0, getResources().getStringArray(R.array.touchscreenDpad_entries), getResources().getStringArray(R.array.touchscreenDpad_values));
                if (strA != null) {
                    compatibleListPreference2 = this.F;
                    compatibleListPreference2.a((CharSequence) strA);
                    return;
                } else {
                    compatibleListPreference = this.F;
                    str2 = this.y.T0;
                    compatibleListPreference.a((CharSequence) str2);
                    return;
                }
            }
            if (str.endsWith("_TouchscreenCustomDirWays")) {
                this.y = new UserPrefs(this, this.x);
                if (this.z == null || this.G == null) {
                    return;
                }
                strA = a(this.y.V0, getResources().getStringArray(R.array.touchscreenDpadWays_entries), getResources().getStringArray(R.array.touchscreenDpadWays_values));
                if (strA != null) {
                    compatibleListPreference2 = this.G;
                    compatibleListPreference2.a((CharSequence) strA);
                    return;
                } else {
                    compatibleListPreference = this.G;
                    str2 = this.y.V0;
                    compatibleListPreference.a((CharSequence) str2);
                    return;
                }
            }
            if (str.substring(0, str.length() - 1).endsWith("_InputMapCustomEnabled")) {
                this.y = new UserPrefs(this, this.x);
                this.J = true;
                int iIntValue = Integer.valueOf(str.substring(str.length() - 1)).intValue();
                boolean z = sharedPreferences.getBoolean(str, false);
                this.y.I.b();
                if (z && !this.y.I.a(iIntValue)) {
                    a0.a(this, getString(R.string.toast_playerControllerNotBind, new Object[]{Integer.valueOf(iIntValue)}));
                }
                PlayerMapPreference playerMapPreference = this.D;
                if (playerMapPreference != null) {
                    playerMapPreference.a(this, this.y);
                    this.D.e(!this.y.I.f2447b);
                }
            }
        }
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
        g.a();
    }
}
