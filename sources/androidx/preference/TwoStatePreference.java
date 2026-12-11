package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import c.r.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean Q;
    public CharSequence R;
    public CharSequence S;
    public boolean T;
    public boolean U;

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0004a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f323b;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a, reason: collision with other inner class name */
        public static class C0004a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public a[] newArray(int i) {
                return new a[i];
            }
        }

        public a(Parcel parcel) {
            super(parcel);
            this.f323b = parcel.readInt() == 1;
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f323b ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context) {
        this(context, null);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(a.class)) {
            super.a(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.a(aVar.getSuperState());
        g(aVar.f323b);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void b(View view) {
        CharSequence charSequence;
        int i;
        CharSequence charSequenceD;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            boolean z = true;
            if (!this.Q || TextUtils.isEmpty(this.R)) {
                if (!this.Q && !TextUtils.isEmpty(this.S)) {
                    charSequence = this.S;
                }
                if (z) {
                    charSequenceD = d();
                    if (!TextUtils.isEmpty(charSequenceD)) {
                        textView.setText(charSequenceD);
                        z = false;
                    }
                }
                i = z ? 8 : 0;
                if (i != textView.getVisibility()) {
                    textView.setVisibility(i);
                }
            }
            charSequence = this.R;
            textView.setText(charSequence);
            z = false;
            if (z) {
                charSequenceD = d();
                if (!TextUtils.isEmpty(charSequenceD)) {
                    textView.setText(charSequenceD);
                    z = false;
                }
            }
            if (z) {
            }
            if (i != textView.getVisibility()) {
                textView.setVisibility(i);
            }
        }
    }

    public void b(l lVar) {
        b(lVar.c(R.id.summary));
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        if (obj == null) {
            obj = false;
        }
        g(b(((Boolean) obj).booleanValue()));
    }

    public void c(CharSequence charSequence) {
        this.S = charSequence;
        if (this.Q) {
            return;
        }
        g();
    }

    public void d(CharSequence charSequence) {
        this.R = charSequence;
        if (this.Q) {
            g();
        }
    }

    public void g(boolean z) {
        boolean z2 = this.Q != z;
        if (z2 || !this.T) {
            this.Q = z;
            this.T = true;
            d(z);
            if (z2) {
                c(n());
                g();
            }
        }
    }

    @Override // androidx.preference.Preference
    public void j() {
        boolean z = !this.Q;
        if (a(Boolean.valueOf(z))) {
            g(z);
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        Parcelable parcelableL = super.l();
        if (this.u) {
            return parcelableL;
        }
        a aVar = new a(parcelableL);
        aVar.f323b = this.Q;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public boolean n() {
        boolean z;
        if (this.U) {
            z = this.Q;
        } else {
            z = !this.Q;
        }
        return z || super.n();
    }
}
