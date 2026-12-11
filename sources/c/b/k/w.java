package c.b.k;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static w f499d;
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f501c = new a();

    public static class a {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f502b;
    }

    public w(Context context, LocationManager locationManager) {
        this.a = context;
        this.f500b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f500b.isProviderEnabled(str)) {
                return this.f500b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }
}
