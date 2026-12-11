package d.b.a.b.e0;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {
    public final /* synthetic */ TextPaint a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f2031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f2032c;

    public c(b bVar, TextPaint textPaint, d dVar) {
        this.f2032c = bVar;
        this.a = textPaint;
        this.f2031b = dVar;
    }

    @Override // d.b.a.b.e0.d
    public void a(int i) {
        this.f2031b.a(i);
    }

    @Override // d.b.a.b.e0.d
    public void a(Typeface typeface, boolean z) {
        this.f2032c.a(this.a, typeface);
        this.f2031b.a(typeface, z);
    }
}
