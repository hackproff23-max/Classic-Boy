package androidx.preference;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import c.r.m;
import c.r.t;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public CharSequence[] W;
    public CharSequence[] X;
    public Set<String> Y;

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0003a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Set<String> f307b;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a, reason: collision with other inner class name */
        public static class C0003a implements Parcelable.Creator<a> {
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
            int i = parcel.readInt();
            this.f307b = new HashSet();
            String[] strArr = new String[i];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f307b, strArr);
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f307b.size());
            Set<String> set = this.f307b;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iA = b.a.a.a.a.a(context, m.dialogPreferenceStyle, R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iA, 0);
        this.Y = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.MultiSelectListPreference, iA, 0);
        this.W = b.a.a.a.a.b(typedArrayObtainStyledAttributes, t.MultiSelectListPreference_entries, t.MultiSelectListPreference_android_entries);
        int i = t.MultiSelectListPreference_entryValues;
        int i2 = t.MultiSelectListPreference_android_entryValues;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i);
        this.X = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i2) : textArray;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(a.class)) {
            super.a(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.a(aVar.getSuperState());
        b(aVar.f307b);
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        b(a((Set<String>) obj));
    }

    public void b(Set<String> set) {
        this.Y.clear();
        this.Y.addAll(set);
        if (o() && !set.equals(a((Set<String>) null))) {
            b();
            SharedPreferences.Editor editorA = this.f309c.a();
            editorA.putStringSet(this.n, set);
            if (!this.f309c.f1372e) {
                editorA.apply();
            }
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
        aVar.f307b = this.Y;
        return aVar;
    }
}
