package d.c.a.l0.n;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.portableandroid.classicboy.EmuFunctionJni;
import d.c.a.v0.l1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class j extends i {
    public h[] C;
    public h D;
    public h E;
    public boolean F;

    public j(Resources resources, String str, int i, int i2, boolean z) {
        super(resources);
        if (this.C != null) {
            int i3 = 0;
            while (true) {
                h[] hVarArr = this.C;
                if (i3 >= hVarArr.length) {
                    break;
                }
                hVarArr[i3] = null;
                i3++;
            }
        }
        this.D = null;
        this.E = null;
        this.f2452b = str;
        this.f2455e = i;
        this.f = i2;
        this.g = z;
    }

    public h a(float f) {
        i.a aVar = this.p;
        if (aVar == null) {
            return null;
        }
        h hVar = new h(aVar.a, aVar.f2458d, aVar.f2459e, f, aVar.m);
        this.D = hVar;
        return hVar;
    }

    @Override // d.c.a.l0.n.i
    public void a() {
        super.a();
    }

    public void a(float f, String str) {
        ArrayList<i.c> arrayList = this.o;
        if (arrayList != null) {
            Iterator<i.c> it = arrayList.iterator();
            while (it.hasNext()) {
                for (i.f fVar : it.next().g) {
                    if (str == null || !fVar.a.equals(str)) {
                        fVar.a((int) (this.f2455e * f));
                    }
                }
            }
        }
        i.d dVar = this.q;
        if (dVar != null) {
            dVar.a((int) (this.f2455e * f));
        }
        i.a aVar = this.p;
        if (aVar != null) {
            aVar.a((int) (this.f2455e * f));
        }
    }

    public void a(int i, int i2, int i3, int i4, DisplayMetrics displayMetrics, float f) {
        int i5;
        l1 l1Var;
        Iterator<i.c> it;
        l1 l1Var2;
        i.f fVar;
        l1 l1Var3;
        float f2;
        float f3;
        this.f2454d = 1.0f;
        if (displayMetrics != null) {
            int i6 = displayMetrics.widthPixels;
            int i7 = displayMetrics.heightPixels;
            if (i6 > i7) {
                int i8 = displayMetrics.densityDpi;
                f3 = i6 / i8;
                f2 = i7 / i8;
            } else {
                int i9 = displayMetrics.densityDpi;
                float f4 = i7 / i9;
                f2 = i6 / i9;
                f3 = f4;
            }
            Math.sqrt((f2 * f2) + (f3 * f3));
            this.f2454d = displayMetrics.densityDpi / 260.0f;
        }
        this.f2454d = this.v * f * this.f2454d;
        Iterator<i.c> it2 = this.o.iterator();
        while (true) {
            i5 = 0;
            float f5 = 100.0f;
            if (!it2.hasNext()) {
                break;
            }
            i.c next = it2.next();
            int i10 = (int) ((i * next.f2465c) / 100.0f);
            int i11 = (int) ((i2 * next.f2466d) / 100.0f);
            if (next.f2464b.equals("group")) {
                float f6 = next.f2467e;
                float f7 = this.f2454d;
                int i12 = (int) (f6 * f7);
                int i13 = (int) (next.f * f7);
                int i14 = i12 / 2;
                int i15 = i13 / 2;
                if (i10 < i14) {
                    i10 = i14;
                }
                if (i11 < i15) {
                    i11 = i15;
                }
                if (i10 + i14 > i) {
                    i10 = i - i14;
                }
                if (i11 + i15 > i2) {
                    i11 = i2 - i15;
                }
                int i16 = i10 - i14;
                int i17 = i11 - i15;
                for (i.f fVar2 : next.g) {
                    int i18 = ((int) ((i12 * fVar2.f2472b) / f5)) + i16;
                    int i19 = ((int) ((i13 * fVar2.f2473c) / f5)) + i17;
                    float f8 = this.f2454d * fVar2.h;
                    l1 l1Var4 = fVar2.f2474d;
                    if (l1Var4 != null) {
                        l1Var4.a(f8);
                        fVar = fVar2;
                        fVar2.f2474d.a(i18, i19, i16, i17, i12, i13);
                        fVar.f2474d.b(i3, i4);
                    } else {
                        fVar = fVar2;
                    }
                    l1 l1Var5 = fVar.f2475e;
                    if (l1Var5 != null) {
                        l1Var5.a(f8);
                        fVar.f2475e.a(i18, i19, i16, i17, i12, i13);
                        fVar.f2475e.b(i3, i4);
                    }
                    if (fVar.f2474d != null && (l1Var3 = fVar.f) != null) {
                        l1Var3.a(f8);
                        Point pointA = fVar.f2474d.a();
                        fVar.f.a(pointA.x, pointA.y);
                    }
                    it2 = it2;
                    f5 = 100.0f;
                }
                it = it2;
            } else {
                it = it2;
                i.f fVar3 = next.g.get(0);
                float f9 = this.f2454d * fVar3.h;
                l1 l1Var6 = fVar3.f2474d;
                if (l1Var6 != null) {
                    l1Var6.a(f9);
                    fVar3.f2474d.a(i10, i11, i, i2);
                    fVar3.f2474d.b(i3, i4);
                }
                l1 l1Var7 = fVar3.f2475e;
                if (l1Var7 != null) {
                    l1Var7.a(f9);
                    fVar3.f2475e.a(i10, i11, i, i2);
                    fVar3.f2475e.b(i3, i4);
                }
                if (fVar3.f2474d != null && (l1Var2 = fVar3.f) != null) {
                    l1Var2.a(f9);
                    Point pointA2 = fVar3.f2474d.a();
                    fVar3.f.a(pointA2.x, pointA2.y);
                }
            }
            it2 = it;
        }
        i.d dVar = this.q;
        if (dVar != null) {
            float f10 = this.f2454d * dVar.i;
            int i20 = (int) ((i * dVar.f2468b) / 100.0f);
            int i21 = (int) ((i2 * dVar.f2469c) / 100.0f);
            l1 l1Var8 = dVar.f2470d;
            if (l1Var8 != null) {
                l1Var8.a(f10);
                this.q.f2470d.a(i20, i21, i, i2);
                this.q.f2470d.b(i3, i4);
            }
            l1 l1Var9 = this.q.f2471e;
            if (l1Var9 != null) {
                l1Var9.a(f10);
                this.q.f2471e.a(i20, i21, i, i2);
                this.q.f2471e.b(i3, i4);
            }
            Point pointA3 = this.q.f2470d.a();
            l1 l1Var10 = this.q.f;
            if (l1Var10 != null) {
                l1Var10.a(f10);
                this.q.f.a(pointA3.x, pointA3.y);
            }
            while (true) {
                i.d dVar2 = this.q;
                if (i5 >= dVar2.h) {
                    break;
                }
                l1 l1Var11 = dVar2.g.get(i5);
                l1Var11.a(f10);
                l1Var11.a(pointA3.x, pointA3.y);
                i5++;
            }
        }
        i.a aVar = this.p;
        if (aVar != null) {
            float f11 = this.f2454d * aVar.m;
            int i22 = (int) ((i * aVar.h) / 100.0f);
            int i23 = (int) ((i2 * aVar.i) / 100.0f);
            l1 l1Var12 = aVar.f2456b;
            if (l1Var12 != null) {
                l1Var12.a(f11);
                this.p.f2456b.a(i22, i23, i, i2);
                this.p.f2456b.b(i3, i4);
            }
            if (this.g && (l1Var = this.p.f2457c) != null) {
                l1Var.a(f11);
                Point pointA4 = this.p.f2456b.a();
                this.p.f2457c.a(pointA4.x, pointA4.y);
            }
            l1 l1Var13 = this.p.f2458d;
            if (l1Var13 != null) {
                l1Var13.a(f11);
                this.p.f2458d.a(i22, i23, i, i2);
                this.p.f2458d.b(i3, i4);
            }
            l1 l1Var14 = this.p.f;
            if (l1Var14 != null) {
                l1Var14.a(f11);
                this.p.f.a(i22, i23, i, i2);
                this.p.f.b(i3, i4);
            }
            Point pointA5 = this.p.f2456b.a();
            l1 l1Var15 = this.p.f2459e;
            if (l1Var15 != null) {
                l1Var15.a(f11);
                this.p.f2459e.a(pointA5.x, pointA5.y);
            }
            for (l1 l1Var16 : this.p.g) {
                l1Var16.a(f11);
                l1Var16.a(pointA5.x, pointA5.y);
            }
        }
    }

    public void a(Canvas canvas) {
        i.a aVar;
        boolean z;
        l1 l1Var;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        if (this.F || (aVar = this.p) == null || !(z = aVar.n)) {
            return;
        }
        l1 l1Var2 = aVar.f2456b;
        if (l1Var2 != null && z && (bitmapDrawable3 = l1Var2.f2721b) != null) {
            bitmapDrawable3.draw(canvas);
        }
        l1 l1Var3 = aVar.f2457c;
        if (l1Var3 != null && aVar.n && (bitmapDrawable2 = l1Var3.f2721b) != null) {
            bitmapDrawable2.draw(canvas);
        }
        if (!aVar.o || (l1Var = aVar.f2459e) == null || (bitmapDrawable = l1Var.f2721b) == null) {
            return;
        }
        bitmapDrawable.draw(canvas);
    }

    public void a(List<Integer> list, boolean z) {
        Iterator<i.c> it = this.o.iterator();
        while (it.hasNext()) {
            for (i.f fVar : it.next().g) {
                if (list.contains(Integer.valueOf(fVar.g))) {
                    fVar.i = z;
                }
            }
        }
    }

    public void a(boolean z) {
        i.a aVar = this.p;
        if (aVar != null) {
            aVar.n = z;
        }
    }

    public void a(boolean z, boolean z2) {
        this.F = z;
        if (z2) {
            int i = this.f2455e;
            ArrayList<i.c> arrayList = this.o;
            if (arrayList != null) {
                Iterator<i.c> it = arrayList.iterator();
                while (it.hasNext()) {
                    Iterator<i.f> it2 = it.next().g.iterator();
                    while (it2.hasNext()) {
                        it2.next().a(i);
                    }
                }
            }
            i.d dVar = this.q;
            if (dVar != null) {
                dVar.a(i);
            }
            i.a aVar = this.p;
            if (aVar != null) {
                aVar.a(i);
            }
        }
    }

    public void a(boolean[] zArr) {
        boolean[] zArr2;
        i.d dVar = this.q;
        if (dVar != null && dVar.k) {
            int i = 0;
            while (true) {
                zArr2 = dVar.l;
                if (i >= zArr2.length) {
                    break;
                }
                zArr2[i] = false;
                i++;
            }
            if (zArr[0] && zArr[2]) {
                zArr2[4] = true;
            } else if (zArr[0] && zArr[3]) {
                dVar.l[6] = true;
            } else if (zArr[1] && zArr[2]) {
                dVar.l[5] = true;
            } else if (zArr[1] && zArr[3]) {
                dVar.l[7] = true;
            } else {
                boolean[] zArr3 = dVar.l;
                zArr3[0] = zArr[0];
                zArr3[1] = zArr[1];
                zArr3[2] = zArr[2];
                zArr3[3] = zArr[3];
            }
        }
        Iterator<i.c> it = this.o.iterator();
        while (it.hasNext()) {
            for (i.f fVar : it.next().g) {
                fVar.k = zArr[fVar.g];
            }
        }
    }

    public boolean a(float f, float f2) {
        l1 l1Var;
        i.a aVar = this.p;
        if (aVar == null || (l1Var = aVar.f2456b) == null || aVar.f2457c == null || !aVar.n) {
            return false;
        }
        int i = l1Var.f2724e;
        float f3 = aVar.k;
        double d2 = (f * f3) + i;
        double d3 = l1Var.g;
        Double.isNaN(d2);
        Double.isNaN(d2);
        int i2 = (int) (d2 * d3);
        double d4 = l1Var.f - (f2 * f3);
        Double.isNaN(d4);
        Double.isNaN(d4);
        int i3 = (int) (d4 * d3);
        if (i2 < 0) {
            double d5 = i;
            Double.isNaN(d5);
            Double.isNaN(d5);
            i2 = (int) (d5 * d3);
        }
        if (i3 < 0) {
            l1 l1Var2 = aVar.f2456b;
            double d6 = l1Var2.f;
            double d7 = l1Var2.g;
            Double.isNaN(d6);
            Double.isNaN(d6);
            i3 = (int) (d6 * d7);
        }
        l1 l1Var3 = aVar.f2456b;
        int i4 = l1Var3.h;
        int i5 = l1Var3.i;
        l1 l1Var4 = aVar.f2457c;
        double d8 = l1Var3.f2722c;
        double d9 = l1Var3.g;
        Double.isNaN(d8);
        Double.isNaN(d8);
        double d10 = l1Var3.f2723d;
        Double.isNaN(d10);
        Double.isNaN(d10);
        l1Var4.a(i4 + i2, i5 + i3, i4, i5, (int) (d8 * d9), (int) (d10 * d9));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b3 A[Catch: IOException -> 0x00b7, PHI: r9 r10
      0x00b3: PHI (r9v10 java.lang.Object) = (r9v9 java.lang.Object), (r9v13 java.lang.Object) binds: [B:46:0x0096, B:56:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r10v10 java.io.FileInputStream) = (r10v9 java.io.FileInputStream), (r10v11 java.io.FileInputStream) binds: [B:46:0x0096, B:56:0x00b1] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00b7, blocks: (B:22:0x0055, B:57:0x00b3), top: B:104:0x002c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public boolean a(String str, int i, int i2) throws Throwable {
        d.c.a.s0.b.c cVarA;
        Throwable th;
        ?? r10;
        FileInputStream fileInputStream;
        boolean z;
        Object obj;
        int i3;
        ?? r9;
        File file = new File(str);
        if (file.exists() && !this.f2453c.equals(str)) {
            file.delete();
        }
        if (!file.exists()) {
            Object obj2 = null;
            FileInputStream fileInputStream2 = null;
            FileInputStream fileInputStream3 = null;
            FileInputStream fileInputStream4 = null;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            ?? r11 = 0;
            ?? r12 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(str);
                        try {
                            FileInputStream fileInputStream5 = new FileInputStream(this.f2453c);
                            try {
                                byte[] bArr = new byte[16384];
                                while (true) {
                                    i3 = fileInputStream5.read(bArr);
                                    if (i3 != -1) {
                                        fileOutputStream3.write(bArr, 0, i3);
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e2) {
                                            IOException iOException = e2;
                                            iOException.printStackTrace();
                                            Log.e(EmuFunctionJni.LOG_TAG, "Close custom input config file error!");
                                            z = false;
                                            r9 = iOException;
                                        }
                                    }
                                }
                                fileOutputStream3.close();
                                z = true;
                                r9 = i3;
                                fileInputStream5.close();
                                r12 = r9;
                                obj = fileOutputStream3;
                            } catch (FileNotFoundException e3) {
                                e = e3;
                                fileInputStream2 = fileInputStream5;
                                fileInputStream = fileInputStream2;
                                fileOutputStream = fileOutputStream3;
                                e.printStackTrace();
                                Log.e(EmuFunctionJni.LOG_TAG, "File not found, save custom input file fail!");
                                obj2 = fileOutputStream;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        obj2 = fileOutputStream;
                                    } catch (IOException e4) {
                                        IOException iOException2 = e4;
                                        iOException2.printStackTrace();
                                        Log.e(EmuFunctionJni.LOG_TAG, "Close custom input config file error!");
                                        obj2 = iOException2;
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                z = false;
                                r12 = obj2;
                                obj = fileInputStream;
                            } catch (IOException e5) {
                                e = e5;
                                fileInputStream3 = fileInputStream5;
                                fileInputStream = fileInputStream3;
                                fileOutputStream2 = fileOutputStream3;
                                e.printStackTrace();
                                Log.e(EmuFunctionJni.LOG_TAG, "Save custom input file fail!");
                                obj2 = fileOutputStream2;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                        obj2 = fileOutputStream2;
                                    } catch (IOException e6) {
                                        IOException iOException3 = e6;
                                        iOException3.printStackTrace();
                                        Log.e(EmuFunctionJni.LOG_TAG, "Close custom input config file error!");
                                        obj2 = iOException3;
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                z = false;
                                r12 = obj2;
                                obj = fileInputStream;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream4 = fileInputStream5;
                                th = th;
                                r10 = fileInputStream4;
                                r11 = fileOutputStream3;
                                if (r11 != 0) {
                                    try {
                                        r11.close();
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                        Log.e(EmuFunctionJni.LOG_TAG, "Close custom input config file error!");
                                    }
                                }
                                if (r10 == 0) {
                                    throw th;
                                }
                                try {
                                    r10.close();
                                    throw th;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                    Log.e(EmuFunctionJni.LOG_TAG, "Save template input config file error!");
                                    throw th;
                                }
                            }
                        } catch (FileNotFoundException e9) {
                            e = e9;
                        } catch (IOException e10) {
                            e = e10;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r11 = r12;
                        r10 = obj;
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                    fileInputStream = null;
                } catch (IOException e12) {
                    e = e12;
                    fileInputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    r10 = 0;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                Log.e(EmuFunctionJni.LOG_TAG, "Save template input config file error!");
            }
            if (!z) {
                return false;
            }
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(str);
        this.j = bVar;
        d.c.a.s0.b.c cVarA2 = bVar.a("INFO");
        new PointF();
        if (cVarA2 == null) {
            return false;
        }
        cVarA2.a("autoLayout", "false");
        cVarA2.a("autoScale", String.valueOf(this.v));
        cVarA2.a("groups", "");
        cVarA2.a("buttons", TextUtils.join(",", this.A.toArray()));
        if (this.D != null) {
            d.c.a.s0.b.c cVarA3 = this.j.a("ANALOG");
            PointF pointFA = this.D.a();
            float f = (pointFA.x / i) * 100.0f;
            float f2 = (pointFA.y / i2) * 100.0f;
            cVarA3.a("x", "" + f);
            cVarA3.a("y", "" + f2);
            cVarA3.a("scale", "" + this.D.f2451e);
        } else {
            this.j.b("ANALOG");
        }
        if (this.E != null) {
            d.c.a.s0.b.c cVarA4 = this.j.a("DIGITAL");
            if (cVarA4 != null) {
                PointF pointFA2 = this.E.a();
                float f3 = (pointFA2.x / i) * 100.0f;
                float f4 = (pointFA2.y / i2) * 100.0f;
                cVarA4.a("x", "" + f3);
                cVarA4.a("y", "" + f4);
                cVarA4.a("scale", "" + this.E.f2451e);
            }
        } else {
            this.j.b("DIGITAL");
        }
        for (h hVar : this.C) {
            if (hVar != null && (cVarA = this.j.a(hVar.a)) != null) {
                PointF pointFA3 = hVar.a();
                float f5 = (pointFA3.x / i) * 100.0f;
                float f6 = (pointFA3.y / i2) * 100.0f;
                cVarA.a("x", "" + f5);
                cVarA.a("y", "" + f6);
                cVarA.a("scale", "" + hVar.f2451e);
            }
        }
        return this.j.b();
    }

    /* JADX WARN: Code duplicated, block: B:211:0x08cf A[ORIG_RETURN, RETURN] */
    public boolean a(String str, String str2, String str3, boolean z) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String strA;
        l1 l1Var;
        l1 l1Var2;
        l1 l1Var3;
        String[] strArrSplit;
        int length;
        String str17;
        i.a aVar;
        String str18;
        int i;
        int i2;
        String str19;
        String str20;
        String str21;
        d.c.a.s0.b bVar;
        String str22;
        Object obj;
        String str23;
        String str24;
        String str25;
        String str26;
        Object obj2;
        l1 l1Var4;
        String str27;
        l1 l1Var5;
        i.c cVar;
        i.f next;
        String str28;
        l1 l1Var6;
        String str29;
        l1 l1Var7;
        l1 l1Var8;
        a();
        this.f2453c = str;
        this.i = new d.c.a.s0.b(str);
        if (TextUtils.isEmpty(this.a)) {
            this.a = this.i.a("INFO", "path_skin");
        }
        if (TextUtils.isEmpty(this.f2452b)) {
            this.a = str2;
        } else {
            StringBuilder sbA = d.a.a.a.a.a(str2, "/");
            sbA.append(this.f2452b);
            this.a = sbA.toString();
        }
        d.c.a.s0.b.c cVarA = this.i.a("INFO");
        if (cVarA == null) {
            return false;
        }
        this.u = c.h.e.b.a.a(cVarA.a("autoLayout"), false);
        this.v = c.h.e.b.a.a(cVarA.a("autoScale"), 1.0f);
        this.k = cVarA.a("holdable");
        this.w = c.h.e.b.a.a(cVarA.a("onlyP0DualShock"), false);
        this.x = c.h.e.b.a.a(cVarA.a("onlyP0AnalogTrigger"), false);
        this.y = c.h.e.b.a.a(cVarA.a("hasDualShock"), false);
        this.z = c.h.e.b.a.a(cVarA.a("hasAnalogTrigger"), false);
        d.c.a.s0.b.c cVarA2 = this.i.a("MASK_COLOR");
        if (cVarA2 != null) {
            for (String str30 : cVarA2.f2605b.keySet()) {
                String strA2 = cVarA2.a(str30);
                Integer num = i.B.get(str30.toLowerCase(Locale.US));
                if (num != null) {
                    this.l[num.intValue()] = c.h.e.b.a.b(strA2, -1);
                }
            }
        }
        String strA3 = cVarA.a("buttons");
        boolean zIsEmpty = TextUtils.isEmpty(strA3);
        String str31 = "map";
        String str32 = "mask";
        String str33 = TransferTable.COLUMN_TYPE;
        String str34 = "skin";
        String str35 = "scale";
        String str36 = "y";
        String str37 = "buttons";
        String str38 = "x";
        String str39 = "/focus.png";
        String str40 = "/trigger_focus.png";
        Object obj3 = "function";
        String str41 = "/button_focus.png";
        Object obj4 = "trigger";
        String str42 = "button";
        if (zIsEmpty) {
            str4 = "x";
            str5 = "y";
            str6 = "map";
            str7 = "mask";
            str8 = TransferTable.COLUMN_TYPE;
            str9 = "skin";
            str10 = "scale";
            str11 = str39;
        } else {
            d.c.a.s0.b bVar2 = this.i;
            String[] strArrSplit2 = strA3.split(",");
            int length2 = strArrSplit2.length;
            String str43 = "button";
            int i3 = 0;
            while (i3 < length2) {
                int i4 = length2;
                String str44 = strArrSplit2[i3];
                String[] strArr = strArrSplit2;
                d.c.a.s0.b.c cVarA3 = bVar2.a(str44);
                if (cVarA3 == null) {
                    str32 = str32;
                    str29 = str39;
                    str28 = str43;
                } else {
                    float fA = c.h.e.b.a.a(cVarA3.a(str38), 0.0f);
                    float fA2 = c.h.e.b.a.a(cVarA3.a(str36), 0.0f);
                    float fA3 = c.h.e.b.a.a(cVarA3.a(str35), 1.0f);
                    String strA4 = cVarA3.a(str31);
                    String strA5 = cVarA3.a(str33);
                    l1 l1Var9 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", cVarA3.a(str34), ".png"), true);
                    String strA6 = cVarA3.a(str32);
                    l1 l1Var10 = !TextUtils.isEmpty(strA6) ? new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA6, ".bmp"), true) : null;
                    String strA7 = cVarA3.a("focus");
                    if (TextUtils.isEmpty(strA7)) {
                        str28 = str43;
                        if (strA5.equals(str28)) {
                            l1Var6 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str41), true);
                        } else {
                            String str45 = str41;
                            Object obj5 = obj4;
                            if (strA5.equals(obj5)) {
                                obj4 = obj5;
                                str41 = str45;
                                l1Var7 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str40), true);
                            } else {
                                obj4 = obj5;
                                str41 = str45;
                                String str46 = str40;
                                Object obj6 = obj3;
                                if (strA5.equals(obj6)) {
                                    obj3 = obj6;
                                    str40 = str46;
                                    l1Var7 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/function_focus.png"), true);
                                } else {
                                    obj3 = obj6;
                                    str40 = str46;
                                    str29 = str39;
                                    l1Var6 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str29), true);
                                }
                                l1Var8 = l1Var6;
                            }
                            l1Var6 = l1Var7;
                        }
                        str29 = str39;
                        l1Var8 = l1Var6;
                    } else {
                        l1Var8 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA7, ".png"), true);
                        str29 = str39;
                        str28 = str43;
                    }
                    int i5 = this.f2455e;
                    if (i5 != -1) {
                        l1Var9.a(i5);
                    }
                    int iIntValue = i.B.get(strA4).intValue();
                    if (this.k.contains(str44)) {
                        this.m[iIntValue] = l1Var8;
                    }
                    i.f fVar = new i.f(str44, fA, fA2, l1Var9, l1Var10, l1Var8, strA5, this.f2455e, iIntValue);
                    fVar.h = fA3;
                    i.c cVar2 = new i.c(str44, fA, fA2, 0.0f, 0.0f, "button", this.f2455e);
                    cVar2.g.add(fVar);
                    this.o.add(cVar2);
                    this.A.add(str44);
                }
                str43 = str28;
                i3++;
                str39 = str29;
                length2 = i4;
                strArrSplit2 = strArr;
                bVar2 = bVar2;
                str38 = str38;
                str35 = str35;
                str31 = str31;
                str33 = str33;
                str34 = str34;
                str36 = str36;
                str32 = str32;
            }
            str4 = str38;
            str5 = str36;
            str6 = str31;
            str7 = str32;
            str8 = str33;
            str9 = str34;
            str10 = str35;
            str11 = str39;
            str42 = str43;
            ArrayList<i.c> arrayList = this.o;
            if (arrayList == null) {
                next = null;
                break;
            }
            Iterator<i.c> it = arrayList.iterator();
            loop2: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                Iterator<i.f> it2 = it.next().g.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    if (next.a.equals("MENU")) {
                        break loop2;
                    }
                }
            }
            this.t = next;
        }
        String strA8 = cVarA.a("groups");
        if (TextUtils.isEmpty(strA8)) {
            str12 = r11;
        } else {
            d.c.a.s0.b bVar3 = this.i;
            String str47 = ",";
            String[] strArrSplit3 = strA8.split(str47);
            int length3 = strArrSplit3.length;
            int i6 = 0;
            j jVar = this;
            while (i6 < length3) {
                String str48 = strArrSplit3[i6];
                d.c.a.s0.b.c cVarA4 = bVar3.a(str48);
                String[] strArr2 = strArrSplit3;
                if (cVarA4 == null) {
                    i = length3;
                    i2 = i6;
                    str21 = str11;
                    str18 = str4;
                    str20 = str8;
                    str19 = str5;
                } else {
                    str18 = str4;
                    i = length3;
                    float fA4 = c.h.e.b.a.a(cVarA4.a(str18), 0.0f);
                    i2 = i6;
                    str19 = str5;
                    float fA5 = c.h.e.b.a.a(cVarA4.a(str19), 0.0f);
                    float fA6 = c.h.e.b.a.a(cVarA4.a("w"), 0.0f);
                    float fA7 = c.h.e.b.a.a(cVarA4.a("h"), 0.0f);
                    str20 = str8;
                    String strA9 = cVarA4.a(str20);
                    str21 = str11;
                    if (strA9.equals("group")) {
                        i.c cVar3 = new i.c(str48, fA4, fA5, fA6, fA7, strA9, jVar.f2455e);
                        String str49 = str37;
                        String[] strArrSplit4 = cVarA4.a(str49).split(str47);
                        int length4 = strArrSplit4.length;
                        int i7 = 0;
                        while (i7 < length4) {
                            String str50 = str49;
                            String str51 = strArrSplit4[i7];
                            String[] strArr3 = strArrSplit4;
                            d.c.a.s0.b.c cVarA5 = bVar3.a(str51);
                            if (cVarA5 == null) {
                                cVar = cVar3;
                                obj2 = obj3;
                                str26 = str41;
                                str27 = str21;
                                str42 = str42;
                            } else {
                                float fA8 = c.h.e.b.a.a(cVarA5.a(str18), 0.0f);
                                float fA9 = c.h.e.b.a.a(cVarA5.a(str19), 0.0f);
                                float fA10 = c.h.e.b.a.a(cVarA5.a(str10), 1.0f);
                                String strA10 = cVarA5.a(str6);
                                String strA11 = cVarA5.a(str20);
                                i.c cVar4 = cVar3;
                                l1 l1Var11 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", cVarA5.a(str9), ".png"), true);
                                str7 = str7;
                                String strA12 = cVarA5.a(str7);
                                l1 l1Var12 = !TextUtils.isEmpty(strA12) ? new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA12, ".bmp"), true) : null;
                                String strA13 = cVarA5.a("focus");
                                if (TextUtils.isEmpty(strA13)) {
                                    if (strA11.equals(str42)) {
                                        str26 = str41;
                                        l1Var4 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str26), true);
                                    } else {
                                        str26 = str41;
                                        Object obj7 = obj4;
                                        if (strA11.equals(obj7)) {
                                            obj4 = obj7;
                                            l1Var4 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str40), true);
                                        } else {
                                            str42 = str42;
                                            String str52 = str40;
                                            obj2 = obj3;
                                            if (strA11.equals(obj2)) {
                                                str40 = str52;
                                                obj4 = obj7;
                                                l1Var4 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/function_focus.png"), true);
                                                str27 = str21;
                                            } else {
                                                str40 = str52;
                                                obj4 = obj7;
                                                str27 = str21;
                                                l1Var4 = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, str27), true);
                                            }
                                        }
                                        l1Var5 = l1Var4;
                                    }
                                    obj2 = obj3;
                                    str27 = str21;
                                    l1Var5 = l1Var4;
                                } else {
                                    l1Var5 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA13, ".png"), true);
                                    obj2 = obj3;
                                    str26 = str41;
                                    str27 = str21;
                                    str42 = str42;
                                }
                                int i8 = this.f2455e;
                                if (i8 != -1) {
                                    l1Var11.a(i8);
                                }
                                int iIntValue2 = i.B.get(strA10).intValue();
                                if (this.k.contains(str51)) {
                                    this.m[iIntValue2] = l1Var5;
                                }
                                i.f fVar2 = new i.f(str51, fA8, fA9, l1Var11, l1Var12, l1Var5, strA11, this.f2455e, iIntValue2);
                                fVar2.h = fA10;
                                cVar = cVar4;
                                cVar.g.add(fVar2);
                                this.A.add(str51);
                            }
                            str49 = str50;
                            str21 = str27;
                            cVar3 = cVar;
                            obj3 = obj2;
                            strArrSplit4 = strArr3;
                            bVar3 = bVar3;
                            length4 = length4;
                            str47 = str47;
                            str18 = str18;
                            str20 = str20;
                            str19 = str19;
                            String str53 = str26;
                            i7++;
                            str42 = str42;
                            str41 = str53;
                        }
                        str5 = str19;
                        bVar = bVar3;
                        str22 = str47;
                        str8 = str20;
                        str37 = str49;
                        str4 = str18;
                        obj = obj3;
                        str23 = str41;
                        str24 = str21;
                        str25 = str42;
                        this.o.add(cVar3);
                        jVar = this;
                    }
                    i6 = i2 + 1;
                    str11 = str24;
                    obj3 = obj;
                    length3 = i;
                    str42 = str25;
                    bVar3 = bVar;
                    str47 = str22;
                    strArrSplit3 = strArr2;
                    str41 = str23;
                }
                str5 = str19;
                bVar = bVar3;
                str22 = str47;
                str8 = str20;
                str4 = str18;
                obj = obj3;
                str23 = str41;
                str24 = str21;
                str25 = str42;
                i6 = i2 + 1;
                str11 = str24;
                obj3 = obj;
                length3 = i;
                str42 = str25;
                bVar3 = bVar;
                str47 = str22;
                strArrSplit3 = strArr2;
                str41 = str23;
            }
            str12 = str47;
        }
        d.c.a.s0.b.c cVarA6 = this.i.a("ANALOG");
        if (cVarA6 == null) {
            str13 = str4;
            str15 = str10;
            str16 = str9;
            str14 = str5;
        } else {
            str13 = str4;
            float fA11 = c.h.e.b.a.a(cVarA6.a(str13), 0.0f);
            str14 = str5;
            float fA12 = c.h.e.b.a.a(cVarA6.a(str14), 0.0f);
            str15 = str10;
            float fA13 = c.h.e.b.a.a(cVarA6.a(str15), 1.0f);
            String strA14 = cVarA6.a(str8);
            if (this.g) {
                l1 l1Var13 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", cVarA6.a("skin_0"), ".png"), true);
                String strA15 = cVarA6.a("skin_1");
                l1 l1Var14 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA15, ".png"), true);
                int i9 = this.f2455e;
                if (i9 != -1) {
                    l1Var13.a(i9);
                    l1Var14.a(this.f2455e);
                }
                l1Var2 = l1Var14;
                l1Var = l1Var13;
                strA = strA15;
                str16 = str9;
            } else {
                str16 = str9;
                strA = cVarA6.a(str16);
                l1Var = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA, ".png"), true);
                int i10 = this.f2455e;
                if (i10 != -1) {
                    l1Var.a(i10);
                }
                l1Var2 = null;
            }
            if (l1Var.f2722c == 0 && l1Var.f2723d == 0) {
                l1Var = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA, ".bmp"), true);
            }
            float f = l1Var.f2724e;
            int i11 = (int) ((this.f / 100.0f) * f);
            int iA = (int) ((c.h.e.b.a.a(cVarA6.a("max"), 55.0f) / 100.0f) * f);
            int iA2 = (int) ((c.h.e.b.a.a(cVarA6.a("pad"), 55.0f) / 100.0f) * l1Var.f2724e);
            i.a aVar2 = new i.a("ANALOG", fA11, fA12, l1Var, l1Var2, strA14, this.f2455e);
            this.p = aVar2;
            aVar2.j = i11;
            aVar2.k = iA;
            aVar2.l = iA2;
            aVar2.m = fA13;
            aVar2.f2458d = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_static_analog.png"), true);
            this.p.f2459e = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_analog_focus.png"), true);
        }
        d.c.a.s0.b.c cVarA7 = this.i.a("DIGITAL");
        if (cVarA7 != null) {
            float fA14 = c.h.e.b.a.a(cVarA7.a(str13), 0.0f);
            float fA15 = c.h.e.b.a.a(cVarA7.a(str14), 0.0f);
            float fA16 = c.h.e.b.a.a(cVarA7.a(str15), 1.0f);
            int iB = c.h.e.b.a.b(cVarA7.a("dir"), 8);
            String strA16 = cVarA7.a(str16);
            if (TextUtils.isEmpty(strA16)) {
                l1Var3 = null;
            } else {
                l1 l1Var15 = new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA16, ".png"), true);
                int i12 = this.f2455e;
                if (i12 != -1) {
                    l1Var15.a(i12);
                }
                l1Var3 = l1Var15;
            }
            String strA17 = cVarA7.a(str7);
            l1 l1Var16 = !TextUtils.isEmpty(strA17) ? new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", strA17, ".bmp"), true) : null;
            String strA18 = cVarA7.a("focus");
            if (strA18 == null) {
                strArrSplit = null;
                length = l1Var3 != null ? 1 : 0;
            } else {
                strArrSplit = strA18.split(str12);
                length = strArrSplit.length;
            }
            this.q = new i.d("DIGITAL", fA14, fA15, l1Var3, l1Var16, iB, length, this.f2455e);
            if (strArrSplit == null) {
                this.q.g.add(0, new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_digital_focus.png"), true));
            } else {
                int i13 = 0;
                for (String str54 : strArrSplit) {
                    this.q.g.add(i13, new l1(this.h, d.a.a.a.a.b(new StringBuilder(), this.a, "/", str54, ".png"), true));
                    i13++;
                }
            }
            this.q.f = new l1(this.h, d.a.a.a.a.a(new StringBuilder(), this.a, "/", "dir_digital_focus.png"), true);
            this.q.i = fA16;
        }
        if (str3 == null) {
            this.i.a();
            if (this.A.size() == 0) {
                return true;
            }
        } else if (str3.equals("both")) {
            i.d dVar = this.q;
            if (dVar == null || (aVar = this.p) == null) {
                str17 = "Error, no digital or analog in both mode!";
                d.c.a.v0.g.a("CBLOG_WARNING", str17);
                this.i.a();
            } else {
                if (this.u && dVar.f2468b == aVar.h && dVar.f2469c == aVar.i) {
                    aVar.h = 0.0f;
                    aVar.i = 100.0f;
                    if (z) {
                        dVar.f2468b = 0.0f;
                        dVar.f2469c = 99.0f;
                    } else {
                        dVar.f2468b = 50.0f;
                        dVar.f2469c = 100.0f;
                    }
                }
                this.i.a();
                if (this.A.size() == 0) {
                    return true;
                }
            }
        } else if (str3.equals("analog")) {
            if (this.p == null) {
                str17 = "Error, no analog in analog mode!";
                d.c.a.v0.g.a("CBLOG_WARNING", str17);
                this.i.a();
            } else {
                if (this.u) {
                    i.d dVar2 = this.q;
                    if (dVar2 != null) {
                        dVar2.a();
                        this.q = null;
                    }
                    i.a aVar3 = this.p;
                    if (aVar3.h != 0.0f) {
                        aVar3.h = 0.0f;
                    }
                }
                this.i.a();
                if (this.A.size() == 0) {
                    return true;
                }
            }
        } else if (this.q == null) {
            str17 = "Error, no digital in digital mode!";
            d.c.a.v0.g.a("CBLOG_WARNING", str17);
            this.i.a();
        } else {
            if (this.u) {
                i.a aVar4 = this.p;
                if (aVar4 != null) {
                    aVar4.a();
                    this.p = null;
                }
                i.d dVar3 = this.q;
                if (dVar3.f2468b != 0.0f) {
                    dVar3.f2468b = 0.0f;
                }
            }
            this.i.a();
            if (this.A.size() == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean a(boolean z, int i) {
        if (this.m[i] == null) {
            return false;
        }
        this.n[i] = z;
        return true;
    }

    public void b(Canvas canvas) {
        BitmapDrawable bitmapDrawable;
        if (this.F) {
            return;
        }
        for (int i = 0; i < 33; i++) {
            if (this.n[i]) {
                l1[] l1VarArr = this.m;
                if (l1VarArr[i] != null && (bitmapDrawable = l1VarArr[i].f2721b) != null) {
                    bitmapDrawable.draw(canvas);
                }
            }
        }
    }

    public void b(List<Integer> list, boolean z) {
        Iterator<i.c> it = this.o.iterator();
        while (it.hasNext()) {
            for (i.f fVar : it.next().g) {
                if (list.contains(Integer.valueOf(fVar.g))) {
                    fVar.j = z;
                }
            }
        }
    }

    public void b(boolean z) {
        i.d dVar = this.q;
        if (dVar != null) {
            dVar.k = z;
        }
    }

    public boolean b(float f, float f2) {
        i.a aVar = this.p;
        if (aVar == null) {
            return false;
        }
        if (aVar.n) {
            aVar.o = (f == 0.0f && f2 == 0.0f) ? false : true;
        }
        return true;
    }

    public h[] b(float f) {
        ArrayList<i.c> arrayList = this.o;
        if (arrayList == null) {
            return null;
        }
        this.C = new h[26];
        Iterator<i.c> it = arrayList.iterator();
        while (it.hasNext()) {
            for (i.f fVar : it.next().g) {
                this.C[fVar.g] = new h(fVar.a, fVar.f2474d, fVar.f, f, fVar.h);
            }
        }
        return this.C;
    }

    public h c(float f) {
        i.d dVar = this.q;
        if (dVar == null) {
            return null;
        }
        h hVar = new h(dVar.a, dVar.f2470d, dVar.f, f, dVar.i);
        this.E = hVar;
        return hVar;
    }

    public void c(Canvas canvas) {
        l1 l1Var;
        l1 l1Var2;
        BitmapDrawable bitmapDrawable;
        ArrayList<l1> arrayList;
        if (this.F) {
            return;
        }
        i.d dVar = this.q;
        if (dVar != null && (l1Var = dVar.f2470d) != null && dVar.k) {
            BitmapDrawable bitmapDrawable2 = l1Var.f2721b;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.draw(canvas);
            }
            boolean z = false;
            for (int i = 0; i < 8; i++) {
                if (dVar.l[i] && (arrayList = dVar.g) != null && i < arrayList.size()) {
                    BitmapDrawable bitmapDrawable3 = dVar.g.get(i).f2721b;
                    if (bitmapDrawable3 != null) {
                        bitmapDrawable3.draw(canvas);
                    }
                    z = true;
                }
            }
            if (z && (l1Var2 = dVar.f) != null && (bitmapDrawable = l1Var2.f2721b) != null) {
                bitmapDrawable.draw(canvas);
            }
        }
        Iterator<i.c> it = this.o.iterator();
        while (it.hasNext()) {
            Iterator<i.f> it2 = it.next().g.iterator();
            while (it2.hasNext()) {
                it2.next().a(canvas);
            }
        }
    }

    public boolean f() {
        boolean z;
        ArrayList<i.c> arrayList = this.o;
        if (arrayList != null) {
            Iterator<i.c> it = arrayList.iterator();
            while (it.hasNext()) {
                Iterator<i.f> it2 = it.next().g.iterator();
                while (it2.hasNext()) {
                    if (it2.next().k) {
                        return true;
                    }
                }
            }
        }
        i.d dVar = this.q;
        if (dVar != null) {
            boolean[] zArr = dVar.l;
            int length = zArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (zArr[i]) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return true;
            }
        }
        i.a aVar = this.p;
        return aVar != null && aVar.o;
    }

    public boolean g() {
        return this.F;
    }
}
