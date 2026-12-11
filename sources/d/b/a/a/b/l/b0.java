package d.b.a.a.b.l;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f1929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1930c;

    public static void a(Context context) {
        synchronized (a) {
            if (f1929b) {
                return;
            }
            f1929b = true;
            try {
                Bundle bundle = d.b.a.a.b.n.b.b(context).a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                bundle.getString("com.google.app.id");
                f1930c = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("MetadataValueReader", "This should never happen.", e2);
            }
        }
    }
}
