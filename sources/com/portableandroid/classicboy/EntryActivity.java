package com.portableandroid.classicboy;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import c.b.k.i;
import c.b.k.j;
import c.k.d.r;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.m0.d;
import d.c.a.m0.e;
import d.c.a.n;
import d.c.a.o0.c;
import d.c.a.v0.a0;
import d.c.a.v0.g;
import d.c.a.v0.k1;
import d.c.a.v0.m;
import d.c.a.v0.o;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import hm.mod.update.up;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class EntryActivity extends j implements d.c.a.u0.a.InterfaceC0100a {
    public d.c.a.u0.b A;
    public boolean D;
    public k1 E;
    public c q;
    public AppData r;
    public UserPrefs s;
    public d.c.a.m0.b t;
    public ProgressBar u;
    public TextView v;
    public TextView w;
    public TextView x;
    public String y;
    public int z;
    public i B = null;
    public boolean C = false;
    public final Runnable F = new b();

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            EntryActivity.this.finish();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EntryActivity entryActivity = EntryActivity.this;
            if (entryActivity.q.f2513c.isEmpty()) {
                entryActivity.A.X.l = entryActivity.D;
            }
            entryActivity.A.X.execute(new Void[0]);
        }
    }

    @Override // d.c.a.u0.a.InterfaceC0100a
    public void a(String str) {
        this.v.setText(str);
        if (this.u.getVisibility() == 4) {
            this.u.setVisibility(0);
        }
    }

    @Override // d.c.a.u0.a.InterfaceC0100a
    public void a(List<o> list) {
        g.b();
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // d.c.a.u0.a.InterfaceC0100a
    public void b(List<o> list) throws Throwable {
        c cVar;
        String str;
        String path;
        boolean z;
        if (list == null || list.size() == 0) {
            AppData appData = this.r;
            d.a.a.a.a.a(appData.B, "assetVersion", appData.l);
            c cVar2 = this.q;
            if (cVar2 == null) {
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<String> arrayList2 = new ArrayList();
            String[] strArrA = AppData.a(this, AppData.c(this));
            Iterator<d.c.a.o0.a> it = cVar2.f2513c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d.c.a.o0.a next = it.next();
                arrayList2.clear();
                String strA = AppData.a(this, next.r);
                if (next.a.equals("N64")) {
                    arrayList2.add("ae-exports");
                    arrayList2.add("ae-imports");
                    arrayList2.add("ae-vidext");
                    arrayList2.add("mupen64plus-core");
                    arrayList2.add("mupen64plus-ui-console");
                    arrayList2.add("mupen64plus-audio-sles");
                    arrayList2.add("mupen64plus-rsp-hle");
                    arrayList2.add("mupen64plus-audio-sles");
                    arrayList2.add("mupen64plus-video-gliden64");
                    arrayList2.add("mupen64plus-video-gln64");
                    arrayList2.add("mupen64plus-video-rice");
                    arrayList2.add("SDL2");
                } else {
                    int i = next.n;
                    for (int i2 = 0; i2 < i; i2++) {
                        arrayList2.add(next.a(i2).a);
                    }
                }
                for (String str2 : strArrA) {
                    File file = new File(str2, next.a);
                    if (!file.exists() || !file.isDirectory()) {
                        if (!arrayList.contains(next.a)) {
                            arrayList.add(next.a);
                        }
                        StringBuilder sbA = d.a.a.a.a.a("verify fail: res=");
                        sbA.append(file.getAbsolutePath());
                        sbA.append(", core=");
                        sbA.append(next.f2504b);
                        g.a("CBLOG_ERROR", sbA.toString());
                    }
                }
                for (String str3 : arrayList2) {
                    if (!new File(strA + "/lib" + str3 + ".so").exists()) {
                        if (!arrayList.contains(next.a)) {
                            arrayList.add(next.a);
                        }
                        g.a("CBLOG_ERROR", "verify fail: lib=" + str3 + ", core=" + next.a);
                    }
                }
            }
            String str4 = ",";
            String strJoin = arrayList.isEmpty() ? "" : TextUtils.join(",", (String[]) arrayList.toArray(new String[arrayList.size()]));
            this.y = strJoin;
            if (!TextUtils.isEmpty(strJoin)) {
                String[] strArrSplit = this.y.split(",");
                d.c.a.p0.b bVar = new d.c.a.p0.b(this, this.s, this.r, true);
                boolean z2 = false;
                for (String str5 : strArrSplit) {
                    if (this.q.a(str5).r) {
                        g.a("CBLOG_ERROR", "Verify: external core " + str5 + " error, remove it!");
                        bVar.a(str5, null, false);
                        z2 = true;
                    }
                }
                if (z2) {
                    this.z = this.q.b(this, "classicboy.cfg");
                }
            }
            c cVar3 = this.q;
            AppData appData2 = this.r;
            UserPrefs userPrefs = this.s;
            if (cVar3.h == 0) {
                Log.e("CBLOG_ERROR", "[JAVA]initInputMap: Cores number error!");
            } else {
                int i3 = 0;
                while (i3 < cVar3.h) {
                    String strB = cVar3.b(i3);
                    StringBuilder sb = new StringBuilder();
                    d.a.a.a.a.a(sb, appData2.p, "/", "config", "/");
                    String strA2 = d.a.a.a.a.a(sb, strB, "/", "input.cfg");
                    if (d.a.a.a.a.b(strA2)) {
                        d.c.a.s0.b bVar2 = new d.c.a.s0.b(strA2);
                        String strA3 = bVar2.a("INFO", "devices");
                        if (!TextUtils.isEmpty(strA3)) {
                            String[] strArrSplit2 = strA3.split(str4);
                            int length = strArrSplit2.length;
                            int i4 = 0;
                            while (i4 < length) {
                                String str6 = strArrSplit2[i4];
                                String strA4 = bVar2.a(str6, "map");
                                if (!TextUtils.isEmpty(strA4)) {
                                    if (userPrefs == null) {
                                        throw null;
                                    }
                                    d.a.a.a.a.a(userPrefs.x0, String.format(Locale.US, "%1$s_%2$s_DefInputMapString", c.s().b(i3), str6), strA4);
                                }
                                i4++;
                                str4 = str4;
                                cVar3 = cVar3;
                                strArrSplit2 = strArrSplit2;
                            }
                        }
                        cVar = cVar3;
                        str = str4;
                        bVar2.a();
                    } else {
                        cVar = cVar3;
                        str = str4;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    d.a.a.a.a.a(sb2, appData2.p, "/", "config", "/");
                    String strA5 = d.a.a.a.a.a(sb2, strB, "/", "gestures.cfg");
                    if (d.a.a.a.a.b(strA5)) {
                        d.c.a.s0.b bVar3 = new d.c.a.s0.b(strA5);
                        String strA6 = bVar3.a("DEFAULT", "map");
                        if (!TextUtils.isEmpty(strA6)) {
                            if (userPrefs == null) {
                                throw null;
                            }
                            d.a.a.a.a.a(userPrefs.x0, c.s().b(i3) + "_GestureDefaultMap", strA6);
                        }
                        bVar3.a();
                    }
                    i3++;
                    str4 = str;
                    cVar3 = cVar;
                }
            }
            Uri data = getIntent().getData();
            if (data == null) {
                path = null;
            } else {
                path = data.getPath();
                if (path != null && path.toLowerCase().endsWith(".emu")) {
                    new d.c.a.p0.b(this, this.s, this.r, true).a(new File(path), true);
                    path = null;
                }
            }
            Intent intent = new Intent(this, (Class<?>) MainMenuActivity.class);
            intent.putExtra("verifyReport", this.y);
            if (this.z == 0) {
                intent.putExtra("installation", true);
            } else if (path != null) {
                intent.putExtra("intentData", path);
            }
            z = true;
            g.b();
            this.E.a.set(true);
            startActivity(intent);
            finish();
        } else {
            Log.e("CBLOG_ERROR", "Assets checked fail!");
            this.v.setVisibility(8);
            this.u.setVisibility(8);
            String string = getString(R.string.assetExtractor_failed);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string.replace("\n", "<br/>"));
            sb3.append("<p><small>");
            Iterator<o> it2 = list.iterator();
            while (it2.hasNext()) {
                sb3.append(it2.next().toString());
                sb3.append("<br/>");
            }
            sb3.append("</small>");
            this.w.setText(q1.f(sb3.toString()));
            z = true;
        }
        g.b();
        this.E.a.set(z);
    }

    @SuppressLint({"InlinedApi"})
    public void k() {
        this.C = true;
        c.h.d.a.a(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 177);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0244  */
    /* JADX WARN: Code duplicated, block: B:92:0x026b  */
    public final void l() throws Throwable {
        String str;
        d.c.a.m0.b.C0093b next;
        String strA;
        int i;
        String[] strArr;
        boolean z;
        String str2;
        int i2;
        boolean z2;
        String str3;
        String str4;
        String strA2;
        String str5;
        File file;
        File file2;
        EntryActivity entryActivity = this;
        String str6 = "classicboy.cfg";
        if (entryActivity.r.B.getInt("assetVersion", 0) != entryActivity.r.l) {
            entryActivity.D = true;
            try {
                strA = AppData.a(this);
            } catch (Exception e2) {
                e2.printStackTrace();
                strA = null;
            }
            g.b();
            EmuFunctionJni.CB8AD2F2CD5CDBA9455EA3AD2EB09DCBBC(strA);
            if (entryActivity.r.B.getInt("assetVersion", 0) != 0) {
                c cVar = entryActivity.q;
                UserPrefs userPrefs = entryActivity.s;
                AppData appData = entryActivity.r;
                ArrayList<d.c.a.o0.a> arrayList = cVar.f2514d;
                if (arrayList == null || arrayList.isEmpty()) {
                    str6 = "classicboy.cfg";
                    i = 0;
                } else {
                    String strA3 = AppData.a((Context) entryActivity, false);
                    String strA4 = AppData.a((Context) entryActivity, true);
                    String[] strArrA = AppData.a(entryActivity, AppData.c(this));
                    ArrayList arrayList2 = new ArrayList();
                    d.c.a.s0.b bVar = new d.c.a.s0.b(getAssets(), "classicboy.cfg");
                    EmuFunction.isFullVersion();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    c.s();
                    d.c.a.s0.a.a();
                    boolean zB = userPrefs.B();
                    File file3 = new File(appData.f1838d);
                    userPrefs.a(zB);
                    file3.getAbsolutePath();
                    file3.getParentFile().mkdirs();
                    ArrayList arrayList3 = new ArrayList();
                    String str7 = "CBLOG_ERROR";
                    if (file3.exists() && file3.isFile()) {
                        try {
                            file2 = new File(appData.f1839e);
                            file2.createNewFile();
                        } catch (IOException unused) {
                            file2 = null;
                        }
                        if (file2 != null && file2.exists() && !c.h.e.b.a.a(file3, file2)) {
                            file2.delete();
                        }
                    } else {
                        try {
                            file3.createNewFile();
                        } catch (IOException unused2) {
                            g.a("CBLOG_ERROR", " IOException !");
                        }
                    }
                    d.c.a.s0.b bVar2 = new d.c.a.s0.b(file3.getAbsolutePath());
                    String str8 = "emu";
                    String strA5 = bVar2.a("INFO", "emu");
                    if (strA5 != null) {
                        String[] strArrSplit = strA5.split(",");
                        int i3 = 0;
                        for (int length = strArrSplit.length; i3 < length; length = length) {
                            arrayList3.add(strArrSplit[i3]);
                            i3++;
                        }
                    } else {
                        arrayList3.clear();
                    }
                    d.c.a.m0.b.c(this);
                    Iterator<d.c.a.o0.a> it = cVar.f2514d.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        d.c.a.o0.a next2 = it.next();
                        arrayList2.clear();
                        int length2 = strArrA.length;
                        Iterator<d.c.a.o0.a> it2 = it;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length2) {
                                strArr = strArrA;
                                z = true;
                                break;
                            }
                            int i5 = length2;
                            strArr = strArrA;
                            File file4 = new File(strArrA[i4], next2.a);
                            if (!file4.exists() || !file4.isDirectory()) {
                                z = false;
                                break;
                            } else {
                                i4++;
                                length2 = i5;
                                strArrA = strArr;
                            }
                        }
                        int i6 = 0;
                        int i7 = i;
                        String str9 = str7;
                        long length3 = 0;
                        while (true) {
                            if (i6 >= next2.n) {
                                str2 = str8;
                                i2 = i7;
                                z2 = true;
                                break;
                            }
                            i2 = i7;
                            str2 = str8;
                            String strA6 = d.a.a.a.a.a(d.a.a.a.a.a("lib"), next2.a(i6).a, ".so");
                            File file5 = new File(strA3, strA6);
                            if (!file5.exists()) {
                                z2 = false;
                                break;
                            }
                            length3 = file5.length() + length3;
                            arrayList2.add(strA6);
                            i6++;
                            i7 = i2;
                            str8 = str2;
                        }
                        if (z && z2) {
                            Iterator it3 = arrayList2.iterator();
                            boolean zA = true;
                            while (it3.hasNext() && (zA = c.h.e.b.a.a((file = new File(strA3, (str5 = (String) it3.next()))), new File(strA4, str5)))) {
                                file.delete();
                            }
                            if (zA) {
                                d.c.a.s0.b.c cVarA = bVar.a(next2.a);
                                if (cVarA != null) {
                                    cVarA.a("lib_list", TextUtils.join(",", (String[]) arrayList2.toArray(new String[arrayList2.size()])));
                                    cVarA.a("size", "" + length3);
                                    String str10 = cVarA.a;
                                    if (arrayList3.contains(str10)) {
                                        bVar2.b(str10);
                                    } else {
                                        arrayList3.add(str10);
                                    }
                                    if (bVar2.a(cVarA)) {
                                        str4 = str2;
                                        bVar2.a("INFO", str4, TextUtils.join(",", (String[]) arrayList3.toArray(new String[arrayList3.size()])));
                                        if (bVar2.b()) {
                                            i2++;
                                            str3 = str9;
                                        }
                                    } else {
                                        str4 = str2;
                                    }
                                    strA2 = "Modified config file failed!";
                                } else {
                                    str4 = str2;
                                    strA2 = d.a.a.a.a.a(new StringBuilder(), next2.a, " is not found in internal config!");
                                }
                                str3 = str9;
                                g.a(str3, strA2);
                            } else {
                                str3 = str9;
                                str4 = str2;
                            }
                        } else {
                            str3 = str9;
                            str4 = str2;
                        }
                        str8 = str4;
                        str7 = str3;
                        it = it2;
                        strArrA = strArr;
                        i = i2;
                    }
                }
                if (i != 0) {
                    entryActivity = this;
                    str = str6;
                    entryActivity.q.b(entryActivity, str);
                } else {
                    entryActivity = this;
                    str = str6;
                }
            } else {
                str = "classicboy.cfg";
            }
        } else {
            str = "classicboy.cfg";
        }
        c cVar2 = entryActivity.q;
        UserPrefs userPrefs2 = entryActivity.s;
        AppData appData2 = entryActivity.r;
        ArrayList<d.c.a.o0.a> arrayList4 = cVar2.f2513c;
        ArrayList<d.c.a.o0.a> arrayList5 = cVar2.f2512b;
        ArrayList<String> arrayList6 = new ArrayList();
        if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
            for (d.c.a.o0.a aVar : arrayList4) {
                if (cVar2.c(aVar.a)) {
                    arrayList6.add(aVar.a);
                }
            }
        }
        if (!arrayList6.isEmpty()) {
            d.c.a.p0.b bVar3 = new d.c.a.p0.b(entryActivity, userPrefs2, appData2, true);
            int i8 = 0;
            for (String str11 : arrayList6) {
                g.a("CBLOG_WARNING", "Duplicate external core: " + str11 + ", remove it!");
                bVar3.a(str11, null, false);
                i8++;
            }
            if (i8 != 0) {
                cVar2.b(entryActivity, str);
            }
        }
        d.c.a.m0.b bVar4 = entryActivity.t;
        AppData appData3 = entryActivity.r;
        UserPrefs userPrefs3 = entryActivity.s;
        if (bVar4 == null) {
            throw null;
        }
        SharedPreferences sharedPreferences = userPrefs3.x0;
        if (bVar4.d()) {
            int i9 = sharedPreferences.getInt("CloudDefAppKey1", 0) + 1;
            d.a.a.a.a.a(sharedPreferences, "CloudDefAppKey1", i9);
            bVar4.a((Context) entryActivity, appData3.l, i9, true);
        } else {
            sharedPreferences.edit().remove("CloudDefAppKey1").apply();
        }
        Iterator<d.c.a.m0.b.C0093b> it4 = entryActivity.t.a.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while ((next.a & 255) != 5);
        g.b();
        if (next != null) {
            finish();
            return;
        }
        entryActivity.E.a.set(false);
        new Handler().postDelayed(entryActivity.F, 1000L);
        d dVarE = d.e();
        dVarE.a = true;
        d.f();
        dVarE.b();
        dVarE.c();
        dVarE.d();
        dVarE.a();
        if (d.f() || dVarE.b() || dVarE.c() || dVarE.d() || dVarE.a()) {
            dVarE.f2495b = true;
            EmuFunctionJni.CB4E4E621A42A270886EFD5F1BBF3354D7();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        up.process(this);
        super.onCreate(bundle);
        g.a();
        this.q = c.s();
        if (e.a(this) == null) {
            throw null;
        }
        k1 k1Var = new k1();
        this.E = k1Var;
        k1Var.a.set(false);
        getWindow().setFlags(128, 128);
        this.z = this.q.h;
        c.r.j.a((Context) this, R.xml.preferences_settings, false);
        c.r.j.a((Context) this, R.xml.preferences_settings_input, false);
        c.r.j.a((Context) this, R.xml.preferences_settings_input_tp, false);
        AppData appData = new AppData(this);
        this.r = appData;
        this.s = new UserPrefs(this, appData);
        this.t = d.c.a.m0.b.c(this);
        m.a = new d.c.a.s0.b(this.r.A);
        if (a0.a == null) {
            a0.a = (NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        }
        NotificationManager notificationManager = a0.a;
        if (notificationManager != null) {
            notificationManager.cancel(10001);
        }
        setContentView(R.layout.entry_activity);
        this.v = (TextView) findViewById(R.id.textProgress);
        this.w = (TextView) findViewById(R.id.textPrompt);
        this.x = (TextView) findViewById(R.id.textcr);
        byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(10)];
        EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, 10);
        this.x.setText(new String(bArr));
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.extractorProgressBar);
        this.u = progressBar;
        progressBar.setVisibility(4);
        r rVarF = f();
        d.c.a.u0.b bVar = (d.c.a.u0.b) rVarF.b("AssetsExtractFragment");
        this.A = bVar;
        if (bVar == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("srcPath", null);
            bundle2.putString("destPath", new File(this.r.p).getParent());
            bundle2.putString("autoRomDir", this.r.z);
            bundle2.putStringArray("assetsArray", d.c.a.a.f2332b);
            bundle2.putLongArray("timestampArray", d.c.a.a.a);
            d.c.a.u0.b bVar2 = new d.c.a.u0.b();
            this.A = bVar2;
            bVar2.f(bundle2);
            this.A.W = this;
            c.k.d.a aVar = new c.k.d.a(rVarF);
            aVar.a(0, this.A, "AssetsExtractFragment", 1);
            aVar.a();
        } else {
            bVar.W = this;
        }
        if (bundle != null) {
            this.C = bundle.getBoolean("STATE_REQUESTING_PERMISSIONS");
            this.D = bundle.getBoolean("STATE_REQUESTING_APP_UPDATE");
        }
        if (this.C) {
            return;
        }
        if ((c.h.e.a.a(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && c.h.e.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) || !AppData.L) {
            l();
            return;
        }
        if (!c.h.d.a.a((Activity) this, "android.permission.READ_EXTERNAL_STORAGE")) {
            if (!(Build.VERSION.SDK_INT >= 23 ? shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE") : false)) {
                k();
                return;
            }
        }
        i.a aVar2 = new i.a(this);
        aVar2.a.f = getString(R.string.assetExtractor_permissions_title);
        aVar2.a.h = getString(R.string.assetExtractor_permissions_rationale);
        aVar2.b(getString(android.R.string.ok), new n(this));
        aVar2.a(getString(android.R.string.cancel), new d.c.a.m(this));
        aVar2.a.o = false;
        this.B = aVar2.b();
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        g.a();
        i iVar = this.B;
        if (iVar != null) {
            iVar.dismiss();
        }
    }

    @Override // c.k.d.e, android.app.Activity, c.h.d.a.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws Throwable {
        if (i != 177) {
            return;
        }
        boolean z = strArr.length == 2 && iArr.length == 2;
        for (int i2 = 0; i2 < iArr.length && z; i2++) {
            if (iArr[i2] != 0) {
                z = false;
            }
        }
        if (z) {
            l();
            return;
        }
        i.a aVar = new i.a(this);
        aVar.a.f = getString(R.string.error_title);
        aVar.a.h = getString(R.string.assetExtractor_failed_permissions);
        aVar.b(getString(android.R.string.ok), new a());
        aVar.a.o = false;
        this.B = aVar.b();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("STATE_REQUESTING_PERMISSIONS", this.C);
        bundle.putBoolean("STATE_REQUESTING_APP_UPDATE", this.D);
        super.onSaveInstanceState(bundle);
    }
}
