package c.v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 extends k {
    public static final String[] K = {"android:visibility:visibility", "android:visibility:parent"};
    public int J = 3;

    public static class a extends AnimatorListenerAdapter implements k.d, c.v.a {
        public final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f1496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1498e;
        public boolean f = false;

        public a(View view, int i, boolean z) {
            this.a = view;
            this.f1495b = i;
            this.f1496c = (ViewGroup) view.getParent();
            this.f1497d = z;
            a(true);
        }

        public final void a() {
            if (!this.f) {
                b0.a(this.a, this.f1495b);
                ViewGroup viewGroup = this.f1496c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            a(false);
        }

        @Override // c.v.k.d
        public void a(k kVar) {
            a(false);
        }

        public final void a(boolean z) {
            ViewGroup viewGroup;
            if (!this.f1497d || this.f1498e == z || (viewGroup = this.f1496c) == null) {
                return;
            }
            this.f1498e = z;
            b.a.a.a.a.a(viewGroup, z);
        }

        @Override // c.v.k.d
        public void b(k kVar) {
            a(true);
        }

        @Override // c.v.k.d
        public void c(k kVar) {
        }

        @Override // c.v.k.d
        public void d(k kVar) {
            a();
            kVar.b(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, c.v.a
        public void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            b0.a(this.a, this.f1495b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, c.v.a
        public void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            b0.a(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class b {
        public boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f1502e;
        public ViewGroup f;
    }

    public abstract Animator a(ViewGroup viewGroup, View view, s sVar, s sVar2);

    @Override // c.v.k
    public Animator a(ViewGroup viewGroup, s sVar, s sVar2) {
        View view;
        int id;
        Float f;
        b bVarB = b(sVar, sVar2);
        Animator animatorA = null;
        if (bVarB.a && (bVarB.f1502e != null || bVarB.f != null)) {
            if (bVarB.f1499b) {
                if ((this.J & 1) != 1 || sVar2 == null) {
                    return null;
                }
                if (sVar == null) {
                    View view2 = (View) sVar2.f1519b.getParent();
                    if (b(b(view2, false), c(view2, false)).a) {
                        return null;
                    }
                }
                View view3 = sVar2.f1519b;
                d dVar = (d) this;
                float fFloatValue = (sVar == null || (f = (Float) sVar.a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f.floatValue();
                return dVar.a(view3, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
            }
            int i = bVarB.f1501d;
            if ((this.J & 2) == 2) {
                View viewA = sVar != null ? sVar.f1519b : null;
                View view4 = sVar2 != null ? sVar2.f1519b : null;
                if (view4 == null || view4.getParent() == null) {
                    if (view4 != null) {
                        viewA = view4;
                    } else {
                        if (viewA != null) {
                            if (viewA.getParent() != null) {
                                if (viewA.getParent() instanceof View) {
                                    view = (View) viewA.getParent();
                                    if (!b(c(view, true), b(view, true)).a) {
                                        viewA = r.a(viewGroup, viewA, view);
                                    } else if (view.getParent() != null || (id = view.getId()) == -1 || viewGroup.findViewById(id) == null || !this.w) {
                                        viewA = null;
                                    }
                                }
                            }
                        }
                        viewA = null;
                        view4 = null;
                    }
                    view4 = null;
                } else if (i == 4 || viewA == view4) {
                    viewA = null;
                } else {
                    if (!this.w) {
                        view = (View) viewA.getParent();
                        viewA = r.a(viewGroup, viewA, view);
                    }
                    view4 = null;
                }
                if (viewA != null && sVar != null) {
                    int[] iArr = (int[]) sVar.a.get("android:visibility:screenLocation");
                    int i2 = iArr[0];
                    int i3 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    viewA.offsetLeftAndRight((i2 - iArr2[0]) - viewA.getLeft());
                    viewA.offsetTopAndBottom((i3 - iArr2[1]) - viewA.getTop());
                    w vVar = Build.VERSION.SDK_INT >= 18 ? new v(viewGroup) : (u) y.c(viewGroup);
                    vVar.a(viewA);
                    animatorA = a(viewGroup, viewA, sVar, sVar2);
                    if (animatorA == null) {
                        vVar.b(viewA);
                    } else {
                        animatorA.addListener(new g0(this, vVar, viewA));
                    }
                } else if (view4 != null) {
                    int visibility = view4.getVisibility();
                    b0.a(view4, 0);
                    animatorA = a(viewGroup, view4, sVar, sVar2);
                    if (animatorA != null) {
                        a aVar = new a(view4, i, true);
                        animatorA.addListener(aVar);
                        if (Build.VERSION.SDK_INT >= 19) {
                            animatorA.addPauseListener(aVar);
                        }
                        a(aVar);
                    } else {
                        b0.a(view4, visibility);
                    }
                }
            }
        }
        return animatorA;
    }

    @Override // c.v.k
    public void a(s sVar) {
        d(sVar);
    }

    @Override // c.v.k
    public boolean a(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.a.containsKey("android:visibility:visibility") != sVar.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarB = b(sVar, sVar2);
        if (bVarB.a) {
            return bVarB.f1500c == 0 || bVarB.f1501d == 0;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r9 == 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r0.f1502e == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        if (r0.f1500c == 0) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final c.v.h0.b b(c.v.s r8, c.v.s r9) {
        /*
            r7 = this;
            c.v.h0$b r0 = new c.v.h0$b
            r0.<init>()
            r1 = 0
            r0.a = r1
            r0.f1499b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f1500c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f1502e = r6
            goto L37
        L33:
            r0.f1500c = r4
            r0.f1502e = r3
        L37:
            if (r9 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f1501d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f = r2
            goto L5e
        L5a:
            r0.f1501d = r4
            r0.f = r3
        L5e:
            r2 = 1
            if (r8 == 0) goto L86
            if (r9 == 0) goto L86
            int r8 = r0.f1500c
            int r9 = r0.f1501d
            if (r8 != r9) goto L70
            android.view.ViewGroup r8 = r0.f1502e
            android.view.ViewGroup r9 = r0.f
            if (r8 != r9) goto L70
            return r0
        L70:
            int r8 = r0.f1500c
            int r9 = r0.f1501d
            if (r8 == r9) goto L7c
            if (r8 != 0) goto L79
            goto L97
        L79:
            if (r9 != 0) goto L9a
            goto L8c
        L7c:
            android.view.ViewGroup r8 = r0.f
            if (r8 != 0) goto L81
            goto L97
        L81:
            android.view.ViewGroup r8 = r0.f1502e
            if (r8 != 0) goto L9a
            goto L8c
        L86:
            if (r8 != 0) goto L91
            int r8 = r0.f1501d
            if (r8 != 0) goto L91
        L8c:
            r0.f1499b = r2
        L8e:
            r0.a = r2
            goto L9a
        L91:
            if (r9 != 0) goto L9a
            int r8 = r0.f1500c
            if (r8 != 0) goto L9a
        L97:
            r0.f1499b = r1
            goto L8e
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.v.h0.b(c.v.s, c.v.s):c.v.h0$b");
    }

    @Override // c.v.k
    public String[] b() {
        return K;
    }

    public final void d(s sVar) {
        sVar.a.put("android:visibility:visibility", Integer.valueOf(sVar.f1519b.getVisibility()));
        sVar.a.put("android:visibility:parent", sVar.f1519b.getParent());
        int[] iArr = new int[2];
        sVar.f1519b.getLocationOnScreen(iArr);
        sVar.a.put("android:visibility:screenLocation", iArr);
    }
}
