package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.preference.Preference;
import c.r.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.k0.b;
import d.c.a.l0.m.d;
import d.c.a.v0.g;
import d.c.a.v0.z;

/* JADX INFO: loaded from: classes.dex */
public class SettingsInputTpActivity extends b implements Preference.e, SharedPreferences.OnSharedPreferenceChangeListener {
    public d.c.a.s0.a v;
    public AppData w = null;
    public UserPrefs x = null;
    public Controller y = null;

    public class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1778b;

        public a(SwitchCompat switchCompat) {
            this.f1778b = switchCompat;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1778b.isChecked();
            g.b();
            UserPrefs userPrefs = SettingsInputTpActivity.this.x;
            d.a.a.a.a.a(userPrefs.x0, "touchscreenEnabled", this.f1778b.isChecked());
        }
    }

    @TargetApi(9)
    public final void a(UserPrefs userPrefs) {
        o.a(this, "touchscreenAutoHoldables", userPrefs.f1849c && userPrefs.h != 0);
        Preference preferenceA = this.u.a("screenTouchscreen");
        if (preferenceA != null) {
            preferenceA.e(userPrefs.f1849c);
        }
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
        if (this.u.a("screenTouchscreen") == null || this.w.i) {
            return;
        }
        o.a(this, "categoryTouchscreenBehavior", "touchscreenFeedback");
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        if (!preference.n.equals("actionDeviceInfo")) {
            return true;
        }
        String string = getString(R.string.actionDeviceInfo_title);
        new AlertDialog.Builder(this).setTitle(string).setMessage(o.c()).create().show();
        return true;
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.v = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.y = controller;
            o.a(controller, (Context) this);
            new d(null, this.y);
        }
        setTitle(R.string.screenTouchscreen_title);
        AppData appData = new AppData(this);
        this.w = appData;
        this.x = new UserPrefs(this, appData);
        SharedPreferences sharedPreferencesA = j.a(this);
        if (!this.w.i) {
            d.a.a.a.a.a(sharedPreferencesA, "touchscreenFeedback", false);
        }
        a((String) null, R.xml.preferences_settings_input_tp);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_input_tp, menu);
        boolean z = this.v.f2598c;
        g.b();
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            switchCompat.setChecked(this.x.f1849c);
            switchCompat.setOnCheckedChangeListener(new a(switchCompat));
        } else {
            menu.removeItem(R.id.toggleSwitch);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.y;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.y;
        if (controller != null) {
            controller.onPause();
        }
        j.a(this).unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        SharedPreferences sharedPreferencesA = j.a(this);
        a(this.x);
        sharedPreferencesA.registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.y;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str.equals("navigationMode")) {
            finish();
            startActivity(getIntent());
        } else {
            UserPrefs userPrefs = new UserPrefs(this, this.w);
            this.x = userPrefs;
            a(userPrefs);
        }
    }
}
