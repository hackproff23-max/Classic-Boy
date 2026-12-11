package c.f.a.h;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC0019c f887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f888d;
    public int h;
    public c.f.a.g i;
    public j a = new j(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f889e = 0;
    public int f = -1;
    public b g = b.NONE;

    public enum a {
        RELAXED,
        STRICT
    }

    public enum b {
        NONE,
        STRONG,
        WEAK
    }

    /* JADX INFO: renamed from: c.f.a.h.c$c, reason: collision with other inner class name */
    public enum EnumC0019c {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, EnumC0019c enumC0019c) {
        a aVar = a.RELAXED;
        this.h = 0;
        this.f886b = dVar;
        this.f887c = enumC0019c;
    }

    public int a() {
        c cVar;
        if (this.f886b.Y == 8) {
            return 0;
        }
        int i = this.f;
        return (i <= -1 || (cVar = this.f888d) == null || cVar.f886b.Y != 8) ? this.f889e : i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:47:0x0073 A[PHI: r2
      0x0073: PHI (r2v8 boolean) = (r2v4 boolean), (r2v11 boolean) binds: [B:56:0x0085, B:42:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean a(c cVar, int i, int i2, b bVar, int i3, boolean z) {
        boolean z2;
        boolean z3;
        if (cVar == null) {
            this.f888d = null;
            this.f889e = 0;
            this.f = -1;
            this.g = b.NONE;
            this.h = 2;
            return true;
        }
        if (!z) {
            EnumC0019c enumC0019c = cVar.f887c;
            EnumC0019c enumC0019c2 = this.f887c;
            if (enumC0019c == enumC0019c2) {
                if (enumC0019c2 == EnumC0019c.BASELINE) {
                    if (cVar.f886b.Q > 0) {
                        if (!(this.f886b.Q > 0)) {
                        }
                    }
                    z3 = false;
                }
                z3 = true;
            } else {
                switch (enumC0019c2) {
                    case NONE:
                    case BASELINE:
                    case CENTER_X:
                    case CENTER_Y:
                        z3 = false;
                        break;
                    case LEFT:
                    case RIGHT:
                        z2 = enumC0019c == EnumC0019c.LEFT || enumC0019c == EnumC0019c.RIGHT;
                        if (!(cVar.f886b instanceof g)) {
                            z3 = z2;
                        } else if (z2 || enumC0019c == EnumC0019c.CENTER_X) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        z2 = enumC0019c == EnumC0019c.TOP || enumC0019c == EnumC0019c.BOTTOM;
                        if (!(cVar.f886b instanceof g)) {
                            z3 = z2;
                        } else if (z2 || enumC0019c == EnumC0019c.CENTER_Y) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        break;
                    case CENTER:
                        if (enumC0019c == EnumC0019c.BASELINE || enumC0019c == EnumC0019c.CENTER_X || enumC0019c == EnumC0019c.CENTER_Y) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        break;
                    default:
                        throw new AssertionError(this.f887c.name());
                }
            }
            if (!z3) {
                return false;
            }
        }
        this.f888d = cVar;
        if (i > 0) {
            this.f889e = i;
        } else {
            this.f889e = 0;
        }
        this.f = i2;
        this.g = bVar;
        this.h = i3;
        return true;
    }

    public boolean b() {
        return this.f888d != null;
    }

    public void c() {
        this.f888d = null;
        this.f889e = 0;
        this.f = -1;
        this.g = b.STRONG;
        this.h = 0;
        a aVar = a.RELAXED;
        this.a.e();
    }

    public void d() {
        c.f.a.g gVar = this.i;
        if (gVar == null) {
            this.i = new c.f.a.g(c.f.a.g.a.UNRESTRICTED);
        } else {
            gVar.a();
        }
    }

    public String toString() {
        return this.f886b.Z + ":" + this.f887c.toString();
    }
}
