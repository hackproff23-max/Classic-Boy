package d.b.a.b.e0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {
    public final Typeface a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0073a f2024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2025c;

    /* JADX INFO: renamed from: d.b.a.b.e0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0073a {
    }

    public a(InterfaceC0073a interfaceC0073a, Typeface typeface) {
        this.a = typeface;
        this.f2024b = interfaceC0073a;
    }

    @Override // d.b.a.b.e0.d
    public void a(int i) {
        a(this.a);
    }

    public final void a(Typeface typeface) {
        if (this.f2025c) {
            return;
        }
        d.b.a.b.c0.b bVar = ((d.b.a.b.c0.a) this.f2024b).a;
        a aVar = bVar.v;
        boolean z = true;
        if (aVar != null) {
            aVar.f2025c = true;
        }
        if (bVar.s != typeface) {
            bVar.s = typeface;
        } else {
            z = false;
        }
        if (z) {
            bVar.e();
        }
    }

    @Override // d.b.a.b.e0.d
    public void a(Typeface typeface, boolean z) {
        a(typeface);
    }
}
