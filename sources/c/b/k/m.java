package c.b.k;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import c.b.p.i.e.a;
import c.b.q.c0;
import c.b.q.c1;
import c.b.q.d1;
import c.b.q.g0;
import c.b.q.x0;
import c.h.l.y;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import com.portableandroid.classicboy.EmuFunction;
import java.lang.reflect.Field;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class m extends l implements c.b.p.i.g.a, LayoutInflater.Factory2 {
    public static final c.e.j<String, Integer> a0 = new c.e.j<>();
    public static final boolean b0;
    public static final int[] c0;
    public static final boolean d0;
    public static final boolean e0;
    public static boolean f0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public j[] G;
    public j H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public g R;
    public g S;
    public boolean T;
    public int U;
    public boolean W;
    public Rect X;
    public Rect Y;
    public t Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f464e;
    public Window f;
    public e g;
    public final c.b.k.k h;
    public c.b.k.a i;
    public MenuInflater j;
    public CharSequence k;
    public c0 l;
    public c m;
    public k n;
    public c.b.p.a o;
    public ActionBarContextView p;
    public PopupWindow q;
    public Runnable r;
    public boolean u;
    public ViewGroup v;
    public TextView w;
    public View x;
    public boolean y;
    public boolean z;
    public c.h.l.u s = null;
    public boolean t = true;
    public final Runnable V = new b();

    public class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ Thread.UncaughtExceptionHandler a;

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            String message;
            boolean z = false;
            if ((th instanceof Resources.NotFoundException) && (message = th.getMessage()) != null && (message.contains("drawable") || message.contains("Drawable"))) {
                z = true;
            }
            if (!z) {
                this.a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.a.uncaughtException(thread, notFoundException);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = m.this;
            if ((mVar.U & 1) != 0) {
                mVar.c(0);
            }
            m mVar2 = m.this;
            if ((mVar2.U & 4096) != 0) {
                mVar2.c(108);
            }
            m mVar3 = m.this;
            mVar3.T = false;
            mVar3.U = 0;
        }
    }

    public final class c implements c.b.p.i.m.a {
        public c() {
        }

        @Override // c.b.p.i.m.a
        public void a(c.b.p.i.g gVar, boolean z) {
            m.this.b(gVar);
        }

        @Override // c.b.p.i.m.a
        public boolean a(c.b.p.i.g gVar) {
            Window.Callback callbackH = m.this.h();
            if (callbackH == null) {
                return true;
            }
            callbackH.onMenuOpened(108, gVar);
            return true;
        }
    }

    public class d implements c.b.p.a.InterfaceC0013a {
        public c.b.p.a.InterfaceC0013a a;

        public class a extends c.h.l.w {
            public a() {
            }

            @Override // c.h.l.v
            public void a(View view) {
                m.this.p.setVisibility(8);
                m mVar = m.this;
                PopupWindow popupWindow = mVar.q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (mVar.p.getParent() instanceof View) {
                    c.h.l.p.D((View) m.this.p.getParent());
                }
                m.this.p.removeAllViews();
                m.this.s.a((c.h.l.v) null);
                m mVar2 = m.this;
                mVar2.s = null;
                c.h.l.p.D(mVar2.v);
            }
        }

        public d(c.b.p.a.InterfaceC0013a interfaceC0013a) {
            this.a = interfaceC0013a;
        }

        @Override // c.b.p.a.InterfaceC0013a
        public void a(c.b.p.a aVar) {
            this.a.a(aVar);
            m mVar = m.this;
            if (mVar.q != null) {
                mVar.f.getDecorView().removeCallbacks(m.this.r);
            }
            m mVar2 = m.this;
            if (mVar2.p != null) {
                mVar2.e();
                m mVar3 = m.this;
                c.h.l.u uVarA = c.h.l.p.a(mVar3.p);
                uVarA.a(0.0f);
                mVar3.s = uVarA;
                c.h.l.u uVar = m.this.s;
                a aVar2 = new a();
                View view = uVar.a.get();
                if (view != null) {
                    uVar.a(view, aVar2);
                }
            }
            m mVar4 = m.this;
            c.b.k.k kVar = mVar4.h;
            if (kVar != null) {
                kVar.b(mVar4.o);
            }
            m mVar5 = m.this;
            mVar5.o = null;
            c.h.l.p.D(mVar5.v);
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean a(c.b.p.a aVar, Menu menu) {
            c.h.l.p.D(m.this.v);
            return this.a.a(aVar, menu);
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean a(c.b.p.a aVar, MenuItem menuItem) {
            return this.a.a(aVar, menuItem);
        }

        @Override // c.b.p.a.InterfaceC0013a
        public boolean b(c.b.p.a aVar, Menu menu) {
            return this.a.b(aVar, menu);
        }
    }

    public class e extends c.b.p.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        public final ActionMode a(ActionMode.Callback callback) {
            c.b.p.a aVarA;
            Context cVar;
            c.b.k.k kVar;
            c.b.k.k kVar2;
            c.b.p.e.a aVar = new c.b.p.e.a(m.this.f464e, callback);
            m mVar = m.this;
            if (mVar == null) {
                throw null;
            }
            c.b.p.a aVar2 = mVar.o;
            if (aVar2 != null) {
                aVar2.a();
            }
            d dVar = mVar.new d(aVar);
            mVar.i();
            c.b.k.a aVar3 = mVar.i;
            if (aVar3 != null) {
                c.b.p.a aVarA2 = aVar3.a(dVar);
                mVar.o = aVarA2;
                if (aVarA2 != null && (kVar2 = mVar.h) != null) {
                    kVar2.a(aVarA2);
                }
            }
            if (mVar.o == null) {
                mVar.e();
                c.b.p.a aVar4 = mVar.o;
                if (aVar4 != null) {
                    aVar4.a();
                }
                c.b.k.k kVar3 = mVar.h;
                if (kVar3 == null || mVar.M) {
                    aVarA = null;
                } else {
                    try {
                        aVarA = kVar3.a(dVar);
                    } catch (AbstractMethodError unused) {
                        aVarA = null;
                    }
                }
                if (aVarA != null) {
                    mVar.o = aVarA;
                } else {
                    if (mVar.p == null) {
                        if (mVar.D) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = mVar.f464e.getTheme();
                            theme.resolveAttribute(c.b.a.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme themeNewTheme = mVar.f464e.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                cVar = new c.b.p.c(mVar.f464e, 0);
                                cVar.getTheme().setTo(themeNewTheme);
                            } else {
                                cVar = mVar.f464e;
                            }
                            mVar.p = new ActionBarContextView(cVar);
                            PopupWindow popupWindow = new PopupWindow(cVar, (AttributeSet) null, c.b.a.actionModePopupWindowStyle);
                            mVar.q = popupWindow;
                            b.a.a.a.a.a(popupWindow, 2);
                            mVar.q.setContentView(mVar.p);
                            mVar.q.setWidth(-1);
                            cVar.getTheme().resolveAttribute(c.b.a.actionBarSize, typedValue, true);
                            mVar.p.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cVar.getResources().getDisplayMetrics()));
                            mVar.q.setHeight(-2);
                            mVar.r = new q(mVar);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) mVar.v.findViewById(c.b.f.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                mVar.i();
                                c.b.k.a aVar5 = mVar.i;
                                Context contextD = aVar5 != null ? aVar5.d() : null;
                                if (contextD == null) {
                                    contextD = mVar.f464e;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(contextD));
                                mVar.p = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (mVar.p != null) {
                        mVar.e();
                        mVar.p.b();
                        c.b.p.d dVar2 = new c.b.p.d(mVar.p.getContext(), mVar.p, dVar, mVar.q == null);
                        if (dVar.a.b(dVar2, dVar2.i)) {
                            dVar2.g();
                            mVar.p.a(dVar2);
                            mVar.o = dVar2;
                            if (mVar.j()) {
                                mVar.p.setAlpha(0.0f);
                                c.h.l.u uVarA = c.h.l.p.a(mVar.p);
                                uVarA.a(1.0f);
                                mVar.s = uVarA;
                                r rVar = new r(mVar);
                                View view = uVarA.a.get();
                                if (view != null) {
                                    uVarA.a(view, rVar);
                                }
                            } else {
                                mVar.p.setAlpha(1.0f);
                                mVar.p.setVisibility(0);
                                mVar.p.sendAccessibilityEvent(32);
                                if (mVar.p.getParent() instanceof View) {
                                    c.h.l.p.D((View) mVar.p.getParent());
                                }
                            }
                            if (mVar.q != null) {
                                mVar.f.getDecorView().post(mVar.r);
                            }
                        } else {
                            mVar.o = null;
                        }
                    }
                }
                c.b.p.a aVar6 = mVar.o;
                if (aVar6 != null && (kVar = mVar.h) != null) {
                    kVar.a(aVar6);
                }
                mVar.o = mVar.o;
            }
            c.b.p.a aVar7 = mVar.o;
            if (aVar7 != null) {
                return aVar.b(aVar7);
            }
            return null;
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return m.this.a(keyEvent) || this.f556b.dispatchKeyEvent(keyEvent);
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z;
            if (!this.f556b.dispatchKeyShortcutEvent(keyEvent)) {
                m mVar = m.this;
                int keyCode = keyEvent.getKeyCode();
                mVar.i();
                c.b.k.a aVar = mVar.i;
                if (aVar == null || !aVar.a(keyCode, keyEvent)) {
                    j jVar = mVar.H;
                    if (jVar == null || !mVar.a(jVar, keyEvent.getKeyCode(), keyEvent, 1)) {
                        if (mVar.H == null) {
                            j jVarD = mVar.d(0);
                            mVar.b(jVarD, keyEvent);
                            boolean zA = mVar.a(jVarD, keyEvent.getKeyCode(), keyEvent, 1);
                            jVarD.m = false;
                            if (zA) {
                            }
                        }
                        z = false;
                    } else {
                        j jVar2 = mVar.H;
                        if (jVar2 != null) {
                            jVar2.n = true;
                        }
                    }
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    return false;
                }
            }
            return true;
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof c.b.p.i.g)) {
                return this.f556b.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            this.f556b.onMenuOpened(i, menu);
            m mVar = m.this;
            if (mVar == null) {
                throw null;
            }
            if (i == 108) {
                mVar.i();
                c.b.k.a aVar = mVar.i;
                if (aVar != null) {
                    aVar.a(true);
                }
            }
            return true;
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.f556b.onPanelClosed(i, menu);
            m mVar = m.this;
            if (mVar == null) {
                throw null;
            }
            if (i == 108) {
                mVar.i();
                c.b.k.a aVar = mVar.i;
                if (aVar != null) {
                    aVar.a(false);
                    return;
                }
                return;
            }
            if (i == 0) {
                j jVarD = mVar.d(i);
                if (jVarD.o) {
                    mVar.a(jVarD, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            c.b.p.i.g gVar = menu instanceof c.b.p.i.g ? (c.b.p.i.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.y = true;
            }
            boolean zOnPreparePanel = this.f556b.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.y = false;
            }
            return zOnPreparePanel;
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            c.b.p.i.g gVar;
            j jVarD = m.this.d(0);
            if (jVarD == null || (gVar = jVarD.j) == null) {
                this.f556b.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                this.f556b.onProvideKeyboardShortcuts(list, gVar, i);
            }
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return m.this.t ? a(callback) : this.f556b.onWindowStartingActionMode(callback);
        }

        @Override // c.b.p.h, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (m.this.t && i == 0) ? a(callback) : this.f556b.onWindowStartingActionMode(callback, i);
        }
    }

    public class f extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f469c;

        public f(Context context) {
            super();
            this.f469c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // c.b.k.m.g
        public IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // c.b.k.m.g
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !this.f469c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // c.b.k.m.g
        public void d() {
            m.this.d();
        }
    }

    public abstract class g {
        public BroadcastReceiver a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                g.this.d();
            }
        }

        public g() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    m.this.f464e.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            m.this.f464e.registerReceiver(this.a, intentFilterB);
        }
    }

    public class h extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w f472c;

        public h(w wVar) {
            super();
            this.f472c = wVar;
        }

        @Override // c.b.k.m.g
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // c.b.k.m.g
        public int c() {
            boolean z;
            long j;
            long j2;
            w wVar = this.f472c;
            w.a aVar = wVar.f501c;
            if (aVar.f502b > System.currentTimeMillis()) {
                z = aVar.a;
            } else {
                Location locationA = b.a.a.a.a.a(wVar.a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? wVar.a("network") : null;
                Location locationA2 = b.a.a.a.a.a(wVar.a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? wVar.a("gps") : null;
                if (locationA2 == null || locationA == null ? locationA2 != null : locationA2.getTime() > locationA.getTime()) {
                    locationA = locationA2;
                }
                if (locationA != null) {
                    w.a aVar2 = wVar.f501c;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (v.f496d == null) {
                        v.f496d = new v();
                    }
                    v vVar = v.f496d;
                    vVar.a(jCurrentTimeMillis - 86400000, locationA.getLatitude(), locationA.getLongitude());
                    vVar.a(jCurrentTimeMillis, locationA.getLatitude(), locationA.getLongitude());
                    boolean z2 = vVar.f498c == 1;
                    long j3 = vVar.f497b;
                    long j4 = vVar.a;
                    vVar.a(jCurrentTimeMillis + 86400000, locationA.getLatitude(), locationA.getLongitude());
                    long j5 = vVar.f497b;
                    if (j3 == -1 || j4 == -1) {
                        j = 43200000 + jCurrentTimeMillis;
                    } else {
                        if (jCurrentTimeMillis > j4) {
                            j2 = j5 + 0;
                        } else {
                            j2 = jCurrentTimeMillis > j3 ? j4 + 0 : j3 + 0;
                        }
                        j = j2 + 60000;
                    }
                    aVar2.a = z2;
                    aVar2.f502b = j;
                    z = aVar.a;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i = Calendar.getInstance().get(11);
                    z = i < 6 || i >= 22;
                }
            }
            return z ? 2 : 1;
        }

        @Override // c.b.k.m.g
        public void d() {
            m.this.d();
        }
    }

    public class i extends ContentFrameLayout {
        public i(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return m.this.a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    m mVar = m.this;
                    mVar.a(mVar.d(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(c.b.l.a.a.c(getContext(), i));
        }
    }

    public static final class j {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f477e;
        public int f;
        public ViewGroup g;
        public View h;
        public View i;
        public c.b.p.i.g j;
        public c.b.p.i.e k;
        public Context l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q = false;
        public boolean r;
        public Bundle s;

        public j(int i) {
            this.a = i;
        }

        public void a(c.b.p.i.g gVar) {
            c.b.p.i.e eVar;
            c.b.p.i.g gVar2 = this.j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.a(this.k);
            }
            this.j = gVar;
            if (gVar == null || (eVar = this.k) == null) {
                return;
            }
            gVar.a(eVar, gVar.a);
        }
    }

    public final class k implements c.b.p.i.m.a {
        public k() {
        }

        @Override // c.b.p.i.m.a
        public void a(c.b.p.i.g gVar, boolean z) {
            c.b.p.i.g gVarC = gVar.c();
            boolean z2 = gVarC != gVar;
            m mVar = m.this;
            if (z2) {
                gVar = gVarC;
            }
            j jVarA = mVar.a((Menu) gVar);
            if (jVarA != null) {
                if (!z2) {
                    m.this.a(jVarA, z);
                } else {
                    m.this.a(jVarA.a, jVarA, gVarC);
                    m.this.a(jVarA, true);
                }
            }
        }

        @Override // c.b.p.i.m.a
        public boolean a(c.b.p.i.g gVar) {
            Window.Callback callbackH;
            if (gVar != null) {
                return true;
            }
            m mVar = m.this;
            if (!mVar.A || (callbackH = mVar.h()) == null || m.this.M) {
                return true;
            }
            callbackH.onMenuOpened(108, gVar);
            return true;
        }
    }

    static {
        b0 = Build.VERSION.SDK_INT < 21;
        c0 = new int[]{R.attr.windowBackground};
        d0 = !"robolectric".equals(Build.FINGERPRINT);
        e0 = Build.VERSION.SDK_INT >= 17;
        if (!b0 || f0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        f0 = true;
    }

    public m(Context context, Window window, c.b.k.k kVar, Object obj) {
        Integer orDefault;
        c.b.k.j jVar;
        this.N = -100;
        this.f464e = context;
        this.h = kVar;
        this.f463d = obj;
        if (this.N == -100 && (obj instanceof Dialog)) {
            while (true) {
                if (context != null) {
                    if (context instanceof c.b.k.j) {
                        jVar = (c.b.k.j) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                jVar = null;
                break;
            }
            if (jVar != null) {
                this.N = ((m) jVar.h()).N;
            }
        }
        if (this.N == -100 && (orDefault = a0.getOrDefault(this.f463d.getClass().getName(), null)) != null) {
            this.N = orDefault.intValue();
            a0.remove(this.f463d.getClass().getName());
        }
        if (window != null) {
            a(window);
        }
        c.b.q.j.b();
    }

    public int a(Context context, int i2) {
        g gVarA;
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.S == null) {
                        this.S = new f(context);
                    }
                    gVarA = this.S;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                }
                gVarA = a(context);
            }
            return gVarA.c();
        }
        return i2;
    }

    public final int a(y yVar, Rect rect) {
        int iD;
        boolean z;
        boolean z2;
        Context context;
        int i2;
        if (yVar != null) {
            iD = yVar.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.p;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
            boolean z3 = true;
            if (this.p.isShown()) {
                if (this.X == null) {
                    this.X = new Rect();
                    this.Y = new Rect();
                }
                Rect rect2 = this.X;
                Rect rect3 = this.Y;
                if (yVar == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(yVar.b(), yVar.d(), yVar.c(), yVar.a());
                }
                d1.a(this.v, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                y yVarQ = c.h.l.p.q(this.v);
                int iB = yVarQ == null ? 0 : yVarQ.b();
                int iC = yVarQ == null ? 0 : yVarQ.c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || this.x != null) {
                    View view = this.x;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (marginLayoutParams2.height != marginLayoutParams.topMargin || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f464e);
                    this.x = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.v.addView(this.x, -1, layoutParams);
                }
                z = this.x != null;
                if (z && this.x.getVisibility() != 0) {
                    View view3 = this.x;
                    if ((c.h.l.p.s(view3) & ProgressReportingInputStream.NOTIFICATION_THRESHOLD) != 0) {
                        context = this.f464e;
                        i2 = c.b.c.abc_decor_view_status_guard_light;
                    } else {
                        context = this.f464e;
                        i2 = c.b.c.abc_decor_view_status_guard;
                    }
                    view3.setBackgroundColor(c.h.e.a.a(context, i2));
                }
                if (!this.C && z) {
                    iD = 0;
                }
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.p.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.x;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iD;
    }

    public final Configuration a(Context context, int i2, Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    public final g a(Context context) {
        if (this.R == null) {
            if (w.f499d == null) {
                Context applicationContext = context.getApplicationContext();
                w.f499d = new w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.R = new h(w.f499d);
        }
        return this.R;
    }

    public j a(Menu menu) {
        j[] jVarArr = this.G;
        int length = jVarArr != null ? jVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            j jVar = jVarArr[i2];
            if (jVar != null && jVar.j == menu) {
                return jVar;
            }
        }
        return null;
    }

    @Override // c.b.k.l
    public void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f464e);
        if (layoutInflaterFrom.getFactory() == null) {
            b.a.a.a.a.b(layoutInflaterFrom, (LayoutInflater.Factory2) this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof m) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public void a(int i2, j jVar, Menu menu) {
        if (menu == null) {
            if (jVar == null && i2 >= 0) {
                j[] jVarArr = this.G;
                if (i2 < jVarArr.length) {
                    jVar = jVarArr[i2];
                }
            }
            if (jVar != null) {
                menu = jVar.j;
            }
        }
        if ((jVar == null || jVar.o) && !this.M) {
            this.g.f556b.onPanelClosed(i2, menu);
        }
    }

    @Override // c.b.k.l
    public void a(Bundle bundle) {
        this.J = true;
        a(false);
        g();
        Object obj = this.f463d;
        if (obj instanceof Activity) {
            String strB = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    strB = b.a.a.a.a.b((Context) activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (strB != null) {
                c.b.k.a aVar = this.i;
                if (aVar == null) {
                    this.W = true;
                } else {
                    aVar.b(true);
                }
            }
        }
        l.a(this);
        this.K = true;
    }

    @Override // c.b.k.l
    public void a(View view) {
        f();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.g.f556b.onContentChanged();
    }

    @Override // c.b.k.l
    public void a(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        ((ViewGroup) this.v.findViewById(R.id.content)).addView(view, layoutParams);
        this.g.f556b.onContentChanged();
    }

    public final void a(Window window) {
        if (this.f != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof e) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        e eVar = new e(callback);
        this.g = eVar;
        window.setCallback(eVar);
        x0 x0VarA = x0.a(this.f464e, (AttributeSet) null, c0);
        Drawable drawableC = x0VarA.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        x0VarA.f768b.recycle();
        this.f = window;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0184  */
    /* JADX WARN: Code duplicated, block: B:104:0x019a  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:99:0x017c  */
    public final void a(j jVar, KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent;
        int i2;
        ViewGroup.LayoutParams layoutParams2;
        if (jVar.o || this.M) {
            return;
        }
        if (jVar.a == 0) {
            if ((this.f464e.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackH = h();
        if (callbackH != null && !callbackH.onMenuOpened(jVar.a, jVar.j)) {
            a(jVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f464e.getSystemService("window");
        if (windowManager != null && b(jVar, keyEvent)) {
            if (jVar.g != null && !jVar.q) {
                View view = jVar.i;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null && layoutParams2.width == -1) {
                    i2 = -1;
                }
                jVar.n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i2, -2, jVar.f476d, jVar.f477e, EmuFunction.CB_SIGNAL_GROUP_COMMAND, 8519680, -3);
                layoutParams3.gravity = jVar.f475c;
                layoutParams3.windowAnimations = jVar.f;
                windowManager.addView(jVar.g, layoutParams3);
                jVar.o = true;
            }
            ViewGroup viewGroup = jVar.g;
            ExpandedMenuView expandedMenuView = null;
            if (viewGroup == null) {
                i();
                c.b.k.a aVar = this.i;
                Context contextD = aVar != null ? aVar.d() : null;
                if (contextD == null) {
                    contextD = this.f464e;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = contextD.getResources().newTheme();
                themeNewTheme.setTo(contextD.getTheme());
                themeNewTheme.resolveAttribute(c.b.a.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    themeNewTheme.applyStyle(i3, true);
                }
                themeNewTheme.resolveAttribute(c.b.a.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 == 0) {
                    i4 = c.b.i.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i4, true);
                c.b.p.c cVar = new c.b.p.c(contextD, 0);
                cVar.getTheme().setTo(themeNewTheme);
                jVar.l = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(c.b.j.AppCompatTheme);
                jVar.f474b = typedArrayObtainStyledAttributes.getResourceId(c.b.j.AppCompatTheme_panelBackground, 0);
                jVar.f = typedArrayObtainStyledAttributes.getResourceId(c.b.j.AppCompatTheme_android_windowAnimationStyle, 0);
                typedArrayObtainStyledAttributes.recycle();
                jVar.g = new i(jVar.l);
                jVar.f475c = 81;
            } else if (jVar.q && viewGroup.getChildCount() > 0) {
                jVar.g.removeAllViews();
            }
            View view2 = jVar.i;
            if (view2 == null) {
                if (jVar.j != null) {
                    if (this.n == null) {
                        this.n = new k();
                    }
                    k kVar = this.n;
                    if (jVar.j != null) {
                        if (jVar.k == null) {
                            c.b.p.i.e eVar = new c.b.p.i.e(jVar.l, c.b.g.abc_list_menu_item_layout);
                            jVar.k = eVar;
                            eVar.i = kVar;
                            c.b.p.i.g gVar = jVar.j;
                            gVar.a(eVar, gVar.a);
                        }
                        c.b.p.i.e eVar2 = jVar.k;
                        ViewGroup viewGroup2 = jVar.g;
                        if (eVar2.f582e == null) {
                            eVar2.f582e = (ExpandedMenuView) eVar2.f580c.inflate(c.b.g.abc_expanded_menu_layout, viewGroup2, false);
                            if (eVar2.j == null) {
                                eVar2.j = eVar2.new a();
                            }
                            eVar2.f582e.setAdapter((ListAdapter) eVar2.j);
                            eVar2.f582e.setOnItemClickListener(eVar2);
                        }
                        expandedMenuView = eVar2.f582e;
                    }
                    jVar.h = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z) {
                        if (jVar.h == null && (jVar.i != null || jVar.k.a().getCount() > 0)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            layoutParams = jVar.h.getLayoutParams();
                            if (layoutParams == null) {
                                layoutParams = new ViewGroup.LayoutParams(-2, -2);
                            }
                            jVar.g.setBackgroundResource(jVar.f474b);
                            parent = jVar.h.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(jVar.h);
                            }
                            jVar.g.addView(jVar.h, layoutParams);
                            if (!jVar.h.hasFocus()) {
                                jVar.h.requestFocus();
                            }
                        }
                    }
                    jVar.q = true;
                    return;
                }
                z = false;
                if (z) {
                    if (jVar.h == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        layoutParams = jVar.h.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -2);
                        }
                        jVar.g.setBackgroundResource(jVar.f474b);
                        parent = jVar.h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(jVar.h);
                        }
                        jVar.g.addView(jVar.h, layoutParams);
                        if (!jVar.h.hasFocus()) {
                            jVar.h.requestFocus();
                        }
                    }
                }
                jVar.q = true;
                return;
            }
            jVar.h = view2;
            z = true;
            if (z) {
                if (jVar.h == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    layoutParams = jVar.h.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    jVar.g.setBackgroundResource(jVar.f474b);
                    parent = jVar.h.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(jVar.h);
                    }
                    jVar.g.addView(jVar.h, layoutParams);
                    if (!jVar.h.hasFocus()) {
                        jVar.h.requestFocus();
                    }
                }
            }
            jVar.q = true;
            return;
            i2 = -2;
            jVar.n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, jVar.f476d, jVar.f477e, EmuFunction.CB_SIGNAL_GROUP_COMMAND, 8519680, -3);
            layoutParams4.gravity = jVar.f475c;
            layoutParams4.windowAnimations = jVar.f;
            windowManager.addView(jVar.g, layoutParams4);
            jVar.o = true;
        }
    }

    public void a(j jVar, boolean z) {
        ViewGroup viewGroup;
        c0 c0Var;
        if (z && jVar.a == 0 && (c0Var = this.l) != null && c0Var.b()) {
            b(jVar.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f464e.getSystemService("window");
        if (windowManager != null && jVar.o && (viewGroup = jVar.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                a(jVar.a, jVar, (Menu) null);
            }
        }
        jVar.m = false;
        jVar.n = false;
        jVar.o = false;
        jVar.h = null;
        jVar.q = true;
        if (this.H == jVar) {
            this.H = null;
        }
    }

    @Override // c.b.p.i.g.a
    public void a(c.b.p.i.g gVar) {
        c0 c0Var = this.l;
        if (c0Var == null || !c0Var.f() || (ViewConfiguration.get(this.f464e).hasPermanentMenuKey() && !this.l.a())) {
            j jVarD = d(0);
            jVarD.q = true;
            a(jVarD, false);
            a(jVarD, (KeyEvent) null);
            return;
        }
        Window.Callback callbackH = h();
        if (this.l.b()) {
            this.l.c();
            if (this.M) {
                return;
            }
            callbackH.onPanelClosed(108, d(0).j);
            return;
        }
        if (callbackH == null || this.M) {
            return;
        }
        if (this.T && (1 & this.U) != 0) {
            this.f.getDecorView().removeCallbacks(this.V);
            this.V.run();
        }
        j jVarD2 = d(0);
        c.b.p.i.g gVar2 = jVarD2.j;
        if (gVar2 == null || jVarD2.r || !callbackH.onPreparePanel(0, jVarD2.i, gVar2)) {
            return;
        }
        callbackH.onMenuOpened(108, jVarD2.j);
        this.l.d();
    }

    @Override // c.b.k.l
    public final void a(CharSequence charSequence) {
        this.k = charSequence;
        c0 c0Var = this.l;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        c.b.k.a aVar = this.i;
        if (aVar != null) {
            aVar.a(charSequence);
            return;
        }
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // c.b.k.l
    public boolean a(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.E && i2 == 108) {
            return false;
        }
        if (this.A && i2 == 1) {
            this.A = false;
        }
        if (i2 == 1) {
            k();
            this.E = true;
            return true;
        }
        if (i2 == 2) {
            k();
            this.y = true;
            return true;
        }
        if (i2 == 5) {
            k();
            this.z = true;
            return true;
        }
        if (i2 == 10) {
            k();
            this.C = true;
            return true;
        }
        if (i2 == 108) {
            k();
            this.A = true;
            return true;
        }
        if (i2 != 109) {
            return this.f.requestFeature(i2);
        }
        k();
        this.B = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    public boolean a(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean zC;
        boolean zB;
        Object obj = this.f463d;
        if (((obj instanceof c.h.l.c.a) || (obj instanceof s)) && (decorView = this.f.getDecorView()) != null && c.h.l.p.b(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.g.f556b.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.I = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                j jVarD = d(0);
                if (jVarD.o) {
                    return true;
                }
                b(jVarD, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z2 = this.I;
            this.I = false;
            j jVarD2 = d(0);
            if (jVarD2 != null && jVarD2.o) {
                if (z2) {
                    return true;
                }
                a(jVarD2, true);
                return true;
            }
            c.b.p.a aVar = this.o;
            if (aVar != null) {
                aVar.a();
            } else {
                i();
                c.b.k.a aVar2 = this.i;
                z = aVar2 != null && aVar2.b();
                if (z) {
                    return true;
                }
            }
            if (z) {
                return true;
            }
        } else if (keyCode == 82) {
            if (this.o != null) {
                return true;
            }
            j jVarD3 = d(0);
            c0 c0Var = this.l;
            if (c0Var == null || !c0Var.f() || ViewConfiguration.get(this.f464e).hasPermanentMenuKey()) {
                if (jVarD3.o || jVarD3.n) {
                    zC = jVarD3.o;
                    a(jVarD3, true);
                } else if (jVarD3.m) {
                    if (jVarD3.r) {
                        jVarD3.m = false;
                        zB = b(jVarD3, keyEvent);
                    } else {
                        zB = true;
                    }
                    if (zB) {
                        a(jVarD3, keyEvent);
                        zC = true;
                    } else {
                        zC = false;
                    }
                } else {
                    zC = false;
                }
            } else if (this.l.b()) {
                zC = this.l.c();
            } else if (this.M || !b(jVarD3, keyEvent)) {
                zC = false;
            } else {
                zC = this.l.d();
            }
            if (!zC) {
                return true;
            }
            AudioManager audioManager = (AudioManager) this.f464e.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public final boolean a(j jVar, int i2, KeyEvent keyEvent, int i3) {
        c.b.p.i.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((jVar.m || b(jVar, keyEvent)) && (gVar = jVar.j) != null) {
            zPerformShortcut = gVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.l == null) {
            a(jVar, true);
        }
        return zPerformShortcut;
    }

    @Override // c.b.p.i.g.a
    public boolean a(c.b.p.i.g gVar, MenuItem menuItem) {
        j jVarA;
        Window.Callback callbackH = h();
        if (callbackH == null || this.M || (jVarA = a((Menu) gVar.c())) == null) {
            return false;
        }
        return callbackH.onMenuItemSelected(jVarA.a, menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(boolean z) {
        boolean z2;
        Map map;
        Object obj;
        Object obj2;
        Object obj3;
        int i2;
        boolean z3 = false;
        if (this.M) {
            return false;
        }
        int i3 = this.N;
        if (i3 == -100) {
            i3 = -100;
        }
        Configuration configurationA = a(this.f464e, a(this.f464e, i3), (Configuration) null);
        boolean z4 = true;
        if (this.Q || !(this.f463d instanceof Activity)) {
            this.Q = true;
            z2 = this.P;
        } else {
            PackageManager packageManager = this.f464e.getPackageManager();
            if (packageManager == null) {
                z2 = false;
            } else {
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        i2 = 269221888;
                    } else {
                        i2 = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                    }
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f464e, this.f463d.getClass()), i2);
                    this.P = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                    this.P = false;
                }
                this.Q = true;
                z2 = this.P;
            }
        }
        int i4 = this.f464e.getResources().getConfiguration().uiMode & 48;
        int i5 = configurationA.uiMode & 48;
        if (i4 != i5 && z && !z2 && this.J && (d0 || this.K)) {
            Object obj4 = this.f463d;
            if ((obj4 instanceof Activity) && !((Activity) obj4).isChild()) {
                c.h.d.a.b((Activity) this.f463d);
                z3 = true;
            }
        }
        if (z3 || i4 == i5) {
            z4 = z3;
        } else {
            Resources resources = this.f464e.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration, null);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!b.a.a.a.a.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            b.a.a.a.a.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e3) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e3);
                        }
                        b.a.a.a.a.h = true;
                    }
                    Field field = b.a.a.a.a.g;
                    if (field != null) {
                        try {
                            obj2 = field.get(resources);
                        } catch (IllegalAccessException e4) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e4);
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!b.a.a.a.a.f434b) {
                                try {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                    b.a.a.a.a.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e5) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e5);
                                }
                                b.a.a.a.a.f434b = true;
                            }
                            Field field2 = b.a.a.a.a.a;
                            if (field2 != null) {
                                try {
                                    obj3 = field2.get(obj2);
                                } catch (IllegalAccessException e6) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e6);
                                    obj3 = null;
                                }
                            } else {
                                obj3 = null;
                            }
                            if (obj3 != null) {
                                b.a.a.a.a.b(obj3);
                            }
                        }
                    }
                } else if (i6 >= 23) {
                    if (!b.a.a.a.a.f434b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            b.a.a.a.a.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e7) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e7);
                        }
                        b.a.a.a.a.f434b = true;
                    }
                    Field field3 = b.a.a.a.a.a;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e8) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e8);
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        b.a.a.a.a.b(obj);
                    }
                } else if (i6 >= 21) {
                    if (!b.a.a.a.a.f434b) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            b.a.a.a.a.a = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e9) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e9);
                        }
                        b.a.a.a.a.f434b = true;
                    }
                    Field field4 = b.a.a.a.a.a;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e10);
                            map = null;
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i7 = this.O;
            if (i7 != 0) {
                this.f464e.setTheme(i7);
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f464e.getTheme().applyStyle(this.O, true);
                }
            }
            if (z2) {
                Object obj5 = this.f463d;
                if (obj5 instanceof Activity) {
                    Activity activity = (Activity) obj5;
                    if (!(activity instanceof c.n.j) ? this.L : ((c.n.k) ((c.n.j) activity).a()).f1325b.a(c.n.f.b.STARTED)) {
                        activity.onConfigurationChanged(configuration);
                    }
                }
            }
        }
        if (z4) {
            Object obj6 = this.f463d;
            if ((obj6 instanceof c.b.k.j) && ((c.b.k.j) obj6) == null) {
                throw null;
            }
        }
        if (i3 == 0) {
            a(this.f464e).e();
        } else {
            g gVar = this.R;
            if (gVar != null) {
                gVar.a();
            }
        }
        if (i3 == 3) {
            Context context = this.f464e;
            if (this.S == null) {
                this.S = new f(context);
            }
            this.S.e();
        } else {
            g gVar2 = this.S;
            if (gVar2 != null) {
                gVar2.a();
            }
        }
        return z4;
    }

    @Override // c.b.k.l
    public void b() {
        i();
        c.b.k.a aVar = this.i;
        if (aVar == null || !aVar.f()) {
            e(0);
        }
    }

    @Override // c.b.k.l
    public void b(int i2) {
        f();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f464e).inflate(i2, viewGroup);
        this.g.f556b.onContentChanged();
    }

    @Override // c.b.k.l
    public void b(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.g.f556b.onContentChanged();
    }

    public void b(c.b.p.i.g gVar) {
        if (this.F) {
            return;
        }
        this.F = true;
        this.l.g();
        Window.Callback callbackH = h();
        if (callbackH != null && !this.M) {
            callbackH.onPanelClosed(108, gVar);
        }
        this.F = false;
    }

    public final boolean b(j jVar, KeyEvent keyEvent) {
        c0 c0Var;
        Resources.Theme themeNewTheme;
        c0 c0Var2;
        c0 c0Var3;
        if (this.M) {
            return false;
        }
        if (jVar.m) {
            return true;
        }
        j jVar2 = this.H;
        if (jVar2 != null && jVar2 != jVar) {
            a(jVar2, false);
        }
        Window.Callback callbackH = h();
        if (callbackH != null) {
            jVar.i = callbackH.onCreatePanelView(jVar.a);
        }
        int i2 = jVar.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (c0Var3 = this.l) != null) {
            c0Var3.e();
        }
        if (jVar.i == null && (!z || !(this.i instanceof u))) {
            if (jVar.j == null || jVar.r) {
                if (jVar.j == null) {
                    Context context = this.f464e;
                    int i3 = jVar.a;
                    if ((i3 == 0 || i3 == 108) && this.l != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(c.b.a.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(c.b.a.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(c.b.a.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            c.b.p.c cVar = new c.b.p.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    c.b.p.i.g gVar = new c.b.p.i.g(context);
                    gVar.f592e = this;
                    jVar.a(gVar);
                    if (jVar.j == null) {
                        return false;
                    }
                }
                if (z && this.l != null) {
                    if (this.m == null) {
                        this.m = new c();
                    }
                    this.l.a(jVar.j, this.m);
                }
                jVar.j.j();
                if (!callbackH.onCreatePanelMenu(jVar.a, jVar.j)) {
                    jVar.a(null);
                    if (z && (c0Var = this.l) != null) {
                        c0Var.a(null, this.m);
                    }
                    return false;
                }
                jVar.r = false;
            }
            jVar.j.j();
            Bundle bundle = jVar.s;
            if (bundle != null) {
                jVar.j.a(bundle);
                jVar.s = null;
            }
            if (!callbackH.onPreparePanel(0, jVar.i, jVar.j)) {
                if (z && (c0Var2 = this.l) != null) {
                    c0Var2.a(null, this.m);
                }
                jVar.j.i();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            jVar.p = z2;
            jVar.j.setQwertyMode(z2);
            jVar.j.i();
        }
        jVar.m = true;
        jVar.n = false;
        this.H = jVar;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    @Override // c.b.k.l
    public void c() {
        l.b(this);
        if (this.T) {
            this.f.getDecorView().removeCallbacks(this.V);
        }
        this.L = false;
        this.M = true;
        if (this.N != -100) {
            Object obj = this.f463d;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                a0.put(this.f463d.getClass().getName(), Integer.valueOf(this.N));
            } else {
                a0.remove(this.f463d.getClass().getName());
            }
        } else {
            a0.remove(this.f463d.getClass().getName());
        }
        c.b.k.a aVar = this.i;
        if (aVar != null) {
            aVar.g();
        }
        g gVar = this.R;
        if (gVar != null) {
            gVar.a();
        }
        g gVar2 = this.S;
        if (gVar2 != null) {
            gVar2.a();
        }
    }

    public void c(int i2) {
        j jVarD;
        j jVarD2 = d(i2);
        if (jVarD2.j != null) {
            Bundle bundle = new Bundle();
            jVarD2.j.b(bundle);
            if (bundle.size() > 0) {
                jVarD2.s = bundle;
            }
            jVarD2.j.j();
            jVarD2.j.clear();
        }
        jVarD2.r = true;
        jVarD2.q = true;
        if ((i2 != 108 && i2 != 0) || this.l == null || (jVarD = d(0)) == null) {
            return;
        }
        jVarD.m = false;
        b(jVarD, (KeyEvent) null);
    }

    public j d(int i2) {
        j[] jVarArr = this.G;
        if (jVarArr == null || jVarArr.length <= i2) {
            j[] jVarArr2 = new j[i2 + 1];
            if (jVarArr != null) {
                System.arraycopy(jVarArr, 0, jVarArr2, 0, jVarArr.length);
            }
            this.G = jVarArr2;
            jVarArr = jVarArr2;
        }
        j jVar = jVarArr[i2];
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(i2);
        jVarArr[i2] = jVar2;
        return jVar2;
    }

    public boolean d() {
        return a(true);
    }

    public void e() {
        c.h.l.u uVar = this.s;
        if (uVar != null) {
            uVar.a();
        }
    }

    public final void e(int i2) {
        this.U = (1 << i2) | this.U;
        if (this.T) {
            return;
        }
        c.h.l.p.a(this.f.getDecorView(), this.V);
        this.T = true;
    }

    public final void f() {
        ViewGroup viewGroup;
        if (this.u) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.f464e.obtainStyledAttributes(c.b.j.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(c.b.j.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c.b.j.AppCompatTheme_windowNoTitle, false)) {
            a(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(c.b.j.AppCompatTheme_windowActionBar, false)) {
            a(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c.b.j.AppCompatTheme_windowActionBarOverlay, false)) {
            a(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c.b.j.AppCompatTheme_windowActionModeOverlay, false)) {
            a(10);
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(c.b.j.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        g();
        this.f.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f464e);
        if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.C ? c.b.g.abc_screen_simple_overlay_action_mode : c.b.g.abc_screen_simple, (ViewGroup) null);
        } else if (this.D) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(c.b.g.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            this.f464e.getTheme().resolveAttribute(c.b.a.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new c.b.p.c(this.f464e, typedValue.resourceId) : this.f464e).inflate(c.b.g.abc_screen_toolbar, (ViewGroup) null);
            c0 c0Var = (c0) viewGroup.findViewById(c.b.f.decor_content_parent);
            this.l = c0Var;
            c0Var.setWindowCallback(h());
            if (this.B) {
                this.l.a(109);
            }
            if (this.y) {
                this.l.a(2);
            }
            if (this.z) {
                this.l.a(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sbA = d.a.a.a.a.a("AppCompat does not support the current theme features: { windowActionBar: ");
            sbA.append(this.A);
            sbA.append(", windowActionBarOverlay: ");
            sbA.append(this.B);
            sbA.append(", android:windowIsFloating: ");
            sbA.append(this.D);
            sbA.append(", windowActionModeOverlay: ");
            sbA.append(this.C);
            sbA.append(", windowNoTitle: ");
            sbA.append(this.E);
            sbA.append(" }");
            throw new IllegalArgumentException(sbA.toString());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            c.h.l.p.a(viewGroup, new n(this));
        } else if (viewGroup instanceof g0) {
            ((g0) viewGroup).setOnFitSystemWindowsListener(new o(this));
        }
        if (this.l == null) {
            this.w = (TextView) viewGroup.findViewById(c.b.f.title);
        }
        d1.b(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(c.b.f.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new p(this));
        this.v = viewGroup;
        Object obj = this.f463d;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.k;
        if (!TextUtils.isEmpty(title)) {
            c0 c0Var2 = this.l;
            if (c0Var2 != null) {
                c0Var2.setWindowTitle(title);
            } else {
                c.b.k.a aVar = this.i;
                if (aVar != null) {
                    aVar.a(title);
                } else {
                    TextView textView = this.w;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.v.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (c.h.l.p.y(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = this.f464e.obtainStyledAttributes(c.b.j.AppCompatTheme);
        typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(c.b.j.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(c.b.j.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(c.b.j.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(c.b.j.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes2.getValue(c.b.j.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.u = true;
        j jVarD = d(0);
        if (this.M) {
            return;
        }
        if (jVarD == null || jVarD.j == null) {
            e(108);
        }
    }

    public final void g() {
        if (this.f == null) {
            Object obj = this.f463d;
            if (obj instanceof Activity) {
                a(((Activity) obj).getWindow());
            }
        }
        if (this.f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final Window.Callback h() {
        return this.f.getCallback();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void i() {
        x xVar;
        c.b.k.a aVar;
        f();
        if (this.A && this.i == null) {
            Object obj = this.f463d;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    xVar = new x((Dialog) this.f463d);
                }
                aVar = this.i;
                if (aVar != null) {
                    aVar.b(this.W);
                }
            }
            xVar = new x((Activity) this.f463d, this.B);
            this.i = xVar;
            aVar = this.i;
            if (aVar != null) {
                aVar.b(this.W);
            }
        }
    }

    public final boolean j() {
        ViewGroup viewGroup;
        return this.u && (viewGroup = this.v) != null && c.h.l.p.y(viewGroup);
    }

    public final void k() {
        if (this.u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        t tVar;
        boolean z2 = false;
        if (this.Z == null) {
            String string = this.f464e.obtainStyledAttributes(c.b.j.AppCompatTheme).getString(c.b.j.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                tVar = new t();
            } else {
                try {
                    this.Z = (t) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    tVar = new t();
                    this.Z = tVar;
                }
            }
            this.Z = tVar;
        }
        if (b0) {
            if (!(attributeSet instanceof XmlPullParser)) {
                ViewParent parent = (ViewParent) view;
                if (parent != null) {
                    View decorView = this.f.getDecorView();
                    while (true) {
                        if (parent == null) {
                            z2 = true;
                            break;
                        }
                        if (parent == decorView || !(parent instanceof View) || c.h.l.p.x((View) parent)) {
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z2 = true;
                break;
            }
            z = z2;
        } else {
            z = false;
        }
        t tVar2 = this.Z;
        boolean z3 = b0;
        c1.a();
        return tVar2.createView(view, str, context, attributeSet, z, z3, true, false);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
