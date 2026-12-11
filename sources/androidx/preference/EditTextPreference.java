package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import c.r.m;
import c.r.r;
import c.r.t;

/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    public String W;

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0001a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f305b;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a, reason: collision with other inner class name */
        public static class C0001a implements Parcelable.Creator<a> {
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
            this.f305b = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f305b);
        }
    }

    public static final class b implements Preference.g<EditTextPreference> {
        public static b a;

        @Override // androidx.preference.Preference.g
        public CharSequence a(Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            return TextUtils.isEmpty(editTextPreference.W) ? editTextPreference.f308b.getString(r.not_set) : editTextPreference.W;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iA = b.a.a.a.a.a(context, m.editTextPreferenceStyle, R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iA, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.EditTextPreference, iA, 0);
        int i = t.EditTextPreference_useSimpleSummaryProvider;
        if (b.a.a.a.a.a(typedArrayObtainStyledAttributes, i, i, false)) {
            if (b.a == null) {
                b.a = new b();
            }
            this.O = b.a;
            g();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(a.class)) {
            super.a(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.a(aVar.getSuperState());
        d(aVar.f305b);
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        d(a((String) obj));
    }

    public void d(String str) {
        boolean zN = n();
        this.W = str;
        b(str);
        boolean zN2 = n();
        if (zN2 != zN) {
            c(zN2);
        }
        g();
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        Parcelable parcelableL = super.l();
        if (this.u) {
            return parcelableL;
        }
        a aVar = new a(parcelableL);
        aVar.f305b = this.W;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public boolean n() {
        return TextUtils.isEmpty(this.W) || super.n();
    }
}
