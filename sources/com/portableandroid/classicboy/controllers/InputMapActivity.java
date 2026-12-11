package com.portableandroid.classicboy.controllers;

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
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.preference.CompatibleListPreference;
import com.portableandroid.classicboy.preference.PathPreference;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.f;
import d.c.a.l0.m.d;
import d.c.a.l0.n.e;
import d.c.a.l0.n.h;
import d.c.a.l0.n.j;
import d.c.a.o0.c;
import d.c.a.v0.a0;
import d.c.a.v0.c1;
import d.c.a.v0.g;
import d.c.a.v0.j1;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InputMapActivity extends d.c.a.k0.b implements Preference.e {
    public static final SparseArray<String> Q;
    public Drawable[] A;
    public d.c.a.s0.a B;
    public c C;
    public int G;
    public List<Integer> I;
    public j K;
    public h[] L;
    public h M;
    public h N;
    public boolean O;
    public boolean P;
    public SparseArray<String> v;
    public SparseArray<Drawable> w;
    public SparseIntArray x;
    public HashMap<String, Integer> y;
    public String[] z;
    public AppData D = null;
    public UserPrefs E = null;
    public PreferenceGroup F = null;
    public final e H = new e();
    public Controller J = null;

    public class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SwitchCompat f1800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1801c;

        public a(SwitchCompat switchCompat, String str) {
            this.f1800b = switchCompat;
            this.f1801c = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f1800b.isChecked();
            g.b();
            InputMapActivity.this.E.b(this.f1801c, this.f1800b.isChecked());
        }
    }

    public class b implements c1 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // d.c.a.v0.c1
        public void a() {
            InputMapActivity.this.H.a(this.a);
            InputMapActivity inputMapActivity = InputMapActivity.this;
            inputMapActivity.E.a(inputMapActivity.C.k, inputMapActivity.G, inputMapActivity.H.a());
            InputMapActivity.this.k();
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        Q = sparseArray;
        sparseArray.put(0, "inputDirDigitalUp");
        Q.put(1, "inputDirDigitalDown");
        Q.put(2, "inputDirDigitalLeft");
        Q.put(3, "inputDirDigitalRight");
        Q.put(4, "inputFunStart");
        Q.put(5, "inputFunSelect");
        Q.put(6, "inputButtonCtrl1");
        Q.put(7, "inputButtonCtrl2");
        Q.put(8, "inputButtonCtrl3");
        Q.put(9, "inputButtonCtrl4");
        Q.put(10, "inputButtonCtrl5");
        Q.put(11, "inputButtonCtrl6");
        Q.put(12, "inputShoulderL1");
        Q.put(13, "inputShoulderR1");
        Q.put(14, "inputShoulderL2");
        Q.put(15, "inputShoulderR2");
        Q.put(16, "inputDirAnalogUp");
        Q.put(17, "inputDirAnalogDown");
        Q.put(18, "inputDirAnalogLeft");
        Q.put(19, "inputDirAnalogRight");
        Q.put(20, "inputDirRightAnalogUp");
        Q.put(21, "inputDirRightAnalogDown");
        Q.put(22, "inputDirRightAnalogLeft");
        Q.put(23, "inputDirRightAnalogRight");
        Q.put(24, "inputTriggerLeft");
        Q.put(25, "inputTriggerRight");
        Q.put(26, "specialFunctionGameShark");
        Q.put(27, "specialFunctionSaveSlot");
        Q.put(28, "specialFunctionLoadSlot");
        Q.put(30, "specialFunctionStop");
        Q.put(31, "specialFunctionPause");
        Q.put(32, "specialFunctionFastForward");
        Q.put(34, "specialFunctionSpeedUp");
        Q.put(35, "specialFunctionSpeedDown");
        Q.put(37, "specialFunctionBack");
        Q.put(38, "specialFunctionMenu");
        Q.put(39, "specialFunctionSolarInc");
        Q.put(40, "specialFunctionSolarDec");
    }

    public static /* synthetic */ void a(InputMapActivity inputMapActivity, File file) {
        if (inputMapActivity == null) {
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
            inputMapActivity.H.a(strB);
            inputMapActivity.E.a(inputMapActivity.C.k, inputMapActivity.G, inputMapActivity.H.a());
            inputMapActivity.k();
            inputMapActivity.E.a(inputMapActivity.C.k, inputMapActivity.G, c.h.e.b.a.b(string, 0));
            inputMapActivity.E.b(inputMapActivity.C.k, inputMapActivity.G, c.h.e.b.a.b(string2, 100));
        } catch (IOException e2) {
            Log.e("InputMapActivity", "Error loading profile: ", e2);
            a0.a(inputMapActivity, inputMapActivity.getString(R.string.toast_fileReadError, new Object[0]));
        }
    }

    public static /* synthetic */ void b(InputMapActivity inputMapActivity, File file) {
        if (inputMapActivity == null) {
            throw null;
        }
        try {
            a0.a(inputMapActivity, inputMapActivity.getString(R.string.toast_savingFile, new Object[]{file.getName()}));
            c.h.e.b.a.a(file, inputMapActivity.H.a() + "\n" + inputMapActivity.E.a(inputMapActivity.C.k, inputMapActivity.G) + "\n" + inputMapActivity.E.c(inputMapActivity.C.k, inputMapActivity.G) + "\nver2");
        } catch (IOException e2) {
            Log.e("InputMapActivity", "Error saving profile: ", e2);
            a0.a(inputMapActivity, inputMapActivity.getString(R.string.toast_fileWriteError, new Object[0]));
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // d.c.a.k0.b
    public void b(String str) {
        g.b();
        PreferenceGroup preferenceGroup = (PreferenceGroup) this.u.a("screenEmuInputMapping");
        this.F = preferenceGroup;
        if (preferenceGroup != null) {
            this.y = new HashMap<>();
            Preference preferenceA = this.u.a("categoryEmuGameInput");
            if ((preferenceA instanceof PreferenceGroup) && preferenceA != null) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceA;
                preferenceGroup2.s();
                preferenceGroup2.T = true;
                for (int i = 0; i < this.w.size(); i++) {
                    int iKeyAt = this.w.keyAt(i);
                    String str2 = this.v.get(iKeyAt);
                    String str3 = this.E.R0 + "_" + Q.get(iKeyAt);
                    this.y.put(str3, Integer.valueOf(iKeyAt));
                    Drawable bitmapDrawable = this.w.get(iKeyAt);
                    if (bitmapDrawable instanceof BitmapDrawable) {
                        Bitmap bitmap = ((BitmapDrawable) bitmapDrawable).getBitmap();
                        int iA = q1.a(this, 30);
                        bitmapDrawable = new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(bitmap, iA, iA, true));
                    }
                    String strA = this.H.a(iKeyAt);
                    if (TextUtils.isEmpty(strA)) {
                        strA = getString(R.string.input_unmapping);
                    }
                    Preference preference = new Preference(this);
                    preference.c(str3);
                    if (AppData.D) {
                        preference.a(bitmapDrawable);
                    }
                    preference.b((CharSequence) str2);
                    preference.a((CharSequence) strA);
                    preference.f(true);
                    preferenceGroup2.a(preference);
                    Preference preferenceA2 = this.u.a(str3);
                    if (preferenceA2 != null) {
                        preferenceA2.g = this;
                    }
                }
            }
            Preference preferenceA3 = this.u.a("categoryEmuSpecialFunction");
            if ((preferenceA3 instanceof PreferenceGroup) && preferenceA3 != null) {
                PreferenceGroup preferenceGroup3 = (PreferenceGroup) preferenceA3;
                preferenceGroup3.s();
                preferenceGroup3.T = true;
                for (int i2 = 0; i2 < this.x.size(); i2++) {
                    int iKeyAt2 = this.x.keyAt(i2);
                    String str4 = this.v.get(iKeyAt2);
                    String str5 = this.E.R0 + "_" + Q.get(iKeyAt2);
                    this.y.put(str5, Integer.valueOf(iKeyAt2));
                    int i3 = this.x.get(iKeyAt2);
                    String strA2 = this.H.a(iKeyAt2);
                    if (TextUtils.isEmpty(strA2)) {
                        strA2 = getString(R.string.input_unmapping);
                    }
                    Preference preference2 = new Preference(this);
                    preference2.c(str5);
                    if (AppData.D) {
                        preference2.c(i3);
                    }
                    preference2.b((CharSequence) str4);
                    preference2.a((CharSequence) strA2);
                    preference2.f(true);
                    preferenceGroup3.a(preference2);
                    Preference preferenceA4 = this.u.a(str5);
                    if (preferenceA4 != null) {
                        preferenceA4.g = this;
                    }
                }
            }
            if (this.C.r()) {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(getResources().getXml(R.xml.preferences_emu_advanced));
                PreferenceCategory preferenceCategory = (PreferenceCategory) this.F.c((CharSequence) "categoryEmuAccessories");
                if (preferenceCategory == null) {
                    preferenceCategory = new PreferenceCategory(this);
                    preferenceCategory.c("categoryEmuAccessories");
                    preferenceCategory.b((CharSequence) getString(R.string.category_accessory));
                    this.F.a((Preference) preferenceCategory);
                }
                StringBuilder sbA = d.a.a.a.a.a("inputPakTypeNew");
                sbA.append(this.G);
                String string = sbA.toString();
                CompatibleListPreference compatibleListPreference = new CompatibleListPreference(this, attributeSetAsAttributeSet);
                compatibleListPreference.c(string);
                compatibleListPreference.b((CharSequence) getString(R.string.menuItem_paks));
                compatibleListPreference.Q = getString(R.string.menuItem_paks);
                compatibleListPreference.a((CharSequence) getString(R.string.selectedValue));
                if (AppData.D) {
                    compatibleListPreference.c(R.drawable.ic_controller_paks);
                }
                Resources resources = getResources();
                CharSequence[] textArray = resources.getTextArray(R.array.pakType_entries);
                CharSequence[] textArray2 = resources.getTextArray(R.array.pakType_values);
                String string2 = getString(R.string.pakType_default);
                String strB = this.E.b(string, string2);
                if (strB.equals(string2)) {
                    this.E.c(string, strB);
                }
                compatibleListPreference.u = true;
                compatibleListPreference.W = textArray;
                compatibleListPreference.X = textArray2;
                compatibleListPreference.e(strB);
                preferenceCategory.a((Preference) compatibleListPreference);
                PathPreference pathPreference = new PathPreference(this, attributeSetAsAttributeSet);
                StringBuilder sbA2 = d.a.a.a.a.a("transferPakRom");
                sbA2.append(this.G);
                String string3 = sbA2.toString();
                pathPreference.c(string3);
                pathPreference.b((CharSequence) getString(R.string.menuItem_paks_transfer, new Object[]{getString(R.string.menuItem_paks_transfer_rom)}));
                String strA3 = this.C.a(this, "data");
                pathPreference.a(this, this.E);
                g.a();
                pathPreference.d0 = strA3;
                if (AppData.D) {
                    pathPreference.c(R.drawable.ic_controller_paks);
                }
                pathPreference.u = true;
                pathPreference.X = 2;
                String strB2 = this.E.b(string3, strA3);
                if (strB2.equals(strA3)) {
                    this.E.c(string3, strB2);
                }
                pathPreference.e(strB2);
                pathPreference.a((CharSequence) strB2);
                preferenceCategory.a((Preference) pathPreference);
                PathPreference pathPreference2 = new PathPreference(this, attributeSetAsAttributeSet);
                StringBuilder sbA3 = d.a.a.a.a.a("transferPakRam");
                sbA3.append(this.G);
                String string4 = sbA3.toString();
                pathPreference2.c(string4);
                pathPreference2.b((CharSequence) getString(R.string.menuItem_paks_transfer, new Object[]{getString(R.string.menuItem_paks_transfer_ram)}));
                pathPreference2.a(this, this.E);
                g.a();
                pathPreference2.d0 = strA3;
                if (AppData.D) {
                    pathPreference2.c(R.drawable.ic_controller_paks);
                }
                pathPreference2.u = true;
                pathPreference2.X = 2;
                String strB3 = this.E.b(string4, strA3);
                if (strB3.equals(strA3)) {
                    this.E.c(string4, strB3);
                }
                pathPreference2.e(strB3);
                pathPreference2.a((CharSequence) strB3);
                preferenceCategory.a((Preference) pathPreference2);
            }
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        ArrayList arrayList;
        int i;
        String str = preference.n;
        CharSequence charSequence = preference.j;
        if (charSequence != null) {
            int iIntValue = this.y.get(str).intValue();
            String string = getString(R.string.inputMapActivity_popupMessage1);
            String string2 = getString(R.string.inputMapActivity_popupMessage2, new Object[]{this.H.a(iIntValue)});
            String string3 = getString(R.string.inputMapActivity_popupUnmap);
            ArrayList arrayList2 = null;
            if (iIntValue < 26) {
                arrayList2 = new ArrayList();
                arrayList2.add(this.w.get(iIntValue));
            } else {
                if (iIntValue < 41) {
                    arrayList = null;
                    i = this.x.get(iIntValue);
                }
                o.a(this, iIntValue, this.J, charSequence, string, string2, string3, null, arrayList, i, new d.c.a.l0.c(this, iIntValue));
            }
            arrayList = arrayList2;
            i = 0;
            o.a(this, iIntValue, this.J, charSequence, string, string2, string3, null, arrayList, i, new d.c.a.l0.c(this, iIntValue));
        }
        return true;
    }

    public final void k() {
        for (String str : this.y.keySet()) {
            Preference preferenceA = a(str);
            if (preferenceA != null) {
                String strA = this.H.a(this.y.get(str).intValue());
                if (TextUtils.isEmpty(strA)) {
                    preferenceA.a((CharSequence) preferenceA.f308b.getString(R.string.input_unmapping));
                } else {
                    preferenceA.a((CharSequence) strA);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d.c.a.k0.b, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        String[] strArr;
        InputStream inputStreamOpen;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        int width;
        int height;
        Log.d(EmuFunctionJni.LOG_TAG, "InputMenuActivity: onCreate.");
        g.a();
        this.s = true;
        super.onCreate(bundle);
        this.B = d.c.a.s0.a.a();
        this.C = c.s();
        InputStream inputStream = null;
        if (this.B.h) {
            Controller controller = Controller.getInstance(this);
            this.J = controller;
            o.a(controller, (Context) this);
            new d(null, this.J);
        }
        d.c.a.l0.b.a(this);
        AppData appData = new AppData(this);
        this.D = appData;
        this.E = new UserPrefs(this, appData);
        new File(this.E.M0).mkdirs();
        Bundle extras = getIntent().getExtras();
        int i = extras == null ? 1 : extras.getInt("com.portableandroid.classicboy.EXTRA_PLAYER", 1);
        this.G = i;
        this.H.a(this.E.b(this.C.k, i));
        UserPrefs userPrefs = this.E;
        this.I = userPrefs.O;
        AppData appData2 = this.D;
        this.A = new Drawable[26];
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.A;
            if (i2 >= drawableArr.length) {
                break;
            }
            drawableArr[i2] = null;
            i2++;
        }
        this.z = new String[26];
        int i3 = 0;
        while (true) {
            strArr = this.z;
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
        strArr[16] = "dir_analog_up";
        strArr[17] = "dir_analog_down";
        strArr[18] = "dir_analog_left";
        strArr[19] = "dir_analog_right";
        strArr[20] = "dir_analog_up";
        strArr[21] = "dir_analog_down";
        strArr[22] = "dir_analog_left";
        strArr[23] = "dir_analog_right";
        strArr[24] = "trigger_analog_l";
        strArr[25] = "trigger_analog_r";
        String str = appData2.w + "/" + userPrefs.J;
        int i4 = 0;
        while (i4 < this.A.length) {
            try {
                String str2 = this.z[i4];
                if (str2 != null) {
                    Resources resources = getResources();
                    try {
                        inputStreamOpen = resources.getAssets().open(str + "/" + str2 + ".png");
                        try {
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, bitmapDecodeStream);
                                bitmap = bitmapDecodeStream;
                                bitmapDrawable = bitmapDrawable2;
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                        bitmap = bitmapDecodeStream;
                                        bitmapDrawable = bitmapDrawable2;
                                    } catch (IOException unused) {
                                        bitmap = bitmapDecodeStream;
                                        bitmapDrawable = bitmapDrawable2;
                                    }
                                }
                            } catch (IOException unused2) {
                                Log.e(EmuFunctionJni.LOG_TAG, "Reading emu icon from asset fail!");
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                InputStream inputStream2 = inputStream;
                                bitmapDrawable = inputStream2;
                                bitmap = inputStream2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpen;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused5) {
                        inputStreamOpen = inputStream;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (bitmap == 0) {
                        height = 0;
                        width = 0;
                    } else {
                        width = bitmap.getWidth();
                        height = bitmap.getHeight();
                    }
                    double d2 = width;
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Math.round(d2 / 2.0d);
                    i4 = i4;
                    double d3 = height;
                    try {
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Math.round(d3 / 2.0d);
                        Rect rect = new Rect();
                        str = str;
                        double d4 = 1.0f;
                        try {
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
                            if (bitmapDrawable != 0) {
                                bitmapDrawable.setBounds(rect);
                            }
                            if (bitmapDrawable != 0) {
                                this.A[i4] = bitmapDrawable;
                            }
                        } catch (IndexOutOfBoundsException | Exception unused6) {
                        }
                    } catch (IndexOutOfBoundsException | Exception unused7) {
                        str = str;
                    }
                } else {
                    str = str;
                    i4 = i4;
                }
            } catch (IndexOutOfBoundsException | Exception unused8) {
            }
            i4++;
            str = str;
            inputStream = null;
        }
        String[] stringArray = getResources().getStringArray(R.array.inputMenuActivity_entries);
        String[] stringArray2 = getResources().getStringArray(R.array.inputMenuActivity_values);
        this.v = new SparseArray<>();
        for (int i5 = 0; i5 < stringArray2.length; i5++) {
            this.v.put(Integer.parseInt(stringArray2[i5]), stringArray[i5]);
        }
        UserPrefs userPrefs2 = this.E;
        this.K = new j(getResources(), userPrefs2.f1849c ? userPrefs2.o : userPrefs2.J, this.E.j, 1, true);
        this.K.a(this.E.q(), this.D.w, (String) null, this.E.A());
        this.L = this.K.b(1.0f);
        this.M = this.K.a(1.0f);
        this.N = this.K.c(1.0f);
        if (this.G == 1 || !this.K.w) {
            this.O = this.K.y;
        } else {
            this.O = false;
        }
        if (this.G == 1 || !this.K.x) {
            this.P = this.K.z;
        } else {
            this.P = false;
        }
        SparseArray<Drawable> sparseArray = new SparseArray<>();
        this.w = sparseArray;
        if (this.M != null) {
            sparseArray.put(16, this.A[16]);
            this.w.put(17, this.A[17]);
            this.w.put(18, this.A[18]);
            this.w.put(19, this.A[19]);
            if (this.O) {
                this.w.put(20, this.A[20]);
                this.w.put(21, this.A[21]);
                this.w.put(22, this.A[22]);
                this.w.put(23, this.A[23]);
            }
        }
        if (this.N != null) {
            this.w.put(0, this.A[0]);
            this.w.put(1, this.A[1]);
            this.w.put(2, this.A[2]);
            this.w.put(3, this.A[3]);
        }
        int i6 = 0;
        while (true) {
            h[] hVarArr = this.L;
            if (i6 >= hVarArr.length) {
                break;
            }
            if (hVarArr[i6] != null && i6 != 20) {
                this.w.put(i6, hVarArr[i6].f2448b.f2721b);
            }
            i6++;
        }
        if (this.P) {
            this.w.put(24, this.A[24]);
            this.w.put(25, this.A[25]);
        }
        this.x = new SparseIntArray();
        if (this.C.b().t) {
            this.x.put(39, R.drawable.ic_brightness_high);
            this.x.put(40, R.drawable.ic_brightness_medium);
        }
        this.x.put(26, R.drawable.ic_input_gameshark);
        this.x.put(27, R.drawable.ic_save_slot);
        this.x.put(28, R.drawable.ic_load_slot);
        this.x.put(30, R.drawable.ic_stop);
        this.x.put(31, R.drawable.ic_pause);
        this.x.put(37, R.drawable.ic_back);
        this.x.put(38, R.drawable.ic_menu);
        setTitle(this.E.b(this.C.h()) + RuntimeHttpUtils.SPACE + ((Object) getResources().getString(R.string.inputMapActivity_title, Integer.valueOf(this.G))));
        c.r.j.a(this);
        a((String) null, R.xml.preferences_emu_input);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.input_map_activity, menu);
        boolean z = this.B.f2598c;
        g.b();
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) menu.findItem(R.id.toggleSwitch).getActionView();
            String str = this.E.R0 + "_InputMapCustomEnabled" + this.G;
            switchCompat.setChecked(this.E.a(str, true));
            switchCompat.setOnCheckedChangeListener(new a(switchCompat, str));
        } else {
            menu.removeItem(R.id.toggleSwitch);
        }
        menu.findItem(R.id.menuItem_axisInfo).setVisible(AppData.E);
        menu.findItem(R.id.menuItem_ouya).setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.J;
        if (controller != null) {
            controller.exit();
        }
        j jVar = this.K;
        if (jVar != null) {
            jVar.a();
        }
        super.onDestroy();
    }

    @Override // d.c.a.k0.b, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        UserPrefs userPrefs;
        CharSequence title;
        String strA;
        String str = "DEFAULT";
        switch (menuItem.getItemId()) {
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
                o.a(this, getText(R.string.menuItem_deadzone), "%1$d %%", this.E.a(this.C.k, this.G), 0, 20, new d.c.a.l0.g(this));
                return true;
            case R.id.menuItem_default /* 2131362323 */:
                userPrefs = this.E;
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            case R.id.menuItem_exit /* 2131362324 */:
                finish();
                return true;
            case R.id.menuItem_gamepadDefault /* 2131362328 */:
                String strA2 = this.E.a("DEFAULT");
                o.a(this, getString(R.string.confirm_title), TextUtils.isEmpty(strA2) ? getString(R.string.confirmUnmapAll_message, new Object[]{getTitle()}) : getString(R.string.confirmLoadProfile_message, new Object[]{menuItem.getTitle(), getTitle()}), new d.c.a.l0.d(this, strA2));
                return true;
            case R.id.menuItem_load /* 2131362333 */:
                o.a(this, getText(R.string.menuItem_fileLoad), null, new File(this.E.M0), null, new d.c.a.l0.e(this));
                return true;
            case R.id.menuItem_n64Adapter /* 2131362334 */:
                userPrefs = this.E;
                str = "N64";
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            case R.id.menuItem_ouya /* 2131362336 */:
                userPrefs = this.E;
                str = "OUYA";
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            case R.id.menuItem_ps3 /* 2131362356 */:
                userPrefs = this.E;
                str = "PS3";
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            case R.id.menuItem_save /* 2131362359 */:
                o.a((Context) this, getText(R.string.menuItem_fileSave), (CharSequence) null, getText(R.string.hintFileSave), 1, false, (j1) new f(this));
                return true;
            case R.id.menuItem_sensitivity /* 2131362360 */:
                o.a(this, getText(R.string.menuItem_sensitivity), "%1$d %%", this.E.c(this.C.k, this.G), 50, 200, new d.c.a.l0.h(this));
                return true;
            case R.id.menuItem_unmapAll /* 2131362366 */:
                title = menuItem.getTitle();
                strA = "";
                a(strA, title);
                return true;
            case R.id.menuItem_xbox360 /* 2131362367 */:
                userPrefs = this.E;
                str = "XBOX360";
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            case R.id.menuItem_xperiaPlay /* 2131362368 */:
                userPrefs = this.E;
                str = "XPERIA";
                strA = userPrefs.a(str);
                title = menuItem.getTitle();
                a(strA, title);
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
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
}
