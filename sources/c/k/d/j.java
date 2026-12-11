package c.k.d;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f1196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1199e;
    public boolean f;

    public j(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f = true;
        this.f1196b = viewGroup;
        this.f1197c = view;
        addAnimation(animation);
        this.f1196b.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation) {
        this.f = true;
        if (this.f1198d) {
            return !this.f1199e;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f1198d = true;
            c.h.l.m.a(this.f1196b, this);
        }
        return true;
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation, float f) {
        this.f = true;
        if (this.f1198d) {
            return !this.f1199e;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f1198d = true;
            c.h.l.m.a(this.f1196b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1198d || !this.f) {
            this.f1196b.endViewTransition(this.f1197c);
            this.f1199e = true;
        } else {
            this.f = false;
            this.f1196b.post(this);
        }
    }
}
