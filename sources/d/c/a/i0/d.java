package d.c.a.i0;

import android.os.Handler;
import com.portableandroid.classicboy.action.IabHelper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f2362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IabHelper.QueryInventoryFinishedListener f2363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Handler f2364e;
    public final /* synthetic */ IabHelper f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f2365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g f2366c;

        public a(f fVar, g gVar) {
            this.f2365b = fVar;
            this.f2366c = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2363d.a(this.f2365b, this.f2366c);
        }
    }

    public d(IabHelper iabHelper, boolean z, List list, IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener, Handler handler) {
        this.f = iabHelper;
        this.f2361b = z;
        this.f2362c = list;
        this.f2363d = queryInventoryFinishedListener;
        this.f2364e = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVarA;
        f fVar = new f(0, "Inventory refresh successful.");
        try {
            gVarA = this.f.a(this.f2361b, this.f2362c);
        } catch (c e2) {
            fVar = e2.f2360b;
            gVarA = null;
        }
        this.f.c();
        if (this.f.f1793d || this.f2363d == null) {
            return;
        }
        this.f2364e.post(new a(fVar, gVarA));
    }
}
