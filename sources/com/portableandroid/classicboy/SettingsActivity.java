package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import c.r.j;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.preference.PathPreference;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import com.portableandroid.classicboy.util.ArchiveInfo;
import d.b.a.a.b.e;
import d.b.a.a.b.l.o;
import d.c.a.c0;
import d.c.a.d0;
import d.c.a.e0;
import d.c.a.f0;
import d.c.a.g0;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.g;
import d.c.a.v0.j1;
import d.c.a.v0.m;
import d.c.a.v0.m1;
import d.c.a.v0.n;
import d.c.a.v0.q1;
import d.c.a.v0.r;
import d.c.a.v0.t;
import d.c.a.v0.z;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class SettingsActivity extends d.c.a.k0.b implements Preference.e, d.c.a.k0.c.d, PathPreference.d, d.c.a.n0.b.c, SharedPreferences.OnSharedPreferenceChangeListener {
    public boolean B;
    public boolean C;
    public PathPreference E;
    public PathPreference F;
    public Preference G;
    public String H;
    public ArrayList<String> I;
    public d.c.a.s0.a v;
    public d.c.a.o0.c w;
    public SharedPreferences z;
    public AppData x = null;
    public UserPrefs y = null;
    public boolean A = false;
    public Controller D = null;

    public class a implements j1 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // d.c.a.v0.j1
        public void a(CharSequence charSequence, int i) {
            if (i != -1 || TextUtils.isEmpty(charSequence)) {
                return;
            }
            g.b();
            SettingsActivity.this.new d(0, this.a + "/" + ((Object) charSequence) + ".zip", null).execute(0);
        }
    }

    public class b implements b1 {
        public final /* synthetic */ File a;

        public b(File file) {
            this.a = file;
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                SettingsActivity.a(SettingsActivity.this, this.a);
            } else {
                SettingsActivity settingsActivity = SettingsActivity.this;
                a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationCancelled));
            }
        }
    }

    public class c implements r {

        public class a implements EmuCloudActivity.c {
            public a() {
            }

            @Override // com.portableandroid.classicboy.EmuCloudActivity.c
            public void a(File file, int i) throws Throwable {
                StringBuilder sbA = d.a.a.a.a.a("Uninstall archive: ");
                sbA.append(file.getName());
                sbA.append(", result=");
                sbA.append(i);
                Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
                SettingsActivity.this.k();
            }
        }

        public c() {
        }

        @Override // d.c.a.v0.r
        public void a(File file) {
            boolean zIsFullVersion = EmuFunction.isFullVersion();
            SettingsActivity settingsActivity = SettingsActivity.this;
            try {
                new EmuCloudActivity.d(SettingsActivity.this, new d.c.a.p0.b(settingsActivity, settingsActivity.y, settingsActivity.x, zIsFullVersion), file, false, new a()).execute(0);
            } catch (IllegalStateException unused) {
                Log.e(EmuFunctionJni.LOG_TAG, "[PluginInstallation] IllegalStateException !");
            }
        }
    }

    public class d extends AsyncTask<Integer, String, Integer> {
        public ProgressDialog a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile String f1775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile List<String> f1776d;

        public d(int i, String str, List<String> list) {
            this.f1774b = i;
            this.f1775c = str;
            this.f1776d = list;
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Integer[] numArr) {
            String strSubstring;
            int iIntValue = numArr[0].intValue();
            this.f1774b = iIntValue;
            int iA = -1;
            if (iIntValue == 0) {
                iA = n.a(SettingsActivity.this, AppData.o(SettingsActivity.this), this.f1775c);
                g.b();
                PathPreference pathPreference = SettingsActivity.this.F;
                pathPreference.d(pathPreference.c0);
                PathPreference pathPreference2 = SettingsActivity.this.E;
                pathPreference2.d(pathPreference2.c0);
            } else if (iIntValue == 1) {
                File fileK = AppData.k(SettingsActivity.this);
                iA = fileK != null ? n.a(SettingsActivity.this, AppData.o(SettingsActivity.this), fileK.getAbsolutePath()) : -1;
                g.b();
                if (iA == 0) {
                    SettingsActivity settingsActivity = SettingsActivity.this;
                    ArchiveInfo archiveInfoA = n.a(settingsActivity, settingsActivity.H);
                    if (archiveInfoA != null) {
                        for (ArchiveInfo.a aVar : archiveInfoA.getItemList()) {
                            if (aVar.f1858b == 1) {
                                String strE = q1.e(aVar.a);
                                try {
                                    int iIndexOf = strE.indexOf("/");
                                    strSubstring = iIndexOf >= 0 ? strE.substring(0, iIndexOf) : "";
                                } catch (IndexOutOfBoundsException | NullPointerException unused) {
                                }
                                if (this.f1776d.contains(strSubstring)) {
                                    aVar.f1860d = true;
                                }
                            }
                        }
                    }
                    File parentFile = new File(AppData.o(SettingsActivity.this)).getParentFile();
                    SettingsActivity settingsActivity2 = SettingsActivity.this;
                    iA = n.a(settingsActivity2, settingsActivity2.H, parentFile.getAbsolutePath(), archiveInfoA, true, 0);
                }
            } else if (iIntValue == 2) {
                File parentFile2 = new File(AppData.o(SettingsActivity.this)).getParentFile();
                g.b();
                iA = n.a(SettingsActivity.this, this.f1775c, parentFile2.getAbsolutePath(), null, true, 0);
            }
            return Integer.valueOf(iA);
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Integer num) {
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            Preference preference;
            Integer num2 = num;
            q1.c(SettingsActivity.this);
            ProgressDialog progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            if (this.f1774b == 1 && num2.intValue() == 0 && (preference = SettingsActivity.this.G) != null && !preference.f()) {
                SettingsActivity.this.G.e(true);
            }
            if (num2.intValue() == 0) {
                a0.a(SettingsActivity.this, R.string.toast_operationDone, new Object[0]);
            } else {
                a0.a(SettingsActivity.this, R.string.toast_operationFailed, new Object[0]);
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            StringBuilder sb;
            SettingsActivity settingsActivity;
            int i;
            q1.b(SettingsActivity.this);
            int i2 = this.f1774b;
            if (i2 == 0) {
                sb = new StringBuilder();
                settingsActivity = SettingsActivity.this;
                i = R.string.gameDataExport_title;
            } else if (i2 == 1) {
                sb = new StringBuilder();
                settingsActivity = SettingsActivity.this;
                i = R.string.gameDataImport_title;
            } else {
                sb = new StringBuilder();
                settingsActivity = SettingsActivity.this;
                i = R.string.gameDataImportRevert_title;
            }
            sb.append(settingsActivity.getString(i));
            sb.append(SettingsActivity.this.getString(R.string.progressWaiting_indicator));
            ProgressDialog progressDialogShow = ProgressDialog.show(SettingsActivity.this, "", sb.toString(), true, false);
            this.a = progressDialogShow;
            progressDialogShow.setCanceledOnTouchOutside(false);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
        }
    }

    public static /* synthetic */ void a(SettingsActivity settingsActivity, File file) {
        String str;
        if (settingsActivity == null) {
            throw null;
        }
        try {
            ZipFile zipFile = new ZipFile(file);
            Map<String, List<String>> mapA = settingsActivity.a(zipFile);
            if (!((HashMap) mapA).isEmpty()) {
                if (m.a()) {
                    o.a(settingsActivity, settingsActivity.getString(R.string.confirm_title), m.f2725b, new c0(settingsActivity, zipFile, mapA));
                } else {
                    settingsActivity.a(mapA);
                }
            }
        } catch (ZipException unused) {
            str = "ZipException in method unzipAll";
            g.a("CBLOG_ERROR", str);
            a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationFailed));
        } catch (IOException unused2) {
            str = "IOException in method unzipAll";
            g.a("CBLOG_ERROR", str);
            a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationFailed));
        } catch (Exception unused3) {
            str = "Unzip error";
            g.a("CBLOG_ERROR", str);
            a0.a(settingsActivity, settingsActivity.getString(R.string.toast_operationFailed));
        }
    }

    public final Map<String, List<String>> a(ZipFile zipFile) {
        String strA = null;
        m.f2725b = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        File file = new File(AppData.h(this) + "/cores_info.cfg");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (zipEntryNextElement != null && !zipEntryNextElement.isDirectory() && q1.e(zipEntryNextElement.toString()).equals("cores_info.cfg")) {
                zipEntryNextElement.toString();
                g.b();
                strA = q1.a(zipFile, zipEntryNextElement, file);
                break;
            }
        }
        if (strA != null) {
            d.c.a.s0.b bVar = new d.c.a.s0.b(strA);
            String strA2 = bVar.a("INFO", "cores");
            int iG = q1.g(bVar.a("INFO", "ABI"));
            int iG2 = q1.g(AppData.d());
            if (iG != iG2) {
                g.a("CBLOG_WARNING", "Warning: ABI is not matched!");
                m.f2725b = getString(R.string.confirm_gameDataImportCpuWarning, new Object[]{Integer.valueOf(iG), Integer.valueOf(iG2)});
            }
            if (strA2 != null) {
                for (String str : strA2.split(",")) {
                    String strA3 = bVar.a(str, "core_dir");
                    List arrayList = (List) linkedHashMap.get(strA3);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    d.c.a.o0.a aVarA = this.w.a(str);
                    if (aVarA != null) {
                        arrayList.add(this.y.b(aVarA.e()));
                    }
                    linkedHashMap.put(strA3, arrayList);
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            for (d.c.a.o0.a aVar : this.w.a) {
                String str2 = aVar.f;
                List arrayList2 = (List) linkedHashMap.get(str2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(this.y.b(aVar.e()));
                linkedHashMap.put(str2, arrayList2);
            }
        }
        return linkedHashMap;
    }

    @Override // d.c.a.n0.b.c
    public void a(int i, boolean[] zArr, int i2) {
        if (i == 1 && i2 == -1) {
            g.b();
            if (this.I.isEmpty() || this.I.size() != zArr.length) {
                g.a("CBLOG_ERROR", "import cores dir list error!");
                a0.a(this, getString(R.string.toast_operationFailed, new Object[0]));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < zArr.length; i3++) {
                if (zArr[i3]) {
                    arrayList.add(this.I.get(i3));
                }
            }
            if (arrayList.isEmpty()) {
                a0.a(this, getString(R.string.toast_operationFailed, new Object[0]));
            } else {
                new d(1, null, arrayList).execute(1);
            }
        }
    }

    @Override // d.c.a.k0.c.d
    public void a(Bundle bundle, String str) {
        g.a();
    }

    @TargetApi(9)
    public final void a(UserPrefs userPrefs) {
        o.a(this, "chanVolAdjustable", userPrefs.l0);
        o.a(this, "chan1VolScale", userPrefs.l0);
        o.a(this, "chan2VolScale", userPrefs.l0);
        o.a(this, "audioReverbEnabled", userPrefs.l0 && !userPrefs.m0);
    }

    @Override // com.portableandroid.classicboy.preference.PathPreference.d
    public void a(String str, String str2, boolean z) {
        g.b();
        if (!str.equals("pathGameDataExport") || !z) {
            if (str.equals("pathGameDataImport") && z && str2 != null) {
                File file = new File(str2);
                if (file.exists() && file.getName().toLowerCase().endsWith(".zip")) {
                    this.H = str2;
                    o.a(this, getString(R.string.confirm_title), getString(R.string.confirm_gameDataImportWarning), new b(file));
                    return;
                }
                g.a("CBLOG_WARNING", "Game data archive [" + str2 + "] error!");
                return;
            }
            return;
        }
        File file2 = new File(str2);
        if (file2.exists() && file2.isDirectory()) {
            Date date = new Date(System.currentTimeMillis());
            String str3 = (String) DateFormat.format("dd", date);
            String str4 = (String) DateFormat.format("MM", date);
            String str5 = (String) DateFormat.format("yyyy", date);
            String str6 = (String) DateFormat.format("kk", date);
            String str7 = (String) DateFormat.format("mm", date);
            String str8 = (String) DateFormat.format("ss", date);
            StringBuilder sb = new StringBuilder();
            sb.append("ClassicBoy_");
            sb.append(str5);
            sb.append("_");
            sb.append(str4);
            sb.append("_");
            d.a.a.a.a.a(sb, str3, "_", str6, "_");
            o.a((Context) this, (CharSequence) getString(R.string.gameDataExport_title), (CharSequence) getString(R.string.gameDataArchiveName_title), (CharSequence) d.a.a.a.a.a(sb, str7, "_", str8), 1, true, (j1) new a(str2));
        }
    }

    public final void a(Map map) {
        String string;
        String string2 = getString(R.string.gameDataImportSelect);
        int size = map.size();
        String[] strArr = new String[size];
        this.I.clear();
        int i = 0;
        for (String str : map.keySet()) {
            if (((List) map.get(str)).isEmpty()) {
                string = str;
            } else {
                StringBuilder sbA = d.a.a.a.a.a(str, " ( ");
                sbA.append(TextUtils.join(RuntimeHttpUtils.COMMA, (Iterable) map.get(str)));
                sbA.append(" )");
                string = sbA.toString();
            }
            strArr[i] = string;
            this.I.add(str);
            i++;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            if (z) {
                sb.append(i2);
                z = false;
            } else {
                sb.append("~");
                sb.append(i2);
            }
        }
        d.c.a.n0.b.a(1, string2, strArr, m1.a(sb.toString(), "~", size)).a(f(), "TAG_MULTI_SELECT_LIST_FRAGMENT");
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
        Preference preference;
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.u.a("screenRoot");
        if (preferenceScreen != null) {
            g.b();
            Preference preferenceA = this.u.a("screenInput");
            if (preferenceA != null) {
                preferenceA.g = this;
            }
            Preference preferenceA2 = this.u.a("actionUserName");
            if (preferenceA2 != null) {
                preferenceA2.g = this;
            }
            Preference preferenceA3 = this.u.a("actionResetUserPrefs");
            if (preferenceA3 != null) {
                preferenceA3.g = this;
            }
            Preference preferenceA4 = this.u.a("actionHelp");
            if (preferenceA4 != null) {
                preferenceA4.g = this;
            }
            Preference preferenceA5 = this.u.a("actionAbout");
            if (preferenceA5 != null) {
                preferenceA5.g = this;
            }
            Preference preferenceA6 = this.u.a("actionStateReversePrefs");
            if (preferenceA6 != null) {
                preferenceA6.g = this;
            }
            Preference preferenceA7 = this.u.a("categoryOther");
            if (preferenceA7 != null) {
                preferenceA7.g = this;
            }
            if (!this.v.a) {
                o.a(this, "categoryData", "gameDataLocation");
            }
            o.a(this, "categoryOther", "localeOverride");
            if (!this.x.j) {
                o.a(this, "categoryHardware", "screenAudio");
            }
            if (!this.y.B()) {
                o.a(this, "categoryOther", "actionStateReversePrefs");
            }
        }
        if (this.u.a("screenVideo") != null) {
            g.b();
            if (this.y.i0) {
                o.a(this, "screenVideo", "videoOrientationSet");
                o.a(this, "screenVideo", "videoPosition");
            }
            if (!this.y.k0) {
                o.a(this, "screenVideo", "videoActionBarTransparency");
            }
            if (!AppData.K) {
                o.a(this, "screenVideo", "videoImmersiveMode");
            }
        }
        if (this.u.a("screenAudio") != null) {
            g.b();
            Preference preferenceA8 = this.u.a("gameAudioEnabled");
            if (preferenceA8 != null) {
                preferenceA8.g = this;
            }
        }
        if (this.u.a("screenGameDataManager") != null) {
            PathPreference pathPreference = (PathPreference) this.u.a("pathGameDataExport");
            this.F = pathPreference;
            if (pathPreference != null) {
                pathPreference.a(this, this.y);
            }
            PathPreference pathPreference2 = (PathPreference) this.u.a("pathGameDataImport");
            this.E = pathPreference2;
            boolean z = true;
            if (pathPreference2 != null) {
                pathPreference2.a(this, this.y);
                this.E.i0 = true;
            }
            Preference preferenceA9 = this.u.a("actionGameDataRevert");
            this.G = preferenceA9;
            if (preferenceA9 != null) {
                preferenceA9.g = this;
                File fileK = AppData.k(this);
                if (fileK == null || !fileK.exists()) {
                    preference = this.G;
                    z = false;
                } else {
                    preference = this.G;
                }
                preference.e(z);
            }
        }
        if (this.u.a("screenFileManager") != null) {
            g.b();
            Preference preferenceA10 = this.u.a("actionClearTempFiles");
            if (preferenceA10 != null) {
                preferenceA10.g = this;
            }
            Preference preferenceA11 = this.u.a("actionReloadAssets");
            if (preferenceA11 != null) {
                preferenceA11.g = this;
            }
        }
        if (this.u.a("screenPluginManager") != null) {
            g.b();
            Preference preferenceA12 = this.u.a("actionPluginInstall");
            if (preferenceA12 != null) {
                preferenceA12.g = this;
            }
            Preference preferenceA13 = this.u.a("actionPluginUninstall");
            if (preferenceA13 != null) {
                preferenceA13.g = this;
            }
        }
        Preference preferenceA14 = this.u.a("actionUserName");
        if (preferenceA14 != null) {
            String string = getString(R.string.actionUserNameDefault_summary);
            String strU = this.y.u();
            if (!TextUtils.isEmpty(strU)) {
                string = strU;
            }
            preferenceA14.a((CharSequence) string);
            g.b();
        }
        if (preferenceScreen == null || !this.B) {
            return;
        }
        PreferenceCategory preferenceCategory = (PreferenceCategory) this.u.a("categoryData");
        if (preferenceCategory != null) {
            preferenceScreen.b((Preference) preferenceCategory);
            preferenceScreen.h();
        }
        PreferenceCategory preferenceCategory2 = (PreferenceCategory) this.u.a("categoryOther");
        if (preferenceCategory2 != null) {
            preferenceScreen.b((Preference) preferenceCategory2);
            preferenceScreen.h();
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        File fileK;
        Intent intent;
        String str;
        String str2 = preference.n;
        g.b();
        if (str2.equals("actionReloadAssets")) {
            this.x.B.edit().putInt("assetVersion", 0).apply();
            startActivity(new Intent(this, (Class<?>) EntryActivity.class));
            finish();
            return true;
        }
        if (str2.equals("actionClearTempFiles")) {
            this.C = false;
            int i = 0;
            while (true) {
                d.c.a.o0.c cVar = this.w;
                if (i >= cVar.h) {
                    break;
                }
                String strA = cVar.a(this, i);
                if (strA != null) {
                    File file = new File(strA);
                    if (file.exists() && file.isDirectory()) {
                        EmuFunctionJni.CB4F6699FDC83ED344FB01B81733EA0424(strA, true);
                        String[] list = file.list();
                        if (list != null) {
                            for (String str3 : list) {
                                if (this.C) {
                                    break;
                                }
                                c.h.e.b.a.a(new File(file, str3));
                            }
                        }
                        if (this.C) {
                            break;
                        }
                    }
                }
                i++;
            }
            a0.a(this, getString(R.string.toast_cleanTempDone));
            return true;
        }
        if (str2.equals("actionUserName")) {
            CharSequence text = getText(R.string.actionUserNamePrefs_title);
            String string = getString(R.string.actionUserNameDefault_summary);
            String strU = this.y.u();
            o.a((Context) this, text, (CharSequence) null, (CharSequence) strU, 1, false, (j1) new e0(this, strU, preference, string));
            return true;
        }
        if (str2.equals("actionResetUserPrefs")) {
            o.a(this, getString(R.string.confirm_title), getString(R.string.actionResetModulePrefs_popupMessage, new Object[]{getString(R.string.moduleName_app_title)}), new f0(this));
            return true;
        }
        if (str2.equals("actionHelp")) {
            o.a(this, this.x, this.y);
            return true;
        }
        if (!str2.equals("actionAbout")) {
            if (str2.equals("actionStateReversePrefs")) {
                EmuFunctionJni.CB08169958E548252C9B16B4729713366D();
                return true;
            }
            if (str2.equals("actionBrowser")) {
                intent = new Intent(this, (Class<?>) BrowserActivity.class);
            } else {
                if (str2.equals("actionPluginInstall")) {
                    c.h.e.b.a.a(this, new File(this.x.m), getString(R.string.menuItem_install), new t(), new c());
                    return true;
                }
                if (str2.equals("actionPluginUninstall")) {
                    if (this.w.j == 0) {
                        a0.a(this, getString(R.string.toast_noPluginFound));
                        return true;
                    }
                    Intent intent2 = new Intent(this, (Class<?>) EmuCloudDelActivity.class);
                    intent2.putExtra("cloudState", EmuFunction.isFullVersion());
                    startActivityForResult(intent2, 4096);
                    return true;
                }
                if (!str2.equals("screenInput")) {
                    if (!str2.equals("actionGameDataRevert") || (fileK = AppData.k(this)) == null || !fileK.exists()) {
                        return true;
                    }
                    o.a(this, getString(R.string.confirm_title), getString(R.string.confirm_gameDataRevertWarning), new d0(this, fileK));
                    return true;
                }
                intent = new Intent(this, (Class<?>) SettingsInputActivity.class);
            }
            startActivity(intent);
            return true;
        }
        String string2 = getString(R.string.actionAbout_title);
        String string3 = getString(R.string.actionAbout_message);
        String string4 = getString(R.string.actionAbout_version);
        String string5 = getString(R.string.actionAbout_changelog);
        String strE = AppData.e();
        AppData appData = this.x;
        String string6 = getString(R.string.actionAbout_verinfo, new Object[]{appData.k, Integer.valueOf(appData.l), Integer.valueOf(this.w.q)});
        if (strE != null && this.y.u().equals(strE)) {
            StringBuilder sbA = d.a.a.a.a.a("\n\nApp Market: ");
            sbA.append(getPackageManager().getInstallerPackageName(getPackageName()));
            String string7 = sbA.toString();
            StringBuilder sbA2 = d.a.a.a.a.a("\nApp SM: ");
            sbA2.append(AppData.a(this));
            String string8 = sbA2.toString();
            StringBuilder sbA3 = d.a.a.a.a.a("\nApp SS: ");
            sbA3.append(AppData.b(this));
            String string9 = sbA3.toString();
            try {
                ZipFile zipFile = new ZipFile(getPackageCodePath());
                long crc = zipFile.getEntry("classes.dex").getCrc();
                Long.toHexString(crc);
                str = "\nDEXC1 : " + Long.toHexString(crc);
                try {
                    ZipEntry entry = zipFile.getEntry("classes2.dex");
                    if (entry != null) {
                        long crc2 = entry.getCrc();
                        Long.toHexString(crc2);
                        str = str + "\nDEXC2 : " + Long.toHexString(crc2);
                    }
                    ZipEntry entry2 = zipFile.getEntry("classes3.dex");
                    if (entry2 != null) {
                        long crc3 = entry2.getCrc();
                        Long.toHexString(crc3);
                        str = str + "\nDEXC3 : " + Long.toHexString(crc3);
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (IOException e3) {
                e = e3;
                str = null;
            }
            String str4 = d.b.a.a.b.d.f1881c.a(this, e.a) == 0 ? "\nApp Google: true" : "\nApp Google: false";
            String strB = "";
            if (d.c.a.m0.c.a().a) {
                StringBuilder sbA4 = d.a.a.a.a.a("", "\nD-D : ");
                sbA4.append(d.c.a.m0.c.a().f2491b);
                strB = sbA4.toString();
            }
            if (d.c.a.m0.d.e().a) {
                StringBuilder sbA5 = d.a.a.a.a.a(strB, "\nD-E : ");
                sbA5.append(d.c.a.m0.d.e().f2495b);
                strB = sbA5.toString();
            }
            if (d.c.a.m0.e.a(this) == null) {
                throw null;
            }
            d.c.a.m0.b bVarC = d.c.a.m0.b.c(this);
            if (bVarC.f2480b != null) {
                strB = d.a.a.a.a.b(strB, "\nDef0 : true");
            }
            if (bVarC.f2481c != null) {
                strB = d.a.a.a.a.b(strB, "\nDef1: true");
            }
            if (bVarC.f2482d != null) {
                strB = d.a.a.a.a.b(strB, "\nDef2: true");
            }
            if (bVarC.f2483e != null) {
                strB = d.a.a.a.a.b(strB, "\nDef3: true");
            }
            if (bVarC.f != null) {
                strB = d.a.a.a.a.b(strB, "\nDef4: true");
            }
            if (bVarC.g != null) {
                strB = d.a.a.a.a.b(strB, "\nDef5: true");
            }
            if (bVarC.h != null) {
                strB = d.a.a.a.a.b(strB, "\nDef6: true");
            }
            if (bVarC.i != null) {
                strB = d.a.a.a.a.b(strB, "\nDef7: true");
            }
            if (bVarC.j != null) {
                strB = d.a.a.a.a.b(strB, "\nDef8: true");
            }
            StringBuilder sbA6 = d.a.a.a.a.a("\n\nNative Engine Info:");
            sbA6.append(EmuFunctionJni.CBF405070E66047F70DFDC61F282A47564("classicboy"));
            String string10 = sbA6.toString();
            StringBuilder sb = new StringBuilder();
            sb.append(string6);
            sb.append(string7);
            sb.append("\nApp ID: com.portableandroid.classicboy");
            sb.append("\nApp Build: 20200724-12:17:12");
            sb.append(string8);
            d.a.a.a.a.a(sb, string9, str4, str, strB);
            sb.append(string10);
            StringBuilder sbA7 = d.a.a.a.a.a(sb.toString(), "\n\n");
            sbA7.append(o.c());
            string6 = sbA7.toString();
        }
        g0 g0Var = new g0(this, string4, string6);
        new AlertDialog.Builder(this).setTitle(string2).setMessage(string3).setNegativeButton((CharSequence) null, (DialogInterface.OnClickListener) null).setNeutralButton(string4, g0Var).setPositiveButton(string5, g0Var).create().show();
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(this.A ? -1 : 0, new Intent());
        super.finish();
    }

    public final void k() throws Throwable {
        this.w.b(this, "classicboy.cfg");
        AppData appData = new AppData(this);
        this.x = appData;
        this.y = new UserPrefs(this, appData);
        this.A = true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        super.onActivityResult(i, i2, intent);
        g.b();
        if (i == 4096 && i2 == -1) {
            k();
        }
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.v = d.c.a.s0.a.a();
        this.w = d.c.a.o0.c.s();
        if (this.v.h) {
            Controller controller = Controller.getInstance(this);
            this.D = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.D);
        }
        this.A = false;
        this.B = getIntent().getBooleanExtra("isSettingHack", false);
        AppData appData = new AppData(this);
        this.x = appData;
        this.y = new UserPrefs(this, appData);
        this.z = j.a(this);
        a((String) null, R.xml.preferences_settings);
        if (bundle != null) {
            this.I = bundle.getStringArrayList("KEY_DATA_IMPORT_LIST");
            this.H = bundle.getString("KEY_DATA_IMPORT_FILE");
        }
        if (this.I == null) {
            this.I = new ArrayList<>();
            this.H = null;
        }
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.D;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.D;
        if (controller != null) {
            controller.onPause();
        }
        j.a(this).unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        SharedPreferences sharedPreferencesA = j.a(this);
        a(this.y);
        sharedPreferencesA.registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.D;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.H != null) {
            bundle.putStringArrayList("KEY_DATA_IMPORT_LIST", this.I);
            bundle.putString("KEY_DATA_IMPORT_FILE", this.H);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str.equals("navigationMode") || str.equals("localeOverride")) {
            this.A = true;
            finishAffinity();
            startActivity(new Intent(this, (Class<?>) EntryActivity.class));
        } else if (str.equals("gameDataLocation")) {
            this.z.getString("gameDataLocation", "external");
            g.b();
        } else {
            UserPrefs userPrefs = new UserPrefs(this, this.x);
            this.y = userPrefs;
            a(userPrefs);
        }
    }
}
