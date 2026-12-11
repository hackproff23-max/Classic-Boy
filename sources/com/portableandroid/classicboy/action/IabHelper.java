package com.portableandroid.classicboy.action;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.util.RuntimeHttpUtils;
import d.b.a.a.b.l.o;
import d.c.a.i0.f;
import d.c.a.i0.g;
import d.c.a.i0.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class IabHelper {
    public boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1791b = "IabHelper";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1792c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1793d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1794e = false;
    public boolean f = false;
    public String g = "";
    public Context h;
    public d.a.b.a.a i;
    public ServiceConnection j;
    public int k;
    public String l;
    public String m;
    public OnIabPurchaseFinishedListener n;

    public interface OnIabPurchaseFinishedListener {
        void a(f fVar, Purchase purchase);
    }

    public interface QueryInventoryFinishedListener {
        void a(f fVar, g gVar);
    }

    public class a implements ServiceConnection {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IabHelper iabHelper = IabHelper.this;
            if (iabHelper.f1793d) {
                return;
            }
            if (iabHelper.a) {
                Log.d(iabHelper.f1791b, "Billing service connected.");
            }
            IabHelper.this.i = d.a.b.a.a.AbstractBinderC0064a.a(iBinder);
            String packageName = IabHelper.this.h.getPackageName();
            try {
                IabHelper iabHelper2 = IabHelper.this;
                if (iabHelper2.a) {
                    Log.d(iabHelper2.f1791b, "Checking for in-app billing 3 support.");
                }
                int iA = IabHelper.this.i.a(3, packageName, "inapp");
                if (iA != 0) {
                    if (this.a != null) {
                        this.a.a(new f(iA, "Error checking for billing v3 support."));
                    }
                    IabHelper.this.f1794e = false;
                    return;
                }
                IabHelper.this.c("In-app billing version 3 supported for " + packageName);
                int iA2 = IabHelper.this.i.a(3, packageName, "subs");
                if (iA2 == 0) {
                    IabHelper iabHelper3 = IabHelper.this;
                    if (iabHelper3.a) {
                        Log.d(iabHelper3.f1791b, "Subscriptions AVAILABLE.");
                    }
                    IabHelper.this.f1794e = true;
                } else {
                    IabHelper.this.c("Subscriptions NOT AVAILABLE. Response: " + iA2);
                }
                IabHelper.this.f1792c = true;
                d dVar = this.a;
                if (dVar != null) {
                    dVar.a(new f(0, "Setup successful."));
                }
            } catch (RemoteException e2) {
                d dVar2 = this.a;
                if (dVar2 != null) {
                    dVar2.a(new f(-1001, "RemoteException while setting up in-app billing."));
                }
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            IabHelper iabHelper = IabHelper.this;
            if (iabHelper.a) {
                Log.d(iabHelper.f1791b, "Billing service disconnected.");
            }
            IabHelper.this.i = null;
        }
    }

    public interface b {
    }

    public interface c {
        void a(List<Purchase> list, List<f> list2);
    }

    public interface d {
        void a(f fVar);
    }

    public IabHelper(Context context, String str) {
        this.m = null;
        this.h = context.getApplicationContext();
        this.m = str;
        if (this.a) {
            Log.d(this.f1791b, "IAB helper created.");
        }
    }

    public static String a(int i) {
        StringBuilder sb;
        String str;
        String[] strArrSplit = "0:OK/1:User Canceled/2:Unknown/3:Billing Unavailable/4:Item unavailable/5:Developer Error/6:Error/7:Item Already Owned/8:Item not owned".split("/");
        String[] strArrSplit2 = "0:OK/-1001:Remote exception during initialization/-1002:Bad response received/-1003:Purchase signature verification failed/-1004:Send intent failed/-1005:User cancelled/-1006:Unknown purchase response/-1007:Missing token/-1008:Unknown error/-1009:Subscriptions not available/-1010:Invalid consumption attempt".split("/");
        if (i <= -1000) {
            int i2 = (-1000) - i;
            if (i2 >= 0 && i2 < strArrSplit2.length) {
                return strArrSplit2[i2];
            }
            sb = new StringBuilder();
            sb.append(String.valueOf(i));
            str = ":Unknown IAB Helper Error";
        } else {
            if (i >= 0 && i < strArrSplit.length) {
                return strArrSplit[i];
            }
            sb = new StringBuilder();
            sb.append(String.valueOf(i));
            str = ":Unknown";
        }
        sb.append(str);
        return sb.toString();
    }

    public int a(Bundle bundle) {
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            if (!this.a) {
                return 0;
            }
            Log.d(this.f1791b, "Bundle with null response code, assuming OK (known issue)");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Long) obj).longValue();
        }
        d("Unexpected type for bundle response code.");
        d(obj.getClass().getName());
        StringBuilder sbA = d.a.a.a.a.a("Unexpected type for bundle response code: ");
        sbA.append(obj.getClass().getName());
        throw new RuntimeException(sbA.toString());
    }

    public int a(g gVar, String str) {
        c("Querying owned items, item type: " + str);
        c("Package name: " + this.h.getPackageName());
        String string = null;
        boolean z = false;
        do {
            c("Calling getPurchases with continuation token: " + string);
            Bundle bundleA = this.i.a(3, this.h.getPackageName(), str, string);
            int iA = a(bundleA);
            StringBuilder sbA = d.a.a.a.a.a("Owned items response: ");
            sbA.append(String.valueOf(iA));
            c(sbA.toString());
            if (iA != 0) {
                StringBuilder sbA2 = d.a.a.a.a.a("getPurchases() failed: ");
                sbA2.append(a(iA));
                c(sbA2.toString());
                return iA;
            }
            if (!bundleA.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundleA.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundleA.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                d("Bundle returned from getPurchases() doesn't contain required fields.");
                return -1002;
            }
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = bundleA.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            for (int i = 0; i < stringArrayList2.size(); i++) {
                String str2 = stringArrayList2.get(i);
                String str3 = stringArrayList3.get(i);
                String str4 = stringArrayList.get(i);
                if (o.a(this.m, str2, str3)) {
                    c("Sku is owned: " + str4);
                    Purchase purchase = new Purchase(str, str2, str3);
                    if (TextUtils.isEmpty(purchase.f1798d)) {
                        Log.w(this.f1791b, "In-app billing warning: BUG: empty/null token!");
                        c("Purchase data: " + str2);
                    }
                    gVar.f2377b.put(purchase.f1796b, purchase);
                } else {
                    Log.w(this.f1791b, "In-app billing warning: Purchase signature verification **FAILED**. Not adding item.");
                    c("   Purchase data: " + str2);
                    c("   Signature: " + str3);
                    z = true;
                }
            }
            string = bundleA.getString("INAPP_CONTINUATION_TOKEN");
            c("Continuation token: " + string);
        } while (!TextUtils.isEmpty(string));
        return z ? -1003 : 0;
    }

    public int a(String str, g gVar, List<String> list) {
        if (this.a) {
            Log.d(this.f1791b, "Querying SKU details.");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (gVar == null) {
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Purchase purchase : gVar.f2377b.values()) {
            if (purchase.a.equals(str)) {
                arrayList2.add(purchase.f1796b);
            }
        }
        arrayList.addAll(arrayList2);
        if (list != null) {
            for (String str2 : list) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.size() == 0) {
            if (this.a) {
                Log.d(this.f1791b, "queryPrices: nothing to do because there are no SKUs.");
            }
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
        Bundle bundleA = this.i.a(3, this.h.getPackageName(), str, bundle);
        if (!bundleA.containsKey("DETAILS_LIST")) {
            int iA = a(bundleA);
            if (iA == 0) {
                d("getSkuDetails() returned a bundle with neither an error nor a detail list.");
                return -1002;
            }
            StringBuilder sbA = d.a.a.a.a.a("getSkuDetails() failed: ");
            sbA.append(a(iA));
            c(sbA.toString());
            return iA;
        }
        Iterator<String> it = bundleA.getStringArrayList("DETAILS_LIST").iterator();
        while (it.hasNext()) {
            h hVar = new h(str, it.next());
            c("Got sku details: " + hVar);
            gVar.a.put(hVar.a, hVar);
        }
        return 0;
    }

    public g a(boolean z, List<String> list) throws d.c.a.i0.c {
        int iA;
        int iA2;
        a();
        a("queryInventory");
        try {
            g gVar = new g();
            int iA3 = a(gVar, "inapp");
            if (iA3 != 0) {
                throw new d.c.a.i0.c(iA3, "Error refreshing inventory (querying owned items).");
            }
            if (z && (iA2 = a("inapp", gVar, list)) != 0) {
                throw new d.c.a.i0.c(iA2, "Error refreshing inventory (querying prices of items).");
            }
            if (this.f1794e) {
                int iA4 = a(gVar, "subs");
                if (iA4 != 0) {
                    throw new d.c.a.i0.c(iA4, "Error refreshing inventory (querying owned subscriptions).");
                }
                if (z && (iA = a("subs", gVar, list)) != 0) {
                    throw new d.c.a.i0.c(iA, "Error refreshing inventory (querying prices of subscriptions).");
                }
            }
            return gVar;
        } catch (RemoteException e2) {
            throw new d.c.a.i0.c(-1001, "Remote exception while refreshing inventory.", e2);
        } catch (NullPointerException e3) {
            throw new d.c.a.i0.c(-1008, "NullPointer while refreshing inventory.", e3);
        } catch (JSONException e4) {
            throw new d.c.a.i0.c(-1002, "Error parsing JSON response while refreshing inventory.", e4);
        }
    }

    public final void a() {
        if (this.f1793d) {
            throw new IllegalStateException("IabHelper was disposed of, so it cannot be used.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.portableandroid.classicboy.action.Purchase] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void a(Activity activity, String str, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str2) {
        ?? r4;
        ?? r3;
        f fVar;
        ?? r5;
        ?? r6;
        ?? r15 = onIabPurchaseFinishedListener;
        a();
        a("launchPurchaseFlow");
        b("launchPurchaseFlow");
        ?? r14 = 0;
        r14 = 0;
        r14 = 0;
        r14 = 0;
        try {
            c("Constructing buy intent for " + str + ", item type: inapp");
            Bundle bundleA = this.i.a(3, this.h.getPackageName(), str, "inapp", str2);
            int iA = a(bundleA);
            if (iA != 0) {
                d("Unable to buy item, Error response: " + a(iA));
                c();
                f fVar2 = new f(iA, "Unable to buy item");
                r15 = r15;
                if (r15 != 0) {
                    r15.a(fVar2, null);
                    r15 = r15;
                }
            } else {
                PendingIntent pendingIntent = (PendingIntent) bundleA.getParcelable("BUY_INTENT");
                c("Launching buy intent for " + str + ". Request code: " + i);
                this.k = i;
                this.n = r15;
                this.l = "inapp";
                IntentSender intentSender = pendingIntent.getIntentSender();
                Intent intent = new Intent();
                Integer num = 0;
                int iIntValue = num.intValue();
                Integer num2 = 0;
                Integer num3 = 0;
                r4 = 0;
                int iIntValue2 = num2.intValue();
                r3 = r15;
                int iIntValue3 = num3.intValue();
                try {
                    activity.startIntentSenderForResult(intentSender, i, intent, iIntValue, iIntValue2 == true ? 1 : 0, iIntValue3);
                    r14 = iIntValue2;
                    r15 = iIntValue3;
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    d("SendIntentException while launching purchase flow for sku " + str);
                    e.printStackTrace();
                    c();
                    fVar = new f(-1004, "Failed to send intent.");
                    r6 = r3;
                    r5 = r4;
                    if (r3 == 0) {
                        return;
                    }
                    r6.a(fVar, r5);
                } catch (RemoteException e3) {
                    e = e3;
                    d("RemoteException while launching purchase flow for sku " + str);
                    e.printStackTrace();
                    c();
                    fVar = new f(-1001, "Remote exception while starting purchase flow");
                    r6 = r3;
                    r5 = r4;
                    if (r3 == 0) {
                        return;
                    }
                    r6.a(fVar, r5);
                }
            }
        } catch (IntentSender.SendIntentException e4) {
            e = e4;
            r4 = r14;
            r3 = r15;
        } catch (RemoteException e5) {
            e = e5;
            r4 = r14;
            r3 = r15;
        }
    }

    public void a(QueryInventoryFinishedListener queryInventoryFinishedListener) {
        Handler handler = new Handler();
        a();
        a("queryInventory");
        b("refresh inventory");
        new Thread(new d.c.a.i0.d(this, true, null, queryInventoryFinishedListener, handler)).start();
    }

    public void a(d dVar) {
        a();
        if (this.f1792c) {
            throw new IllegalStateException("IAB helper is already set up.");
        }
        if (this.a) {
            Log.d(this.f1791b, "Starting in-app billing setup.");
        }
        this.j = new a(dVar);
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        if (!this.h.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
            this.h.bindService(intent, this.j, 1);
        } else if (dVar != null) {
            dVar.a(new f(3, "Billing service unavailable on device."));
        }
    }

    public void a(Purchase purchase) throws d.c.a.i0.c {
        a();
        a("consume");
        if (!purchase.a.equals("inapp")) {
            throw new d.c.a.i0.c(-1010, d.a.a.a.a.a(d.a.a.a.a.a("Items of type '"), purchase.a, "' can't be consumed."));
        }
        try {
            String str = purchase.f1798d;
            String str2 = purchase.f1796b;
            if (str == null || str.equals("")) {
                d("Can't consume " + str2 + ". No token.");
                throw new d.c.a.i0.c(-1007, "PurchaseInfo is missing token for sku: " + str2 + RuntimeHttpUtils.SPACE + purchase);
            }
            c("Consuming sku: " + str2 + ", token: " + str);
            int iB = this.i.b(3, this.h.getPackageName(), str);
            if (iB == 0) {
                c("Successfully consumed sku: " + str2);
                return;
            }
            c("Error consuming consuming sku " + str2 + ". " + a(iB));
            throw new d.c.a.i0.c(iB, "Error consuming sku " + str2);
        } catch (RemoteException e2) {
            throw new d.c.a.i0.c(-1001, "Remote exception while consuming. PurchaseInfo: " + purchase, e2);
        }
    }

    public void a(String str) {
        if (this.f1792c) {
            return;
        }
        d("Illegal state for operation (" + str + "): IAB helper is not set up.");
        throw new IllegalStateException(d.a.a.a.a.b("IAB helper is not set up. Can't perform operation: ", str));
    }

    public void a(boolean z) {
        a();
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01eb A[PHI: r8 r9
      0x01eb: PHI (r8v12 d.c.a.i0.f) = (r8v9 d.c.a.i0.f), (r8v11 d.c.a.i0.f), (r8v15 d.c.a.i0.f) binds: [B:61:0x01e9, B:58:0x01bc, B:55:0x0192] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r9v13 com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener) = 
      (r9v8 com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener)
      (r9v12 com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener)
      (r9v17 com.portableandroid.classicboy.action.IabHelper$OnIabPurchaseFinishedListener)
     binds: [B:61:0x01e9, B:58:0x01bc, B:55:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean a(int i, int i2, Intent intent) {
        int iLongValue;
        f fVar;
        OnIabPurchaseFinishedListener onIabPurchaseFinishedListener;
        if (i != this.k) {
            return false;
        }
        a();
        a("handleActivityResult");
        c();
        if (intent == null) {
            d("Null data in IAB activity result.");
            f fVar2 = new f(-1002, "Null data in IAB result");
            OnIabPurchaseFinishedListener onIabPurchaseFinishedListener2 = this.n;
            if (onIabPurchaseFinishedListener2 != null) {
                onIabPurchaseFinishedListener2.a(fVar2, null);
            }
            return true;
        }
        Object obj = intent.getExtras().get("RESPONSE_CODE");
        if (obj == null) {
            d("Intent with no response code, assuming OK (known issue)");
            iLongValue = 0;
        } else if (obj instanceof Integer) {
            iLongValue = ((Integer) obj).intValue();
        } else {
            if (!(obj instanceof Long)) {
                d("Unexpected type for intent response code.");
                d(obj.getClass().getName());
                StringBuilder sbA = d.a.a.a.a.a("Unexpected type for intent response code: ");
                sbA.append(obj.getClass().getName());
                throw new RuntimeException(sbA.toString());
            }
            iLongValue = (int) ((Long) obj).longValue();
        }
        String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
        String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
        if (i2 == -1 && iLongValue == 0) {
            if (this.a) {
                Log.d(this.f1791b, "Successful resultcode from purchase activity.");
            }
            c("Purchase data: " + stringExtra);
            c("Data signature: " + stringExtra2);
            c("Extras: " + intent.getExtras());
            c("Expected item type: " + this.l);
            if (stringExtra == null || stringExtra2 == null) {
                d("BUG: either purchaseData or dataSignature is null.");
                c("Extras: " + intent.getExtras().toString());
                f fVar3 = new f(-1008, "IAB returned null purchaseData or dataSignature");
                OnIabPurchaseFinishedListener onIabPurchaseFinishedListener3 = this.n;
                if (onIabPurchaseFinishedListener3 != null) {
                    onIabPurchaseFinishedListener3.a(fVar3, null);
                }
                return true;
            }
            try {
                Purchase purchase = new Purchase(this.l, stringExtra, stringExtra2);
                String str = purchase.f1796b;
                if (!o.a(this.m, stringExtra, stringExtra2)) {
                    d("Purchase signature verification FAILED for sku " + str);
                    f fVar4 = new f(-1003, "Signature verification failed for sku " + str);
                    if (this.n != null) {
                        this.n.a(fVar4, purchase);
                    }
                    return true;
                }
                if (this.a) {
                    Log.d(this.f1791b, "Purchase signature successfully verified.");
                }
                OnIabPurchaseFinishedListener onIabPurchaseFinishedListener4 = this.n;
                if (onIabPurchaseFinishedListener4 != null) {
                    onIabPurchaseFinishedListener4.a(new f(0, "Success"), purchase);
                }
            } catch (JSONException e2) {
                d("Failed to parse purchase data.");
                e2.printStackTrace();
                f fVar5 = new f(-1002, "Failed to parse purchase data.");
                OnIabPurchaseFinishedListener onIabPurchaseFinishedListener5 = this.n;
                if (onIabPurchaseFinishedListener5 != null) {
                    onIabPurchaseFinishedListener5.a(fVar5, null);
                }
                return true;
            }
        } else {
            StringBuilder sb = new StringBuilder();
            if (i2 == -1) {
                sb.append("Result code was OK but in-app billing response was not OK: ");
                sb.append(a(iLongValue));
                c(sb.toString());
                if (this.n != null) {
                    fVar = new f(iLongValue, "Problem purchashing item.");
                    onIabPurchaseFinishedListener = this.n;
                    onIabPurchaseFinishedListener.a(fVar, null);
                }
            } else if (i2 == 0) {
                sb.append("Purchase canceled - Response: ");
                sb.append(a(iLongValue));
                c(sb.toString());
                fVar = new f(-1005, "User canceled.");
                onIabPurchaseFinishedListener = this.n;
                if (onIabPurchaseFinishedListener != null) {
                    onIabPurchaseFinishedListener.a(fVar, null);
                }
            } else {
                sb.append("Purchase failed. Result code: ");
                sb.append(Integer.toString(i2));
                sb.append(". Response: ");
                sb.append(a(iLongValue));
                d(sb.toString());
                fVar = new f(-1006, "Unknown purchase response.");
                onIabPurchaseFinishedListener = this.n;
                if (onIabPurchaseFinishedListener != null) {
                    onIabPurchaseFinishedListener.a(fVar, null);
                }
            }
        }
        return true;
    }

    public void b() {
        if (this.a) {
            Log.d(this.f1791b, "Disposing.");
        }
        this.f1792c = false;
        if (this.j != null) {
            if (this.a) {
                Log.d(this.f1791b, "Unbinding from service.");
            }
            Context context = this.h;
            if (context != null) {
                context.unbindService(this.j);
            }
        }
        this.f1793d = true;
        this.h = null;
        this.j = null;
        this.i = null;
        this.n = null;
    }

    public void b(String str) {
        if (this.f) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't start async operation (");
            sb.append(str);
            sb.append(") because another async operation(");
            throw new IllegalStateException(d.a.a.a.a.a(sb, this.g, ") is in progress."));
        }
        this.g = str;
        this.f = true;
        c("Starting async operation: " + str);
    }

    public void c() {
        StringBuilder sbA = d.a.a.a.a.a("Ending async operation: ");
        sbA.append(this.g);
        c(sbA.toString());
        this.g = "";
        this.f = false;
    }

    public void c(String str) {
        if (this.a) {
            Log.d(this.f1791b, str);
        }
    }

    public void d(String str) {
        Log.e(this.f1791b, "In-app billing error: " + str);
    }
}
