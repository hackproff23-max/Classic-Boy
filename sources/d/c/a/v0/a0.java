package d.c.a.v0;

import android.app.Activity;
import android.app.NotificationManager;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public class a0 {
    public static NotificationManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Toast f2658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Runnable f2659c;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f2661c;

        public a(String str, Activity activity) {
            this.f2660b = str;
            this.f2661c = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast toast = a0.f2658b;
            if (toast != null) {
                toast.setText(this.f2660b);
            } else {
                Toast toastMakeText = Toast.makeText(this.f2661c, this.f2660b, 0);
                a0.f2658b = toastMakeText;
                toastMakeText.setGravity(80, 0, 0);
            }
            Toast toast2 = a0.f2658b;
            if (toast2 != null) {
                toast2.show();
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f2663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Activity f2664d;

        public b(String str, boolean z, Activity activity) {
            this.f2662b = str;
            this.f2663c = z;
            this.f2664d = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast toast = a0.f2658b;
            if (toast != null) {
                toast.setText(this.f2662b);
            } else {
                Toast toastMakeText = Toast.makeText(this.f2664d, this.f2662b, this.f2663c ? 1 : 0);
                a0.f2658b = toastMakeText;
                toastMakeText.setGravity(80, 0, 0);
            }
            Toast toast2 = a0.f2658b;
            if (toast2 != null) {
                toast2.show();
            }
        }
    }

    public static void a(Activity activity, int i, Object... objArr) {
        a(activity, activity.getString(i, objArr));
    }

    public static void a(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        a aVar = new a(str, activity);
        f2659c = aVar;
        activity.runOnUiThread(aVar);
    }

    public static void a(Activity activity, boolean z, String str) {
        if (activity == null) {
            return;
        }
        b bVar = new b(str, z, activity);
        f2659c = bVar;
        activity.runOnUiThread(bVar);
    }
}
