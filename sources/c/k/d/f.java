package c.k.d;

import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c.h.h.a.InterfaceC0022a {
    public final /* synthetic */ Fragment a;

    public f(Fragment fragment) {
        this.a = fragment;
    }

    public void a() {
        if (this.a.h() != null) {
            View viewH = this.a.h();
            this.a.a((View) null);
            viewH.clearAnimation();
        }
        this.a.a((Animator) null);
    }
}
