package d.c.a.l0;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.l0.m.b.a;
import d.c.a.v0.l1;
import d.c.a.v0.q1;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class l extends d.c.a.l0.a implements View.OnTouchListener {
    public static final long[] B = {0, 50, 50, 50};
    public final boolean A;
    public final a i;
    public final d.c.a.l0.n.i j;
    public final d.c.a.l0.n.b k;
    public final boolean o;
    public final int p;
    public final Set<Integer> q;
    public final boolean r;
    public Vibrator y;
    public final boolean z;
    public final SparseIntArray m = new SparseIntArray();
    public final SparseIntArray n = new SparseIntArray();
    public final boolean[] s = new boolean[256];
    public final int[] t = new int[256];
    public final int[] u = new int[256];
    public final long[] v = new long[256];
    public final long[] w = new long[256];
    public int x = -1;
    public d.c.a.l0.m.b l = null;

    public interface a {
        void a(float f, float f2);

        void a(int i, int i2);

        void a(int i, int i2, int i3);

        void a(int i, boolean z);

        void a(boolean z, int i);

        void a(boolean[] zArr);

        boolean b(int i, int i2, int i3);
    }

    public l(d.c.a.l0.n.i iVar, d.c.a.l0.n.b bVar, View view, a aVar, boolean z, Vibrator vibrator, int i, boolean z2, Set<Integer> set, boolean z3, String str) {
        this.y = null;
        this.i = aVar;
        this.j = iVar;
        this.k = bVar;
        this.o = z;
        this.y = vibrator;
        this.p = i;
        this.r = z2;
        this.q = set;
        this.z = z3;
        this.A = str.equals("8ways");
        if (view != null) {
            view.setOnTouchListener(this);
        }
    }

    public final void a(int i) {
        if (!this.r || this.y == null) {
            return;
        }
        boolean z = true;
        boolean z2 = false;
        if (i < 16) {
            z2 = !this.f2401b.a[i];
        } else if (this.A) {
            switch (i) {
                case 16:
                    boolean[] zArr = this.f2401b.a;
                    if (zArr[3] && zArr[0]) {
                    }
                    z2 = z;
                    break;
                case 17:
                    boolean[] zArr2 = this.f2401b.a;
                    if (zArr2[3] && zArr2[1]) {
                    }
                    z2 = z;
                    break;
                case 18:
                    boolean[] zArr3 = this.f2401b.a;
                    if (zArr3[2] && zArr3[1]) {
                    }
                    z2 = z;
                    break;
                case 19:
                    boolean[] zArr4 = this.f2401b.a;
                    if (zArr4[2] && zArr4[0]) {
                    }
                    z2 = z;
                    break;
            }
            z = false;
            z2 = z;
        }
        if (z2) {
            this.y.cancel();
            if (AppData.O) {
                this.y.vibrate(VibrationEffect.createOneShot(50L, 100));
            } else {
                this.y.vibrate(50L);
            }
        }
    }

    public final void a(int i, boolean z) {
        if (i < 16) {
            this.f2401b.a[i] = z;
            return;
        }
        if (this.A) {
            switch (i) {
                case 16:
                    boolean[] zArr = this.f2401b.a;
                    zArr[3] = z;
                    zArr[0] = z;
                    break;
                case 17:
                    boolean[] zArr2 = this.f2401b.a;
                    zArr2[3] = z;
                    zArr2[1] = z;
                    break;
                case 18:
                    boolean[] zArr3 = this.f2401b.a;
                    zArr3[2] = z;
                    zArr3[1] = z;
                    break;
                case 19:
                    boolean[] zArr4 = this.f2401b.a;
                    zArr4[2] = z;
                    zArr4[0] = z;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0287  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b6 A[PHI: r4
      0x02b6: PHI (r4v143 d.c.a.l0.l$a) = (r4v141 d.c.a.l0.l$a), (r4v144 d.c.a.l0.l$a) binds: [B:162:0x02b4, B:157:0x02a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:204:0x039b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0473  */
    /* JADX WARN: Code duplicated, block: B:245:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:247:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:249:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:250:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:256:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:258:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:260:0x0504  */
    /* JADX WARN: Code duplicated, block: B:302:0x05ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:305:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:306:0x05f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:310:0x0603  */
    /* JADX WARN: Code duplicated, block: B:312:0x0609  */
    /* JADX WARN: Code duplicated, block: B:313:0x060f  */
    /* JADX WARN: Code duplicated, block: B:316:0x0618  */
    /* JADX WARN: Code duplicated, block: B:318:0x061c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0625  */
    /* JADX WARN: Code duplicated, block: B:321:0x062a  */
    /* JADX WARN: Code duplicated, block: B:324:0x0630  */
    /* JADX WARN: Code duplicated, block: B:325:0x0632  */
    /* JADX WARN: Code duplicated, block: B:327:0x0636  */
    /* JADX WARN: Code duplicated, block: B:330:0x0648  */
    /* JADX WARN: Code duplicated, block: B:332:0x0653  */
    /* JADX WARN: Code duplicated, block: B:333:0x0662  */
    /* JADX WARN: Code duplicated, block: B:336:0x0678  */
    /* JADX WARN: Code duplicated, block: B:338:0x067e  */
    /* JADX WARN: Code duplicated, block: B:343:0x0696  */
    /* JADX WARN: Code duplicated, block: B:348:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:350:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:352:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:354:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:355:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:359:0x0718  */
    /* JADX WARN: Code duplicated, block: B:361:0x071b  */
    /* JADX WARN: Code duplicated, block: B:363:0x071f  */
    /* JADX WARN: Code duplicated, block: B:364:0x0729  */
    /* JADX WARN: Code duplicated, block: B:366:0x0734  */
    /* JADX WARN: Code duplicated, block: B:369:0x073b  */
    /* JADX WARN: Code duplicated, block: B:371:0x0747  */
    /* JADX WARN: Code duplicated, block: B:376:0x0762  */
    /* JADX WARN: Code duplicated, block: B:377:0x0764  */
    /* JADX WARN: Code duplicated, block: B:379:0x0769  */
    /* JADX WARN: Code duplicated, block: B:381:0x076d A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:396:0x0798  */
    /* JADX WARN: Code duplicated, block: B:397:0x0799 A[PHI: r9
      0x0799: PHI (r9v12 float) = (r9v11 float), (r9v15 float) binds: [B:378:0x0767, B:396:0x0798] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:399:0x079d  */
    /* JADX WARN: Code duplicated, block: B:401:0x07a1 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:403:0x07a7 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:408:0x07b4 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:413:0x07c4 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:415:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:416:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:417:0x07ce A[PHI: r9
      0x07ce: PHI (r9v13 float) = (r9v12 float), (r9v14 float) binds: [B:398:0x079b, B:416:0x07cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:419:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:425:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:436:0x0801 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:438:0x0807 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:440:0x080d  */
    /* JADX WARN: Code duplicated, block: B:443:0x0816 A[Catch: Exception -> 0x082e, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:448:0x0825 A[Catch: Exception -> 0x082e, TRY_LEAVE, TryCatch #0 {Exception -> 0x082e, blocks: (B:374:0x074d, B:381:0x076d, B:383:0x0773, B:386:0x077b, B:388:0x0781, B:391:0x078b, B:393:0x0791, B:401:0x07a1, B:403:0x07a7, B:406:0x07ae, B:408:0x07b4, B:411:0x07be, B:413:0x07c4, B:421:0x07d6, B:423:0x07dc, B:426:0x07e5, B:428:0x07eb, B:431:0x07f4, B:433:0x07fa, B:436:0x0801, B:438:0x0807, B:441:0x0810, B:443:0x0816, B:446:0x081f, B:448:0x0825), top: B:499:0x074d }] */
    /* JADX WARN: Code duplicated, block: B:451:0x082b  */
    /* JADX WARN: Code duplicated, block: B:454:0x0831  */
    /* JADX WARN: Code duplicated, block: B:458:0x0849  */
    /* JADX WARN: Code duplicated, block: B:467:0x088d  */
    /* JADX WARN: Code duplicated, block: B:472:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:480:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:499:0x074d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x08d9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c4  */
    public final void a(boolean[] zArr, int[] iArr, int[] iArr2, long[] jArr, int i) {
        a aVar;
        d.c.a.l0.n.b bVar;
        char c2;
        char c3;
        int i2;
        int i3;
        int i4;
        d.c.a.l0.n.b bVar2;
        int i5;
        int iA;
        int i6;
        float fAbs;
        float fAbs2;
        float f;
        int i7;
        float f2;
        float f3;
        float f4;
        PointF pointF;
        float fAbs3;
        float fAbs4;
        float fAbs5;
        int iA2;
        Point point;
        boolean z;
        boolean z2;
        d.c.a.l0.a.c cVar;
        d.c.a.l0.a.c cVar2;
        boolean z3;
        float fFloatValue;
        Point pointA;
        int i8;
        int iA3;
        boolean z4;
        int i9;
        a aVar2;
        int i10;
        a aVar3;
        d.c.a.l0.n.i iVar;
        Iterator<d.c.a.l0.n.i.c> it;
        l1 l1Var;
        boolean zContains;
        l1 l1Var2;
        int pixel;
        d.c.a.l0.n.i.d dVar;
        l1 l1Var3;
        l1 l1Var4;
        d.c.a.l0.n.b bVar3 = this.k;
        boolean z5 = false;
        if (bVar3 != null) {
            bVar3.i = false;
        }
        int i11 = 0;
        boolean z6 = false;
        while (i11 <= i) {
            if (this.j != null) {
                if (i11 == this.x && !zArr[i11]) {
                    boolean z7 = d.c.a.o0.c.s().b().w;
                    this.x = -1;
                    d.c.a.l0.a.c cVar3 = this.f2401b;
                    cVar3.f2409b = 0.0f;
                    cVar3.f2410c = 0.0f;
                    if (!z7) {
                        boolean[] zArr2 = cVar3.a;
                        zArr2[z5 ? 1 : 0] = z5;
                        zArr2[1] = z5;
                        zArr2[2] = z5;
                        zArr2[3] = z5;
                    }
                    z6 = true;
                }
                if (i11 != this.x) {
                    boolean z8 = zArr[i11];
                    int i12 = iArr[i11];
                    int i13 = iArr2[i11];
                    long j = jArr[i11];
                    if (z8) {
                        d.c.a.l0.n.i iVar2 = this.j;
                        d.c.a.l0.n.i.a aVar4 = iVar2.p;
                        if (aVar4 == null || !aVar4.n || (l1Var4 = aVar4.f) == null) {
                            iVar = iVar2;
                        } else {
                            int i14 = l1Var4.h;
                            int i15 = l1Var4.i;
                            double d2 = l1Var4.f2722c;
                            double d3 = l1Var4.g;
                            Double.isNaN(d2);
                            Double.isNaN(d2);
                            Double.isNaN(d2);
                            Double.isNaN(d2);
                            int i16 = ((int) (d2 * d3)) + i14;
                            double d4 = l1Var4.f2723d;
                            Double.isNaN(d4);
                            Double.isNaN(d4);
                            Double.isNaN(d4);
                            Double.isNaN(d4);
                            int i17 = ((int) (d4 * d3)) + i15;
                            if (i12 < i14 || i12 >= i16 || i13 < i15 || i13 >= i17) {
                                iVar = iVar2;
                            } else {
                                iVar = iVar2;
                                if (iVar.q.f2471e != null) {
                                    double d5 = i12 - i14;
                                    double d6 = aVar4.f2456b.g;
                                    Double.isNaN(d5);
                                    Double.isNaN(d5);
                                    Double.isNaN(d5);
                                    Double.isNaN(d5);
                                    double d7 = i13 - i15;
                                    Double.isNaN(d7);
                                    Double.isNaN(d7);
                                    Double.isNaN(d7);
                                    Double.isNaN(d7);
                                    int pixel2 = l1Var4.a.getPixel((int) (d5 / d6), (int) (d7 / d6)) & 16777215;
                                    if (pixel2 > 0) {
                                        int iA4 = iVar.a(pixel2);
                                        if (iA4 == 0) {
                                            iA3 = 16;
                                        } else if (iA4 == 1) {
                                            iA3 = 17;
                                        } else if (iA4 == 2) {
                                            iA3 = 18;
                                        } else if (iA4 == 3) {
                                            iA3 = 19;
                                        }
                                    }
                                }
                                i8 = -1;
                            }
                        }
                        d.c.a.l0.n.i.d dVar2 = iVar.q;
                        if (dVar2 != null && dVar2.k) {
                            l1 l1Var5 = dVar2.f2471e;
                            if (l1Var5 == null) {
                                l1Var5 = dVar2.f2470d;
                            }
                            if (l1Var5 == null) {
                                it = iVar.o.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        iA3 = -1;
                                        break;
                                    }
                                    while (r7.hasNext()) {
                                        if (!fVar.i) {
                                            l1Var = fVar.f2474d;
                                            if (l1Var != null) {
                                                zContains = false;
                                            } else {
                                                zContains = false;
                                            }
                                            if (!zContains) {
                                                l1Var2 = fVar.f2475e;
                                                if (l1Var2 != null) {
                                                    iA3 = fVar.g;
                                                    break;
                                                }
                                                double d8 = i12 - l1Var2.h;
                                                double d9 = fVar.f2474d.g;
                                                Double.isNaN(d8);
                                                Double.isNaN(d8);
                                                Double.isNaN(d8);
                                                Double.isNaN(d8);
                                                int i18 = (int) (d8 / d9);
                                                double d10 = i13 - l1Var2.i;
                                                Double.isNaN(d10);
                                                Double.isNaN(d10);
                                                Double.isNaN(d10);
                                                Double.isNaN(d10);
                                                pixel = l1Var2.a.getPixel(i18, (int) (d10 / d9)) & 16777215;
                                                if (pixel > 0) {
                                                    iA3 = iVar.a(pixel);
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            } else {
                                int i19 = l1Var5.h;
                                int i20 = l1Var5.i;
                                double d11 = l1Var5.f2722c;
                                double d12 = l1Var5.g;
                                Double.isNaN(d11);
                                Double.isNaN(d11);
                                Double.isNaN(d11);
                                Double.isNaN(d11);
                                int i21 = ((int) (d11 * d12)) + i19;
                                double d13 = l1Var5.f2723d;
                                Double.isNaN(d13);
                                Double.isNaN(d13);
                                Double.isNaN(d13);
                                Double.isNaN(d13);
                                int i22 = ((int) (d13 * d12)) + i20;
                                if (i12 >= i19 && i12 < i21 && i13 >= i20 && i13 < i22 && (l1Var3 = (dVar = iVar.q).f2471e) != null) {
                                    double d14 = i12 - l1Var3.h;
                                    double d15 = dVar.f2470d.g;
                                    Double.isNaN(d14);
                                    Double.isNaN(d14);
                                    Double.isNaN(d14);
                                    Double.isNaN(d14);
                                    int i23 = (int) (d14 / d15);
                                    double d16 = i13 - l1Var3.i;
                                    Double.isNaN(d16);
                                    Double.isNaN(d16);
                                    Double.isNaN(d16);
                                    Double.isNaN(d16);
                                    int pixel3 = l1Var3.a.getPixel(i23, (int) (d16 / d15)) & 16777215;
                                    if (pixel3 > 0) {
                                        iA3 = iVar.a(pixel3);
                                        if (iA3 >= 4 && iA3 < 16) {
                                            Log.e(EmuFunctionJni.LOG_TAG, "GET ERROR BUTTON INDEX!");
                                            iA3 = -1;
                                            break;
                                        }
                                    } else {
                                        it = iVar.o.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                iA3 = -1;
                                                break;
                                            }
                                            while (r7.hasNext()) {
                                                if (!fVar.i) {
                                                    l1Var = fVar.f2474d;
                                                    if (l1Var != null) {
                                                        zContains = false;
                                                    } else {
                                                        zContains = false;
                                                    }
                                                    if (!zContains) {
                                                        l1Var2 = fVar.f2475e;
                                                        if (l1Var2 != null) {
                                                            iA3 = fVar.g;
                                                            break;
                                                        }
                                                        double d17 = i12 - l1Var2.h;
                                                        double d18 = fVar.f2474d.g;
                                                        Double.isNaN(d17);
                                                        Double.isNaN(d17);
                                                        Double.isNaN(d17);
                                                        Double.isNaN(d17);
                                                        int i110 = (int) (d17 / d18);
                                                        double d19 = i13 - l1Var2.i;
                                                        Double.isNaN(d19);
                                                        Double.isNaN(d19);
                                                        Double.isNaN(d19);
                                                        Double.isNaN(d19);
                                                        pixel = l1Var2.a.getPixel(i110, (int) (d19 / d18)) & 16777215;
                                                        if (pixel > 0) {
                                                            iA3 = iVar.a(pixel);
                                                            break;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = iVar.o.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            iA3 = -1;
                                            break;
                                        }
                                        while (r7.hasNext()) {
                                            if (!fVar.i) {
                                                l1Var = fVar.f2474d;
                                                if (l1Var != null) {
                                                    zContains = false;
                                                } else {
                                                    zContains = false;
                                                }
                                                if (!zContains) {
                                                    l1Var2 = fVar.f2475e;
                                                    if (l1Var2 != null) {
                                                        iA3 = fVar.g;
                                                        break;
                                                    }
                                                    double d110 = i12 - l1Var2.h;
                                                    double d111 = fVar.f2474d.g;
                                                    Double.isNaN(d110);
                                                    Double.isNaN(d110);
                                                    Double.isNaN(d110);
                                                    Double.isNaN(d110);
                                                    int i111 = (int) (d110 / d111);
                                                    double d112 = i13 - l1Var2.i;
                                                    Double.isNaN(d112);
                                                    Double.isNaN(d112);
                                                    Double.isNaN(d112);
                                                    Double.isNaN(d112);
                                                    pixel = l1Var2.a.getPixel(i111, (int) (d112 / d111)) & 16777215;
                                                    if (pixel > 0) {
                                                        iA3 = iVar.a(pixel);
                                                        break;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            it = iVar.o.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    iA3 = -1;
                                    break;
                                }
                                for (d.c.a.l0.n.i.f fVar : it.next().g) {
                                    if (!fVar.i) {
                                        l1Var = fVar.f2474d;
                                        if (l1Var != null || fVar.j) {
                                            zContains = false;
                                        } else {
                                            zContains = l1Var.j.contains(i12, i13);
                                        }
                                        if (!zContains) {
                                            l1Var2 = fVar.f2475e;
                                            if (l1Var2 != null) {
                                                iA3 = fVar.g;
                                                break;
                                            }
                                            double d113 = i12 - l1Var2.h;
                                            double d114 = fVar.f2474d.g;
                                            Double.isNaN(d113);
                                            Double.isNaN(d113);
                                            Double.isNaN(d113);
                                            Double.isNaN(d113);
                                            int i112 = (int) (d113 / d114);
                                            double d115 = i13 - l1Var2.i;
                                            Double.isNaN(d115);
                                            Double.isNaN(d115);
                                            Double.isNaN(d115);
                                            Double.isNaN(d115);
                                            pixel = l1Var2.a.getPixel(i112, (int) (d115 / d114)) & 16777215;
                                            if (pixel > 0) {
                                                iA3 = iVar.a(pixel);
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                        i8 = -1;
                    } else {
                        i8 = -1;
                        iA3 = this.m.get(i11, -1);
                    }
                    d.c.a.l0.n.b bVar4 = this.k;
                    if (bVar4 != null && bVar4.H) {
                        if (iA3 != i8) {
                            bVar4.w[i11] = true;
                        } else {
                            bVar4.w[i11] = false;
                        }
                    }
                    SparseIntArray sparseIntArray = this.m;
                    if (z8) {
                        int i24 = sparseIntArray.get(i11, -1);
                        this.m.put(i11, iA3);
                        if (i24 != iA3) {
                            this.v[i11] = System.currentTimeMillis();
                            if (i24 != -1) {
                                if (!b(i24) || (i9 = this.p) == 0) {
                                    z4 = false;
                                    a(i24, z4);
                                } else {
                                    if (i9 == 1) {
                                        aVar2 = this.i;
                                        if (aVar2 != null) {
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                        }
                                        a(i24, z4);
                                    } else if (i9 == 2 && iA3 == -1) {
                                        Vibrator vibrator = this.y;
                                        if (vibrator != null) {
                                            vibrator.cancel();
                                            if (AppData.O) {
                                                this.y.vibrate(VibrationEffect.createWaveform(B, -1));
                                            } else {
                                                this.y.vibrate(B, -1);
                                            }
                                        }
                                        if (this.i != null) {
                                            d.c.a.v0.g.b();
                                            aVar2 = this.i;
                                            z4 = true;
                                        } else {
                                            z4 = true;
                                        }
                                        a(i24, z4);
                                    }
                                    aVar2.a(z4, i24);
                                    a(i24, z4);
                                }
                            }
                        }
                    } else {
                        sparseIntArray.delete(i11);
                    }
                    if (iA3 != -1) {
                        if (z8) {
                            a(iA3);
                        }
                        if (z8 || !b(iA3) || (i10 = this.p) == 0) {
                            if (iA3 < 20) {
                                a(iA3, z8);
                            } else if ((this.f2402c & 2) == 0) {
                                a(iA3, z8);
                                d.c.a.v0.g.b();
                                a aVar5 = this.i;
                                if (aVar5 != null) {
                                    aVar5.a(iA3, z8);
                                }
                            }
                        } else if (i10 == 1) {
                            if (j < 1000) {
                                aVar3 = this.i;
                                if (aVar3 != null) {
                                    z8 = false;
                                    aVar3.a(z8, iA3);
                                } else {
                                    z8 = false;
                                }
                            } else {
                                Vibrator vibrator2 = this.y;
                                if (vibrator2 != null) {
                                    vibrator2.cancel();
                                    if (AppData.O) {
                                        this.y.vibrate(VibrationEffect.createWaveform(B, -1));
                                    } else {
                                        this.y.vibrate(B, -1);
                                    }
                                }
                                if (this.i != null) {
                                    d.c.a.v0.g.b();
                                    aVar3 = this.i;
                                    z8 = true;
                                    aVar3.a(z8, iA3);
                                } else {
                                    z8 = true;
                                }
                            }
                            a(iA3, z8);
                        } else if (i10 == 2) {
                            aVar3 = this.i;
                            if (aVar3 != null) {
                                z8 = false;
                                aVar3.a(z8, iA3);
                            } else {
                                z8 = false;
                            }
                            a(iA3, z8);
                        }
                    }
                }
                if (zArr[i11]) {
                    int i25 = iArr[i11];
                    int i26 = iArr2[i11];
                    d.c.a.l0.n.i.a aVar6 = this.j.p;
                    if (aVar6 == null || !aVar6.n) {
                        point = null;
                    } else {
                        l1 l1Var6 = aVar6.f2456b;
                        int i27 = l1Var6.h;
                        double d20 = l1Var6.f2724e;
                        double d21 = l1Var6.g;
                        Double.isNaN(d20);
                        Double.isNaN(d20);
                        Double.isNaN(d20);
                        Double.isNaN(d20);
                        Double.isNaN(d20);
                        int i28 = i25 - (i27 + ((int) (d20 * d21)));
                        int i29 = l1Var6.i;
                        double d22 = l1Var6.f;
                        Double.isNaN(d22);
                        Double.isNaN(d22);
                        Double.isNaN(d22);
                        Double.isNaN(d22);
                        Double.isNaN(d22);
                        point = new Point(i28, i26 - (i29 + ((int) (d22 * d21))));
                    }
                    if (point == null) {
                        z = false;
                    } else {
                        int i30 = point.x;
                        int i31 = point.y;
                        float fSqrt = (float) Math.sqrt((i31 * i31) + (i30 * i30));
                        d.c.a.l0.n.i.a aVar7 = this.j.p;
                        if (aVar7 == null) {
                            z3 = false;
                        } else {
                            double d23 = fSqrt;
                            double d24 = aVar7.f2456b.g;
                            Double.isNaN(d23);
                            Double.isNaN(d23);
                            Double.isNaN(d23);
                            Double.isNaN(d23);
                            Double.isNaN(d23);
                            float f5 = (float) (d23 / d24);
                            if (f5 < aVar7.j || f5 >= aVar7.k + aVar7.l) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                        }
                        if (z3) {
                            this.x = i11;
                            d.c.a.l0.n.b bVar5 = this.k;
                            if (bVar5 != null) {
                                bVar5.w[i11] = true;
                            }
                        }
                        if (i11 == this.x) {
                            if (this.o) {
                                d.c.a.l0.n.i.a aVar8 = this.j.p;
                                if (aVar8 == null) {
                                    pointA = new Point(0, 0);
                                } else {
                                    double d25 = aVar8.k;
                                    double d26 = aVar8.f2456b.g;
                                    Double.isNaN(d25);
                                    Double.isNaN(d25);
                                    Double.isNaN(d25);
                                    Double.isNaN(d25);
                                    Double.isNaN(d25);
                                    pointA = q1.a(i30, i31, (int) (d25 * d26));
                                }
                                int i32 = pointA.x;
                                int i33 = pointA.y;
                                fSqrt = (float) Math.sqrt((i33 * i33) + (i32 * i32));
                                i31 = i33;
                                i30 = i32;
                            }
                            d.c.a.l0.n.i.a aVar9 = this.j.p;
                            if (aVar9 == null) {
                                fFloatValue = 0.0f;
                            } else {
                                double d27 = fSqrt;
                                double d28 = aVar9.f2456b.g;
                                Double.isNaN(d27);
                                Double.isNaN(d27);
                                Double.isNaN(d27);
                                Double.isNaN(d27);
                                Double.isNaN(d27);
                                int i34 = aVar9.j;
                                fFloatValue = ((Float) q1.a(Float.valueOf((((float) (d27 / d28)) - i34) / (aVar9.k - i34)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                            }
                            d.c.a.l0.a.c cVar4 = this.f2401b;
                            cVar4.f2409b = (i30 * fFloatValue) / fSqrt;
                            cVar4.f2410c = ((-fFloatValue) * i31) / fSqrt;
                            d.c.a.l0.n.i.a aVar10 = this.j.p;
                            if (aVar10 != null) {
                                Point point2 = aVar10.q;
                                double d29 = i30;
                                double d30 = aVar10.f2456b.g;
                                Double.isNaN(d29);
                                Double.isNaN(d29);
                                Double.isNaN(d29);
                                Double.isNaN(d29);
                                Double.isNaN(d29);
                                int i35 = (int) (d29 / d30);
                                double d31 = i31;
                                Double.isNaN(d31);
                                Double.isNaN(d31);
                                Double.isNaN(d31);
                                Double.isNaN(d31);
                                Double.isNaN(d31);
                                point2.set(i35, (int) (d31 / d30));
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        if (d.c.a.o0.c.s().b().w) {
                            z6 = true;
                        } else {
                            d.c.a.l0.n.i.a aVar11 = this.j.p;
                            Point point3 = aVar11 != null ? aVar11.q : null;
                            d.c.a.l0.n.i.a aVar12 = this.j.p;
                            int i36 = aVar12 != null ? aVar12.j : 0;
                            if (point3 != null && i36 != 0) {
                                if (point3.x > i36) {
                                    d.c.a.l0.a.c cVar5 = this.f2401b;
                                    if (cVar5.f2409b > 0.0f) {
                                        boolean[] zArr3 = cVar5.a;
                                        zArr3[3] = true;
                                        zArr3[2] = false;
                                        d.c.a.v0.g.b();
                                        z2 = false;
                                    } else if (point3.x < i36 * (-1)) {
                                        cVar = this.f2401b;
                                        if (cVar.f2409b < 0.0f) {
                                            boolean[] zArr4 = cVar.a;
                                            zArr4[2] = true;
                                            z2 = false;
                                            zArr4[3] = false;
                                            d.c.a.v0.g.b();
                                        } else {
                                            z2 = false;
                                            boolean[] zArr5 = this.f2401b.a;
                                            zArr5[2] = false;
                                            zArr5[3] = false;
                                        }
                                    } else {
                                        z2 = false;
                                        boolean[] zArr6 = this.f2401b.a;
                                        zArr6[2] = false;
                                        zArr6[3] = false;
                                    }
                                } else if (point3.x < i36 * (-1)) {
                                    cVar = this.f2401b;
                                    if (cVar.f2409b < 0.0f) {
                                        boolean[] zArr7 = cVar.a;
                                        zArr7[2] = true;
                                        z2 = false;
                                        zArr7[3] = false;
                                        d.c.a.v0.g.b();
                                    } else {
                                        z2 = false;
                                        boolean[] zArr8 = this.f2401b.a;
                                        zArr8[2] = false;
                                        zArr8[3] = false;
                                    }
                                } else {
                                    z2 = false;
                                    boolean[] zArr9 = this.f2401b.a;
                                    zArr9[2] = false;
                                    zArr9[3] = false;
                                }
                                if (point3.y > i36) {
                                    d.c.a.l0.a.c cVar6 = this.f2401b;
                                    if (cVar6.f2410c < 0.0f) {
                                        boolean[] zArr10 = cVar6.a;
                                        zArr10[1] = true;
                                        zArr10[z2 ? 1 : 0] = z2;
                                    } else {
                                        if (point3.y < i36 * (-1)) {
                                            cVar2 = this.f2401b;
                                            if (cVar2.f2410c > 0.0f) {
                                                boolean[] zArr11 = cVar2.a;
                                                zArr11[0] = true;
                                                zArr11[1] = false;
                                            }
                                        }
                                        boolean[] zArr12 = this.f2401b.a;
                                        zArr12[0] = false;
                                        zArr12[1] = false;
                                    }
                                    d.c.a.v0.g.b();
                                } else {
                                    if (point3.y < i36 * (-1)) {
                                        cVar2 = this.f2401b;
                                        if (cVar2.f2410c > 0.0f) {
                                            boolean[] zArr13 = cVar2.a;
                                            zArr13[0] = true;
                                            zArr13[1] = false;
                                            d.c.a.v0.g.b();
                                        }
                                    }
                                    boolean[] zArr14 = this.f2401b.a;
                                    zArr14[0] = false;
                                    zArr14[1] = false;
                                }
                                a aVar13 = this.i;
                                if (aVar13 != null) {
                                    d.c.a.l0.a.c cVar7 = this.f2401b;
                                    aVar13.a(cVar7.f2409b, cVar7.f2410c);
                                }
                                d.c.a.l0.a.c cVar8 = this.f2401b;
                                cVar8.f2409b = 0.0f;
                                cVar8.f2410c = 0.0f;
                            }
                        }
                    }
                }
            }
            if (i11 != this.x && (bVar = this.k) != null && bVar.H) {
                boolean z9 = zArr[i11];
                int i37 = iArr[i11];
                int i38 = iArr2[i11];
                boolean z10 = this.A;
                boolean zContains2 = bVar.C.contains(i37, i38);
                boolean zContains3 = bVar.D.contains(i37, i38);
                if (!bVar.H || bVar.w[i11] || !z9 || (!zContains2 && !zContains3)) {
                    bVar.t[i11] = -1;
                    bVar.u[i11] = -1;
                    bVar.x[i11] = -1;
                    if (i11 == bVar.m) {
                        PointF pointF2 = bVar.y;
                        pointF2.x = 0.0f;
                        pointF2.y = 0.0f;
                        bVar.z = 0.0f;
                        bVar.A = -1;
                        c3 = 0;
                        bVar.B = 0;
                        bVar.m = -1;
                        c2 = 1;
                        bVar.i = true;
                    } else {
                        c2 = 1;
                        c3 = 0;
                    }
                    bVar.F[c3].a();
                    bVar.F[c2].a();
                } else if (!z9 || (bVar.t[i11] >= 0 && bVar.u[i11] >= 0)) {
                    if (System.currentTimeMillis() - bVar.v[i11] >= 16) {
                        float f6 = i37 - bVar.t[i11];
                        float f7 = i38 - bVar.u[i11];
                        float fA = bVar.F[0].a(f6);
                        float fA2 = bVar.F[1].a(f7);
                        int iRound = Math.round((float) Math.sqrt((fA2 * fA2) + (fA * fA)));
                        if (zContains2 && bVar.f2439b) {
                            if (iRound <= bVar.k) {
                                bVar.v[i11] = System.currentTimeMillis();
                            } else {
                                if (zContains2) {
                                    i7 = bVar.m;
                                    if (i7 < 0) {
                                        bVar.m = i11;
                                    } else if (i7 != i11) {
                                        bVar.t[i11] = i37;
                                        bVar.u[i11] = i38;
                                    }
                                    if (bVar.f2439b) {
                                        f2 = iRound;
                                        if (f2 >= bVar.k) {
                                            if (bVar.f2441d) {
                                                iA2 = bVar.a(fA, fA2, true);
                                                if (iA2 != bVar.A) {
                                                    bVar.B = iRound;
                                                    bVar.A = iA2;
                                                } else if (iRound > bVar.B) {
                                                    bVar.B = iRound;
                                                }
                                                if (bVar.f2440c) {
                                                    pointF = new PointF();
                                                    if (Math.abs(fA) > bVar.g) {
                                                        pointF.x = 0.0f;
                                                        fAbs3 = (fA2 / Math.abs(fA2)) * f2;
                                                        pointF.y = fAbs3;
                                                    } else if (Math.abs(fA2) <= bVar.g) {
                                                        pointF.y = 0.0f;
                                                        pointF.x = (fA / Math.abs(fA)) * f2;
                                                    } else {
                                                        fAbs4 = Math.abs(fA2) / Math.abs(fA);
                                                        fAbs5 = Math.abs(fA2);
                                                        bVar.s = fAbs5;
                                                        if (fAbs5 < bVar.r) {
                                                            if (fAbs4 < bVar.n) {
                                                            }
                                                            if (fAbs4 < bVar.p) {
                                                            }
                                                            if (fAbs4 >= bVar.r) {
                                                            }
                                                            pointF = null;
                                                        } else {
                                                            pointF = null;
                                                        }
                                                    }
                                                    if (pointF != null) {
                                                        f3 = (int) pointF.x;
                                                        f4 = (int) pointF.y;
                                                    }
                                                } else {
                                                    f3 = fA;
                                                    f4 = fA2;
                                                }
                                                float f8 = bVar.k;
                                                float fFloatValue2 = ((Float) q1.a(Float.valueOf((f2 - f8) / (bVar.j - f8)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                                                bVar.z = fFloatValue2;
                                                PointF pointF3 = bVar.y;
                                                pointF3.x = (f3 * fFloatValue2) / f2;
                                                pointF3.y = ((-fFloatValue2) * f4) / f2;
                                            } else {
                                                if (bVar.f2440c) {
                                                    pointF = new PointF();
                                                    if (Math.abs(fA) > bVar.g) {
                                                        pointF.x = 0.0f;
                                                        fAbs3 = (fA2 / Math.abs(fA2)) * f2;
                                                        pointF.y = fAbs3;
                                                    } else if (Math.abs(fA2) <= bVar.g) {
                                                        pointF.y = 0.0f;
                                                        pointF.x = (fA / Math.abs(fA)) * f2;
                                                    } else {
                                                        fAbs4 = Math.abs(fA2) / Math.abs(fA);
                                                        fAbs5 = Math.abs(fA2);
                                                        bVar.s = fAbs5;
                                                        if (fAbs5 < bVar.r) {
                                                            if (fAbs4 < bVar.n) {
                                                            }
                                                            if (fAbs4 < bVar.p) {
                                                            }
                                                            if (fAbs4 >= bVar.r) {
                                                            }
                                                            pointF = null;
                                                        } else {
                                                            pointF = null;
                                                        }
                                                    }
                                                    if (pointF != null) {
                                                        f3 = (int) pointF.x;
                                                        f4 = (int) pointF.y;
                                                    }
                                                } else {
                                                    f3 = fA;
                                                    f4 = fA2;
                                                }
                                                float f9 = bVar.k;
                                                float fFloatValue3 = ((Float) q1.a(Float.valueOf((f2 - f9) / (bVar.j - f9)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                                                bVar.z = fFloatValue3;
                                                PointF pointF4 = bVar.y;
                                                pointF4.x = (f3 * fFloatValue3) / f2;
                                                pointF4.y = ((-fFloatValue3) * f4) / f2;
                                            }
                                        }
                                        iA = -1;
                                    } else {
                                        iA = bVar.a(fA, fA2, z10);
                                        if (iA > 0) {
                                            bVar.x[i11] = iA;
                                        }
                                    }
                                    bVar.i = true;
                                } else {
                                    iA = -1;
                                }
                                if (zContains3) {
                                    if (i11 == bVar.m) {
                                        bVar.t[i11] = i37;
                                        bVar.u[i11] = i38;
                                    } else {
                                        if (Math.abs(fA) <= bVar.g) {
                                            if (fA2 < 0.0f) {
                                                i6 = 12;
                                            } else {
                                                i6 = 11;
                                            }
                                        } else if (Math.abs(fA2) <= bVar.g) {
                                            fAbs = Math.abs(fA2) / Math.abs(fA);
                                            fAbs2 = Math.abs(fA2);
                                            bVar.s = fAbs2;
                                            if (fAbs2 < bVar.r) {
                                                f = 0.0f;
                                                if (fA <= 0.0f) {
                                                    if (fA >= f) {
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    } else if (fA2 >= f) {
                                                        if (fAbs < bVar.n) {
                                                        }
                                                        if (fAbs < bVar.p) {
                                                        }
                                                        if (fAbs < bVar.r) {
                                                        }
                                                    } else {
                                                        f = 0.0f;
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    }
                                                } else if (fA2 >= 0.0f) {
                                                    if (fAbs < bVar.n) {
                                                    }
                                                    if (fAbs < bVar.p) {
                                                    }
                                                    if (fAbs < bVar.r) {
                                                    }
                                                } else {
                                                    f = 0.0f;
                                                    if (fA >= f) {
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    } else if (fA2 >= f) {
                                                        if (fAbs < bVar.n) {
                                                        }
                                                        if (fAbs < bVar.p) {
                                                        }
                                                        if (fAbs < bVar.r) {
                                                        }
                                                    } else {
                                                        f = 0.0f;
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i6 = -1;
                                        } else if (fA < 0.0f) {
                                            i6 = 10;
                                        } else {
                                            i6 = 9;
                                        }
                                        if (i6 > 0) {
                                            bVar.x[i11] = i6;
                                        }
                                        iA = i6;
                                    }
                                }
                                bVar.t[i11] = i37;
                                bVar.u[i11] = i38;
                                bVar.v[i11] = System.currentTimeMillis();
                                i2 = -1;
                                if (iA != -1) {
                                    bVar.G = iA;
                                }
                                i3 = bVar.a.get(iA, -1);
                            }
                        } else if (iRound <= bVar.f) {
                            bVar.v[i11] = System.currentTimeMillis();
                        } else {
                            if (zContains2) {
                                i7 = bVar.m;
                                if (i7 < 0) {
                                    bVar.m = i11;
                                } else if (i7 != i11) {
                                    bVar.t[i11] = i37;
                                    bVar.u[i11] = i38;
                                }
                                if (bVar.f2439b) {
                                    iA = bVar.a(fA, fA2, z10);
                                    if (iA > 0) {
                                        bVar.x[i11] = iA;
                                    }
                                } else {
                                    f2 = iRound;
                                    if (f2 >= bVar.k) {
                                        if (bVar.f2441d) {
                                            if (bVar.f2440c) {
                                                pointF = new PointF();
                                                if (Math.abs(fA) > bVar.g) {
                                                    pointF.x = 0.0f;
                                                    fAbs3 = (fA2 / Math.abs(fA2)) * f2;
                                                    pointF.y = fAbs3;
                                                } else if (Math.abs(fA2) <= bVar.g) {
                                                    pointF.y = 0.0f;
                                                    pointF.x = (fA / Math.abs(fA)) * f2;
                                                } else {
                                                    fAbs4 = Math.abs(fA2) / Math.abs(fA);
                                                    fAbs5 = Math.abs(fA2);
                                                    bVar.s = fAbs5;
                                                    if (fAbs5 < bVar.r) {
                                                        pointF = null;
                                                    } else if (fAbs4 < bVar.n && fAbs4 < bVar.o) {
                                                        pointF.x = (fA / Math.abs(fA)) * f2;
                                                        fAbs3 = 0.0f;
                                                        pointF.y = fAbs3;
                                                    } else if (fAbs4 < bVar.p && fAbs4 < bVar.q) {
                                                        pointF.x = (fA / Math.abs(fA)) * f2 * bVar.l;
                                                        pointF.y = Math.abs(pointF.x) * (fA2 / Math.abs(fA2));
                                                    } else if (fAbs4 >= bVar.r || fAbs4 >= bVar.s) {
                                                        pointF = null;
                                                    } else {
                                                        pointF.x = 0.0f;
                                                        fAbs3 = (fA2 / Math.abs(fA2)) * f2;
                                                        pointF.y = fAbs3;
                                                    }
                                                }
                                                if (pointF != null) {
                                                    f3 = (int) pointF.x;
                                                    f4 = (int) pointF.y;
                                                }
                                            } else {
                                                f3 = fA;
                                                f4 = fA2;
                                            }
                                            float f10 = bVar.k;
                                            float fFloatValue4 = ((Float) q1.a(Float.valueOf((f2 - f10) / (bVar.j - f10)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                                            bVar.z = fFloatValue4;
                                            PointF pointF5 = bVar.y;
                                            pointF5.x = (f3 * fFloatValue4) / f2;
                                            pointF5.y = ((-fFloatValue4) * f4) / f2;
                                        } else {
                                            iA2 = bVar.a(fA, fA2, true);
                                            if (iA2 != bVar.A) {
                                                bVar.B = iRound;
                                                bVar.A = iA2;
                                            } else if (iRound > bVar.B) {
                                                bVar.B = iRound;
                                            }
                                            if (bVar.f2440c) {
                                                pointF = new PointF();
                                                if (Math.abs(fA) > bVar.g) {
                                                    pointF.x = 0.0f;
                                                    fAbs3 = (fA2 / Math.abs(fA2)) * f2;
                                                    pointF.y = fAbs3;
                                                } else if (Math.abs(fA2) <= bVar.g) {
                                                    pointF.y = 0.0f;
                                                    pointF.x = (fA / Math.abs(fA)) * f2;
                                                } else {
                                                    fAbs4 = Math.abs(fA2) / Math.abs(fA);
                                                    fAbs5 = Math.abs(fA2);
                                                    bVar.s = fAbs5;
                                                    if (fAbs5 < bVar.r) {
                                                        if (fAbs4 < bVar.n) {
                                                        }
                                                        if (fAbs4 < bVar.p) {
                                                        }
                                                        if (fAbs4 >= bVar.r) {
                                                        }
                                                        pointF = null;
                                                    } else {
                                                        pointF = null;
                                                    }
                                                }
                                                if (pointF != null) {
                                                    f3 = (int) pointF.x;
                                                    f4 = (int) pointF.y;
                                                }
                                            } else {
                                                f3 = fA;
                                                f4 = fA2;
                                            }
                                            float f11 = bVar.k;
                                            float fFloatValue5 = ((Float) q1.a(Float.valueOf((f2 - f11) / (bVar.j - f11)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                                            bVar.z = fFloatValue5;
                                            PointF pointF6 = bVar.y;
                                            pointF6.x = (f3 * fFloatValue5) / f2;
                                            pointF6.y = ((-fFloatValue5) * f4) / f2;
                                        }
                                    }
                                    iA = -1;
                                }
                                bVar.i = true;
                            } else {
                                iA = -1;
                            }
                            if (zContains3) {
                                if (i11 == bVar.m) {
                                    bVar.t[i11] = i37;
                                    bVar.u[i11] = i38;
                                } else {
                                    if (Math.abs(fA) <= bVar.g) {
                                        if (fA2 < 0.0f) {
                                            i6 = 12;
                                        } else {
                                            i6 = 11;
                                        }
                                    } else if (Math.abs(fA2) <= bVar.g) {
                                        try {
                                            fAbs = Math.abs(fA2) / Math.abs(fA);
                                            fAbs2 = Math.abs(fA2);
                                            bVar.s = fAbs2;
                                            if (fAbs2 < bVar.r) {
                                                f = 0.0f;
                                                if (fA <= 0.0f) {
                                                    if (fA >= f) {
                                                        if (fA < f || fA2 <= f) {
                                                            if (fAbs < bVar.n && fAbs < bVar.o) {
                                                                i6 = 9;
                                                            } else if (fAbs < bVar.p && fAbs < bVar.q) {
                                                                i6 = 15;
                                                            } else if (fAbs < bVar.r && fAbs < bVar.s) {
                                                                i6 = 11;
                                                            }
                                                        } else if (fAbs >= bVar.n && fAbs < bVar.o) {
                                                            i6 = 10;
                                                        } else if (fAbs >= bVar.p && fAbs < bVar.q) {
                                                            i6 = 13;
                                                        } else if (fAbs >= bVar.r && fAbs < bVar.s) {
                                                            i6 = 11;
                                                        }
                                                    } else if (fA2 >= f) {
                                                        f = 0.0f;
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    } else if (fAbs < bVar.n && fAbs < bVar.o) {
                                                        i6 = 10;
                                                    } else if (fAbs < bVar.p && fAbs < bVar.q) {
                                                        i6 = 16;
                                                    } else if (fAbs < bVar.r && fAbs < bVar.s) {
                                                        i6 = 12;
                                                    }
                                                } else if (fA2 >= 0.0f) {
                                                    f = 0.0f;
                                                    if (fA >= f) {
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    } else if (fA2 >= f) {
                                                        if (fAbs < bVar.n) {
                                                        }
                                                        if (fAbs < bVar.p) {
                                                        }
                                                        if (fAbs < bVar.r) {
                                                        }
                                                    } else {
                                                        f = 0.0f;
                                                        if (fA < f) {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        } else {
                                                            if (fAbs < bVar.n) {
                                                            }
                                                            if (fAbs < bVar.p) {
                                                            }
                                                            if (fAbs < bVar.r) {
                                                            }
                                                        }
                                                    }
                                                } else if (fAbs < bVar.n && fAbs < bVar.o) {
                                                    i6 = 9;
                                                } else if (fAbs < bVar.p && fAbs < bVar.q) {
                                                    i6 = 14;
                                                } else if (fAbs < bVar.r && fAbs < bVar.s) {
                                                    i6 = 12;
                                                }
                                            }
                                        } catch (Exception unused) {
                                        }
                                        i6 = -1;
                                    } else if (fA < 0.0f) {
                                        i6 = 10;
                                    } else {
                                        i6 = 9;
                                    }
                                    if (i6 > 0) {
                                        bVar.x[i11] = i6;
                                    }
                                    iA = i6;
                                }
                            }
                            bVar.t[i11] = i37;
                            bVar.u[i11] = i38;
                            bVar.v[i11] = System.currentTimeMillis();
                            i2 = -1;
                            if (iA != -1) {
                                bVar.G = iA;
                            }
                            i3 = bVar.a.get(iA, -1);
                        }
                    }
                    if (i3 != i2) {
                        i5 = this.n.get(i11, i2);
                        if (i5 >= 0 && i5 != i3) {
                            a(i5, false);
                        }
                        a(i3);
                        a(i3, true);
                        this.n.put(i11, i3);
                    } else {
                        if (zArr[i11] && (i4 = this.n.get(i11, -1)) >= 0) {
                            a(i4, false);
                            this.n.delete(i11);
                        }
                        bVar2 = this.k;
                        if (!bVar2.f2439b && bVar2.i) {
                            PointF pointF7 = bVar2.y;
                            d.c.a.l0.a.c cVar9 = this.f2401b;
                            cVar9.f2409b = pointF7.x;
                            cVar9.f2410c = pointF7.y;
                            z6 = true;
                        }
                    }
                    bVar2 = this.k;
                    if (!bVar2.f2439b) {
                    }
                } else {
                    bVar.t[i11] = i37;
                    bVar.u[i11] = i38;
                    bVar.v[i11] = System.currentTimeMillis();
                }
                i3 = -1;
                i2 = -1;
                if (i3 != i2) {
                    i5 = this.n.get(i11, i2);
                    if (i5 >= 0) {
                        a(i5, false);
                    }
                    a(i3);
                    a(i3, true);
                    this.n.put(i11, i3);
                } else {
                    if (zArr[i11]) {
                    }
                    bVar2 = this.k;
                    if (!bVar2.f2439b) {
                    }
                }
                bVar2 = this.k;
                if (!bVar2.f2439b) {
                }
            }
            i11++;
            z5 = false;
        }
        if (!this.z && (this.f2402c & 1) == 0) {
            a();
        }
        if (z6 && (aVar = this.i) != null) {
            d.c.a.l0.a.c cVar10 = this.f2401b;
            aVar.a(cVar10.f2409b, cVar10.f2410c);
        }
        a aVar14 = this.i;
        if (aVar14 != null) {
            aVar14.a(this.f2401b.a);
        }
    }

    public final boolean b(int i) {
        Set<Integer> set = this.q;
        return set != null && set.contains(Integer.valueOf(i));
    }

    @Override // android.view.View.OnTouchListener
    @TargetApi(9)
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int i = action & 255;
        if (i < 3) {
            d.c.a.l0.m.b bVar = this.l;
            if (bVar != null && (bVar.h || bVar.i)) {
                d.c.a.l0.m.b bVar2 = this.l;
                if (bVar2 == null) {
                    throw null;
                }
                if (AppData.E) {
                    bVar2.new a().onGenericMotion(null, motionEvent);
                }
            }
            a aVar = this.i;
            if (aVar != null && aVar.b(i, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (i == 0) {
            for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                int pointerId = motionEvent.getPointerId(i2);
                this.v[pointerId] = System.currentTimeMillis();
                this.s[pointerId] = true;
            }
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (i == 1 || i == 3) {
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                int pointerId2 = motionEvent.getPointerId(i3);
                this.w[pointerId2] = System.currentTimeMillis() - this.v[pointerId2];
                this.s[pointerId2] = false;
            }
            a aVar3 = this.i;
            if (aVar3 != null) {
                aVar3.a(i, (int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (i == 5) {
            int pointerId3 = motionEvent.getPointerId(action >> 8);
            this.v[pointerId3] = System.currentTimeMillis();
            this.s[pointerId3] = true;
        } else if (i == 6) {
            int pointerId4 = motionEvent.getPointerId(action >> 8);
            this.w[pointerId4] = System.currentTimeMillis() - this.v[pointerId4];
            this.s[pointerId4] = false;
        }
        int i4 = -1;
        for (int i5 = 0; i5 < motionEvent.getPointerCount(); i5++) {
            int pointerId5 = motionEvent.getPointerId(i5);
            if (pointerId5 > i4) {
                i4 = pointerId5;
            }
            if (this.s[pointerId5]) {
                this.t[pointerId5] = (int) motionEvent.getX(i5);
                this.u[pointerId5] = (int) motionEvent.getY(i5);
            }
        }
        a(this.s, this.t, this.u, this.w, i4);
        return true;
    }
}
