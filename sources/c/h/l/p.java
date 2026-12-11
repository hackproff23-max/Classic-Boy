package c.h.l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static WeakHashMap<View, String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakHashMap<View, u> f1078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f1079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f1080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ThreadLocal<Rect> f1081e;

    public class a implements View.OnApplyWindowInsetsListener {
        public final /* synthetic */ l a;

        public a(l lVar) {
            this.a = lVar;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            if (windowInsets == null) {
                throw null;
            }
            return this.a.a(view, new y(windowInsets)).g();
        }
    }

    public static abstract class b<T> {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f1082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1083c;

        public b(int i, Class<T> cls, int i2) {
            this.a = i;
            this.f1082b = cls;
            this.f1083c = i2;
        }

        public b(int i, Class<T> cls, int i2, int i3) {
            this.a = i;
            this.f1082b = cls;
            this.f1083c = i3;
        }

        public abstract T a(View view);

        public abstract void a(View view, T t);

        public boolean a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        public abstract boolean a(T t, T t2);

        public T b(View view) {
            if (Build.VERSION.SDK_INT >= this.f1083c) {
                return a(view);
            }
            if (!(Build.VERSION.SDK_INT >= 19)) {
                return null;
            }
            T t = (T) view.getTag(this.a);
            if (this.f1082b.isInstance(t)) {
                return t;
            }
            return null;
        }
    }

    public interface c {
        boolean a(View view, KeyEvent keyEvent);
    }

    public static class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f1084d = new ArrayList<>();
        public WeakHashMap<View, Boolean> a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f1085b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f1086c = null;

        public static d a(View view) {
            d dVar = (d) view.getTag(c.h.b.tag_unhandled_key_event_manager);
            if (dVar != null) {
                return dVar;
            }
            d dVar2 = new d();
            view.setTag(c.h.b.tag_unhandled_key_event_manager, dVar2);
            return dVar2;
        }

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final void a() {
            WeakHashMap<View, Boolean> weakHashMap = this.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            if (f1084d.isEmpty()) {
                return;
            }
            synchronized (f1084d) {
                if (this.a == null) {
                    this.a = new WeakHashMap<>();
                }
                for (int size = f1084d.size() - 1; size >= 0; size--) {
                    View view = f1084d.get(size).get();
                    if (view == null) {
                        f1084d.remove(size);
                    } else {
                        this.a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        public final boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(c.h.b.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((c) arrayList.get(size)).a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new AtomicInteger(1);
        f1078b = null;
        f1080d = false;
        new WeakHashMap();
    }

    public static boolean A(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    public static boolean B(View view) {
        Boolean boolB = new q(c.h.b.tag_screen_reader_focusable, Boolean.class, 28).b(view);
        if (boolB == null) {
            return false;
        }
        return boolB.booleanValue();
    }

    public static void C(View view) {
        view.postInvalidateOnAnimation();
    }

    public static void D(View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            view.requestApplyInsets();
        } else {
            view.requestFitSystemWindows();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof f) {
            ((f) view).stopNestedScroll();
        }
    }

    public static void F(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static Rect a() {
        if (f1081e == null) {
            f1081e = new ThreadLocal<>();
        }
        Rect rect = f1081e.get();
        if (rect == null) {
            rect = new Rect();
            f1081e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static u a(View view) {
        if (f1078b == null) {
            f1078b = new WeakHashMap<>();
        }
        u uVar = f1078b.get(view);
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(view);
        f1078b.put(view, uVar2);
        return uVar2;
    }

    public static y a(View view, y yVar) {
        WindowInsets windowInsetsG;
        return (Build.VERSION.SDK_INT < 21 || (windowInsetsG = yVar.g()) == null || view.dispatchApplyWindowInsets(windowInsetsG).equals(windowInsetsG)) ? yVar : new y(windowInsetsG);
    }

    public static y a(View view, y yVar, Rect rect) {
        if (Build.VERSION.SDK_INT < 21) {
            return yVar;
        }
        WindowInsets windowInsetsG = yVar.g();
        if (windowInsetsG != null) {
            return y.a(view.computeSystemWindowInsets(windowInsetsG, rect));
        }
        rect.setEmpty();
        return yVar;
    }

    public static void a(int i, View view) {
        ArrayList arrayList = (ArrayList) view.getTag(c.h.b.tag_accessibility_actions);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(c.h.b.tag_accessibility_actions, arrayList);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((c.h.l.z.b.a) arrayList.get(i2)).a() == i) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    public static void a(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    public static void a(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            Object parent = view.getParent();
            if (parent instanceof View) {
                F((View) parent);
            }
        }
    }

    public static void a(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    public static void a(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    public static void a(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    public static void a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void a(View view, c.h.l.a aVar) {
        if (aVar == null && (c(view) instanceof c.h.l.a.C0027a)) {
            aVar = new c.h.l.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f1066b);
    }

    public static void a(View view, l lVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            if (lVar == null) {
                view.setOnApplyWindowInsetsListener(null);
            } else {
                view.setOnApplyWindowInsetsListener(new a(lVar));
            }
        }
    }

    public static void a(View view, n nVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (nVar != null ? nVar.a : null));
        }
    }

    public static void a(View view, c.h.l.z.b.a aVar, CharSequence charSequence, c.h.l.z.d dVar) {
        if (dVar == null && charSequence == null) {
            f(view, aVar.a());
            return;
        }
        c.h.l.z.b.a aVar2 = new c.h.l.z.b.a(null, aVar.f1108b, charSequence, dVar, aVar.f1109c);
        if (Build.VERSION.SDK_INT >= 21) {
            c.h.l.a aVarB = b(view);
            if (aVarB == null) {
                aVarB = new c.h.l.a();
            }
            a(view, aVarB);
            a(aVar2.a(), view);
            ArrayList arrayList = (ArrayList) view.getTag(c.h.b.tag_accessibility_actions);
            if (arrayList == null) {
                arrayList = new ArrayList();
                view.setTag(c.h.b.tag_accessibility_actions, arrayList);
            }
            arrayList.add(aVar2);
            c(view, 0);
        }
    }

    public static void a(View view, c.h.l.z.b bVar) {
        view.onInitializeAccessibilityNodeInfo(bVar.a);
    }

    public static void a(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void a(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    public static void a(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (a == null) {
            a = new WeakHashMap<>();
        }
        a.put(view, str);
    }

    public static void a(View view, boolean z) {
        s sVar = new s(c.h.b.tag_accessibility_heading, Boolean.class, 28);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (Build.VERSION.SDK_INT >= sVar.f1083c) {
            sVar.a(view, boolValueOf);
            return;
        }
        if ((Build.VERSION.SDK_INT >= 19) && sVar.a(sVar.b(view), boolValueOf)) {
            c.h.l.a aVarB = b(view);
            if (aVarB == null) {
                aVarB = new c.h.l.a();
            }
            a(view, aVarB);
            view.setTag(sVar.a, boolValueOf);
            c(view, 0);
        }
    }

    public static boolean a(View view, int i, Bundle bundle) {
        return view.performAccessibilityAction(i, bundle);
    }

    public static boolean a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        d dVarA = d.a(view);
        if (dVarA == null) {
            throw null;
        }
        if (keyEvent.getAction() == 0) {
            dVarA.a();
        }
        View viewA = dVarA.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (dVarA.f1085b == null) {
                    dVarA.f1085b = new SparseArray<>();
                }
                dVarA.f1085b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static c.h.l.a b(View view) {
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        if (accessibilityDelegateC == null) {
            return null;
        }
        return accessibilityDelegateC instanceof c.h.l.a.C0027a ? ((c.h.l.a.C0027a) accessibilityDelegateC).a : new c.h.l.a(accessibilityDelegateC);
    }

    public static y b(View view, y yVar) {
        WindowInsets windowInsetsG;
        if (Build.VERSION.SDK_INT < 21 || (windowInsetsG = yVar.g()) == null) {
            return yVar;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsG);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsG) ? new y(windowInsetsOnApplyWindowInsets) : yVar;
    }

    public static void b(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    public static void b(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            Object parent = view.getParent();
            if (parent instanceof View) {
                F((View) parent);
            }
        }
    }

    public static void b(View view, boolean z) {
        view.setHasTransientState(z);
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        int iIndexOfKey;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        d dVarA = d.a(view);
        WeakReference<KeyEvent> weakReference = dVarA.f1086c;
        if (weakReference != null && weakReference.get() == keyEvent) {
            return false;
        }
        dVarA.f1086c = new WeakReference<>(keyEvent);
        WeakReference<View> weakReferenceValueAt = null;
        if (dVarA.f1085b == null) {
            dVarA.f1085b = new SparseArray<>();
        }
        SparseArray<WeakReference<View>> sparseArray = dVarA.f1085b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReferenceValueAt = sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReferenceValueAt == null) {
            weakReferenceValueAt = sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReferenceValueAt == null) {
            return false;
        }
        View view2 = weakReferenceValueAt.get();
        if (view2 != null && x(view2)) {
            dVarA.b(view2, keyEvent);
        }
        return true;
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f1080d) {
            return null;
        }
        if (f1079c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1079c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1080d = true;
                return null;
            }
        }
        Object obj = f1079c.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static void c(View view, int i) {
        if (((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            boolean z = new r(c.h.b.tag_accessibility_pane_title, CharSequence.class, 8, 28).b(view) != null;
            if ((Build.VERSION.SDK_INT >= 19 ? view.getAccessibilityLiveRegion() : 0) != 0 || (z && view.getVisibility() == 0)) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                }
            }
        }
    }

    public static int d(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    public static void d(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
            return;
        }
        if (i2 < 21) {
            a(view, i);
            return;
        }
        Rect rectA = a();
        boolean z = false;
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectA.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectA.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        a(view, i);
        if (z && rectA.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ColorStateList e(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof o) {
            return ((o) view).getSupportBackgroundTintList();
        }
        return null;
    }

    public static void e(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
            return;
        }
        if (i2 < 21) {
            b(view, i);
            return;
        }
        Rect rectA = a();
        boolean z = false;
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectA.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectA.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        b(view, i);
        if (z && rectA.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectA);
        }
    }

    public static Rect f(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    public static void f(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            a(i, view);
            c(view, 0);
        }
    }

    public static Display g(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (x(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    public static void g(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    public static float h(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    public static void h(View view, int i) {
        if (Build.VERSION.SDK_INT < 19 && i == 4) {
            i = 2;
        }
        view.setImportantForAccessibility(i);
    }

    public static boolean i(View view) {
        return view.getFitsSystemWindows();
    }

    public static int j(View view) {
        return view.getImportantForAccessibility();
    }

    @SuppressLint({"InlinedApi"})
    public static int k(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    public static int l(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    public static int m(View view) {
        return view.getMinimumHeight();
    }

    public static int n(View view) {
        return view.getMinimumWidth();
    }

    public static int o(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingEnd() : view.getPaddingRight();
    }

    public static int p(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingStart() : view.getPaddingLeft();
    }

    public static y q(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return y.a(view.getRootWindowInsets());
        }
        return null;
    }

    public static String r(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = a;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    public static int s(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float t(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    public static boolean u(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean v(View view) {
        return view.hasOverlappingRendering();
    }

    public static boolean w(View view) {
        return view.hasTransientState();
    }

    public static boolean x(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    public static boolean y(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean z(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof f) {
            return ((f) view).isNestedScrollingEnabled();
        }
        return false;
    }
}
