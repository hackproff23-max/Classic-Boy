package c.k.d;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Animation.AnimationListener {
    public final /* synthetic */ ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f1172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0.a f1173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.h.h.a f1174d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f1172b.h() != null) {
                g.this.f1172b.a((View) null);
                g gVar = g.this;
                ((r.b) gVar.f1173c).a(gVar.f1172b, gVar.f1174d);
            }
        }
    }

    public g(ViewGroup viewGroup, Fragment fragment, h0.a aVar, c.h.h.a aVar2) {
        this.a = viewGroup;
        this.f1172b = fragment;
        this.f1173c = aVar;
        this.f1174d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
