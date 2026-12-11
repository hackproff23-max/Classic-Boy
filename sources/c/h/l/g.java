package c.h.l;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public ViewParent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f1070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1073e;

    public g(View view) {
        this.f1071c = view;
    }

    public final ViewParent a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1070b;
    }

    public boolean a(float f, float f2) {
        ViewParent viewParentA;
        if (!this.f1072d || (viewParentA = a(0)) == null) {
            return false;
        }
        View view = this.f1071c;
        if (Build.VERSION.SDK_INT < 21) {
            if (viewParentA instanceof j) {
                return ((j) viewParentA).onNestedPreFling(view, f, f2);
            }
            return false;
        }
        try {
            return viewParentA.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentA + " does not implement interface method onNestedPreFling", e2);
            return false;
        }
    }

    public boolean a(float f, float f2, boolean z) {
        ViewParent viewParentA;
        if (!this.f1072d || (viewParentA = a(0)) == null) {
            return false;
        }
        View view = this.f1071c;
        if (Build.VERSION.SDK_INT < 21) {
            if (viewParentA instanceof j) {
                return ((j) viewParentA).onNestedFling(view, f, f2, z);
            }
            return false;
        }
        try {
            return viewParentA.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentA + " does not implement interface method onNestedFling", e2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    public boolean a(int i, int i2) {
        boolean zOnStartNestedScroll;
        if (a(i2) != null) {
            return true;
        }
        if (this.f1072d) {
            View view = this.f1071c;
            for (ViewParent parent = this.f1071c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f1071c;
                boolean z = parent instanceof h;
                if (z) {
                    zOnStartNestedScroll = ((h) parent).b(view, view2, i, i2);
                } else if (i2 != 0) {
                    zOnStartNestedScroll = false;
                } else if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view, view2, i);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                        zOnStartNestedScroll = false;
                    }
                } else if (parent instanceof j) {
                    zOnStartNestedScroll = ((j) parent).onStartNestedScroll(view, view2, i);
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i2 == 0) {
                        this.a = parent;
                    } else if (i2 == 1) {
                        this.f1070b = parent;
                    }
                    View view3 = this.f1071c;
                    if (z) {
                        ((h) parent).a(view, view3, i, i2);
                    } else if (i2 == 0) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            try {
                                parent.onNestedScrollAccepted(view, view3, i);
                            } catch (AbstractMethodError e3) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e3);
                            }
                        } else if (parent instanceof j) {
                            ((j) parent).onNestedScrollAccepted(view, view3, i);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public boolean a(int i, int i2, int i3, int i4, int[] iArr) {
        return a(i, i2, i3, i4, iArr, 0, null);
    }

    public final boolean a(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentA;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.f1072d || (viewParentA = a(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f1071c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (this.f1073e == null) {
                this.f1073e = new int[2];
            }
            int[] iArr4 = this.f1073e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view = this.f1071c;
        if (viewParentA instanceof i) {
            ((i) viewParentA).a(view, i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (viewParentA instanceof h) {
                ((h) viewParentA).a(view, i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        viewParentA.onNestedScroll(view, i, i2, i3, i4);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + viewParentA + " does not implement interface method onNestedScroll", e2);
                    }
                } else if (viewParentA instanceof j) {
                    ((j) viewParentA).onNestedScroll(view, i, i2, i3, i4);
                }
            }
        }
        if (iArr != null) {
            this.f1071c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public boolean a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentA;
        int i4;
        int i5;
        int[] iArr3;
        if (!this.f1072d || (viewParentA = a(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f1071c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.f1073e == null) {
                this.f1073e = new int[2];
            }
            iArr3 = this.f1073e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view = this.f1071c;
        if (viewParentA instanceof h) {
            ((h) viewParentA).a(view, i, i2, iArr3, i3);
        } else if (i3 == 0) {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    viewParentA.onNestedPreScroll(view, i, i2, iArr3);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentA + " does not implement interface method onNestedPreScroll", e2);
                }
            } else if (viewParentA instanceof j) {
                ((j) viewParentA).onNestedPreScroll(view, i, i2, iArr3);
            }
        }
        if (iArr2 != null) {
            this.f1071c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public boolean b(int i) {
        return a(i) != null;
    }

    public void c(int i) {
        ViewParent viewParentA = a(i);
        if (viewParentA != null) {
            View view = this.f1071c;
            if (viewParentA instanceof h) {
                ((h) viewParentA).a(view, i);
            } else if (i == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        viewParentA.onStopNestedScroll(view);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + viewParentA + " does not implement interface method onStopNestedScroll", e2);
                    }
                } else if (viewParentA instanceof j) {
                    ((j) viewParentA).onStopNestedScroll(view);
                }
            }
            if (i == 0) {
                this.a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f1070b = null;
            }
        }
    }
}
