package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import c.b.k.j;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.d;
import d.c.a.o0.c;
import d.c.a.p0.b;
import d.c.a.p0.g;
import d.c.a.p0.h;
import d.c.a.v0.a0;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EmuCloudDelActivity extends j implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    public a E;
    public ProgressDialog G;
    public boolean q;
    public d.c.a.s0.a r;
    public c s;
    public AppData t = null;
    public UserPrefs u = null;
    public View v = null;
    public ListView w = null;
    public Button x = null;
    public List<Map<String, Object>> y = new ArrayList();
    public g z = null;
    public ArrayList<h> A = new ArrayList<>();
    public ArrayList<h> B = new ArrayList<>();
    public String C = null;
    public int D = 0;
    public Controller F = null;

    public class a extends AsyncTask<Integer, String, Integer> implements b.e {
        public a() {
        }

        @Override // d.c.a.p0.b.e
        public void a(String str) {
            publishProgress(str);
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Integer[] numArr) {
            if (EmuCloudDelActivity.this.B.isEmpty()) {
                return 16;
            }
            Log.d(EmuFunctionJni.LOG_TAG, "Uninstall all external plugins...");
            EmuCloudDelActivity emuCloudDelActivity = EmuCloudDelActivity.this;
            b bVar = new b(emuCloudDelActivity, emuCloudDelActivity.u, emuCloudDelActivity.t, emuCloudDelActivity.q);
            for (h hVar : EmuCloudDelActivity.this.B) {
                String str = hVar.f2570c;
                Log.d(EmuFunctionJni.LOG_TAG, "Uninstall external core: " + str);
                if (bVar.a(str, null, EmuCloudDelActivity.this.s.c(str)) == 0) {
                    publishProgress(EmuCloudDelActivity.this.getString(R.string.toast_pluginUninstallFail));
                } else {
                    publishProgress(EmuCloudDelActivity.this.getString(R.string.toast_pluginUninstallOneFail, new Object[]{hVar.f2571d}));
                }
            }
            return 0;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            q1.c(EmuCloudDelActivity.this);
            ProgressDialog progressDialog = EmuCloudDelActivity.this.G;
            if (progressDialog != null) {
                progressDialog.dismiss();
                EmuCloudDelActivity.this.G = null;
            }
            EmuCloudDelActivity emuCloudDelActivity = EmuCloudDelActivity.this;
            emuCloudDelActivity.D = 1;
            emuCloudDelActivity.finish();
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            q1.b(EmuCloudDelActivity.this);
            EmuCloudDelActivity emuCloudDelActivity = EmuCloudDelActivity.this;
            emuCloudDelActivity.G = ProgressDialog.show(emuCloudDelActivity, "", emuCloudDelActivity.getString(R.string.cloudUninstall_message, new Object[]{emuCloudDelActivity.C}), true, false);
            EmuCloudDelActivity.this.G.setCanceledOnTouchOutside(false);
            Log.d(EmuFunctionJni.LOG_TAG, "[onPreExecute] del operation...");
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
            String str = strArr[0];
            ProgressDialog progressDialog = EmuCloudDelActivity.this.G;
            if (progressDialog != null) {
                progressDialog.setMessage(str);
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

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        int i = this.D;
        d.c.a.v0.g.b();
        setResult(i == 0 ? 0 : -1, intent);
        super.finish();
    }

    @TargetApi(16)
    public boolean k() {
        for (d.c.a.o0.a aVar : this.s.a) {
            if (aVar.r) {
                String str = aVar.a;
                h hVar = new h(str);
                StringBuilder sb = new StringBuilder();
                d.a.a.a.a.a(sb, this.t.p, "/", "data", "/");
                d.a.a.a.a.a(sb, str, "/images/", "drawable-xhdpi", "/");
                sb.append(aVar.f2507e);
                hVar.f2569b = q1.a(this, sb.toString(), 320);
                hVar.f2571d = this.u.b(aVar.f2504b);
                hVar.f2572e = this.u.b(aVar.f2505c);
                hVar.i = aVar.p;
                hVar.k = aVar.x;
                this.A.add(hVar);
            }
        }
        return true;
    }

    public final void l() {
        List<Map<String, Object>> list;
        String string;
        StringBuilder sb;
        String str;
        if (this.A != null && (list = this.y) != null) {
            list.clear();
            for (h hVar : this.A) {
                HashMap map = new HashMap();
                map.put("icon", hVar.f2569b);
                map.put("title", hVar.f2571d);
                int i = hVar.k;
                int i2 = i / 1000000;
                int i3 = (i % 1000000) / 1000;
                int i4 = i % 1000;
                if (i2 != 0) {
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(i2);
                    str = "M ";
                } else {
                    if (i3 != 0) {
                        sb = new StringBuilder();
                        sb.append("");
                        sb.append(i3);
                        str = "K ";
                    } else if (i4 != 0) {
                        string = "" + i4 + RuntimeHttpUtils.SPACE;
                    } else {
                        string = TextUtils.isEmpty("") ? "0 " : "";
                    }
                    map.put("summary", string);
                    map.put("version", hVar.e());
                    map.put("selected", Boolean.valueOf(hVar.m));
                    this.y.add(map);
                }
                sb.append(str);
                string = sb.toString();
                map.put("summary", string);
                map.put("version", hVar.e());
                map.put("selected", Boolean.valueOf(hVar.m));
                this.y.add(map);
            }
        }
        if (this.A.isEmpty()) {
            this.v.setVisibility(4);
            this.x.setEnabled(false);
            return;
        }
        g gVar = new g(this, this.y, R.layout.list_item_emu_cloud_del, new String[]{"icon", "title", "summary", "version", "selected"}, new int[]{R.id.pluginIcon, R.id.pluginTitle, R.id.pluginSummary, R.id.pluginVersion, R.id.pluginSelect}, this.A);
        this.z = gVar;
        this.w.setAdapter((ListAdapter) gVar);
        this.w.setOnItemClickListener(this);
        this.w.setOnItemLongClickListener(this);
    }

    public void onButtonCancelClick(View view) {
        d.c.a.v0.g.b();
        finish();
    }

    public void onButtonOkClick(View view) {
        d.c.a.v0.g.a();
        if (this.A.isEmpty()) {
            a0.a(this, getString(R.string.toast_operationFailed));
            return;
        }
        this.B.clear();
        for (int i = 0; i < this.A.size(); i++) {
            h hVar = this.A.get(i);
            if (hVar.m) {
                this.B.add(hVar);
                this.C = i == 0 ? hVar.f2571d : this.C + RuntimeHttpUtils.COMMA + hVar.f2571d;
            }
        }
        if (this.B.isEmpty()) {
            a0.a(this, getString(R.string.toast_itemNotSelected));
            return;
        }
        a aVar = new a();
        this.E = aVar;
        try {
            aVar.execute(1);
        } catch (IllegalStateException unused) {
            d.c.a.v0.g.a("CBLOG_ERROR", "IllegalStateException !");
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d.c.a.v0.g.a();
        this.r = d.c.a.s0.a.a();
        this.s = c.s();
        if (this.r.h) {
            Controller controller = Controller.getInstance(this);
            this.F = controller;
            o.a(controller, (Context) this);
            new d(null, this.F);
        }
        this.q = getIntent().getExtras().getBoolean("cloudState", false);
        AppData appData = new AppData(this);
        this.t = appData;
        this.u = new UserPrefs(this, appData);
        setTitle(R.string.menuItem_uninstall);
        setContentView(R.layout.emu_cloud_del_activity);
        getWindow().setLayout(-1, -1);
        this.v = findViewById(R.id.pluginListPanel);
        this.w = (ListView) findViewById(R.id.pluginListView);
        this.x = (Button) findViewById(R.id.button_ok);
        this.A.clear();
        this.y.clear();
        if (bundle == null) {
            k();
        } else {
            this.A = bundle.getParcelableArrayList("optionArray");
            this.B = bundle.getParcelableArrayList("uninstallArray");
            this.C = bundle.getString("uninstall");
            this.D = bundle.getInt("pluginDelOp", 0);
            if (this.B == null) {
                this.B = new ArrayList<>();
            }
            ArrayList<h> arrayList = this.A;
            if (arrayList == null || arrayList.isEmpty()) {
                this.A = new ArrayList<>();
                k();
            }
        }
        l();
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        d.c.a.v0.g.a();
        Controller controller = this.F;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        d.c.a.v0.g.b();
        h hVar = this.A.get(i);
        hVar.m = !hVar.m;
        this.y.get(i).put("selected", Boolean.valueOf(hVar.m));
        this.z.notifyDataSetChanged();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        Log.i(EmuFunctionJni.LOG_TAG, "onItemLongClick: position=" + i + ",id=" + j);
        h hVar = this.A.get(i);
        String str = hVar.f2571d;
        String strA = hVar.f2572e;
        String str2 = hVar.g;
        if (!TextUtils.isEmpty(str2)) {
            strA = d.a.a.a.a.a(strA, "\n\n", str2);
        }
        o.b(this, str, strA, null);
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        d.c.a.v0.g.a();
        super.onPause();
        Controller controller = this.F;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        d.c.a.v0.g.a();
        super.onResume();
        Controller controller = this.F;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("optionArray", this.A);
        bundle.putParcelableArrayList("uninstallArray", this.B);
        bundle.putString("uninstall", this.C);
        bundle.putInt("pluginDelOp", this.D);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        d.c.a.v0.g.a();
        super.onStop();
    }
}
