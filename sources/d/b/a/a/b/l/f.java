package d.b.a.a.b.l;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public class f extends d.b.a.a.b.l.p.a {
    public static final Parcelable.Creator<f> CREATOR = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1938e;
    public IBinder f;
    public Scope[] g;
    public Bundle h;
    public Account i;
    public d.b.a.a.b.c[] j;
    public d.b.a.a.b.c[] k;
    public boolean l;

    public f(int i) {
        this.f1935b = 4;
        this.f1937d = d.b.a.a.b.e.a;
        this.f1936c = i;
        this.l = true;
    }

    public f(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, d.b.a.a.b.c[] cVarArr, d.b.a.a.b.c[] cVarArr2, boolean z) {
        this.f1935b = i;
        this.f1936c = i2;
        this.f1937d = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f1938e = "com.google.android.gms";
        } else {
            this.f1938e = str;
        }
        if (i < 2) {
            this.i = iBinder != null ? a.a(j.a.a(iBinder)) : null;
        } else {
            this.f = iBinder;
            this.i = account;
        }
        this.g = scopeArr;
        this.h = bundle;
        this.j = cVarArr;
        this.k = cVarArr2;
        this.l = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = o.a(parcel);
        o.a(parcel, 1, this.f1935b);
        o.a(parcel, 2, this.f1936c);
        o.a(parcel, 3, this.f1937d);
        o.a(parcel, 4, this.f1938e, false);
        IBinder iBinder = this.f;
        if (iBinder != null) {
            int i2 = o.i(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            o.j(parcel, i2);
        }
        o.a(parcel, 6, (Parcelable[]) this.g, i, false);
        Bundle bundle = this.h;
        if (bundle != null) {
            int i3 = o.i(parcel, 7);
            parcel.writeBundle(bundle);
            o.j(parcel, i3);
        }
        o.a(parcel, 8, (Parcelable) this.i, i, false);
        o.a(parcel, 10, (Parcelable[]) this.j, i, false);
        o.a(parcel, 11, (Parcelable[]) this.k, i, false);
        o.a(parcel, 12, this.l);
        o.j(parcel, iA);
    }
}
