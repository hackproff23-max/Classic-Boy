package d.c.a.l0;

import android.annotation.TargetApi;
import android.util.Log;
import android.view.InputDevice;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.v0.q1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i extends a implements d.c.a.l0.m.a.InterfaceC0092a {
    public final d.c.a.l0.n.f i;
    public final d.c.a.l0.n.e j;
    public final float k;
    public final float l;
    public final ArrayList<d.c.a.l0.m.a> m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public int x = 0;

    public i(int i, d.c.a.l0.n.f fVar, d.c.a.l0.n.e eVar, int i2, int i3, d.c.a.l0.m.a... aVarArr) {
        this.f2403d = i;
        this.f2401b = a.f.get(i - 1);
        if (i == 1) {
            a.b();
        }
        this.i = fVar;
        this.j = eVar;
        this.k = i2 / 100.0f;
        this.l = i3 / 100.0f;
        this.m = new ArrayList<>();
        for (d.c.a.l0.m.a aVar : aVarArr) {
            if (aVar != null) {
                this.m.add(aVar);
                aVar.a(this);
            }
        }
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public void a(int[] iArr, float[] fArr, int i) {
        d.c.a.l0.n.f fVar = this.i;
        if (fVar.f2447b || fVar.a.get(i, 0) == this.f2403d) {
            for (int i2 = 0; i2 < iArr.length; i2++) {
                a(iArr[i2], fArr[i2]);
            }
            a();
        }
    }

    public final boolean a(int i, float f) {
        int i2;
        int i3;
        boolean z = f > 0.5f;
        int i4 = this.j.a.get(i, -1);
        if (i4 >= 0 && i4 < 16) {
            this.f2401b.a[i4] = z;
            return true;
        }
        if (i4 < 26) {
            switch (i4) {
                case 16:
                    this.p = f;
                    c();
                    break;
                case 17:
                    this.q = f;
                    c();
                    break;
                case 18:
                    this.o = f;
                    c();
                    break;
                case 19:
                    this.n = f;
                    c();
                    break;
                case 20:
                    this.t = f;
                    d();
                    break;
                case 21:
                    this.u = f;
                    d();
                    break;
                case 22:
                    this.s = f;
                    d();
                    break;
                case 23:
                    this.r = f;
                    d();
                    break;
                case 24:
                    this.v = f;
                    if (f <= this.k) {
                        this.f2401b.f = 0.0f;
                    } else {
                        this.f2401b.f = f;
                    }
                    break;
                case 25:
                    this.w = f;
                    if (f <= this.k) {
                        this.f2401b.g = 0.0f;
                    } else {
                        this.f2401b.g = f;
                    }
                    break;
                default:
                    return false;
            }
        } else if (i4 < 41) {
            boolean[] zArr = a.h.a;
            int i5 = i4 - 26;
            if (zArr[i5] == z) {
                return true;
            }
            zArr[i5] = z;
            GameActivity gameActivity = EmuFunction.getGameActivity();
            if (!z) {
                if (i4 == 26) {
                    Log.v("PeripheralController", "FUNC_GAMESHARK");
                    if (d.c.a.o0.c.s().r()) {
                        EmuFunctionJni.emuGameShark(false);
                        return true;
                    }
                    EmuFunctionJni.CB3B3A68A63ECC360B0D9BCD58FBD631BA(0);
                    return true;
                }
                if (i4 == 31) {
                    d.c.a.v0.g.b();
                    if (!EmuFunction.isEmuPause()) {
                        EmuFunction.pauseEmulator();
                        return true;
                    }
                    Log.w(EmuFunctionJni.LOG_TAG, "[applyFunctionButton] emuResume...");
                    EmuFunction.resumeEmulator();
                    return true;
                }
                if (i4 == 32) {
                    Log.v("PeripheralController", "FUNC_FAST_FORWARD");
                    i2 = 100;
                    EmuFunctionJni.emuSetSpeed(i2);
                    return true;
                }
                if (i4 == 37) {
                    d.c.a.v0.g.b();
                    c.h.e.b.a.a(new String[]{"input", "keyevent", String.valueOf(4)}, false);
                    return true;
                }
                if (i4 == 38) {
                    d.c.a.v0.g.b();
                    if (gameActivity == null) {
                        return true;
                    }
                    if (gameActivity.L) {
                        c.h.e.b.a.a(new String[]{"input", "keyevent", String.valueOf(4)}, false);
                        return true;
                    }
                    c.h.e.b.a.a(new String[]{"input", "keyevent", String.valueOf(82)}, false);
                    return true;
                }
                return false;
            }
            switch (i4) {
                case 26:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_GAMESHARK");
                    if (d.c.a.o0.c.s().r()) {
                        EmuFunctionJni.emuGameShark(true);
                        return true;
                    }
                    EmuFunctionJni.CB3B3A68A63ECC360B0D9BCD58FBD631BA(1);
                    return true;
                case 27:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_SAVE_SLOT");
                    if (gameActivity == null) {
                        return true;
                    }
                    gameActivity.m();
                    return true;
                case 28:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_LOAD_SLOT");
                    if (gameActivity == null) {
                        return true;
                    }
                    gameActivity.l();
                    return true;
                case 29:
                case 31:
                case 37:
                case 38:
                default:
                    return false;
                case 30:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_STOP");
                    if (gameActivity == null) {
                        return true;
                    }
                    EmuFunction.shutdownEmulator(0);
                    return true;
                case 32:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_FAST_FORWARD");
                    i2 = 300;
                    EmuFunctionJni.emuSetSpeed(i2);
                    return true;
                case 33:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_FRAME_ADVANCE");
                    EmuFunctionJni.emuAdvanceFrame();
                    return true;
                case 34:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_SPEED_UP");
                    i3 = this.x + 10;
                    this.x = i3;
                    e();
                    return true;
                case 35:
                    Log.i(EmuFunctionJni.LOG_TAG, "FUNC_SPEED_DOWN");
                    i3 = this.x - 10;
                    this.x = i3;
                    e();
                    return true;
                case 36:
                    Log.i(EmuFunctionJni.LOG_TAG, "Reserved...");
                    return true;
                case 39:
                    Log.i(EmuFunctionJni.LOG_TAG, "Solar brightness increase...");
                    this.f2401b.a[22] = true;
                    return true;
                case 40:
                    Log.i(EmuFunctionJni.LOG_TAG, "Solar brightness decrease...");
                    this.f2401b.a[23] = true;
                    return true;
            }
        }
        return false;
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    @TargetApi(16)
    public boolean a(int i, float f, int i2) {
        InputDevice device;
        d.c.a.l0.n.f fVar = this.i;
        if (!(fVar.f2447b || fVar.a.get(i2, 0) == this.f2403d)) {
            return false;
        }
        if (AppData.H && (device = InputDevice.getDevice(i2)) != null) {
            EmuFunctionJni.registerVibrator(this.f2403d, device.getVibrator());
        }
        boolean zA = a(i, f);
        a();
        return zA;
    }

    @Override // d.c.a.l0.m.a.InterfaceC0092a
    public boolean a(int i, float f, int i2, int i3, int i4, int i5, int i6) {
        a.b bVar = a.g;
        bVar.a = i;
        bVar.f2405b = f;
        bVar.f2406c = i2;
        bVar.f2407d = i3;
        bVar.f2408e = i4;
        if ((this.f2402c & 16) != 0) {
            d.c.a.v0.g.a("CBLOG_WARNING", "Block pointer input!");
            return true;
        }
        int iRound = Math.round(f * 255.0f);
        a.b bVar2 = a.g;
        EmuFunctionJni.CBF05088615127F48027FBFF4D2D4D81FC(bVar2.a, iRound, bVar2.f2406c, bVar2.f2407d, bVar2.f2408e, bVar2.f, bVar2.g);
        return true;
    }

    public final void c() {
        if (this.l == 1.0f && this.k == 0.0f) {
            a.c cVar = this.f2401b;
            cVar.f2409b = this.n - this.o;
            cVar.f2410c = this.p - this.q;
            return;
        }
        float f = this.l;
        float f2 = (this.n - this.o) * f;
        float f3 = (this.p - this.q) * f;
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        float f4 = this.k;
        if (fSqrt <= f4) {
            a.c cVar2 = this.f2401b;
            cVar2.f2409b = 0.0f;
            cVar2.f2410c = 0.0f;
        } else {
            float f5 = f2 / fSqrt;
            float f6 = f3 / fSqrt;
            float fFloatValue = ((Float) q1.a(Float.valueOf((fSqrt - f4) / (1.0f - f4)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
            a.c cVar3 = this.f2401b;
            cVar3.f2409b = f5 * fFloatValue;
            cVar3.f2410c = f6 * fFloatValue;
        }
    }

    public final void d() {
        if (this.l == 1.0f && this.k == 0.0f) {
            a.c cVar = this.f2401b;
            cVar.f2411d = this.r - this.s;
            cVar.f2412e = this.t - this.u;
            return;
        }
        float f = this.l;
        float f2 = (this.r - this.s) * f;
        float f3 = (this.t - this.u) * f;
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        float f4 = this.k;
        if (fSqrt <= f4) {
            a.c cVar2 = this.f2401b;
            cVar2.f2411d = 0.0f;
            cVar2.f2412e = 0.0f;
        } else {
            float f5 = f2 / fSqrt;
            float f6 = f3 / fSqrt;
            float fFloatValue = ((Float) q1.a(Float.valueOf((fSqrt - f4) / (1.0f - f4)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
            a.c cVar3 = this.f2401b;
            cVar3.f2411d = f5 * fFloatValue;
            cVar3.f2412e = f6 * fFloatValue;
        }
    }

    public final void e() {
        EmuFunction.getGameActivity();
        EmuFunctionJni.emuSetSpeed(((Integer) q1.a((int) Integer.valueOf(this.x + 100), 10, 300)).intValue());
    }
}
