package c.b.q;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class w extends Spinner implements c.h.l.o {
    public static final int[] j = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.q.e f750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SpinnerAdapter f753e;
    public final boolean f;
    public f g;
    public int h;
    public final Rect i;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!w.this.getInternalPopup().a()) {
                w.this.a();
            }
            ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    public class b implements f, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.b.k.i f755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ListAdapter f756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f757d;

        public b() {
        }

        @Override // c.b.q.w.f
        public void a(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // c.b.q.w.f
        public void a(int i, int i2) {
            if (this.f756c == null) {
                return;
            }
            c.b.k.i.a aVar = new c.b.k.i.a(w.this.getPopupContext());
            CharSequence charSequence = this.f757d;
            if (charSequence != null) {
                aVar.a.f = charSequence;
            }
            ListAdapter listAdapter = this.f756c;
            int selectedItemPosition = w.this.getSelectedItemPosition();
            AlertController.b bVar = aVar.a;
            bVar.t = listAdapter;
            bVar.u = this;
            bVar.B = selectedItemPosition;
            bVar.A = true;
            c.b.k.i iVarA = aVar.a();
            this.f755b = iVarA;
            ListView listView = iVarA.f459d.g;
            if (Build.VERSION.SDK_INT >= 17) {
                listView.setTextDirection(i);
                listView.setTextAlignment(i2);
            }
            this.f755b.show();
        }

        @Override // c.b.q.w.f
        public void a(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // c.b.q.w.f
        public void a(ListAdapter listAdapter) {
            this.f756c = listAdapter;
        }

        @Override // c.b.q.w.f
        public void a(CharSequence charSequence) {
            this.f757d = charSequence;
        }

        @Override // c.b.q.w.f
        public boolean a() {
            c.b.k.i iVar = this.f755b;
            if (iVar != null) {
                return iVar.isShowing();
            }
            return false;
        }

        @Override // c.b.q.w.f
        public int b() {
            return 0;
        }

        @Override // c.b.q.w.f
        public void b(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // c.b.q.w.f
        public void c(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // c.b.q.w.f
        public int d() {
            return 0;
        }

        @Override // c.b.q.w.f
        public void dismiss() {
            c.b.k.i iVar = this.f755b;
            if (iVar != null) {
                iVar.dismiss();
                this.f755b = null;
            }
        }

        @Override // c.b.q.w.f
        public Drawable e() {
            return null;
        }

        @Override // c.b.q.w.f
        public CharSequence f() {
            return this.f757d;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            w.this.setSelection(i);
            if (w.this.getOnItemClickListener() != null) {
                w.this.performItemClick(null, i, this.f756c.getItemId(i));
            }
            c.b.k.i iVar = this.f755b;
            if (iVar != null) {
                iVar.dismiss();
                this.f755b = null;
            }
        }
    }

    public static class c implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SpinnerAdapter f759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ListAdapter f760c;

        public c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f759b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f760c = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof t0) {
                    t0 t0Var = (t0) spinnerAdapter;
                    if (t0Var.getDropDownViewTheme() == null) {
                        t0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f760c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f759b;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f760c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f759b;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public class d extends k0 implements f {
        public CharSequence G;
        public ListAdapter H;
        public final Rect I;
        public int J;

        public class a implements AdapterView.OnItemClickListener {
            public a(w wVar) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                w.this.setSelection(i);
                if (w.this.getOnItemClickListener() != null) {
                    d dVar = d.this;
                    w.this.performItemClick(view, i, dVar.H.getItemId(i));
                }
                d.this.dismiss();
            }
        }

        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                d dVar = d.this;
                w wVar = w.this;
                if (dVar == null) {
                    throw null;
                }
                if (!(c.h.l.p.x(wVar) && wVar.getGlobalVisibleRect(dVar.I))) {
                    d.this.dismiss();
                } else {
                    d.this.h();
                    d.super.c();
                }
            }
        }

        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f763b;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f763b = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f763b);
                }
            }
        }

        public d(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, 0);
            this.I = new Rect();
            this.s = w.this;
            a(true);
            this.q = 0;
            this.t = new a(w.this);
        }

        @Override // c.b.q.w.f
        public void a(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            h();
            this.C.setInputMethodMode(2);
            super.c();
            f0 f0Var = this.f698d;
            f0Var.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                f0Var.setTextDirection(i);
                f0Var.setTextAlignment(i2);
            }
            int selectedItemPosition = w.this.getSelectedItemPosition();
            f0 f0Var2 = this.f698d;
            if (a() && f0Var2 != null) {
                f0Var2.setListSelectionHidden(false);
                f0Var2.setSelection(selectedItemPosition);
                if (f0Var2.getChoiceMode() != 0) {
                    f0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zA || (viewTreeObserver = w.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.C.setOnDismissListener(new c(bVar));
        }

        @Override // c.b.q.k0, c.b.q.w.f
        public void a(ListAdapter listAdapter) {
            super.a(listAdapter);
            this.H = listAdapter;
        }

        @Override // c.b.q.w.f
        public void a(CharSequence charSequence) {
            this.G = charSequence;
        }

        @Override // c.b.q.w.f
        public void c(int i) {
            this.J = i;
        }

        @Override // c.b.q.w.f
        public CharSequence f() {
            return this.G;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x008d  */
        /* JADX WARN: Code duplicated, block: B:24:0x0096  */
        public void h() {
            int iMax;
            int i;
            Drawable drawableE = e();
            int i2 = 0;
            if (drawableE != null) {
                drawableE.getPadding(w.this.i);
                i2 = d1.a(w.this) ? w.this.i.right : -w.this.i.left;
            } else {
                Rect rect = w.this.i;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = w.this.getPaddingLeft();
            int paddingRight = w.this.getPaddingRight();
            int width = w.this.getWidth();
            w wVar = w.this;
            int i3 = wVar.h;
            if (i3 != -2) {
                if (i3 == -1) {
                    iMax = (width - paddingLeft) - paddingRight;
                } else {
                    d(i3);
                }
                if (d1.a(w.this)) {
                    i = (((width - paddingRight) - this.f) - this.J) + i2;
                } else {
                    i = paddingLeft + this.J + i2;
                }
                this.g = i;
            }
            int iA = wVar.a((SpinnerAdapter) this.H, e());
            int i4 = w.this.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = w.this.i;
            int i5 = (i4 - rect2.left) - rect2.right;
            if (iA > i5) {
                iA = i5;
            }
            iMax = Math.max(iA, (width - paddingLeft) - paddingRight);
            d(iMax);
            if (d1.a(w.this)) {
                i = (((width - paddingRight) - this.f) - this.J) + i2;
            } else {
                i = paddingLeft + this.J + i2;
            }
            this.g = i;
        }
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f765b;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f765b = parcel.readByte() != 0;
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f765b ? (byte) 1 : (byte) 0);
        }
    }

    public interface f {
        void a(int i);

        void a(int i, int i2);

        void a(Drawable drawable);

        void a(ListAdapter listAdapter);

        void a(CharSequence charSequence);

        boolean a();

        int b();

        void b(int i);

        void c(int i);

        int d();

        void dismiss();

        Drawable e();

        CharSequence f();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    public w(Context context, AttributeSet attributeSet, int i) throws Throwable {
        Exception e2;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i);
        this.i = new Rect();
        s0.a(this, getContext());
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c.b.j.Spinner, i, 0);
        this.f750b = new c.b.q.e(this);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(c.b.j.Spinner_popupTheme, 0);
        if (resourceId != 0) {
            this.f751c = new c.b.p.c(context, resourceId);
        } else {
            this.f751c = context;
        }
        TypedArray typedArray = null;
        int i2 = -1;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i2 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e2);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i2 != 0) {
                        b bVar = new b();
                        this.g = bVar;
                        bVar.a(typedArrayObtainStyledAttributes2.getString(c.b.j.Spinner_android_prompt));
                    } else if (i2 == 1) {
                        d dVar = new d(this.f751c, attributeSet, i);
                        x0 x0VarA = x0.a(this.f751c, attributeSet, c.b.j.Spinner, i, 0);
                        this.h = x0VarA.f(c.b.j.Spinner_android_dropDownWidth, -2);
                        dVar.C.setBackgroundDrawable(x0VarA.b(c.b.j.Spinner_android_popupBackground));
                        dVar.G = typedArrayObtainStyledAttributes2.getString(c.b.j.Spinner_android_prompt);
                        x0VarA.f768b.recycle();
                        this.g = dVar;
                        this.f752d = new v(this, this, dVar);
                    }
                    textArray = typedArrayObtainStyledAttributes2.getTextArray(c.b.j.Spinner_android_entries);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(c.b.g.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    this.f = true;
                    spinnerAdapter = this.f753e;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f753e = null;
                    }
                    this.f750b.a(attributeSet, i);
                }
            } catch (Throwable th) {
                th = th;
                typedArray = typedArrayObtainStyledAttributes;
                if (typedArray != null) {
                    typedArray.recycle();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray != null) {
                typedArray.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i2 != 0) {
            b bVar2 = new b();
            this.g = bVar2;
            bVar2.a(typedArrayObtainStyledAttributes2.getString(c.b.j.Spinner_android_prompt));
        } else if (i2 == 1) {
            d dVar2 = new d(this.f751c, attributeSet, i);
            x0 x0VarA2 = x0.a(this.f751c, attributeSet, c.b.j.Spinner, i, 0);
            this.h = x0VarA2.f(c.b.j.Spinner_android_dropDownWidth, -2);
            dVar2.C.setBackgroundDrawable(x0VarA2.b(c.b.j.Spinner_android_popupBackground));
            dVar2.G = typedArrayObtainStyledAttributes2.getString(c.b.j.Spinner_android_prompt);
            x0VarA2.f768b.recycle();
            this.g = dVar2;
            this.f752d = new v(this, this, dVar2);
        }
        textArray = typedArrayObtainStyledAttributes2.getTextArray(c.b.j.Spinner_android_entries);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(c.b.g.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.f = true;
        spinnerAdapter = this.f753e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f753e = null;
        }
        this.f750b.a(attributeSet, i);
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.i);
        Rect rect = this.i;
        return iMax2 + rect.left + rect.right;
    }

    public void a() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.g.a(getTextDirection(), getTextAlignment());
        } else {
            this.g.a(-1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f fVar = this.g;
        return fVar != null ? fVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f fVar = this.g;
        return fVar != null ? fVar.d() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.g != null ? this.h : super.getDropDownWidth();
    }

    public final f getInternalPopup() {
        return this.g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f fVar = this.g;
        return fVar != null ? fVar.e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f751c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f fVar = this.g;
        return fVar != null ? fVar.f() : super.getPrompt();
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.g;
        if (fVar == null || !fVar.a()) {
            return;
        }
        this.g.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (!eVar.f765b || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        f fVar = this.g;
        eVar.f765b = fVar != null && fVar.a();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        h0 h0Var = this.f752d;
        if (h0Var == null || !h0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        f fVar = this.g;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.a()) {
            return true;
        }
        a();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f) {
            this.f753e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.g != null) {
            Context context = this.f751c;
            if (context == null) {
                context = getContext();
            }
            this.g.a(new c(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        f fVar = this.g;
        if (fVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            fVar.c(i);
            this.g.a(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        f fVar = this.g;
        if (fVar != null) {
            fVar.b(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.g != null) {
            this.h = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        f fVar = this.g;
        if (fVar != null) {
            fVar.a(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(c.b.l.a.a.c(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        f fVar = this.g;
        if (fVar != null) {
            fVar.a(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c.b.q.e eVar = this.f750b;
        if (eVar != null) {
            eVar.a(mode);
        }
    }
}
