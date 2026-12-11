package c.h.d;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f973c;

    public static Bundle a(Notification.Builder builder, e eVar) {
        IconCompat iconCompatA = eVar.a();
        builder.addAction(iconCompatA != null ? iconCompatA.a() : 0, eVar.j, eVar.k);
        Bundle bundle = new Bundle(eVar.a);
        j[] jVarArr = eVar.f963c;
        if (jVarArr != null) {
            bundle.putParcelableArray("android.support.remoteInputs", a(jVarArr));
        }
        j[] jVarArr2 = eVar.f964d;
        if (jVarArr2 != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", a(jVarArr2));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", eVar.f965e);
        return bundle;
    }

    public static Bundle a(Notification notification) {
        String str;
        String str2;
        synchronized (a) {
            if (f973c) {
                return null;
            }
            try {
                if (f972b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f973c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f972b = declaredField;
                }
                Bundle bundle = (Bundle) f972b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f972b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e2) {
                e = e2;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f973c = true;
                return null;
            } catch (NoSuchFieldException e3) {
                e = e3;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f973c = true;
                return null;
            }
        }
    }

    public static Bundle a(e eVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatA = eVar.a();
        bundle.putInt("icon", iconCompatA != null ? iconCompatA.a() : 0);
        bundle.putCharSequence("title", eVar.j);
        bundle.putParcelable("actionIntent", eVar.k);
        Bundle bundle2 = eVar.a != null ? new Bundle(eVar.a) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", eVar.f965e);
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", a(eVar.f963c));
        bundle.putBoolean("showsUserInterface", eVar.f);
        bundle.putInt("semanticAction", eVar.g);
        return bundle;
    }

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle[] a(j[] jVarArr) {
        if (jVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[jVarArr.length];
        if (jVarArr.length <= 0) {
            return bundleArr;
        }
        j jVar = jVarArr[0];
        new Bundle();
        throw null;
    }
}
