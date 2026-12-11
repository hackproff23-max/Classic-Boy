package c.f.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c.f.a.h.h f929e;
    public boolean f;
    public String g;

    public b(Context context) {
        super(context);
        this.f926b = new int[32];
        this.f = false;
        this.f928d = context;
        a((AttributeSet) null);
    }

    private void setIds(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                a(str.substring(i));
                return;
            } else {
                a(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void a() {
        if (this.f929e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).k0 = this.f929e;
        }
    }

    public void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == h.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.g = string;
                    setIds(string);
                }
            }
        }
    }

    public void a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.g);
        }
        c.f.a.h.h hVar = this.f929e;
        if (hVar == null) {
            return;
        }
        hVar.l0 = 0;
        for (int i = 0; i < this.f927c; i++) {
            View view = constraintLayout.f150b.get(this.f926b[i]);
            if (view != null) {
                c.f.a.h.h hVar2 = this.f929e;
                c.f.a.h.d dVarA = constraintLayout.a(view);
                int i2 = hVar2.l0 + 1;
                c.f.a.h.d[] dVarArr = hVar2.k0;
                if (i2 > dVarArr.length) {
                    hVar2.k0 = (c.f.a.h.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                }
                c.f.a.h.d[] dVarArr2 = hVar2.k0;
                int i3 = hVar2.l0;
                dVarArr2[i3] = dVarA;
                hVar2.l0 = i3 + 1;
            }
        }
    }

    public final void a(String str) {
        int iIntValue;
        Object objA;
        if (str == null || this.f928d == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = g.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = this.f928d.getResources().getIdentifier(strTrim, "id", this.f928d.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (objA = ((ConstraintLayout) getParent()).a(0, strTrim)) != null && (objA instanceof Integer)) {
            iIntValue = ((Integer) objA).intValue();
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f926b, this.f927c);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f927c = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f927c + 1;
        int[] iArr = this.f926b;
        if (i2 > iArr.length) {
            this.f926b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f926b;
        int i3 = this.f927c;
        iArr2[i3] = i;
        this.f927c = i3 + 1;
    }
}
