package d.c.a.l0.n;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.InputDevice;
import com.amazonaws.mobile.config.AWSConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(9)
public class a extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseArray<a> f2435e = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2438d;

    @TargetApi(12)
    public a(InputDevice inputDevice) {
        int i;
        String str;
        List<InputDevice.MotionRange> motionRanges = inputDevice.getMotionRanges();
        ArrayList arrayList = new ArrayList();
        Iterator<InputDevice.MotionRange> it = motionRanges.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            InputDevice.MotionRange next = it.next();
            if (next.getSource() == 16777232) {
                int axis = next.getAxis();
                if (next.getMin() == -1.0f) {
                    i = 2;
                } else if (next.getMin() == 0.0f) {
                    i = 3;
                }
                a(axis, i);
                arrayList.add(Integer.valueOf(axis));
            }
        }
        Collections.sort(arrayList);
        this.f2436b = TextUtils.join(",", arrayList);
        String name = inputDevice.getName();
        switch (this.f2436b.hashCode()) {
            case -1933523749:
                a(32, 1);
                a(33, 1);
                str = "Moga Pro (HID mode)";
                break;
            case -528816963:
                a(32, 1);
                a(33, 1);
                a(34, 1);
                a(35, 1);
                a(36, 1);
                a(37, 1);
                a(38, 1);
                a(39, 1);
                str = "PS3 compatible";
                break;
            case -412618953:
                a(11, 3);
                a(14, 3);
                str = "Xbox 360 wireless";
                break;
            case 449832952:
                if (!name.contains("Sony Computer Entertainment Wireless Controller")) {
                    a(11, 3);
                    a(14, 3);
                    str = "Xbox 360 compatible";
                } else {
                    a(12, 3);
                    a(13, 3);
                    str = "PS4 compatible";
                }
                break;
            case 699487739:
                a(32, 1);
                a(33, 1);
                a(34, 1);
                a(35, 1);
                str = "OUYA controller";
                break;
            case 1247256123:
                a(19, 2);
                str = "Logitech Wingman Rumblepad";
                break;
            default:
                str = AWSConfiguration.DEFAULT;
                break;
        }
        if (name.contains("raphnet.net GC/N64_USB") || name.contains("raphnet.net GC/N64 to USB, v2") || name.contains("HuiJia  USB GamePad")) {
            a(0, 102);
            a(1, 102);
            str = "N64 USB adapter";
        }
        this.f2437c = str;
        this.f2438d = new int[arrayList.size() * 2];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            int[] iArr = this.f2438d;
            int i2 = i + 1;
            int i3 = iIntValue * 2;
            iArr[i] = -(i3 + 1);
            i = i2 + 1;
            iArr[i2] = -(i3 + 2);
        }
    }

    public static a a(InputDevice inputDevice) {
        if (inputDevice == null) {
            return null;
        }
        int iHashCode = inputDevice.hashCode();
        a aVar = f2435e.get(iHashCode);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(inputDevice);
        f2435e.put(iHashCode, aVar2);
        return aVar2;
    }

    public void a(int i, int i2) {
        if (i2 == 0) {
            this.a.delete(i);
        } else {
            this.a.put(i, i2);
        }
    }
}
