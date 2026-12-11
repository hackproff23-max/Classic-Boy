package c.h.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f989e = new b(0, 0, 0, 0);
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f992d;

    public b(int i, int i2, int i3, int i4) {
        this.a = i;
        this.f990b = i2;
        this.f991c = i3;
        this.f992d = i4;
    }

    public static b a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f989e : new b(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f992d == bVar.f992d && this.a == bVar.a && this.f991c == bVar.f991c && this.f990b == bVar.f990b;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.f990b) * 31) + this.f991c) * 31) + this.f992d;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Insets{left=");
        sbA.append(this.a);
        sbA.append(", top=");
        sbA.append(this.f990b);
        sbA.append(", right=");
        sbA.append(this.f991c);
        sbA.append(", bottom=");
        sbA.append(this.f992d);
        sbA.append('}');
        return sbA.toString();
    }
}
