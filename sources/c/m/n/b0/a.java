package c.m.n.b0;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import c.m.f;
import c.m.h;
import c.m.n.o;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f1271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f1272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<VerticalGridView> f1273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<c.m.n.b0.b> f1274e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public Interpolator k;
    public float l;
    public float m;
    public int n;
    public List<CharSequence> o;
    public int p;
    public int q;
    public final o r;

    /* JADX INFO: renamed from: c.m.n.b0.a$a, reason: collision with other inner class name */
    public class C0036a extends o {
        public C0036a() {
        }
    }

    public class b extends RecyclerView.g<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1277e;
        public c.m.n.b0.b f;

        public b(int i, int i2, int i3) {
            this.f1275c = i;
            this.f1276d = i3;
            this.f1277e = i2;
            this.f = a.this.f1274e.get(i3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int a() {
            c.m.n.b0.b bVar = this.f;
            if (bVar == null) {
                return 0;
            }
            return (bVar.f1279c - bVar.f1278b) + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public RecyclerView.d0 a(ViewGroup viewGroup, int i) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f1275c, viewGroup, false);
            int i2 = this.f1277e;
            return new c(viewInflate, i2 != 0 ? (TextView) viewInflate.findViewById(i2) : (TextView) viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a(RecyclerView.d0 d0Var) {
            ((c) d0Var).a.setFocusable(a.this.isActivated());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a(RecyclerView.d0 d0Var, int i) {
            c.m.n.b0.b bVar;
            c cVar = (c) d0Var;
            TextView textView = cVar.t;
            if (textView != null && (bVar = this.f) != null) {
                int i2 = bVar.f1278b + i;
                CharSequence[] charSequenceArr = bVar.f1280d;
                textView.setText(charSequenceArr == null ? String.format(bVar.f1281e, Integer.valueOf(i2)) : charSequenceArr[i2]);
            }
            a aVar = a.this;
            aVar.a(cVar.a, aVar.f1273d.get(this.f1276d).getSelectedPosition() == i, this.f1276d, false);
        }
    }

    public static class c extends RecyclerView.d0 {
        public final TextView t;

        public c(View view, TextView textView) {
            super(view);
            this.t = textView;
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1273d = new ArrayList();
        this.l = 3.0f;
        this.m = 1.0f;
        this.n = 0;
        this.o = new ArrayList();
        this.p = h.lb_picker_item;
        this.q = 0;
        this.r = new C0036a();
        setEnabled(true);
        setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
        this.g = 1.0f;
        this.f = 1.0f;
        this.h = 0.5f;
        this.i = 0.0f;
        this.j = 200;
        this.k = new DecelerateInterpolator(2.5f);
        new AccelerateInterpolator(2.5f);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(h.lb_picker, (ViewGroup) this, true);
        this.f1271b = viewGroup;
        this.f1272c = (ViewGroup) viewGroup.findViewById(f.picker);
    }

    public final void a() {
        for (int i = 0; i < getColumnsCount(); i++) {
            a(this.f1273d.get(i));
        }
    }

    public void a(int i, int i2) {
        c.m.n.b0.b bVar = this.f1274e.get(i);
        if (bVar.a != i2) {
            bVar.a = i2;
        }
    }

    public void a(int i, c.m.n.b0.b bVar) {
        this.f1274e.set(i, bVar);
        VerticalGridView verticalGridView = this.f1273d.get(i);
        b bVar2 = (b) verticalGridView.getAdapter();
        if (bVar2 != null) {
            bVar2.a.b();
        }
        verticalGridView.setSelectedPosition(bVar.a - bVar.f1278b);
    }

    public void a(int i, boolean z) {
        VerticalGridView verticalGridView = this.f1273d.get(i);
        int selectedPosition = verticalGridView.getSelectedPosition();
        int i2 = 0;
        while (i2 < verticalGridView.getAdapter().a()) {
            View viewB = verticalGridView.getLayoutManager().b(i2);
            if (viewB != null) {
                a(viewB, selectedPosition == i2, i, z);
            }
            i2++;
        }
    }

    public final void a(View view, boolean z, float f, float f2, Interpolator interpolator) {
        view.animate().cancel();
        if (!z) {
            view.setAlpha(f);
            return;
        }
        if (f2 >= 0.0f) {
            view.setAlpha(f2);
        }
        view.animate().alpha(f).setDuration(this.j).setInterpolator(interpolator).start();
    }

    public void a(View view, boolean z, int i, boolean z2) {
        float f;
        boolean z3 = i == this.n || !hasFocus();
        if (z) {
            f = z3 ? this.g : this.f;
        } else {
            f = z3 ? this.h : this.i;
        }
        a(view, z2, f, -1.0f, this.k);
    }

    public final void a(VerticalGridView verticalGridView) {
        ViewGroup.LayoutParams layoutParams = verticalGridView.getLayoutParams();
        float activatedVisibleItemCount = isActivated() ? getActivatedVisibleItemCount() : getVisibleItemCount();
        layoutParams.height = (int) (((activatedVisibleItemCount - 1.0f) * verticalGridView.getVerticalSpacing()) + (getPickerItemHeightPixels() * activatedVisibleItemCount));
        verticalGridView.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isActivated()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 23 && keyCode != 66) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            performClick();
        }
        return true;
    }

    public float getActivatedVisibleItemCount() {
        return this.l;
    }

    public int getColumnsCount() {
        ArrayList<c.m.n.b0.b> arrayList = this.f1274e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public int getPickerItemHeightPixels() {
        return getContext().getResources().getDimensionPixelSize(c.m.c.picker_item_height);
    }

    public final int getPickerItemLayoutId() {
        return this.p;
    }

    public final int getPickerItemTextViewId() {
        return this.q;
    }

    public int getSelectedColumn() {
        return this.n;
    }

    public final CharSequence getSeparator() {
        return this.o.get(0);
    }

    public final List<CharSequence> getSeparators() {
        return this.o;
    }

    public float getVisibleItemCount() {
        return 1.0f;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int selectedColumn = getSelectedColumn();
        if (selectedColumn < this.f1273d.size()) {
            return this.f1273d.get(selectedColumn).requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        for (int i = 0; i < this.f1273d.size(); i++) {
            if (this.f1273d.get(i).hasFocus()) {
                setSelectedColumn(i);
            }
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z) {
        boolean zIsActivated = isActivated();
        super.setActivated(z);
        if (z == zIsActivated) {
            return;
        }
        boolean zHasFocus = hasFocus();
        int selectedColumn = getSelectedColumn();
        setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE);
        if (!z && zHasFocus && isFocusable()) {
            requestFocus();
        }
        for (int i = 0; i < getColumnsCount(); i++) {
            this.f1273d.get(i).setFocusable(z);
        }
        a();
        boolean zIsActivated2 = isActivated();
        for (int i2 = 0; i2 < getColumnsCount(); i2++) {
            VerticalGridView verticalGridView = this.f1273d.get(i2);
            for (int i3 = 0; i3 < verticalGridView.getChildCount(); i3++) {
                verticalGridView.getChildAt(i3).setFocusable(zIsActivated2);
            }
        }
        if (z && zHasFocus && selectedColumn >= 0) {
            this.f1273d.get(selectedColumn).requestFocus();
        }
        setDescendantFocusability(AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE);
    }

    public void setActivatedVisibleItemCount(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (this.l != f) {
            this.l = f;
            if (isActivated()) {
                a();
            }
        }
    }

    public void setColumns(List<c.m.n.b0.b> list) {
        if (this.o.size() == 0) {
            StringBuilder sbA = d.a.a.a.a.a("Separators size is: ");
            sbA.append(this.o.size());
            sbA.append(". At least one separator must be provided");
            throw new IllegalStateException(sbA.toString());
        }
        if (this.o.size() == 1) {
            CharSequence charSequence = this.o.get(0);
            this.o.clear();
            this.o.add("");
            for (int i = 0; i < list.size() - 1; i++) {
                this.o.add(charSequence);
            }
            this.o.add("");
        } else if (this.o.size() != list.size() + 1) {
            StringBuilder sbA2 = d.a.a.a.a.a("Separators size: ");
            sbA2.append(this.o.size());
            sbA2.append(" must");
            sbA2.append("equal the size of columns: ");
            sbA2.append(list.size());
            sbA2.append(" + 1");
            throw new IllegalStateException(sbA2.toString());
        }
        this.f1273d.clear();
        this.f1272c.removeAllViews();
        ArrayList<c.m.n.b0.b> arrayList = new ArrayList<>(list);
        this.f1274e = arrayList;
        if (this.n > arrayList.size() - 1) {
            this.n = this.f1274e.size() - 1;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int columnsCount = getColumnsCount();
        if (!TextUtils.isEmpty(this.o.get(0))) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(h.lb_picker_separator, this.f1272c, false);
            textView.setText(this.o.get(0));
            this.f1272c.addView(textView);
        }
        int i2 = 0;
        while (i2 < columnsCount) {
            VerticalGridView verticalGridView = (VerticalGridView) layoutInflaterFrom.inflate(h.lb_picker_column, this.f1272c, false);
            a(verticalGridView);
            verticalGridView.setWindowAlignment(0);
            verticalGridView.setHasFixedSize(false);
            verticalGridView.setFocusable(isActivated());
            verticalGridView.setItemViewCacheSize(0);
            this.f1273d.add(verticalGridView);
            this.f1272c.addView(verticalGridView);
            int i3 = i2 + 1;
            if (!TextUtils.isEmpty(this.o.get(i3))) {
                TextView textView2 = (TextView) layoutInflaterFrom.inflate(h.lb_picker_separator, this.f1272c, false);
                textView2.setText(this.o.get(i3));
                this.f1272c.addView(textView2);
            }
            getContext();
            verticalGridView.setAdapter(new b(getPickerItemLayoutId(), getPickerItemTextViewId(), i2));
            verticalGridView.setOnChildViewHolderSelectedListener(this.r);
            i2 = i3;
        }
    }

    public final void setPickerItemTextViewId(int i) {
        this.q = i;
    }

    public void setSelectedColumn(int i) {
        if (this.n != i) {
            this.n = i;
            for (int i2 = 0; i2 < this.f1273d.size(); i2++) {
                a(i2, true);
            }
        }
    }

    public final void setSeparator(CharSequence charSequence) {
        setSeparators(Arrays.asList(charSequence));
    }

    public final void setSeparators(List<CharSequence> list) {
        this.o.clear();
        this.o.addAll(list);
    }

    public void setVisibleItemCount(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (this.m != f) {
            this.m = f;
            if (isActivated()) {
                return;
            }
            a();
        }
    }
}
