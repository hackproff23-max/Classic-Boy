package c.k.d;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class o<E> extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f1212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f1215e;

    public o(e eVar) {
        Handler handler = new Handler();
        this.f1215e = new t();
        this.f1212b = eVar;
        b.a.a.a.a.a(eVar, (Object) "context == null");
        this.f1213c = eVar;
        b.a.a.a.a.a(handler, "handler == null");
        this.f1214d = handler;
    }
}
