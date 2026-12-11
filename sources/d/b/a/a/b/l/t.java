package d.b.a.a.b.l;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class t extends d.b.a.a.b.l.p.a {
    public static final Parcelable.Creator<t> CREATOR = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d.b.a.a.b.c[] f1952c;

    public t() {
    }

    public t(Bundle bundle, d.b.a.a.b.c[] cVarArr) {
        this.f1951b = bundle;
        this.f1952c = cVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = o.a(parcel);
        Bundle bundle = this.f1951b;
        if (bundle != null) {
            int i2 = o.i(parcel, 1);
            parcel.writeBundle(bundle);
            o.j(parcel, i2);
        }
        o.a(parcel, 2, (Parcelable[]) this.f1952c, i, false);
        o.j(parcel, iA);
    }
}
