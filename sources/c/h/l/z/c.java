package c.h.l.z;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public final Object a;

    public static class a extends AccessibilityNodeProvider {
        public final c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            c.h.l.z.b bVarA = this.a.a(i);
            if (bVarA == null) {
                return null;
            }
            return bVarA.a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            if (this.a != null) {
                return null;
            }
            throw null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.a.a(i, i2, bundle);
        }
    }

    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            c.h.l.z.b bVarB = this.a.b(i);
            if (bVarB == null) {
                return null;
            }
            return bVarB.a;
        }
    }

    public c() {
        this.a = Build.VERSION.SDK_INT >= 19 ? new b(this) : new a(this);
    }

    public c(Object obj) {
        this.a = obj;
    }

    public c.h.l.z.b a(int i) {
        return null;
    }

    public boolean a(int i, int i2, Bundle bundle) {
        return false;
    }

    public c.h.l.z.b b(int i) {
        return null;
    }
}
