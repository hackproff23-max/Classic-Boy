package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import c.r.m;
import c.r.r;
import c.r.t;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public CharSequence[] W;
    public CharSequence[] X;
    public String Y;
    public String Z;
    public boolean a0;

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0002a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f306b;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a, reason: collision with other inner class name */
        public static class C0002a implements Parcelable.Creator<a> {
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
            this.f306b = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f306b);
        }
    }

    public static final class b implements Preference.g<ListPreference> {
        public static b a;

        @Override // androidx.preference.Preference.g
        public CharSequence a(Preference preference) {
            ListPreference listPreference = (ListPreference) preference;
            return TextUtils.isEmpty(listPreference.q()) ? listPreference.f308b.getString(r.not_set) : listPreference.q();
        }
    }

    public ListPreference(Context context) {
        this(context, null);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a.a.a.a.a(context, m.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.ListPreference, i, i2);
        this.W = b.a.a.a.a.b(typedArrayObtainStyledAttributes, t.ListPreference_entries, t.ListPreference_android_entries);
        int i3 = t.ListPreference_entryValues;
        int i4 = t.ListPreference_android_entryValues;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i3);
        this.X = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i4) : textArray;
        int i5 = t.ListPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i5, typedArrayObtainStyledAttributes.getBoolean(i5, false))) {
            if (b.a == null) {
                b.a = new b();
            }
            this.O = b.a;
            g();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, t.Preference, i, i2);
        this.Z = b.a.a.a.a.a(typedArrayObtainStyledAttributes2, t.Preference_summary, t.Preference_android_summary);
        typedArrayObtainStyledAttributes2.recycle();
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
        e(aVar.f306b);
    }

    @Override // androidx.preference.Preference
    public void a(CharSequence charSequence) {
        String string;
        super.a(charSequence);
        if (charSequence == null && this.Z != null) {
            string = null;
        } else if (charSequence == null || charSequence.equals(this.Z)) {
            return;
        } else {
            string = charSequence.toString();
        }
        this.Z = string;
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        e(a((String) obj));
    }

    public int d(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.X) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.X[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    @Override // androidx.preference.Preference
    public CharSequence d() {
        Preference.g gVar = this.O;
        if (gVar != null) {
            return gVar.a(this);
        }
        CharSequence charSequenceQ = q();
        CharSequence charSequenceD = super.d();
        String str = this.Z;
        if (str == null) {
            return charSequenceD;
        }
        Object[] objArr = new Object[1];
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        objArr[0] = charSequenceQ;
        String str2 = String.format(str, objArr);
        if (TextUtils.equals(str2, charSequenceD)) {
            return charSequenceD;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return str2;
    }

    public void e(String str) {
        boolean z = !TextUtils.equals(this.Y, str);
        if (z || !this.a0) {
            this.Y = str;
            this.a0 = true;
            b(str);
            if (z) {
                g();
            }
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        Parcelable parcelableL = super.l();
        if (this.u) {
            return parcelableL;
        }
        a aVar = new a(parcelableL);
        aVar.f306b = this.Y;
        return aVar;
    }

    public CharSequence q() {
        CharSequence[] charSequenceArr;
        int iD = d(this.Y);
        if (iD < 0 || (charSequenceArr = this.W) == null) {
            return null;
        }
        return charSequenceArr[iD];
    }
}
