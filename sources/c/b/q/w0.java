package c.b.q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class w0 extends o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f766b;

    public w0(Context context, Resources resources) {
        super(resources);
        this.f766b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable drawable = this.a.getDrawable(i);
        Context context = this.f766b.get();
        if (drawable != null && context != null) {
            n0.a().a(context, i, drawable);
        }
        return drawable;
    }
}
