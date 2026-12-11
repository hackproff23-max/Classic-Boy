package c.h.d;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f960c;

    public c(Object obj, Object obj2) {
        this.f959b = obj;
        this.f960c = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (b.f949d != null) {
                b.f949d.invoke(this.f959b, this.f960c, false, "AppCompat recreation");
            } else {
                b.f950e.invoke(this.f959b, this.f960c, false);
            }
        } catch (RuntimeException e2) {
            if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                throw e2;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
