package d.c.a.m0;

import android.os.Build;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f2492c = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f2493d = {"/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f2494e = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] f = {"goldfish"};
    public static d g;
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2495b;

    public static d e() {
        if (g == null) {
            g = new d();
        }
        return g;
    }

    public static boolean f() {
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.BOARD.startsWith("goldfish") || Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.startsWith("unknown") || Build.HARDWARE.contains("goldfish") || Build.HARDWARE.contains("ranchu") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.contains("Android SDK built") || Build.MANUFACTURER.contains("Genymotion") || Build.PRODUCT.contains("sdk_google") || Build.PRODUCT.contains("google_sdk") || Build.PRODUCT.contains("sdk") || Build.PRODUCT.contains("sdk_x86") || Build.PRODUCT.contains("sdk_x86_64") || Build.PRODUCT.contains("vbox86p") || Build.PRODUCT.contains("emulator") || Build.PRODUCT.contains("simulator");
    }

    public boolean a() {
        for (String str : f2494e) {
            if (d.a.a.a.a.b(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        for (String str : f2492c) {
            if (d.a.a.a.a.b(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean c() {
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[1024];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                String str = new String(bArr);
                for (String str2 : f) {
                    if (str.contains(str2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean d() {
        for (String str : f2493d) {
            if (d.a.a.a.a.b(str)) {
                return true;
            }
        }
        return false;
    }
}
