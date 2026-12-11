package d.b.a.b.h0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2043b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).a;
            f += ((b) cVar).f2043b;
        }
        this.a = cVar;
        this.f2043b = f;
    }

    @Override // d.b.a.b.h0.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.f2043b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.f2043b == bVar.f2043b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.f2043b)});
    }
}
