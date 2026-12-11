package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import c.e.j;
import c.r.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final j<String, Long> Q;
    public final Handler R;
    public List<Preference> S;
    public boolean T;
    public int U;
    public boolean V;
    public int W;
    public b X;
    public final Runnable Y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.Q.clear();
            }
        }
    }

    public interface b {
        void a();
    }

    public static class c extends Preference.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f315b;

        public static class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i) {
                return new c[i];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f315b = parcel.readInt();
        }

        public c(Parcelable parcelable, int i) {
            super(parcelable);
            this.f315b = i;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f315b);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Q = new j<>();
        this.R = new Handler();
        this.T = true;
        this.U = 0;
        this.V = false;
        this.W = Integer.MAX_VALUE;
        this.X = null;
        this.Y = new a();
        this.S = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.PreferenceGroup, i, i2);
        int i3 = t.PreferenceGroup_orderingFromXml;
        this.T = b.a.a.a.a.a(typedArrayObtainStyledAttributes, i3, i3, true);
        if (typedArrayObtainStyledAttributes.hasValue(t.PreferenceGroup_initialExpandedChildrenCount)) {
            int i4 = t.PreferenceGroup_initialExpandedChildrenCount;
            e(typedArrayObtainStyledAttributes.getInt(i4, typedArrayObtainStyledAttributes.getInt(i4, Integer.MAX_VALUE)));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void a(Bundle bundle) {
        super.a(bundle);
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            d(i).a(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(c.class)) {
            super.a(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        this.W = cVar.f315b;
        super.a(cVar.getSuperState());
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    public boolean a(Preference preference) {
        long jB;
        if (this.S.contains(preference)) {
            return true;
        }
        if (preference.n != null) {
            PreferenceGroup preferenceGroup = this;
            while (true) {
                PreferenceGroup preferenceGroup2 = preferenceGroup.L;
                if (preferenceGroup2 == null) {
                    break;
                }
                preferenceGroup = preferenceGroup2;
            }
            String str = preference.n;
            if (preferenceGroup.c((CharSequence) str) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + str + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        int i = preference.h;
        if (i == Integer.MAX_VALUE) {
            if (this.T) {
                int i2 = this.U;
                this.U = i2 + 1;
                if (i2 != i) {
                    preference.h = i2;
                    preference.h();
                }
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).T = this.T;
            }
        }
        int iBinarySearch = Collections.binarySearch(this.S, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (iBinarySearch * (-1)) - 1;
        }
        boolean zN = n();
        if (preference.y == zN) {
            preference.y = !zN;
            preference.c(preference.n());
            preference.g();
        }
        synchronized (this) {
            this.S.add(iBinarySearch, preference);
        }
        c.r.j jVar = this.f309c;
        String str2 = preference.n;
        if (str2 == null) {
            jB = jVar.b();
        } else {
            if (this.Q.a(str2) >= 0) {
                jB = this.Q.getOrDefault(str2, null).longValue();
                this.Q.remove(str2);
            } else {
                jB = jVar.b();
            }
        }
        preference.f310d = jB;
        preference.f311e = true;
        try {
            preference.a(jVar);
            preference.f311e = false;
            if (preference.L != null) {
                throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
            }
            preference.L = this;
            if (this.V) {
                preference.i();
            }
            h();
            return true;
        } catch (Throwable th) {
            preference.f311e = false;
            throw th;
        }
    }

    @Override // androidx.preference.Preference
    public void b(Bundle bundle) {
        super.b(bundle);
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            d(i).b(bundle);
        }
    }

    public final boolean b(Preference preference) {
        boolean zRemove;
        synchronized (this) {
            preference.p();
            if (preference.L == this) {
                preference.L = null;
            }
            zRemove = this.S.remove(preference);
            if (zRemove) {
                String str = preference.n;
                if (str != null) {
                    this.Q.put(str, Long.valueOf(preference.a()));
                    this.R.removeCallbacks(this.Y);
                    this.R.post(this.Y);
                }
                if (this.V) {
                    preference.k();
                }
            }
        }
        return zRemove;
    }

    public <T extends Preference> T c(CharSequence charSequence) {
        T t;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.n, charSequence)) {
            return this;
        }
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            PreferenceGroup preferenceGroup = (T) d(i);
            if (TextUtils.equals(preferenceGroup.n, charSequence)) {
                return preferenceGroup;
            }
            if ((preferenceGroup instanceof PreferenceGroup) && (t = (T) preferenceGroup.c(charSequence)) != null) {
                return t;
            }
        }
        return null;
    }

    @Override // androidx.preference.Preference
    public void c(boolean z) {
        super.c(z);
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            Preference preferenceD = d(i);
            if (preferenceD.y == z) {
                preferenceD.y = !z;
                preferenceD.c(preferenceD.n());
                preferenceD.g();
            }
        }
    }

    public Preference d(int i) {
        return this.S.get(i);
    }

    public void e(int i) {
        if (i != Integer.MAX_VALUE && !e()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.W = i;
    }

    @Override // androidx.preference.Preference
    public void i() {
        m();
        this.V = true;
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            d(i).i();
        }
    }

    @Override // androidx.preference.Preference
    public void k() {
        p();
        this.V = false;
        int iQ = q();
        for (int i = 0; i < iQ; i++) {
            d(i).k();
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        return new c(super.l(), this.W);
    }

    public int q() {
        return this.S.size();
    }

    public boolean r() {
        return true;
    }

    public void s() {
        synchronized (this) {
            List<Preference> list = this.S;
            for (int size = list.size() - 1; size >= 0; size--) {
                b(list.get(0));
            }
        }
        h();
    }

    public void t() {
        synchronized (this) {
            Collections.sort(this.S);
        }
    }
}
