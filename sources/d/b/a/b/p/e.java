package d.b.a.b.p;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public class e extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomAppBar a;

    public e(BottomAppBar bottomAppBar) {
        this.a = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.a.b0.onAnimationStart(animator);
        FloatingActionButton floatingActionButtonH = this.a.h();
        if (floatingActionButtonH != null) {
            floatingActionButtonH.setTranslationX(this.a.getFabTranslationX());
        }
    }
}
