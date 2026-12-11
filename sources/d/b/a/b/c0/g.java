package d.b.a.b.c0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final ArrayList<b> a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f2007b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f2008c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Animator.AnimatorListener f2009d = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g gVar = g.this;
            if (gVar.f2008c == animator) {
                gVar.f2008c = null;
            }
        }
    }

    public static class b {
        public final int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ValueAnimator f2010b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.a = iArr;
            this.f2010b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f2009d);
        this.a.add(bVar);
    }
}
