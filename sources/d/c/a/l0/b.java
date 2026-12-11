package d.c.a.l0;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.settings.AppData;
import d.b.a.a.b.l.o;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final int[] a = {21, 0, 278, 22, 275, 364, 352, 102, 99, 103, 100, 97, 355, 359, 96, 356, 277, 358, 0, 365, 108, 353, 19, 20, 109, 276};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2413b = {277, 19, 275, 358, 365, 109, 108, 100, 99, 353, 0, 0, 0, 0, 21, 0, 22, 364, 355, 102, 103, 97, 96, 0, 0, 0, 0, 0, 276, 20, 278, 352, 0, 359, 356};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2414c = false;

    public static KeyEvent a(KeyEvent keyEvent) {
        int i;
        int i2;
        InputDevice device = keyEvent.getDevice();
        String name = device != null ? device.getName() : null;
        if (name == null || !a(name)) {
            return keyEvent;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 0) {
            if (keyCode < 29 || keyCode > 54 || (i = a[keyCode - 29]) == 0) {
                return keyEvent;
            }
            if (keyEvent.getAction() == 0) {
                return null;
            }
            StringBuilder sbA = d.a.a.a.a.a("[Icade] action=");
            int i3 = i >>> 8;
            sbA.append(o.a(i3, false));
            sbA.append(",code=");
            int i4 = i & 255;
            sbA.append(i4);
            Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
            return new KeyEvent(i3, i4);
        }
        int scanCode = keyEvent.getScanCode();
        if (scanCode < 16 || scanCode > 50 || (i2 = f2413b[scanCode - 16]) == 0) {
            return keyEvent;
        }
        if (keyEvent.getAction() == 0) {
            return null;
        }
        StringBuilder sbA2 = d.a.a.a.a.a("[Icade] action=");
        int i5 = i2 >>> 8;
        sbA2.append(o.a(i5, false));
        sbA2.append(",code=");
        int i6 = i2 & 255;
        sbA2.append(i6);
        Log.i(EmuFunctionJni.LOG_TAG, sbA2.toString());
        return new KeyEvent(i5, i6);
    }

    public static boolean a(Context context) {
        f2414c = false;
        if (!AppData.b(context, "android.permission.BLUETOOTH")) {
            return false;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Set<BluetoothDevice> bondedDevices = defaultAdapter != null ? defaultAdapter.getBondedDevices() : null;
        if (bondedDevices != null) {
            Iterator<BluetoothDevice> it = bondedDevices.iterator();
            while (it.hasNext()) {
                if (a(it.next().getName())) {
                    f2414c = true;
                }
            }
        }
        return f2414c;
    }

    public static boolean a(String str) {
        return str.contains(" 8-bitty ") || str.contains(" iCade ");
    }
}
