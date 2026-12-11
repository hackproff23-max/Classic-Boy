package c.h.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final c.h.j.d a = new C0026e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.h.j.d f1055b = new C0026e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c.h.j.d f1056c = new C0026e(b.a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.h.j.d f1057d = new C0026e(b.a, true);

    public static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f1058b = new a(true);
        public final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // c.h.j.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.a) {
                        return 1;
                    }
                    i++;
                } else if (this.a) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.a ? 1 : 0;
            }
            return 2;
        }
    }

    public static class b implements c {
        public static final b a = new b();

        @Override // c.h.j.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iB = 2;
            while (i < i3 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iB;
        }
    }

    public interface c {
        int a(CharSequence charSequence, int i, int i2);
    }

    public static abstract class d implements c.h.j.d {
        public final c a;

        public d(c cVar) {
            this.a = cVar;
        }

        public abstract boolean a();

        public boolean a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            c cVar = this.a;
            if (cVar == null) {
                return a();
            }
            int iA = cVar.a(charSequence, i, i2);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c.h.j.e$e, reason: collision with other inner class name */
    public static class C0026e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1059b;

        public C0026e(c cVar, boolean z) {
            super(cVar);
            this.f1059b = z;
        }

        @Override // c.h.j.e.d
        public boolean a() {
            return this.f1059b;
        }
    }

    static {
        a aVar = a.f1058b;
    }

    public static int a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    public static int b(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
