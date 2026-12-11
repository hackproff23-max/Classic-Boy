package d.c.a.l0.n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import d.c.a.v0.l1;
import d.c.a.v0.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static final HashMap<String, Integer> B;
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2453c;
    public final Resources h;
    public String k;
    public a r;
    public d s;
    public f t;
    public boolean u;
    public boolean w;
    public boolean x;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2454d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2455e = -1;
    public int f = 1;
    public boolean g = false;
    public float v = 1.0f;
    public final int[] l = new int[33];
    public l1[] m = new l1[33];
    public boolean[] n = new boolean[33];
    public d.c.a.s0.b i = null;
    public d.c.a.s0.b j = null;
    public ArrayList<c> o = new ArrayList<>();
    public ArrayList<String> A = new ArrayList<>();
    public a p = null;
    public d q = null;
    public boolean y = false;
    public boolean z = false;

    public static class a {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l1 f2456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l1 f2457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l1 f2458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l1 f2459e;
        public float h;
        public float i;
        public int j;
        public int k;
        public int l;
        public boolean o;
        public int p;
        public float m = 1.0f;
        public ArrayList<l1> g = new ArrayList<>();
        public l1 f = null;
        public boolean n = true;
        public Point q = new Point();

        public a(String str, float f, float f2, l1 l1Var, l1 l1Var2, String str2, int i) {
            this.a = str;
            this.h = f;
            this.i = f2;
            this.f2456b = l1Var;
            this.f2457c = l1Var2;
            this.p = i;
        }

        public void a() {
            l1 l1Var = this.f2456b;
            if (l1Var != null) {
                l1Var.b();
            }
            l1 l1Var2 = this.f2457c;
            if (l1Var2 != null) {
                l1Var2.b();
            }
            l1 l1Var3 = this.f2458d;
            if (l1Var3 != null) {
                l1Var3.b();
            }
            l1 l1Var4 = this.f2459e;
            if (l1Var4 != null) {
                l1Var4.b();
            }
            l1 l1Var5 = this.f;
            if (l1Var5 != null) {
                l1Var5.b();
            }
            this.f2456b = null;
            this.f2457c = null;
            this.f2458d = null;
            this.f2459e = null;
            this.f = null;
            ArrayList<l1> arrayList = this.g;
            if (arrayList != null) {
                for (l1 l1Var6 : arrayList) {
                    if (l1Var6 != null) {
                        l1Var6.b();
                    }
                }
                this.g.clear();
            }
            this.g = null;
        }

        public void a(int i) {
            this.p = i;
            l1 l1Var = this.f2456b;
            if (l1Var != null) {
                l1Var.a(i);
            }
            l1 l1Var2 = this.f2457c;
            if (l1Var2 != null) {
                l1Var2.a(this.p);
            }
            l1 l1Var3 = this.f2459e;
            if (l1Var3 != null) {
                l1Var3.a(this.p);
            }
        }
    }

    public class b {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2463e;
        public float f;
        public float g;
        public float h;
        public boolean i = false;
        public c j;

        public b(i iVar, String str, float f, float f2, float f3, float f4, c cVar) {
            this.a = str;
            this.f2460b = f;
            this.f2461c = f2;
            this.f2462d = f3;
            this.f2463e = f4;
            this.j = cVar;
        }
    }

    public static class c {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2467e;
        public float f;
        public ArrayList<f> g = new ArrayList<>();

        public c(String str, float f, float f2, float f3, float f4, String str2, int i) {
            this.a = str;
            this.f2465c = f;
            this.f2466d = f2;
            this.f2467e = f3;
            this.f = f4;
            this.f2464b = str2;
        }
    }

    public static class d {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l1 f2470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l1 f2471e;
        public l1 f;
        public int h;
        public int j;
        public float i = 1.0f;
        public boolean k = true;
        public ArrayList<l1> g = new ArrayList<>();
        public boolean[] l = new boolean[8];

        public d(String str, float f, float f2, l1 l1Var, l1 l1Var2, int i, int i2, int i3) {
            this.a = str;
            this.f2468b = f;
            this.f2469c = f2;
            this.f2470d = l1Var;
            this.f2471e = l1Var2;
            this.h = i2;
            this.j = i3;
        }

        public void a() {
            l1 l1Var = this.f2470d;
            if (l1Var != null) {
                l1Var.b();
            }
            l1 l1Var2 = this.f2471e;
            if (l1Var2 != null) {
                l1Var2.b();
            }
            l1 l1Var3 = this.f;
            if (l1Var3 != null) {
                l1Var3.b();
            }
            ArrayList<l1> arrayList = this.g;
            if (arrayList != null) {
                for (l1 l1Var4 : arrayList) {
                    if (l1Var4 != null) {
                        l1Var4.b();
                    }
                }
                this.g.clear();
                this.g = null;
            }
            this.f2470d = null;
            this.f2471e = null;
            this.f = null;
        }

        public void a(int i) {
            this.j = i;
            l1 l1Var = this.f2470d;
            if (l1Var != null) {
                l1Var.a(i);
            }
            l1 l1Var2 = this.f;
            if (l1Var2 != null) {
                l1Var2.a(this.j);
            }
            ArrayList<l1> arrayList = this.g;
            if (arrayList != null) {
                Iterator<l1> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().a(this.j);
                }
            }
        }
    }

    public static class e implements Comparator<b> {
        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            float f = bVar.f2461c;
            float f2 = bVar2.f2461c;
            if (f > f2) {
                return -1;
            }
            return f < f2 ? 1 : 0;
        }
    }

    public static class f {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l1 f2474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l1 f2475e;
        public l1 f;
        public int g;
        public float h = 1.0f;
        public boolean i = true;
        public boolean j;
        public boolean k;

        public f(String str, float f, float f2, l1 l1Var, l1 l1Var2, l1 l1Var3, String str2, int i, int i2) {
            this.a = str;
            this.f2472b = f;
            this.f2473c = f2;
            this.f2474d = l1Var;
            this.f2475e = l1Var2;
            this.f = l1Var3;
            this.g = i2;
        }

        public void a(int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            l1 l1Var = this.f2474d;
            if (l1Var != null && (bitmapDrawable2 = l1Var.f2721b) != null) {
                bitmapDrawable2.setAlpha(i);
            }
            l1 l1Var2 = this.f;
            if (l1Var2 == null || (bitmapDrawable = l1Var2.f2721b) == null) {
                return;
            }
            bitmapDrawable.setAlpha(i);
        }

        public void a(Canvas canvas) {
            l1 l1Var;
            BitmapDrawable bitmapDrawable;
            l1 l1Var2 = this.f2474d;
            if (l1Var2 == null || !this.i || this.j) {
                return;
            }
            BitmapDrawable bitmapDrawable2 = l1Var2.f2721b;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.draw(canvas);
            }
            if (!this.k || (l1Var = this.f) == null || (bitmapDrawable = l1Var.f2721b) == null) {
                return;
            }
            bitmapDrawable.draw(canvas);
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        B = map;
        map.put("up", 0);
        B.put("down", 1);
        B.put("left", 2);
        B.put("right", 3);
        B.put("start", 4);
        B.put("select", 5);
        B.put("c1", 6);
        B.put("c2", 7);
        B.put("c3", 8);
        B.put("c4", 9);
        B.put("c5", 10);
        B.put("c6", 11);
        B.put("l1", 12);
        B.put("r1", 13);
        B.put("l2", 14);
        B.put("r2", 15);
        B.put("right_up", 16);
        B.put("up_right", 16);
        B.put("right_down", 17);
        B.put("down_right", 17);
        B.put("left_down", 18);
        B.put("down_left", 18);
        B.put("left_up", 19);
        B.put("up_left", 19);
        B.put("F0", 20);
        B.put("F1", 21);
        B.put("F2", 22);
        B.put("F3", 23);
        B.put("F4", 24);
        B.put("F5", 25);
        B.put("F6", 26);
        B.put("F7", 27);
        B.put("F8", 28);
        B.put("F9", 29);
        B.put("F10", 30);
        B.put("F11", 31);
        B.put("FXX", 32);
    }

    public i(Resources resources) {
        this.h = resources;
    }

    public final int a(float f2, b bVar, List<b> list, float f3) {
        boolean z = false;
        int i = 0;
        for (b bVar2 : list) {
            if (bVar2.a.equals(bVar.a)) {
                z = true;
            }
            if (z) {
                float f4 = bVar2.h;
                if (f4 + f2 > f3) {
                    break;
                }
                bVar2.h = f4 + f2;
                i++;
            }
        }
        return i;
    }

    public final int a(int i) {
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        while (true) {
            int[] iArr = this.l;
            if (i4 >= iArr.length) {
                return i2;
            }
            int iAbs = Math.abs(iArr[i4] - i);
            if (iAbs == 0) {
                return i4;
            }
            if (iAbs < i3) {
                i2 = i4;
                i3 = iAbs;
            }
            i4++;
        }
    }

    public int a(d.c.a.s0.b bVar) {
        l1 l1Var;
        String[] strArrSplit;
        int length;
        d dVar;
        d dVar2;
        String strA;
        l1 l1Var2;
        l1 l1Var3;
        a aVar;
        int iB = b();
        if (iB == 1 || iB == 2) {
            if (iB == 1 && (dVar2 = this.q) != null) {
                this.s = dVar2;
                if (this.r == null) {
                    float f2 = dVar2.f2468b;
                    float f3 = dVar2.f2469c;
                    float f4 = dVar2.i;
                    d.c.a.s0.b.c cVarA = bVar.a("ANALOG");
                    if (cVarA == null) {
                        aVar = null;
                    } else {
                        String strA2 = cVarA.a(TransferTable.COLUMN_TYPE);
                        if (this.g) {
                            l1Var2 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", cVarA.a("skin_0"), ".png"), true);
                            strA = cVarA.a("skin_1");
                            l1 l1Var4 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA, ".png"), true);
                            int i = this.f2455e;
                            if (i != -1) {
                                l1Var2.a(i);
                                l1Var4.a(this.f2455e);
                            }
                            l1Var3 = l1Var4;
                        } else {
                            strA = cVarA.a("skin");
                            l1Var2 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA, ".png"), true);
                            int i2 = this.f2455e;
                            if (i2 != -1) {
                                l1Var2.a(i2);
                            }
                            l1Var3 = null;
                        }
                        l1 l1Var5 = (l1Var2.f2722c == 0 && l1Var2.f2723d == 0) ? new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA, ".bmp"), true) : l1Var2;
                        float f5 = l1Var5.f2724e;
                        int i3 = (int) ((this.f / 100.0f) * f5);
                        int iA = (int) ((c.h.e.b.a.a(cVarA.a("max"), 55.0f) / 100.0f) * f5);
                        int iA2 = (int) ((c.h.e.b.a.a(cVarA.a("pad"), 55.0f) / 100.0f) * l1Var5.f2724e);
                        a aVar2 = new a("ANALOG", f2, f3, l1Var5, l1Var3, strA2, this.f2455e);
                        aVar2.j = i3;
                        aVar2.k = iA;
                        aVar2.l = iA2;
                        aVar2.m = f4;
                        aVar2.f2458d = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_static_analog.png"), true);
                        aVar2.f2459e = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_analog_focus.png"), true);
                        aVar = aVar2;
                    }
                    this.r = aVar;
                    if (aVar == null) {
                        return -1;
                    }
                }
                this.p = this.r;
                this.q = null;
                bVar.a();
                return 2;
            }
            a aVar3 = this.p;
            if (aVar3 != null) {
                this.r = aVar3;
                if (this.s == null) {
                    float f6 = aVar3.h;
                    float f7 = aVar3.i;
                    float f8 = aVar3.m;
                    d.c.a.s0.b.c cVarA2 = bVar.a("DIGITAL");
                    if (cVarA2 == null) {
                        dVar = null;
                    } else {
                        int iB2 = c.h.e.b.a.b(cVarA2.a("dir"), 8);
                        String strA3 = cVarA2.a("skin");
                        if (TextUtils.isEmpty(strA3)) {
                            l1Var = null;
                        } else {
                            l1 l1Var6 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA3, ".png"), true);
                            int i4 = this.f2455e;
                            if (i4 != -1) {
                                l1Var6.a(i4);
                            }
                            l1Var = l1Var6;
                        }
                        String strA4 = cVarA2.a("mask");
                        l1 l1Var7 = !TextUtils.isEmpty(strA4) ? new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA4, ".bmp"), true) : null;
                        String strA5 = cVarA2.a("focus");
                        if (strA5 == null) {
                            strArrSplit = null;
                            length = l1Var != null ? 1 : 0;
                        } else {
                            strArrSplit = strA5.split(",");
                            length = strArrSplit.length;
                        }
                        d dVar3 = new d("DIGITAL", f6, f7, l1Var, l1Var7, iB2, length, this.f2455e);
                        if (strArrSplit == null) {
                            dVar3.g.add(0, new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_digital_focus.png"), true));
                        } else {
                            int i5 = 0;
                            for (String str : strArrSplit) {
                                dVar3.g.add(i5, new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", str, ".png"), true));
                                i5++;
                            }
                        }
                        dVar3.f = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_digital_focus.png"), true);
                        dVar3.i = f8;
                        dVar = dVar3;
                    }
                    this.s = dVar;
                    if (dVar == null) {
                        return -1;
                    }
                }
                this.q = this.s;
                this.p = null;
                bVar.a();
                return 1;
            }
            iB = -1;
        } else {
            d.c.a.v0.g.a("CBLOG_ERROR", "DPAD switch error!");
        }
        bVar.a();
        return iB;
    }

    public void a() {
        a aVar = this.p;
        if (aVar != null) {
            aVar.a();
        }
        this.p = null;
        a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.r = null;
        d dVar = this.q;
        if (dVar != null) {
            dVar.a();
        }
        this.q = null;
        d dVar2 = this.s;
        if (dVar2 != null) {
            dVar2.a();
        }
        this.s = null;
        ArrayList<c> arrayList = this.o;
        if (arrayList != null) {
            for (c cVar : arrayList) {
                for (f fVar : cVar.g) {
                    l1 l1Var = fVar.f2474d;
                    if (l1Var != null) {
                        l1Var.b();
                    }
                    l1 l1Var2 = fVar.f2475e;
                    if (l1Var2 != null) {
                        l1Var2.b();
                    }
                    l1 l1Var3 = fVar.f;
                    if (l1Var3 != null) {
                        l1Var3.b();
                    }
                    fVar.f2474d = null;
                    fVar.f2475e = null;
                    fVar.f = null;
                }
                cVar.g.clear();
            }
            this.o.clear();
        }
        ArrayList<String> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.l;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = -1;
            i2++;
        }
        while (true) {
            l1[] l1VarArr = this.m;
            if (i >= l1VarArr.length) {
                return;
            }
            if (l1VarArr[i] != null) {
                l1VarArr[i].b();
            }
            this.m[i] = null;
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x037c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0380  */
    /* JADX WARN: Code duplicated, block: B:138:0x0385  */
    /* JADX WARN: Code duplicated, block: B:139:0x0388  */
    /* JADX WARN: Code duplicated, block: B:140:0x038a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0391  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:161:0x03da  */
    /* JADX WARN: Code duplicated, block: B:163:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x041f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0424  */
    /* JADX WARN: Code duplicated, block: B:179:0x042e  */
    /* JADX WARN: Code duplicated, block: B:183:0x043d A[LOOP:6: B:175:0x041d->B:183:0x043d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0445  */
    /* JADX WARN: Code duplicated, block: B:188:0x0448 A[LOOP:7: B:188:0x0448->B:197:0x046f, LOOP_START, PHI: r0 r8
      0x0448: PHI (r0v77 float) = (r0v55 float), (r0v84 float) binds: [B:187:0x0446, B:197:0x046f] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r8v47 float) = (r8v2 float), (r8v49 float) binds: [B:187:0x0446, B:197:0x046f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:190:0x044c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0451  */
    /* JADX WARN: Code duplicated, block: B:193:0x045d  */
    /* JADX WARN: Code duplicated, block: B:197:0x046f A[LOOP:7: B:188:0x0448->B:197:0x046f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x0478  */
    /* JADX WARN: Code duplicated, block: B:203:0x047e  */
    /* JADX WARN: Code duplicated, block: B:207:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:212:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:227:0x04db  */
    /* JADX WARN: Code duplicated, block: B:232:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:233:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:237:0x0507  */
    /* JADX WARN: Code duplicated, block: B:239:0x0515  */
    /* JADX WARN: Code duplicated, block: B:244:0x0536  */
    /* JADX WARN: Code duplicated, block: B:246:0x0544  */
    /* JADX WARN: Code duplicated, block: B:249:0x055c  */
    /* JADX WARN: Code duplicated, block: B:252:0x056c  */
    /* JADX WARN: Code duplicated, block: B:256:0x0583  */
    /* JADX WARN: Code duplicated, block: B:259:0x0593  */
    /* JADX WARN: Code duplicated, block: B:266:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:268:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:269:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:271:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:272:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:276:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:281:0x0604  */
    /* JADX WARN: Code duplicated, block: B:283:0x0621  */
    /* JADX WARN: Code duplicated, block: B:287:0x0636 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:312:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:417:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x046c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0517 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0546 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x05e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x05a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x058d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x0626 A[SYNTHETIC] */
    public boolean a(Context context, int i, int i2, RectF rectF, float f2, boolean z, DisplayMetrics displayMetrics, int i3) {
        float f3;
        boolean z2;
        int i4;
        String str;
        String str2;
        String str3;
        String str4;
        int i5;
        int i6;
        int i7;
        ArrayList<b> arrayList;
        int i8;
        int iMax;
        float f4;
        int i9;
        b bVar;
        int i10;
        int i11;
        b bVar2;
        b bVar3;
        int i12;
        ArrayList<b> arrayList2;
        int i13;
        float f5;
        float f6;
        b bVar4;
        Iterator it;
        b bVar5;
        Iterator it2;
        b bVar6;
        float f7;
        String str5;
        String str6;
        String str7;
        float f8;
        b bVar7;
        float f9;
        float f10;
        float f11;
        boolean z3;
        boolean z4;
        float f12;
        Iterator it3;
        b bVar8;
        ArrayList arrayList3;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        int i14;
        float fMax;
        float f20;
        b bVar9;
        float f21;
        int iMax2;
        float f22;
        boolean z5;
        float f23;
        float f24;
        int i15;
        boolean z6;
        boolean z7;
        int iMax3;
        int i16;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i17;
        ArrayList arrayList6;
        b bVar10;
        float f25;
        float f26;
        int iA = q1.a(context, 32);
        int iA2 = q1.a(context, 30);
        int iA3 = q1.a(context, 20);
        int iA4 = q1.a(context, 12);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (!this.u) {
            return false;
        }
        float f27 = 1.0f;
        if (displayMetrics != null) {
            int i18 = displayMetrics.widthPixels;
            int i19 = displayMetrics.heightPixels;
            if (i18 > i19) {
                float f28 = displayMetrics.densityDpi;
                f26 = i18 / f28;
                f25 = i19 / f28;
            } else {
                float f29 = displayMetrics.densityDpi;
                float f30 = i19 / f29;
                f25 = i18 / f29;
                f26 = f30;
            }
            boolean z8 = ((float) Math.sqrt((double) ((f25 * f25) + (f26 * f26)))) >= 7.0f;
            f3 = displayMetrics.densityDpi / 260.0f;
            z2 = z8;
        } else {
            f3 = 1.0f;
            z2 = false;
        }
        int i20 = (int) ((rectF.right - rectF.left) + 1.0f);
        int i21 = i2 - ((int) ((rectF.bottom - rectF.top) + 1.0f));
        if (i21 < 0) {
            i4 = 0;
        } else {
            if (i21 > 1) {
                i21--;
            }
            i4 = i21;
        }
        int i22 = (i - i20) / 2;
        float f31 = f3 * f2;
        for (c cVar : this.o) {
            if (cVar.f2464b.equals("group")) {
                arrayList4 = arrayList9;
                i16 = i4;
                arrayList5 = arrayList8;
                i17 = iA3;
                arrayList6 = arrayList7;
                bVar10 = new b(this, cVar.a, cVar.f2465c, cVar.f2466d, cVar.f2467e * f31, cVar.f * f31, cVar);
            } else {
                i16 = i4;
                arrayList4 = arrayList9;
                arrayList5 = arrayList8;
                i17 = iA3;
                arrayList6 = arrayList7;
                f fVar = cVar.g.get(0);
                float f32 = fVar.h * f31;
                l1 l1Var = fVar.f2474d;
                if (l1Var != null) {
                    bVar10 = new b(this, fVar.a, cVar.f2465c, cVar.f2466d, l1Var.f2722c * f32, l1Var.f2723d * f32, cVar);
                }
                arrayList8 = arrayList5;
                arrayList9 = arrayList4;
                arrayList7 = arrayList6;
                i4 = i16;
                iA3 = i17;
            }
            arrayList6.add(bVar10);
            arrayList8 = arrayList5;
            arrayList9 = arrayList4;
            arrayList7 = arrayList6;
            i4 = i16;
            iA3 = i17;
        }
        int i23 = i4;
        ArrayList arrayList10 = arrayList9;
        ArrayList<b> arrayList11 = arrayList8;
        int i24 = iA3;
        ArrayList arrayList12 = arrayList7;
        d dVar = this.q;
        if (dVar != null) {
            float f33 = dVar.i * f31;
            float f34 = dVar.f2468b;
            float f35 = dVar.f2469c;
            l1 l1Var2 = dVar.f2470d;
            arrayList12.add(new b(this, "DIGITAL", f34, f35, l1Var2.f2722c * f33, l1Var2.f2723d * f33, null));
        }
        a aVar = this.p;
        if (aVar != null) {
            float f36 = f31 * aVar.m;
            float f37 = aVar.h;
            float f38 = aVar.i;
            l1 l1Var3 = aVar.f2456b;
            arrayList12.add(new b(this, "ANALOG", f37, f38, l1Var3.f2722c * f36, l1Var3.f2723d * f36, null));
        }
        Iterator it4 = arrayList12.iterator();
        int i25 = 0;
        b bVar11 = null;
        int i26 = 0;
        b bVar12 = null;
        while (true) {
            str = "ANALOG";
            str2 = "DIGITAL";
            if (!it4.hasNext()) {
                break;
            }
            b bVar13 = (b) it4.next();
            Iterator it5 = it4;
            float f39 = bVar13.f2460b;
            if (f39 == 0.0f) {
                arrayList11.add(bVar13);
                i26 = (int) (i26 + bVar13.f2463e);
            } else if (f39 == 100.0f) {
                arrayList10.add(bVar13);
                i25 = (int) (i25 + bVar13.f2463e);
            } else if (bVar13.a.equals("MENU")) {
                bVar11 = bVar13;
            } else if (bVar13.a.equals("DIGITAL") || bVar13.a.equals("ANALOG")) {
                bVar12 = bVar13;
            } else {
                d.c.a.v0.g.b();
            }
            it4 = it5;
        }
        if (arrayList11.isEmpty() || arrayList10.isEmpty()) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Fatal error: button list is empty!");
            return false;
        }
        Collections.sort(arrayList11, new e());
        Collections.sort(arrayList10, new e());
        int iMax4 = Math.max(((arrayList11.size() - 1) * iA2) + i26, ((arrayList10.size() - 1) * iA2) + i25) + iA;
        String str8 = "CBLOG_WARNING";
        if (iMax4 > i2) {
            d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in height, need to fine tune...");
            int i27 = iA2;
            i5 = iA4;
            int i28 = iMax4;
            while (true) {
                if (i27 < i5) {
                    str3 = str;
                    str4 = str2;
                    z7 = false;
                    iMax3 = i28;
                    break;
                }
                str3 = str;
                str4 = str2;
                iMax3 = Math.max(((arrayList11.size() - 1) * i27) + i26, ((arrayList10.size() - 1) * i27) + i25) + iA;
                if (iMax3 <= i2) {
                    z7 = true;
                    break;
                }
                i27--;
                i28 = iMax3;
                str2 = str4;
                str = str3;
            }
            if (i27 < i5) {
                i27 = i5;
            }
            if (!z7) {
                while (f27 >= 0.5f) {
                    boolean z9 = z7;
                    iMax3 = Math.max(((arrayList11.size() - 1) * i27) + ((int) (i26 * f27)), ((arrayList10.size() - 1) * i27) + ((int) (i25 * f27))) + iA;
                    if (iMax3 <= i2) {
                        z7 = true;
                        break;
                    }
                    f27 -= 0.01f;
                    z7 = z9;
                }
                if (f27 < 0.5f) {
                    f27 = 0.5f;
                }
            }
            if (!z7) {
                d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
            }
            int i29 = iMax3;
            i6 = i27;
            iMax4 = i29;
        } else {
            str3 = "ANALOG";
            str4 = "DIGITAL";
            i5 = iA4;
            i6 = iA2;
        }
        int i30 = iMax4;
        if (z && (i6 > i24 || f27 > 0.8f)) {
            arrayList = arrayList12;
            i8 = i23;
            float f40 = i26;
            i7 = iA;
            if (i8 > (0.8f * f40) + ((arrayList11.size() - 1) * i24)) {
                if (i6 > i24) {
                    int i31 = i6;
                    int iMax5 = i30;
                    while (true) {
                        if (i31 < i24) {
                            z6 = false;
                            break;
                        }
                        iMax5 = Math.max(((arrayList11.size() - 1) * i31) + i26, ((arrayList10.size() - 1) * i31) + i25);
                        if (iMax5 < i8) {
                            d.c.a.v0.g.b();
                            z6 = true;
                            break;
                        }
                        i31--;
                    }
                    if (i31 < i24) {
                        i31 = i24;
                    }
                    iMax = iMax5;
                    i6 = i31;
                } else {
                    z6 = false;
                    iMax = i30;
                }
                if (!z6) {
                    if (f27 >= 0.8f) {
                        for (float f41 = 0.8f; f27 >= f41; f41 = 0.8f) {
                            iMax = Math.max(((arrayList11.size() - 1) * i6) + ((int) (f40 * f27)), ((arrayList10.size() - 1) * i6) + ((int) (i25 * f27)));
                            if (iMax < i8) {
                                d.c.a.v0.g.b();
                                break;
                            }
                            f27 -= 0.01f;
                        }
                        if (f27 < 0.8f) {
                            f4 = 0.8f;
                        }
                    }
                }
                if (i8 > iMax) {
                    i9 = i8 - iMax;
                    if (!z2) {
                        i9 /= 2;
                    }
                    if (i9 > 1) {
                        i9--;
                    }
                } else if (z2 || z) {
                    i9 = 0;
                } else {
                    i9 = (i2 - iMax) / 3;
                }
                bVar = (b) arrayList11.get(0);
                b bVar14 = (b) arrayList10.get(0);
                i10 = i8;
                if (bVar.f2461c == 100.0f || bVar14.f2461c != 100.0f) {
                    i11 = i3;
                    bVar2 = bVar11;
                    bVar3 = bVar12;
                    i12 = i2;
                    arrayList2 = arrayList10;
                    i13 = i10;
                } else {
                    if (bVar12 == null) {
                        arrayList2 = arrayList10;
                        if (i3 != 1) {
                            f18 = 0.0f;
                        }
                        if (f18 != 0.0f) {
                            i15 = ((int) bVar11.f2463e) + i6;
                            if (i9 > i15) {
                                bVar3 = bVar12;
                            } else {
                                bVar3 = bVar12;
                                if (i9 * 2 >= i15) {
                                    i9 = i15;
                                }
                                i14 = i9;
                                fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                                if (f19 != 0.0f) {
                                    f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                } else {
                                    f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                }
                                bVar9 = bVar11;
                                i13 = i10;
                                f21 = i;
                                if (f20 > f21 && (i6 > i5 || f4 > 0.5f)) {
                                    d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                                    while (true) {
                                        if (i6 >= i5) {
                                            z5 = false;
                                            break;
                                        }
                                        if (f19 != 0.0f) {
                                            f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                        } else {
                                            f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                        }
                                        if (f24 <= f21) {
                                            z5 = true;
                                            break;
                                        }
                                        i6--;
                                    }
                                    if (i6 >= i5) {
                                        i5 = i6;
                                    }
                                    if (!z5) {
                                        while (f4 >= 0.5f) {
                                            if (f19 != 0.0f) {
                                                f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                            } else {
                                                f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                            }
                                            if (f23 <= f21) {
                                                z5 = true;
                                                break;
                                            }
                                            f4 -= 0.01f;
                                            fMax = fMax;
                                        }
                                        f4 = f4 >= 0.5f ? f4 : 0.5f;
                                    }
                                    if (!z5) {
                                        d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                                    }
                                    i6 = i5;
                                }
                                iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                                if (i13 > iMax2) {
                                    i9 = i13 - iMax2;
                                    if (!z2) {
                                        i9 /= 2;
                                    }
                                    i11 = i3;
                                    bVar2 = bVar9;
                                    if (i11 == 1) {
                                        f22 = (bVar2.f2463e * f4) + i6;
                                        if (i9 < f22 && i9 * 2 >= f22) {
                                            i9 = (int) f22;
                                        }
                                    }
                                    if (i9 > 1) {
                                        i9--;
                                    }
                                    i12 = i2;
                                } else {
                                    i11 = i3;
                                    bVar2 = bVar9;
                                    if (z2 || z) {
                                        i12 = i2;
                                        if (z || i11 != 1) {
                                            i9 = i14;
                                        } else {
                                            float f42 = (bVar2.f2463e * f4) + i6;
                                            if (iMax2 + f42 < i12 - i7) {
                                                i9 = (int) f42;
                                            } else {
                                                i9 = i14;
                                            }
                                        }
                                    } else {
                                        i12 = i2;
                                        i9 = (i12 - iMax2) / 3;
                                    }
                                }
                            }
                            f19 = 0.0f;
                            i14 = i9;
                            fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                            if (f19 != 0.0f) {
                                f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                            } else {
                                f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                            }
                            bVar9 = bVar11;
                            i13 = i10;
                            f21 = i;
                            if (f20 > f21) {
                                d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                                while (true) {
                                    if (i6 >= i5) {
                                        z5 = false;
                                        break;
                                    }
                                    if (f19 != 0.0f) {
                                        f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                    } else {
                                        f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                    }
                                    if (f24 <= f21) {
                                        z5 = true;
                                        break;
                                    }
                                    i6--;
                                }
                                if (i6 >= i5) {
                                    i5 = i6;
                                }
                                if (!z5) {
                                    while (f4 >= 0.5f) {
                                        if (f19 != 0.0f) {
                                            f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                        } else {
                                            f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                        }
                                        if (f23 <= f21) {
                                            z5 = true;
                                            break;
                                        }
                                        f4 -= 0.01f;
                                        fMax = fMax;
                                    }
                                    f4 = f4 >= 0.5f ? f4 : 0.5f;
                                }
                                if (!z5) {
                                    d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                                }
                                i6 = i5;
                            }
                            iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                            if (i13 > iMax2) {
                                i9 = i13 - iMax2;
                                if (!z2) {
                                    i9 /= 2;
                                }
                                i11 = i3;
                                bVar2 = bVar9;
                                if (i11 == 1) {
                                    f22 = (bVar2.f2463e * f4) + i6;
                                    if (i9 < f22) {
                                        i9 = (int) f22;
                                    }
                                }
                                if (i9 > 1) {
                                    i9--;
                                }
                                i12 = i2;
                            } else {
                                i11 = i3;
                                bVar2 = bVar9;
                                if (z2) {
                                    i12 = i2;
                                    if (z) {
                                        i9 = i14;
                                    } else {
                                        i9 = i14;
                                    }
                                } else {
                                    i12 = i2;
                                    if (z) {
                                        i9 = i14;
                                    } else {
                                        i9 = i14;
                                    }
                                }
                            }
                        } else {
                            bVar3 = bVar12;
                        }
                        f19 = f18;
                        i14 = i9;
                        fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                        if (f19 != 0.0f) {
                            f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                        } else {
                            f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                        }
                        bVar9 = bVar11;
                        i13 = i10;
                        f21 = i;
                        if (f20 > f21) {
                            d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                            while (true) {
                                if (i6 >= i5) {
                                    z5 = false;
                                    break;
                                }
                                if (f19 != 0.0f) {
                                    f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                } else {
                                    f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                }
                                if (f24 <= f21) {
                                    z5 = true;
                                    break;
                                }
                                i6--;
                            }
                            if (i6 >= i5) {
                                i5 = i6;
                            }
                            if (!z5) {
                                while (f4 >= 0.5f) {
                                    if (f19 != 0.0f) {
                                        f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                    } else {
                                        f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                    }
                                    if (f23 <= f21) {
                                        z5 = true;
                                        break;
                                    }
                                    f4 -= 0.01f;
                                    fMax = fMax;
                                }
                                f4 = f4 >= 0.5f ? f4 : 0.5f;
                            }
                            if (!z5) {
                                d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                            }
                            i6 = i5;
                        }
                        iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                        if (i13 > iMax2) {
                            i9 = i13 - iMax2;
                            if (!z2) {
                                i9 /= 2;
                            }
                            i11 = i3;
                            bVar2 = bVar9;
                            if (i11 == 1) {
                                f22 = (bVar2.f2463e * f4) + i6;
                                if (i9 < f22) {
                                    i9 = (int) f22;
                                }
                            }
                            if (i9 > 1) {
                                i9--;
                            }
                            i12 = i2;
                        } else {
                            i11 = i3;
                            bVar2 = bVar9;
                            if (z2) {
                                i12 = i2;
                                if (z) {
                                    i9 = i14;
                                } else {
                                    i9 = i14;
                                }
                            } else {
                                i12 = i2;
                                if (z) {
                                    i9 = i14;
                                } else {
                                    i9 = i14;
                                }
                            }
                        }
                    } else {
                        arrayList2 = arrayList10;
                    }
                    f18 = bVar11.f2462d;
                    if (f18 != 0.0f) {
                        i15 = ((int) bVar11.f2463e) + i6;
                        if (i9 > i15) {
                            bVar3 = bVar12;
                        } else {
                            bVar3 = bVar12;
                            if (i9 * 2 >= i15) {
                                i9 = i15;
                            }
                            i14 = i9;
                            fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                            if (f19 != 0.0f) {
                                f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                            } else {
                                f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                            }
                            bVar9 = bVar11;
                            i13 = i10;
                            f21 = i;
                            if (f20 > f21) {
                                d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                                while (true) {
                                    if (i6 >= i5) {
                                        z5 = false;
                                        break;
                                    }
                                    if (f19 != 0.0f) {
                                        f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                    } else {
                                        f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                    }
                                    if (f24 <= f21) {
                                        z5 = true;
                                        break;
                                    }
                                    i6--;
                                }
                                if (i6 >= i5) {
                                    i5 = i6;
                                }
                                if (!z5) {
                                    while (f4 >= 0.5f) {
                                        if (f19 != 0.0f) {
                                            f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                        } else {
                                            f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                        }
                                        if (f23 <= f21) {
                                            z5 = true;
                                            break;
                                        }
                                        f4 -= 0.01f;
                                        fMax = fMax;
                                    }
                                    f4 = f4 >= 0.5f ? f4 : 0.5f;
                                }
                                if (!z5) {
                                    d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                                }
                                i6 = i5;
                            }
                            iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                            if (i13 > iMax2) {
                                i9 = i13 - iMax2;
                                if (!z2) {
                                    i9 /= 2;
                                }
                                i11 = i3;
                                bVar2 = bVar9;
                                if (i11 == 1) {
                                    f22 = (bVar2.f2463e * f4) + i6;
                                    if (i9 < f22) {
                                        i9 = (int) f22;
                                    }
                                }
                                if (i9 > 1) {
                                    i9--;
                                }
                                i12 = i2;
                            } else {
                                i11 = i3;
                                bVar2 = bVar9;
                                if (z2) {
                                    i12 = i2;
                                    if (z) {
                                        i9 = i14;
                                    } else {
                                        i9 = i14;
                                    }
                                } else {
                                    i12 = i2;
                                    if (z) {
                                        i9 = i14;
                                    } else {
                                        i9 = i14;
                                    }
                                }
                            }
                        }
                        f19 = 0.0f;
                        i14 = i9;
                        fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                        if (f19 != 0.0f) {
                            f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                        } else {
                            f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                        }
                        bVar9 = bVar11;
                        i13 = i10;
                        f21 = i;
                        if (f20 > f21) {
                            d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                            while (true) {
                                if (i6 >= i5) {
                                    z5 = false;
                                    break;
                                }
                                if (f19 != 0.0f) {
                                    f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                } else {
                                    f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                                }
                                if (f24 <= f21) {
                                    z5 = true;
                                    break;
                                }
                                i6--;
                            }
                            if (i6 >= i5) {
                                i5 = i6;
                            }
                            if (!z5) {
                                while (f4 >= 0.5f) {
                                    if (f19 != 0.0f) {
                                        f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                    } else {
                                        f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                    }
                                    if (f23 <= f21) {
                                        z5 = true;
                                        break;
                                    }
                                    f4 -= 0.01f;
                                    fMax = fMax;
                                }
                                f4 = f4 >= 0.5f ? f4 : 0.5f;
                            }
                            if (!z5) {
                                d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                            }
                            i6 = i5;
                        }
                        iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                        if (i13 > iMax2) {
                            i9 = i13 - iMax2;
                            if (!z2) {
                                i9 /= 2;
                            }
                            i11 = i3;
                            bVar2 = bVar9;
                            if (i11 == 1) {
                                f22 = (bVar2.f2463e * f4) + i6;
                                if (i9 < f22) {
                                    i9 = (int) f22;
                                }
                            }
                            if (i9 > 1) {
                                i9--;
                            }
                            i12 = i2;
                        } else {
                            i11 = i3;
                            bVar2 = bVar9;
                            if (z2) {
                                i12 = i2;
                                if (z) {
                                    i9 = i14;
                                } else {
                                    i9 = i14;
                                }
                            } else {
                                i12 = i2;
                                if (z) {
                                    i9 = i14;
                                } else {
                                    i9 = i14;
                                }
                            }
                        }
                    } else {
                        bVar3 = bVar12;
                    }
                    f19 = f18;
                    i14 = i9;
                    fMax = Math.max(bVar.f2462d, bVar14.f2462d);
                    if (f19 != 0.0f) {
                        f20 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                    } else {
                        f20 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                    }
                    bVar9 = bVar11;
                    i13 = i10;
                    f21 = i;
                    if (f20 > f21) {
                        d.c.a.v0.g.a("CBLOG_WARNING", "Can not fit button in width, need to fine tune...");
                        while (true) {
                            if (i6 >= i5) {
                                z5 = false;
                                break;
                            }
                            if (f19 != 0.0f) {
                                f24 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                            } else {
                                f24 = ((bVar.f2462d + bVar14.f2462d) * f4) + i6;
                            }
                            if (f24 <= f21) {
                                z5 = true;
                                break;
                            }
                            i6--;
                        }
                        if (i6 >= i5) {
                            i5 = i6;
                        }
                        if (!z5) {
                            while (f4 >= 0.5f) {
                                if (f19 != 0.0f) {
                                    f23 = ((((f19 / 2.0f) + fMax) * f4) + i6) * 2.0f;
                                } else {
                                    f23 = i6 + ((bVar.f2462d + bVar14.f2462d) * f4);
                                }
                                if (f23 <= f21) {
                                    z5 = true;
                                    break;
                                }
                                f4 -= 0.01f;
                                fMax = fMax;
                            }
                            f4 = f4 >= 0.5f ? f4 : 0.5f;
                        }
                        if (!z5) {
                            d.c.a.v0.g.a("CBLOG_WARNING", "The device screen is too small to fit the virtual buttons!");
                        }
                        i6 = i5;
                    }
                    iMax2 = Math.max(((arrayList11.size() - 1) * i6) + ((int) (i26 * f4)), ((arrayList2.size() - 1) * i6) + ((int) (i25 * f4)));
                    if (i13 > iMax2) {
                        i9 = i13 - iMax2;
                        if (!z2) {
                            i9 /= 2;
                        }
                        i11 = i3;
                        bVar2 = bVar9;
                        if (i11 == 1) {
                            f22 = (bVar2.f2463e * f4) + i6;
                            if (i9 < f22) {
                                i9 = (int) f22;
                            }
                        }
                        if (i9 > 1) {
                            i9--;
                        }
                        i12 = i2;
                    } else {
                        i11 = i3;
                        bVar2 = bVar9;
                        if (z2) {
                            i12 = i2;
                            if (z) {
                                i9 = i14;
                            } else {
                                i9 = i14;
                            }
                        } else {
                            i12 = i2;
                            if (z) {
                                i9 = i14;
                            } else {
                                i9 = i14;
                            }
                        }
                    }
                }
                f5 = 0.0f;
                for (b bVar15 : arrayList11) {
                    if (bVar15.f2461c != 100.0f) {
                        f5 += i6;
                    }
                    bVar15.f2462d *= f4;
                    float f43 = bVar15.f2463e * f4;
                    bVar15.f2463e = f43;
                    f5 += f43;
                    bVar15.h = f5 - (f43 / 2.0f);
                }
                f6 = 0.0f;
                for (b bVar16 : arrayList2) {
                    if (bVar16.f2461c != 100.0f) {
                        f6 += i6;
                    }
                    bVar16.f2462d *= f4;
                    float f44 = bVar16.f2463e * f4;
                    bVar16.f2463e = f44;
                    f6 += f44;
                    bVar16.h = f6 - (f44 / 2.0f);
                }
                if (bVar2 != null) {
                    bVar2.f2462d *= f4;
                    bVar2.f2463e *= f4;
                }
                bVar4 = bVar3;
                if (bVar3 != null) {
                    bVar4.f2462d *= f4;
                    bVar4.f2463e *= f4;
                }
                bVar5 = null;
                for (it = arrayList11.iterator(); it.hasNext(); it = it) {
                    bVar5 = (b) it.next();
                    it3 = arrayList2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            bVar8 = null;
                            break;
                        }
                        bVar8 = (b) it3.next();
                        f16 = bVar8.f2461c;
                        f17 = bVar5.f2461c;
                        if (f16 != f17 && f17 != 100.0f) {
                            break;
                        }
                    }
                    if (bVar8 != null) {
                        f14 = bVar5.h;
                        f15 = bVar8.h;
                        if (f14 < f15) {
                            a(f15 - f14, bVar5, arrayList11, i12);
                        } else {
                            if (f14 > f15) {
                                arrayList3 = arrayList2;
                                a(f14 - f15, bVar8, arrayList3, i12);
                            }
                            float f45 = i12;
                            f13 = ((f45 - (bVar5.h + i9)) / f45) * 100.0f;
                            bVar5.g = f13;
                            if (f13 < 0.0f) {
                                d.c.a.v0.g.b();
                                bVar5.g = 0.0f;
                            }
                            bVar5.f = bVar5.f2460b;
                            bVar5.i = true;
                            arrayList2 = arrayList3;
                        }
                    }
                    arrayList3 = arrayList2;
                    float f46 = i12;
                    f13 = ((f46 - (bVar5.h + i9)) / f46) * 100.0f;
                    bVar5.g = f13;
                    if (f13 < 0.0f) {
                        d.c.a.v0.g.b();
                        bVar5.g = 0.0f;
                    }
                    bVar5.f = bVar5.f2460b;
                    bVar5.i = true;
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList13 = arrayList2;
                it2 = arrayList13.iterator();
                bVar6 = null;
                while (it2.hasNext()) {
                    bVar6 = (b) it2.next();
                    float f47 = i12;
                    Iterator it6 = it2;
                    float f48 = f4;
                    f12 = ((f47 - (bVar6.h + i9)) / f47) * 100.0f;
                    bVar6.g = f12;
                    if (f12 < 0.0f) {
                        d.c.a.v0.g.b();
                        bVar6.g = 0.0f;
                    }
                    bVar6.f = bVar6.f2460b;
                    bVar6.i = true;
                    it2 = it6;
                    f4 = f48;
                }
                float f49 = f4;
                if (bVar5 != null || bVar6 == null) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "Fatal error: Parameters wrong!");
                    return false;
                }
                if (bVar2 == null) {
                    f7 = 0.0f;
                } else {
                    if (z && i11 == 2) {
                        bVar2.g = bVar5.g;
                        bVar2.f = 50.0f;
                        z4 = true;
                    } else {
                        if (i11 == 3) {
                            float f50 = bVar2.f2463e / 2.0f;
                            float f51 = i6 + f50;
                            float f52 = bVar5.h;
                            if (f52 - bVar6.h >= f51) {
                                bVar2.g = bVar5.g;
                                bVar2.f = 100.0f;
                                bVar2.i = true;
                            } else {
                                float f53 = (bVar5.f2463e / 2.0f) + f52 + f51 + f50;
                                if (f53 <= i12 - i7) {
                                    float f54 = i12;
                                    bVar2.g = ((f54 - (f53 - f50)) / f54) * 100.0f;
                                    f11 = 0.0f;
                                    bVar2.f = 0.0f;
                                    z3 = true;
                                    bVar2.i = true;
                                }
                            }
                            f11 = 0.0f;
                            z3 = true;
                        } else {
                            f11 = 0.0f;
                            z3 = true;
                        }
                        if (bVar2.i) {
                            f7 = 0.0f;
                        } else if (bVar4 == null || i11 == z3) {
                            bVar2.g = 100.0f;
                            bVar2.f = 50.0f;
                            bVar2.i = z3;
                            f7 = bVar2.f2462d + i6;
                        } else {
                            bVar2.g = f11;
                            bVar2.f = 50.0f;
                            z4 = z3;
                        }
                    }
                    bVar2.i = z4;
                    f7 = 0.0f;
                }
                if (bVar4 != null) {
                    b bVar17 = (b) arrayList11.get(0);
                    b bVar18 = (b) arrayList13.get(0);
                    float f55 = i9;
                    if (f55 >= f7) {
                        f7 = 0.0f;
                    }
                    float f56 = bVar17.f2462d;
                    float f57 = bVar18.f2462d + f56;
                    float f58 = bVar4.f2462d;
                    float f59 = i;
                    if (f57 + f58 + (i6 * 2) + f7 <= f59) {
                        float f60 = i6;
                        float f61 = f56 + f60 + f58;
                        bVar4.g = bVar17.g;
                        bVar4.f = ((f61 - (f58 / 2.0f)) / f59) * 100.0f;
                        bVar4.i = true;
                        if (f7 != 0.0f) {
                            float f62 = bVar2.f2462d / 2.0f;
                            if (((f59 / 2.0f) - f62) - f60 < f61) {
                                bVar2.f = (((f61 + f60) + f62) / f59) * 100.0f;
                            }
                        }
                        str5 = "CBLOG_WARNING";
                    } else {
                        float f63 = f59 / 2.0f;
                        float f64 = i6;
                        float fSqrt = f63 < (f58 / 2.0f) + (f56 + f64) ? (float) Math.sqrt(((((f56 * 3.0f) / 2.0f) + f64) - f63) * ((f56 / 2.0f) + f64 + f63)) : 0.0f;
                        if (f7 != 0.0f && fSqrt < f7) {
                            fSqrt = f7;
                        }
                        float f65 = (bVar17.f2462d / 2.0f) + fSqrt;
                        float f66 = i / 2;
                        float f67 = bVar4.f2463e + fSqrt;
                        Iterator it7 = arrayList13.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                f8 = f66;
                                str5 = str8;
                                bVar7 = null;
                                break;
                            }
                            Iterator it8 = it7;
                            bVar7 = (b) it7.next();
                            f8 = f66;
                            float f68 = bVar7.h;
                            str5 = str8;
                            float f69 = bVar7.f2463e / 2.0f;
                            if (f67 >= f68 - f69 && fSqrt <= f69 + f68 && (bVar4.f2462d / 2.0f) + f64 + bVar7.f2462d > f63) {
                                break;
                            }
                            it7 = it8;
                            f66 = f8;
                            str8 = str5;
                        }
                        if (bVar7 != null) {
                            float f70 = bVar17.f2462d;
                            float f71 = ((f70 * 2.0f) / 2.0f) + f64;
                            float f72 = (f59 - bVar7.f2462d) - f64;
                            float f73 = bVar4.f2462d / 2.0f;
                            float f74 = (f72 - f73) - (f70 / 2.0f);
                            if (f74 >= f73) {
                                f73 = f74;
                            }
                            if (f73 < f71) {
                                fSqrt = (float) Math.sqrt((f71 - f73) * (f71 + f73));
                            }
                            if (f7 != 0.0f && fSqrt < f7) {
                                fSqrt = f7;
                            }
                            float f75 = bVar17.f2462d / 2.0f;
                            f9 = f75 + fSqrt;
                            f10 = f73 + f75;
                        } else {
                            f9 = f65;
                            f10 = f8;
                        }
                        float f76 = i12;
                        bVar4.g = (((f76 - f9) - f55) / f76) * 100.0f;
                        bVar4.f = (f10 / f59) * 100.0f;
                        bVar4.i = true;
                        if (f7 == 0.0f && bVar2 != null && bVar2.f == 50.0f) {
                            float f77 = bVar2.g;
                            if (f77 > 0.0f && f77 < 100.0f) {
                                float f78 = (bVar4.f2463e / 2.0f) + f55 + f9;
                                float f79 = f76 - ((f77 / 100.0f) * f76);
                                float f80 = bVar2.f2463e;
                                float f81 = f80 / 2.0f;
                                if (f78 > (f79 - f81) - f64) {
                                    float f82 = f78 + f64 + f80;
                                    bVar2.g = f82 <= ((float) i13) ? ((f76 - (f82 - f81)) / f76) * 100.0f : 100.0f;
                                }
                            }
                        }
                    }
                } else {
                    str5 = "CBLOG_WARNING";
                }
                for (b bVar19 : arrayList) {
                    String str9 = str4;
                    if (bVar19.a.equals(str9)) {
                        d dVar2 = this.q;
                        dVar2.f2468b = bVar19.f;
                        dVar2.f2469c = bVar19.g;
                        str6 = str3;
                    } else {
                        str6 = str3;
                        if (bVar19.a.equals(str6)) {
                            a aVar2 = this.p;
                            aVar2.h = bVar19.f;
                            aVar2.i = bVar19.g;
                        } else {
                            c cVar2 = bVar19.j;
                            if (cVar2 != null) {
                                if (bVar19.i) {
                                    cVar2.f2465c = bVar19.f;
                                    cVar2.f2466d = bVar19.g;
                                } else {
                                    StringBuilder sbA = d.a.a.a.a.a("Button ");
                                    sbA.append(bVar19.a);
                                    sbA.append(" is not sorted!");
                                    String string = sbA.toString();
                                    str7 = str5;
                                    d.c.a.v0.g.a(str7, string);
                                }
                            }
                            str5 = str7;
                            str4 = str9;
                            str3 = str6;
                        }
                    }
                    str7 = str5;
                    str5 = str7;
                    str4 = str9;
                    str3 = str6;
                }
                this.v = f49;
                return true;
            }
            f4 = f27;
            if (i8 > iMax) {
                i9 = i8 - iMax;
                if (!z2) {
                    i9 /= 2;
                }
                if (i9 > 1) {
                    i9--;
                }
            } else if (z2) {
                i9 = 0;
            } else {
                i9 = 0;
            }
            bVar = (b) arrayList11.get(0);
            b bVar110 = (b) arrayList10.get(0);
            i10 = i8;
            if (bVar.f2461c == 100.0f) {
                i11 = i3;
                bVar2 = bVar11;
                bVar3 = bVar12;
                i12 = i2;
                arrayList2 = arrayList10;
                i13 = i10;
            } else {
                i11 = i3;
                bVar2 = bVar11;
                bVar3 = bVar12;
                i12 = i2;
                arrayList2 = arrayList10;
                i13 = i10;
            }
            f5 = 0.0f;
            while (r5.hasNext()) {
                if (bVar15.f2461c != 100.0f) {
                    f5 += i6;
                }
                bVar15.f2462d *= f4;
                float f410 = bVar15.f2463e * f4;
                bVar15.f2463e = f410;
                f5 += f410;
                bVar15.h = f5 - (f410 / 2.0f);
            }
            f6 = 0.0f;
            while (r5.hasNext()) {
                if (bVar16.f2461c != 100.0f) {
                    f6 += i6;
                }
                bVar16.f2462d *= f4;
                float f411 = bVar16.f2463e * f4;
                bVar16.f2463e = f411;
                f6 += f411;
                bVar16.h = f6 - (f411 / 2.0f);
            }
            if (bVar2 != null) {
                bVar2.f2462d *= f4;
                bVar2.f2463e *= f4;
            }
            bVar4 = bVar3;
            if (bVar3 != null) {
                bVar4.f2462d *= f4;
                bVar4.f2463e *= f4;
            }
            bVar5 = null;
            while (it.hasNext()) {
                bVar5 = (b) it.next();
                it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        bVar8 = null;
                        break;
                    }
                    bVar8 = (b) it3.next();
                    f16 = bVar8.f2461c;
                    f17 = bVar5.f2461c;
                    if (f16 != f17) {
                    }
                }
                if (bVar8 != null) {
                    f14 = bVar5.h;
                    f15 = bVar8.h;
                    if (f14 < f15) {
                        a(f15 - f14, bVar5, arrayList11, i12);
                    } else {
                        if (f14 > f15) {
                            arrayList3 = arrayList2;
                            a(f14 - f15, bVar8, arrayList3, i12);
                        }
                        float f412 = i12;
                        f13 = ((f412 - (bVar5.h + i9)) / f412) * 100.0f;
                        bVar5.g = f13;
                        if (f13 < 0.0f) {
                            d.c.a.v0.g.b();
                            bVar5.g = 0.0f;
                        }
                        bVar5.f = bVar5.f2460b;
                        bVar5.i = true;
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList2;
                float f413 = i12;
                f13 = ((f413 - (bVar5.h + i9)) / f413) * 100.0f;
                bVar5.g = f13;
                if (f13 < 0.0f) {
                    d.c.a.v0.g.b();
                    bVar5.g = 0.0f;
                }
                bVar5.f = bVar5.f2460b;
                bVar5.i = true;
                arrayList2 = arrayList3;
            }
            ArrayList arrayList14 = arrayList2;
            it2 = arrayList14.iterator();
            bVar6 = null;
            while (it2.hasNext()) {
                bVar6 = (b) it2.next();
                float f414 = i12;
                Iterator it9 = it2;
                float f415 = f4;
                f12 = ((f414 - (bVar6.h + i9)) / f414) * 100.0f;
                bVar6.g = f12;
                if (f12 < 0.0f) {
                    d.c.a.v0.g.b();
                    bVar6.g = 0.0f;
                }
                bVar6.f = bVar6.f2460b;
                bVar6.i = true;
                it2 = it9;
                f4 = f415;
            }
            float f416 = f4;
            if (bVar5 != null) {
            }
            d.c.a.v0.g.a("CBLOG_ERROR", "Fatal error: Parameters wrong!");
            return false;
        }
        i7 = iA;
        arrayList = arrayList12;
        i8 = i23;
        iMax = i30;
        f4 = f27;
        if (i8 > iMax) {
            i9 = i8 - iMax;
            if (!z2) {
                i9 /= 2;
            }
            if (i9 > 1) {
                i9--;
            }
        } else if (z2) {
            i9 = 0;
        } else {
            i9 = 0;
        }
        bVar = (b) arrayList11.get(0);
        b bVar111 = (b) arrayList10.get(0);
        i10 = i8;
        if (bVar.f2461c == 100.0f) {
            i11 = i3;
            bVar2 = bVar11;
            bVar3 = bVar12;
            i12 = i2;
            arrayList2 = arrayList10;
            i13 = i10;
        } else {
            i11 = i3;
            bVar2 = bVar11;
            bVar3 = bVar12;
            i12 = i2;
            arrayList2 = arrayList10;
            i13 = i10;
        }
        f5 = 0.0f;
        while (r5.hasNext()) {
            if (bVar15.f2461c != 100.0f) {
                f5 += i6;
            }
            bVar15.f2462d *= f4;
            float f417 = bVar15.f2463e * f4;
            bVar15.f2463e = f417;
            f5 += f417;
            bVar15.h = f5 - (f417 / 2.0f);
        }
        f6 = 0.0f;
        while (r5.hasNext()) {
            if (bVar16.f2461c != 100.0f) {
                f6 += i6;
            }
            bVar16.f2462d *= f4;
            float f418 = bVar16.f2463e * f4;
            bVar16.f2463e = f418;
            f6 += f418;
            bVar16.h = f6 - (f418 / 2.0f);
        }
        if (bVar2 != null) {
            bVar2.f2462d *= f4;
            bVar2.f2463e *= f4;
        }
        bVar4 = bVar3;
        if (bVar3 != null) {
            bVar4.f2462d *= f4;
            bVar4.f2463e *= f4;
        }
        bVar5 = null;
        while (it.hasNext()) {
            bVar5 = (b) it.next();
            it3 = arrayList2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    bVar8 = null;
                    break;
                }
                bVar8 = (b) it3.next();
                f16 = bVar8.f2461c;
                f17 = bVar5.f2461c;
                if (f16 != f17) {
                }
            }
            if (bVar8 != null) {
                f14 = bVar5.h;
                f15 = bVar8.h;
                if (f14 < f15) {
                    a(f15 - f14, bVar5, arrayList11, i12);
                } else {
                    if (f14 > f15) {
                        arrayList3 = arrayList2;
                        a(f14 - f15, bVar8, arrayList3, i12);
                    }
                    float f419 = i12;
                    f13 = ((f419 - (bVar5.h + i9)) / f419) * 100.0f;
                    bVar5.g = f13;
                    if (f13 < 0.0f) {
                        d.c.a.v0.g.b();
                        bVar5.g = 0.0f;
                    }
                    bVar5.f = bVar5.f2460b;
                    bVar5.i = true;
                    arrayList2 = arrayList3;
                }
            }
            arrayList3 = arrayList2;
            float f4110 = i12;
            f13 = ((f4110 - (bVar5.h + i9)) / f4110) * 100.0f;
            bVar5.g = f13;
            if (f13 < 0.0f) {
                d.c.a.v0.g.b();
                bVar5.g = 0.0f;
            }
            bVar5.f = bVar5.f2460b;
            bVar5.i = true;
            arrayList2 = arrayList3;
        }
        ArrayList arrayList15 = arrayList2;
        it2 = arrayList15.iterator();
        bVar6 = null;
        while (it2.hasNext()) {
            bVar6 = (b) it2.next();
            float f4111 = i12;
            Iterator it10 = it2;
            float f4112 = f4;
            f12 = ((f4111 - (bVar6.h + i9)) / f4111) * 100.0f;
            bVar6.g = f12;
            if (f12 < 0.0f) {
                d.c.a.v0.g.b();
                bVar6.g = 0.0f;
            }
            bVar6.f = bVar6.f2460b;
            bVar6.i = true;
            it2 = it10;
            f4 = f4112;
        }
        float f4113 = f4;
        if (bVar5 != null) {
        }
        d.c.a.v0.g.a("CBLOG_ERROR", "Fatal error: Parameters wrong!");
        return false;
    }

    public int b() {
        if (this.q != null && this.p != null) {
            return 3;
        }
        if (this.q != null) {
            return 1;
        }
        return this.p != null ? 2 : 0;
    }

    public f c() {
        return this.t;
    }

    public int d() {
        return this.f2455e;
    }

    public boolean e() {
        return this.u;
    }
}
