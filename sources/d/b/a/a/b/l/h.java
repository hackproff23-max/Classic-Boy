package d.b.a.a.b.l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h f1939b;

    public static final class a {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ComponentName f1941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1942d;

        public a(String str, String str2, int i) {
            o.a(str);
            this.a = str;
            o.a(str2);
            this.f1940b = str2;
            this.f1941c = null;
            this.f1942d = i;
        }

        public final Intent a() {
            return this.a != null ? new Intent(this.a).setPackage(this.f1940b) : new Intent().setComponent(this.f1941c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return b.a.a.a.a.b(this.a, aVar.a) && b.a.a.a.a.b(this.f1940b, aVar.f1940b) && b.a.a.a.a.b(this.f1941c, aVar.f1941c) && this.f1942d == aVar.f1942d;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.f1940b, this.f1941c, Integer.valueOf(this.f1942d)});
        }

        public final String toString() {
            String str = this.a;
            return str == null ? this.f1941c.flattenToString() : str;
        }
    }

    public static h a(Context context) {
        synchronized (a) {
            if (f1939b == null) {
                f1939b = new w(context.getApplicationContext());
            }
        }
        return f1939b;
    }

    public abstract boolean a(a aVar, ServiceConnection serviceConnection, String str);

    public abstract void b(a aVar, ServiceConnection serviceConnection, String str);
}
