package c.h.l;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class m implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewTreeObserver f1076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f1077d;

    public m(View view, Runnable runnable) {
        this.f1075b = view;
        this.f1076c = view.getViewTreeObserver();
        this.f1077d = runnable;
    }

    public static m a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        m mVar = new m(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(mVar);
        view.addOnAttachStateChangeListener(mVar);
        return mVar;
    }

    public void a() {
        (this.f1076c.isAlive() ? this.f1076c : this.f1075b.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f1075b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        a();
        this.f1077d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f1076c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
    }
}
