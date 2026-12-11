package d.b.a.b.w;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f2183b = new b();
        public final e a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.a;
            float fA = o.a(eVar3.a, eVar4.a, f);
            float fA2 = o.a(eVar3.f2184b, eVar4.f2184b, f);
            float fA3 = o.a(eVar3.f2185c, eVar4.f2185c, f);
            eVar5.a = fA;
            eVar5.f2184b = fA2;
            eVar5.f2185c = fA3;
            return this.a;
        }
    }

    public static class c extends Property<d, e> {
        public static final Property<d, e> a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: d.b.a.b.w.d$d, reason: collision with other inner class name */
    public static class C0082d extends Property<d, Integer> {
        public static final Property<d, Integer> a = new C0082d("circularRevealScrimColor");

        public C0082d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {
        public float a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2185c;

        public e() {
        }

        public e(float f, float f2, float f3) {
            this.a = f;
            this.f2184b = f2;
            this.f2185c = f3;
        }

        public /* synthetic */ e(a aVar) {
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(e eVar);
}
