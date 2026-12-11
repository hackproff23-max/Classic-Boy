package d.c.a.l0;

import com.portableandroid.classicboy.EmuFunctionJni;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final ArrayList<c> f;
    public static b g;
    public static C0091a h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2402c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d.c.a.o0.c f2404e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2403d = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2401b = f.get(0);

    /* JADX INFO: renamed from: d.c.a.l0.a$a, reason: collision with other inner class name */
    public static class C0091a {
        public boolean[] a = new boolean[15];
    }

    public static class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2408e;
        public int f;
        public int g;
    }

    public static class c {
        public boolean[] a = new boolean[24];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2409b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2410c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2411d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2412e = 0.0f;
        public float f = 0.0f;
        public float g = 0.0f;
        public int h = 0;
    }

    static {
        ArrayList<c> arrayList = new ArrayList<>();
        f = arrayList;
        arrayList.add(new c());
        f.add(new c());
        f.add(new c());
        f.add(new c());
        g = new b();
        h = new C0091a();
    }

    public a() {
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        this.f2404e = cVarS;
        int i = cVarS.b().b().g;
        d.c.a.v0.g.b();
    }

    public static void b() {
        for (c cVar : f) {
            int i = 0;
            while (true) {
                boolean[] zArr = cVar.a;
                if (i < zArr.length) {
                    zArr[i] = false;
                    i++;
                }
            }
            cVar.f2409b = 0.0f;
            cVar.f2410c = 0.0f;
            cVar.f2411d = 0.0f;
            cVar.f2412e = 0.0f;
            cVar.f = 0.0f;
            cVar.g = 0.0f;
            cVar.h = 0;
        }
        int i2 = 0;
        while (true) {
            boolean[] zArr2 = h.a;
            if (i2 >= zArr2.length) {
                b bVar = g;
                bVar.a = 0;
                bVar.f2408e = 0;
                bVar.f2406c = 0;
                bVar.f2407d = 0;
                bVar.f = 0;
                bVar.g = 0;
                bVar.f2405b = 0.0f;
                return;
            }
            zArr2[i2] = false;
            i2++;
        }
    }

    public void a() {
        float fA = this.f2404e.a();
        int iRound = Math.round(this.f2401b.f2409b * fA);
        int iRound2 = Math.round(this.f2401b.f2410c * fA);
        int iRound3 = Math.round(this.f2401b.f2411d * fA);
        int iRound4 = Math.round(this.f2401b.f2412e * fA);
        int iRound5 = Math.round(this.f2401b.f * fA);
        int iRound6 = Math.round(fA * this.f2401b.g);
        if (this.f2404e.r()) {
            EmuFunctionJni.inputSetState(this.f2403d - 1, this.f2401b.a, iRound, iRound2);
            return;
        }
        int i = this.f2403d - 1;
        c cVar = this.f2401b;
        EmuFunctionJni.CB1C8F9430B9EDCF0A48DAED2769B410ED(i, cVar.a, cVar.h, iRound, iRound2, iRound3, iRound4, iRound5, iRound6);
    }

    public void a(boolean z, boolean z2, boolean z3) {
        if ((this.f2402c & 32) != 0) {
            d.c.a.v0.g.a("CBLOG_WARNING", "Block sensor input!");
            return;
        }
        float fA = this.f2404e.a();
        int iRound = Math.round(this.f2401b.f2409b * fA);
        int iRound2 = Math.round(fA * this.f2401b.f2410c);
        if (this.f2404e.r()) {
            EmuFunctionJni.setAccelerometerState(this.f2401b.a, iRound, iRound2, z, z2, z3);
        } else {
            EmuFunctionJni.CB43E020A1A77C8CED0D3E03E96FDBD503(this.f2401b.a, iRound, iRound2, z, z2, z3);
        }
    }
}
