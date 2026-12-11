package com.portableandroid.classicboy;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.controllers.InputDebugActivity;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.d;
import d.c.a.l0.n.e;
import d.c.a.l0.n.i;
import d.c.a.o0.c;
import d.c.a.r;
import d.c.a.s;
import d.c.a.t;
import d.c.a.u;
import d.c.a.v;
import d.c.a.v0.a0;
import d.c.a.v0.c1;
import d.c.a.v0.g;
import d.c.a.v0.j1;
import d.c.a.v0.z;
import d.c.a.w;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InputMenuActivity extends d.c.a.k0.b implements Preference.e {
    public static final HashMap<String, Integer> G;
    public c B;
    public int C;
    public List<Integer> E;
    public String[] v;
    public int[] w;
    public ArrayList<Drawable>[] x;
    public d.c.a.s0.a y;
    public AppData z = null;
    public UserPrefs A = null;
    public final e D = new e();
    public Controller F = null;

    public class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1768b;

        public a(SwitchCompat switchCompat) {
            this.f1768b = switchCompat;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1768b.isChecked();
            g.b();
            InputMenuActivity inputMenuActivity = InputMenuActivity.this;
            UserPrefs userPrefs = inputMenuActivity.A;
            int i = inputMenuActivity.C;
            boolean zIsChecked = this.f1768b.isChecked();
            userPrefs.x0.edit().putBoolean("inputEnabled" + i, zIsChecked).apply();
        }
    }

    public class b implements c1 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            InputMenuActivity.this.D.a(this.a);
            InputMenuActivity inputMenuActivity = InputMenuActivity.this;
            inputMenuActivity.A.c(inputMenuActivity.C, inputMenuActivity.D.a());
            InputMenuActivity.this.k();
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        G = map;
        map.put("inputDirDigitalUp", 0);
        G.put("inputDirDigitalDown", 1);
        G.put("inputDirDigitalLeft", 2);
        G.put("inputDirDigitalRight", 3);
        G.put("inputFunStart", 4);
        G.put("inputFunSelect", 5);
        G.put("inputButtonCtrl1", 6);
        G.put("inputButtonCtrl2", 7);
        G.put("inputButtonCtrl3", 8);
        G.put("inputButtonCtrl4", 9);
        G.put("inputButtonCtrl5", 10);
        G.put("inputButtonCtrl6", 11);
        G.put("inputShoulderL1", 12);
        G.put("inputShoulderR1", 13);
        G.put("inputShoulderL2", 14);
        G.put("inputShoulderR2", 15);
        G.put("inputDirAnalogUp", 16);
        G.put("inputDirAnalogDown", 17);
        G.put("inputDirAnalogLeft", 18);
        G.put("inputDirAnalogRight", 19);
        G.put("specialFunctionGameShark", 26);
        G.put("specialFunctionSaveSlot", 27);
        G.put("specialFunctionLoadSlot", 28);
        G.put("specialFunctionStop", 30);
        G.put("specialFunctionPause", 31);
        G.put("specialFunctionFastForward", 32);
        G.put("specialFunctionSpeedUp", 34);
        G.put("specialFunctionSpeedDown", 35);
        G.put("specialFunctionBack", 37);
        G.put("specialFunctionMenu", 38);
    }

    public static /* synthetic */ void a(InputMenuActivity inputMenuActivity, File file) {
        if (inputMenuActivity == null) {
            throw null;
        }
        try {
            String[] strArrSplit = c.h.e.b.a.c(file).split("\n");
            String strB = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String string = strArrSplit.length > 1 ? strArrSplit[1] : Integer.toString(0);
            String string2 = strArrSplit.length > 2 ? strArrSplit[2] : Integer.toString(100);
            String str = strArrSplit.length > 3 ? strArrSplit[3] : null;
            if ((str == null || !str.equals("ver2")) && !TextUtils.isEmpty(strB)) {
                strB = e.b(strB);
            }
            inputMenuActivity.D.a(strB);
            inputMenuActivity.A.c(inputMenuActivity.C, inputMenuActivity.D.a());
            inputMenuActivity.k();
            inputMenuActivity.A.b("inputDeadzone%1$d", inputMenuActivity.C, c.h.e.b.a.b(string, 0));
            inputMenuActivity.A.b("inputSensitivity%1$d", inputMenuActivity.C, c.h.e.b.a.b(string2, 100));
        } catch (IOException e2) {
            Log.e("InputMapActivity", "Error loading profile: ", e2);
            a0.a(inputMenuActivity, inputMenuActivity.getString(R.string.toast_fileReadError, new Object[0]));
        }
    }

    public static /* synthetic */ void b(InputMenuActivity inputMenuActivity, File file) {
        if (inputMenuActivity == null) {
            throw null;
        }
        try {
            a0.a(inputMenuActivity, inputMenuActivity.getString(R.string.toast_savingFile, new Object[]{file.getName()}));
            c.h.e.b.a.a(file, inputMenuActivity.D.a() + "\n" + inputMenuActivity.A.g(inputMenuActivity.C) + "\n" + inputMenuActivity.A.i(inputMenuActivity.C) + "\nver2");
        } catch (IOException e2) {
            Log.e("InputMapActivity", "Error saving profile: ", e2);
            a0.a(inputMenuActivity, inputMenuActivity.getString(R.string.toast_fileWriteError, new Object[0]));
        }
    }

    public final void a(String str, CharSequence charSequence) {
        o.a(this, getString(R.string.confirm_title), TextUtils.isEmpty(str) ? getString(R.string.confirmUnmapAll_message, new Object[]{getTitle()}) : getString(R.string.confirmLoadProfile_message, new Object[]{charSequence, getTitle()}), new b(str));
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0369  */
    @Override // d.c.a.k0.b
    public void b(String str) throws Throwable {
        String[] strArr;
        int[] iArr;
        String str2;
        String[] strArr2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        boolean z;
        InputStream inputStream;
        InputStream inputStreamOpen;
        Bitmap bitmapDecodeStream;
        BitmapDrawable bitmapDrawable;
        int width;
        int height;
        InputStream inputStream2;
        InputStream inputStreamOpen2;
        BitmapDrawable bitmapDrawable2;
        Bitmap bitmapDecodeStream2;
        int width2;
        int height2;
        if (this.u.a("screenInputMapping") == null) {
            return;
        }
        g.b();
        k();
        Iterator<String> it = G.keySet().iterator();
        while (it.hasNext()) {
            Preference preferenceA = this.u.a(it.next());
            if (preferenceA != null) {
                preferenceA.g = this;
            }
        }
        UserPrefs userPrefs = this.A;
        AppData appData = this.z;
        this.x = new ArrayList[26];
        int i = 0;
        while (true) {
            ArrayList<Drawable>[] arrayListArr = this.x;
            if (i >= arrayListArr.length) {
                break;
            }
            arrayListArr[i] = new ArrayList<>();
            i++;
        }
        ArrayList[] arrayListArr2 = new ArrayList[26];
        for (int i2 = 0; i2 < 26; i2++) {
            arrayListArr2[i2] = new ArrayList();
        }
        this.v = new String[26];
        int i3 = 0;
        while (true) {
            strArr = this.v;
            if (i3 >= strArr.length) {
                break;
            }
            strArr[i3] = null;
            i3++;
        }
        strArr[0] = "dir_digital_up";
        strArr[1] = "dir_digital_down";
        strArr[2] = "dir_digital_left";
        strArr[3] = "dir_digital_right";
        strArr[4] = "fun_start";
        strArr[5] = "fun_select";
        strArr[6] = "button_A";
        strArr[7] = "button_B";
        strArr[8] = "button_C";
        strArr[9] = "button_X";
        strArr[10] = "button_Y";
        strArr[11] = "button_Z";
        strArr[12] = "trigger_L1";
        strArr[13] = "trigger_R1";
        strArr[14] = "trigger_L2";
        strArr[15] = "trigger_R2";
        strArr[16] = "dir_analog_up";
        strArr[17] = "dir_analog_down";
        strArr[18] = "dir_analog_left";
        strArr[19] = "dir_analog_right";
        this.w = new int[15];
        int i4 = 0;
        while (true) {
            iArr = this.w;
            if (i4 >= iArr.length) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        iArr[0] = R.drawable.ic_input_gameshark;
        iArr[1] = R.drawable.ic_save_slot;
        iArr[2] = R.drawable.ic_load_slot;
        iArr[4] = R.drawable.ic_stop;
        iArr[5] = R.drawable.ic_pause;
        iArr[6] = R.drawable.ic_fast_forward;
        iArr[11] = R.drawable.ic_back;
        iArr[12] = R.drawable.ic_menu;
        StringBuilder sb = new StringBuilder();
        sb.append(appData.w);
        String str8 = "/";
        sb.append("/");
        sb.append(userPrefs.J);
        String string = sb.toString();
        int i5 = 0;
        while (true) {
            int length = this.x.length;
            String str9 = "Reading emu icon from asset fail!";
            String str10 = EmuFunctionJni.LOG_TAG;
            String str11 = ".png";
            if (i5 < length) {
                try {
                    String str12 = this.v[i5];
                    if (str12 != null) {
                        Resources resources = getResources();
                        try {
                            inputStreamOpen2 = resources.getAssets().open(string + "/" + str12 + ".png");
                            try {
                                try {
                                    bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpen2);
                                    bitmapDrawable2 = new BitmapDrawable(resources, bitmapDecodeStream2);
                                    if (inputStreamOpen2 != null) {
                                        try {
                                            inputStreamOpen2.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream2 = inputStreamOpen2;
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException unused3) {
                                Log.e(EmuFunctionJni.LOG_TAG, "Reading emu icon from asset fail!");
                                if (inputStreamOpen2 != null) {
                                    try {
                                        inputStreamOpen2.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                bitmapDrawable2 = null;
                                bitmapDecodeStream2 = null;
                            }
                        } catch (IOException unused5) {
                            inputStreamOpen2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream2 = null;
                        }
                        if (bitmapDecodeStream2 == null) {
                            width2 = 0;
                            height2 = 0;
                        } else {
                            width2 = bitmapDecodeStream2.getWidth();
                            height2 = bitmapDecodeStream2.getHeight();
                        }
                        double d2 = width2;
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Math.round(d2 / 2.0d);
                        double d3 = height2;
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Math.round(d3 / 2.0d);
                        Rect rect = new Rect();
                        double d4 = 1.0f;
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Double.isNaN(d4);
                        Double.isNaN(d2);
                        Double.isNaN(d4);
                        Double.isNaN(d2);
                        Double.isNaN(d4);
                        int iRound = ((int) Math.round(d2 * d4)) + 0;
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d4);
                        Double.isNaN(d3);
                        Double.isNaN(d4);
                        rect.set(0, 0, iRound, ((int) Math.round(d3 * d4)) + 0);
                        if (bitmapDrawable2 != null) {
                            bitmapDrawable2.setBounds(rect);
                        }
                        if (bitmapDrawable2 != null) {
                            this.x[i5].add(bitmapDrawable2);
                            arrayListArr2[i5].add(str12);
                        }
                    } else {
                        continue;
                    }
                } catch (IndexOutOfBoundsException | Exception unused6) {
                }
                i5++;
            } else {
                int i6 = 0;
                while (true) {
                    c cVar = this.B;
                    if (i6 >= cVar.h) {
                        return;
                    }
                    try {
                        str2 = cVar.a.get(i6).B;
                    } catch (IndexOutOfBoundsException e2) {
                        e2.printStackTrace();
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit = str2.split(",");
                        int length2 = strArrSplit.length;
                        int i7 = 0;
                        while (i7 < length2) {
                            String[] strArrSplit2 = strArrSplit[i7].split(":");
                            if (strArrSplit2.length != 2 || (num = i.B.get(strArrSplit2[0])) == null || num.intValue() >= 26) {
                                strArr2 = strArrSplit;
                                str3 = str8;
                                str4 = string;
                                str5 = str9;
                                str6 = str10;
                                str7 = str11;
                            } else {
                                char c2 = 1;
                                if (TextUtils.isEmpty(strArrSplit2[1])) {
                                    strArr2 = strArrSplit;
                                    str3 = str8;
                                    str4 = string;
                                    str5 = str9;
                                    str6 = str10;
                                    str7 = str11;
                                } else {
                                    Iterator it2 = arrayListArr2[num.intValue()].iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z = true;
                                            break;
                                        } else {
                                            if (((String) it2.next()).equals(strArrSplit2[c2])) {
                                                z = false;
                                                break;
                                            }
                                            c2 = 1;
                                        }
                                    }
                                    if (z) {
                                        Resources resources2 = getResources();
                                        try {
                                            inputStreamOpen = resources2.getAssets().open(d.a.a.a.a.a(d.a.a.a.a.a(string, str8), strArrSplit2[1], str11));
                                            try {
                                                try {
                                                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                                                    strArr2 = strArrSplit;
                                                    try {
                                                        bitmapDrawable = new BitmapDrawable(resources2, bitmapDecodeStream);
                                                        if (inputStreamOpen != null) {
                                                            try {
                                                                inputStreamOpen.close();
                                                            } catch (IOException unused7) {
                                                            }
                                                        }
                                                    } catch (IOException unused8) {
                                                        Log.e(str10, str9);
                                                        if (inputStreamOpen != null) {
                                                            try {
                                                                inputStreamOpen.close();
                                                            } catch (IOException unused9) {
                                                            }
                                                        }
                                                        bitmapDecodeStream = null;
                                                        bitmapDrawable = null;
                                                    }
                                                } catch (IOException unused10) {
                                                    strArr2 = strArrSplit;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = inputStreamOpen;
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (IOException unused11) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (IOException unused12) {
                                            strArr2 = strArrSplit;
                                            inputStreamOpen = null;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = null;
                                        }
                                        if (bitmapDecodeStream == null) {
                                            width = 0;
                                            height = 0;
                                        } else {
                                            width = bitmapDecodeStream.getWidth();
                                            height = bitmapDecodeStream.getHeight();
                                        }
                                        str3 = str8;
                                        str4 = string;
                                        double d5 = width;
                                        Double.isNaN(d5);
                                        Double.isNaN(d5);
                                        Double.isNaN(d5);
                                        Math.round(d5 / 2.0d);
                                        double d6 = height;
                                        Double.isNaN(d6);
                                        Double.isNaN(d6);
                                        Double.isNaN(d6);
                                        Math.round(d6 / 2.0d);
                                        str5 = str9;
                                        Rect rect2 = new Rect();
                                        str6 = str10;
                                        str7 = str11;
                                        double d7 = 1.0f;
                                        Double.isNaN(d5);
                                        Double.isNaN(d5);
                                        Double.isNaN(d7);
                                        Double.isNaN(d5);
                                        Double.isNaN(d7);
                                        Double.isNaN(d5);
                                        Double.isNaN(d7);
                                        int iRound2 = ((int) Math.round(d5 * d7)) + 0;
                                        Double.isNaN(d6);
                                        Double.isNaN(d6);
                                        Double.isNaN(d6);
                                        Double.isNaN(d7);
                                        Double.isNaN(d6);
                                        Double.isNaN(d7);
                                        rect2.set(0, 0, iRound2, ((int) Math.round(d6 * d7)) + 0);
                                        if (bitmapDrawable != null) {
                                            bitmapDrawable.setBounds(rect2);
                                        }
                                        if (bitmapDrawable != null) {
                                            this.x[num.intValue()].add(bitmapDrawable);
                                            arrayListArr2[num.intValue()].add(strArrSplit2[1]);
                                        }
                                    } else {
                                        strArr2 = strArrSplit;
                                        str3 = str8;
                                        str4 = string;
                                        str5 = str9;
                                        str6 = str10;
                                        str7 = str11;
                                    }
                                }
                            }
                            i7++;
                            strArrSplit = strArr2;
                            str8 = str3;
                            string = str4;
                            str9 = str5;
                            str10 = str6;
                            str11 = str7;
                        }
                    }
                    i6++;
                    str8 = str8;
                    string = string;
                    str9 = str9;
                    str10 = str10;
                    str11 = str11;
                }
            }
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        int i;
        ArrayList<Drawable> arrayList;
        String str = preference.n;
        CharSequence charSequence = preference.j;
        if (charSequence != null) {
            int iIntValue = G.get(str).intValue();
            String string = getString(R.string.inputMapActivity_popupMessage1);
            String string2 = getString(R.string.inputMapActivity_popupMessage2, new Object[]{this.D.a(iIntValue)});
            String string3 = getString(R.string.inputMapActivity_popupUnmap);
            ArrayList<Drawable> arrayList2 = null;
            if (iIntValue < 26) {
                arrayList2 = this.x[iIntValue];
            } else {
                if (iIntValue < 41) {
                    i = this.w[iIntValue - 26];
                    arrayList = null;
                }
                o.a(this, iIntValue, this.F, charSequence, string, string2, string3, null, arrayList, i, new r(this, iIntValue));
            }
            arrayList = arrayList2;
            i = 0;
            o.a(this, iIntValue, this.F, charSequence, string, string2, string3, null, arrayList, i, new r(this, iIntValue));
        }
        return true;
    }

    public final void k() {
        for (String str : G.keySet()) {
            Preference preferenceA = a(str);
            if (preferenceA != null) {
                String strA = this.D.a(G.get(str).intValue());
                if (TextUtils.isEmpty(strA)) {
                    preferenceA.a((CharSequence) preferenceA.f308b.getString(R.string.input_unmapping));
                } else {
                    preferenceA.a((CharSequence) strA);
                }
            }
        }
    }

    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        Log.d(EmuFunctionJni.LOG_TAG, "InputMenuActivity: onCreate.");
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.y = d.c.a.s0.a.a();
        this.B = c.s();
        if (this.y.h) {
            Controller controller = Controller.getInstance(this);
            this.F = controller;
            o.a(controller, (Context) this);
            new d(null, this.F);
        }
        d.c.a.l0.b.a(this);
        AppData appData = new AppData(this);
        this.z = appData;
        UserPrefs userPrefs = new UserPrefs(this, appData);
        this.A = userPrefs;
        if (userPrefs.N0 != null) {
            new File(this.A.N0).mkdirs();
        }
        Bundle extras = getIntent().getExtras();
        int i = extras == null ? 1 : extras.getInt("com.portableandroid.classicboy.EXTRA_PLAYER", 1);
        this.C = i;
        this.D.a(this.A.h(i));
        this.E = this.A.O;
        setTitle(getResources().getString(R.string.inputMapActivity_title, Integer.valueOf(this.C)));
        a((String) null, R.xml.preferences_menu_input);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.input_map_activity, menu);
        boolean z = this.y.f2598c;
        g.b();
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            switchCompat.setChecked(this.A.b(this.C));
            switchCompat.setOnCheckedChangeListener(new a(switchCompat));
        } else {
            menu.removeItem(R.id.toggleSwitch);
        }
        menu.findItem(R.id.menuItem_axisInfo).setVisible(AppData.E);
        menu.findItem(R.id.menuItem_ouya).setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.F;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // d.c.a.k0.b, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        CharSequence title;
        String str;
        switch (menuItem.getItemId()) {
            case android.R.id.home:
                this.f.a();
                return true;
            case R.id.menuItem_axisInfo /* 2131362315 */:
                new AlertDialog.Builder(this).setTitle(getString(R.string.menuItem_axisInfo)).setMessage(o.a()).create().show();
                return true;
            case R.id.menuItem_controllerDiagnostics /* 2131362318 */:
                startActivity(new Intent(this, (Class<?>) InputDebugActivity.class));
                return true;
            case R.id.menuItem_controllerInfo /* 2131362319 */:
                new AlertDialog.Builder(this).setTitle(getString(R.string.menuItem_controllerInfo)).setMessage(o.d()).create().show();
                return true;
            case R.id.menuItem_deadzone /* 2131362322 */:
                o.a(this, getText(R.string.menuItem_deadzone), "%1$d %%", this.A.g(this.C), 0, 20, new v(this));
                return true;
            case R.id.menuItem_default /* 2131362323 */:
                a("0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1", menuItem.getTitle());
                return true;
            case R.id.menuItem_exit /* 2131362324 */:
                finish();
            case R.id.menuItem_gamepadDefault /* 2131362328 */:
                o.a(this, getString(R.string.confirm_title), TextUtils.isEmpty("0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1") ? getString(R.string.confirmUnmapAll_message, new Object[]{getTitle()}) : getString(R.string.confirmLoadProfile_message, new Object[]{menuItem.getTitle(), getTitle()}), new s(this, "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1"));
                return true;
            case R.id.menuItem_load /* 2131362333 */:
                o.a(this, getText(R.string.menuItem_fileLoad), null, new File(this.A.N0), null, new t(this));
                return true;
            case R.id.menuItem_n64Adapter /* 2131362334 */:
                title = menuItem.getTitle();
                str = "0:19,1:20,2:21,3:22,4:197,5:196,6:190,7:189,8:-24,9:-23,10:-29,11:-30,12:194,13:195,16:-4,17:-3,18:-2,19:-1";
                a(str, title);
                return true;
            case R.id.menuItem_ouya /* 2131362336 */:
                title = menuItem.getTitle();
                str = "0:19,1:20,2:21,3:22,4:100,5:99,6:97,7:96,8:-30,9:-29,10:-24,11:-23,12:102,13:103,14:104,15:105,16:-4,17:-3,18:-2,19:-1";
                a(str, title);
                return true;
            case R.id.menuItem_ps3 /* 2131362356 */:
                title = menuItem.getTitle();
                str = "0:19,1:20,2:21,3:22,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,15:105,16:-4,17:-3,18:-2,19:-1";
                a(str, title);
                return true;
            case R.id.menuItem_save /* 2131362359 */:
                o.a((Context) this, getText(R.string.menuItem_fileSave), (CharSequence) null, getText(R.string.hintFileSave), 1, false, (j1) new u(this));
                return true;
            case R.id.menuItem_sensitivity /* 2131362360 */:
                o.a(this, getText(R.string.menuItem_sensitivity), "%1$d %%", this.A.i(this.C), 50, 200, new w(this));
                return true;
            case R.id.menuItem_unmapAll /* 2131362366 */:
                title = menuItem.getTitle();
                str = "";
                a(str, title);
                return true;
            case R.id.menuItem_xbox360 /* 2131362367 */:
                title = menuItem.getTitle();
                str = "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:110,6:97,7:96,8:-28,9:100,9:-27,10:99,10:-26,11:-25,12:102,13:103,14:104,14:106,15:105,15:107,16:-4,17:-3,18:-2,19:-1";
                a(str, title);
                return true;
            case R.id.menuItem_xperiaPlay /* 2131362368 */:
                title = menuItem.getTitle();
                str = "0:19,1:20,2:21,3:22,4:108,5:109,6:97,6:4,7:96,7:23,9:100,10:99,12:102,13:103";
                a(str, title);
                return true;
            default:
                return false;
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.F;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.F;
        if (controller != null) {
            controller.onResume();
        }
    }
}
