package com.portableandroid.classicboy;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import c.b.k.j;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.p0.e;
import d.c.a.p0.f;
import d.c.a.p0.h;
import d.c.a.v0.a0;
import d.c.a.v0.g;
import d.c.a.v0.q1;
import d.c.a.v0.r;
import d.c.a.v0.t;
import d.c.a.v0.z;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EmuCloudActivity extends j implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    public d.c.a.p0.b F;
    public int H;
    public ProgressDialog I;
    public boolean q;
    public d.c.a.s0.a r;
    public d.c.a.o0.c s;
    public b z;
    public AppData t = null;
    public UserPrefs u = null;
    public View v = null;
    public ListView w = null;
    public View x = null;
    public Button y = null;
    public List<Map<String, Object>> A = new ArrayList();
    public d.c.a.p0.c B = null;
    public ArrayList<h> C = new ArrayList<>();
    public ArrayList<h> D = new ArrayList<>();
    public int E = 0;
    public Controller G = null;

    public class a implements r {

        /* JADX INFO: renamed from: com.portableandroid.classicboy.EmuCloudActivity$a$a, reason: collision with other inner class name */
        public class C0061a implements c {
            public C0061a() {
            }

            @Override // com.portableandroid.classicboy.EmuCloudActivity.c
            public void a(File file, int i) throws Throwable {
                file.getName();
                g.b();
                EmuCloudActivity.this.l();
            }
        }

        public a() {
        }

        @Override // d.c.a.v0.r
        public void a(File file) {
            EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
            try {
                new d(emuCloudActivity, emuCloudActivity.F, file, false, new C0061a()).execute(0);
            } catch (IllegalStateException unused) {
                Log.e(EmuFunctionJni.LOG_TAG, "[PluginInstallation] IllegalStateException !");
            }
        }
    }

    public class b extends AsyncTask<Integer, String, Integer> implements d.c.a.p0.b.e {

        public class a implements DialogInterface.OnCancelListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                g.b();
                if (EmuCloudActivity.this.z.cancel(true)) {
                    if (EmuCloudActivity.this.F == null) {
                        throw null;
                    }
                    new Handler().postDelayed(new e(new d.c.a.p0.d()), 0L);
                    EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
                    emuCloudActivity.I = null;
                    emuCloudActivity.k();
                    a0.a(EmuCloudActivity.this, R.string.toast_operationCancelled, new Object[0]);
                }
            }
        }

        public /* synthetic */ b(a aVar) {
        }

        @Override // d.c.a.p0.b.e
        public void a(String str) {
            publishProgress(str);
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Integer[] numArr) {
            int i = 0;
            EmuCloudActivity.this.H = numArr[0].intValue();
            EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
            emuCloudActivity.F.h = this;
            int i2 = emuCloudActivity.H;
            if (i2 == 0) {
                publishProgress(emuCloudActivity.getString(R.string.cloudConnect_message));
                return Integer.valueOf(isCancelled() ? 32 : EmuCloudActivity.this.F.a(this));
            }
            if (i2 == 1) {
                publishProgress(emuCloudActivity.getString(R.string.cloudInstall_message));
                EmuCloudActivity emuCloudActivity2 = EmuCloudActivity.this;
                d.c.a.p0.b bVar = emuCloudActivity2.F;
                if (bVar != null) {
                    ArrayList<h> arrayList = emuCloudActivity2.C;
                    if (arrayList != null) {
                        bVar.t.clear();
                        Iterator<h> it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                bVar.t.add(it.next().m8clone());
                            } catch (CloneNotSupportedException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    d.c.a.p0.b bVar2 = EmuCloudActivity.this.F;
                    if (bVar2 == null) {
                        throw null;
                    }
                    Log.i(EmuFunctionJni.LOG_TAG, "==================AWS INSTALL BEGIN=====================");
                    int iC = bVar2.c();
                    if (iC != 0) {
                        i = iC;
                    } else {
                        bVar2.x = 0;
                        bVar2.v.clear();
                        bVar2.w.clear();
                        bVar2.p = false;
                        try {
                            bVar2.a();
                            if (bVar2.u.isEmpty()) {
                                g.a("CBLOG_ERROR", "[Install] empty list!");
                            } else {
                                for (h hVar : bVar2.u) {
                                    String string = bVar2.a.getString(R.string.cloudDownload_message, hVar.f2571d);
                                    bVar2.h.a(string);
                                    Log.d(EmuFunctionJni.LOG_TAG, string);
                                    File fileA = bVar2.a(this, hVar.h, hVar.h, new d.c.a.p0.a(bVar2, string));
                                    if (fileA == null) {
                                        bVar2.v.add(hVar.f2571d);
                                    } else {
                                        if (isCancelled()) {
                                            break;
                                        }
                                        bVar2.h.a(bVar2.a.getString(R.string.cloudInstall_message, hVar.f2571d));
                                        if (bVar2.a(fileA, hVar.f2570c, false, false) == 0) {
                                            bVar2.x++;
                                            hVar.j = 2;
                                            if (isCancelled()) {
                                                break;
                                            }
                                        }
                                    }
                                    bVar2.w.add(hVar.f2571d);
                                }
                                if (bVar2.r.a()) {
                                    Log.i(EmuFunctionJni.LOG_TAG, "==================AWS INSTALL END=====================");
                                } else {
                                    d.c.a.p0.b.d dVar = bVar2.r;
                                    File file = dVar.f2555b;
                                    if (file != null) {
                                        c.h.e.b.a.a(file, dVar.a);
                                    }
                                }
                            }
                            i = 16;
                        } catch (AmazonServiceException e3) {
                            Log.e(EmuFunctionJni.LOG_TAG, "AmazonServiceException!");
                            Log.e(EmuFunctionJni.LOG_TAG, "Caught Exception: " + e3.getMessage());
                            Log.e(EmuFunctionJni.LOG_TAG, "Response Status Code: " + e3.getStatusCode());
                            Log.e(EmuFunctionJni.LOG_TAG, "Error Code: " + e3.getErrorCode());
                            Log.e(EmuFunctionJni.LOG_TAG, "Request ID: " + e3.getRequestId());
                            i = 257;
                        } catch (AmazonClientException e4) {
                            Log.e(EmuFunctionJni.LOG_TAG, "AmazonClientException!");
                            Log.e(EmuFunctionJni.LOG_TAG, "Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
                            Log.e(EmuFunctionJni.LOG_TAG, "Error Message: " + e4.getMessage());
                            i = 256;
                        } catch (Exception e5) {
                            Log.e(EmuFunctionJni.LOG_TAG, "AWS IOException!");
                            e5.printStackTrace();
                            i = 258;
                        }
                    }
                    return Integer.valueOf(i);
                }
            }
            return 16;
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Integer num) throws Throwable {
            q1.c(EmuCloudActivity.this);
            f.f2563b.cancel(true);
            f.f2563b = null;
            g.b();
            EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
            int i = emuCloudActivity.H;
            if (i != 0 && i == 1) {
                emuCloudActivity.l();
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) throws Throwable {
            Integer num2 = num;
            q1.c(EmuCloudActivity.this);
            f.f2563b.cancel(true);
            f.f2563b = null;
            ProgressDialog progressDialog = EmuCloudActivity.this.I;
            if (progressDialog != null) {
                progressDialog.dismiss();
                EmuCloudActivity.this.I = null;
            }
            EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
            int i = emuCloudActivity.H;
            if (i == 0) {
                if (num2.intValue() == 0) {
                    EmuCloudActivity emuCloudActivity2 = EmuCloudActivity.this;
                    d.c.a.p0.b bVar = emuCloudActivity2.F;
                    if (bVar == null) {
                        throw null;
                    }
                    ArrayList<h> arrayList = new ArrayList<>();
                    Iterator<h> it = bVar.t.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(it.next().m8clone());
                        } catch (CloneNotSupportedException e2) {
                            e2.printStackTrace();
                        }
                    }
                    emuCloudActivity2.C = arrayList;
                } else {
                    EmuCloudActivity emuCloudActivity3 = EmuCloudActivity.this;
                    o.b(emuCloudActivity3, emuCloudActivity3.getString(R.string.title_failure), EmuCloudActivity.this.getString(R.string.cloudNetFail_message), new d.c.a.f(this));
                }
                EmuCloudActivity.this.k();
                return;
            }
            if (i == 1) {
                emuCloudActivity.l();
                d.c.a.p0.b bVar2 = EmuCloudActivity.this.F;
                int i2 = bVar2.x;
                ArrayList<String> arrayList2 = bVar2.v;
                if (!arrayList2.isEmpty()) {
                    arrayList2.toString();
                }
                ArrayList<String> arrayList3 = EmuCloudActivity.this.F.w;
                if (arrayList3.isEmpty()) {
                    return;
                }
                arrayList3.toString();
                String string = EmuCloudActivity.this.getString(R.string.toast_pluginInstallOneFail, new Object[]{TextUtils.join(",", (String[]) arrayList3.toArray(new String[arrayList3.size()]))});
                EmuCloudActivity emuCloudActivity4 = EmuCloudActivity.this;
                o.b(emuCloudActivity4, emuCloudActivity4.getString(R.string.title_failure), string, null);
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            q1.b(EmuCloudActivity.this);
            f.f2563b = this;
            EmuCloudActivity emuCloudActivity = EmuCloudActivity.this;
            emuCloudActivity.F = new d.c.a.p0.b(emuCloudActivity, emuCloudActivity.u, emuCloudActivity.t, emuCloudActivity.q);
            EmuCloudActivity emuCloudActivity2 = EmuCloudActivity.this;
            if (emuCloudActivity2.F.g) {
                a0.a((Activity) emuCloudActivity2, true, "Running in Test Mode");
            }
            EmuCloudActivity emuCloudActivity3 = EmuCloudActivity.this;
            emuCloudActivity3.I = ProgressDialog.show(emuCloudActivity3, "", emuCloudActivity3.getString(R.string.cloudConnect_message), true, true);
            EmuCloudActivity.this.I.setCanceledOnTouchOutside(false);
            EmuCloudActivity.this.I.setOnCancelListener(new a());
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
            String str = strArr[0];
            ProgressDialog progressDialog = EmuCloudActivity.this.I;
            if (progressDialog != null) {
                progressDialog.setMessage(str);
            }
        }
    }

    public interface c {
        void a(File file, int i);
    }

    public static class d extends AsyncTask<Integer, String, Integer> implements d.c.a.p0.b.e {
        public ProgressDialog a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d.c.a.p0.b f1724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public File f1725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Context f1727e;
        public c f;

        public d(Context context, d.c.a.p0.b bVar, File file, boolean z, c cVar) {
            this.f1724b = bVar;
            this.f1725c = file;
            this.f1726d = z;
            this.f1727e = context;
            this.f = cVar;
        }

        @Override // d.c.a.p0.b.e
        public void a(String str) {
            publishProgress(str);
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Integer[] numArr) {
            q1.b((Activity) this.f1727e);
            return Integer.valueOf(this.f1724b.a(this.f1725c, this.f1726d));
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            Integer num2 = num;
            q1.c((Activity) this.f1727e);
            ProgressDialog progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.a = null;
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.a(this.f1725c, num2.intValue());
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            Context context = this.f1727e;
            ProgressDialog progressDialogShow = ProgressDialog.show(context, "", context.getString(R.string.cloudInstall_message, this.f1725c.getName()), true, false);
            this.a = progressDialogShow;
            progressDialogShow.setCanceledOnTouchOutside(false);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
            String str = strArr[0];
            ProgressDialog progressDialog = this.a;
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
        int i = this.E;
        g.b();
        setResult(i == 0 ? 0 : -1, intent);
        super.finish();
    }

    @Override // c.b.k.j
    public boolean j() {
        this.f.a();
        return true;
    }

    public final void k() {
        List<Map<String, Object>> list;
        if (this.C != null && (list = this.A) != null) {
            list.clear();
            for (h hVar : this.C) {
                HashMap map = new HashMap();
                map.put("icon", hVar.f2569b);
                map.put("title", hVar.f2571d);
                map.put("summary", hVar.f2572e);
                map.put(TransferTable.COLUMN_STATE, hVar.c(this));
                map.put("version", hVar.e());
                map.put("selected", Boolean.valueOf(hVar.m));
                this.A.add(map);
            }
        }
        if (this.C.isEmpty()) {
            this.v.setVisibility(4);
            this.x.setVisibility(0);
            this.y.setEnabled(false);
        } else {
            d.c.a.p0.c cVar = new d.c.a.p0.c(this, this.A, R.layout.list_item_emu_cloud, new String[]{"icon", "title", "summary", TransferTable.COLUMN_STATE, "version", "selected"}, new int[]{R.id.pluginIcon, R.id.pluginTitle, R.id.pluginSummary, R.id.pluginUpdate, R.id.pluginVersion, R.id.pluginSelect}, this.C);
            this.B = cVar;
            this.w.setAdapter((ListAdapter) cVar);
            this.w.setOnItemClickListener(this);
            this.w.setOnItemLongClickListener(this);
        }
    }

    public final void l() throws Throwable {
        this.s.b(this, "classicboy.cfg");
        AppData appData = new AppData(this);
        this.t = appData;
        this.u = new UserPrefs(this, appData);
        if (!this.C.isEmpty()) {
            for (h hVar : this.C) {
                int i = hVar.j;
                int iB = d.c.a.o0.c.s().b(hVar.f2570c);
                hVar.j = iB < 0 ? 0 : iB < hVar.i ? 1 : 2;
            }
            this.A.clear();
            for (h hVar2 : this.C) {
                HashMap map = new HashMap();
                map.put("icon", hVar2.f2569b);
                map.put("title", hVar2.f2571d);
                map.put("summary", hVar2.f2572e);
                map.put(TransferTable.COLUMN_STATE, hVar2.c(this));
                map.put("version", hVar2.e());
                map.put("selected", Boolean.valueOf(hVar2.m));
                this.A.add(map);
            }
            this.B.notifyDataSetChanged();
        }
        this.E = 1;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        super.onActivityResult(i, i2, intent);
        g.b();
        if (i == 3 && i2 == -1) {
            l();
        }
    }

    public void onButtonCancelClick(View view) {
        g.b();
        finish();
    }

    public void onButtonOkClick(View view) {
        g.b();
        if (this.C.isEmpty()) {
            a0.a(this, getString(R.string.toast_operationFailed));
            return;
        }
        this.D.clear();
        for (int i = 0; i < this.C.size(); i++) {
            h hVar = this.C.get(i);
            if (hVar.m) {
                this.D.add(hVar);
            }
        }
        if (this.D.isEmpty()) {
            a0.a(this, getString(R.string.toast_itemNotSelected));
            return;
        }
        b bVar = new b(null);
        this.z = bVar;
        try {
            bVar.execute(1);
        } catch (IllegalStateException unused) {
            g.a("CBLOG_ERROR", "[getPluginLists] IllegalStateException !");
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.b();
        this.r = d.c.a.s0.a.a();
        this.s = d.c.a.o0.c.s();
        a aVar = null;
        if (this.r.h) {
            Controller controller = Controller.getInstance(this);
            this.G = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.G);
        }
        this.q = getIntent().getExtras().getBoolean("cloudState", false);
        AppData appData = new AppData(this);
        this.t = appData;
        this.u = new UserPrefs(this, appData);
        setTitle(R.string.menuItem_plugins);
        setContentView(R.layout.emu_cloud_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        this.x = findViewById(R.id.pluginInformation);
        this.x.setVisibility(8);
        this.v = findViewById(R.id.pluginListPanel);
        this.w = (ListView) findViewById(R.id.pluginListView);
        this.y = (Button) findViewById(R.id.button_ok);
        this.C.clear();
        this.A.clear();
        f.f2563b = null;
        if (bundle == null) {
            b bVar = new b(aVar);
            this.z = bVar;
            try {
                bVar.execute(0);
                return;
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                g.b();
                return;
            }
        }
        this.C = bundle.getParcelableArrayList("optionArray");
        this.D = bundle.getParcelableArrayList("installArray");
        this.E = bundle.getInt("installOP", 0);
        k();
        if (this.D == null) {
            this.D = new ArrayList<>();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_cloud, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        g.a();
        Controller controller = this.G;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Log.i(EmuFunctionJni.LOG_TAG, "onItemClick: position=" + i + ",id=" + j);
        h hVar = this.C.get(i);
        if (hVar.l) {
            hVar.m = false;
            a0.a(this, getString(R.string.toast_function_unavailable));
        } else {
            hVar.m = !hVar.m;
        }
        g.b();
        this.A.get(i).put("selected", Boolean.valueOf(hVar.m));
        this.B.notifyDataSetChanged();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        g.b();
        h hVar = this.C.get(i);
        String str = hVar.f2571d;
        String strA = hVar.f2572e;
        String str2 = hVar.g;
        if (!TextUtils.isEmpty(str2)) {
            strA = d.a.a.a.a.a(strA, "\n\n", str2);
        }
        o.b(this, str, strA, null);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menuItem_install) {
            if (this.F == null) {
                this.F = new d.c.a.p0.b(this, this.u, this.t, this.q);
            }
            c.h.e.b.a.a(this, new File(this.t.m), getString(R.string.menuItem_install), new t(), new a());
            return true;
        }
        if (itemId != R.id.menuItem_uninstall) {
            return false;
        }
        if (this.s.j == 0) {
            a0.a(this, getString(R.string.cloudNoFound_message));
            return true;
        }
        Intent intent = new Intent(this, (Class<?>) EmuCloudDelActivity.class);
        intent.putExtra("cloudState", EmuFunction.isFullVersion());
        startActivityForResult(intent, 3);
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
        Controller controller = this.G;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
        Controller controller = this.G;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("optionArray", this.C);
        bundle.putParcelableArrayList("installArray", this.D);
        bundle.putInt("installOP", this.E);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        g.a();
        super.onStop();
    }
}
