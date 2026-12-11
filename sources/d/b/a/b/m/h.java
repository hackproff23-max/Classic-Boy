package d.b.a.b.m;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f2125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2127e;

    public h(long j, long j2) {
        this.a = 0L;
        this.f2124b = 300L;
        this.f2125c = null;
        this.f2126d = 0;
        this.f2127e = 1;
        this.a = j;
        this.f2124b = j2;
    }

    public h(long j, long j2, TimeInterpolator timeInterpolator) {
        this.a = 0L;
        this.f2124b = 300L;
        this.f2125c = null;
        this.f2126d = 0;
        this.f2127e = 1;
        this.a = j;
        this.f2124b = j2;
        this.f2125c = timeInterpolator;
    }

    public TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f2125c;
        return timeInterpolator != null ? timeInterpolator : a.f2116b;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.a);
        animator.setDuration(this.f2124b);
        animator.setInterpolator(a());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f2126d);
            valueAnimator.setRepeatMode(this.f2127e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.a == hVar.a && this.f2124b == hVar.f2124b && this.f2126d == hVar.f2126d && this.f2127e == hVar.f2127e) {
            return a().getClass().equals(hVar.a().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.f2124b;
        return ((((a().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31) + this.f2126d) * 31) + this.f2127e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.a + " duration: " + this.f2124b + " interpolator: " + a().getClass() + " repeatCount: " + this.f2126d + " repeatMode: " + this.f2127e + "}\n";
    }
}
