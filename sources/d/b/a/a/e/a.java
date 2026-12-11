package d.b.a.a.e;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d.b.a.a.b.k.a.c.InterfaceC0068c {
    public static final a j = new a();
    public final boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1968b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1969c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1970d = false;
    public final boolean g = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1971e = null;
    public final String f = null;
    public final Long h = null;
    public final Long i = null;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.f1968b == aVar.f1968b && b.a.a.a.a.b(this.f1969c, aVar.f1969c) && this.f1970d == aVar.f1970d && this.g == aVar.g && b.a.a.a.a.b(this.f1971e, aVar.f1971e) && b.a.a.a.a.b(this.f, aVar.f) && b.a.a.a.a.b(this.h, aVar.h) && b.a.a.a.a.b(this.i, aVar.i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.f1968b), this.f1969c, Boolean.valueOf(this.f1970d), Boolean.valueOf(this.g), this.f1971e, this.f, this.h, this.i});
    }
}
