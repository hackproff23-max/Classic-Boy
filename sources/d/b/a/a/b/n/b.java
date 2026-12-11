package d.b.a.a.b.n;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f1963b = new b();
    public a a = null;

    public static a b(Context context) {
        return f1963b.a(context);
    }

    public final synchronized a a(Context context) {
        if (this.a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.a = new a(context);
        }
        return this.a;
    }
}
