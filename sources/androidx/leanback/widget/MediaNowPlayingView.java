package androidx.leanback.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import c.m.f;
import c.m.h;

/* JADX INFO: loaded from: classes.dex */
public class MediaNowPlayingView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObjectAnimator f233e;
    public final ObjectAnimator f;
    public final ObjectAnimator g;
    public final LinearInterpolator h;

    public MediaNowPlayingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new LinearInterpolator();
        LayoutInflater.from(context).inflate(h.lb_playback_now_playing_bars, (ViewGroup) this, true);
        this.f230b = (ImageView) findViewById(f.bar1);
        this.f231c = (ImageView) findViewById(f.bar2);
        this.f232d = (ImageView) findViewById(f.bar3);
        ImageView imageView = this.f230b;
        imageView.setPivotY(imageView.getDrawable().getIntrinsicHeight());
        ImageView imageView2 = this.f231c;
        imageView2.setPivotY(imageView2.getDrawable().getIntrinsicHeight());
        ImageView imageView3 = this.f232d;
        imageView3.setPivotY(imageView3.getDrawable().getIntrinsicHeight());
        setDropScale(this.f230b);
        setDropScale(this.f231c);
        setDropScale(this.f232d);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f230b, "scaleY", 0.41666666f, 0.25f, 0.41666666f, 0.5833333f, 0.75f, 0.8333333f, 0.9166667f, 1.0f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.5f, 0.33333334f, 0.16666667f, 0.33333334f, 0.5f, 0.5833333f, 0.75f, 0.9166667f, 0.75f, 0.5833333f, 0.41666666f, 0.25f, 0.41666666f, 0.6666667f, 0.41666666f, 0.25f, 0.33333334f, 0.41666666f);
        this.f233e = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.f233e.setDuration(2320L);
        this.f233e.setInterpolator(this.h);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f231c, "scaleY", 1.0f, 0.9166667f, 0.8333333f, 0.9166667f, 1.0f, 0.9166667f, 0.75f, 0.5833333f, 0.75f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.8333333f, 1.0f, 0.9166667f, 0.75f, 0.41666666f, 0.25f, 0.41666666f, 0.6666667f, 0.8333333f, 1.0f, 0.8333333f, 0.75f, 0.6666667f, 1.0f);
        this.f = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f.setDuration(2080L);
        this.f.setInterpolator(this.h);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f232d, "scaleY", 0.6666667f, 0.75f, 0.8333333f, 1.0f, 0.9166667f, 0.75f, 0.5833333f, 0.41666666f, 0.5833333f, 0.6666667f, 0.75f, 1.0f, 0.9166667f, 1.0f, 0.75f, 0.5833333f, 0.75f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.75f, 0.5833333f, 0.41666666f, 0.25f, 0.6666667f);
        this.g = objectAnimatorOfFloat3;
        objectAnimatorOfFloat3.setRepeatCount(-1);
        this.g.setDuration(2000L);
        this.g.setInterpolator(this.h);
    }

    public static void setDropScale(View view) {
        view.setScaleY(0.083333336f);
    }

    public final void a() {
        a(this.f233e);
        a(this.f);
        a(this.g);
        this.f230b.setVisibility(0);
        this.f231c.setVisibility(0);
        this.f232d.setVisibility(0);
    }

    public final void a(Animator animator) {
        if (animator.isStarted()) {
            return;
        }
        animator.start();
    }

    public final void a(Animator animator, View view) {
        if (animator.isStarted()) {
            animator.cancel();
            setDropScale(view);
        }
    }

    public final void b() {
        a(this.f233e, this.f230b);
        a(this.f, this.f231c);
        a(this.g, this.f232d);
        this.f230b.setVisibility(8);
        this.f231c.setVisibility(8);
        this.f232d.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            b();
        } else {
            a();
        }
    }
}
