package d.c.a.l0.n;

import android.content.Context;
import android.util.Log;
import android.view.InputDevice;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;

/* JADX INFO: loaded from: classes.dex */
public class f extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2447b;

    public f() {
        this.f2447b = true;
    }

    public f(String str) {
        a(str);
        this.f2447b = true;
    }

    public String a(Context context, int i) {
        String strB = "";
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (this.a.valueAt(i2) == i) {
                int iKeyAt = this.a.keyAt(i2);
                String strA = d.c.a.l0.m.a.a(iKeyAt);
                StringBuilder sbA = d.a.a.a.a.a(strB);
                sbA.append(strA == null ? context.getString(R.string.playerMap_deviceWithoutName, Integer.valueOf(iKeyAt)) : context.getString(R.string.playerMap_deviceWithName, Integer.valueOf(iKeyAt), strA));
                strB = d.a.a.a.a.b(sbA.toString(), "\n");
            }
        }
        return strB.trim();
    }

    public void a(int i, int i2) {
        if (i2 > 0 && i2 < 5) {
            this.a.put(i, i2);
            return;
        }
        Log.w("InputMap", "Invalid player specified in map(.,.): " + i2);
    }

    @Override // d.c.a.l0.n.g
    public void a(String str) {
        super.a(str);
        b();
    }

    public void a(boolean z) {
        this.f2447b = !z;
    }

    public boolean a(int i) {
        return this.a.indexOfValue(i) >= 0;
    }

    public void b() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            int iKeyAt = this.a.keyAt(size);
            if (!(((iKeyAt <= 1000 || iKeyAt > 1010) && AppData.C && InputDevice.getDevice(iKeyAt) == null) ? false : true)) {
                Log.v("PlayerMap", "Removing device " + iKeyAt + " from map");
                this.a.removeAt(size);
            }
        }
    }

    public void b(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (this.a.valueAt(size) == i) {
                this.a.removeAt(size);
            }
        }
    }
}
