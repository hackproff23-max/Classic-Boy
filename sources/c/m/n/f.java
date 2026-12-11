package c.m.n;

import android.graphics.PointF;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;

/* JADX INFO: loaded from: classes.dex */
public class f extends e.c {
    public final /* synthetic */ e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar) {
        super();
        this.s = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    public PointF a(int i) {
        if (this.f383b.mLayout.d() == 0) {
            return null;
        }
        e eVar = this.s;
        boolean z = false;
        int iJ = eVar.j(eVar.c(0));
        if ((this.s.C & AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE) == 0 ? i < iJ : i > iJ) {
            z = true;
        }
        int i2 = z ? -1 : 1;
        return this.s.u == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }
}
