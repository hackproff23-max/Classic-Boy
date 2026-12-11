package d.b.a.b.c0;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2012c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f2014e;
    public d.b.a.b.e0.b f;
    public final TextPaint a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b.a.b.e0.d f2011b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2013d = true;

    public class a extends d.b.a.b.e0.d {
        public a() {
        }

        @Override // d.b.a.b.e0.d
        public void a(int i) {
            h hVar = h.this;
            hVar.f2013d = true;
            b bVar = hVar.f2014e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // d.b.a.b.e0.d
        public void a(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            h hVar = h.this;
            hVar.f2013d = true;
            b bVar = hVar.f2014e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public h(b bVar) {
        this.f2014e = new WeakReference<>(null);
        this.f2014e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.f2013d) {
            return this.f2012c;
        }
        float fMeasureText = str == null ? 0.0f : this.a.measureText((CharSequence) str, 0, str.length());
        this.f2012c = fMeasureText;
        this.f2013d = false;
        return fMeasureText;
    }

    public void a(d.b.a.b.e0.b bVar, Context context) {
        if (this.f != bVar) {
            this.f = bVar;
            if (bVar != null) {
                TextPaint textPaint = this.a;
                d.b.a.b.e0.d dVar = this.f2011b;
                bVar.a();
                bVar.a(textPaint, bVar.l);
                bVar.a(context, new d.b.a.b.e0.c(bVar, textPaint, dVar));
                b bVar2 = this.f2014e.get();
                if (bVar2 != null) {
                    this.a.drawableState = bVar2.getState();
                }
                bVar.a(context, this.a, this.f2011b);
                this.f2013d = true;
            }
            b bVar3 = this.f2014e.get();
            if (bVar3 != null) {
                bVar3.a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }
}
