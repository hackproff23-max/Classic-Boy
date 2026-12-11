package c.b.p;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import c.b.p.i.i;
import c.b.p.i.j;
import c.b.q.e0;
import c.b.q.x0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f539e;
    public static final Class<?>[] f;
    public final Object[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f542d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Class<?>[] f543d = {MenuItem.class};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Method f545c;

        public a(Object obj, String str) {
            this.f544b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f545c = cls.getMethod(str, f543d);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f545c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f545c.invoke(this.f544b, menuItem)).booleanValue();
                }
                this.f545c.invoke(this.f544b, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public class b {
        public c.h.l.b A;
        public CharSequence B;
        public CharSequence C;
        public Menu a;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public String z;
        public ColorStateList D = null;
        public PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f546b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f547c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f548d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f549e = 0;
        public boolean f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.a = menu;
        }

        public SubMenu a() {
            this.h = true;
            SubMenu subMenuAddSubMenu = this.a.addSubMenu(this.f546b, this.i, this.j, this.k);
            a(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f541c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        public final void a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i = this.v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.z != null) {
                if (f.this.f541c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                f fVar = f.this;
                if (fVar.f542d == null) {
                    fVar.f542d = fVar.a(fVar.f541c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f542d, this.z));
            }
            if (this.r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).b(true);
                } else if (menuItem instanceof j) {
                    j jVar = (j) menuItem;
                    try {
                        if (jVar.f601e == null) {
                            jVar.f601e = jVar.f600d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.f601e.invoke(jVar.f600d, true);
                    } catch (Exception e2) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                    }
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) a(str, f.f539e, f.this.a));
                z = true;
            }
            int i2 = this.w;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            c.h.l.b bVar = this.A;
            if (bVar != null) {
                if (menuItem instanceof c.h.g.a.b) {
                    ((c.h.g.a.b) menuItem).a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.B;
            boolean z2 = menuItem instanceof c.h.g.a.b;
            if (z2) {
                ((c.h.g.a.b) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.C;
            if (z2) {
                ((c.h.g.a.b) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c2 = this.n;
            int i3 = this.o;
            if (z2) {
                ((c.h.g.a.b) menuItem).setAlphabeticShortcut(c2, i3);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c2, i3);
            }
            char c3 = this.p;
            int i4 = this.q;
            if (z2) {
                ((c.h.g.a.b) menuItem).setNumericShortcut(c3, i4);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setNumericShortcut(c3, i4);
            }
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                if (z2) {
                    ((c.h.g.a.b) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                if (z2) {
                    ((c.h.g.a.b) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f539e = clsArr;
        f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f541c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.f540b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x023e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException(d.a.a.a.a.b("Expecting menu, got ", name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar.f546b = 0;
                        bVar.f547c = 0;
                        bVar.f548d = 0;
                        bVar.f549e = 0;
                        bVar.f = true;
                        bVar.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar.h) {
                            c.h.l.b bVar2 = bVar.A;
                            if (bVar2 == null || !((j.a) bVar2).f602b.hasSubMenu()) {
                                bVar.h = true;
                                bVar.a(bVar.a.add(bVar.f546b, bVar.i, bVar.j, bVar.k));
                            } else {
                                bVar.a();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    TypedArray typedArrayObtainStyledAttributes = f.this.f541c.obtainStyledAttributes(attributeSet, c.b.j.MenuGroup);
                    bVar.f546b = typedArrayObtainStyledAttributes.getResourceId(c.b.j.MenuGroup_android_id, 0);
                    bVar.f547c = typedArrayObtainStyledAttributes.getInt(c.b.j.MenuGroup_android_menuCategory, 0);
                    bVar.f548d = typedArrayObtainStyledAttributes.getInt(c.b.j.MenuGroup_android_orderInCategory, 0);
                    bVar.f549e = typedArrayObtainStyledAttributes.getInt(c.b.j.MenuGroup_android_checkableBehavior, 0);
                    bVar.f = typedArrayObtainStyledAttributes.getBoolean(c.b.j.MenuGroup_android_visible, true);
                    bVar.g = typedArrayObtainStyledAttributes.getBoolean(c.b.j.MenuGroup_android_enabled, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    x0 x0VarA = x0.a(f.this.f541c, attributeSet, c.b.j.MenuItem);
                    bVar.i = x0VarA.g(c.b.j.MenuItem_android_id, 0);
                    bVar.j = (x0VarA.d(c.b.j.MenuItem_android_menuCategory, bVar.f547c) & (-65536)) | (x0VarA.d(c.b.j.MenuItem_android_orderInCategory, bVar.f548d) & 65535);
                    bVar.k = x0VarA.e(c.b.j.MenuItem_android_title);
                    bVar.l = x0VarA.e(c.b.j.MenuItem_android_titleCondensed);
                    bVar.m = x0VarA.g(c.b.j.MenuItem_android_icon, 0);
                    String strD = x0VarA.d(c.b.j.MenuItem_android_alphabeticShortcut);
                    bVar.n = strD == null ? (char) 0 : strD.charAt(0);
                    bVar.o = x0VarA.d(c.b.j.MenuItem_alphabeticModifiers, 4096);
                    String strD2 = x0VarA.d(c.b.j.MenuItem_android_numericShortcut);
                    bVar.p = strD2 == null ? (char) 0 : strD2.charAt(0);
                    bVar.q = x0VarA.d(c.b.j.MenuItem_numericModifiers, 4096);
                    bVar.r = x0VarA.f(c.b.j.MenuItem_android_checkable) ? x0VarA.a(c.b.j.MenuItem_android_checkable, false) : bVar.f549e;
                    bVar.s = x0VarA.a(c.b.j.MenuItem_android_checked, false);
                    bVar.t = x0VarA.a(c.b.j.MenuItem_android_visible, bVar.f);
                    bVar.u = x0VarA.a(c.b.j.MenuItem_android_enabled, bVar.g);
                    bVar.v = x0VarA.d(c.b.j.MenuItem_showAsAction, -1);
                    bVar.z = x0VarA.d(c.b.j.MenuItem_android_onClick);
                    bVar.w = x0VarA.g(c.b.j.MenuItem_actionLayout, 0);
                    bVar.x = x0VarA.d(c.b.j.MenuItem_actionViewClass);
                    String strD3 = x0VarA.d(c.b.j.MenuItem_actionProviderClass);
                    bVar.y = strD3;
                    boolean z3 = strD3 != null;
                    if (z3 && bVar.w == 0 && bVar.x == null) {
                        bVar.A = (c.h.l.b) bVar.a(bVar.y, f, f.this.f540b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar.A = null;
                    }
                    bVar.B = x0VarA.e(c.b.j.MenuItem_contentDescription);
                    bVar.C = x0VarA.e(c.b.j.MenuItem_tooltipText);
                    if (x0VarA.f(c.b.j.MenuItem_iconTintMode)) {
                        bVar.E = e0.a(x0VarA.d(c.b.j.MenuItem_iconTintMode, -1), bVar.E);
                    } else {
                        bVar.E = null;
                    }
                    if (x0VarA.f(c.b.j.MenuItem_iconTint)) {
                        bVar.D = x0VarA.a(c.b.j.MenuItem_iconTint);
                    } else {
                        bVar.D = null;
                    }
                    x0VarA.f768b.recycle();
                    bVar.h = false;
                } else if (name3.equals("menu")) {
                    a(xmlPullParser, attributeSet, bVar.a());
                } else {
                    z2 = true;
                    str = name3;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof c.h.g.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f541c.getResources().getLayout(i);
                    a(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
