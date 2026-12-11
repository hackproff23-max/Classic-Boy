package d.b.a.b.h0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends m.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f2065c;

    public l(m mVar, List list, Matrix matrix) {
        this.f2064b = list;
        this.f2065c = matrix;
    }

    @Override // d.b.a.b.h0.m.f
    public void a(Matrix matrix, d.b.a.b.g0.a aVar, int i, Canvas canvas) {
        Iterator it = this.f2064b.iterator();
        while (it.hasNext()) {
            ((m.f) it.next()).a(this.f2065c, aVar, i, canvas);
        }
    }
}
