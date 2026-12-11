package c.b.k;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import c.b.q.c1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j extends c.k.d.e implements k, c.h.d.l {
    public l o;
    public Resources p;

    @Override // c.b.k.k
    public c.b.p.a a(c.b.p.a.InterfaceC0013a interfaceC0013a) {
        return null;
    }

    public void a(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        m mVar = (m) h();
        if (mVar.f463d instanceof Activity) {
            mVar.i();
            a aVar = mVar.i;
            if (aVar instanceof x) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            mVar.j = null;
            if (aVar != null) {
                aVar.g();
            }
            if (toolbar != null) {
                Object obj = mVar.f463d;
                u uVar = new u(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : mVar.k, mVar.g);
                mVar.i = uVar;
                window = mVar.f;
                callback = uVar.f488c;
            } else {
                mVar.i = null;
                window = mVar.f;
                callback = mVar.g;
            }
            window.setCallback(callback);
            mVar.b();
        }
    }

    @Override // c.b.k.k
    public void a(c.b.p.a aVar) {
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h().a(view, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0183  */
    /* JADX WARN: Code duplicated, block: B:105:0x0189  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:126:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x011e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0129  */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:85:0x0142  */
    /* JADX WARN: Code duplicated, block: B:88:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0160  */
    /* JADX WARN: Code duplicated, block: B:94:0x016b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        c.b.p.c cVar;
        boolean z;
        Resources.Theme theme;
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        LocaleList locales;
        LocaleList locales2;
        m mVar = (m) h();
        mVar.J = true;
        int i42 = mVar.N;
        if (i42 == -100) {
            i42 = -100;
        }
        int iA = mVar.a(context, i42);
        Configuration configuration3 = null;
        if (m.e0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(mVar.a(context, iA, (Configuration) null));
            } catch (IllegalStateException unused) {
                if (context instanceof c.b.p.c) {
                    ((c.b.p.c) context).a(mVar.a(context, iA, (Configuration) null));
                } else if (m.d0) {
                    configuration = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration2 != null) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i2 = configuration.mcc;
                            i3 = configuration2.mcc;
                            if (i2 != i3) {
                                configuration3.mcc = i3;
                            }
                            i4 = configuration.mnc;
                            i5 = configuration2.mnc;
                            if (i4 != i5) {
                                configuration3.mnc = i5;
                            }
                            if (Build.VERSION.SDK_INT >= 24) {
                                locales = configuration.getLocales();
                                locales2 = configuration2.getLocales();
                                if (!locales.equals(locales2)) {
                                    configuration3.setLocales(locales2);
                                    configuration3.locale = configuration2.locale;
                                }
                            } else if (!b.a.a.a.a.c(configuration.locale, configuration2.locale)) {
                                configuration3.locale = configuration2.locale;
                            }
                            i6 = configuration.touchscreen;
                            i7 = configuration2.touchscreen;
                            if (i6 != i7) {
                                configuration3.touchscreen = i7;
                            }
                            i8 = configuration.keyboard;
                            i9 = configuration2.keyboard;
                            if (i8 != i9) {
                                configuration3.keyboard = i9;
                            }
                            i10 = configuration.keyboardHidden;
                            i11 = configuration2.keyboardHidden;
                            if (i10 != i11) {
                                configuration3.keyboardHidden = i11;
                            }
                            i12 = configuration.navigation;
                            i13 = configuration2.navigation;
                            if (i12 != i13) {
                                configuration3.navigation = i13;
                            }
                            i14 = configuration.navigationHidden;
                            i15 = configuration2.navigationHidden;
                            if (i14 != i15) {
                                configuration3.navigationHidden = i15;
                            }
                            i16 = configuration.orientation;
                            i17 = configuration2.orientation;
                            if (i16 != i17) {
                                configuration3.orientation = i17;
                            }
                            i18 = configuration.screenLayout & 15;
                            i19 = configuration2.screenLayout & 15;
                            if (i18 != i19) {
                                configuration3.screenLayout |= i19;
                            }
                            i20 = configuration.screenLayout & 192;
                            i21 = configuration2.screenLayout & 192;
                            if (i20 != i21) {
                                configuration3.screenLayout |= i21;
                            }
                            i22 = configuration.screenLayout & 48;
                            i23 = configuration2.screenLayout & 48;
                            if (i22 != i23) {
                                configuration3.screenLayout |= i23;
                            }
                            i24 = configuration.screenLayout & 768;
                            i25 = configuration2.screenLayout & 768;
                            if (i24 != i25) {
                                configuration3.screenLayout |= i25;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                i38 = configuration.colorMode & 3;
                                i39 = configuration2.colorMode & 3;
                                if (i38 != i39) {
                                    configuration3.colorMode |= i39;
                                }
                                i40 = configuration.colorMode & 12;
                                i41 = configuration2.colorMode & 12;
                                if (i40 != i41) {
                                    configuration3.colorMode |= i41;
                                }
                            }
                            i26 = configuration.uiMode & 15;
                            i27 = configuration2.uiMode & 15;
                            if (i26 != i27) {
                                configuration3.uiMode |= i27;
                            }
                            i28 = configuration.uiMode & 48;
                            i29 = configuration2.uiMode & 48;
                            if (i28 != i29) {
                                configuration3.uiMode |= i29;
                            }
                            i30 = configuration.screenWidthDp;
                            i31 = configuration2.screenWidthDp;
                            if (i30 != i31) {
                                configuration3.screenWidthDp = i31;
                            }
                            i32 = configuration.screenHeightDp;
                            i33 = configuration2.screenHeightDp;
                            if (i32 != i33) {
                                configuration3.screenHeightDp = i33;
                            }
                            i34 = configuration.smallestScreenWidthDp;
                            i35 = configuration2.smallestScreenWidthDp;
                            if (i34 != i35) {
                                configuration3.smallestScreenWidthDp = i35;
                            }
                            if (Build.VERSION.SDK_INT >= 17) {
                                i36 = configuration.densityDpi;
                                i37 = configuration2.densityDpi;
                                if (i36 != i37) {
                                    configuration3.densityDpi = i37;
                                }
                            }
                        }
                    }
                    Configuration configurationA = mVar.a(context, iA, configuration3);
                    cVar = new c.b.p.c(context, c.b.i.Theme_AppCompat_Empty);
                    cVar.a(configurationA);
                    z = false;
                    z = context.getTheme() != null;
                    if (z) {
                        theme = cVar.getTheme();
                        i = Build.VERSION.SDK_INT;
                        if (i >= 29) {
                            theme.rebase();
                        } else if (i >= 23) {
                            c.h.e.c.h.a(theme);
                        }
                    }
                    context = cVar;
                }
            }
        } else if (context instanceof c.b.p.c) {
            try {
                ((c.b.p.c) context).a(mVar.a(context, iA, (Configuration) null));
            } catch (IllegalStateException unused2) {
                if (m.d0) {
                    try {
                        configuration = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
                        configuration2 = context.getResources().getConfiguration();
                        if (!configuration.equals(configuration2)) {
                            configuration3 = new Configuration();
                            configuration3.fontScale = 0.0f;
                            if (configuration2 != null) {
                                f = configuration.fontScale;
                                f2 = configuration2.fontScale;
                                if (f != f2) {
                                    configuration3.fontScale = f2;
                                }
                                i2 = configuration.mcc;
                                i3 = configuration2.mcc;
                                if (i2 != i3) {
                                    configuration3.mcc = i3;
                                }
                                i4 = configuration.mnc;
                                i5 = configuration2.mnc;
                                if (i4 != i5) {
                                    configuration3.mnc = i5;
                                }
                                if (Build.VERSION.SDK_INT >= 24) {
                                    locales = configuration.getLocales();
                                    locales2 = configuration2.getLocales();
                                    if (!locales.equals(locales2)) {
                                        configuration3.setLocales(locales2);
                                        configuration3.locale = configuration2.locale;
                                    }
                                } else if (!b.a.a.a.a.c(configuration.locale, configuration2.locale)) {
                                    configuration3.locale = configuration2.locale;
                                }
                                i6 = configuration.touchscreen;
                                i7 = configuration2.touchscreen;
                                if (i6 != i7) {
                                    configuration3.touchscreen = i7;
                                }
                                i8 = configuration.keyboard;
                                i9 = configuration2.keyboard;
                                if (i8 != i9) {
                                    configuration3.keyboard = i9;
                                }
                                i10 = configuration.keyboardHidden;
                                i11 = configuration2.keyboardHidden;
                                if (i10 != i11) {
                                    configuration3.keyboardHidden = i11;
                                }
                                i12 = configuration.navigation;
                                i13 = configuration2.navigation;
                                if (i12 != i13) {
                                    configuration3.navigation = i13;
                                }
                                i14 = configuration.navigationHidden;
                                i15 = configuration2.navigationHidden;
                                if (i14 != i15) {
                                    configuration3.navigationHidden = i15;
                                }
                                i16 = configuration.orientation;
                                i17 = configuration2.orientation;
                                if (i16 != i17) {
                                    configuration3.orientation = i17;
                                }
                                i18 = configuration.screenLayout & 15;
                                i19 = configuration2.screenLayout & 15;
                                if (i18 != i19) {
                                    configuration3.screenLayout |= i19;
                                }
                                i20 = configuration.screenLayout & 192;
                                i21 = configuration2.screenLayout & 192;
                                if (i20 != i21) {
                                    configuration3.screenLayout |= i21;
                                }
                                i22 = configuration.screenLayout & 48;
                                i23 = configuration2.screenLayout & 48;
                                if (i22 != i23) {
                                    configuration3.screenLayout |= i23;
                                }
                                i24 = configuration.screenLayout & 768;
                                i25 = configuration2.screenLayout & 768;
                                if (i24 != i25) {
                                    configuration3.screenLayout |= i25;
                                }
                                if (Build.VERSION.SDK_INT >= 26) {
                                    i38 = configuration.colorMode & 3;
                                    i39 = configuration2.colorMode & 3;
                                    if (i38 != i39) {
                                        configuration3.colorMode |= i39;
                                    }
                                    i40 = configuration.colorMode & 12;
                                    i41 = configuration2.colorMode & 12;
                                    if (i40 != i41) {
                                        configuration3.colorMode |= i41;
                                    }
                                }
                                i26 = configuration.uiMode & 15;
                                i27 = configuration2.uiMode & 15;
                                if (i26 != i27) {
                                    configuration3.uiMode |= i27;
                                }
                                i28 = configuration.uiMode & 48;
                                i29 = configuration2.uiMode & 48;
                                if (i28 != i29) {
                                    configuration3.uiMode |= i29;
                                }
                                i30 = configuration.screenWidthDp;
                                i31 = configuration2.screenWidthDp;
                                if (i30 != i31) {
                                    configuration3.screenWidthDp = i31;
                                }
                                i32 = configuration.screenHeightDp;
                                i33 = configuration2.screenHeightDp;
                                if (i32 != i33) {
                                    configuration3.screenHeightDp = i33;
                                }
                                i34 = configuration.smallestScreenWidthDp;
                                i35 = configuration2.smallestScreenWidthDp;
                                if (i34 != i35) {
                                    configuration3.smallestScreenWidthDp = i35;
                                }
                                if (Build.VERSION.SDK_INT >= 17) {
                                    i36 = configuration.densityDpi;
                                    i37 = configuration2.densityDpi;
                                    if (i36 != i37) {
                                        configuration3.densityDpi = i37;
                                    }
                                }
                            }
                        }
                        Configuration configurationA2 = mVar.a(context, iA, configuration3);
                        cVar = new c.b.p.c(context, c.b.i.Theme_AppCompat_Empty);
                        cVar.a(configurationA2);
                        z = false;
                        try {
                            z = context.getTheme() != null;
                        } catch (NullPointerException unused3) {
                        }
                        if (z) {
                            theme = cVar.getTheme();
                            i = Build.VERSION.SDK_INT;
                            if (i >= 29) {
                                theme.rebase();
                            } else if (i >= 23) {
                                c.h.e.c.h.a(theme);
                            }
                        }
                        context = cVar;
                    } catch (PackageManager.NameNotFoundException e2) {
                        throw new RuntimeException("Application failed to obtain resources from itself", e2);
                    }
                }
            }
        } else if (m.d0) {
            configuration = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration2 != null && configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i2 = configuration.mcc;
                    i3 = configuration2.mcc;
                    if (i2 != i3) {
                        configuration3.mcc = i3;
                    }
                    i4 = configuration.mnc;
                    i5 = configuration2.mnc;
                    if (i4 != i5) {
                        configuration3.mnc = i5;
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        locales = configuration.getLocales();
                        locales2 = configuration2.getLocales();
                        if (!locales.equals(locales2)) {
                            configuration3.setLocales(locales2);
                            configuration3.locale = configuration2.locale;
                        }
                    } else if (!b.a.a.a.a.c(configuration.locale, configuration2.locale)) {
                        configuration3.locale = configuration2.locale;
                    }
                    i6 = configuration.touchscreen;
                    i7 = configuration2.touchscreen;
                    if (i6 != i7) {
                        configuration3.touchscreen = i7;
                    }
                    i8 = configuration.keyboard;
                    i9 = configuration2.keyboard;
                    if (i8 != i9) {
                        configuration3.keyboard = i9;
                    }
                    i10 = configuration.keyboardHidden;
                    i11 = configuration2.keyboardHidden;
                    if (i10 != i11) {
                        configuration3.keyboardHidden = i11;
                    }
                    i12 = configuration.navigation;
                    i13 = configuration2.navigation;
                    if (i12 != i13) {
                        configuration3.navigation = i13;
                    }
                    i14 = configuration.navigationHidden;
                    i15 = configuration2.navigationHidden;
                    if (i14 != i15) {
                        configuration3.navigationHidden = i15;
                    }
                    i16 = configuration.orientation;
                    i17 = configuration2.orientation;
                    if (i16 != i17) {
                        configuration3.orientation = i17;
                    }
                    i18 = configuration.screenLayout & 15;
                    i19 = configuration2.screenLayout & 15;
                    if (i18 != i19) {
                        configuration3.screenLayout |= i19;
                    }
                    i20 = configuration.screenLayout & 192;
                    i21 = configuration2.screenLayout & 192;
                    if (i20 != i21) {
                        configuration3.screenLayout |= i21;
                    }
                    i22 = configuration.screenLayout & 48;
                    i23 = configuration2.screenLayout & 48;
                    if (i22 != i23) {
                        configuration3.screenLayout |= i23;
                    }
                    i24 = configuration.screenLayout & 768;
                    i25 = configuration2.screenLayout & 768;
                    if (i24 != i25) {
                        configuration3.screenLayout |= i25;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        i38 = configuration.colorMode & 3;
                        i39 = configuration2.colorMode & 3;
                        if (i38 != i39) {
                            configuration3.colorMode |= i39;
                        }
                        i40 = configuration.colorMode & 12;
                        i41 = configuration2.colorMode & 12;
                        if (i40 != i41) {
                            configuration3.colorMode |= i41;
                        }
                    }
                    i26 = configuration.uiMode & 15;
                    i27 = configuration2.uiMode & 15;
                    if (i26 != i27) {
                        configuration3.uiMode |= i27;
                    }
                    i28 = configuration.uiMode & 48;
                    i29 = configuration2.uiMode & 48;
                    if (i28 != i29) {
                        configuration3.uiMode |= i29;
                    }
                    i30 = configuration.screenWidthDp;
                    i31 = configuration2.screenWidthDp;
                    if (i30 != i31) {
                        configuration3.screenWidthDp = i31;
                    }
                    i32 = configuration.screenHeightDp;
                    i33 = configuration2.screenHeightDp;
                    if (i32 != i33) {
                        configuration3.screenHeightDp = i33;
                    }
                    i34 = configuration.smallestScreenWidthDp;
                    i35 = configuration2.smallestScreenWidthDp;
                    if (i34 != i35) {
                        configuration3.smallestScreenWidthDp = i35;
                    }
                    if (Build.VERSION.SDK_INT >= 17) {
                        i36 = configuration.densityDpi;
                        i37 = configuration2.densityDpi;
                        if (i36 != i37) {
                            configuration3.densityDpi = i37;
                        }
                    }
                }
            }
            Configuration configurationA3 = mVar.a(context, iA, configuration3);
            cVar = new c.b.p.c(context, c.b.i.Theme_AppCompat_Empty);
            cVar.a(configurationA3);
            z = false;
            z = context.getTheme() != null;
            if (z) {
                theme = cVar.getTheme();
                i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    theme.rebase();
                } else if (i >= 23) {
                    c.h.e.c.h.a(theme);
                }
            }
            context = cVar;
        }
        super.attachBaseContext(context);
    }

    @Override // c.b.k.k
    public void b(c.b.p.a aVar) {
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        a aVarI = i();
        if (getWindow().hasFeature(0)) {
            if (aVarI == null || !aVarI.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // c.h.d.l
    public Intent d() {
        return b.a.a.a.a.a((Activity) this);
    }

    @Override // c.h.d.d, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a aVarI = i();
        if (keyCode == 82 && aVarI != null && aVarI.a(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        m mVar = (m) h();
        mVar.f();
        return (T) mVar.f.findViewById(i);
    }

    @Override // c.k.d.e
    public void g() {
        h().b();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        m mVar = (m) h();
        if (mVar.j == null) {
            mVar.i();
            a aVar = mVar.i;
            mVar.j = new c.b.p.f(aVar != null ? aVar.d() : mVar.f464e);
        }
        return mVar.j;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.p == null) {
            c1.a();
        }
        Resources resources = this.p;
        return resources == null ? super.getResources() : resources;
    }

    public l h() {
        if (this.o == null) {
            this.o = l.a(this, this);
        }
        return this.o;
    }

    public a i() {
        m mVar = (m) h();
        mVar.i();
        return mVar.i;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        h().b();
    }

    public boolean j() {
        Intent intentA = b.a.a.a.a.a((Activity) this);
        if (intentA == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentA)) {
            navigateUpTo(intentA);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Intent intentD = d();
        if (intentD == null) {
            intentD = b.a.a.a.a.a((Activity) this);
        }
        if (intentD != null) {
            ComponentName component = intentD.getComponent();
            if (component == null) {
                component = intentD.resolveActivity(getPackageManager());
            }
            int size = arrayList.size();
            while (true) {
                try {
                    Intent intentA2 = b.a.a.a.a.a((Context) this, component);
                    if (intentA2 == null) {
                        break;
                    }
                    arrayList.add(size, intentA2);
                    component = intentA2.getComponent();
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e2);
                }
            }
            arrayList.add(intentD);
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        c.h.e.a.a(this, intentArr, null);
        try {
            c.h.d.a.a((Activity) this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // c.k.d.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.p != null) {
            this.p.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        m mVar = (m) h();
        if (mVar.A && mVar.u) {
            mVar.i();
            a aVar = mVar.i;
            if (aVar != null) {
                aVar.a(configuration);
            }
        }
        c.b.q.j.a().a(mVar.f464e);
        mVar.a(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        l lVarH = h();
        lVarH.a();
        lVarH.a(bundle);
        super.onCreate(bundle);
    }

    @Override // c.k.d.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h().c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if ((Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // c.k.d.e, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        a aVarI = i();
        if (menuItem.getItemId() != 16908332 || aVarI == null || (aVarI.c() & 4) == 0) {
            return false;
        }
        return j();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // c.k.d.e, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((m) h()).f();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m mVar = (m) h();
        mVar.i();
        a aVar = mVar.i;
        if (aVar != null) {
            aVar.e(true);
        }
    }

    @Override // c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (((m) h()) == null) {
            throw null;
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onStart() {
        super.onStart();
        m mVar = (m) h();
        mVar.L = true;
        mVar.d();
    }

    @Override // c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
        m mVar = (m) h();
        mVar.L = false;
        mVar.i();
        a aVar = mVar.i;
        if (aVar != null) {
            aVar.e(false);
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        h().a(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        a aVarI = i();
        if (getWindow().hasFeature(0)) {
            if (aVarI == null || !aVarI.h()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        h().b(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h().a(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h().b(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        ((m) h()).O = i;
    }
}
