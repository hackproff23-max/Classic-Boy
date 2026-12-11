package d.b.a.a.b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import d.b.a.a.b.l.b0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class g {

    @Deprecated
    public static final int a = 12451000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f1883b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f1884c = new AtomicBoolean();

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x012a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x012c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Deprecated
    public static int a(Context context, int i) {
        boolean z;
        String str;
        PackageInfo packageInfo;
        int i2;
        int i3;
        ApplicationInfo applicationInfo;
        try {
            context.getResources().getString(i.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f1884c.get()) {
            b0.a(context);
            int i4 = b0.f1930c;
            if (i4 == 0) {
                throw new IllegalStateException("A required meta-data tag in your app's AndroidManifest.xml does not exist.  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
            if (i4 != 12451000) {
                StringBuilder sb = new StringBuilder(320);
                sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                sb.append(12451000);
                sb.append(" but found ");
                sb.append(i4);
                sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                throw new IllegalStateException(sb.toString());
            }
        }
        if (d.b.a.a.b.l.o.b(context)) {
            z = false;
        } else {
            if (d.b.a.a.b.l.o.f1946c == null) {
                d.b.a.a.b.l.o.f1946c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (d.b.a.a.b.l.o.f1946c.booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        }
        d.b.a.a.b.l.o.a(i >= 0);
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo2 = null;
        if (z) {
            try {
                packageInfo2 = packageManager.getPackageInfo("com.android.vending", 8256);
                try {
                    packageInfo = packageManager.getPackageInfo("com.google.android.gms", 64);
                    h.a(context);
                    if (h.a(packageInfo, true)) {
                        str = "Google Play services signature invalid.";
                    } else {
                        if (z || (h.a(packageInfo2, true) && packageInfo2.signatures[0].equals(packageInfo.signatures[0]))) {
                            i2 = packageInfo.versionCode;
                            if (i2 == -1) {
                                i3 = -1;
                            } else {
                                i3 = i2 / 1000;
                            }
                            if (i3 >= (i != -1 ? i / 1000 : -1)) {
                                int i5 = packageInfo.versionCode;
                                StringBuilder sb2 = new StringBuilder(77);
                                sb2.append("Google Play services out of date.  Requires ");
                                sb2.append(i);
                                sb2.append(" but found ");
                                sb2.append(i5);
                                Log.w("GooglePlayServicesUtil", sb2.toString());
                                return 2;
                            }
                            applicationInfo = packageInfo.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e2) {
                                    Log.wtf("GooglePlayServicesUtil", "Google Play services missing when getting application info.", e2);
                                    return 1;
                                }
                            }
                            if (applicationInfo.enabled) {
                                return 0;
                            }
                            return 3;
                        }
                        str = "Google Play Store signature invalid.";
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
                    return 1;
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Google Play Store is missing.";
            }
        } else {
            packageInfo = packageManager.getPackageInfo("com.google.android.gms", 64);
            h.a(context);
            if (h.a(packageInfo, true)) {
                if (z) {
                }
                i2 = packageInfo.versionCode;
                if (i2 == -1) {
                    i3 = -1;
                } else {
                    i3 = i2 / 1000;
                }
                if (i3 >= (i != -1 ? i / 1000 : -1)) {
                    applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        return 3;
                    }
                    return 0;
                }
                int i6 = packageInfo.versionCode;
                StringBuilder sb3 = new StringBuilder(77);
                sb3.append("Google Play services out of date.  Requires ");
                sb3.append(i);
                sb3.append(" but found ");
                sb3.append(i6);
                Log.w("GooglePlayServicesUtil", sb3.toString());
                return 2;
            }
            str = "Google Play services signature invalid.";
        }
        Log.w("GooglePlayServicesUtil", str);
        return 9;
    }

    @Deprecated
    public static String a(int i) {
        return a.a(i);
    }

    @Deprecated
    public static boolean b(int i) {
        return i == 1 || i == 2 || i == 3 || i == 9;
    }
}
