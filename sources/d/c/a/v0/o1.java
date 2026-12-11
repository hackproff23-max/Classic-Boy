package d.c.a.v0;

import android.app.Activity;
import android.app.ProgressDialog;
import android.text.TextUtils;
import android.util.Log;
import com.portableandroid.classicboy.CheatsActivity;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f2750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f2751c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CheatsActivity.a.C0060a c0060a = (CheatsActivity.a.C0060a) o1.this.f2750b;
            if (!TextUtils.isEmpty(c0060a.a)) {
                CheatsActivity.a aVar = CheatsActivity.a.this;
                UserPrefs userPrefs = CheatsActivity.this.t;
                String str = aVar.f1704b;
                if (userPrefs == null) {
                    throw null;
                }
                d.a.a.a.a.a(userPrefs.x0, d.c.a.o0.c.s().f() + "_lastRom", str);
                UserPrefs userPrefs2 = CheatsActivity.this.t;
                String str2 = c0060a.a;
                if (userPrefs2 == null) {
                    throw null;
                }
                d.a.a.a.a.a(userPrefs2.x0, d.c.a.o0.c.s().f() + "_lastRomId", str2);
                if (!CheatsActivity.this.y.isChecked()) {
                    CheatsActivity.a aVar2 = CheatsActivity.a.this;
                    CheatsActivity.this.a(c0060a.a, aVar2.f1705c);
                }
            }
            CheatsActivity cheatsActivity = CheatsActivity.this;
            d.c.a.j0.f fVar = cheatsActivity.u;
            if (fVar.k) {
                cheatsActivity.a(fVar.o, true);
            }
            CheatsActivity.this.k();
            ProgressDialog progressDialog = CheatsActivity.this.I;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String str, p1 p1Var, Activity activity) {
        super(str);
        this.f2750b = p1Var;
        this.f2751c = activity;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String strB;
        ArrayList<String> arrayList;
        int i;
        String strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A;
        CheatsActivity.a.C0060a c0060a = (CheatsActivity.a.C0060a) this.f2750b;
        q1.b(CheatsActivity.this);
        CheatsActivity.a aVar = CheatsActivity.a.this;
        CheatsActivity cheatsActivity = CheatsActivity.this;
        String strA = aVar.f1704b;
        if (!cheatsActivity.x) {
            q1.a = false;
            str = null;
            if (strA == null || !d.a.a.a.a.b(strA)) {
                Log.e("EmuFunctionJni.LOG_TAG", "ROM does not exist: '" + strA + "'");
                if (m.a()) {
                    String str2 = m.f2725b;
                    d.c.a.s0.b bVar = m.a;
                    if (bVar != null) {
                        bVar.a("OPEN_ROM", "fail_crash", str2);
                        m.a.b();
                    }
                }
            } else {
                n nVar = new n(cheatsActivity, null, new File(strA), true);
                if (!nVar.m || nVar.d()) {
                    if (nVar.m && nVar.d()) {
                        if (!(strA.toLowerCase(Locale.US).endsWith(".zip") && cheatsActivity.r.j() != 0) && (strB = cheatsActivity.r.b(cheatsActivity)) != null) {
                            File file = new File(strB);
                            file.mkdirs();
                            if (file.isDirectory()) {
                                cheatsActivity.runOnUiThread(new d.c.a.b(cheatsActivity, nVar));
                                cheatsActivity.runOnUiThread(new d.c.a.c(cheatsActivity));
                                if (nVar.f2730e) {
                                    try {
                                        arrayList = cheatsActivity.r.b().b().h;
                                    } catch (NullPointerException e2) {
                                        e2.printStackTrace();
                                        arrayList = null;
                                    }
                                    strA = nVar.a(strB, arrayList, false);
                                } else {
                                    strA = EmuFunctionJni.CB709CA1F4697B9F8823DFA415A9A043C8(strA, strB, cheatsActivity.r.g());
                                }
                                Log.i(EmuFunctionJni.LOG_TAG, "Return file=" + strA);
                                cheatsActivity.runOnUiThread(new d.c.a.d(cheatsActivity));
                                if (strA == null) {
                                    a0.a(cheatsActivity, q1.a ? cheatsActivity.getString(R.string.toast_operationCancelled, new Object[0]) : cheatsActivity.getString(R.string.toast_operationFailed, new Object[0]));
                                }
                                c0060a.a = str;
                                CheatsActivity.this.setRequestedOrientation(-1);
                                this.f2751c.runOnUiThread(new a());
                            }
                            i = R.string.toast_fileWriteError;
                        }
                    }
                    if (strA != null) {
                        if (cheatsActivity.r.r()) {
                            strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A = q1.a(EmuFunctionJni.getHeaderCRC(strA));
                        } else {
                            EmuFunctionJni.CBFB66A42A2419B3455ECAB462D8647C42();
                            EmuFunction.setPluginAttachPath(cheatsActivity);
                            EmuFunctionJni.CB823533AC4B3A86FD46939FAA5CEC79AB(cheatsActivity.r.l());
                            EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(8, cheatsActivity.t.G0, false);
                            EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(9, cheatsActivity.t.L0, true);
                            EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(12, cheatsActivity.r.a(cheatsActivity, "data"), false);
                            EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(7, cheatsActivity.r.a(cheatsActivity, "bios"), false);
                            EmuFunctionJni.CB471118015D09678C5B74CF0DCB9A1BBE(strA);
                            EmuFunctionJni.CB1024E52C8B4A9F650BA523972611E9ED();
                            strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A = EmuFunctionJni.CBDCAF178C6D75A50EAAFC8BDF7B10DF9A();
                            EmuFunctionJni.CB5F70FAB66421447DD2B69328ABF1D616();
                            g.b();
                            EmuFunctionJni.CBDA31B87E7BB384237DBF158BD5B40D74();
                            EmuFunctionJni.CBCBA4EF99C52E784567A0886EAAC178C9();
                        }
                        g.b();
                    }
                    c0060a.a = str;
                    CheatsActivity.this.setRequestedOrientation(-1);
                    this.f2751c.runOnUiThread(new a());
                }
                i = R.string.toast_extractorMemoryFail;
                a0.a(cheatsActivity, cheatsActivity.getString(i));
            }
            strA = null;
            if (strA != null) {
                if (cheatsActivity.r.r()) {
                    strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A = q1.a(EmuFunctionJni.getHeaderCRC(strA));
                } else {
                    EmuFunctionJni.CBFB66A42A2419B3455ECAB462D8647C42();
                    EmuFunction.setPluginAttachPath(cheatsActivity);
                    EmuFunctionJni.CB823533AC4B3A86FD46939FAA5CEC79AB(cheatsActivity.r.l());
                    EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(8, cheatsActivity.t.G0, false);
                    EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(9, cheatsActivity.t.L0, true);
                    EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(12, cheatsActivity.r.a(cheatsActivity, "data"), false);
                    EmuFunctionJni.CB4E7855833AA8DA8D2A734F8C96E3DBA4(7, cheatsActivity.r.a(cheatsActivity, "bios"), false);
                    EmuFunctionJni.CB471118015D09678C5B74CF0DCB9A1BBE(strA);
                    EmuFunctionJni.CB1024E52C8B4A9F650BA523972611E9ED();
                    strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A = EmuFunctionJni.CBDCAF178C6D75A50EAAFC8BDF7B10DF9A();
                    EmuFunctionJni.CB5F70FAB66421447DD2B69328ABF1D616();
                    g.b();
                    EmuFunctionJni.CBDA31B87E7BB384237DBF158BD5B40D74();
                    EmuFunctionJni.CBCBA4EF99C52E784567A0886EAAC178C9();
                }
                g.b();
            }
            c0060a.a = str;
            CheatsActivity.this.setRequestedOrientation(-1);
            this.f2751c.runOnUiThread(new a());
        }
        strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A = cheatsActivity.r.r() ? q1.a(EmuFunctionJni.getHeaderCRC(cheatsActivity.t.c(strA))) : EmuFunctionJni.CBDCAF178C6D75A50EAAFC8BDF7B10DF9A();
        Log.i(EmuFunctionJni.LOG_TAG, "[getRomId]Game running, get rom ID = " + strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A);
        str = strCBDCAF178C6D75A50EAAFC8BDF7B10DF9A;
        c0060a.a = str;
        CheatsActivity.this.setRequestedOrientation(-1);
        this.f2751c.runOnUiThread(new a());
    }
}
