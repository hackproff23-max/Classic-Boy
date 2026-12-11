package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import c.r.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.controllers.mapping.GestureSettingsActivity;
import com.portableandroid.classicboy.controllers.mapping.SensorSettingsActivity;
import com.portableandroid.classicboy.preference.TogglePreference;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.k0.b;
import d.c.a.k0.c;
import d.c.a.l0.m.d;
import d.c.a.s0.a;
import d.c.a.v0.g;
import d.c.a.v0.z;

/* JADX INFO: loaded from: classes.dex */
public class SettingsInputActivity extends b implements Preference.e, SharedPreferences.OnSharedPreferenceChangeListener, c.e {
    public PreferenceGroup A;
    public a v;
    public AppData w = null;
    public UserPrefs x = null;
    public Controller y = null;
    public PreferenceGroup z;

    @Override // d.c.a.k0.c.e
    public void a(int i, int i2, KeyEvent keyEvent) {
        g.b();
        if (i > 0) {
            int iQ = 0;
            PreferenceGroup preferenceGroup = this.z;
            if (preferenceGroup != null && i < (iQ = preferenceGroup.q() + 1)) {
                Preference preferenceD = this.z.d(i - 1);
                if (preferenceD instanceof TogglePreference) {
                    ((TogglePreference) preferenceD).d(i2);
                    return;
                }
                return;
            }
            PreferenceGroup preferenceGroup2 = this.A;
            if (preferenceGroup2 != null) {
                int iQ2 = preferenceGroup2.q() + 1;
                if (i <= iQ || i >= iQ2 + iQ) {
                    return;
                }
                Preference preferenceD2 = this.A.d((i - iQ) - 1);
                if (preferenceD2 instanceof TogglePreference) {
                    ((TogglePreference) preferenceD2).d(i2);
                }
            }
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
        if (this.u.a("screenInput") != null) {
            if (this.x.j0) {
                Preference preferenceA = this.u.a("touchscreenEnabled");
                if (preferenceA != null) {
                    preferenceA.g = this;
                }
                Preference preferenceA2 = this.u.a("gestureInputEnabled");
                if (preferenceA2 != null) {
                    preferenceA2.g = this;
                }
            } else {
                o.a(this, "screenInput", "categoryInputSystem");
            }
            if (this.x.m1) {
                Preference preferenceA3 = this.u.a("sensorInputEnabled");
                if (preferenceA3 != null) {
                    preferenceA3.g = this;
                }
            } else {
                o.a(this, "categoryInputSystem", "sensorInputEnabled");
            }
            if (this.w.f.f1843e) {
                o.a(this, "categoryInputPeripheral", "inputBackMappable");
            }
            this.z = (PreferenceGroup) this.u.a("categoryInputSystem");
            this.A = (PreferenceGroup) this.u.a("categoryInputPeripheral");
            Preference preferenceA4 = this.u.a("inputEnabled1");
            if (preferenceA4 != null) {
                preferenceA4.g = this;
            }
            Preference preferenceA5 = this.u.a("inputEnabled2");
            if (preferenceA5 != null) {
                preferenceA5.g = this;
            }
            Preference preferenceA6 = this.u.a("inputEnabled3");
            if (preferenceA6 != null) {
                preferenceA6.g = this;
            }
            Preference preferenceA7 = this.u.a("inputEnabled4");
            if (preferenceA7 != null) {
                preferenceA7.g = this;
            }
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        Intent intent;
        int i;
        String str = preference.n;
        g.b();
        if (str.equals("actionDeviceInfo")) {
            String string = getString(R.string.actionDeviceInfo_title);
            new AlertDialog.Builder(this).setTitle(string).setMessage(o.c()).create().show();
        } else {
            if (str.equals("touchscreenEnabled")) {
                intent = new Intent(this, (Class<?>) SettingsInputTpActivity.class);
            } else if (str.equals("gestureInputEnabled")) {
                intent = new Intent(this, (Class<?>) GestureSettingsActivity.class);
            } else if (str.equals("sensorInputEnabled")) {
                intent = new Intent(this, (Class<?>) SensorSettingsActivity.class);
            } else if (str.equals("inputEnabled1")) {
                intent = new Intent(this, (Class<?>) InputMenuActivity.class);
                intent.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", 1);
            } else {
                if (str.equals("inputEnabled2")) {
                    intent = new Intent(this, (Class<?>) InputMenuActivity.class);
                    i = 2;
                } else if (str.equals("inputEnabled3")) {
                    intent = new Intent(this, (Class<?>) InputMenuActivity.class);
                    i = 3;
                } else if (str.equals("inputEnabled4")) {
                    intent = new Intent(this, (Class<?>) InputMenuActivity.class);
                    i = 4;
                }
                intent.putExtra("com.portableandroid.classicboy.EXTRA_PLAYER", i);
            }
            startActivity(intent);
        }
        return true;
    }

    @TargetApi(9)
    public final void k() {
        boolean z = this.x.x0.getBoolean("touchscreenEnabled", true);
        o.a(this, "gestureInputEnabled", z);
        o.a(this, "sensorInputEnabled", z);
        TogglePreference togglePreference = (TogglePreference) this.u.a("touchscreenEnabled");
        if (togglePreference != null) {
            togglePreference.g(this.x.x0.getBoolean("touchscreenEnabled", true));
        }
        TogglePreference togglePreference2 = (TogglePreference) this.u.a("gestureInputEnabled");
        if (togglePreference2 != null) {
            togglePreference2.g(this.x.x0.getBoolean("gestureInputEnabled", true));
        }
        TogglePreference togglePreference3 = (TogglePreference) this.u.a("sensorInputEnabled");
        if (togglePreference3 != null) {
            togglePreference3.g(this.x.t());
        }
        TogglePreference togglePreference4 = (TogglePreference) this.u.a("sensorInputEnabled");
        if (togglePreference4 != null) {
            togglePreference4.g(this.x.t());
        }
        for (int i = 0; i < 4; i++) {
            TogglePreference togglePreference5 = (TogglePreference) a("inputEnabled" + i);
            if (togglePreference5 != null) {
                togglePreference5.g(this.x.b(i));
            }
        }
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        a aVarA = a.a();
        this.v = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.y = controller;
            o.a(controller, (Context) this);
            new d(null, this.y);
        }
        setTitle(R.string.screenInput_title);
        AppData appData = new AppData(this);
        this.w = appData;
        this.x = new UserPrefs(this, appData);
        SharedPreferences sharedPreferencesA = j.a(this);
        UserPrefs userPrefs = this.x;
        if (userPrefs.i0 || !userPrefs.j0) {
            d.a.a.a.a.a(sharedPreferencesA, "touchscreenEnabled", false);
        }
        if (!this.w.i) {
            d.a.a.a.a.a(sharedPreferencesA, "touchscreenFeedback", false);
        }
        if (!this.x.m1) {
            d.a.a.a.a.a(sharedPreferencesA, "sensorInputEnabled", false);
        }
        a((String) null, R.xml.preferences_settings_input);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        g.a();
        Controller controller = this.y;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
        Controller controller = this.y;
        if (controller != null) {
            controller.onPause();
        }
        j.a(this).unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        SharedPreferences sharedPreferencesA = j.a(this);
        k();
        sharedPreferencesA.registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.y;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        g.b();
        if (str.equals("navigationMode")) {
            finish();
            startActivity(getIntent());
        } else {
            this.x = new UserPrefs(this, this.w);
            k();
        }
    }
}
