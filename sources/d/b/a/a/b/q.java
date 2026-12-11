package d.b.a.a.b;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static Context a;

    public static synchronized void a(Context context) {
        if (a != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            a = context.getApplicationContext();
        }
    }
}
