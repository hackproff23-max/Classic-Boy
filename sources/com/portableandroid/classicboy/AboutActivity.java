package com.portableandroid.classicboy;

import android.content.Context;
import android.os.Bundle;
import android.text.util.Linkify;
import android.widget.TextView;
import c.b.k.j;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.d;
import d.c.a.o0.c;
import d.c.a.s0.a;
import d.c.a.v0.z;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class AboutActivity extends j {
    public a q;
    public c r;
    public AppData s = null;
    public UserPrefs t = null;
    public Controller u = null;

    public String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    inputStream.close();
                    return sb.toString();
                }
                sb.append(line);
                sb.append("\n");
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String string;
        super.onCreate(bundle);
        this.q = a.a();
        this.r = c.s();
        if (this.q.h) {
            Controller controller = Controller.getInstance(this);
            this.u = controller;
            o.a(controller, (Context) this);
            new d(null, this.u);
        }
        AppData appData = new AppData(this);
        this.s = appData;
        UserPrefs userPrefs = new UserPrefs(this, appData);
        this.t = userPrefs;
        setTitle(userPrefs.b(this.r.h()));
        setContentView(R.layout.about_activity);
        int i = -1;
        getWindow().setLayout(-1, -1);
        TextView textView = (TextView) findViewById(R.id.TextView01);
        String strA = d.a.a.a.a.a(new StringBuilder(), this.s.y, "/about.txt");
        StringBuilder sbA = d.a.a.a.a.a("-- Version -- \n\nCore: ");
        c cVar = this.r;
        if (cVar == null) {
            throw null;
        }
        try {
            i = cVar.a.get(cVar.k).p;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
        }
        if (i <= 0) {
            str = "Unknown";
        } else {
            str = (i / 100) + InstructionFileId.DOT + ((i % 100) / 10) + InstructionFileId.DOT + (i % 10);
        }
        String strA2 = d.a.a.a.a.a(sbA, str, "\n\n");
        try {
            FileInputStream fileInputStream = new FileInputStream(strA);
            try {
                strA2 = strA2 + a(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        if (this.t.B()) {
            if (this.r.r()) {
                StringBuilder sbA2 = d.a.a.a.a.a("\n-- Core Info --\n");
                sbA2.append(EmuFunctionJni.getCoreLibInfo());
                string = sbA2.toString();
            } else {
                EmuFunctionJni.CBFB66A42A2419B3455ECAB462D8647C42();
                EmuFunction.setPluginAttachPath(this);
                EmuFunctionJni.CB823533AC4B3A86FD46939FAA5CEC79AB(this.r.l());
                string = "\n-- Core Info --\n" + EmuFunctionJni.CBF405070E66047F70DFDC61F282A47564(this.r.l());
                EmuFunctionJni.CBDA31B87E7BB384237DBF158BD5B40D74();
                EmuFunctionJni.CBCBA4EF99C52E784567A0886EAAC178C9();
            }
            strA2 = d.a.a.a.a.b(strA2, string);
        }
        textView.setText(strA2);
        Linkify.addLinks(textView, Pattern.compile("https?:\\/\\/(www\\.)?[-a-zA-Z0-9@:%._\\+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b([-a-zA-Z0-9()@:%_\\+.~#?&//=]*)"), (String) null);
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
