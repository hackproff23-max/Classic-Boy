package com.portableandroid.classicboy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import c.r.j;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.k;
import d.c.a.k0.b;
import d.c.a.l0.m.d;
import d.c.a.o0.c;
import d.c.a.o0.e;
import d.c.a.s0.a;
import d.c.a.v0.g;
import d.c.a.v0.z;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmuMenuAdvancedActivity extends b implements SharedPreferences.OnSharedPreferenceChangeListener {
    public List<String> B;
    public a v;
    public c w;
    public PreferenceGroup z;
    public AppData x = null;
    public UserPrefs y = null;
    public Controller A = null;

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048 A[PHI: r0
      0x0048: PHI (r0v9 androidx.preference.Preference) = (r0v8 androidx.preference.Preference), (r0v11 androidx.preference.Preference) binds: [B:14:0x0046, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // d.c.a.k0.b
    public void b(String str) {
        Preference preferenceA;
        g.b();
        if (this.u.a("screenAdvanced") != null) {
            this.z = (PreferenceGroup) this.u.a("screenAdvanced");
            if (this.w.r()) {
                Preference preferenceA2 = this.u.a("categoryCoreCustom");
                if (AppData.J) {
                    preferenceA = this.u.a("N64_EmuProfileLow");
                    if ((preferenceA2 instanceof PreferenceGroup) && preferenceA != null) {
                        PreferenceGroup preferenceGroup = (PreferenceGroup) preferenceA2;
                        preferenceGroup.b(preferenceA);
                        preferenceGroup.h();
                    }
                } else {
                    preferenceA = this.u.a("N64_EmuProfile");
                    if ((preferenceA2 instanceof PreferenceGroup) && preferenceA != null) {
                        PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceA2;
                        preferenceGroup2.b(preferenceA);
                        preferenceGroup2.h();
                    }
                }
            } else {
                o.a(this, "screenAdvanced", "categoryCoreCustom");
            }
            this.B = e.a(this, this.x, this.y, this.z);
            PreferenceGroup preferenceGroup3 = (PreferenceGroup) this.u.a("categoryInputCustom");
            if (preferenceGroup3.q() == 0) {
                PreferenceGroup preferenceGroup4 = this.z;
                preferenceGroup4.b((Preference) preferenceGroup3);
                preferenceGroup4.h();
            }
            this.u.g0 = true;
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.v = a.a();
        this.w = c.s();
        getIntent().getBooleanExtra("isSettingHack", false);
        if (this.v.h) {
            Controller controller = Controller.getInstance(this);
            this.A = controller;
            o.a(controller, (Context) this);
            new d(null, this.A);
        }
        AppData appData = new AppData(this);
        this.x = appData;
        this.y = new UserPrefs(this, appData);
        setTitle(this.y.b(this.w.h()) + RuntimeHttpUtils.SPACE + getString(R.string.screenAdvanced_title));
        a((String) null, R.xml.preferences_emu_advanced);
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
        Controller controller = this.A;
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
                    o.a(this, getString(R.string.confirm_title), getString(R.string.actionResetModulePrefs_popupMessage, new Object[]{getString(R.string.screenAdvanced_title)}), new k(this));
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
        j.a(this).unregisterOnSharedPreferenceChangeListener(this);
        Controller controller = this.A;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        j.a(this).registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.A;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        g.b();
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
        g.a();
    }
}
