package d.b.a.a.b.k.g;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b.a {
    public final /* synthetic */ d a;

    public l(d dVar) {
        this.a = dVar;
    }

    @Override // d.b.a.a.b.k.g.b.a
    public final void a(boolean z) {
        Handler handler = this.a.l;
        handler.sendMessage(handler.obtainMessage(1, Boolean.valueOf(z)));
    }
}
