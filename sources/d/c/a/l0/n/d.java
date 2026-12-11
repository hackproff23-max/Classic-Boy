package d.c.a.l0.n;

import com.portableandroid.classicboy.controllers.mapping.GestureMapActivity;
import d.c.a.v0.c1;

/* JADX INFO: loaded from: classes.dex */
public class d implements c1 {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GestureMapActivity f2444b;

    public d(GestureMapActivity gestureMapActivity, String str) {
        this.f2444b = gestureMapActivity;
        this.a = str;
    }

    @Override // d.c.a.v0.c1
    public void a() {
        this.f2444b.D.a(this.a);
        GestureMapActivity gestureMapActivity = this.f2444b;
        gestureMapActivity.B.b(gestureMapActivity.z.k, gestureMapActivity.D.a());
        GestureMapActivity.a(this.f2444b);
    }
}
