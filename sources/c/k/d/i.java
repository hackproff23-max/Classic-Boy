package c.k.d;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public final Animation a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Animator f1190b;

    public i(Animator animator) {
        this.a = null;
        this.f1190b = animator;
        if (animator == null) {
            throw new IllegalStateException("Animator cannot be null");
        }
    }

    public i(Animation animation) {
        this.a = animation;
        this.f1190b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }
}
