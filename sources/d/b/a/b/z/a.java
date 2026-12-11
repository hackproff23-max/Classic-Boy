package d.b.a.b.z;

import android.content.Context;
import d.b.a.a.b.l.o;
import d.b.a.b.b;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2245d;

    public a(Context context) {
        this.a = o.a(context, b.elevationOverlayEnabled, false);
        this.f2243b = o.a(context, b.elevationOverlayColor, 0);
        this.f2244c = o.a(context, b.colorSurface, 0);
        this.f2245d = context.getResources().getDisplayMetrics().density;
    }
}
