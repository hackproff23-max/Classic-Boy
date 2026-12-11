package com.portableandroid.classicboy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import c.b.k.j;
import c.k.d.r;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.portableandroid.classicboy.action.IabHelper;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.a0;
import d.c.a.h0;
import d.c.a.k0.c;
import d.c.a.k0.d;
import d.c.a.m0.b;
import d.c.a.o0.f;
import d.c.a.v0.c1;
import d.c.a.v0.g;
import d.c.a.v0.k;
import d.c.a.v0.m;
import d.c.a.v0.n;
import d.c.a.v0.q1;
import d.c.a.z;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MainMenuActivity extends j implements c.d, Preference.e {
    public d A;
    public boolean B;
    public d.c.a.o0.c q;
    public d.c.a.s0.a r;
    public h0 v;
    public Controller x;
    public Toolbar y;
    public BottomNavigationView z;
    public AppData s = null;
    public UserPrefs t = null;
    public b u = null;
    public boolean w = false;

    public class a implements BottomNavigationView.c {
        public a() {
        }
    }

    public static /* synthetic */ void a(MainMenuActivity mainMenuActivity, File file, String str, int i) {
        if (mainMenuActivity == null) {
            throw null;
        }
        o.a(mainMenuActivity, str, null, file, true, true, true, false, null, new a0(mainMenuActivity, i, str));
    }

    public static /* synthetic */ boolean a(MainMenuActivity mainMenuActivity, int i, String str, String str2) {
        StringBuilder sbA;
        int i2;
        if (mainMenuActivity == null) {
            throw null;
        }
        n nVar = new n(mainMenuActivity, mainMenuActivity.t, new File(str2), true);
        int i3 = nVar.l;
        boolean z = nVar.n && mainMenuActivity.q.a(i, 0) != 0;
        if (!nVar.m || i3 <= 1 || z) {
            mainMenuActivity.a(i, str, str2);
        } else {
            String string = mainMenuActivity.getString(R.string.confirm_title);
            String string2 = mainMenuActivity.getString(R.string.confirm_gameExtractor, new Object[]{Integer.valueOf(nVar.k), nVar.c(), nVar.b()});
            StringBuilder sbA2 = d.a.a.a.a.a("Low memory warning: require=");
            sbA2.append(nVar.i);
            sbA2.append(", available=");
            sbA2.append(q1.a((Context) mainMenuActivity));
            Log.i(EmuFunctionJni.LOG_TAG, sbA2.toString());
            if (!nVar.o || nVar.i < q1.a((Context) mainMenuActivity)) {
                if (nVar.g >= 62914560) {
                    sbA = d.a.a.a.a.a(string2);
                    i2 = R.string.confirm_extractorWarning1;
                }
                o.a(mainMenuActivity, string, string2, new z(mainMenuActivity, nVar, i, str, str2));
            } else {
                sbA = d.a.a.a.a.a(string2);
                i2 = R.string.confirm_extractorWarning2;
            }
            sbA.append(mainMenuActivity.getString(i2));
            string2 = sbA.toString();
            o.a(mainMenuActivity, string, string2, new z(mainMenuActivity, nVar, i, str, str2));
        }
        return true;
    }

    public final void a(int i, String str, String str2) {
        this.t.e(str);
        this.t.d(str2);
        this.t.n(i);
        this.t.D();
        d.c.a.o0.c cVar = this.q;
        int i2 = cVar.k;
        if (i >= 0 && i < cVar.h) {
            cVar.k = i;
        }
        Intent intent = new Intent(this, (Class<?>) EmuMenuActivity.class);
        intent.putExtra("intentRom", str2);
        startActivity(intent);
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01b2 A[EDGE_INSN: B:67:0x01b2->B:68:0x01b3 BREAK  A[LOOP:0: B:36:0x0150->B:40:0x015b]] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:87:0x01b2
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // d.c.a.k0.c.d
    public void a(android.os.Bundle r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.portableandroid.classicboy.MainMenuActivity.a(android.os.Bundle, java.lang.String):void");
    }

    public final boolean a(MenuItem menuItem) {
        try {
            switch (menuItem.getItemId()) {
                case R.id.menuItem_browser /* 2131362316 */:
                    startActivity(new Intent(this, (Class<?>) BrowserActivity.class));
                    break;
                case R.id.menuItem_buy /* 2131362317 */:
                    g.b();
                    EmuFunction.actionTrigger();
                    AppData appData = new AppData(this);
                    this.s = appData;
                    this.t = new UserPrefs(this, appData);
                    break;
                case R.id.menuItem_forceConsume /* 2131362327 */:
                    this.B = !this.B;
                    d.c.a.v0.a0.a(this, "Debug: force consume: " + this.B);
                    break;
                case R.id.menuItem_newCore /* 2131362335 */:
                    Intent intent = new Intent(this, (Class<?>) EmuCloudActivity.class);
                    intent.putExtra("cloudState", EmuFunction.isFullVersion());
                    startActivityForResult(intent, 2);
                    break;
                case R.id.menuItem_settings /* 2131362362 */:
                    startActivityForResult(new Intent(this, (Class<?>) SettingsActivity.class), 1);
                    break;
                default:
                    return false;
            }
        } catch (NumberFormatException unused) {
            g.b();
            this.v.a(this.B);
            this.B = false;
        }
        return true;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (d.c.a.v0.z.a()) {
            context = d.c.a.v0.z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        String str = preference.n;
        if (!str.startsWith("EmuCore")) {
            return false;
        }
        int i = Integer.parseInt(str.substring(7));
        if (this.q.a(i).r) {
            this.u.a(this, this.s, this.t);
            b.C0093b c0093bC = this.u.c();
            if (c0093bC != null) {
                g.b();
                String str2 = c0093bC.f2489c;
                if (str2 != null) {
                    d.c.a.v0.a0.a(this, str2);
                }
                return true;
            }
        }
        this.q.b(i);
        g.b();
        this.t.n(i);
        this.q.f(i);
        startActivity(new Intent(this, (Class<?>) EmuMenuActivity.class));
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        UserPrefs userPrefs;
        g.b();
        if (i == 1 && i2 == -1) {
            userPrefs = new UserPrefs(this, this.s);
        } else if (i != 2) {
            if (this.v.a(i, i2, intent)) {
                return;
            }
            super.onActivityResult(i, i2, intent);
            return;
        } else if (this.q.h == 0) {
            finish();
            return;
        } else if (i2 != -1) {
            return;
        } else {
            userPrefs = new UserPrefs(this, this.s);
        }
        this.t = userPrefs;
        finish();
        startActivity(getIntent());
    }

    /* JADX WARN: Code duplicated, block: B:108:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x03e6  */
    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        int i;
        boolean z;
        int i2;
        String str2;
        HashMap map;
        String str3;
        String[] strArrSplit;
        String str4;
        d.c.a.s0.b bVar;
        String strA;
        String strA2;
        List<String> list;
        d.c.a.o0.c cVar;
        super.onCreate(bundle);
        g.a();
        this.B = false;
        this.q = d.c.a.o0.c.s();
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.r = aVarA;
        boolean z2 = aVarA.f2597b;
        setContentView(R.layout.main_menu_toolbar_activity);
        if (z2) {
            Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
            this.y = toolbar;
            if (toolbar != null) {
                StringBuilder sbA = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
                sbA.append(getString(R.string.app_name));
                toolbar.setTitle(sbA.toString());
                a(this.y);
                i().d(true);
                i().a(R.drawable.icon);
            }
            BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigation);
            this.z = bottomNavigationView;
            bottomNavigationView.setOnNavigationItemSelectedListener(new a());
        } else {
            Toolbar toolbar2 = (Toolbar) findViewById(R.id.toolbar);
            this.y = toolbar2;
            if (toolbar2 != null) {
                StringBuilder sbA2 = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
                sbA2.append(getString(R.string.app_name));
                toolbar2.setTitle(sbA2.toString());
                a(this.y);
                i().d(true);
                i().a(R.drawable.icon);
            }
            BottomNavigationView bottomNavigationView2 = (BottomNavigationView) findViewById(R.id.bottom_navigation);
            this.z = bottomNavigationView2;
            bottomNavigationView2.setVisibility(8);
        }
        if (this.r.h) {
            Controller controller = Controller.getInstance(this);
            this.x = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.x);
        }
        AppData appData = new AppData(this);
        this.s = appData;
        this.t = new UserPrefs(this, appData);
        this.u = b.c(this);
        this.t.b(false);
        boolean zEquals = this.t.x0.getString("UserInfo", "").equals(d.c.a.o0.c.s().p);
        if (!zEquals) {
            String str5 = d.c.a.o0.c.s().p;
        }
        if (zEquals) {
            int[] iArrP = this.t.p();
            EmuFunctionJni.CBA8B89CB8986041479305EF85EF92E439(iArrP[0], iArrP[1], iArrP[2], iArrP[3], iArrP[4]);
        }
        d.c.a.o0.c cVar2 = this.q;
        if (cVar2 == null) {
            throw null;
        }
        new File(AppData.q(this)).mkdirs();
        new File(AppData.p(this)).mkdirs();
        for (int i3 = 0; i3 < cVar2.h; i3++) {
            new File(cVar2.a(this, i3, "roms")).mkdirs();
            new File(cVar2.a(this, i3, "saves")).mkdirs();
            new File(cVar2.a(this, i3, "bios")).mkdirs();
            new File(cVar2.a(this, i3, "screenshots")).mkdirs();
            new File(cVar2.a(this, i3, "data")).mkdirs();
            new File(cVar2.a(this, i3, "temp")).mkdirs();
            new File(cVar2.a(this, i3, "cheats")).mkdirs();
        }
        String str6 = "CBLOG_WARNING";
        int i4 = this.s.B.getInt("lastAppVersion", 0);
        int i5 = this.s.l;
        if (i4 != i5) {
            this.t.x0.getBoolean("LocaleRemark", false);
            if (i4 != 0) {
                d.c.a.o0.c cVar3 = this.q;
                if (cVar3 == null) {
                    throw null;
                }
                if (i4 < 53) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= cVar3.a.size()) {
                            i6 = -1;
                            break;
                        } else if (cVar3.a.get(i6).a.equals("Stella")) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 >= 0) {
                        File file = new File(AppData.o(this) + "/Atria");
                        File file2 = new File(cVar3.b(this, i6));
                        if (file.exists() && c.h.e.b.a.a(file, file2)) {
                            c.h.e.b.a.a(file);
                        }
                    }
                }
                d.c.a.o0.c cVar4 = this.q;
                UserPrefs userPrefs = this.t;
                if (cVar4 == null) {
                    throw null;
                }
                try {
                    if (i4 == 0 || (strA = (bVar = new d.c.a.s0.b(getAssets(), "classicboy.cfg")).a("INFO", "his")) == null) {
                        str2 = "CBLOG_WARNING";
                        str = "lastAppVersion";
                        i = i5;
                    } else {
                        String[] strArrSplit2 = strA.split(",");
                        map = new HashMap();
                        str = "lastAppVersion";
                        int length = strArrSplit2.length;
                        i = i5;
                        int i7 = 0;
                        while (i7 < length) {
                            int i8 = length;
                            String str7 = strArrSplit2[i7];
                            String[] strArr = strArrSplit2;
                            String str8 = str6;
                            int iB = c.h.e.b.a.b(bVar.a(str7, "appver_code"), 0);
                            if (iB != 0 && i4 < iB && (strA2 = bVar.a(str7, "core_list")) != null) {
                                String[] strArrSplit3 = strA2.split(",");
                                int length2 = strArrSplit3.length;
                                int i9 = 0;
                                while (i9 < length2) {
                                    int i10 = length2;
                                    String str9 = strArrSplit3[i9];
                                    String[] strArr2 = strArrSplit3;
                                    List<String> list2 = cVar4.f;
                                    if ((list2 == null || !list2.contains(str9)) && (((list = cVar4.f2515e) == null || !list.contains(str9)) && AppData.a(bVar.a(str9, "abi")))) {
                                        cVar = cVar4;
                                        if (!TextUtils.isEmpty(userPrefs.a("%1$s_recentGame%2$d", str9, 0, ""))) {
                                            String strA3 = f.a(this, bVar.a(str9, "plugin_name"));
                                            if (TextUtils.isEmpty(strA3)) {
                                                strA3 = str9;
                                            }
                                            String strA4 = bVar.a(str9, "title");
                                            map.put(strA3, userPrefs.a(strA4, strA4));
                                        }
                                    } else {
                                        cVar = cVar4;
                                    }
                                    i9++;
                                    length2 = i10;
                                    strArrSplit3 = strArr2;
                                    cVar4 = cVar;
                                }
                            }
                            i7++;
                            length = i8;
                            strArrSplit2 = strArr;
                            str6 = str8;
                            cVar4 = cVar4;
                        }
                        str2 = str6;
                        if (map.isEmpty()) {
                        }
                        if (map != null && !map.isEmpty()) {
                            o.b(this, getString(R.string.confirm_title), getString(R.string.confirmPluginsRemoveWarning, new Object[]{TextUtils.join(",", map.keySet()), TextUtils.join(",", map.values())}), null);
                        }
                        strArrSplit = this.s.k.split("\\.");
                        String[] strArrSplit4 = this.s.B.getString("lastAppVersionName", "1.2.0").split("\\.");
                        try {
                            if (strArrSplit.length == 3 || strArrSplit4.length != 3) {
                                str4 = "[Version] error, regard it as big changed!";
                            } else {
                                g.a("CBLOG_INFO", "currVer=" + strArrSplit[0] + InstructionFileId.DOT + strArrSplit[1] + InstructionFileId.DOT + strArrSplit[2]);
                                g.a("CBLOG_INFO", "oldVer=" + strArrSplit4[0] + InstructionFileId.DOT + strArrSplit4[1] + InstructionFileId.DOT + strArrSplit4[2]);
                                if (strArrSplit[0].equals(strArrSplit4[0])) {
                                    if (strArrSplit[1].equals(strArrSplit4[1])) {
                                        z = false;
                                    } else {
                                        str4 = "middle changed!";
                                    }
                                    if (i4 == 0 && z) {
                                        i2 = i;
                                        new k(getAssets()).a(this, i4 + 1, i2);
                                    } else {
                                        i2 = i;
                                    }
                                    d.a.a.a.a.a(this.s.B, str, i2);
                                    AppData appData2 = this.s;
                                    d.a.a.a.a.a(appData2.B, "lastAppVersionName", appData2.k);
                                } else {
                                    str4 = "big changed!";
                                }
                            }
                            g.a(str3, str4);
                        } catch (Exception unused) {
                            g.a(str3, "[Version] exception, regard it as big changed!");
                        }
                        str3 = str2;
                    }
                    strArrSplit = this.s.k.split("\\.");
                    String[] strArrSplit5 = this.s.B.getString("lastAppVersionName", "1.2.0").split("\\.");
                    if (strArrSplit.length == 3) {
                        str4 = "[Version] error, regard it as big changed!";
                        str3 = str2;
                        g.a(str3, str4);
                    } else {
                        str4 = "[Version] error, regard it as big changed!";
                        str3 = str2;
                        g.a(str3, str4);
                    }
                } catch (Exception unused2) {
                    str3 = str2;
                }
                map = null;
                if (map != null) {
                    o.b(this, getString(R.string.confirm_title), getString(R.string.confirmPluginsRemoveWarning, new Object[]{TextUtils.join(",", map.keySet()), TextUtils.join(",", map.values())}), null);
                }
                if (i4 == 0) {
                    i2 = i;
                } else {
                    i2 = i;
                }
                d.a.a.a.a.a(this.s.B, str, i2);
                AppData appData3 = this.s;
                d.a.a.a.a.a(appData3.B, "lastAppVersionName", appData3.k);
            } else {
                str = "lastAppVersion";
                i = i5;
            }
            z = true;
            if (i4 == 0) {
                i2 = i;
            } else {
                i2 = i;
            }
            d.a.a.a.a.a(this.s.B, str, i2);
            AppData appData4 = this.s;
            d.a.a.a.a.a(appData4.B, "lastAppVersionName", appData4.k);
        }
        SharedPreferences sharedPreferencesA = c.r.j.a(this);
        UserPrefs userPrefs2 = this.t;
        if (userPrefs2.i0 || !userPrefs2.j0) {
            d.a.a.a.a.a(sharedPreferencesA, "touchscreenEnabled", false);
        }
        if (!this.s.i) {
            d.a.a.a.a.a(sharedPreferencesA, "touchscreenFeedback", false);
        }
        Resources resources = getResources();
        o.a(resources, sharedPreferencesA, "touchscreenStyle", R.string.touchscreenStyle_default, R.array.touchscreenStyle_values);
        o.a(resources, sharedPreferencesA, "touchscreenHeight", R.string.touchscreenHeight_default, R.array.touchscreenHeight_values);
        o.a(resources, sharedPreferencesA, "videoPosition", R.string.videoPosition_default, R.array.videoPosition_values);
        o.a(resources, sharedPreferencesA, "videoResolution", R.string.videoResolution_default, R.array.videoResolution_values);
        o.a(resources, sharedPreferencesA, "videoScaling", R.string.videoScaling_default, R.array.videoScaling_values);
        this.t = new UserPrefs(this, this.s);
        d dVar = new d();
        Bundle bundle2 = new Bundle();
        bundle2.putString("STATE_SHATED_PREFS_NAME", null);
        bundle2.putInt("STATE_RESOURCE_ID", R.xml.preferences_main);
        bundle2.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", null);
        dVar.f(bundle2);
        this.A = dVar;
        r rVarF = f();
        if (rVarF == null) {
            throw null;
        }
        c.k.d.a aVar = new c.k.d.a(rVarF);
        aVar.a(R.id.content, this.A, (String) null);
        aVar.a();
        this.v = new h0(this, this.t, this.s);
        if (m.a()) {
            d.c.a.v0.a0.a(this, m.f2725b);
            m.f2725b = null;
        }
        b bVar2 = this.u;
        final b.C0093b c0093bB = bVar2.b() != null ? bVar2.b() : bVar2.a() != null ? bVar2.a() : null;
        if (c0093bB != null) {
            String string = getString(R.string.warning_title);
            String string2 = c0093bB.f2489c;
            if (string2 == null) {
                string2 = getString(R.string.confirmAppVerError);
            }
            final String str10 = c0093bB.f2488b;
            o.b(this, string, string2, new c1() { // from class: d.c.a.m0.a
                @Override // d.c.a.v0.c1
                public final void a() {
                    b.a(c0093bB, str10, this);
                }
            });
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater;
        int i;
        if (this.r.f2597b) {
            if (this.t.B()) {
                menuInflater = getMenuInflater();
                i = R.menu.menu_main_toolbar;
            }
            return super.onCreateOptionsMenu(menu);
        }
        menuInflater = getMenuInflater();
        i = R.menu.menu_main;
        menuInflater.inflate(i, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.x;
        if (controller != null) {
            controller.exit();
        }
        g.a();
        h0 h0Var = this.v;
        if (h0Var == null) {
            throw null;
        }
        IabHelper iabHelper = h0Var.f;
        if (iabHelper != null) {
            iabHelper.b();
            h0Var.f = null;
        }
        if (!this.w) {
            this.q.a(this);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return a(menuItem);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        g.a();
        Controller controller = this.x;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        g.a();
        Controller controller = this.x;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
        g.a();
    }
}
