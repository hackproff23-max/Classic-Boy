package c.h.d;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final Class<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f950e;
    public static final Method f;
    public static final Handler g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f952c;

        public a(c cVar, Object obj) {
            this.f951b = cVar;
            this.f952c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f951b.f955b = this.f952c;
        }
    }

    /* JADX INFO: renamed from: c.h.d.b$b, reason: collision with other inner class name */
    public class RunnableC0021b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Application f953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c f954c;

        public RunnableC0021b(Application application, c cVar) {
            this.f953b = application;
            this.f954c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f953b.unregisterActivityLifecycleCallbacks(this.f954c);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Activity f956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f957d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f958e = false;
        public boolean f = false;

        public c(Activity activity) {
            this.f956c = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f956c == activity) {
                this.f956c = null;
                this.f958e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f958e || this.f || this.f957d) {
                return;
            }
            Object obj = this.f955b;
            boolean z = false;
            try {
                Object obj2 = b.f948c.get(activity);
                if (obj2 == obj) {
                    b.g.postAtFrontOfQueue(new c.h.d.c(b.f947b.get(activity), obj2));
                    z = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z) {
                this.f = true;
                this.f955b = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f956c == activity) {
                this.f957d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f947b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f948c = declaredField2;
        Class<?> cls2 = a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f949d = declaredMethod;
        Class<?> cls3 = a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f950e = declaredMethod2;
        Class<?> cls4 = a;
        if (a() && cls4 != null) {
            try {
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, Boolean.TYPE, Configuration.class, Configuration.class, Boolean.TYPE, Boolean.TYPE);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f = method;
    }

    public static boolean a() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    public static boolean a(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (a() && f == null) {
            return false;
        }
        if (f950e == null && f949d == null) {
            return false;
        }
        try {
            Object obj2 = f948c.get(activity);
            if (obj2 == null || (obj = f947b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            c cVar = new c(activity);
            application.registerActivityLifecycleCallbacks(cVar);
            g.post(new a(cVar, obj2));
            try {
                if (a()) {
                    f.invoke(obj, obj2, null, null, 0, false, null, null, false, false);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                g.post(new RunnableC0021b(application, cVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
