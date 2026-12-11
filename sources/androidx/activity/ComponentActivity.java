package androidx.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import c.h.d.d;
import c.n.f;
import c.n.h;
import c.n.j;
import c.n.k;
import c.n.t;
import c.n.y;
import c.n.z;
import c.u.c;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends d implements j, z, c, c.a.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f60e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f58c = new k(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.u.b f59d = new c.u.b(this);
    public final OnBackPressedDispatcher f = new OnBackPressedDispatcher(new a());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    public static final class b {
        public y a;
    }

    public ComponentActivity() {
        k kVar = this.f58c;
        if (kVar == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        if (Build.VERSION.SDK_INT >= 19) {
            kVar.a(new h() { // from class: androidx.activity.ComponentActivity.2
                @Override // c.n.h
                public void a(j jVar, f.a aVar) {
                    if (aVar == f.a.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                        if (viewPeekDecorView != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
        }
        this.f58c.a(new h() { // from class: androidx.activity.ComponentActivity.3
            @Override // c.n.h
            public void a(j jVar, f.a aVar) {
                if (aVar != f.a.ON_DESTROY || ComponentActivity.this.isChangingConfigurations()) {
                    return;
                }
                ComponentActivity.this.e().a();
            }
        });
        int i = Build.VERSION.SDK_INT;
        if (19 > i || i > 23) {
            return;
        }
        this.f58c.a(new ImmLeaksCleaner(this));
    }

    @Override // c.n.j
    public f a() {
        return this.f58c;
    }

    @Override // c.a.c
    public final OnBackPressedDispatcher b() {
        return this.f;
    }

    @Override // c.u.c
    public final c.u.a c() {
        return this.f59d.f1464b;
    }

    @Override // c.n.z
    public y e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f60e == null) {
            b bVar = (b) getLastNonConfigurationInstance();
            if (bVar != null) {
                this.f60e = bVar.a;
            }
            if (this.f60e == null) {
                this.f60e = new y();
            }
        }
        return this.f60e;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f.a();
    }

    @Override // c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f59d.a(bundle);
        t.b(this);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        b bVar;
        y yVar = this.f60e;
        if (yVar == null && (bVar = (b) getLastNonConfigurationInstance()) != null) {
            yVar = bVar.a;
        }
        if (yVar == null) {
            return null;
        }
        b bVar2 = new b();
        bVar2.a = yVar;
        return bVar2;
    }

    @Override // c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        k kVar = this.f58c;
        if (kVar instanceof k) {
            kVar.a(f.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f59d.b(bundle);
    }
}
