package c.m.n;

import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.util.RuntimeHttpUtils;

/* JADX INFO: loaded from: classes.dex */
public class a0 {
    public int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1263b = new a("vertical");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f1265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f1266e;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1269d;
        public int i;
        public int j;
        public int k;
        public boolean l;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1270e = 2;
        public int f = 3;
        public int g = 0;
        public float h = 50.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1267b = RecyclerView.UNDEFINED_DURATION;
        public int a = Integer.MAX_VALUE;

        public a(String str) {
        }

        public final int a() {
            if (this.l) {
                int i = this.g;
                int i2 = i >= 0 ? this.i - i : -i;
                float f = this.h;
                return f != -1.0f ? i2 - ((int) ((this.i * f) / 100.0f)) : i2;
            }
            int i3 = this.g;
            if (i3 < 0) {
                i3 += this.i;
            }
            float f2 = this.h;
            return f2 != -1.0f ? i3 + ((int) ((this.i * f2) / 100.0f)) : i3;
        }

        public final int a(int i) {
            int i2;
            int i3;
            int i4 = this.i;
            int iA = a();
            boolean zD = d();
            boolean zC = c();
            if (!zD) {
                int i5 = iA - this.j;
                if (this.l ? (this.f & 2) != 0 : (this.f & 1) != 0) {
                    int i6 = this.f1267b;
                    if (i - i6 <= i5) {
                        int i7 = i6 - this.j;
                        return (zC || i7 <= (i3 = this.f1268c)) ? i7 : i3;
                    }
                }
            }
            if (!zC) {
                int i8 = (i4 - iA) - this.k;
                if (this.l ? (this.f & 1) != 0 : (this.f & 2) != 0) {
                    int i9 = this.a;
                    if (i9 - i <= i8) {
                        int i10 = i9 - (i4 - this.k);
                        return (zD || i10 >= (i2 = this.f1269d)) ? i10 : i2;
                    }
                }
            }
            return i - iA;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0068  */
        /* JADX WARN: Code duplicated, block: B:51:0x008a  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            r3 = r5.f1267b - r5.j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
        
            r5.f1268c = (r5.a - r5.j) - r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(int r6, int r7, int r8, int r9) {
            /*
                r5 = this;
                r5.f1267b = r6
                r5.a = r7
                int r6 = r5.b()
                int r7 = r5.a()
                boolean r0 = r5.d()
                boolean r1 = r5.c()
                r2 = 1
                if (r0 != 0) goto L31
                boolean r3 = r5.l
                if (r3 != 0) goto L21
                int r3 = r5.f
                r3 = r3 & r2
                if (r3 == 0) goto L2d
                goto L27
            L21:
                int r3 = r5.f
                r3 = r3 & 2
                if (r3 == 0) goto L2d
            L27:
                int r3 = r5.f1267b
                int r4 = r5.j
                int r3 = r3 - r4
                goto L2f
            L2d:
                int r3 = r8 - r7
            L2f:
                r5.f1269d = r3
            L31:
                if (r1 != 0) goto L50
                boolean r3 = r5.l
                if (r3 != 0) goto L3e
                int r3 = r5.f
                r3 = r3 & 2
                if (r3 == 0) goto L4c
                goto L43
            L3e:
                int r3 = r5.f
                r3 = r3 & r2
                if (r3 == 0) goto L4c
            L43:
                int r3 = r5.a
                int r4 = r5.j
                int r3 = r3 - r4
                int r3 = r3 - r6
                r5.f1268c = r3
                goto L50
            L4c:
                int r6 = r9 - r7
                r5.f1268c = r6
            L50:
                if (r1 != 0) goto Lbd
                if (r0 != 0) goto Lbd
                boolean r6 = r5.l
                r0 = 0
                if (r6 != 0) goto L7b
                int r6 = r5.f
                r1 = r6 & 1
                if (r1 == 0) goto L6c
                int r6 = r5.f1270e
                r6 = r6 & r2
                if (r6 == 0) goto L65
                goto L66
            L65:
                r2 = 0
            L66:
                if (r2 == 0) goto Lb3
            L68:
                int r6 = r5.f1269d
                int r9 = r9 - r7
                goto Lad
            L6c:
                r6 = r6 & 2
                if (r6 == 0) goto Lbd
                int r6 = r5.f1270e
                r6 = r6 & 2
                if (r6 == 0) goto L77
                goto L78
            L77:
                r2 = 0
            L78:
                if (r2 == 0) goto L93
                goto L8a
            L7b:
                int r6 = r5.f
                r1 = r6 & 1
                if (r1 == 0) goto L9e
                int r6 = r5.f1270e
                r6 = r6 & r2
                if (r6 == 0) goto L87
                goto L88
            L87:
                r2 = 0
            L88:
                if (r2 == 0) goto L93
            L8a:
                int r6 = r5.f1268c
                int r8 = r8 - r7
                int r6 = java.lang.Math.max(r6, r8)
                r5.f1268c = r6
            L93:
                int r6 = r5.f1269d
                int r7 = r5.f1268c
                int r6 = java.lang.Math.min(r6, r7)
                r5.f1269d = r6
                goto Lbd
            L9e:
                r6 = r6 & 2
                if (r6 == 0) goto Lbd
                int r6 = r5.f1270e
                r6 = r6 & 2
                if (r6 == 0) goto La9
                goto Laa
            La9:
                r2 = 0
            Laa:
                if (r2 == 0) goto Lb3
                goto L68
            Lad:
                int r6 = java.lang.Math.min(r6, r9)
                r5.f1269d = r6
            Lb3:
                int r6 = r5.f1269d
                int r7 = r5.f1268c
                int r6 = java.lang.Math.max(r6, r7)
                r5.f1268c = r6
            Lbd:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c.m.n.a0.a.a(int, int, int, int):void");
        }

        public final int b() {
            return (this.i - this.j) - this.k;
        }

        public final boolean c() {
            return this.a == Integer.MAX_VALUE;
        }

        public final boolean d() {
            return this.f1267b == Integer.MIN_VALUE;
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a(" min:");
            sbA.append(this.f1267b);
            sbA.append(RuntimeHttpUtils.SPACE);
            sbA.append(this.f1269d);
            sbA.append(" max:");
            sbA.append(this.a);
            sbA.append(RuntimeHttpUtils.SPACE);
            sbA.append(this.f1268c);
            return sbA.toString();
        }
    }

    public a0() {
        a aVar = new a("horizontal");
        this.f1264c = aVar;
        this.f1265d = aVar;
        this.f1266e = this.f1263b;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("horizontal=");
        sbA.append(this.f1264c);
        sbA.append("; vertical=");
        sbA.append(this.f1263b);
        return sbA.toString();
    }
}
