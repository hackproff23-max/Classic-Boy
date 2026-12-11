package d.c.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.action.IabHelper;
import com.portableandroid.classicboy.action.Purchase;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.b1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h0 {
    public Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UserPrefs f2355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Purchase f2356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2358e;
    public IabHelper f;
    public IabHelper.QueryInventoryFinishedListener g = new c();
    public IabHelper.OnIabPurchaseFinishedListener h = new d();
    public IabHelper.b i = new e();

    public class a implements IabHelper.d {
        public a() {
        }

        @Override // com.portableandroid.classicboy.action.IabHelper.d
        public void a(d.c.a.i0.f fVar) {
            d.c.a.v0.g.b();
            if (fVar.b()) {
                h0 h0Var = h0.this;
                IabHelper iabHelper = h0Var.f;
                if (iabHelper == null) {
                    return;
                }
                iabHelper.a(h0Var.g);
                return;
            }
            String str = "Error: Problem setting up IAP: " + fVar;
            IabHelper iabHelper2 = h0.this.f;
            if (iabHelper2 != null) {
                iabHelper2.b();
                h0.this.f = null;
            }
        }
    }

    public class b implements b1 {
        public b() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                d.c.a.v0.g.b();
                int[] iArr = new int[5];
                for (int i2 = 0; i2 < 5; i2++) {
                    iArr[i2] = 0;
                }
                EmuFunctionJni.CBA8B89CB8986041479305EF85EF92E439(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                h0.this.f2355b.a(iArr);
                h0 h0Var = h0.this;
                Purchase purchase = h0Var.f2356c;
                if (purchase == null || !purchase.f1796b.equals(h0Var.f2358e)) {
                    h0 h0Var2 = h0.this;
                    Purchase purchase2 = h0Var2.f2356c;
                    if (purchase2 != null) {
                        String str = purchase2.f1796b;
                        String str2 = h0Var2.f2358e;
                        return;
                    }
                    return;
                }
                h0 h0Var3 = h0.this;
                IabHelper iabHelper = h0Var3.f;
                Purchase purchase3 = h0Var3.f2356c;
                IabHelper.b bVar = h0Var3.i;
                iabHelper.a();
                iabHelper.a("consume");
                ArrayList arrayList = new ArrayList();
                arrayList.add(purchase3);
                Handler handler = new Handler();
                iabHelper.b("consume");
                new Thread(new d.c.a.i0.e(iabHelper, arrayList, bVar, handler, null)).start();
            }
        }
    }

    public class c implements IabHelper.QueryInventoryFinishedListener {
        public c() {
        }

        @Override // com.portableandroid.classicboy.action.IabHelper.QueryInventoryFinishedListener
        public void a(d.c.a.i0.f fVar, d.c.a.i0.g gVar) {
            Log.d(EmuFunctionJni.LOG_TAG, "Query inventory finished.");
            if (h0.this.f == null) {
                return;
            }
            if (fVar.a()) {
                String str = "Error: Failed to query inventory: " + fVar;
                d.c.a.v0.g.b();
                return;
            }
            h0 h0Var = h0.this;
            h0Var.f2356c = gVar.f2377b.get(h0Var.f2358e);
            String str2 = h0.this.f2358e;
            d.c.a.v0.g.b();
            Purchase purchase = h0.this.f2356c;
            if (purchase == null) {
                return;
            }
            EmuFunction.sendData(purchase.f1797c, 0);
            h0 h0Var2 = h0.this;
            Purchase purchase2 = h0Var2.f2356c;
            h0Var2.f2357d = purchase2 == null || !h0.a(purchase2, false);
            Purchase purchase3 = h0.this.f2356c;
            EmuFunction.sendData(purchase3 == null ? "" : purchase3.f1797c, 1);
            EmuFunction.setFullVersion(h0.this.f2357d);
            h0 h0Var3 = h0.this;
            h0Var3.f2355b.b(!h0Var3.f2357d);
            boolean z = h0.this.f2357d;
            EmuFunction.isFullVersion();
            Purchase purchase4 = h0.this.f2356c;
            EmuFunction.sendData(purchase4 != null ? purchase4.f1797c : "", 2);
            if (EmuFunction.isFullVersion()) {
                h0 h0Var4 = h0.this;
                if (h0Var4.f2357d) {
                    return;
                }
                int[] iArrP = h0Var4.f2355b.p();
                if (iArrP[0] == 0 && iArrP[1] == 0 && iArrP[2] == 0 && iArrP[3] == 0 && iArrP[4] == 0) {
                    EmuFunctionJni.CBFAA3864E8FDAA2AA39EE3F1012D468CD(iArrP);
                    int i = iArrP[0];
                    int i2 = iArrP[1];
                    int i3 = iArrP[2];
                    int i4 = iArrP[3];
                    int i5 = iArrP[4];
                    h0.this.f2355b.a(iArrP);
                    h0.this.f2355b.C();
                }
            }
        }
    }

    public class d implements IabHelper.OnIabPurchaseFinishedListener {
        public d() {
        }

        @Override // com.portableandroid.classicboy.action.IabHelper.OnIabPurchaseFinishedListener
        public void a(d.c.a.i0.f fVar, Purchase purchase) {
            String str = "Purchase finished: " + fVar + ", purchase: " + purchase;
            d.c.a.v0.g.b();
            if (h0.this.f == null) {
                return;
            }
            if (fVar.a()) {
                String str2 = "ERROR: purchasing failed: " + fVar;
                return;
            }
            if (purchase == null) {
                return;
            }
            EmuFunction.sendData(purchase.f1797c, 0);
            if (h0.a(purchase, true)) {
                EmuFunction.sendData(purchase.f1797c, 1);
                if (purchase.f1796b.equals(h0.this.f2358e)) {
                    EmuFunction.setFullVersion(false);
                    h0.this.f2355b.b(true);
                    EmuFunction.sendData(purchase.f1797c, 2);
                    if (EmuFunction.isFullVersion()) {
                        int[] iArrP = h0.this.f2355b.p();
                        if (iArrP[0] == 0 && iArrP[1] == 0 && iArrP[2] == 0 && iArrP[3] == 0 && iArrP[4] == 0) {
                            EmuFunctionJni.CBFAA3864E8FDAA2AA39EE3F1012D468CD(iArrP);
                            int i = iArrP[0];
                            int i2 = iArrP[1];
                            int i3 = iArrP[2];
                            int i4 = iArrP[3];
                            int i5 = iArrP[4];
                            h0.this.f2355b.a(iArrP);
                            h0.this.f2355b.C();
                        }
                    }
                }
            }
        }
    }

    public class e implements IabHelper.b {
        public e() {
        }
    }

    public h0(Activity activity, UserPrefs userPrefs, AppData appData) {
        this.a = activity;
        this.f2355b = userPrefs;
        d.c.a.v0.g.b();
        byte[] bArr = new byte[392];
        if (appData.h) {
            EmuFunctionJni.CB9904106391A8116296C4A1D8C7B5FACD(bArr, 1);
        } else {
            EmuFunctionJni.CB9904106391A8116296C4A1D8C7B5FACD(bArr, 0);
        }
        new String(bArr);
        this.f = new IabHelper(this.a, new String(bArr));
        byte[] bArr2 = new byte[EmuFunctionJni.CB71AD1E542DA6390C234BB05A30CCE0B7(0)];
        EmuFunctionJni.CB5CF1989FC2BD8A627CE854DC9D9A2F42(bArr2, 0);
        this.f2358e = new String(bArr2);
        IabHelper iabHelper = this.f;
        iabHelper.a();
        iabHelper.a = false;
        try {
            this.f.a(new a());
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f = null;
        }
    }

    public static /* synthetic */ boolean a(Purchase purchase, boolean z) {
        if (purchase == null) {
            return false;
        }
        return !z || purchase.f1797c.substring(40).equals(d.c.a.o0.c.s().p);
    }

    public void a(boolean z) {
        if (!z || EmuFunctionJni.CB3C9A223CA17A63F0D3E00612FDA159A7() != 0) {
            if (this.f2355b.B()) {
                d.b.a.a.b.l.o.a(this.a, this.a.getString(R.string.confirm_title), "Do you want to consume?", new b());
                return;
            } else {
                d.c.a.v0.g.b();
                EmuFunctionJni.msgActivity = this.a;
                EmuFunctionJni.CB3A35308F3C867122156DD86215B33427(4);
                EmuFunctionJni.msgActivity = null;
                return;
            }
        }
        IabHelper iabHelper = this.f;
        d.c.a.v0.g.b();
        if (iabHelper != null) {
            EmuFunctionJni.CB7FC4171591D33277943C238932879A1A();
            if (EmuFunctionJni.plHeader != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(EmuFunctionJni.plHeader);
                d.c.a.o0.c cVarS = d.c.a.o0.c.s();
                Activity activity = this.a;
                if (cVarS.p == null) {
                    cVarS.p = d.c.a.s0.c.a(activity);
                }
                sb.append(cVarS.p);
                this.f.a(this.a, this.f2358e, 10000, this.h, sb.toString());
            }
        }
    }

    public boolean a(int i, int i2, Intent intent) {
        String str = "onActivityResult(" + i + "," + i2 + "," + intent;
        d.c.a.v0.g.b();
        IabHelper iabHelper = this.f;
        return iabHelper != null && iabHelper.a(i, i2, intent);
    }
}
