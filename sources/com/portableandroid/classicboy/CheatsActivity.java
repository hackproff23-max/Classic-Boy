package com.portableandroid.classicboy;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.v0.a0;
import d.c.a.v0.c1;
import d.c.a.v0.e1;
import d.c.a.v0.j1;
import d.c.a.v0.n;
import d.c.a.v0.o1;
import d.c.a.v0.p1;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CheatsActivity extends c.b.k.j implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, d.c.a.j0.d.b {
    public Button A;
    public Button B;
    public int C;
    public ListView D;
    public List<Map<String, Object>> E;
    public d.c.a.j0.d F;
    public ArrayList<d.c.a.j0.e> G;
    public Thread H;
    public ProgressDialog I;
    public Controller J;
    public d.c.a.s0.a q;
    public d.c.a.o0.c r;
    public AppData s = null;
    public UserPrefs t = null;
    public d.c.a.j0.f u;
    public String v;
    public boolean w;
    public boolean x;
    public CheckBox y;
    public ImageButton z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1705c;

        /* JADX INFO: renamed from: com.portableandroid.classicboy.CheatsActivity$a$a, reason: collision with other inner class name */
        public class C0060a implements p1 {
            public String a;

            public C0060a() {
            }
        }

        public a(String str, String str2) {
            this.f1704b = str;
            this.f1705c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0060a c0060a = new C0060a();
            CheatsActivity cheatsActivity = CheatsActivity.this;
            o1 o1Var = new o1("ReadRomId", c0060a, cheatsActivity);
            o1Var.start();
            cheatsActivity.H = o1Var;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f1708b;

        public b(CheatsActivity cheatsActivity, Runnable runnable) {
            this.f1708b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Thread(this.f1708b, "cheatRomExtractorThread").start();
        }
    }

    public class c implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1709b;

        public c(SwitchCompat switchCompat) {
            this.f1709b = switchCompat;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1709b.isChecked();
            d.c.a.v0.g.b();
            CheatsActivity cheatsActivity = CheatsActivity.this;
            cheatsActivity.w = true;
            UserPrefs userPrefs = cheatsActivity.t;
            boolean zIsChecked = this.f1709b.isChecked();
            d.a.a.a.a.a(userPrefs.x0, d.a.a.a.a.a(new StringBuilder(), userPrefs.R0, "_ApplyGameCheats"), zIsChecked);
        }
    }

    public class d implements d.c.a.s0.k.a {
        public final /* synthetic */ d.c.a.j0.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1711b;

        public d(d.c.a.j0.e eVar, int i) {
            this.a = eVar;
            this.f1711b = i;
        }
    }

    public class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.j0.e f1713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1714c;

        public class a implements k.b {
            public a() {
            }

            @Override // com.portableandroid.classicboy.CheatsActivity.k.b
            public void a(d.c.a.j0.e eVar) {
                e eVar2 = e.this;
                d.c.a.j0.e eVar3 = CheatsActivity.this.G.get(eVar2.f1714c);
                eVar3.f2392e = eVar.f2392e;
                eVar3.f = eVar.f;
                eVar3.g = eVar.g;
                eVar3.h = eVar.h;
                eVar3.i = eVar.i;
                eVar3.j = eVar.j;
                e eVar4 = e.this;
                CheatsActivity.a(CheatsActivity.this, eVar3, eVar4.f1714c);
                CheatsActivity.this.F.notifyDataSetChanged();
            }
        }

        public class b implements k.b {
            public b() {
            }

            @Override // com.portableandroid.classicboy.CheatsActivity.k.b
            public void a(d.c.a.j0.e eVar) {
                e eVar2 = e.this;
                d.c.a.j0.e eVar3 = CheatsActivity.this.G.get(eVar2.f1714c);
                eVar3.f2389b = eVar.f2389b;
                eVar3.f2392e = eVar.f2392e;
                eVar3.f = eVar.f;
                e eVar4 = e.this;
                CheatsActivity.a(CheatsActivity.this, eVar3, eVar4.f1714c);
                CheatsActivity.this.F.notifyDataSetChanged();
            }
        }

        public class c implements c1 {
            public c() {
            }

            @Override // d.c.a.v0.c1
            public void a() {
                e eVar = e.this;
                CheatsActivity.this.b(16, eVar.f1714c);
                Log.d(EmuFunctionJni.LOG_TAG, "[CHEAT_REMOVE] pos=" + e.this.f1714c + ", des=" + e.this.f1713b.f2392e);
                CheatsActivity.this.C = 0;
            }
        }

        public e(d.c.a.j0.e eVar, int i) {
            this.f1713b = eVar;
            this.f1714c = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != 0) {
                o.a(CheatsActivity.this, CheatsActivity.this.getString(R.string.confirm_title), CheatsActivity.this.getString(R.string.confirm_removeCheat, new Object[]{this.f1713b.f2392e}), new c());
                return;
            }
            d.c.a.j0.e eVar = this.f1713b;
            int i2 = eVar.f2389b;
            if (i2 != Integer.MIN_VALUE) {
                d.c.a.j0.f fVar = CheatsActivity.this.u;
                k kVarA = k.a(false, fVar.f2395d, i2, 0, 0, fVar.l);
                d.c.a.j0.e eVar2 = this.f1713b;
                String str = eVar2.f2392e;
                String str2 = eVar2.f;
                int i3 = eVar2.f2389b;
                kVarA.u0 = str;
                kVarA.v0 = str2;
                kVarA.y0 = i3;
                kVarA.t0 = true;
                kVarA.a(CheatsActivity.this.f(), "CheatDialog");
                kVarA.H0 = new b();
                return;
            }
            k kVarA2 = k.a(true, 0, 0, eVar.i, eVar.j, CheatsActivity.this.u.l);
            String[] strArrSplit = null;
            try {
                strArrSplit = this.f1713b.f.split(":");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (strArrSplit == null || strArrSplit.length != 2) {
                strArrSplit = new String[]{Long.toHexString(this.f1713b.g), Long.toHexString(this.f1713b.h)};
            }
            d.c.a.j0.e eVar3 = this.f1713b;
            String str3 = eVar3.f2392e;
            String str4 = strArrSplit[0];
            String str5 = strArrSplit[1];
            int i4 = eVar3.i;
            int i5 = eVar3.j;
            kVarA2.u0 = str3;
            kVarA2.w0 = str4;
            kVarA2.x0 = str5;
            kVarA2.z0 = i4;
            kVarA2.A0 = i5;
            kVarA2.t0 = true;
            kVarA2.a(CheatsActivity.this.f(), "CheatDialog");
            kVarA2.H0 = new a();
        }
    }

    public class f implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.j0.e f1716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1717c;

        public class a implements k.b {
            public a() {
            }

            @Override // com.portableandroid.classicboy.CheatsActivity.k.b
            public void a(d.c.a.j0.e eVar) {
                f fVar = f.this;
                d.c.a.j0.e eVar2 = CheatsActivity.this.G.get(fVar.f1717c);
                eVar2.f2392e = eVar.f2392e;
                eVar2.f = eVar.f;
                eVar2.g = eVar.g;
                eVar2.h = eVar.h;
                eVar2.i = eVar.i;
                eVar2.j = eVar.j;
                f fVar2 = f.this;
                CheatsActivity.a(CheatsActivity.this, eVar2, fVar2.f1717c);
                CheatsActivity.this.F.notifyDataSetChanged();
            }
        }

        public class b implements k.b {
            public b() {
            }

            @Override // com.portableandroid.classicboy.CheatsActivity.k.b
            public void a(d.c.a.j0.e eVar) {
                f fVar = f.this;
                d.c.a.j0.e eVar2 = CheatsActivity.this.G.get(fVar.f1717c);
                eVar2.f2389b = eVar.f2389b;
                eVar2.f2392e = eVar.f2392e;
                eVar2.f = eVar.f;
                f fVar2 = f.this;
                CheatsActivity.a(CheatsActivity.this, eVar2, fVar2.f1717c);
                CheatsActivity.this.F.notifyDataSetChanged();
            }
        }

        public class c implements c1 {
            public c() {
            }

            @Override // d.c.a.v0.c1
            public void a() {
                f fVar = f.this;
                CheatsActivity.this.b(16, fVar.f1717c);
                Log.d(EmuFunctionJni.LOG_TAG, "[CHEAT_REMOVE] pos=" + f.this.f1717c + ", des=" + f.this.f1716b.f2392e);
                CheatsActivity.this.C = 0;
            }
        }

        public f(d.c.a.j0.e eVar, int i) {
            this.f1716b = eVar;
            this.f1717c = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != 0) {
                o.a(CheatsActivity.this, CheatsActivity.this.getString(R.string.confirm_title), CheatsActivity.this.getString(R.string.confirm_removeCheat, new Object[]{this.f1716b.f2392e}), new c());
                return;
            }
            d.c.a.j0.e eVar = this.f1716b;
            int i2 = eVar.f2389b;
            if (i2 != Integer.MIN_VALUE) {
                d.c.a.j0.f fVar = CheatsActivity.this.u;
                k kVarA = k.a(false, fVar.f2395d, i2, 0, 0, fVar.l);
                d.c.a.j0.e eVar2 = this.f1716b;
                String str = eVar2.f2392e;
                String str2 = eVar2.f;
                int i3 = eVar2.f2389b;
                kVarA.u0 = str;
                kVarA.v0 = str2;
                kVarA.y0 = i3;
                kVarA.t0 = true;
                kVarA.a(CheatsActivity.this.f(), "CheatDialog");
                kVarA.H0 = new b();
                return;
            }
            k kVarA2 = k.a(true, 0, 0, eVar.i, eVar.j, CheatsActivity.this.u.l);
            String[] strArrSplit = null;
            try {
                strArrSplit = this.f1716b.f.split(":");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (strArrSplit == null || strArrSplit.length != 2) {
                strArrSplit = new String[]{Long.toHexString(this.f1716b.g), Long.toHexString(this.f1716b.h)};
            }
            d.c.a.j0.e eVar3 = this.f1716b;
            String str3 = eVar3.f2392e;
            String str4 = strArrSplit[0];
            String str5 = strArrSplit[1];
            int i4 = eVar3.i;
            int i5 = eVar3.j;
            kVarA2.u0 = str3;
            kVarA2.w0 = str4;
            kVarA2.x0 = str5;
            kVarA2.z0 = i4;
            kVarA2.A0 = i5;
            kVarA2.t0 = true;
            kVarA2.a(CheatsActivity.this.f(), "CheatDialog");
            kVarA2.H0 = new a();
        }
    }

    public class g implements c1 {
        public final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.j0.e f1719b;

        public g(int i, d.c.a.j0.e eVar) {
            this.a = i;
            this.f1719b = eVar;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            CheatsActivity.this.b(16, this.a);
            Log.d(EmuFunctionJni.LOG_TAG, "[CHEAT_REMOVE] pos=" + this.a + ", des=" + this.f1719b.f2392e);
            CheatsActivity.this.C = 0;
        }
    }

    public class h implements k.b {
        public h() {
        }

        @Override // com.portableandroid.classicboy.CheatsActivity.k.b
        public void a(d.c.a.j0.e eVar) {
            CheatsActivity.this.a(eVar);
        }
    }

    public class i implements k.b {
        public i() {
        }

        @Override // com.portableandroid.classicboy.CheatsActivity.k.b
        public void a(d.c.a.j0.e eVar) {
            CheatsActivity.this.a(eVar);
        }
    }

    public class j implements e1 {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1721b;

        public j(Context context, String str) {
            this.a = context;
            this.f1721b = str;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x007e  */
        @Override // d.c.a.v0.e1
        public void a(File file, int i) throws IOException {
            boolean z;
            String strTrim;
            String strTrim2;
            if (i >= 0) {
                if (file == null || !file.isFile()) {
                    CheatsActivity.this.a(this.a, file, this.f1721b);
                    return;
                }
                CheatsActivity cheatsActivity = CheatsActivity.this;
                String str = cheatsActivity.t.f1848b;
                int iA = cheatsActivity.a(file.getAbsolutePath(), false);
                if (iA < 0) {
                    CheatsActivity cheatsActivity2 = CheatsActivity.this;
                    String absolutePath = file.getAbsolutePath();
                    if (cheatsActivity2 == null) {
                        throw null;
                    }
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(absolutePath));
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
                        try {
                            String strTrim3 = bufferedReader.readLine().trim();
                            if (strTrim3 == null || (strTrim = bufferedReader.readLine().trim()) == null || (strTrim2 = bufferedReader.readLine().trim()) == null) {
                                z = false;
                                if (z) {
                                    CheatsActivity cheatsActivity3 = CheatsActivity.this;
                                    iA = cheatsActivity3.b(cheatsActivity3.t.o(), file.getAbsolutePath(), false);
                                }
                            } else {
                                if (strTrim3.startsWith("_S ") && strTrim.startsWith("_G ") && strTrim2.startsWith("_C0 ")) {
                                    z = true;
                                }
                                dataInputStream.close();
                                bufferedReader.close();
                                if (z && str.equals(CheatsActivity.this.t.n())) {
                                    CheatsActivity cheatsActivity4 = CheatsActivity.this;
                                    iA = cheatsActivity4.b(cheatsActivity4.t.o(), file.getAbsolutePath(), false);
                                }
                            }
                        } catch (IOException unused) {
                        }
                        z = false;
                        dataInputStream.close();
                        bufferedReader.close();
                    } catch (FileNotFoundException | IOException unused2) {
                    }
                    if (z) {
                        CheatsActivity cheatsActivity5 = CheatsActivity.this;
                        iA = cheatsActivity5.b(cheatsActivity5.t.o(), file.getAbsolutePath(), false);
                    }
                }
                CheatsActivity cheatsActivity6 = CheatsActivity.this;
                if (iA == 0) {
                    a0.a(cheatsActivity6, R.string.toast_noCheatCodeFound, new Object[0]);
                } else {
                    if (iA <= 0) {
                        a0.a(cheatsActivity6, R.string.toast_fileFormatError, new Object[0]);
                        return;
                    }
                    cheatsActivity6.l();
                    CheatsActivity.this.F.notifyDataSetChanged();
                    a0.a(CheatsActivity.this, R.string.toast_newCheatCodeFound, Integer.valueOf(iA));
                }
            }
        }
    }

    public static class k extends c.k.d.c implements AdapterView.OnItemSelectedListener, View.OnClickListener {
        public int B0;
        public Button C0;
        public Button D0;
        public SparseArray<String> E0;
        public ArrayList<String> F0;
        public d.c.a.o0.c G0;
        public b H0;
        public EditText l0;
        public EditText m0;
        public TextView n0;
        public EditText o0;
        public EditText p0;
        public Spinner q0;
        public RadioGroup r0;
        public RadioGroup s0;
        public boolean k0 = false;
        public boolean t0 = false;
        public String u0 = null;
        public String v0 = null;
        public String w0 = null;
        public String x0 = null;
        public int y0 = 0;
        public int z0 = 0;
        public int A0 = 0;

        public class a implements RadioGroup.OnCheckedChangeListener {
            public a() {
            }

            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                int i2;
                EditText editText;
                EditText editText2;
                String string;
                k kVar = k.this;
                int i3 = kVar.B0;
                if (kVar == null) {
                    throw null;
                }
                if (i3 == R.id.radioHex && i == R.id.radioSigned) {
                    i2 = 1;
                } else if (i3 == R.id.radioHex && i == R.id.radioUnsigned) {
                    i2 = 2;
                } else if (i3 == R.id.radioSigned && i == R.id.radioHex) {
                    i2 = 3;
                } else if (i3 == R.id.radioSigned && i == R.id.radioUnsigned) {
                    i2 = 5;
                } else if (i3 == R.id.radioUnsigned && i == R.id.radioHex) {
                    i2 = 4;
                } else {
                    i2 = (i3 == R.id.radioUnsigned && i == R.id.radioSigned) ? 6 : 0;
                }
                Log.d(EmuFunctionJni.LOG_TAG, "[CheatDialog] OP_CODE=" + i2);
                k kVar2 = k.this;
                if (kVar2 == null) {
                    throw null;
                }
                if (i2 != 0 && (editText = kVar2.p0) != null) {
                    String string2 = editText.getText().toString();
                    if (!TextUtils.isEmpty(string2)) {
                        try {
                            if (i2 == 1 || i2 == 2) {
                                if (string2.toLowerCase().startsWith("0x")) {
                                    string2 = string2.substring(2);
                                }
                                long j = Long.parseLong(string2, 16);
                                editText2 = kVar2.p0;
                                string = Long.toString(j);
                            } else if (i2 == 3 || i2 == 4) {
                                long j2 = Long.parseLong(string2);
                                editText2 = kVar2.p0;
                                string = Long.toHexString(j2);
                            }
                            editText2.setText(string);
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                k.this.B0 = i;
            }
        }

        public interface b {
            void a(d.c.a.j0.e eVar);
        }

        public static k a(boolean z, int i, int i2, int i3, int i4, boolean z2) {
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isRaw", z);
            bundle.putInt("typeBits", i);
            bundle.putInt("cheatType", i2);
            bundle.putInt("rawSize", i3);
            bundle.putInt("rawFmt", i4);
            bundle.putBoolean("isCheck", z2);
            kVar.f(bundle);
            return kVar;
        }

        @Override // androidx.fragment.app.Fragment
        public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate;
            int i;
            int i2;
            Log.d(EmuFunctionJni.LOG_TAG, "DialogFragment: [onCreateView]");
            this.G0 = d.c.a.o0.c.s();
            this.k0 = this.g.getBoolean("isRaw", false);
            SharedPreferences sharedPreferencesA = c.r.j.a(g());
            if (this.k0) {
                viewInflate = layoutInflater.inflate(R.layout.cheat_edit_raw, viewGroup, false);
                this.l0 = (EditText) viewInflate.findViewById(R.id.editDescription);
                this.o0 = (EditText) viewInflate.findViewById(R.id.editAddress);
                this.p0 = (EditText) viewInflate.findViewById(R.id.editValue);
                this.r0 = (RadioGroup) viewInflate.findViewById(R.id.cheatInputSize);
                RadioGroup radioGroup = (RadioGroup) viewInflate.findViewById(R.id.cheatInputFormat);
                this.s0 = radioGroup;
                this.B0 = radioGroup.getCheckedRadioButtonId();
                this.s0.setOnCheckedChangeListener(new a());
                int i3 = this.g.getInt("rawSize", 0);
                int i4 = this.g.getInt("rawFmt", 0);
                if (this.t0) {
                    String str = this.u0;
                    if (str != null) {
                        this.l0.setText(str);
                    }
                    String str2 = this.w0;
                    if (str2 != null) {
                        this.o0.setText(str2);
                    }
                    String str3 = this.x0;
                    if (str3 != null) {
                        this.p0.setText(str3);
                    }
                    i = this.z0;
                    i2 = this.A0;
                } else {
                    i = sharedPreferencesA.getInt(this.G0.f() + "_rawBitSize", i3);
                    i2 = sharedPreferencesA.getInt(this.G0.f() + "_rawFormat", i4);
                }
                RadioGroup radioGroup2 = this.r0;
                if (radioGroup2 != null) {
                    radioGroup2.check(i != 1 ? i != 2 ? R.id.radio8bit : R.id.radio32bit : R.id.radio16bit);
                    this.s0.check(i2 == 1 ? R.id.radioSigned : i2 == 2 ? R.id.radioUnsigned : R.id.radioHex);
                }
            } else {
                viewInflate = layoutInflater.inflate(R.layout.cheat_edit, viewGroup, false);
                this.l0 = (EditText) viewInflate.findViewById(R.id.editDescription);
                this.m0 = (EditText) viewInflate.findViewById(R.id.cheatCodeEdit);
                this.q0 = (Spinner) viewInflate.findViewById(R.id.cheatTypeSpinner);
                this.n0 = (TextView) viewInflate.findViewById(R.id.textCode);
                int i5 = this.g.getInt("typeBits", 1);
                int i6 = this.g.getInt("cheatType", 1);
                if (this.t0) {
                    String str4 = this.u0;
                    if (str4 != null) {
                        this.l0.setText(str4);
                    }
                    String str5 = this.v0;
                    if (str5 != null) {
                        this.m0.setText(str5);
                    }
                    i6 = this.y0;
                } else {
                    int i7 = sharedPreferencesA.getInt(this.G0.f() + "_cheatType", i6);
                    if ((i5 & i7) != 0) {
                        i6 = i7;
                    }
                }
                if ((268435455 & i5) != 0) {
                    this.E0 = new SparseArray<>();
                    this.F0 = new ArrayList<>();
                    for (int i8 = 1; i8 < 268435456; i8 <<= 1) {
                        if ((i8 & i5) != 0) {
                            String strA = d.c.a.j0.e.a(g(), i8);
                            this.E0.put(i8, strA);
                            this.F0.add(strA);
                        }
                    }
                } else {
                    this.E0 = null;
                    this.F0 = null;
                }
                if (this.F0 == null || this.E0 == null) {
                    this.q0.setVisibility(8);
                } else {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(g(), android.R.layout.simple_spinner_item, this.F0);
                    arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    this.q0.setAdapter((SpinnerAdapter) arrayAdapter);
                    String str6 = this.E0.get(i6, null);
                    if (str6 != null) {
                        this.q0.setSelection(this.E0.indexOfValue(str6));
                    }
                    this.n0.setText(g().getString(R.string.cheatCode) + d.c.a.j0.e.a(i6));
                    this.q0.setOnItemSelectedListener(this);
                }
            }
            this.C0 = (Button) viewInflate.findViewById(R.id.button_ok);
            this.D0 = (Button) viewInflate.findViewById(R.id.button_cancel);
            this.C0.setText(o().getString(android.R.string.ok));
            this.D0.setText(o().getString(android.R.string.cancel));
            this.C0.setOnClickListener(this);
            this.D0.setOnClickListener(this);
            return viewInflate;
        }

        @Override // c.k.d.c, androidx.fragment.app.Fragment
        public void b(Bundle bundle) {
            super.b(bundle);
        }

        @Override // c.k.d.c
        public Dialog g(Bundle bundle) {
            Dialog dialog = new Dialog(C(), this.b0);
            boolean z = this.g.getBoolean("isRaw", false);
            this.k0 = z;
            dialog.setTitle(z ? R.string.cheatsMemMod_button : R.string.cheatsAdd_button);
            return dialog;
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x0225, code lost:
        
            if (r6 > r13) goto L63;
         */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onClick(android.view.View r25) {
            /*
                Method dump skipped, instruction units count: 1069
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.portableandroid.classicboy.CheatsActivity.k.onClick(android.view.View):void");
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            Log.d(EmuFunctionJni.LOG_TAG, "Spinner click: pos=" + i + ",id=" + j);
            int iKeyAt = this.E0.keyAt(i);
            StringBuilder sb = new StringBuilder();
            sb.append(g().getString(R.string.cheatCode));
            sb.append(d.c.a.j0.e.a(iKeyAt));
            this.n0.setText(sb.toString());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // c.k.d.c, androidx.fragment.app.Fragment
        public void z() {
            super.z();
            Dialog dialog = this.g0;
            if (dialog != null) {
                dialog.getWindow().setLayout(-1, -2);
            }
        }
    }

    public CheatsActivity() {
        new ArrayList();
        new ArrayList();
        this.C = 0;
        this.D = null;
        this.E = new ArrayList();
        this.F = null;
        this.G = new ArrayList<>();
        this.H = null;
        this.I = null;
        this.J = null;
    }

    public static /* synthetic */ boolean a(CheatsActivity cheatsActivity, d.c.a.j0.e eVar, int i2) {
        List<Map<String, Object>> list;
        if (cheatsActivity.G == null || (list = cheatsActivity.E) == null || i2 >= list.size()) {
            return false;
        }
        Map<String, Object> map = cheatsActivity.E.get(i2);
        map.put("builtin", Boolean.valueOf(eVar.f2390c));
        map.put("desc", eVar.f2392e);
        map.put("select", Boolean.valueOf(eVar.f2391d));
        return true;
    }

    public final int a(String str, String str2) {
        d.c.a.s0.b.c cVar;
        String string;
        String str3;
        int i2 = this.u.f2394c;
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 2) {
                return b(str, str2, true);
            }
            return -1;
        }
        d.c.a.v0.g.b();
        if (str == null) {
            return -1;
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(str2);
        StringBuilder sbA = d.a.a.a.a.a("^");
        sbA.append(str.replace(' ', '.'));
        sbA.append(".*");
        String string2 = sbA.toString();
        HashMap<String, d.c.a.s0.b.c> map = bVar.f2601b;
        if (map == null) {
            cVar = null;
            break;
        }
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                cVar = null;
                break;
            }
            String next = it.next();
            if (next.matches(string2)) {
                cVar = bVar.f2601b.get(next);
                break;
            }
        }
        if (cVar == null) {
            d.c.a.v0.g.a("CBLOG_WARNING", "No cheat section found for '" + str + "'");
            return -1;
        }
        char c2 = 0;
        int i4 = 0;
        String str4 = RuntimeHttpUtils.SPACE;
        int i5 = 0;
        while (!TextUtils.isEmpty(str4)) {
            String strA = cVar.a("Cheat" + i5);
            if (!TextUtils.isEmpty(strA)) {
                int iIndexOf = strA.indexOf(",");
                if (iIndexOf < 3 || iIndexOf >= strA.length()) {
                    Object[] objArr = new Object[i3];
                    objArr[c2] = Integer.valueOf(i5);
                    string = getString(R.string.cheats_defaultName, objArr);
                } else {
                    string = strA.substring(i3, iIndexOf - 1);
                }
                String str5 = string;
                String strA2 = cVar.a("Cheat" + i5 + "_N");
                String strA3 = cVar.a("Cheat" + i5 + "_O");
                if (TextUtils.isEmpty(strA3)) {
                    str3 = null;
                } else {
                    String[] strArrSplit = strA3.split(",");
                    String[] strArr = new String[strArrSplit.length];
                    String string3 = null;
                    for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                        strArr[i6] = strArrSplit[i6].trim();
                        int iIndexOf2 = strArr[i6].indexOf(RuntimeHttpUtils.SPACE);
                        if (iIndexOf2 <= -1 || iIndexOf2 >= strArr[i6].length() - 1) {
                            strArr[i6] = "( Empty )";
                        } else {
                            strArr[i6] = strArr[i6].substring(iIndexOf2 + 1);
                        }
                        if (string3 == null) {
                            string3 = strArr[i6];
                        } else {
                            StringBuilder sbA2 = d.a.a.a.a.a(string3, ",");
                            sbA2.append(strArr[i6]);
                            string3 = sbA2.toString();
                        }
                    }
                    str3 = getString(R.string.cheatsDisable_button) + "," + string3;
                }
                this.G.add(new d.c.a.j0.e(i5, 0, str5, str3, strA2, d.a.a.a.a.a("", i5)));
                i4++;
            }
            i5++;
            c2 = 0;
            i3 = 1;
            str4 = strA;
        }
        return i4;
    }

    public final int a(String str, boolean z) {
        int i2;
        int i3;
        int i4;
        boolean z2;
        String str2;
        String str3;
        int i5;
        d.c.a.j0.e eVar;
        boolean z3;
        d.c.a.j0.e eVar2;
        boolean z4;
        String str4;
        if (this.G == null) {
            return 0;
        }
        File file = new File(str);
        if (!file.exists()) {
            File file2 = new File(d.a.a.a.a.b(str, ".bck"));
            if (file2.exists()) {
                str4 = file2.renameTo(file) ? "no cheat auto-save file!" : "backup file exists but rename fail!";
            }
            d.c.a.v0.g.a("CBLOG_ERROR", str4);
            return 0;
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(file.getAbsolutePath());
        String strA = bVar.a("INFO", "total");
        if (strA == null) {
            return -1;
        }
        try {
            int i6 = Integer.parseInt(strA);
            if (i6 == 0) {
                return 0;
            }
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6) {
                String strA2 = d.a.a.a.a.a("CHEAT_", i7);
                try {
                    int i9 = Integer.parseInt(bVar.a(strA2, TransferTable.COLUMN_TYPE));
                    String strA3 = bVar.a(strA2, "code");
                    String strA4 = bVar.a(strA2, "desc");
                    long j2 = Long.parseLong(bVar.a(strA2, "address"));
                    long j3 = Long.parseLong(bVar.a(strA2, "value"));
                    int i10 = Integer.parseInt(bVar.a(strA2, "size"));
                    int i11 = Integer.parseInt(bVar.a(strA2, "format"));
                    boolean z5 = Boolean.parseBoolean(bVar.a(strA2, "enable"));
                    boolean z6 = Boolean.parseBoolean(bVar.a(strA2, "builtin"));
                    if (i9 == 1073741824) {
                        String strA5 = bVar.a(strA2, "note");
                        String strA6 = bVar.a(strA2, "options");
                        i4 = Integer.parseInt(bVar.a(strA2, "list_index"));
                        i2 = i6;
                        i3 = Integer.parseInt(bVar.a(strA2, "list_option"));
                        if (TextUtils.isEmpty(strA6) || i3 != 0) {
                            z2 = z5;
                            str3 = strA5;
                            str2 = strA6;
                        } else {
                            str3 = strA5;
                            str2 = strA6;
                            z2 = false;
                        }
                    } else {
                        i2 = i6;
                        i3 = 0;
                        i4 = 0;
                        z2 = z5;
                        str2 = null;
                        str3 = null;
                    }
                    if (i9 == Integer.MIN_VALUE) {
                        eVar2 = eVar;
                        i5 = i4;
                        d.c.a.j0.e eVar3 = new d.c.a.j0.e(j2, j3, strA4, i10, i11, z6);
                        eVar2.f2391d = z2;
                        z3 = z6;
                    } else {
                        i5 = i4;
                        if (strA3 != null) {
                            strA3 = strA3.replace(',', '\n');
                        }
                        if (i9 == 1073741824) {
                            eVar = new d.c.a.j0.e(i5, i3, strA4, str2, str3, strA3);
                            z3 = z6;
                        } else {
                            z3 = z6;
                            eVar = new d.c.a.j0.e(i9, strA3, strA4, z3);
                        }
                        eVar.f2391d = z2;
                        eVar2 = eVar;
                    }
                    if (z) {
                        if (z3) {
                            if (!this.y.isChecked()) {
                                if (i9 == 1073741824) {
                                    Iterator<d.c.a.j0.e> it = this.G.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            d.c.a.j0.e next = it.next();
                                            if (next.f2390c) {
                                                int i12 = i5;
                                                if (i12 == next.n && strA4.equals(next.f2392e) && i9 == next.f2389b) {
                                                    next.f2391d = z2;
                                                    if (!z2) {
                                                        i3 = 0;
                                                    }
                                                    next.o = i3;
                                                } else {
                                                    i5 = i12;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Iterator<d.c.a.j0.e> it2 = this.G.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            d.c.a.j0.e next2 = it2.next();
                                            if (next2.f2390c && strA3.equals(next2.f.replace(',', '\n')) && strA4.equals(next2.f2392e) && i9 == next2.f2389b) {
                                                next2.f2391d = z2;
                                            }
                                        }
                                    }
                                }
                            }
                            z4 = false;
                        }
                        z4 = true;
                    } else {
                        Iterator<d.c.a.j0.e> it3 = this.G.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                d.c.a.j0.e next3 = it3.next();
                                if (i9 == next3.f2389b) {
                                    if (i9 == Integer.MIN_VALUE) {
                                        if (j2 == next3.g && j3 == next3.h) {
                                            z4 = false;
                                        }
                                    } else if (strA3.equals(next3.f)) {
                                        z4 = false;
                                    }
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    }
                    if (z4) {
                        i8++;
                        this.G.add(eVar2);
                    }
                    i7++;
                    i6 = i2;
                    bVar = bVar;
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                    d.c.a.v0.g.a("CBLOG_ERROR", "data format error!");
                    return -1;
                }
            }
            bVar.a();
            return i8;
        } catch (NumberFormatException e3) {
            e3.printStackTrace();
            d.c.a.v0.g.a("CBLOG_ERROR", "data format error!");
            return 0;
        }
    }

    public final void a(Context context, File file, String str) {
        o.a(context, str, null, file, true, true, true, false, null, new j(context, str));
    }

    @Override // d.c.a.j0.d.b
    public void a(View view, int i2) {
        onItemClick(null, view, i2, 0L);
    }

    public void a(d.c.a.j0.e eVar) {
        StringBuilder sbA = d.a.a.a.a.a("Add Option: ");
        sbA.append(eVar.f2392e);
        Log.d(EmuFunctionJni.LOG_TAG, sbA.toString());
        this.G.add(eVar);
        HashMap map = new HashMap();
        map.put("builtin", Boolean.valueOf(eVar.f2390c));
        map.put("desc", eVar.f2392e);
        map.put("select", Boolean.valueOf(eVar.f2391d));
        this.E.add(map);
        this.F.notifyDataSetChanged();
        this.C = 0;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    public final int b(String str, String str2, boolean z) {
        boolean z2;
        int i2;
        StringBuilder sb;
        String strA = q1.a(str, '_');
        if (strA == null) {
            return -1;
        }
        String lowerCase = strA.toLowerCase();
        if (!d.a.a.a.a.b(str2)) {
            return -1;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(str2));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        z2 = false;
                        break;
                    }
                    String strTrim = line.trim();
                    if (strTrim.startsWith("_S ")) {
                        String lowerCase2 = strTrim.substring(3).toLowerCase();
                        if (lowerCase2.contains("_")) {
                            lowerCase2 = q1.a(lowerCase2, '_');
                        }
                        if (lowerCase2 != null && lowerCase2.equals(lowerCase)) {
                            z2 = true;
                            break;
                        }
                    }
                } catch (IOException unused) {
                }
            }
            if (z2) {
                i2 = 0;
                String strSubstring = null;
                String string = null;
                boolean z3 = true;
                String strTrim2 = "";
                while (true) {
                    try {
                        String line2 = bufferedReader.readLine();
                        if (line2 == null) {
                            break;
                        }
                        strTrim2 = line2.trim();
                        if (!strTrim2.startsWith("#") && !strTrim2.startsWith(";")) {
                            if (strTrim2.startsWith("_S")) {
                                strSubstring = strTrim2.substring(3);
                                break;
                            }
                            if (strTrim2.startsWith("_G")) {
                                Log.i(EmuFunctionJni.LOG_TAG, "cwcheat game name: " + strTrim2.substring(3));
                            } else {
                                if (strTrim2.startsWith("_C0")) {
                                    if (!z3 && !TextUtils.isEmpty(string)) {
                                        this.G.add(new d.c.a.j0.e(1, string, strSubstring, z));
                                        i2++;
                                    }
                                    strSubstring = strTrim2.substring(4);
                                    string = null;
                                    z3 = true;
                                }
                                if (strTrim2.startsWith("_L")) {
                                    strTrim2 = strTrim2.substring(3);
                                    if (!this.u.l || (strTrim2 = d.c.a.j0.e.a(strTrim2, 1)) != null) {
                                        if (TextUtils.isEmpty(string)) {
                                            sb = new StringBuilder();
                                            sb.append("");
                                            sb.append(strTrim2);
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(string);
                                            sb2.append(",");
                                            sb2.append(strTrim2);
                                            sb = sb2;
                                        }
                                        string = sb.toString();
                                        z3 = false;
                                    }
                                }
                            }
                        }
                    } catch (IOException unused2) {
                    }
                }
                if (!z3 && !TextUtils.isEmpty(strTrim2)) {
                    this.G.add(new d.c.a.j0.e(1, string, strSubstring, z));
                    i2++;
                }
            } else {
                i2 = 0;
            }
            try {
                dataInputStream.close();
                bufferedReader.close();
            } catch (IOException unused3) {
            }
            return i2;
        } catch (FileNotFoundException unused4) {
            return -1;
        }
    }

    public final boolean b(int i2, int i3) {
        List<Map<String, Object>> list;
        boolean z;
        if (this.G == null || (list = this.E) == null) {
            return false;
        }
        if ((i2 & 1) != 0) {
            Iterator<Map<String, Object>> it = list.iterator();
            if (i3 != 0) {
                while (it.hasNext()) {
                    it.next().put("select", true);
                }
                Iterator<d.c.a.j0.e> it2 = this.G.iterator();
                while (it2.hasNext()) {
                    it2.next().f2391d = true;
                }
            } else {
                while (it.hasNext()) {
                    it.next().put("select", false);
                }
                Iterator<d.c.a.j0.e> it3 = this.G.iterator();
                while (it3.hasNext()) {
                    it3.next().f2391d = false;
                }
            }
        }
        if ((i2 & 2) != 0) {
            b(this.u.o, true);
            ArrayList<d.c.a.j0.e> arrayList = this.G;
            if (arrayList == null || arrayList.isEmpty()) {
                z = false;
            } else {
                Iterator<d.c.a.j0.e> it4 = arrayList.iterator();
                z = false;
                while (it4.hasNext()) {
                    if (it4.next().f2390c) {
                        it4.remove();
                        z = true;
                    }
                }
            }
            if (!this.y.isChecked()) {
                this.G.clear();
                d.c.a.j0.f fVar = this.u;
                if (fVar.i ? b(fVar.n) : true) {
                    d.c.a.j0.f fVar2 = this.u;
                    if (fVar2.k) {
                        a(fVar2.o, true);
                    }
                }
            } else if (z) {
            }
            l();
        }
        if ((i2 & 16) != 0) {
            Iterator<d.c.a.j0.e> it5 = this.G.iterator();
            int i4 = 0;
            for (int i5 = 0; i5 < this.E.size() && it5.hasNext(); i5++) {
                d.c.a.j0.e next = it5.next();
                if (i5 == i3 && !next.f2390c) {
                    it5.remove();
                    i4++;
                }
            }
            if (i4 == 0) {
                a0.a(this, getString(R.string.toast_itemNoUserCheatSelected));
                return false;
            }
            l();
        }
        this.F.notifyDataSetChanged();
        return true;
    }

    public final boolean b(String str) {
        UserPrefs userPrefs = this.t;
        String str2 = userPrefs.f1848b;
        q1.a = false;
        if (str2.equals(userPrefs.n())) {
            a(this.t.o(), str);
            return true;
        }
        ProgressDialog progressDialogShow = ProgressDialog.show(this, "", getString(R.string.cheatLoadingProgress), true, true);
        this.I = progressDialogShow;
        progressDialogShow.setCanceledOnTouchOutside(false);
        if (this.x) {
            Log.i(EmuFunctionJni.LOG_TAG, "Game is running ...");
        } else {
            Log.i(EmuFunctionJni.LOG_TAG, "Game is not running!");
            this.r.r();
        }
        d.c.a.v0.g.b();
        new Handler().postDelayed(new b(this, new a(str2, str)), 0L);
        return false;
    }

    public final boolean b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ArrayList arrayList = new ArrayList(this.G.size());
        for (d.c.a.j0.e eVar : this.G) {
            if (eVar.f2389b == 1073741824 || !eVar.f2390c || eVar.f2391d) {
                arrayList.add(eVar);
            }
        }
        File file = new File(str);
        File file2 = new File(d.a.a.a.a.b(str, ".bck"));
        file2.delete();
        int size = arrayList.size();
        if (size == 0) {
            file.delete();
            return true;
        }
        if (file.exists() && !file.renameTo(file2)) {
            d.c.a.v0.g.a("CBLOG_ERROR", "create backup file fail!");
            return false;
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(str);
        bVar.a("INFO", TransferTable.COLUMN_TYPE, z ? "auto" : "manual");
        bVar.a("INFO", "total", "" + size);
        for (int i2 = 0; i2 < size; i2++) {
            d.c.a.j0.e eVar2 = (d.c.a.j0.e) arrayList.get(i2);
            String strA = d.a.a.a.a.a("CHEAT_", i2);
            String strReplace = eVar2.f;
            if (strReplace != null && eVar2.f2389b != Integer.MIN_VALUE) {
                strReplace = strReplace.replace(AwsChunkedEncodingInputStream.CLRF, ",").replace('\n', ',').replace('\r', ',');
            }
            StringBuilder sbA = d.a.a.a.a.a("");
            sbA.append(eVar2.f2389b);
            bVar.a(strA, TransferTable.COLUMN_TYPE, sbA.toString());
            bVar.a(strA, "desc", eVar2.f2392e.trim());
            bVar.a(strA, "code", strReplace);
            bVar.a(strA, "address", "" + eVar2.g);
            bVar.a(strA, "value", "" + eVar2.h);
            bVar.a(strA, "size", "" + eVar2.i);
            bVar.a(strA, "format", "" + eVar2.j);
            bVar.a(strA, "enable", Boolean.valueOf(eVar2.f2391d).toString());
            bVar.a(strA, "builtin", Boolean.valueOf(eVar2.f2390c).toString());
            if (eVar2.f2389b == 1073741824) {
                if (eVar2.l != null) {
                    bVar.a(strA, "note", eVar2.f);
                }
                String str2 = eVar2.m;
                if (str2 != null) {
                    bVar.a(strA, "options", str2);
                }
                StringBuilder sbA2 = d.a.a.a.a.a("");
                sbA2.append(eVar2.n);
                bVar.a(strA, "list_index", sbA2.toString());
                bVar.a(strA, "list_option", "" + eVar2.o);
            }
            int i3 = eVar2.f2389b;
            bVar.a(strA, "decoded", i3 != 1073741824 && i3 != 524288 && i3 != 2097152 && i3 != 4194304 && i3 != 1048576 && i3 != 65536 && i3 != 131072 && i3 != 262144 ? "true" : "false");
        }
        if (bVar.b()) {
            if (file2.exists()) {
                file2.delete();
            }
            return true;
        }
        d.c.a.v0.g.a("CBLOG_WARNING", "save failed, resume the backup file!");
        if (!file2.exists()) {
            return false;
        }
        file2.renameTo(file);
        return false;
    }

    public void buttonCheatsAddClick(View view) {
        d.c.a.j0.f fVar = this.u;
        k kVarA = k.a(false, fVar.f2395d, fVar.f2396e, fVar.f, fVar.g, fVar.l);
        kVarA.a(f(), "CheatDialog");
        kVarA.H0 = new h();
    }

    public void buttonCheatsCreateClick(View view) {
    }

    public void buttonCheatsLoadClick(View view) {
        CharSequence text = getText(R.string.menuItem_fileLoad);
        String strA = this.r.a(this, "cheats");
        new File(strA).mkdirs();
        a(this, new File(strA), text.toString());
    }

    public void buttonCheatsRawAddClick(View view) {
        d.c.a.j0.f fVar = this.u;
        k kVarA = k.a(true, fVar.f2395d, fVar.f2396e, fVar.f, fVar.g, fVar.l);
        kVarA.a(f(), "CheatDialog");
        kVarA.H0 = new i();
    }

    public void buttonCheatsSaveClick(View view) {
        String strB;
        CharSequence text = getText(R.string.menuItem_fileSave);
        String name = new File(this.t.f1848b).getName();
        int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
        if (iLastIndexOf > 0) {
            strB = name.substring(0, iLastIndexOf) + ".cht";
        } else {
            strB = d.a.a.a.a.b(name, ".cht");
        }
        String string = strB.toString();
        o.a((Context) this, text, (CharSequence) null, (CharSequence) string, 1, true, (j1) new d.c.a.e(this, string));
    }

    public void buttonCheckHideBuiltInClick(View view) {
        UserPrefs userPrefs = this.t;
        boolean zIsChecked = this.y.isChecked();
        if (userPrefs == null) {
            throw null;
        }
        d.a.a.a.a.a(userPrefs.x0, d.c.a.o0.c.s().f() + "_isCheatBuiltInShow", zIsChecked);
        b(2, 0);
    }

    public void buttonCheckSelectAllClick(View view) {
        int i2 = this.C == 0 ? 1 : 0;
        this.C = i2;
        b(1, i2);
    }

    public void buttonReturnClick(View view) {
        finish();
    }

    @Override // d.c.a.j0.d.b
    public void c(View view, int i2) {
        d.c.a.j0.e eVar = this.G.get(i2);
        if (!eVar.f2390c) {
            o.a(this, getString(R.string.confirm_title), getString(R.string.confirm_removeCheat, new Object[]{eVar.f2392e}), new g(i2, eVar));
            return;
        }
        String str = eVar.l;
        if (str != null) {
            o.b(this, eVar.f2392e, str, null);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        String strA;
        d.c.a.v0.g.b();
        b(this.u.o, true);
        if (this.G.isEmpty()) {
            strA = null;
        } else {
            strA = null;
            for (int i2 = 0; i2 < this.G.size(); i2++) {
                d.c.a.j0.e eVar = this.G.get(i2);
                if (eVar.f2390c && eVar.f2389b == 1073741824 && eVar.f2391d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("-");
                    sb.append(eVar.o - 1);
                    String string = sb.toString();
                    strA = strA == null ? string : d.a.a.a.a.a(strA, ",", string);
                }
            }
        }
        UserPrefs userPrefs = this.t;
        if (userPrefs == null) {
            throw null;
        }
        String str = strA == null ? "" : strA;
        String name = new File(userPrefs.f1848b).getName();
        if (!TextUtils.isEmpty(name)) {
            StringBuilder sb2 = new StringBuilder();
            d.a.a.a.a.a(sb2, userPrefs.R0, "_", "cheat", "_");
            sb2.append(name);
            d.a.a.a.a.a(userPrefs.x0, sb2.toString(), str);
        }
        String str2 = this.t.w() ? strA : null;
        if (this.x) {
            this.t.F();
        }
        Intent intent = new Intent();
        intent.putExtra("key_cheatsPayload", str2);
        intent.putExtra("key_cheatsApply", this.w);
        setResult(-1, intent);
        super.finish();
    }

    public final void k() {
        l();
        d.c.a.j0.d dVar = new d.c.a.j0.d(this, this.E, R.layout.list_item_two_cheat, new String[]{"builtin", "desc", "select"}, new int[]{R.id.cheatRemove, R.id.cheatDescription, R.id.cheatSelect}, this.G);
        this.F = dVar;
        this.D.setAdapter((ListAdapter) dVar);
        this.D.setOnItemClickListener(this);
        this.D.setOnItemLongClickListener(this);
        this.F.j = this;
    }

    public final boolean l() {
        List<Map<String, Object>> list;
        if (this.G == null || (list = this.E) == null) {
            return false;
        }
        list.clear();
        for (d.c.a.j0.e eVar : this.G) {
            HashMap map = new HashMap();
            map.put("builtin", Boolean.valueOf(eVar.f2390c));
            map.put("desc", eVar.f2392e);
            map.put("select", Boolean.valueOf(eVar.f2391d));
            this.E.add(map);
        }
        return true;
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    @TargetApi(11)
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q = d.c.a.s0.a.a();
        this.r = d.c.a.o0.c.s();
        if (this.q.h) {
            Controller controller = Controller.getInstance(this);
            this.J = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.J);
        }
        this.u = (d.c.a.j0.f) getIntent().getParcelableExtra("cheatSettings");
        this.x = getIntent().getExtras().getBoolean("isGameRunning", false);
        this.v = getIntent().getStringExtra("cheatArgs");
        int i2 = this.u.f2395d;
        d.c.a.v0.g.b();
        int i3 = this.u.f2396e;
        AppData appData = new AppData(this);
        this.s = appData;
        this.t = new UserPrefs(this, appData);
        if (AppData.D) {
            setFinishOnTouchOutside(false);
        }
        setTitle(R.string.actionCheats_title);
        setContentView(R.layout.cheats_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        this.D = (ListView) findViewById(R.id.cheatsListView);
        this.z = (ImageButton) findViewById(R.id.checkSelectAll);
        this.y = (CheckBox) findViewById(R.id.checkHideBuiltIn);
        this.A = (Button) findViewById(R.id.buttonCheatsRawAdd);
        this.B = (Button) findViewById(R.id.buttonCheatsCreate);
        if (this.r.r()) {
            this.z.setVisibility(8);
        }
        if (!this.u.h) {
            this.A.setVisibility(8);
        }
        if (!this.u.j) {
            this.B.setVisibility(8);
        }
        if (!this.u.i) {
            this.y.setEnabled(false);
        }
        this.G.clear();
        this.E.clear();
        UserPrefs userPrefs = this.t;
        SharedPreferences sharedPreferences = userPrefs.x0;
        if (this.u.i) {
            this.y.setChecked(userPrefs.x0.getBoolean(d.c.a.o0.c.s().f() + "_isCheatBuiltInShow", false));
        } else {
            this.y.setEnabled(false);
        }
        if (bundle == null) {
            if ((!this.u.i || this.y.isChecked()) ? true : b(this.u.n)) {
                d.c.a.j0.f fVar = this.u;
                if (fVar.k) {
                    a(fVar.o, true);
                }
            }
            a0.a(this, getString(R.string.toast_longPressForOperation));
        }
        this.G = bundle.getParcelableArrayList("optionArray");
        this.C = bundle.getInt("selectAll");
        this.w = bundle.getBoolean("isApplyChanged");
        k();
        a0.a(this, getString(R.string.toast_longPressForOperation));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_cheats, menu);
        d.c.a.v0.g.b();
        SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
        switchCompat.setChecked(this.t.w());
        switchCompat.setOnCheckedChangeListener(new c(switchCompat));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.J;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
        Thread thread = this.H;
        if (thread != null) {
            try {
                thread.join(0);
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        String str;
        d.c.a.j0.e eVar = this.G.get(i2);
        Log.d(EmuFunctionJni.LOG_TAG, "[CHEAT_LIST] pos=" + i2 + ",id=" + j2 + ", des=" + eVar.f2392e);
        if (!eVar.f2390c || eVar.f2389b != 1073741824 || (str = eVar.m) == null) {
            eVar.f2391d = !eVar.f2391d;
            this.E.get(i2).put("select", Boolean.valueOf(eVar.f2391d));
            this.C = 0;
            this.F.notifyDataSetChanged();
            return;
        }
        if (str == null) {
            o.b(this, eVar.f2392e, eVar.f.replace(',', '\n'), null);
            return;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length > 0) {
            d.c.a.s0.k kVar = new d.c.a.s0.k(this, eVar.f2392e, strArrSplit, new d(eVar, i2));
            int i3 = eVar.o;
            d.c.a.s0.i iVar = new d.c.a.s0.i(kVar);
            d.c.a.s0.j jVar = new d.c.a.s0.j(kVar);
            kVar.f2630c.setSingleChoiceItems(kVar.f2629b, i3, iVar);
            AlertDialog alertDialogCreate = kVar.f2630c.create();
            alertDialogCreate.getListView().setOnItemLongClickListener(jVar);
            alertDialogCreate.show();
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        Log.i(EmuFunctionJni.LOG_TAG, "onItemLongClick: position=" + i2 + ",id=" + j2);
        d.c.a.j0.e eVar = this.G.get(i2);
        if (!eVar.f2390c) {
            String[] strArr = {getString(R.string.cheats_edit_option), getString(R.string.cheats_remove_option)};
            if (AppData.D) {
                new AlertDialog.Builder(this).setTitle(eVar.f2392e).setAdapter(new d.c.a.v0.h(this, strArr, new Integer[]{Integer.valueOf(R.drawable.ic_action_edit), Integer.valueOf(R.drawable.ic_action_discard)}), new e(eVar, i2)).show();
            } else {
                new AlertDialog.Builder(this).setTitle(eVar.f2392e).setItems(strArr, new f(eVar, i2)).create().show();
            }
        } else if (eVar.f2389b == 1073741824) {
            String str = eVar.l;
            if (str != null) {
                o.b(this, eVar.f2392e, str, null);
            }
        } else {
            o.b(this, eVar.f2392e, eVar.f.replace(',', '\n'), null);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            return itemId == R.id.deleteItem;
        }
        this.f.a();
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.J;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.J;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("optionArray", this.G);
        bundle.putInt("selectAll", this.C);
        bundle.putBoolean("isApplyChanged", this.w);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
        ProgressDialog progressDialog = this.I;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.I = null;
            q1.a = true;
            n.e();
        }
        Thread thread = this.H;
        if (thread != null) {
            try {
                thread.join(0);
            } catch (InterruptedException unused) {
            }
        }
    }
}
