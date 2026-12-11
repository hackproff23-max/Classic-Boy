package d.c.a.l0.m;

import android.annotation.TargetApi;
import android.view.InputDevice;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.v0.n1;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1<InterfaceC0092a> f2418b = new n1<>();

    /* JADX INFO: renamed from: d.c.a.l0.m.a$a, reason: collision with other inner class name */
    public interface InterfaceC0092a {
        void a(int[] iArr, float[] fArr, int i);

        boolean a(int i, float f, int i2);

        boolean a(int i, float f, int i2, int i3, int i4, int i5, int i6);
    }

    public static int a(int i, boolean z) {
        return -((i * 2) + (z ? 1 : 2));
    }

    @TargetApi(9)
    public static String a(int i) {
        InputDevice device;
        if (i > 1000 && i <= 1010) {
            StringBuilder sbA = d.a.a.a.a.a("MOGA ");
            sbA.append(i - 1000);
            return sbA.toString();
        }
        if (!AppData.C || (device = InputDevice.getDevice(i)) == null) {
            return null;
        }
        return device.getName();
    }

    public static int b(int i) {
        return ((-i) - 1) / 2;
    }

    public static boolean c(int i) {
        return (-i) % 2 == 1;
    }

    public void a() {
        this.f2418b.a.clear();
    }

    public void a(InterfaceC0092a interfaceC0092a) {
        n1<InterfaceC0092a> n1Var = this.f2418b;
        if (n1Var == null) {
            throw null;
        }
        if (interfaceC0092a == null || n1Var.a.contains(interfaceC0092a)) {
            return;
        }
        n1Var.a.add(interfaceC0092a);
    }

    public void a(int[] iArr, float[] fArr, int i) {
        Iterator<InterfaceC0092a> it = this.f2418b.a.iterator();
        while (it.hasNext()) {
            it.next().a((int[]) iArr.clone(), (float[]) fArr.clone(), i);
        }
    }

    public boolean a(int i, float f, int i2) {
        Iterator<InterfaceC0092a> it = this.f2418b.a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().a(i, f, i2)) {
                z = true;
            }
        }
        return z;
    }

    public boolean a(int i, float f, int i2, int i3, int i4, int i5, int i6) {
        Iterator<InterfaceC0092a> it = this.f2418b.a.iterator();
        while (it.hasNext()) {
            it.next().a(i, f, i2, i3, i4, i5, i6);
        }
        return true;
    }
}
