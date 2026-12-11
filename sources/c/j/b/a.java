package c.j.b;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import c.e.k;
import c.h.l.p;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c.h.l.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    public static final c.j.b.b<c.h.l.z.b> o = new C0033a();
    public static final c.j.b.c<k<c.h.l.z.b>, c.h.l.z.b> p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1130d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1131e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = RecyclerView.UNDEFINED_DURATION;
    public int l = RecyclerView.UNDEFINED_DURATION;
    public int m = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: c.j.b.a$a, reason: collision with other inner class name */
    public static class C0033a implements c.j.b.b<c.h.l.z.b> {
        public void a(Object obj, Rect rect) {
            ((c.h.l.z.b) obj).a.getBoundsInParent(rect);
        }
    }

    public static class b implements c.j.b.c<k<c.h.l.z.b>, c.h.l.z.b> {
    }

    public class c extends c.h.l.z.c {
        public c() {
        }

        @Override // c.h.l.z.c
        public c.h.l.z.b a(int i) {
            return new c.h.l.z.b(AccessibilityNodeInfo.obtain(a.this.d(i).a));
        }

        @Override // c.h.l.z.c
        public boolean a(int i, int i2, Bundle bundle) {
            int i3;
            a aVar = a.this;
            if (i == -1) {
                return p.a(aVar.i, i2, bundle);
            }
            boolean z = true;
            if (i2 == 1) {
                return aVar.e(i);
            }
            if (i2 == 2) {
                return aVar.b(i);
            }
            if (i2 != 64) {
                return i2 != 128 ? aVar.a(i, i2, bundle) : aVar.a(i);
            }
            if (aVar.h.isEnabled() && aVar.h.isTouchExplorationEnabled() && (i3 = aVar.k) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    aVar.a(i3);
                }
                aVar.k = i;
                aVar.i.invalidate();
                aVar.a(i, 32768);
            } else {
                z = false;
            }
            return z;
        }

        @Override // c.h.l.z.c
        public c.h.l.z.b b(int i) {
            int i2 = i == 2 ? a.this.k : a.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new c.h.l.z.b(AccessibilityNodeInfo.obtain(a.this.d(i2).a));
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (p.j(view) == 0) {
            p.h(view, 1);
        }
    }

    @Override // c.h.l.a
    public c.h.l.z.c a(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    public abstract void a(int i, c.h.l.z.b bVar);

    @Override // c.h.l.a
    public void a(View view, c.h.l.z.b bVar) {
        this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        Chip.b bVar2 = (Chip.b) this;
        bVar.a.setCheckable(Chip.this.c());
        bVar.a.setClickable(Chip.this.isClickable());
        if (Chip.this.c() || Chip.this.isClickable()) {
            bVar.a.setClassName(Chip.this.c() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            bVar.a.setClassName("android.view.View");
        }
        CharSequence text = Chip.this.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            bVar.a.setText(text);
        } else {
            bVar.a.setContentDescription(text);
        }
    }

    public abstract void a(List<Integer> list);

    public final boolean a(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = RecyclerView.UNDEFINED_DURATION;
        this.i.invalidate();
        a(i, 65536);
        return true;
    }

    public final boolean a(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            c.h.l.z.b bVarD = d(i);
            accessibilityEventObtain.getText().add(bVarD.c());
            accessibilityEventObtain.setContentDescription(bVarD.a());
            accessibilityEventObtain.setScrollable(bVarD.a.isScrollable());
            accessibilityEventObtain.setPassword(bVarD.a.isPassword());
            accessibilityEventObtain.setEnabled(bVarD.a.isEnabled());
            accessibilityEventObtain.setChecked(bVarD.a.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(bVarD.a.getClassName());
            accessibilityEventObtain.setSource(this.i, i);
            accessibilityEventObtain.setPackageName(this.i.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            this.i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        return parent.requestSendAccessibilityEvent(this.i, accessibilityEventObtain);
    }

    public abstract boolean a(int i, int i2, Bundle bundle);

    /* JADX WARN: Code duplicated, block: B:103:0x0194  */
    /* JADX WARN: Code duplicated, block: B:135:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:79:0x0140  */
    public final boolean a(int i, Rect rect) {
        Object obj;
        c.h.l.z.b bVar;
        int iB;
        int iWidth;
        int iB2;
        Rect rect2;
        int i2;
        c.h.l.z.b bVar2;
        boolean z;
        int i3;
        int iB3;
        int iC;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        k kVar = new k(10);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            kVar.c(i4, c(i4));
        }
        int i5 = this.l;
        c.h.l.z.b bVar3 = i5 == Integer.MIN_VALUE ? null : (c.h.l.z.b) kVar.a(i5);
        int i6 = -1;
        if (i == 1 || i == 2) {
            boolean z2 = p.l(this.i) == 1;
            c.j.b.c<k<c.h.l.z.b>, c.h.l.z.b> cVar = p;
            c.j.b.b<c.h.l.z.b> bVar4 = o;
            if (((b) cVar) == null) {
                throw null;
            }
            int iB4 = kVar.b();
            ArrayList arrayList2 = new ArrayList(iB4);
            for (int i7 = 0; i7 < iB4; i7++) {
                if (kVar.f855b) {
                    kVar.a();
                }
                arrayList2.add((c.h.l.z.b) kVar.f857d[i7]);
            }
            Collections.sort(arrayList2, new d(z2, bVar4));
            if (i == 1) {
                int size = arrayList2.size();
                if (bVar3 != null) {
                    size = arrayList2.indexOf(bVar3);
                }
                int i8 = size - 1;
                if (i8 >= 0) {
                    obj = arrayList2.get(i8);
                } else {
                    obj = null;
                }
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (bVar3 == null ? -1 : arrayList2.lastIndexOf(bVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            bVar = (c.h.l.z.b) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect3 = new Rect();
            int i9 = this.l;
            if (i9 != Integer.MIN_VALUE) {
                d(i9).a.getBoundsInParent(rect3);
            } else if (rect != null) {
                rect3.set(rect);
            } else {
                View view = this.i;
                int width = view.getWidth();
                int height = view.getHeight();
                if (i == 17) {
                    rect3.set(width, 0, width, height);
                } else if (i == 33) {
                    rect3.set(0, height, width, height);
                } else if (i == 66) {
                    rect3.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect3.set(0, -1, width, -1);
                }
            }
            c.j.b.c<k<c.h.l.z.b>, c.h.l.z.b> cVar2 = p;
            c.j.b.b<c.h.l.z.b> bVar5 = o;
            Rect rect4 = new Rect(rect3);
            if (i != 17) {
                if (i == 33) {
                    iHeight = rect3.height() + 1;
                } else if (i == 66) {
                    iWidth = -(rect3.width() + 1);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect3.height() + 1);
                }
                rect4.offset(0, iHeight);
                if (((b) cVar2) != null) {
                    throw null;
                }
                iB2 = kVar.b();
                rect2 = new Rect();
                bVar = null;
                for (i2 = 0; i2 < iB2; i2++) {
                    if (kVar.f855b) {
                        kVar.a();
                    }
                    bVar2 = (c.h.l.z.b) kVar.f857d[i2];
                    if (bVar2 == bVar3) {
                        ((C0033a) bVar5).a(bVar2, rect2);
                        if (b.a.a.a.a.a(rect3, rect2, i)) {
                            if (b.a.a.a.a.a(rect3, rect4, i) && !b.a.a.a.a.a(i, rect3, rect2, rect4)) {
                                if (!b.a.a.a.a.a(i, rect3, rect4, rect2)) {
                                    int iB5 = b.a.a.a.a.b(i, rect3, rect2);
                                    int iC2 = b.a.a.a.a.c(i, rect3, rect2);
                                    i3 = (iC2 * iC2) + (iB5 * 13 * iB5);
                                    iB3 = b.a.a.a.a.b(i, rect3, rect4);
                                    iC = b.a.a.a.a.c(i, rect3, rect4);
                                    if (i3 < (iC * iC) + (iB3 * 13 * iB3)) {
                                    }
                                }
                                z = false;
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            rect4.set(rect2);
                            bVar = bVar2;
                        }
                    }
                }
            } else {
                iWidth = rect3.width() + 1;
            }
            rect4.offset(iWidth, 0);
            if (((b) cVar2) != null) {
                throw null;
            }
            iB2 = kVar.b();
            rect2 = new Rect();
            bVar = null;
            while (i2 < iB2) {
                if (kVar.f855b) {
                    kVar.a();
                }
                bVar2 = (c.h.l.z.b) kVar.f857d[i2];
                if (bVar2 == bVar3) {
                    ((C0033a) bVar5).a(bVar2, rect2);
                    if (b.a.a.a.a.a(rect3, rect2, i)) {
                        if (b.a.a.a.a.a(rect3, rect4, i)) {
                            if (!b.a.a.a.a.a(i, rect3, rect4, rect2)) {
                                int iB6 = b.a.a.a.a.b(i, rect3, rect2);
                                int iC3 = b.a.a.a.a.c(i, rect3, rect2);
                                i3 = (iC3 * iC3) + (iB6 * 13 * iB6);
                                iB3 = b.a.a.a.a.b(i, rect3, rect4);
                                iC = b.a.a.a.a.c(i, rect3, rect4);
                                if (i3 < (iC * iC) + (iB3 * 13 * iB3)) {
                                }
                            }
                            z = false;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        rect4.set(rect2);
                        bVar = bVar2;
                    }
                }
            }
        }
        c.h.l.z.b bVar6 = bVar;
        if (bVar6 == null) {
            iB = RecyclerView.UNDEFINED_DURATION;
        } else {
            if (kVar.f855b) {
                kVar.a();
            }
            for (int i10 = 0; i10 < kVar.f858e; i10++) {
                if (kVar.f857d[i10] == bVar6) {
                    i6 = i10;
                    break;
                }
            }
            iB = kVar.b(i6);
        }
        return e(iB);
    }

    @Override // c.h.l.a
    public void b(View view, AccessibilityEvent accessibilityEvent) {
        this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean b(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = RecyclerView.UNDEFINED_DURATION;
        Chip.b bVar = (Chip.b) this;
        if (i == 1) {
            Chip chip = Chip.this;
            chip.m = false;
            chip.refreshDrawableState();
        }
        a(i, 8);
        return true;
    }

    public final c.h.l.z.b c(int i) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        c.h.l.z.b bVar = new c.h.l.z.b(AccessibilityNodeInfo.obtain());
        bVar.a.setEnabled(true);
        bVar.a.setFocusable(true);
        bVar.a.setClassName("android.view.View");
        bVar.a.setBoundsInParent(n);
        bVar.a.setBoundsInScreen(n);
        View view = this.i;
        bVar.f1105b = -1;
        bVar.a.setParent(view);
        a(i, bVar);
        if (bVar.c() == null && bVar.a() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.a.getBoundsInParent(this.f1131e);
        if (this.f1131e.equals(n)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = bVar.a.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        int i2 = 128;
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        bVar.a.setPackageName(this.i.getContext().getPackageName());
        View view2 = this.i;
        bVar.f1106c = i;
        bVar.a.setSource(view2, i);
        boolean z = false;
        if (this.k == i) {
            bVar.a.setAccessibilityFocused(true);
            accessibilityNodeInfo = bVar.a;
        } else {
            bVar.a.setAccessibilityFocused(false);
            accessibilityNodeInfo = bVar.a;
            i2 = 64;
        }
        accessibilityNodeInfo.addAction(i2);
        boolean z2 = this.l == i;
        if (z2) {
            bVar.a.addAction(2);
        } else if (bVar.a.isFocusable()) {
            bVar.a.addAction(1);
        }
        bVar.a.setFocused(z2);
        this.i.getLocationOnScreen(this.g);
        bVar.a.getBoundsInScreen(this.f1130d);
        if (this.f1130d.equals(n)) {
            bVar.a.getBoundsInParent(this.f1130d);
            if (bVar.f1105b != -1) {
                c.h.l.z.b bVar2 = new c.h.l.z.b(AccessibilityNodeInfo.obtain());
                for (int i3 = bVar.f1105b; i3 != -1; i3 = bVar2.f1105b) {
                    View view3 = this.i;
                    bVar2.f1105b = -1;
                    bVar2.a.setParent(view3, -1);
                    bVar2.a.setBoundsInParent(n);
                    a(i3, bVar2);
                    bVar2.a.getBoundsInParent(this.f1131e);
                    Rect rect = this.f1130d;
                    Rect rect2 = this.f1131e;
                    rect.offset(rect2.left, rect2.top);
                }
                bVar2.a.recycle();
            }
            this.f1130d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.f1130d.intersect(this.f)) {
                bVar.a.setBoundsInScreen(this.f1130d);
                Rect rect3 = this.f1130d;
                if (rect3 != null && !rect3.isEmpty() && this.i.getWindowVisibility() == 0) {
                    View view4 = this.i;
                    do {
                        Object parent = view4.getParent();
                        if (!(parent instanceof View)) {
                            if (parent == null) {
                                break;
                            }
                            z = true;
                            break;
                        }
                        view4 = (View) parent;
                        if (view4.getAlpha() <= 0.0f) {
                            break;
                        }
                    } while (view4.getVisibility() == 0);
                }
                if (z) {
                    bVar.a.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public c.h.l.z.b d(int i) {
        if (i != -1) {
            return c(i);
        }
        c.h.l.z.b bVar = new c.h.l.z.b(AccessibilityNodeInfo.obtain(this.i));
        p.a(this.i, bVar);
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        if (bVar.a.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bVar.a.addChild(this.i, ((Integer) arrayList.get(i2)).intValue());
        }
        return bVar;
    }

    public final boolean e(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            b(i2);
        }
        this.l = i;
        Chip.b bVar = (Chip.b) this;
        if (i == 1) {
            Chip chip = Chip.this;
            chip.m = true;
            chip.refreshDrawableState();
        }
        a(i, 8);
        return true;
    }

    public final void f(int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        a(i, 128);
        a(i2, 256);
    }
}
