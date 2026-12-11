package c.s.d;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class y {
    public final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1446b = new a();

    public static class a {
        public int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1450e;

        public int a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        public boolean a() {
            int i = this.a;
            if ((i & 7) != 0 && (i & (a(this.f1449d, this.f1447b) << 0)) == 0) {
                return false;
            }
            int i2 = this.a;
            if ((i2 & 112) != 0 && (i2 & (a(this.f1449d, this.f1448c) << 4)) == 0) {
                return false;
            }
            int i3 = this.a;
            if ((i3 & 1792) != 0 && (i3 & (a(this.f1450e, this.f1447b) << 8)) == 0) {
                return false;
            }
            int i4 = this.a;
            return (i4 & 28672) == 0 || (i4 & (a(this.f1450e, this.f1448c) << 12)) != 0;
        }
    }

    public interface b {
        int a();

        int a(View view);

        View a(int i);

        int b();

        int b(View view);
    }

    public y(b bVar) {
        this.a = bVar;
    }

    public View a(int i, int i2, int i3, int i4) {
        int iB = this.a.b();
        int iA = this.a.a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewA = this.a.a(i);
            int iB2 = this.a.b(viewA);
            int iA2 = this.a.a(viewA);
            a aVar = this.f1446b;
            aVar.f1447b = iB;
            aVar.f1448c = iA;
            aVar.f1449d = iB2;
            aVar.f1450e = iA2;
            if (i3 != 0) {
                aVar.a = 0;
                aVar.a = i3 | 0;
                if (aVar.a()) {
                    return viewA;
                }
            }
            if (i4 != 0) {
                a aVar2 = this.f1446b;
                aVar2.a = 0;
                aVar2.a = i4 | 0;
                if (aVar2.a()) {
                    view = viewA;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean a(View view, int i) {
        a aVar = this.f1446b;
        int iB = this.a.b();
        int iA = this.a.a();
        int iB2 = this.a.b(view);
        int iA2 = this.a.a(view);
        aVar.f1447b = iB;
        aVar.f1448c = iA;
        aVar.f1449d = iB2;
        aVar.f1450e = iA2;
        if (i == 0) {
            return false;
        }
        a aVar2 = this.f1446b;
        aVar2.a = 0;
        aVar2.a = 0 | i;
        return aVar2.a();
    }
}
