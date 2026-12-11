package d.b.a.a.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import d.b.a.a.b.l.y;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final int a = g.a;

    public int a(Context context, int i) {
        int iA = g.a(context, i);
        boolean z = true;
        if (iA != 18) {
            if (iA == 1) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                        while (it.hasNext()) {
                            if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                            }
                        }
                        z = context.getPackageManager().getApplicationInfo("com.google.android.gms", ProgressReportingInputStream.NOTIFICATION_THRESHOLD).enabled;
                    } catch (PackageManager.NameNotFoundException | Exception unused) {
                        z = false;
                    }
                } else {
                    z = context.getPackageManager().getApplicationInfo("com.google.android.gms", ProgressReportingInputStream.NOTIFICATION_THRESHOLD).enabled;
                }
            } else {
                z = false;
            }
        }
        if (z) {
            return 18;
        }
        return iA;
    }

    public Intent a(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            return y.a("com.google.android.gms");
        }
        if (context != null && d.b.a.a.b.l.o.b(context)) {
            return y.a();
        }
        StringBuilder sbA = d.a.a.a.a.a("gcore_");
        sbA.append(a);
        sbA.append("-");
        if (!TextUtils.isEmpty(str)) {
            sbA.append(str);
        }
        sbA.append("-");
        if (context != null) {
            sbA.append(context.getPackageName());
        }
        sbA.append("-");
        if (context != null) {
            try {
                d.b.a.a.b.n.a aVarB = d.b.a.a.b.n.b.b(context);
                sbA.append(aVarB.a.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return y.a("com.google.android.gms", sbA.toString());
    }
}
