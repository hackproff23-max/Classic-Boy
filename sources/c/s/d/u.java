package c.s.d;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class u extends c.h.l.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1440e;

    public static class a extends c.h.l.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final u f1441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<View, c.h.l.a> f1442e = new WeakHashMap();

        public a(u uVar) {
            this.f1441d = uVar;
        }

        @Override // c.h.l.a
        public c.h.l.z.c a(View view) {
            c.h.l.a aVar = this.f1442e.get(view);
            return aVar != null ? aVar.a(view) : super.a(view);
        }

        @Override // c.h.l.a
        public void a(View view, int i) {
            c.h.l.a aVar = this.f1442e.get(view);
            if (aVar != null) {
                aVar.a(view, i);
            } else {
                this.a.sendAccessibilityEvent(view, i);
            }
        }

        @Override // c.h.l.a
        public void a(View view, c.h.l.z.b bVar) {
            if (!this.f1441d.b() && this.f1441d.f1439d.getLayoutManager() != null) {
                this.f1441d.f1439d.getLayoutManager().a(view, bVar);
                c.h.l.a aVar = this.f1442e.get(view);
                if (aVar != null) {
                    aVar.a(view, bVar);
                    return;
                }
            }
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        }

        @Override // c.h.l.a
        public boolean a(View view, int i, Bundle bundle) {
            if (this.f1441d.b() || this.f1441d.f1439d.getLayoutManager() == null) {
                return super.a(view, i, bundle);
            }
            c.h.l.a aVar = this.f1442e.get(view);
            if (aVar != null) {
                if (aVar.a(view, i, bundle)) {
                    return true;
                }
            } else if (super.a(view, i, bundle)) {
                return true;
            }
            RecyclerView.v vVar = this.f1441d.f1439d.getLayoutManager().f364b.mRecycler;
            return false;
        }

        @Override // c.h.l.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            c.h.l.a aVar = this.f1442e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // c.h.l.a
        public boolean a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            c.h.l.a aVar = this.f1442e.get(viewGroup);
            return aVar != null ? aVar.a(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // c.h.l.a
        public void b(View view, AccessibilityEvent accessibilityEvent) {
            c.h.l.a aVar = this.f1442e.get(view);
            if (aVar != null) {
                aVar.b(view, accessibilityEvent);
            } else {
                this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // c.h.l.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            c.h.l.a aVar = this.f1442e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                this.a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // c.h.l.a
        public void d(View view, AccessibilityEvent accessibilityEvent) {
            c.h.l.a aVar = this.f1442e.get(view);
            if (aVar != null) {
                aVar.d(view, accessibilityEvent);
            } else {
                this.a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public u(RecyclerView recyclerView) {
        this.f1439d = recyclerView;
        c.h.l.a aVarA = a();
        this.f1440e = (aVarA == null || !(aVarA instanceof a)) ? new a(this) : (a) aVarA;
    }

    public c.h.l.a a() {
        return this.f1440e;
    }

    @Override // c.h.l.a
    public void a(View view, c.h.l.z.b bVar) {
        this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        if (b() || this.f1439d.getLayoutManager() == null) {
            return;
        }
        RecyclerView.o layoutManager = this.f1439d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f364b;
        layoutManager.a(recyclerView.mRecycler, recyclerView.mState, bVar);
    }

    @Override // c.h.l.a
    public boolean a(View view, int i, Bundle bundle) {
        if (super.a(view, i, bundle)) {
            return true;
        }
        if (b() || this.f1439d.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.o layoutManager = this.f1439d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f364b;
        return layoutManager.a(recyclerView.mRecycler, recyclerView.mState, i, bundle);
    }

    @Override // c.h.l.a
    public void b(View view, AccessibilityEvent accessibilityEvent) {
        this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || b()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().a(accessibilityEvent);
        }
    }

    public boolean b() {
        return this.f1439d.hasPendingAdapterUpdates();
    }
}
