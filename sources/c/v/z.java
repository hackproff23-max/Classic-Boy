package c.v;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
public class z implements a0 {
    public final ViewOverlay a;

    public z(View view) {
        this.a = view.getOverlay();
    }

    @Override // c.v.a0
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // c.v.a0
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
