package d.b.a.b.x;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0083a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f2187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f2188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2189e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: d.b.a.b.x.a$a, reason: collision with other inner class name */
    public static class C0083a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((r) parcel.readParcelable(r.class.getClassLoader()), (r) parcel.readParcelable(r.class.getClassLoader()), (r) parcel.readParcelable(r.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f2190e = d.b.a.a.b.l.o.a(r.a(1900, 0).h);
        public static final long f = d.b.a.a.b.l.o.a(r.a(2100, 11).h);
        public long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f2192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f2193d;

        public b(a aVar) {
            this.a = f2190e;
            this.f2191b = f;
            this.f2193d = new e(Long.MIN_VALUE);
            this.a = aVar.f2186b.h;
            this.f2191b = aVar.f2187c.h;
            this.f2192c = Long.valueOf(aVar.f2188d.h);
            this.f2193d = aVar.f2189e;
        }
    }

    public interface c extends Parcelable {
        boolean a(long j);
    }

    public /* synthetic */ a(r rVar, r rVar2, r rVar3, c cVar, C0083a c0083a) {
        this.f2186b = rVar;
        this.f2187c = rVar2;
        this.f2188d = rVar3;
        this.f2189e = cVar;
        if (rVar.f2223b.compareTo(rVar3.f2223b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (rVar3.f2223b.compareTo(rVar2.f2223b) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.g = rVar.b(rVar2) + 1;
        this.f = (rVar2.f2226e - rVar.f2226e) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2186b.equals(aVar.f2186b) && this.f2187c.equals(aVar.f2187c) && this.f2188d.equals(aVar.f2188d) && this.f2189e.equals(aVar.f2189e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2186b, this.f2187c, this.f2188d, this.f2189e});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2186b, 0);
        parcel.writeParcelable(this.f2187c, 0);
        parcel.writeParcelable(this.f2188d, 0);
        parcel.writeParcelable(this.f2189e, 0);
    }
}
