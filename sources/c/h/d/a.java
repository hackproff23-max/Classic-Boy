package c.h.d;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class a extends c.h.e.a {

    /* JADX INFO: renamed from: c.h.d.a$a, reason: collision with other inner class name */
    public class RunnableC0020a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String[] f944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f946d;

        public RunnableC0020a(String[] strArr, Activity activity, int i) {
            this.f944b = strArr;
            this.f945c = activity;
            this.f946d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f944b.length];
            PackageManager packageManager = this.f945c.getPackageManager();
            String packageName = this.f945c.getPackageName();
            int length = this.f944b.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f944b[i], packageName);
            }
            ((b) this.f945c).onRequestPermissionsResult(this.f946d, this.f944b, iArr);
        }
    }

    public interface b {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface c {
    }

    public interface d {
        void a(int i);
    }

    public static c a() {
        return null;
    }

    public static void a(Activity activity) {
        activity.finishAffinity();
    }

    public static void a(Activity activity, Intent intent, int i, Bundle bundle) {
        activity.startActivityForResult(intent, i, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, String[] strArr, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof d) {
                ((d) activity).a(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof b) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0020a(strArr, activity, i));
        }
    }

    public static boolean a(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT < 28 && c.h.d.b.a(activity)) {
            return;
        }
        activity.recreate();
    }
}
