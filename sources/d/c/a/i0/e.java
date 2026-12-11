package d.c.a.i0;

import android.os.Handler;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.action.IabHelper;
import com.portableandroid.classicboy.action.Purchase;
import d.c.a.h0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IabHelper.b f2369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f2370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IabHelper.c f2371e;
    public final /* synthetic */ IabHelper f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f2372b;

        public a(List list) {
            this.f2372b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            IabHelper.b bVar = eVar.f2369c;
            Purchase purchase = (Purchase) eVar.f2368b.get(0);
            f fVar = (f) this.f2372b.get(0);
            h0.e eVar2 = (h0.e) bVar;
            if (eVar2 == null) {
                throw null;
            }
            String str = "Consumption finished. Purchase: " + purchase + ", result: " + fVar;
            d.c.a.v0.g.b();
            if (h0.this.f == null) {
                return;
            }
            if (!fVar.b()) {
                String str2 = "Error: consuming failed: " + fVar;
                return;
            }
            h0.this.f2357d = true;
            EmuFunction.setFullVersion(true);
            h0.this.f2355b.b(false);
            int[] iArr = new int[5];
            for (int i = 0; i < 5; i++) {
                iArr[i] = 0;
            }
            EmuFunctionJni.CBA8B89CB8986041479305EF85EF92E439(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f2374b;

        public b(List list) {
            this.f2374b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f2371e.a(eVar.f2368b, this.f2374b);
        }
    }

    public e(IabHelper iabHelper, List list, IabHelper.b bVar, Handler handler, IabHelper.c cVar) {
        this.f = iabHelper;
        this.f2368b = list;
        this.f2369c = bVar;
        this.f2370d = handler;
        this.f2371e = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Purchase purchase : this.f2368b) {
            try {
                this.f.a(purchase);
                arrayList.add(new f(0, "Successful consume of sku " + purchase.f1796b));
            } catch (c e2) {
                arrayList.add(e2.f2360b);
            }
        }
        this.f.c();
        if (!this.f.f1793d && this.f2369c != null) {
            this.f2370d.post(new a(arrayList));
        }
        if (this.f.f1793d || this.f2371e == null) {
            return;
        }
        this.f2370d.post(new b(arrayList));
    }
}
