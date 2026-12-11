package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.LabeledIntent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.action.IabHelper;
import com.portableandroid.classicboy.preference.PathPreference;
import com.portableandroid.classicboy.preference.PlayerMapPreference;
import com.portableandroid.classicboy.preference.ResumePreference;
import com.portableandroid.classicboy.preference.TogglePreference;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.h0;
import d.c.a.i;
import d.c.a.j;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.c1;
import d.c.a.v0.l1;
import d.c.a.v0.m;
import d.c.a.v0.n;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EmuMenuActivity extends d.c.a.k0.b implements Preference.e, SharedPreferences.OnSharedPreferenceChangeListener, PlayerMapPreference.b, d.c.a.n0.a.e, d.c.a.k0.c.e {
    public d.c.a.m0.b A;
    public PathPreference B;
    public TogglePreference C;
    public CheckBoxPreference D;
    public ProgressDialog E;
    public PreferenceGroup F;
    public ArrayDeque<String> G;
    public ArrayList<String> H;
    public Map<String, String> I;
    public h0 J;
    public int K;
    public long L;
    public boolean M;
    public String N;
    public int O;
    public d.c.a.s0.a w;
    public d.c.a.o0.c x;
    public String v = null;
    public AppData y = null;
    public UserPrefs z = null;
    public Controller P = null;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f1745b;

        public a(EmuMenuActivity emuMenuActivity, Runnable runnable) {
            this.f1745b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Thread(this.f1745b, "RomExtractorThread").start();
        }
    }

    public class b implements b1 {
        public b() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                try {
                    Log.d(EmuFunctionJni.LOG_TAG, "IAB trigger ...");
                    EmuFunction.actionTrigger();
                    EmuMenuActivity.this.y = new AppData(EmuMenuActivity.this);
                    EmuMenuActivity.this.z = new UserPrefs(EmuMenuActivity.this, EmuMenuActivity.this.y);
                } catch (NumberFormatException unused) {
                    d.c.a.v0.g.b();
                    EmuMenuActivity.this.J.a(false);
                }
            }
        }
    }

    public class c implements c1 {
        public c() {
        }

        @Override // d.c.a.v0.c1
        public void a() throws Throwable {
            EmuMenuActivity.this.b(true, (String) null);
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
            d.c.a.v0.g.b();
            Map<String, String> map = EmuMenuActivity.this.I;
            if (map != null) {
                try {
                    EmuMenuActivity.this.b(true, ((String[]) map.keySet().toArray(new String[0]))[i]);
                } catch (IndexOutOfBoundsException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e(EmuMenuActivity emuMenuActivity) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    public class f implements DialogInterface.OnCancelListener {
        public f(EmuMenuActivity emuMenuActivity) {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            Log.w(EmuFunctionJni.LOG_TAG, "PROGRESS BACK CANCEL!");
            q1.a = true;
            n.e();
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f1747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d.c.a.o0.c f1748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f1750e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ String g;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EmuMenuActivity emuMenuActivity = EmuMenuActivity.this;
                ProgressDialog progressDialog = emuMenuActivity.E;
                if (progressDialog != null) {
                    progressDialog.setMessage(emuMenuActivity.getString(R.string.toast_launchingEmulator));
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EmuMenuActivity.this.getWindow().clearFlags(128);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f1753b;

            public c(String str) {
                this.f1753b = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                StringBuilder sbA = d.a.a.a.a.a("Return file=");
                sbA.append(this.f1753b);
                Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
                g gVar = g.this;
                EmuMenuActivity.this.a(gVar.f1750e, gVar.f, false, true, gVar.g);
            }
        }

        public class d implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f1755b;

            public d(String str) {
                this.f1755b = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                StringBuilder sbA = d.a.a.a.a.a("Return file=");
                sbA.append(this.f1755b);
                Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
                g gVar = g.this;
                EmuMenuActivity.this.a(this.f1755b, gVar.f, false, true, gVar.g);
                ProgressDialog progressDialog = EmuMenuActivity.this.E;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                    EmuMenuActivity.this.E = null;
                }
            }
        }

        public g(n nVar, d.c.a.o0.c cVar, String str, String str2, boolean z, String str3) {
            this.f1747b = nVar;
            this.f1748c = cVar;
            this.f1749d = str;
            this.f1750e = str2;
            this.f = z;
            this.g = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<String> arrayList;
            String strA;
            EmuMenuActivity emuMenuActivity;
            Runnable dVar;
            q1.b(EmuMenuActivity.this);
            if (this.f1747b.f2730e) {
                try {
                    arrayList = this.f1748c.b().b().h;
                } catch (NullPointerException e2) {
                    e2.printStackTrace();
                    arrayList = null;
                }
                strA = this.f1747b.a(this.f1749d, arrayList, false);
                EmuMenuActivity.this.O = this.f1747b.u;
            } else {
                strA = EmuFunctionJni.CB709CA1F4697B9F8823DFA415A9A043C8(this.f1750e, this.f1749d, this.f1748c.g());
            }
            EmuMenuActivity.this.setRequestedOrientation(-1);
            if (strA != null) {
                EmuMenuActivity.this.runOnUiThread(new a());
            }
            if (strA == null) {
                EmuMenuActivity.this.runOnUiThread(new b());
                if (q1.a) {
                    a0.a(EmuMenuActivity.this, R.string.toast_operationCancelled, new Object[0]);
                } else {
                    a0.a(EmuMenuActivity.this, R.string.toast_operationFailed, new Object[0]);
                }
                emuMenuActivity = EmuMenuActivity.this;
                dVar = new c(strA);
            } else {
                emuMenuActivity = EmuMenuActivity.this;
                dVar = new d(strA);
            }
            emuMenuActivity.runOnUiThread(dVar);
        }
    }

    public class h extends AsyncTask<Integer, String, String> {
        public ProgressDialog a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1760e;

        public h(boolean z, boolean z2, boolean z3, int i) {
            this.f1757b = z;
            this.f1758c = z2;
            this.f1759d = z3;
            this.f1760e = i;
        }

        @Override // android.os.AsyncTask
        public String doInBackground(Integer[] numArr) {
            Integer[] numArr2 = numArr;
            boolean z = numArr2[0].intValue() != 0;
            boolean z2 = numArr2[1].intValue() != 0;
            boolean z3 = numArr2[2].intValue() != 0;
            int iIntValue = numArr2[3].intValue();
            if (!z) {
                return null;
            }
            if (z2 || z3) {
                return EmuMenuActivity.a(EmuMenuActivity.this, z2, z3, iIntValue);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public void onCancelled(String str) {
        }

        /* JADX WARN: Code duplicated, block: B:25:0x016e  */
        /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            Intent intentCreateChooser;
            EmuMenuActivity emuMenuActivity;
            ProgressDialog progressDialog;
            String str2 = str;
            byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(7)];
            EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, EmuMenuActivity.this.y.h ? 11 : 7);
            String str3 = new String(bArr);
            d.c.a.v0.g.b();
            String strF = EmuMenuActivity.this.x.f();
            EmuMenuActivity emuMenuActivity2 = EmuMenuActivity.this;
            String strB = emuMenuActivity2.z.b(emuMenuActivity2.x.b().e());
            String strA = d.a.a.a.a.a("[", strF, "]");
            if (!strF.equals(strB)) {
                strA = strA + "[" + strB + "]";
            }
            if (str2 != null) {
                StringBuilder sbA = d.a.a.a.a.a(strA);
                sbA.append(q1.c(EmuMenuActivity.this.z.f1848b));
                String string = sbA.toString();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                if (AppData.N) {
                    Uri uriA = FileProvider.a(EmuMenuActivity.this, "com.portableandroid.classicboy.fileprovider").a(new File(str2));
                    arrayList.add(uriA);
                    EmuMenuActivity emuMenuActivity3 = EmuMenuActivity.this;
                    emuMenuActivity3.grantUriPermission(emuMenuActivity3.getPackageName(), uriA, 1);
                } else {
                    arrayList.add(Uri.parse("file://" + str2));
                }
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", str3, null));
                intent.putExtra("android.intent.extra.SUBJECT", "Send email...");
                List<ResolveInfo> listQueryIntentActivities = EmuMenuActivity.this.getPackageManager().queryIntentActivities(intent, 0);
                ArrayList arrayList2 = new ArrayList();
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    Intent intent2 = new Intent("android.intent.action.SEND_MULTIPLE");
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                    intent2.putExtra("android.intent.extra.EMAIL", new String[]{str3});
                    intent2.putExtra("android.intent.extra.SUBJECT", string);
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    arrayList2.add(new LabeledIntent(intent2, resolveInfo.activityInfo.packageName, resolveInfo.loadLabel(EmuMenuActivity.this.getPackageManager()), resolveInfo.icon));
                }
                if (!arrayList2.isEmpty()) {
                    intentCreateChooser = Intent.createChooser((Intent) arrayList2.remove(arrayList2.size() - 1), "Send email...");
                    intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList2.toArray(new LabeledIntent[arrayList2.size()]));
                    emuMenuActivity = EmuMenuActivity.this;
                }
                q1.c(EmuMenuActivity.this);
                progressDialog = this.a;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
            }
            Intent intent3 = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", str3, null));
            intent3.putExtra("android.intent.extra.SUBJECT", strA);
            emuMenuActivity = EmuMenuActivity.this;
            intentCreateChooser = Intent.createChooser(intent3, "Send email...");
            emuMenuActivity.startActivity(intentCreateChooser);
            q1.c(EmuMenuActivity.this);
            progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            q1.b(EmuMenuActivity.this);
            if (this.f1757b) {
                if (this.f1758c || this.f1759d) {
                    ProgressDialog progressDialogShow = ProgressDialog.show(EmuMenuActivity.this, "", EmuMenuActivity.this.getString(R.string.actionIssueReport_attachmentCreating), true, false);
                    this.a = progressDialogShow;
                    progressDialogShow.setCanceledOnTouchOutside(false);
                }
            }
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
        }
    }

    public static /* synthetic */ String a(EmuMenuActivity emuMenuActivity, boolean z, boolean z2, int i) throws Throwable {
        File file;
        File file2;
        StringBuilder sbA;
        String str;
        if (emuMenuActivity == null) {
            throw null;
        }
        String str2 = AppData.f(emuMenuActivity) + "/issue_report_data";
        File file3 = new File(str2);
        if (file3.exists()) {
            c.h.e.b.a.a(file3);
        }
        file3.mkdirs();
        String str3 = str2 + "/" + q1.c(AppData.o(emuMenuActivity));
        StringBuilder sbA2 = d.a.a.a.a.a(str3, "/");
        sbA2.append(q1.c(emuMenuActivity.x.c(emuMenuActivity)));
        String string = sbA2.toString();
        if (z) {
            File file4 = new File(AppData.i(emuMenuActivity));
            File file5 = new File(d.a.a.a.a.a(str3, "/", "cores_info.cfg"));
            try {
                e.a.a.a.a.a(file4, file5);
                d.c.a.s0.b bVar = new d.c.a.s0.b(file5.getAbsolutePath());
                bVar.a("INFO", "cores", d.c.a.o0.c.s().f());
                bVar.a("INFO", "Brand", Build.BRAND);
                bVar.a("INFO", "Manufacture", Build.MANUFACTURER);
                bVar.a("INFO", "Product", Build.PRODUCT);
                bVar.a("INFO", "Model", Build.MODEL);
                bVar.a("INFO", "Device", Build.DEVICE);
                bVar.a("INFO", "Hardware", Build.HARDWARE);
                bVar.b();
            } catch (IOException e2) {
                e2.printStackTrace();
                d.c.a.v0.g.a("CBLOG_WARNING", "Copy cores info file error!");
            }
            File file6 = new File(d.a.a.a.a.a(string, "/", "core_settings.cfg"));
            if (!file6.exists()) {
                c.h.e.b.a.a(file6.getAbsolutePath());
            }
            d.c.a.s0.b bVar2 = new d.c.a.s0.b(file6.getAbsolutePath());
            bVar2.a();
            String strF = d.c.a.o0.c.s().f();
            d.c.a.s0.b.c cVar = new d.c.a.s0.b.c("INFO");
            cVar.a("core", strF);
            cVar.a("game", emuMenuActivity.z.f1848b);
            bVar2.a(cVar);
            d.c.a.s0.b.c cVar2 = new d.c.a.s0.b.c("SETTINGS");
            UserPrefs userPrefs = emuMenuActivity.z;
            if (userPrefs == null) {
                throw null;
            }
            HashMap map = new HashMap();
            Map<String, ?> all = userPrefs.x0.getAll();
            String strB = d.a.a.a.a.b(strF, "_recentGame");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith(strF + "_") && !key.endsWith("_CurrentGame") && !key.endsWith("_GameDir") && !key.endsWith("_romRunningPath") && !key.endsWith("_lastRom") && !key.endsWith("_lastRomId") && !key.startsWith(strB)) {
                    map.put(key, entry.getValue().toString());
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                cVar2.a((String) entry2.getKey(), (String) entry2.getValue());
            }
            bVar2.a(cVar2);
            bVar2.b();
        }
        if (z2) {
            String strA = d.a.a.a.a.a(string, "/", "saves");
            UserPrefs userPrefs2 = emuMenuActivity.z;
            if (i == 0) {
                file = new File(userPrefs2.B0);
                file2 = new File(d.a.a.a.a.a(new StringBuilder(), emuMenuActivity.z.B0, ".png"));
                sbA = d.a.a.a.a.a(strA, "/");
                str = "auto";
            } else {
                int i2 = i - 1;
                file = new File(userPrefs2.d(emuMenuActivity.x.k, i2));
                file2 = new File(emuMenuActivity.z.d(emuMenuActivity.x.k, i2) + ".png");
                sbA = d.a.a.a.a.a(strA, "/");
                str = "slots";
            }
            sbA.append(str);
            String string2 = sbA.toString();
            if (file.exists()) {
                try {
                    File file7 = new File(string2, file.getName());
                    File file8 = new File(string2, file2.getName());
                    e.a.a.a.a.a(file, file7);
                    e.a.a.a.a.a(file2, file8);
                } catch (IOException e3) {
                    e3.printStackTrace();
                    d.c.a.v0.g.a("CBLOG_WARNING", "Copy save file error!");
                }
            }
        }
        File file9 = new File(AppData.f(emuMenuActivity), "issue_report_data.zip");
        if (file9.exists()) {
            file9.delete();
        }
        int iA = n.a(emuMenuActivity, str3, file9.getAbsolutePath());
        d.c.a.v0.g.b();
        c.h.e.b.a.a(new File(str3));
        if (iA == 0) {
            return file9.getAbsolutePath();
        }
        return null;
    }

    @Override // d.c.a.k0.c.e
    public void a(int i, int i2, KeyEvent keyEvent) {
        PreferenceGroup preferenceGroup;
        int i3;
        d.c.a.v0.g.b();
        if (i <= 0 || (preferenceGroup = this.F) == null || (i3 = i - 1) >= preferenceGroup.q()) {
            return;
        }
        Preference preferenceD = this.F.d(i3);
        if (preferenceD instanceof TogglePreference) {
            ((TogglePreference) preferenceD).d(i2);
        }
    }

    @Override // d.c.a.n0.a.e
    public void a(int i, int i2, boolean z, boolean z2, boolean z3, int i3) {
        if (i == 1) {
            d.c.a.v0.g.b();
            if (i2 == -1) {
                h hVar = new h(z, z2, z3, i3);
                hVar.execute(Integer.valueOf(hVar.f1757b ? 1 : 0), Integer.valueOf(hVar.f1758c ? 1 : 0), Integer.valueOf(hVar.f1759d ? 1 : 0), Integer.valueOf(hVar.f1760e));
            }
        }
    }

    public final void a(ResumePreference resumePreference, File file) {
        long jLastModified = file.lastModified();
        if (jLastModified != 0) {
            resumePreference.a((CharSequence) SimpleDateFormat.getDateTimeInstance().format(new Date(jLastModified)));
        }
    }

    public final void a(boolean z, String str) throws Throwable {
        int i;
        StringBuilder sbA;
        int i2;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        String str2 = this.z.f1848b;
        if (str2 == null || !d.a.a.a.a.b(str2)) {
            d.c.a.v0.g.a("CBLOG_ERROR", "ROM does not exist: '" + str2 + "'");
            if (m.a()) {
                String str3 = m.f2725b;
                d.c.a.s0.b bVar = m.a;
                if (bVar != null) {
                    bVar.a("OPEN_ROM", "fail_crash", str3);
                    m.a.b();
                }
            }
            a0.a(this, getString(R.string.toast_operationFailed, new Object[0]));
            return;
        }
        n nVar = new n(this, this.z, new File(str2), true);
        if (!nVar.m) {
            a(str2, z, false, true, str);
            return;
        }
        if (cVarS == null) {
            throw null;
        }
        try {
            i = cVarS.a.get(cVarS.k).b().f2511e;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            i = 0;
        }
        if (i == 1) {
            a(str2, z, false, true, str);
            return;
        }
        if (nVar.n && cVarS.j() != 0) {
            a(str2, z, false, true, str);
            return;
        }
        if (nVar.m && !nVar.d()) {
            a0.a(this, getString(R.string.toast_extractorMemoryFail));
            return;
        }
        String strB = cVarS.b(this);
        File file = new File(strB);
        file.mkdirs();
        if (!file.isDirectory()) {
            a0.a(this, getString(R.string.toast_fileWriteError));
            return;
        }
        String string = getString(R.string.fileExtractor_message);
        q1.a((Context) this);
        d.c.a.v0.g.b();
        if (!nVar.o || nVar.i < q1.a((Context) this)) {
            if (nVar.g >= 62914560) {
                sbA = d.a.a.a.a.a(string);
                i2 = R.string.confirm_extractorWarning1;
            }
            getWindow().setFlags(128, 128);
            ProgressDialog progressDialogShow = ProgressDialog.show(this, "", string, true, true);
            this.E = progressDialogShow;
            progressDialogShow.setCanceledOnTouchOutside(false);
            this.E.setOnCancelListener(new f(this));
            new Handler().postDelayed(new a(this, new g(nVar, cVarS, strB, str2, z, str)), 0L);
        }
        sbA = d.a.a.a.a.a(string);
        i2 = R.string.confirm_extractorWarning2;
        sbA.append(getString(i2));
        string = sbA.toString();
        getWindow().setFlags(128, 128);
        ProgressDialog progressDialogShow2 = ProgressDialog.show(this, "", string, true, true);
        this.E = progressDialogShow2;
        progressDialogShow2.setCanceledOnTouchOutside(false);
        this.E.setOnCancelListener(new f(this));
        new Handler().postDelayed(new a(this, new g(nVar, cVarS, strB, str2, z, str)), 0L);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    public boolean a(String str, boolean z, boolean z2, boolean z3, String str2) throws Throwable {
        Intent intent;
        int i;
        boolean z4;
        DialogInterface.OnClickListener cVar;
        AlertDialog.Builder singleChoiceItems;
        boolean z5 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        d.c.a.v0.g.b();
        ProgressDialog progressDialog = null;
        boolean z6 = true;
        if (!z2) {
            if (z3) {
                ArrayList<d.c.a.q0.e> arrayList = d.c.a.o0.e.f2541e;
                if (arrayList != null) {
                    d.c.a.g gVar = new d.c.a.g(this, str, z, str2);
                    File file = new File(str);
                    int size = arrayList.size();
                    int i2 = 0;
                    boolean z7 = false;
                    while (i2 < size) {
                        d.c.a.q0.e eVar = arrayList.get(i2);
                        eVar.f2587e.clear();
                        boolean zA = eVar.a(file, eVar.k);
                        if (zA) {
                            ProgressDialog progressDialog2 = this.E;
                            if (progressDialog2 != null) {
                                progressDialog2.dismiss();
                                this.E = progressDialog;
                            }
                            UserPrefs userPrefs = this.z;
                            if (!eVar.f2587e.isEmpty()) {
                                eVar.n = gVar;
                                int size2 = eVar.f2587e.size();
                                String[] strArr = new String[size2];
                                for (int i3 = 0; i3 < size2; i3++) {
                                    strArr[i3] = eVar.f2587e.get(i3).a.getName();
                                }
                                String str3 = eVar.a;
                                String str4 = eVar.f2584b;
                                if (eVar.h == z6) {
                                    cVar = new d.c.a.q0.a(eVar, str3, userPrefs, this);
                                    eVar.f.clear();
                                    int size3 = eVar.f2587e.size();
                                    boolean[] zArr = new boolean[size3];
                                    int i4 = 0;
                                    while (i4 < size3) {
                                        zArr[i4] = z6;
                                        eVar.f.add(Integer.valueOf(i4));
                                        i4++;
                                        z6 = true;
                                    }
                                    singleChoiceItems = new AlertDialog.Builder(this).setTitle(str4).setMultiChoiceItems(strArr, zArr, new d.c.a.q0.b(eVar));
                                } else {
                                    cVar = new d.c.a.q0.c(eVar, str3, userPrefs, this);
                                    eVar.m = 0;
                                    singleChoiceItems = new AlertDialog.Builder(this).setTitle(str4).setSingleChoiceItems(strArr, 0, new d.c.a.q0.d(eVar));
                                }
                                singleChoiceItems.setNegativeButton(R.string.confirmButtonSkip, cVar).setPositiveButton(android.R.string.ok, cVar).show();
                            }
                            z7 = zA;
                            break;
                        }
                        i2++;
                        progressDialog = null;
                        z6 = true;
                        z7 = zA;
                    }
                    if (z7) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    return false;
                }
            }
            new File(this.z.J0).mkdirs();
            new File(this.z.K0).mkdirs();
            new File(this.z.L0).mkdirs();
            UserPrefs userPrefs2 = this.z;
            if (userPrefs2 == null) {
                throw null;
            }
            d.a.a.a.a.a(userPrefs2.x0, d.c.a.o0.c.s().f() + "_romRunningPath", str);
            a0.a(this, getString(R.string.toast_launchingEmulator, new Object[0]));
        }
        if (this.w.f2599d) {
            d.c.a.o0.c cVar2 = this.x;
            if (cVar2 == null) {
                throw null;
            }
            try {
                z5 = cVar2.a.get(cVar2.k).q;
            } catch (IndexOutOfBoundsException e2) {
                e2.printStackTrace();
            }
            if (z5) {
                intent = new Intent(this, (Class<?>) GameProActivity.class);
                i = 1025;
                SharedPreferences sharedPreferences = this.y.B;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().commit();
                }
                this.z.F();
            } else {
                intent = new Intent(this, (Class<?>) GameActivity.class);
                i = 1024;
            }
        } else {
            intent = new Intent(this, (Class<?>) GameActivity.class);
            i = 1024;
        }
        intent.putExtra("romPath", str);
        intent.putExtra("isRestarting", z);
        intent.putExtra("isSettingHack", z2);
        intent.putExtra("menuState", this.L);
        intent.putExtra("subsystem", str2);
        d.c.a.j0.f fVar = d.c.a.o0.e.f2540d;
        if (fVar != null) {
            if (this.z.w()) {
                String strS = this.z.s();
                this.v = strS;
                if (TextUtils.isEmpty(strS)) {
                    this.v = null;
                }
            } else {
                this.v = null;
            }
            intent.putExtra("cheatSettings", fVar);
            intent.putExtra("cheatArgs", this.v);
        }
        startActivityForResult(intent, i);
        return true;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    @Override // d.c.a.k0.b
    public void b(String str) throws Throwable {
        Preference preferenceA;
        boolean z;
        EmuMenuActivity emuMenuActivity;
        d.c.a.s0.b bVar;
        d.c.a.o0.c cVar;
        String str2;
        String str3;
        String[] strArrSplit;
        EmuMenuActivity emuMenuActivity2;
        String str4;
        String str5;
        UserPrefs userPrefs;
        d.c.a.s0.b bVar2;
        d.c.a.o0.c cVar2;
        String str6;
        String str7;
        String str8;
        UserPrefs userPrefs2;
        AppData appData;
        EmuMenuActivity emuMenuActivity3;
        UserPrefs userPrefs3;
        HashMap<String, String> map;
        String strB;
        String strA;
        String strA2;
        Preference preferenceA2;
        EmuMenuActivity emuMenuActivity4 = this;
        d.c.a.v0.g.b();
        if (emuMenuActivity4.u.a("screenEmu") == null) {
            return;
        }
        Preference preferenceA3 = emuMenuActivity4.u.a("actionResume");
        if (preferenceA3 != null) {
            preferenceA3.g = emuMenuActivity4;
        }
        Preference preferenceA4 = emuMenuActivity4.u.a("actionRestart");
        if (preferenceA4 != null) {
            preferenceA4.g = emuMenuActivity4;
        }
        Preference preferenceA5 = emuMenuActivity4.u.a("recent10Games");
        if (preferenceA5 != null) {
            preferenceA5.g = emuMenuActivity4;
        }
        Preference preferenceA6 = emuMenuActivity4.u.a("screenControllers");
        if (preferenceA6 != null) {
            preferenceA6.g = emuMenuActivity4;
        }
        Preference preferenceA7 = emuMenuActivity4.u.a("screenAdvanced");
        if (preferenceA7 != null) {
            preferenceA7.g = emuMenuActivity4;
        }
        Preference preferenceA8 = emuMenuActivity4.u.a("emuAbout");
        if (preferenceA8 != null) {
            preferenceA8.g = emuMenuActivity4;
        }
        Preference preferenceA9 = emuMenuActivity4.u.a("emuIssueReport");
        if (preferenceA9 != null) {
            preferenceA9.g = emuMenuActivity4;
        }
        String strC = emuMenuActivity4.z.c();
        Preference preferenceA10 = emuMenuActivity4.u.a("applyGameCheats");
        if (preferenceA10 != null) {
            preferenceA10.g = emuMenuActivity4;
        } else if (strC != null && (preferenceA = emuMenuActivity4.u.a(strC)) != null) {
            preferenceA.g = emuMenuActivity4;
        }
        File file = new File(d.a.a.a.a.a(new StringBuilder(), emuMenuActivity4.y.r, "/", "subsystem.cfg"));
        String str9 = ",";
        if (file.isFile() && file.exists()) {
            d.c.a.s0.b bVar3 = new d.c.a.s0.b(file.getAbsolutePath());
            String strA3 = bVar3.a("SubSystem", "entries");
            String strA4 = bVar3.a("SubSystem", "values");
            if (strA3 == null || strA4 == null) {
                z = false;
            } else {
                String[] strArrSplit2 = strA3.split(",");
                String[] strArrSplit3 = strA4.split(",");
                if (strArrSplit2.length != strArrSplit3.length) {
                    z = false;
                } else {
                    emuMenuActivity4.I = new LinkedHashMap();
                    for (int i = 0; i < strArrSplit2.length; i++) {
                        emuMenuActivity4.I.put(strArrSplit3[i], emuMenuActivity4.z.b(strArrSplit2[i]));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            Preference preferenceA11 = emuMenuActivity4.u.a("actionRestartSubsys");
            if (preferenceA11 != null) {
                preferenceA11.g = emuMenuActivity4;
            }
            emuMenuActivity4.x.b().u = true;
        } else {
            o.a(emuMenuActivity4, "categoryEmuOperate", "actionRestartSubsys");
        }
        if (!emuMenuActivity4.z.I.f2447b) {
            PlayerMapPreference playerMapPreference = (PlayerMapPreference) emuMenuActivity4.u.a("playerControllerMap");
            if (playerMapPreference != null) {
                playerMapPreference.a(emuMenuActivity4, emuMenuActivity4.z);
                playerMapPreference.e(true);
                playerMapPreference.i0 = emuMenuActivity4.P;
            }
        } else {
            o.a(emuMenuActivity4, "categoryEmuOperate", "playerControllerMap");
        }
        UserPrefs userPrefs4 = emuMenuActivity4.z;
        emuMenuActivity4.G = userPrefs4.k(userPrefs4.P0);
        emuMenuActivity4.H = new ArrayList<>();
        if (TextUtils.isEmpty(emuMenuActivity4.G.peekFirst()) && (preferenceA2 = emuMenuActivity4.u.a("recent10Games")) != null) {
            preferenceA2.e(false);
        }
        PathPreference pathPreference = (PathPreference) emuMenuActivity4.a("pathSelectedGame", emuMenuActivity4.z.l());
        emuMenuActivity4.B = pathPreference;
        if (pathPreference != null) {
            pathPreference.a(emuMenuActivity4, emuMenuActivity4.z);
        }
        emuMenuActivity4.C = (TogglePreference) emuMenuActivity4.a("applyGameCheats", emuMenuActivity4.z.c());
        emuMenuActivity4.D = (CheckBoxPreference) emuMenuActivity4.a("applyRomFilter", emuMenuActivity4.z.d());
        emuMenuActivity4.F = (PreferenceGroup) emuMenuActivity4.u.a("categoryEmuOperate");
        emuMenuActivity4.u.a("screenControllers");
        emuMenuActivity4.u.a("screenAdvanced");
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        l();
        if (cVarS.l) {
            o.a(emuMenuActivity4, "screenEmu", "categoryEmuPath");
        } else {
            String strL = emuMenuActivity4.z.l();
            PathPreference pathPreference2 = emuMenuActivity4.B;
            if (pathPreference2 != null) {
                pathPreference2.c(strL);
                String strK = emuMenuActivity4.z.k();
                if (TextUtils.isEmpty(strK)) {
                    View viewInflate = getLayoutInflater().inflate(R.layout.custom_toast, (ViewGroup) emuMenuActivity4.findViewById(R.id.custom_toast_container));
                    ((TextView) viewInflate.findViewById(R.id.text)).setText(emuMenuActivity4.getString(R.string.toast_selectGame));
                    Toast toast = new Toast(emuMenuActivity4);
                    toast.setGravity(80, 0, 0);
                    toast.setDuration(1);
                    toast.setView(viewInflate);
                    toast.show();
                }
                emuMenuActivity4.B.e(strK);
                emuMenuActivity4.B.a((CharSequence) strK);
                Preference preferenceA12 = emuMenuActivity4.u.a(strL);
                if (preferenceA12 != null) {
                    preferenceA12.g = emuMenuActivity4;
                }
            } else {
                d.c.a.v0.g.b();
            }
            if (emuMenuActivity4.D != null) {
                ArrayList<String> arrayList = d.c.a.o0.c.s().b().b().h;
                if (arrayList.isEmpty()) {
                    o.a(emuMenuActivity4, "categoryEmuPath", "applyRomFilter");
                } else {
                    boolean zX = emuMenuActivity4.z.x();
                    String strD = emuMenuActivity4.z.d();
                    emuMenuActivity4.D.c(strD);
                    emuMenuActivity4.D.g(zX);
                    emuMenuActivity4.D.a((CharSequence) TextUtils.join(RuntimeHttpUtils.COMMA, arrayList));
                    Preference preferenceA13 = emuMenuActivity4.u.a(strD);
                    if (preferenceA13 != null) {
                        preferenceA13.g = emuMenuActivity4;
                    }
                }
            }
        }
        if (!cVarS.n() || emuMenuActivity4.C == null) {
            String strC2 = emuMenuActivity4.z.c();
            Preference preferenceA14 = emuMenuActivity4.u.a("categoryEmuOperate");
            Preference preferenceA15 = emuMenuActivity4.u.a("applyGameCheats");
            if (preferenceA15 == null) {
                preferenceA15 = emuMenuActivity4.u.a(strC2);
            }
            if ((preferenceA14 instanceof PreferenceGroup) && preferenceA15 != null) {
                PreferenceGroup preferenceGroup = (PreferenceGroup) preferenceA14;
                preferenceGroup.b(preferenceA15);
                preferenceGroup.h();
            }
            emuMenuActivity4.C = null;
        } else {
            boolean zW = emuMenuActivity4.z.w();
            emuMenuActivity4.C.c(emuMenuActivity4.z.c());
            emuMenuActivity4.C.g(zW);
        }
        if (!new File(d.a.a.a.a.a(new StringBuilder(), emuMenuActivity4.y.y, "/about.txt")).exists()) {
            o.a(emuMenuActivity4, "categoryEmuOthers", "emuAbout");
        }
        AppData appData2 = emuMenuActivity4.y;
        UserPrefs userPrefs5 = emuMenuActivity4.z;
        String str10 = "builtInFile";
        d.c.a.o0.e.a.clear();
        d.c.a.o0.e.f2540d = null;
        d.c.a.o0.e.f2541e = null;
        d.c.a.o0.c cVarS2 = d.c.a.o0.c.s();
        AppData.h();
        AppData.g();
        String strA5 = appData2.a();
        File file2 = new File(strA5);
        if (file2.isFile() && file2.exists()) {
            d.c.a.s0.b bVar4 = new d.c.a.s0.b(strA5);
            Iterator<d.c.a.s0.b.c> it = bVar4.f2602c.iterator();
            EmuMenuActivity emuMenuActivity5 = emuMenuActivity4;
            UserPrefs userPrefs6 = userPrefs5;
            while (it.hasNext()) {
                d.c.a.s0.b.c next = it.next();
                String str11 = next.a;
                boolean zEquals = str11.equals("TogglePreference");
                Iterator<d.c.a.s0.b.c> it2 = it;
                UserPrefs userPrefs7 = userPrefs5;
                String str12 = TransferTable.COLUMN_KEY;
                if (zEquals) {
                    if (d.c.a.o0.e.a(next)) {
                        String strA6 = next.a(TransferTable.COLUMN_KEY);
                        String strA7 = d.c.a.o0.e.a(strA6);
                        String strA8 = next.a("defaultValue");
                        userPrefs6.b(strA7, userPrefs6.a(strA7, strA8 != null && strA8.equals("true")));
                        d.c.a.o0.e.a.put(strA6, "boolean");
                    }
                    bVar = bVar4;
                } else {
                    bVar = bVar4;
                    if (str11.equals("ListPreference")) {
                        if (d.c.a.o0.e.a(next)) {
                            strA2 = next.a(TransferTable.COLUMN_KEY);
                            String strA9 = d.c.a.o0.e.a(strA2);
                            String strA10 = next.a("defaultEntryValue");
                            if (strA10 == null) {
                                strA10 = "0";
                            }
                            String strB2 = userPrefs6.b(strA9, strA10);
                            if (strB2.equals(strA10)) {
                                userPrefs6.c(strA9, strB2);
                            }
                            d.c.a.o0.e.a.put(strA2, "String");
                        }
                    } else if (str11.equals("MultiSelectListPreference")) {
                        if (d.c.a.o0.e.a(next)) {
                            strA2 = next.a(TransferTable.COLUMN_KEY);
                            String strA11 = d.c.a.o0.e.a(strA2);
                            String strA12 = next.a("defaultEntryValue");
                            if (strA12 == null) {
                                strA12 = "";
                            }
                            List listAsList = Arrays.asList(strA12.split(str9));
                            String strJoin = listAsList != null ? TextUtils.join("~", listAsList) : "";
                            String strB3 = userPrefs6.b(strA11, strJoin);
                            if (strB3.equals(strJoin)) {
                                userPrefs6.c(strA11, strB3);
                            }
                            d.c.a.o0.e.a.put(strA2, "String");
                        }
                    } else if (str11.equals("CheckboxPreference")) {
                        if (d.c.a.o0.e.a(next)) {
                            String strA13 = next.a(TransferTable.COLUMN_KEY);
                            String strA14 = d.c.a.o0.e.a(strA13);
                            String strA15 = next.a("defaultValue");
                            userPrefs6.b(strA14, userPrefs6.a(strA14, strA15 != null && strA15.equals("true")));
                            d.c.a.o0.e.a.put(strA13, "boolean");
                        }
                    } else if (str11.equals("SeekBarPreference")) {
                        if (d.c.a.o0.e.a(next)) {
                            strA = next.a(TransferTable.COLUMN_KEY);
                            String strA16 = next.a("floatScale");
                            String strA17 = d.c.a.o0.e.a(strA);
                            int iB = c.h.e.b.a.b(next.a("defaultValue"), 50);
                            int iA = userPrefs6.a(strA17, iB);
                            if (iA == iB) {
                                userPrefs6.c(strA17, iA);
                            }
                            if (TextUtils.isEmpty(strA16)) {
                                map = d.c.a.o0.e.a;
                                strB = "int";
                            } else {
                                map = d.c.a.o0.e.a;
                                strB = d.a.a.a.a.b("int|", strA16);
                            }
                            map.put(strA, strB);
                        }
                    } else if (!str11.equals("PathPreference")) {
                        if (str11.equals("CheatSettings")) {
                            d.c.a.o0.e.f2540d = new d.c.a.j0.f();
                            try {
                                int i2 = Integer.parseInt(next.a("profile"));
                                int i3 = Integer.parseInt(next.a("builtInProfile"));
                                int i4 = Integer.parseInt(next.a("cheatTypeBits"));
                                int i5 = Integer.parseInt(next.a("cheatTypeDef"));
                                int i6 = Integer.parseInt(next.a("rawSizeDef"));
                                int i7 = Integer.parseInt(next.a("rawFmtDef"));
                                boolean z2 = Boolean.parseBoolean(next.a("hasBuiltIn"));
                                boolean z3 = Boolean.parseBoolean(next.a("hasRamWritter"));
                                boolean z4 = Boolean.parseBoolean(next.a("hasCreater"));
                                boolean z5 = Boolean.parseBoolean(next.a("isAutoSave"));
                                cVar = cVarS2;
                                try {
                                    boolean z6 = Boolean.parseBoolean(next.a("isCheckCode"));
                                    str2 = str9;
                                    try {
                                        boolean z7 = Boolean.parseBoolean(next.a("hasGameSharkButton"));
                                        String strA18 = next.a(str10);
                                        next.a("autoSavedFile");
                                        String str13 = (!z2 || TextUtils.isEmpty(strA18)) ? null : appData2.t + "/" + next.a(str10);
                                        int i8 = i6 == 32 ? 2 : i6 == 16 ? 1 : 0;
                                        d.c.a.o0.e.f2540d.f2393b = i2;
                                        d.c.a.o0.e.f2540d.f2394c = i3;
                                        d.c.a.o0.e.f2540d.f2395d = i4;
                                        d.c.a.o0.e.f2540d.f2396e = i5;
                                        d.c.a.j0.f fVar = d.c.a.o0.e.f2540d;
                                        fVar.f = i8;
                                        fVar.g = i7;
                                        d.c.a.o0.e.f2540d.i = z2;
                                        d.c.a.o0.e.f2540d.h = z3;
                                        d.c.a.o0.e.f2540d.j = z4;
                                        d.c.a.o0.e.f2540d.k = z5;
                                        d.c.a.o0.e.f2540d.l = z6;
                                        d.c.a.o0.e.f2540d.m = z7;
                                        d.c.a.o0.e.f2540d.n = str13;
                                    } catch (NumberFormatException unused) {
                                        d.c.a.o0.e.f2540d = null;
                                    }
                                } catch (NumberFormatException unused2) {
                                    str2 = str9;
                                    d.c.a.o0.e.f2540d = null;
                                    emuMenuActivity2 = this;
                                    str5 = str10;
                                    userPrefs = userPrefs7;
                                    bVar2 = bVar;
                                    cVar2 = cVar;
                                    str4 = str2;
                                    appData = appData2;
                                    emuMenuActivity3 = emuMenuActivity2;
                                    userPrefs3 = userPrefs;
                                    it = it2;
                                    cVarS2 = cVar2;
                                    bVar4 = bVar2;
                                    userPrefs5 = userPrefs;
                                    str10 = str5;
                                    str9 = str4;
                                    emuMenuActivity5 = emuMenuActivity3;
                                    appData2 = appData;
                                    EmuMenuActivity emuMenuActivity6 = emuMenuActivity2;
                                    userPrefs6 = userPrefs3;
                                    emuMenuActivity4 = emuMenuActivity6;
                                }
                            } catch (NumberFormatException unused3) {
                                cVar = cVarS2;
                            }
                        } else {
                            cVar = cVarS2;
                            str2 = str9;
                            if (str11.equals("IntentFile")) {
                                String strA19 = next.a("intentBios");
                                if (TextUtils.isEmpty(strA19)) {
                                    str3 = str2;
                                    strArrSplit = null;
                                } else {
                                    str3 = str2;
                                    strArrSplit = strA19.split(str3);
                                }
                                if (strArrSplit != null) {
                                    d.c.a.o0.e.f2541e = new ArrayList<>();
                                    String strF = cVar.f();
                                    emuMenuActivity2 = this;
                                    cVar2 = cVar;
                                    String strA20 = cVar2.a(emuMenuActivity2, "bios");
                                    int length = strArrSplit.length;
                                    int i9 = 0;
                                    while (i9 < length) {
                                        d.c.a.s0.b bVar5 = bVar;
                                        d.c.a.s0.b.c cVarA = bVar5.a(strArrSplit[i9]);
                                        if (cVarA != null) {
                                            userPrefs2 = userPrefs7;
                                            d.c.a.q0.e eVar = new d.c.a.q0.e(1, c.h.e.b.a.b(cVarA.a("nameMatchMode"), 0), c.h.e.b.a.a(cVarA.a("isArchive"), false), c.h.e.b.a.b(cVarA.a("choice"), 0), c.h.e.b.a.a(cVarA.a("isSearch"), false), c.h.e.b.a.a(cVarA.a("isRun"), false), d.c.a.o0.e.a(cVarA.a(str12)), userPrefs2.a(cVarA.a("title"), "Select BIOS for " + strF), strA20);
                                            int iB2 = c.h.e.b.a.b(cVarA.a("fileNum"), 0);
                                            int i10 = 0;
                                            while (i10 < iB2) {
                                                int i11 = iB2;
                                                StringBuilder sb = new StringBuilder();
                                                String str14 = str12;
                                                sb.append("archiveName_");
                                                sb.append(i10);
                                                String strA21 = cVarA.a(sb.toString());
                                                String[] strArrSplit4 = !TextUtils.isEmpty(strA21) ? strA21.split(str3) : null;
                                                String strA22 = cVarA.a("targetName_" + i10);
                                                String strA23 = cVarA.a("fileName_" + i10);
                                                String[] strArrSplit5 = !TextUtils.isEmpty(strA23) ? strA23.split(str3) : null;
                                                int iB3 = c.h.e.b.a.b(cVarA.a("fileSize_" + i10), 0);
                                                StringBuilder sb2 = new StringBuilder();
                                                String str15 = str10;
                                                sb2.append("fileCmpSize_");
                                                sb2.append(i10);
                                                int iB4 = c.h.e.b.a.b(cVarA.a(sb2.toString()), 0);
                                                String strA24 = cVarA.a("fileChecksum_" + i10);
                                                eVar.f2586d.add(new d.c.a.q0.e.c(eVar, strArrSplit4, strArrSplit5, iB3, iB4, !TextUtils.isEmpty(strA24) ? strA24.split(str3) : null, strA22));
                                                i10++;
                                                iB2 = i11;
                                                str12 = str14;
                                                str10 = str15;
                                                str3 = str3;
                                            }
                                            str6 = str3;
                                            str7 = str12;
                                            str8 = str10;
                                            d.c.a.o0.e.f2541e.add(eVar);
                                        } else {
                                            str6 = str3;
                                            str7 = str12;
                                            str8 = str10;
                                            userPrefs2 = userPrefs7;
                                        }
                                        i9++;
                                        appData2 = appData2;
                                        strArrSplit = strArrSplit;
                                        str12 = str7;
                                        str10 = str8;
                                        str3 = str6;
                                        bVar = bVar5;
                                        userPrefs7 = userPrefs2;
                                    }
                                    str4 = str3;
                                    str5 = str10;
                                    userPrefs = userPrefs7;
                                    bVar2 = bVar;
                                } else {
                                    emuMenuActivity2 = this;
                                    str4 = str3;
                                    str5 = str10;
                                    userPrefs = userPrefs7;
                                    bVar2 = bVar;
                                    cVar2 = cVar;
                                }
                            }
                            appData = appData2;
                            emuMenuActivity3 = emuMenuActivity2;
                            userPrefs3 = userPrefs;
                        }
                        emuMenuActivity2 = this;
                        str5 = str10;
                        userPrefs = userPrefs7;
                        bVar2 = bVar;
                        cVar2 = cVar;
                        str4 = str2;
                        appData = appData2;
                        emuMenuActivity3 = emuMenuActivity2;
                        userPrefs3 = userPrefs;
                    } else if (d.c.a.o0.e.a(next)) {
                        String strA25 = next.a(TransferTable.COLUMN_KEY);
                        String strA26 = d.c.a.o0.e.a(strA25);
                        String strA27 = next.a("defaultValue");
                        String strA28 = next.a("path");
                        String strA29 = cVarS2.a(emuMenuActivity5, strA27);
                        if (!TextUtils.isEmpty(strA28)) {
                            strA29 = d.a.a.a.a.a(strA29, "/", strA28);
                        }
                        String strB4 = userPrefs6.b(strA26, strA29);
                        if (strB4.equals(strA29)) {
                            userPrefs6.c(strA26, strB4);
                        }
                        map = d.c.a.o0.e.a;
                        strB = "String";
                        strA = strA25;
                        map.put(strA, strB);
                    }
                    it = it2;
                    cVarS2 = cVar2;
                    bVar4 = bVar2;
                    userPrefs5 = userPrefs;
                    str10 = str5;
                    str9 = str4;
                    emuMenuActivity5 = emuMenuActivity3;
                    appData2 = appData;
                    EmuMenuActivity emuMenuActivity7 = emuMenuActivity2;
                    userPrefs6 = userPrefs3;
                    emuMenuActivity4 = emuMenuActivity7;
                }
                str5 = str10;
                userPrefs3 = userPrefs6;
                str4 = str9;
                userPrefs = userPrefs7;
                bVar2 = bVar;
                emuMenuActivity2 = this;
                appData = appData2;
                emuMenuActivity3 = emuMenuActivity5;
                cVar2 = cVarS2;
                it = it2;
                cVarS2 = cVar2;
                bVar4 = bVar2;
                userPrefs5 = userPrefs;
                str10 = str5;
                str9 = str4;
                emuMenuActivity5 = emuMenuActivity3;
                appData2 = appData;
                EmuMenuActivity emuMenuActivity8 = emuMenuActivity2;
                userPrefs6 = userPrefs3;
                emuMenuActivity4 = emuMenuActivity8;
            }
            emuMenuActivity = emuMenuActivity4;
            bVar4.a();
        } else {
            emuMenuActivity = emuMenuActivity4;
        }
        emuMenuActivity.J = new h0(emuMenuActivity, emuMenuActivity.z, emuMenuActivity.y);
        if (TextUtils.isEmpty(getIntent().getStringExtra("intentRom"))) {
            return;
        }
        getIntent().removeExtra("intentRom");
        if (EmuFunction.getNativeThread() == null) {
            emuMenuActivity.b(true, (String) null);
        }
    }

    @Override // com.portableandroid.classicboy.preference.PlayerMapPreference.b
    public void b(boolean z, int i) throws Throwable {
        d.c.a.v0.g.b();
        if (z && i == 1) {
            if (this.y.b()) {
                a(this.M, this.N);
            } else {
                d.c.a.v0.g.a("CBLOG_ERROR", "SD Card not accessible in method onPreferenceClick");
                a0.a(this, getString(R.string.toast_sdInaccessible, new Object[0]));
            }
        }
    }

    public final void b(boolean z, String str) throws Throwable {
        this.M = z;
        this.N = str;
        UserPrefs userPrefs = this.z;
        if ((!userPrefs.I.f2447b) && userPrefs.r()) {
            this.z.I.b();
            if (this.z.z()) {
                PlayerMapPreference playerMapPreference = (PlayerMapPreference) this.u.a("playerControllerMap");
                if (playerMapPreference != null) {
                    playerMapPreference.a(this, this.z);
                    playerMapPreference.g0 = 1;
                    playerMapPreference.q();
                    return;
                }
                return;
            }
        }
        if (this.y.b()) {
            a(z, str);
        } else {
            d.c.a.v0.g.a("CBLOG_ERROR", "SD Card not accessible in method onPreferenceClick");
            a0.a(this, getString(R.string.toast_sdInaccessible, new Object[0]));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) throws Throwable {
        d.c.a.m0.b.C0093b next;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        String str = preference.n;
        if (str.equals("actionResume") && !EmuFunction.isGameRunning()) {
            if (EmuFunction.isFullVersion()) {
                this.A.a(this, this.y, this.z);
                Iterator<d.c.a.m0.b.C0093b> it = this.A.a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while ((next.a & 255) != 3);
                if (next == null) {
                    b(false, (String) null);
                    return true;
                }
                d.c.a.v0.g.b();
                String str2 = next.f2489c;
                i = (next.a & 256) != 0 ? 1 : 0;
                if (str2 != null && i != 0) {
                    a0.a(this, str2);
                }
                return true;
            }
            if (cVarS.p() && cVarS.b().z == 1) {
                d.c.a.o0.c cVarS2 = d.c.a.o0.c.s();
                this.M = false;
                this.N = null;
                if (cVarS2.p()) {
                    UserPrefs userPrefs = this.z;
                    if ((!userPrefs.I.f2447b) && userPrefs.r()) {
                        this.z.I.b();
                        if (this.z.z()) {
                            PlayerMapPreference playerMapPreference = (PlayerMapPreference) this.u.a("playerControllerMap");
                            if (playerMapPreference != null) {
                                playerMapPreference.a(this, this.z);
                                playerMapPreference.g0 = 1;
                                playerMapPreference.q();
                            }
                        } else if (!this.y.b()) {
                            d.c.a.v0.g.a("CBLOG_ERROR", "SD Card not accessible in method onPreferenceClick");
                            a0.a(this, getString(R.string.toast_sdInaccessible, new Object[0]));
                        } else if (cVarS2.b().z != 0) {
                            a(false, (String) null);
                        }
                    } else if (!this.y.b()) {
                        d.c.a.v0.g.a("CBLOG_ERROR", "SD Card not accessible in method onPreferenceClick");
                        a0.a(this, getString(R.string.toast_sdInaccessible, new Object[0]));
                    } else if (cVarS2.b().z != 0) {
                        a(false, (String) null);
                    }
                }
            } else {
                o.a(this, getString(R.string.confirm_title), getString(R.string.confirmApplicationUpgrade), new b());
            }
            return true;
        }
        if (str.equals("actionRestart") && !EmuFunction.isGameRunning()) {
            File file = new File(this.z.B0);
            if (this.z.j() && file.exists()) {
                o.a(this, getText(R.string.confirm_title), getText(R.string.confirmResetGame_message), new c());
            } else {
                b(true, (String) null);
            }
            return true;
        }
        if (str.equals("actionRestartSubsys") && !EmuFunction.isGameRunning()) {
            AlertDialog.Builder items = new AlertDialog.Builder(this).setTitle(R.string.actionRestartSubsys_title).setItems((String[]) this.I.values().toArray(new String[0]), new d());
            items.setNegativeButton(android.R.string.cancel, new e(this));
            items.create().show();
        } else {
            if (str.endsWith("_ApplyGameCheats")) {
                Intent intent = new Intent(this, (Class<?>) CheatsActivity.class);
                d.c.a.j0.f fVar = d.c.a.o0.e.f2540d;
                if (fVar != null) {
                    if (fVar.k) {
                        fVar.o = this.z.D0;
                    }
                    intent.putExtra("cheatSettings", fVar);
                    intent.putExtra("cheatArgs", this.z.s());
                    intent.putExtra("isGameRunning", false);
                    startActivityForResult(intent, 1);
                }
                return true;
            }
            if (str.endsWith("_GameDir")) {
                PathPreference pathPreference = this.B;
                pathPreference.e(pathPreference.c0);
            } else {
                if (str.equals("recent10Games")) {
                    UserPrefs userPrefs2 = this.z;
                    this.G = userPrefs2.k(userPrefs2.P0);
                    this.H.clear();
                    for (int i = 0; i < 10; i++) {
                        String strPollFirst = this.G.pollFirst();
                        if (!TextUtils.isEmpty(strPollFirst)) {
                            this.H.add(strPollFirst);
                        }
                    }
                    if (!this.H.isEmpty()) {
                        int size = this.H.size();
                        String[] strArr = new String[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            strArr[i2] = new File(this.H.get(i2)).getName();
                        }
                        AlertDialog.Builder items2 = new AlertDialog.Builder(this).setTitle(R.string.recentGames_title).setItems(strArr, new i(this));
                        items2.setNegativeButton(android.R.string.cancel, new j(this));
                        items2.create().show();
                    }
                    return true;
                }
                if (str.equals("screenControllers")) {
                    startActivity(new Intent(this, (Class<?>) EmuMenuControllerActivity.class));
                    return true;
                }
                if (str.equals("screenAdvanced")) {
                    startActivity(new Intent(this, (Class<?>) EmuMenuAdvancedActivity.class));
                    return true;
                }
                if (str.equals("emuIssueReport")) {
                    d.c.a.v0.g.b();
                    String string = getString(R.string.actionIssueReport_title);
                    d.c.a.n0.a aVar = new d.c.a.n0.a();
                    Bundle bundle = new Bundle();
                    bundle.putInt("STATE_ID", 1);
                    bundle.putString("STATE_TITLE", string);
                    bundle.putBoolean("STATE_CHECKED", false);
                    aVar.f(bundle);
                    aVar.a(f(), "TAG_REMINDER_FRAGMENT");
                    return true;
                }
                if (str.equals("emuAbout")) {
                    startActivity(new Intent(this, (Class<?>) AboutActivity.class));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    public final File k() {
        File file = new File(this.z.B0);
        File file2 = new File(this.z.C0);
        return (!file.exists() && file2.exists()) ? file2 : file;
    }

    @TargetApi(11)
    public final void l() {
        l1 l1Var;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        PreferenceGroup preferenceGroup = (PreferenceGroup) this.u.a("categoryEmuOperate");
        Preference preferenceC = preferenceGroup.c((CharSequence) "actionRestart");
        Preference preferenceC2 = preferenceGroup.c((CharSequence) "actionRestartSubsys");
        ResumePreference resumePreference = (ResumePreference) preferenceGroup.c((CharSequence) "actionResume");
        resumePreference.b(cVarS.a(this, this.y, cVarS.k));
        String strH = this.z.h();
        if (this.z.j() || (cVarS.p() && cVarS.b().z == 1)) {
            resumePreference.R = true;
        }
        if (!this.z.I.f2447b) {
            PlayerMapPreference playerMapPreference = (PlayerMapPreference) this.u.a("playerControllerMap");
            if (playerMapPreference != null) {
                playerMapPreference.a(this, this.z);
                playerMapPreference.e(true);
                playerMapPreference.i0 = this.P;
                String strA = playerMapPreference.a("");
                playerMapPreference.h0 = strA;
                playerMapPreference.W.a(strA);
                playerMapPreference.r();
            } else if (this.K == 0) {
                super.finish();
                startActivity(getIntent());
            }
        } else {
            o.a(this, "categoryEmuOperate", "playerControllerMap");
        }
        if (TextUtils.isEmpty(strH)) {
            o.a((d.c.a.k0.b) this, "actionResume", false);
            o.a((d.c.a.k0.b) this, "actionRestart", false);
            o.a((d.c.a.k0.b) this, "actionRestartSubsys", false);
            o.a((d.c.a.k0.b) this, "applyGameCheats", this.z.c(), false);
            return;
        }
        File file = new File(strH);
        if (!file.exists() || file.isDirectory()) {
            o.a((d.c.a.k0.b) this, "actionResume", false);
            o.a((d.c.a.k0.b) this, "actionRestart", false);
            o.a((d.c.a.k0.b) this, "actionRestartSubsys", false);
            o.a((d.c.a.k0.b) this, "applyGameCheats", this.z.c(), false);
            return;
        }
        File fileK = k();
        File file2 = new File(fileK.getAbsolutePath() + ".png");
        if (file2.exists()) {
            l1 l1Var2 = new l1(getResources(), file2.getAbsolutePath());
            if (l1Var2.a == null || l1Var2.f2721b == null) {
                l1Var = null;
            } else {
                if (cVarS.b().v) {
                    resumePreference.a(l1Var2.f2721b, 0, 0);
                } else {
                    resumePreference.a(l1Var2.f2721b, cVarS.b().i, cVarS.b().j);
                }
                l1Var = l1Var2;
            }
            a(resumePreference, fileK);
        } else {
            l1Var = null;
        }
        if (l1Var == null) {
            resumePreference.b(cVarS.a(this, this.y, cVarS.k));
        }
        if (fileK.exists()) {
            o.a((d.c.a.k0.b) this, "actionResume", true);
        } else {
            o.a((d.c.a.k0.b) this, "actionResume", false);
        }
        o.a((d.c.a.k0.b) this, "actionRestart", true);
        o.a((d.c.a.k0.b) this, "actionRestartSubsys", true);
        o.a((d.c.a.k0.b) this, "applyGameCheats", this.z.c(), true);
        preferenceC.a((CharSequence) file.getName());
        if (preferenceC2 != null) {
            preferenceC2.a((CharSequence) file.getName());
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        String string;
        Preference preferenceA;
        Intent intent2;
        String string2;
        d.c.a.v0.g.b();
        this.K = 0;
        if (i == 1 && i2 == -1) {
            this.v = intent.getStringExtra("key_cheatsPayload");
            if (!intent.getBooleanExtra("key_cheatsApply", false) || this.C == null) {
                return;
            }
            this.z.w();
            this.C.g(this.z.w());
            return;
        }
        if (i != 1024 && i != 1025) {
            if (i != 2) {
                if (!this.J.a(i, i2, intent)) {
                    super.onActivityResult(i, i2, intent);
                }
                l();
                return;
            } else {
                AppData appData = new AppData(this);
                this.y = appData;
                UserPrefs userPrefs = new UserPrefs(this, appData);
                this.z = userPrefs;
                this.K = 10;
                a(userPrefs.c(userPrefs.f1848b), false, true, false, null);
                return;
            }
        }
        System.gc();
        TogglePreference togglePreference = this.C;
        if (togglePreference != null) {
            togglePreference.g(this.z.w());
        }
        if (i == 1025) {
            AppData appData2 = new AppData(this);
            this.y = appData2;
            this.z = new UserPrefs(this, appData2);
        }
        if (this.x.k() == 1) {
            return;
        }
        int intExtra = (intent == null || !intent.hasExtra("key_coreResult")) ? -1 : intent.getIntExtra("key_coreResult", 0);
        if (i2 == -1 || intExtra == 0) {
            if (i2 == -1) {
                if (intExtra == 0) {
                    if (intent.hasExtra("key_coreSettings")) {
                        this.K = intent.getIntExtra("key_coreSettings", 1);
                        this.L = intent.getLongExtra("key_coreMenuState", 0L);
                        int i3 = this.K;
                        if (i3 == 1) {
                            intent2 = new Intent(this, (Class<?>) SettingsActivity.class);
                        } else {
                            intent2 = i3 == 2 ? new Intent(this, (Class<?>) EmuMenuControllerActivity.class) : new Intent(this, (Class<?>) EmuMenuAdvancedActivity.class);
                        }
                        intent2.putExtra("isSettingHack", true);
                        startActivityForResult(intent2, 2);
                    } else {
                        string = getString(R.string.toast_savingSession, new Object[0]);
                        a0.a(this, string);
                    }
                } else if (this.x.o()) {
                    string = getString(R.string.toast_savingError, new Object[0]);
                    a0.a(this, string);
                }
                EmuFunction.updateRecent(this.z);
                UserPrefs userPrefs2 = this.z;
                ArrayDeque<String> arrayDequeK = userPrefs2.k(userPrefs2.P0);
                this.G = arrayDequeK;
                if (TextUtils.isEmpty(arrayDequeK.peekFirst()) || (preferenceA = this.u.a("recent10Games")) == null) {
                    return;
                }
                preferenceA.e(true);
                return;
            }
            return;
        }
        boolean zR = this.x.r();
        int i4 = R.string.toast_n64NativeFailureUnknown;
        if (!zR) {
            string2 = getString(R.string.toast_n64NativeFailureUnknown);
        } else if (intExtra != 0) {
            switch (intExtra) {
                case 1:
                    i4 = R.string.toast_n64NativeFailure01;
                    break;
                case 2:
                    i4 = R.string.toast_n64NativeFailure02;
                    break;
                case 3:
                    i4 = R.string.toast_n64NativeFailure03;
                    break;
                case 4:
                    i4 = R.string.toast_n64NativeFailure04;
                    break;
                case 5:
                    i4 = R.string.toast_n64NativeFailure05;
                    break;
                case 6:
                    i4 = R.string.toast_n64NativeFailure06;
                    break;
                case 7:
                    i4 = R.string.toast_n64NativeFailure07;
                    break;
                case 8:
                    i4 = R.string.toast_n64NativeFailure08;
                    break;
                case 9:
                    i4 = R.string.toast_n64NativeFailure09;
                    break;
                case 10:
                    i4 = R.string.toast_n64NativeFailure10;
                    break;
                case 11:
                    i4 = R.string.toast_n64NativeFailure11;
                    break;
                case 12:
                    i4 = R.string.toast_n64NativeFailure12;
                    break;
                case 13:
                    i4 = R.string.toast_n64NativeFailure13;
                    break;
            }
            string2 = getString(i4);
            Log.e("CBLOG_ERROR", "Launch failure: " + string2);
        } else {
            string2 = "";
        }
        a0.a(this, string2);
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        d.c.a.v0.g.a();
        this.s = true;
        super.onCreate(bundle);
        this.w = d.c.a.s0.a.a();
        this.x = d.c.a.o0.c.s();
        if (this.w.h) {
            Controller controller = Controller.getInstance(this);
            this.P = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.P);
        }
        AppData appData = new AppData(this);
        this.y = appData;
        this.z = new UserPrefs(this, appData);
        this.A = d.c.a.m0.b.c(this);
        if (bundle != null) {
            this.v = bundle.getString("BUNDLE_KEY_GAME_CHEATS");
            this.K = bundle.getInt("BUNDLE_KEY_SETTING_HACK");
            this.L = bundle.getLong("BUNDLE_KEY_MENU_STATE");
            this.M = bundle.getBoolean("BUNDLE_KEY_LAUNCH_START");
            this.N = bundle.getString("BUNDLE_KEY_LAUNCH_SUBSYS");
        }
        int[] iArrP = this.z.p();
        EmuFunctionJni.CBA8B89CB8986041479305EF85EF92E439(iArrP[0], iArrP[1], iArrP[2], iArrP[3], iArrP[4]);
        setTitle(this.z.b(this.x.h()));
        a((String) null, R.xml.preferences_emu);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater;
        int i;
        if (d.c.a.o0.c.s().n) {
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
        d.c.a.v0.g.a();
        Controller controller = this.P;
        if (controller != null) {
            controller.exit();
        }
        h0 h0Var = this.J;
        if (h0Var == null) {
            throw null;
        }
        IabHelper iabHelper = h0Var.f;
        if (iabHelper != null) {
            iabHelper.b();
            h0Var.f = null;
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
                case R.id.menuItem_buy /* 2131362317 */:
                    d.c.a.v0.g.b();
                    EmuFunction.actionTrigger();
                    AppData appData = new AppData(this);
                    this.y = appData;
                    this.z = new UserPrefs(this, appData);
                    return true;
                case R.id.menuItem_help /* 2131362331 */:
                    o.a(this, this.y, this.z);
                    return true;
                case R.id.menuItem_reset /* 2131362357 */:
                    o.a(this, getString(R.string.confirm_title), getString(R.string.actionResetModulePrefs_popupMessage, new Object[]{getString(R.string.moduleName_core_title)}), new d.c.a.h(this));
                    return true;
                case R.id.menuItem_settings /* 2131362362 */:
                    startActivityForResult(new Intent(this, (Class<?>) SettingsActivity.class), 1);
                    return true;
                default:
                    return super.onOptionsItemSelected(menuItem);
            }
        } catch (NumberFormatException unused) {
            d.c.a.v0.g.b();
            this.J.a(false);
            return true;
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        d.c.a.v0.g.a();
        super.onPause();
        c.r.j.a(this).unregisterOnSharedPreferenceChangeListener(this);
        Controller controller = this.P;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        d.c.a.v0.g.a();
        super.onResume();
        c.r.j.a(this).registerOnSharedPreferenceChangeListener(this);
        Controller controller = this.P;
        if (controller != null) {
            controller.onResume();
        }
        UserPrefs userPrefs = new UserPrefs(this, this.y);
        this.z = userPrefs;
        PathPreference pathPreference = this.B;
        if (pathPreference != null) {
            pathPreference.a(this, userPrefs);
        }
        l();
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("BUNDLE_KEY_GAME_CHEATS", this.v);
        bundle.putInt("BUNDLE_KEY_SETTING_HACK", this.K);
        bundle.putLong("BUNDLE_KEY_MENU_STATE", this.L);
        bundle.putBoolean("BUNDLE_KEY_LAUNCH_START", this.M);
        bundle.putString("BUNDLE_KEY_LAUNCH_SUBSYS", this.N);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        UserPrefs userPrefs;
        PathPreference pathPreference;
        boolean z;
        String string;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        if (str.startsWith(cVarS.f())) {
            String strA = d.a.a.a.a.a(new StringBuilder(), this.z.R0, "_CurrentGame");
            String strL = this.z.l();
            if (str.equals(strA) || str.equals(strL)) {
                d.c.a.v0.g.b();
                UserPrefs userPrefs2 = new UserPrefs(this, this.y);
                this.z = userPrefs2;
                PathPreference pathPreference2 = this.B;
                if (pathPreference2 != null) {
                    pathPreference2.a(this, userPrefs2);
                }
                UserPrefs userPrefs3 = this.z;
                String str2 = userPrefs3.f1848b;
                String str3 = userPrefs3.G0;
                PreferenceGroup preferenceGroup = (PreferenceGroup) this.u.a("categoryEmuOperate");
                Preference preferenceC = preferenceGroup.c((CharSequence) "actionRestart");
                Preference preferenceC2 = preferenceGroup.c((CharSequence) "actionRestartSubsys");
                ResumePreference resumePreference = (ResumePreference) preferenceGroup.c((CharSequence) "actionResume");
                File file = new File(this.z.f1848b);
                if (TextUtils.isEmpty(this.z.f1848b) || !file.exists() || file.isDirectory()) {
                    o.a((d.c.a.k0.b) this, "actionResume", false);
                    o.a((d.c.a.k0.b) this, "actionRestart", false);
                    o.a((d.c.a.k0.b) this, this.z.c(), false);
                    o.a((d.c.a.k0.b) this, "applyGameCheats", false);
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    File fileK = k();
                    l1 l1Var = null;
                    if (fileK.exists()) {
                        l1Var = new l1(getResources(), fileK.getAbsolutePath() + ".png");
                        a(resumePreference, fileK);
                    }
                    if (l1Var == null || l1Var.a == null) {
                        resumePreference.b(cVarS.a(this, this.y, cVarS.k));
                    } else if (cVarS.b().v) {
                        resumePreference.a(l1Var.f2721b, 0, 0);
                    } else {
                        resumePreference.a(l1Var.f2721b, cVarS.b().i, cVarS.b().j);
                    }
                    if (fileK.exists()) {
                        o.a((d.c.a.k0.b) this, "actionResume", true);
                    } else {
                        o.a((d.c.a.k0.b) this, "actionResume", false);
                    }
                    o.a((d.c.a.k0.b) this, "actionRestart", true);
                    o.a((d.c.a.k0.b) this, this.z.c(), true);
                    o.a((d.c.a.k0.b) this, "applyGameCheats", true);
                    preferenceC.a((CharSequence) file.getName());
                    if (preferenceC2 != null) {
                        string = file.getName();
                        preferenceC2.a((CharSequence) string);
                    }
                } else {
                    resumePreference.b(cVarS.a(this, this.y, cVarS.k));
                    preferenceC.a((CharSequence) getString(R.string.actionRestart_summary));
                    resumePreference.a((CharSequence) getString(R.string.actionResume_summary));
                    if (preferenceC2 != null) {
                        string = getString(R.string.actionRestartSubsys_summary);
                        preferenceC2.a((CharSequence) string);
                    }
                }
                PathPreference pathPreference3 = this.B;
                if (pathPreference3 != null) {
                    pathPreference3.e(this.z.G0);
                }
                PathPreference pathPreference4 = this.B;
                if (pathPreference4 != null) {
                    pathPreference4.a((CharSequence) this.z.G0);
                    return;
                }
                return;
            }
            if (str.equals(this.z.d())) {
                d.c.a.v0.g.a();
                return;
            }
            userPrefs = new UserPrefs(this, this.y);
            this.z = userPrefs;
            pathPreference = this.B;
            if (pathPreference == null) {
                return;
            }
        } else {
            userPrefs = new UserPrefs(this, this.y);
            this.z = userPrefs;
            pathPreference = this.B;
            if (pathPreference == null) {
                return;
            }
        }
        pathPreference.a(this, userPrefs);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        d.c.a.v0.g.a();
        super.onStop();
        ProgressDialog progressDialog = this.E;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.E = null;
            q1.a = true;
            n.e();
        }
    }
}
