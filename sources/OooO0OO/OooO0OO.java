package OooO0OO;

import p001OooO0o0.OooOO0;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO0OO implements Runnable {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ int f8OooO00o;

    public /* synthetic */ OooO0OO(int i) {
        this.f8OooO00o = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8OooO00o) {
            case 0:
                OooO0O0.OooO00o().f4OooO0O0 = new OooOO0(OooO0O0.OooO00o().OooOO0O);
                OooO0O0.OooO00o().f4OooO0O0.OooO00o();
                OooO0O0.OooO00o().OooOO0o = true;
                break;
            default:
                OooO0O0.OooO00o().f4OooO0O0 = new OooOO0(OooO0O0.OooO00o().OooOO0O);
                OooO0O0.OooO00o().f4OooO0O0.OooO00o();
                OooO0O0.OooO00o().OooOO0o = true;
                break;
        }
    }
}
