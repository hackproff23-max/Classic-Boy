package c.f.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    public int h;
    public int i;
    public c.f.a.h.a j;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // c.f.b.b
    public void a(AttributeSet attributeSet) {
        super.a(attributeSet);
        this.j = new c.f.a.h.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == h.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.j.o0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                }
            }
        }
        this.f929e = this.j;
        a();
    }

    public int getType() {
        return this.h;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.j.o0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public void setType(int i) {
        this.h = i;
        this.i = i;
        if (Build.VERSION.SDK_INT >= 17) {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i2 = this.h;
                if (i2 == 5) {
                    this.i = 1;
                } else if (i2 == 6) {
                    this.i = 0;
                }
            } else {
                int i3 = this.h;
                if (i3 == 5) {
                    this.i = 0;
                } else if (i3 == 6) {
                    this.i = 1;
                }
            }
        } else if (i == 5) {
            this.i = 0;
        } else if (i == 6) {
            this.i = 1;
        }
        this.j.m0 = this.i;
    }
}
