package d.c.a.s0;

import android.content.Context;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.N64Data;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final float H;
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2618e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final int l;
    public final boolean m;
    public final int n;
    public final int o;
    public final boolean p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final int u;
    public final int v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    public f(Context context, m mVar) {
        AppData.m(context);
        this.f2615b = mVar.a("bilinearMode", "True").equals("True");
        this.f2616c = mVar.a("enableHalosRemoval", "True").equals("True");
        this.f2617d = N64Data.a(mVar, "MaxAnisotropy", 0);
        this.f2618e = mVar.a("EnableNoise", "True").equals("True");
        this.f = mVar.a("EnableLOD", "True").equals("True");
        this.g = mVar.a("EnableHWLighting", "False").equals("True");
        this.j = N64Data.a(mVar, "CorrectTexrectCoords", 0);
        this.l = N64Data.a(mVar, "BackgroundsMode", 0);
        this.h = mVar.a("EnableLegacyBlending", "True").equals("True");
        this.i = mVar.a("EnableFragmentDepthWrite", "False").equals("True");
        this.m = mVar.a("EnableFBEmulation", "True").equals("True");
        this.n = N64Data.a(mVar, "BufferSwapMode", 2);
        this.o = N64Data.a(mVar, "EnableCopyColorToRDRAM", 0);
        this.p = mVar.a("EnableCopyAuxiliaryToRDRAM", "False").equals("True");
        this.q = N64Data.a(mVar, "EnableCopyDepthToRDRAM", 2);
        this.r = mVar.a("EnableCopyColorFromRDRAM", "False").equals("True");
        this.s = mVar.a("EnableN64DepthCompare", "False").equals("True");
        this.t = mVar.a("ForceDepthBufferClear", "False").equals("True");
        this.a = mVar.a("FXAA", "False").equals("True");
        boolean zEquals = mVar.a("EnableNativeResTexrects", "False").equals("True");
        this.k = zEquals;
        this.u = zEquals ? 0 : N64Data.a(mVar, "UseNativeResolutionFactor", 0);
        this.v = N64Data.a(mVar, "txFilterMode", 0);
        this.w = this.k ? 0 : N64Data.a(mVar, "txEnhancementMode", 0);
        this.x = mVar.a("txDeposterize", "False").equals("True");
        this.y = mVar.a("txFilterIgnoreBG", "True").equals("True");
        this.z = N64Data.a(mVar, "txCacheSize", 128);
        this.A = mVar.a("txHiresEnable", "False").equals("True");
        this.B = mVar.a("txHiresFullAlphaChannel", "False").equals("True");
        this.C = mVar.a("txHresAltCRC", "False").equals("True");
        this.D = mVar.a("txCacheCompression", "True").equals("True");
        this.E = mVar.a("txForce16bpp", "False").equals("True");
        this.F = mVar.a("txSaveCache", "False").equals("True");
        this.G = mVar.a("ForceGammaCorrection", "False").equals("True");
        this.H = N64Data.a(mVar, "GammaCorrectionLevel", 10) / 10.0f;
    }
}
