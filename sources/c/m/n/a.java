package c.m.n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends RecyclerView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.m.n.e f1259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView.l f1262e;
    public d f;
    public c g;
    public b h;
    public RecyclerView.w i;
    public e j;
    public int k;

    /* JADX INFO: renamed from: c.m.n.a$a, reason: collision with other inner class name */
    public class C0035a implements RecyclerView.w {
        public C0035a() {
        }

        public void a(RecyclerView.d0 d0Var) {
            c.m.n.e eVar = a.this.f1259b;
            if (eVar == null) {
                throw null;
            }
            int iC = d0Var.c();
            if (iC != -1) {
                z zVar = eVar.g0;
                View view = d0Var.a;
                int i = zVar.a;
                if (i == 1) {
                    c.e.h<String, SparseArray<Parcelable>> hVar = zVar.f1316c;
                    if (hVar != null && hVar.b() != 0) {
                        zVar.f1316c.b(Integer.toString(iC));
                    }
                } else if ((i == 2 || i == 3) && zVar.f1316c != null) {
                    String string = Integer.toString(iC);
                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                    view.saveHierarchyState(sparseArray);
                    zVar.f1316c.a(string, sparseArray);
                }
            }
            RecyclerView.w wVar = a.this.i;
            if (wVar != null) {
                ((C0035a) wVar).a(d0Var);
            }
        }
    }

    public interface b {
        boolean a(KeyEvent keyEvent);
    }

    public interface c {
        boolean a(MotionEvent motionEvent);
    }

    public interface d {
        boolean a(MotionEvent motionEvent);
    }

    public interface e {
        boolean a(KeyEvent keyEvent);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1260c = true;
        this.f1261d = true;
        this.k = 4;
        c.m.n.e eVar = new c.m.n.e(this);
        this.f1259b = eVar;
        setLayoutManager(eVar);
        setPreserveFocusAfterLayout(false);
        setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        setHasFixedSize(true);
        setChildrenDrawingOrderEnabled(true);
        setWillNotDraw(true);
        setOverScrollMode(2);
        ((c.s.d.v) getItemAnimator()).g = false;
        super.setRecyclerListener(new C0035a());
    }

    public void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.m.l.lbBaseGridView);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(c.m.l.lbBaseGridView_focusOutFront, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(c.m.l.lbBaseGridView_focusOutEnd, false);
        c.m.n.e eVar = this.f1259b;
        eVar.C = (z ? 2048 : 0) | (eVar.C & (-6145)) | (z2 ? 4096 : 0);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(c.m.l.lbBaseGridView_focusOutSideStart, true);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(c.m.l.lbBaseGridView_focusOutSideEnd, true);
        c.m.n.e eVar2 = this.f1259b;
        eVar2.C = (z3 ? ProgressReportingInputStream.NOTIFICATION_THRESHOLD : 0) | (eVar2.C & (-24577)) | (z4 ? 16384 : 0);
        c.m.n.e eVar3 = this.f1259b;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.m.l.lbBaseGridView_android_verticalSpacing, typedArrayObtainStyledAttributes.getDimensionPixelSize(c.m.l.lbBaseGridView_verticalMargin, 0));
        int i = eVar3.u;
        eVar3.T = dimensionPixelSize;
        if (i == 1) {
            eVar3.U = dimensionPixelSize;
        } else {
            eVar3.V = dimensionPixelSize;
        }
        c.m.n.e eVar4 = this.f1259b;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.m.l.lbBaseGridView_android_horizontalSpacing, typedArrayObtainStyledAttributes.getDimensionPixelSize(c.m.l.lbBaseGridView_horizontalMargin, 0));
        int i2 = eVar4.u;
        eVar4.S = dimensionPixelSize2;
        if (i2 == 0) {
            eVar4.U = dimensionPixelSize2;
        } else {
            eVar4.V = dimensionPixelSize2;
        }
        if (typedArrayObtainStyledAttributes.hasValue(c.m.l.lbBaseGridView_android_gravity)) {
            setGravity(typedArrayObtainStyledAttributes.getInt(c.m.l.lbBaseGridView_android_gravity, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a() {
        return isChildrenDrawingOrderEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchGenericFocusedEvent(MotionEvent motionEvent) {
        c cVar = this.g;
        if (cVar == null || !cVar.a(motionEvent)) {
            return super.dispatchGenericFocusedEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.h;
        if ((bVar != null && bVar.a(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        e eVar = this.j;
        return eVar != null && eVar.a(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d dVar = this.f;
        if (dVar == null || !dVar.a(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public View focusSearch(int i) {
        if (isFocused()) {
            c.m.n.e eVar = this.f1259b;
            View viewB = eVar.b(eVar.G);
            if (viewB != null) {
                return focusSearch(viewB, i);
            }
        }
        return super.focusSearch(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int iIndexOfChild;
        c.m.n.e eVar = this.f1259b;
        View viewB = eVar.b(eVar.G);
        if (viewB == null || i2 < (iIndexOfChild = indexOfChild(viewB))) {
            return i2;
        }
        if (i2 < i - 1) {
            iIndexOfChild = ((iIndexOfChild + i) - 1) - i2;
        }
        return iIndexOfChild;
    }

    public int getExtraLayoutSpace() {
        return this.f1259b.e0;
    }

    public int getFocusScrollStrategy() {
        return this.f1259b.a0;
    }

    @Deprecated
    public int getHorizontalMargin() {
        return this.f1259b.S;
    }

    public int getHorizontalSpacing() {
        return this.f1259b.S;
    }

    public int getInitialPrefetchItemCount() {
        return this.k;
    }

    public int getItemAlignmentOffset() {
        return this.f1259b.c0.f1293d.f1295c;
    }

    public float getItemAlignmentOffsetPercent() {
        return this.f1259b.c0.f1293d.f1296d;
    }

    public int getItemAlignmentViewId() {
        return this.f1259b.c0.f1293d.a;
    }

    public e getOnUnhandledKeyListener() {
        return this.j;
    }

    public final int getSaveChildrenLimitNumber() {
        return this.f1259b.g0.f1315b;
    }

    public final int getSaveChildrenPolicy() {
        return this.f1259b.g0.a;
    }

    public int getSelectedPosition() {
        return this.f1259b.G;
    }

    public int getSelectedSubPosition() {
        return this.f1259b.H;
    }

    @Deprecated
    public int getVerticalMargin() {
        return this.f1259b.T;
    }

    public int getVerticalSpacing() {
        return this.f1259b.T;
    }

    public int getWindowAlignment() {
        return this.f1259b.b0.f1265d.f;
    }

    public int getWindowAlignmentOffset() {
        return this.f1259b.b0.f1265d.g;
    }

    public float getWindowAlignmentOffsetPercent() {
        return this.f1259b.b0.f1265d.h;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1261d;
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        c.m.n.e eVar = this.f1259b;
        if (eVar == null) {
            throw null;
        }
        if (!z) {
            return;
        }
        int i2 = eVar.G;
        while (true) {
            View viewB = eVar.b(i2);
            if (viewB == null) {
                return;
            }
            if (viewB.getVisibility() == 0 && viewB.hasFocusable()) {
                viewB.requestFocus();
                return;
            }
            i2++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        c.m.n.e eVar = this.f1259b;
        int i3 = eVar.a0;
        if (i3 != 1 && i3 != 2) {
            View viewB = eVar.b(eVar.G);
            if (viewB != null) {
                return viewB.requestFocus(i, rect);
            }
            return false;
        }
        int iD = eVar.d();
        int i4 = -1;
        if ((i & 2) != 0) {
            i2 = 0;
            i4 = 1;
        } else {
            i2 = iD - 1;
            iD = -1;
        }
        a0.a aVar = eVar.b0.f1265d;
        int i5 = aVar.j;
        int iB = aVar.b() + i5;
        while (i2 != iD) {
            View viewC = eVar.c(i2);
            if (viewC.getVisibility() == 0 && eVar.v.d(viewC) >= i5 && eVar.v.a(viewC) <= iB && viewC.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        int i2;
        c.m.n.e eVar = this.f1259b;
        if (eVar.u == 0) {
            if (i == 1) {
                i2 = AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE;
            } else {
                i2 = 0;
            }
        } else if (i == 1) {
            i2 = 524288;
        } else {
            i2 = 0;
        }
        int i3 = eVar.C;
        if ((786432 & i3) == i2) {
            return;
        }
        int i4 = i2 | (i3 & (-786433));
        eVar.C = i4;
        eVar.C = i4 | 256;
        eVar.b0.f1264c.l = i == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        if ((this.f1259b.C & 64) != 0) {
            this.f1259b.b(i, 0, false, 0);
        } else {
            super.scrollToPosition(i);
        }
    }

    public void setAnimateChildLayout(boolean z) {
        RecyclerView.l lVar;
        if (this.f1260c != z) {
            this.f1260c = z;
            if (z) {
                lVar = this.f1262e;
            } else {
                this.f1262e = getItemAnimator();
                lVar = null;
            }
            super.setItemAnimator(lVar);
        }
    }

    public void setChildrenVisibility(int i) {
        c.m.n.e eVar = this.f1259b;
        eVar.M = i;
        if (i != -1) {
            int iD = eVar.d();
            for (int i2 = 0; i2 < iD; i2++) {
                eVar.c(i2).setVisibility(eVar.M);
            }
        }
    }

    public void setExtraLayoutSpace(int i) {
        c.m.n.e eVar = this.f1259b;
        int i2 = eVar.e0;
        if (i2 == i) {
            return;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("ExtraLayoutSpace must >= 0");
        }
        eVar.e0 = i;
        eVar.r();
    }

    public void setFocusDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    public void setFocusScrollStrategy(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException("Invalid scrollStrategy");
        }
        this.f1259b.a0 = i;
        requestLayout();
    }

    public final void setFocusSearchDisabled(boolean z) {
        setDescendantFocusability(z ? 393216 : AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        c.m.n.e eVar = this.f1259b;
        eVar.C = (z ? 32768 : 0) | (eVar.C & (-32769));
    }

    public void setGravity(int i) {
        this.f1259b.W = i;
        requestLayout();
    }

    public void setHasOverlappingRendering(boolean z) {
        this.f1261d = z;
    }

    @Deprecated
    public void setHorizontalMargin(int i) {
        setHorizontalSpacing(i);
    }

    public void setHorizontalSpacing(int i) {
        c.m.n.e eVar = this.f1259b;
        int i2 = eVar.u;
        eVar.S = i;
        if (i2 == 0) {
            eVar.U = i;
        } else {
            eVar.V = i;
        }
        requestLayout();
    }

    public void setInitialPrefetchItemCount(int i) {
        this.k = i;
    }

    public void setItemAlignmentOffset(int i) {
        c.m.n.e eVar = this.f1259b;
        eVar.c0.f1293d.f1295c = i;
        eVar.G();
        requestLayout();
    }

    public void setItemAlignmentOffsetPercent(float f) {
        c.m.n.e eVar = this.f1259b;
        i.a aVar = eVar.c0.f1293d;
        if (aVar == null) {
            throw null;
        }
        if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
            throw new IllegalArgumentException();
        }
        aVar.f1296d = f;
        eVar.G();
        requestLayout();
    }

    public void setItemAlignmentOffsetWithPadding(boolean z) {
        c.m.n.e eVar = this.f1259b;
        eVar.c0.f1293d.f1297e = z;
        eVar.G();
        requestLayout();
    }

    public void setItemAlignmentViewId(int i) {
        c.m.n.e eVar = this.f1259b;
        eVar.c0.f1293d.a = i;
        eVar.G();
    }

    @Deprecated
    public void setItemMargin(int i) {
        setItemSpacing(i);
    }

    public void setItemSpacing(int i) {
        c.m.n.e eVar = this.f1259b;
        eVar.S = i;
        eVar.T = i;
        eVar.V = i;
        eVar.U = i;
        requestLayout();
    }

    public void setLayoutEnabled(boolean z) {
        c.m.n.e eVar = this.f1259b;
        if (((eVar.C & 512) != 0) != z) {
            eVar.C = (eVar.C & (-513)) | (z ? 512 : 0);
            eVar.r();
        }
    }

    public void setOnChildLaidOutListener(m mVar) {
        this.f1259b.F = mVar;
    }

    public void setOnChildSelectedListener(n nVar) {
        this.f1259b.D = nVar;
    }

    public void setOnChildViewHolderSelectedListener(o oVar) {
        c.m.n.e eVar = this.f1259b;
        if (oVar == null) {
            eVar.E = null;
            return;
        }
        ArrayList<o> arrayList = eVar.E;
        if (arrayList == null) {
            eVar.E = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        eVar.E.add(oVar);
    }

    public void setOnKeyInterceptListener(b bVar) {
        this.h = bVar;
    }

    public void setOnMotionInterceptListener(c cVar) {
        this.g = cVar;
    }

    public void setOnTouchInterceptListener(d dVar) {
        this.f = dVar;
    }

    public void setOnUnhandledKeyListener(e eVar) {
        this.j = eVar;
    }

    public void setPruneChild(boolean z) {
        c.m.n.e eVar = this.f1259b;
        if (((eVar.C & 65536) != 0) != z) {
            eVar.C = (eVar.C & (-65537)) | (z ? 65536 : 0);
            if (z) {
                eVar.r();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setRecyclerListener(RecyclerView.w wVar) {
        this.i = wVar;
    }

    public final void setSaveChildrenLimitNumber(int i) {
        z zVar = this.f1259b.g0;
        zVar.f1315b = i;
        zVar.a();
    }

    public final void setSaveChildrenPolicy(int i) {
        z zVar = this.f1259b.g0;
        zVar.a = i;
        zVar.a();
    }

    public void setScrollEnabled(boolean z) {
        int i;
        c.m.n.e eVar = this.f1259b;
        if (((eVar.C & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) != 0) != z) {
            int i2 = (eVar.C & (-131073)) | (z ? AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE : 0);
            eVar.C = i2;
            if ((i2 & AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE) == 0 || eVar.a0 != 0 || (i = eVar.G) == -1) {
                return;
            }
            eVar.a(i, eVar.H, true, eVar.L);
        }
    }

    public void setSelectedPosition(int i) {
        this.f1259b.b(i, 0, false, 0);
    }

    public void setSelectedPositionSmooth(int i) {
        this.f1259b.b(i, 0, true, 0);
    }

    @Deprecated
    public void setVerticalMargin(int i) {
        setVerticalSpacing(i);
    }

    public void setVerticalSpacing(int i) {
        c.m.n.e eVar = this.f1259b;
        int i2 = eVar.u;
        eVar.T = i;
        if (i2 == 1) {
            eVar.U = i;
        } else {
            eVar.V = i;
        }
        requestLayout();
    }

    public void setWindowAlignment(int i) {
        this.f1259b.b0.f1265d.f = i;
        requestLayout();
    }

    public void setWindowAlignmentOffset(int i) {
        this.f1259b.b0.f1265d.g = i;
        requestLayout();
    }

    public void setWindowAlignmentOffsetPercent(float f) {
        a0.a aVar = this.f1259b.b0.f1265d;
        if (aVar == null) {
            throw null;
        }
        if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
            throw new IllegalArgumentException();
        }
        aVar.h = f;
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverHighEdge(boolean z) {
        a0.a aVar = this.f1259b.b0.f1265d;
        aVar.f1270e = z ? aVar.f1270e | 2 : aVar.f1270e & (-3);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverLowEdge(boolean z) {
        a0.a aVar = this.f1259b.b0.f1265d;
        aVar.f1270e = z ? aVar.f1270e | 1 : aVar.f1270e & (-2);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i) {
        if ((this.f1259b.C & 64) != 0) {
            this.f1259b.b(i, 0, false, 0);
        } else {
            super.smoothScrollToPosition(i);
        }
    }
}
