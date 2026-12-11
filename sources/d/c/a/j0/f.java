package d.c.a.j0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2396e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public String n;
    public String o;

    public static class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public f[] newArray(int i) {
            return new f[i];
        }
    }

    public f() {
        this.f2393b = 1;
        this.f2395d = 1;
        this.f2396e = 1;
        this.f = 0;
        this.g = 0;
        this.f2394c = 0;
        this.h = true;
        this.k = true;
        this.i = false;
        this.j = false;
        this.l = false;
        this.m = false;
        this.n = null;
        this.o = null;
    }

    public /* synthetic */ f(Parcel parcel, a aVar) {
        this.f2393b = parcel.readInt();
        this.f2394c = parcel.readInt();
        this.f2395d = parcel.readInt();
        this.f2396e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readByte() != 0;
        this.i = parcel.readByte() != 0;
        this.j = parcel.readByte() != 0;
        this.k = parcel.readByte() != 0;
        this.l = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.n = parcel.readString();
        this.o = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.n;
    }

    public int f() {
        return this.f2393b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2393b);
        parcel.writeInt(this.f2394c);
        parcel.writeInt(this.f2395d);
        parcel.writeInt(this.f2396e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
    }
}
