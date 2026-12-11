package c.b.p;

import android.view.View;
import android.view.animation.Interpolator;
import c.h.l.u;
import c.h.l.v;
import c.h.l.w;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f553e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f550b = -1;
    public final w f = new a();
    public final ArrayList<u> a = new ArrayList<>();

    public class a extends w {
        public boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f554b = 0;

        public a() {
        }

        @Override // c.h.l.v
        public void a(View view) {
            int i = this.f554b + 1;
            this.f554b = i;
            if (i == g.this.a.size()) {
                v vVar = g.this.f552d;
                if (vVar != null) {
                    vVar.a(null);
                }
                this.f554b = 0;
                this.a = false;
                g.this.f553e = false;
            }
        }

        @Override // c.h.l.w, c.h.l.v
        public void b(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            v vVar = g.this.f552d;
            if (vVar != null) {
                vVar.b(null);
            }
        }
    }

    public void a() {
        if (this.f553e) {
            Iterator<u> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f553e = false;
        }
    }

    public void b() {
        View view;
        if (this.f553e) {
            return;
        }
        for (u uVar : this.a) {
            long j = this.f550b;
            if (j >= 0) {
                uVar.a(j);
            }
            Interpolator interpolator = this.f551c;
            if (interpolator != null && (view = uVar.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f552d != null) {
                uVar.a(this.f);
            }
            View view2 = uVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f553e = true;
    }
}
