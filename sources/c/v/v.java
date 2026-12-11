package c.v;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes.dex */
public class v implements w {
    public final ViewGroupOverlay a;

    public v(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // c.v.a0
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // c.v.w
    public void a(View view) {
        this.a.add(view);
    }

    @Override // c.v.a0
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // c.v.w
    public void b(View view) {
        this.a.remove(view);
    }
}
