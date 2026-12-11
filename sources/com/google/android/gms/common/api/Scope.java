package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d.b.a.a.b.k.h;
import d.b.a.a.b.l.o;
import d.b.a.a.b.l.p.a;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1574c;

    public Scope(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f1573b = i;
        this.f1574c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f1574c.equals(((Scope) obj).f1574c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1574c.hashCode();
    }

    public final String toString() {
        return this.f1574c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = o.a(parcel);
        o.a(parcel, 1, this.f1573b);
        o.a(parcel, 2, this.f1574c, false);
        o.j(parcel, iA);
    }
}
