package d.c.a.m0;

import android.content.Context;
import android.os.Debug;
import com.portableandroid.classicboy.EmuFunctionJni;
import d.c.a.v0.g;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f2490c;
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2491b;

    public static c a() {
        if (f2490c == null) {
            f2490c = new c();
        }
        return f2490c;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public void a(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        this.a = true;
        g.b();
        byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(16)];
        EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, 16);
        String str = new String(bArr);
        byte[] bArr2 = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(15)];
        EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr2, 15);
        String str2 = new String(bArr2);
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)), 1000);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.length() > str2.length() && line.substring(0, str2.length()).equalsIgnoreCase(str2)) {
                            if (Integer.decode(line.substring(str2.length() + 1).trim()).intValue() > 0) {
                                bufferedReader.close();
                                z = true;
                            }
                            if ((context.getApplicationInfo().flags & 2) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 || Debug.isDebuggerConnected()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3 || z) {
                                this.f2491b = true;
                                EmuFunctionJni.CBF91AEE9FFB751EEB1A497FCC6B5168AA();
                                return;
                            }
                            return;
                        }
                        e.printStackTrace();
                        z = false;
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (!z3 || z) {
                            this.f2491b = true;
                            EmuFunctionJni.CBF91AEE9FFB751EEB1A497FCC6B5168AA();
                            return;
                        }
                        return;
                    }
                    bufferedReader.close();
                    z = false;
                    if ((context.getApplicationInfo().flags & 2) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (!z3 || z) {
                        this.f2491b = true;
                        EmuFunctionJni.CBF91AEE9FFB751EEB1A497FCC6B5168AA();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused) {
                        }
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
