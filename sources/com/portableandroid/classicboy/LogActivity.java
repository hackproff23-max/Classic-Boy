package com.portableandroid.classicboy;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import c.b.k.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.d;
import d.c.a.v0.a0;
import d.c.a.v0.c1;
import d.c.a.v0.j1;
import d.c.a.v0.z;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LogActivity extends j {
    public d.c.a.s0.a q;
    public String t;
    public AppData r = null;
    public UserPrefs s = null;
    public Controller u = null;

    public class a implements j1 {

        /* JADX INFO: renamed from: com.portableandroid.classicboy.LogActivity$a$a, reason: collision with other inner class name */
        public class C0062a implements c1 {
            public final /* synthetic */ File a;

            public C0062a(File file) {
                this.a = file;
            }

            @Override // d.c.a.v0.c1
            public void a() {
                LogActivity.a(LogActivity.this, this.a);
            }
        }

        public a() {
        }

        @Override // d.c.a.v0.j1
        public void a(CharSequence charSequence, int i) {
            if (i == -1) {
                String string = charSequence.toString();
                File file = new File(d.a.a.a.a.a(new StringBuilder(), LogActivity.this.s.O0, "/", string));
                if (file.exists()) {
                    o.a(LogActivity.this, LogActivity.this.getString(R.string.confirm_title), LogActivity.this.getString(R.string.confirmOverwriteFile_message, new Object[]{string}), new C0062a(file));
                } else {
                    LogActivity.a(LogActivity.this, file);
                }
            }
        }
    }

    public static /* synthetic */ void a(LogActivity logActivity, File file) {
        if (logActivity == null) {
            throw null;
        }
        try {
            a0.a(logActivity, logActivity.getString(R.string.toast_savingFile, new Object[]{file.getName()}));
            c.h.e.b.a.a(file, logActivity.t);
        } catch (IOException e2) {
            Log.e("InputMapActivity", "Error saving profile: ", e2);
            a0.a(logActivity, logActivity.getString(R.string.toast_fileWriteError, new Object[0]));
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    public void onButtonExportClick(View view) {
        o.a((Context) this, getText(R.string.menuItem_fileSave), (CharSequence) null, getText(R.string.hintFileSave), 1, false, (j1) new a());
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        this.q = aVarA;
        if (aVarA.h) {
            Controller controller = Controller.getInstance(this);
            this.u = controller;
            o.a(controller, (Context) this);
            new d(null, this.u);
        }
        AppData appData = new AppData(this);
        this.r = appData;
        this.s = new UserPrefs(this, appData);
        setTitle(getString(R.string.controllerDebug_buttonLog));
        setContentView(R.layout.log_activity);
        getWindow().setLayout(-1, -1);
        TextView textView = (TextView) findViewById(R.id.TextView01);
        String stringExtra = getIntent().getStringExtra("controllerLog");
        this.t = stringExtra;
        textView.setText(stringExtra);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.u;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.u;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.u;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
